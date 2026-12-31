"""One-time setup on the owner's trusted computer. Requires JDK 17 and GitHub CLI."""
import base64
import getpass
import json
import os
from pathlib import Path
import subprocess

repo = "Goutham009-GK/emi-calculator"
def gh(*args, **options):
    return subprocess.run(["gh", "secret", *args, "--repo", repo],
                          check=True, capture_output=True, **options).stdout

existing = json.loads(gh("list", "--json", "name"))
if any(s["name"] in ("LOANLENS_KEYSTORE_BASE64", "LOANLENS_PASSWORD") for s in existing):
    raise SystemExit("Signing secrets already exist. Refusing to rotate or overwrite them.")
folder = Path.home() / ".loanlens-signing"
folder.mkdir(mode=0o700, exist_ok=True)
store = folder / "loanlens.p12"
print("Repository", repo)
print("Encrypted keystore", store)
print("Use a unique password of at least 16 ASCII characters. Keep it in your password manager.")
password = getpass.getpass("Keystore password: ")
if len(password) < 16 or not password.isascii() or password != getpass.getpass("Repeat password: "):
    raise SystemExit("Passwords did not match or meet length/character requirements.")
env = dict(os.environ, STORE_PASS=password)
keytool = ["keytool", "-storetype", "PKCS12", "-keystore", str(store),
           "-storepass:env", "STORE_PASS", "-alias", "loanlens"]
if not store.exists():
    subprocess.run(keytool + ["-genkeypair", "-keyalg", "RSA", "-keysize", "3072",
                   "-validity", "12000", "-dname", "CN=LoanLens Android"], check=True, env=env)
    store.chmod(0o600)
subprocess.run(keytool + ["-list"], check=True, env=env)
if input("Back up the encrypted file now. Type UPLOAD to store both secrets in GitHub Actions: ") != "UPLOAD":
    raise SystemExit("Nothing uploaded.")
gh("set", "LOANLENS_KEYSTORE_BASE64", input=base64.b64encode(store.read_bytes()))
gh("set", "LOANLENS_PASSWORD", input=password.encode("ascii"))
print("Signing configured. Keep the original keystore and password for all future updates.")
