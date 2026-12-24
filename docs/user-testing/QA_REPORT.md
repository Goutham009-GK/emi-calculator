# LoanLens verification record

24 December 2026 · [Live application](https://goutham009-gk.github.io/emi-calculator/) · [Pinned source](https://github.com/Goutham009-GK/emi-calculator/tree/1482a335178602c8ea9549bd751ba923e4ec347e). Live behaviour was sampled separately. Deployment byte equality was not established. No production changes or human participants.

## Live Chrome observations

- **L1 · Calculator.** ₹1,50,000, 1 year, 0 additional months, reducing at 12% showed EMI ₹13,327 and interest ₹9,928. Filling 15% immediately yielded ₹13,539 and ₹12,465. Undo was followed by ₹5L preset → 5,00,000 and ArrowRight on amount → 5,10,000. Lock disabled amount. Unlock allowed ₹1,50,000 again with 12% restored. The sequence supports Undo indirectly. No isolated undo-stack test.
- **L2 · Payoff.** From L1 at 12%, enter ₹1,000 monthly and ₹10,000 after EMI 3. Results updated without a submit action. View schedule selected With prepayments. Month 1 showed payment ₹14,327, principal ₹12,827, interest ₹1,500 and balance ₹1,37,173. Month 11 showed ₹5,127, ₹5,077, ₹51 and ₹0. Year 1 showed ₹1,58,400 paid. The exact footer showed ₹13,327.32 regular EMI, ₹5,127.28 final payment and ₹8,400.46 cost. The prepayment page calls ₹14,327 the regular payment because it includes the extra. Label both consistently. Annual expanded detail and multi-year paging remain unverified in Chrome.
- **L3 · Compare.** Clear both extras. Add ₹1,50,000 at 12% and 15% reducing for 12 months, then 8% flat for 24 months. Add plan disabled at three. The first won by ₹14,072.18 against the highest cost. F01, F12 and F13 independently support the ranking. Offer-name editing and unequal-principal rendering were not exercised.
- **L4 · Retention.** Switched from dark to light, inspected populated history and enabled 20-entry option, saved “QA flat 24”, reloaded, and saw the name, 8% flat, 24 months, ₹7,250 EMI and light mode. This browser already had history. The test added sample data and changed local theme. Restore, deletion, history expiry and private-session isolation were not exercised.
- **L5 · Distribution.** On L2 both PDF and Excel triggered browser downloads. Share opened a summary showing the two extras, 11-month payoff, ₹1,527 saved and ₹8,400.46 cost. No external send, clipboard check or native share-sheet verification.

## Independent tests

**222/222 matched** across 205 persona plans and 17 controls including overlaps. Compared 10,398 monthly rows. Largest absolute difference 0.000003755 INR. Exact term required and each numeric difference below ₹0.005. These are bounded regression results.

Reproduction from [TEST_DATA.json](TEST_DATA.json) and pinned index.html

1. Read inputOrder, reference and users[].inputs. Run the unchanged EMI expression at line 374 and schedule at lines 242–264 in Node 24. Pass annual percent, integer months, mode, EMI, recurring extra, lump and its EMI number. Use the fee separately as in calculate. This bypasses parsing, DOM and storage. Fee-adjusted fields in this harness are derived from model outputs.
2. Independently use Python Decimal at 80 digits. Let r = annual percent / 1200. Reducing EMI = P × r / (1 − (1+r)^−n), with P/n at zero. Flat interest = P × r × n and EMI = (P + interest)/n. Use no intermediate currency rounding.
3. Starting at P, reducing interest each month equals opening balance × r. Pay the smaller of amount due and EMI plus extras. Subtract principal paid from balance. For flat, remaining contractual dues equal balance × (1 + rn). Allocate each debit proportionally, principal = debit / (1 + rn). No rebate. Cap the last debit, stop at payoff and ignore later extras.
4. Compare every payment, interest, principal and closing balance plus EMI, term, total, final payment and savings against EMI × n less paid. Compute net = P − fee and cost = interest + fee. JSON holds both result sets to seven decimals and the pre-display maximum error. Display here uses two decimals. Exact half-paisa display ties can vary by formatter.

R means reducing, F means flat. The input column gives monthly extra / lump @ EMI / fee in INR. Unused timing is ignored. Final means last total debit.

ID | Principal | Rate | Months | Extras and fee | EMI | Interest | Paid | Saved | Term | Final | Balance | Result
--- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | ---
F01 | ₹1,50,000 | 12% R | 12 | 0 / 0 @ 1 / 0 | 13327.32 | 9927.82 | 159927.82 | 0.00 | 12 | 13327.32 | 0.0 | Pass
F02 | ₹1,50,000 | 12% R | 12 | 5000 / 30000 @ 4 / 0 | 13327.32 | 5997.75 | 155997.75 | 3930.07 | 7 | 16033.84 | 0.0 | Pass
F03 | ₹1,50,000 | 12% F | 12 | 0 / 0 @ 1 / 0 | 14000.00 | 18000.00 | 168000.00 | 0.00 | 12 | 14000.00 | 0.0 | Pass
F04 | ₹1,50,000 | 12% F | 12 | 5000 / 0 @ 1 / 0 | 14000.00 | 18000.00 | 168000.00 | 0.00 | 9 | 16000.00 | 0.0 | Pass
F05 | ₹100 | 0% R | 3 | 0 / 0 @ 1 / 0 | 33.33 | 0.00 | 100.00 | 0.00 | 3 | 33.33 | 0.0 | Pass
F06 | ₹999.99 | 19% R | 1 | 0 / 0 @ 1 / 0 | 1015.82 | 15.83 | 1015.82 | 0.00 | 1 | 1015.82 | 0.0 | Pass
F07 | ₹10,00,00,000 | 8.75% R | 611 | 0 / 0 @ 1 / 0 | 737878.97 | 350844049.03 | 450844049.03 | 0.00 | 611 | 737878.97 | 0.0 | Pass
F08 | ₹10,000 | 0% F | 24 | 0 / 99999 @ 2 / 0 | 416.67 | 0.00 | 10000.00 | 0.00 | 2 | 9583.33 | 0.0 | Pass
F09 | ₹35,00,000 | 8.5% R | 240 | 0 / 500000 @ 12 / 0 | 30373.81 | 2313323.20 | 5813323.20 | 1476391.96 | 175 | 28279.71 | 0.0 | Pass
F10 | ₹1,50,000 | 12% R | 12 | 5000 / 0 @ 1 / 0 | 13327.32 | 7298.67 | 157298.67 | 2629.15 | 9 | 10680.13 | 0.0 | Pass
F11 | ₹1,50,000 | 12% R | 12 | 1000 / 10000 @ 3 / 0 | 13327.32 | 8400.46 | 158400.46 | 1527.36 | 11 | 5127.28 | 0.0 | Pass
F12 | ₹1,50,000 | 15% R | 12 | 0 / 0 @ 1 / 0 | 13538.75 | 12464.96 | 162464.96 | 0.00 | 12 | 13538.75 | 0.0 | Pass
F13 | ₹1,50,000 | 8% F | 24 | 0 / 0 @ 1 / 0 | 7250.00 | 24000.00 | 174000.00 | 0.00 | 24 | 7250.00 | 0.0 | Pass
F14 | ₹1,00,000 | 12% R | 12 | 0 / 0 @ 1 / 2000 | 8884.88 | 6618.55 | 106618.55 | 0.00 | 12 | 8884.88 | 0.0 | Pass
F15 | ₹1,00,000 | 100% R | 611 | 0 / 0 @ 1 / 0 | 8333.33 | 4991666.67 | 5091666.67 | 0.00 | 611 | 8333.33 | 0.0 | Pass
F16 | ₹5,00,000 | 8% R | 60 | 50000 / 10000 @ 50 / 0 | 10138.20 | 16152.63 | 516152.63 | 92139.20 | 9 | 35047.05 | 0.0 | Pass
F17 | ₹1,20,000 | 0% R | 12 | 0 / 30000 @ 3 / 0 | 10000.00 | 0.00 | 120000.00 | 0.00 | 9 | 10000.00 | 0.0 | Pass


**R · Reconciliation.** F11 saves ₹1,527.36 to paise, displayed as ₹1,527. Subtracting ₹1,58,400 from ₹1,59,928 gives ₹1,528. The schedule explains separate rounding. Prepay needs the same context. A second example is the last workbook row where ₹5,076.52 + ₹50.77 exceeds ₹5,127.28 by one paisa. No interest error established.

**X1 · Generated files.** Ran pinned pdf and workbook functions locally for F11. pdftotext extracted the final debit and zero balance. openpyxl read row 11 of data and the total ₹1,58,400.46 including ₹8,400.46 interest. These were regenerated bytes. Live download contents and mobile viewers remain unchecked. Source lines() drops the plan title and download() names files by selection key.

**I1 · Input harness.** validAmount accepted 1,50,000 and 1.50, rejected 1,5,000, 1,500,00, −1 (ASCII minus) and ₹1,50,000. A mocked 316px track at ₹1,50,000 ignored a drag from x=160 to 180. Starting at x=12, moving 6px produced no input, 12px produced one. Handler guards 22px around thumb and 9px horizontal motion. This can prevent accidental scrolling edits. Test discoverability on touch before changing it.

**W1 · Offline harness.** Executed sw.js with mocked cache containing index.html and throwing fetch. Root, root with query and index used cache, unrelated navigation passed through. Simulated HTTP 502 also fell back. Manifest declares standalone and 192/512 icons. No verification of browser installation, actual cache population, update from previous worker or Android 502 recovery. Local Chromium launcher lacked its executable. Live browser lacked device and offline emulation. CSS breakpoints at 370, 500, 720 and 860px are source evidence only.

**C1 and S1 · Source review.** compare() ranks equal principal by interest plus fee rounded to paise. Net payout can differ. The cards expose remove and schedule, with no inline revision. calculate() provides a worked example and assumes no flat rebate. History defaults on, queueRecent waits 1.1 seconds, private mode keeps existing history and hides the library. A stored estimate is a shared-screen risk. No cross-device disclosure was established.

## Residual limits

Manual extra-month input, rate and tenure slider gestures, invalid fee feedback, yearly expansion, device rotation, keyboard overlap, screen readers, native install and cold offline launch require follow-up. This fixed-period model excludes lender-specific dates, rate resets, tax beyond entered fees, moratoria and prepayment charges. No lender statement or APR certification was attempted.
