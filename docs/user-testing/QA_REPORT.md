# LoanLens · Verification record

25 December 2026 · **Simulated panel, zero human participants.** All opinions, ratings and intentions are hypothetical. [QA](QA_REPORT.md) distinguishes live interactions, code tests and unverified device behaviour.

[Published app](https://goutham009-gk.github.io/emi-calculator/) · [Pinned build](https://github.com/Goutham009-GK/emi-calculator/tree/cf4391c59eb7bcf1ac75e78a325e96fbcb22b9df). Live checks sampled public Chrome behaviour independently of source tests. Deployment byte equality was not established.

## Live browser checks

- **Q1 · Dealer quotes.** Enter ₹1,04,000 with the currency symbol and ₹30,000 down. Offer A at ₹7,380 × 12 showed 19.68% flat and 34.53% reducing. Entering a hypothetical 12% flat rate produced ₹79,071.43 implied principal and ₹5,071.43 above assumed financing. Add ₹5,000 financed to A and the gap falls to ₹71.43. Add ₹6,000 upfront to A only, enter B at ₹5,230 × 18 and C at ₹4,110 × 24. B wins at ₹1,24,140 against ₹1,24,560 and ₹1,28,640. Add offer disabled at three. Fees and quoted rates are invented controls.
- **Q2 · Shortfall.** Change C to ₹3,000 × 24. The app pauses ranking and suggests checking a subsidy or final lump sum. Clear all returns one blank A. No exact shortfall in the warning. U001 independently models a smaller shortfall of ₹16 on ₹76,000 over 48 payments of ₹1,583.
- **L1 · Entry.** Existing ₹1,50,000 flat 8% over two years showed ₹7,250. ₹5L then ArrowRight produced 5,10,000. Undo restored 5,00,000. Lock disabled amount. Unlock, select reducing and enter ₹1,50,000 at 12%, two years plus six months. EMI immediately showed ₹5,812.
- **L2 · Prepay.** Add ₹1,000 monthly and ₹10,000 after EMI 3. Six months saved, regular payment ₹6,812, last ₹1,199.40. Go to schedule and next year. Months 13–24 appeared. Expand Year 2 to see ₹71,691 principal, ₹4,443 interest and zero balance, independently confirmed by row sums ₹71,690.94 and ₹4,442.85. Last row showed ₹1,199 paid, ₹1,188 principal and ₹12 interest. The rounded parts exceed payment by ₹1. Exact split in X1.
- **L3 · Compare.** Three previously stored ₹1,50,000 cards reopened. 12% reducing for 12 months ranked ₹14,072.18 below the highest cost against 15% reducing for 12 months and 8% flat for 24 months. Fourth addition disabled. No new main comparison cards added during this run.
- **L4 · Local state.** History was enabled in this browser. Switched to dark and saved “QA 30 month check” with extras. On reload, dark theme, loan name and 30-month terms persisted. Switched back to light. A QA record and recent calculations remain in the test browser. Private isolation, deletion and restore controls were not exercised.
- **L5 · Distribution.** PDF and Excel both triggered downloads for L2. Share preview included both extras, original 30 months, payoff at 24 and cost ₹17,880.39. No external send or clipboard test.

## Independent dealer validation

63/63 calculations passed. The 20 dealer scenarios each supplied three offers, plus three controls for financed and upfront fees, a shortfall and zero interest. Node ran quoteMath from the pinned source and the repository’s dealer-quotes.mjs tests. Python checked integer cash flows, recovered the financed amount by discounting each reducing payment or dividing instalments by the flat multiplier, checked the gap to half a paisa, and replayed implied rates to a final residual below half a paisa where payments covered principal. Cash price minus deposit plus financed fees gives assumed principal. Total outlay includes deposit, instalments and upfront fees. Neither implied annual rate is APR.

**Q3 · Source review.** One deposit applies to all offers. Drafts live in the dialog and are cleared on reload or mode change. The gap message applies even to small nonzero differences. No direct evidence of an undisclosed fee follows from an EMI alone.

## Independent tests

**303/303 matched** across 205 repeat plans, 80 additional sensitivity tests and 18 controls including overlaps. Compared 13,856 monthly rows. Largest absolute difference 0.000003755 INR. Required exact term and errors below ₹0.005. These checks cover model behaviour under the stated assumptions.

Reproduction from [TEST_DATA.json](TEST_DATA.json) and pinned index.html

1. Read inputOrder, reference and users[].inputs and users[].followUp.input. Run the unchanged EMI expression at line 405 and schedule at lines 273–295 in Node 24. Pass annual percent, integer months, mode, EMI, recurring extra, lump and its EMI number. Use the fee separately as in calculate. This bypasses parsing, DOM and storage. Fee-adjusted fields in this harness are derived from model outputs.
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
F18 | ₹1,50,000 | 12% R | 30 | 1000 / 10000 @ 3 / 0 | 5812.22 | 17880.39 | 167880.39 | 6486.12 | 24 | 1199.40 | 0 | Pass

**R · Reconciliation.** F11 saves ₹1,527.36 to paise, displayed as ₹1,527. Subtracting ₹1,58,400 from ₹1,59,928 gives ₹1,528. The schedule explains separate rounding. Prepay needs the same context. A second example is the last workbook row where ₹5,076.52 + ₹50.77 exceeds ₹5,127.28 by one paisa. No interest error established.

**X1 · Export check.** Ran pinned PDF and workbook generators separately for F18. pdftotext extracted total ₹1,67,880.39 and interest ₹17,880.39. openpyxl yielded final payment ₹1,199.40, principal ₹1,187.52, interest ₹11.88 and zero balance. These are regenerated files. The live download bytes and mobile viewers were not inspected. Export naming uses selection keys and omits the deal title.

**I1 · Input harness.** validAmount accepted 1,50,000 and 1.50, rejected 1,5,000, 1,500,00, −1 (ASCII minus) and ₹1,50,000. A mocked 316px track at ₹1,50,000 ignored a drag from x=160 to 180. Starting at x=12, moving 6px produced no input, 12px produced one. Handler guards 22px around thumb and 9px horizontal motion. This can prevent accidental scrolling edits. Test discoverability on touch before changing it.

**W1 · Offline harness.** Executed sw.js with mocked cache containing index.html and throwing fetch. Root, root with query and index used cache, unrelated navigation passed through. Simulated HTTP 502 also fell back. Manifest declares standalone and 192/512 icons. No verification of browser installation, actual cache population, update from previous worker or Android 502 recovery. Local Chromium launcher lacked its executable. Live browser lacked device and offline emulation. CSS breakpoints at 370, 500, 720 and 860px are source evidence only.

**C1 and S1 · Source review.** compare() ranks equal principal by interest plus fee rounded to paise. Net payout can differ. The cards expose remove and schedule, with no inline revision. calculate() provides a worked example and assumes no flat rebate. History defaults on, queueRecent waits 1.1 seconds, private mode keeps existing history and hides the library. A stored estimate is a shared-screen risk. No cross-device disclosure was established.

## Residual limits

Rate and tenure slider gestures, invalid fees, mobile keyboard overlap, screen readers, install, cold offline use and updates remain unverified. Physical devices were unavailable. This fixed-period model excludes lender-specific dates, floating resets, deferred starts and closure penalties. No lender statements were checked.
