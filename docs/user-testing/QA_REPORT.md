# LoanLens · QA and financial validation

27 December 2026 · **500 simulated profiles, zero human participants.** All opinions, ratings and intentions are synthetic. [Evidence and limitations](QA_REPORT.md) · [Study overview](EXECUTIVE_SUMMARY.md)

**Expansion evidence.** Main at 3090bdd had the same index.html blob (7891c35561c573fb8273b11e8d17597aa3e4badb) as the original run. Live retrieval through web search was unavailable on this rerun. L1–L5 below are prior observations. All loan cases, dealer arithmetic, annual blocks, parser, export generation and mock worker checks were run again locally. No new device or live browser coverage is claimed.

**Decision checks on the additional 400.** In 19 of 48 fee exercises, A won on cost but released less than the target. In 47 of 53 three-card budget exercises, A won on cost and exceeded the assigned EMI limit. These are constructed stress tests. Fee exercises intentionally require the full principal and put a fee on A only. Budget exercises deliberately set the ceiling to the smallest EMI rounded up to the next ₹100 and give A the shortest term and lowest rate. Both tests compare the app’s actual highlight with a constraint evaluated outside LoanLens. Neither result indicates an arithmetic failure.

## Scope and evidence

[Published app](https://goutham009-gk.github.io/emi-calculator/) · [Source snapshot](https://github.com/Goutham009-GK/emi-calculator/tree/eb8cb6a90ae973eea2b3bb23c8de4c8d086fd56b) · [Inputs and paired results](TEST_DATA.json)

L means an observed interaction with the public page in desktop Chrome. The browser already held test data. No claim of byte equality with main. F, Q, X and E are executed repository code. S describes inspection or an isolated worker test. U refers to a fictional journey. Testing sampled workflows, without 500 separate browser sessions or lender statements.

## Live findings retained from the first 100

- **L1 · Calculator.** The existing ₹1,50,000 at 12% for 2 years 6 months showed ₹5,812 EMI and ₹24,367 interest. Switching to flat produced ₹6,500 and ₹45,000. Undo restored ₹5,812. ₹5L produced ₹19,374. Lock disabled the amount, sliders and Undo. Unlock and one Right key on amount gave ₹5,10,000. Manually re-entered the principal and year/month fields. Theme toggle changed its accessible action to switch back to light. Colour contrast, rate and tenure slider gestures remain untested.
- **L2 · Dealer quotes.** ₹1,04,000 cash less ₹30,000 down gave ₹74,000 before fees. With fees blank, ₹7,380 × 12, ₹5,230 × 18 and ₹4,110 × 24 yielded ₹1,18,560, ₹1,24,140 and ₹1,28,640 including deposit. A won by ₹10,080 over C. Changing B alone to ₹31,000 down produced ₹73,000 assumed financing and ₹1,25,140 outlay. Saved QA bike 27 Dec, refreshed, reopened and saw the override intact. This tests the override arithmetic with a fixed EMI, not a new lender offer.
- **L3 · Prepay and Schedule.** Used the reducing L1 loan with ₹1,000 monthly extra and ₹20,000 after EMI 6. Payoff became 22 months, savings ₹7,947.68, total ₹1,66,418.83, final ₹3,362.27. Schedule selected With prepayments. Month one closed at ₹1,44,688 displayed and the last balance was ₹0. Year groups showed ₹1,01,747 and ₹64,672. PDF and Excel both triggered completed browser downloads. Share preview included the extras, ₹7,948 rounded savings and ₹16,418.83 cost. No message sent. Native sharing and clipboard transfer remain open.
- **L4 · Compare.** Three existing ₹1,50,000 cards disabled Add. Annual 12% reducing over 12 months won at ₹9,927.82 cost against 15% reducing for 12 months at ₹12,464.96 and 8% flat for 24 months at ₹24,000. Difference to highest ₹14,072.18. Rechecked in F11–13. Did not remove existing cards or claim a fresh three-card insertion.
- **L5 · Library.** History was on, the remember checkbox was selected, and the new L3 figures appeared in recent calculations. Saving QA December payoff showed the name and extras. This session cannot establish a clean browser default. QA entries were left on this test browser. No existing records were removed.

## Independent validation

Node ran the pinned inline calculate, schedule, compare and renderSchedule functions with field doubles. Browser validity and chart painting were stubbed. Python Decimal used 60 significant digits. With monthly r = annual percent / 1200 and n months, reducing EMI is P × r × (1+r)^n / ((1+r)^n − 1). At zero use P/n. Flat interest is P × r × n, EMI is (P + interest)/n. For reducing loans, charge opening balance × r, apply EMI plus extras capped at the amount due and subtract principal forward. This differs from the application’s backward annuity balance. For flat loans allocate each debit in the original contracted proportions with no rebate. A one-off follows the numbered EMI in the same period. No intermediate rounding. Fees reduce net funds and add to cost outside scheduled payments.

**1,075 persona loan variants and 19 controls passed.** Compared every row’s payment, principal, interest and closing balance, regular EMI, total paid, total interest, last payment, saving, net and cost. Exact payoff month required. Largest absolute difference ₹0.000000123, below ₹0.005. Verified each rendered year block contained the expected rounded sums and closing balance from the tested rows. This checks displayed values, not positions or tap targets. Compare was executed for each input set. The highlight field stores the observed tags. Fewer than two equal-principal plans or complete ties receive no winner. F19 is a fee control.


| ID | Terms | Regular EMI | Interest | Months | Last debit | Saved | End balance |
|---|---|---|---|---|---|---|---|
| F01 | ₹1,000 at 0% reducing for 1 mo | ₹1,000 | ₹0 | 1 | ₹1,000 | ₹0 | ₹0 |
| F02 | ₹1,00,000 at 0% reducing for 3 mo | ₹33,333.33 | ₹0 | 3 | ₹33,333.33 | ₹0 | ₹0 |
| F03 | ₹35,00,000 at 8.5% reducing for 240 mo | ₹30,373.81 | ₹37,89,715.16 | 240 | ₹30,373.81 | ₹0 | ₹0 |
| F04 | ₹35,00,000 at 9% reducing for 240 mo | ₹31,490.41 | ₹40,57,698.03 | 240 | ₹31,490.41 | ₹0 | ₹0 |
| F05 | ₹1,00,00,000 at 9.75% reducing for 611 mo | ₹81,832.96 | ₹3,99,99,938.92 | 611 | ₹81,832.96 | ₹0 | ₹0 |
| F06 | ₹1,50,000 at 12% reducing for 30 mo, +₹1,000/mo, +₹20,000 after EMI 6 | ₹5,812.22 | ₹16,418.83 | 22 | ₹3,362.27 | ₹7,947.68 | ₹0 |
| F07 | ₹1,50,000 at 12% flat for 30 mo, +₹1,000/mo, +₹20,000 after EMI 6 | ₹6,500 | ₹45,000 | 24 | ₹2,500 | ₹0 | ₹0 |
| F08 | ₹1,00,000 at 12% reducing for 12 mo, +₹2,00,000 after EMI 1 | ₹8,884.88 | ₹1,000 | 1 | ₹1,01,000 | ₹5,618.55 | ₹0 |
| F09 | ₹35,00,000 at 8.5% reducing for 360 mo, +₹5,000/mo | ₹26,911.97 | ₹32,81,901.80 | 213 | ₹16,563.76 | ₹29,06,408.09 | ₹0 |
| F10 | ₹1,00,000 at 0% reducing for 24 mo, +₹500/mo, +₹10,000 after EMI 6 | ₹4,166.67 | ₹0 | 20 | ₹1,333.33 | ₹0 | ₹0 |
| F11 | ₹1,50,000 at 12% reducing for 12 mo | ₹13,327.32 | ₹9,927.82 | 12 | ₹13,327.32 | ₹0 | ₹0 |
| F12 | ₹1,50,000 at 15% reducing for 12 mo | ₹13,538.75 | ₹12,464.96 | 12 | ₹13,538.75 | ₹0 | ₹0 |
| F13 | ₹1,50,000 at 8% flat for 24 mo | ₹7,250 | ₹24,000 | 24 | ₹7,250 | ₹0 | ₹0 |
| F14 | ₹1,50,000 at 12% reducing for 30 mo | ₹5,812.22 | ₹24,366.51 | 30 | ₹5,812.22 | ₹0 | ₹0 |
| F15 | ₹1,50,000 at 12% flat for 30 mo | ₹6,500 | ₹45,000 | 30 | ₹6,500 | ₹0 | ₹0 |
| F16 | ₹74,000 at 12% reducing for 24 mo, +₹10,000 after EMI 6 | ₹3,483.44 | ₹7,787.22 | 21 | ₹2,118.48 | ₹1,815.26 | ₹0 |
| F17 | ₹25,000 at 0% flat for 10 mo | ₹2,500 | ₹0 | 10 | ₹2,500 | ₹0 | ₹0 |
| F18 | ₹1,250.75 at 16.5% reducing for 1 mo | ₹1,267.95 | ₹17.20 | 1 | ₹1,267.95 | ₹0 | ₹0 |
| F19 | ₹8,00,000 at 9.5% reducing for 48 mo, fee ₹16,000 | ₹20,098.51 | ₹1,64,728.45 | 48 | ₹20,098.51 | ₹0 | ₹0 |

F02 illustrates the limit of precision. Three transfers of ₹33,333.33 sum to ₹99,999.99. The model clears the balance using thirds internally. The bank may adjust the final transfer. F07 saves time while retaining the full flat interest. F08 caps the oversized payment. Neither payoff rule establishes a lender’s settlement policy.

## Additional checks

- **Q1 · Dealer math.** Ran tests/dealer-quotes.mjs successfully in Node. Also executed quoteMath in paise for 198 offers across 66 profiles. Recomputed principal as price less deposit plus financed fees and outlay as deposit plus EMI stream plus upfront fees. Checked quoted principal using discounted instalments or flat division, including the signed gap. Where a nonnegative implied rate existed, substituted the returned rates back into both equations within ₹0.005. U001 A pays ₹75,984 against ₹76,000. The function returned no nonnegative rate. Source lines 886–904 pause ranking and show the deficit. U083’s hypothetical 12% flat A implies ₹79,071.43, a ₹5,071.43 mismatch. No rate was entered during L2. A mismatch alone cannot identify a charge.
- **X1 · Confirmed parser difference.** Run validAmount and calculate on ₹74,000. Calculator rejects it. Dealer cents returns 7400000. Both accept 74,000 and 1,00,000.50. Both reject 1,2,3. Test currency strings after any fix, including invalid decimal precision.
- **E1 · Export internals.** Regenerated F06 and F09 directly with pdf and workbook. PyMuPDF read 1 and 7 pages and found total and last-payment strings. openpyxl read all four money columns for 22 and 213 rows within half a paisa plus floating-point tolerance. The source builds filenames from schedule keys and omits the custom offer name from document data. These checks used generated bytes separately from the L3 downloads. Print clipping, every PDF cell and native Excel rendering remain unverified.
- **S1 · Retention.** Source sets remember false initially, restores stored consent, keeps pinned plans separately and explains retained history in the private-mode prompt. Dealer edits show an unsaved message for existing records. Clean first launch, private-mode transitions and storage failures need device testing.
- **S2 · PWA.** Manifest declares standalone mode and 192/512 icons. Ran sw.js install, activate and fetch handlers in Node with in-memory cache and mocked responses. Offline after install returned the cached sentinel, online returned fresh HTML, offline again returned the refreshed sentinel. A local Chromium launcher pointed to a missing executable. The cloud browser did not expose installation, network emulation or viewport resizing. CSS has narrow-screen rules at 370 and 420 px. Device responsiveness, installation, real offline navigation and upgrades remain unverified.

## Repeat the checks

Use the linked revision. Run the dealer test with Node. For every users and controls entry, map inputs via inputOrder in TEST_DATA.json, load each set from a clean calculator, apply extra fields in Prepay and read With prepayments where applicable. Compare each result to its paired reference using the tolerance above. Pass dealer monetary inputs to quoteMath multiplied by 100. The JSON preserves inputs and results. The temporary test harness is outside this seven-file report.
