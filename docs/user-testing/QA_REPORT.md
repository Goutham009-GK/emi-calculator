# Evidence log | LoanLens V4

24 December 2026 · [Live site](https://goutham009-gk.github.io/emi-calculator/) · [Source](../../index.html) · index blob `9dbd9e2b5c8690335b6e6300c1ddec5cef386781`. The deployed UI was exercised separately. Byte identity with the hosted asset was not established.

## B · Live desktop Chrome

- **B1** Default ₹1,50,000 at 12% for one year showed ₹13,327 EMI and ₹1,59,928 total. ₹5L populated 5,00,000. Undo restored 1,50,000. Lock disabled inputs and sliders. Unlock allowed edits. Typing `1,5` then changing theme normalized the principal to ₹15. Both theme controls toggled. Malformed grouping is silently stripped. This does not establish what amount a person intended.
- **B2** Added the default, 12% flat for 12 months and 15% reducing for 18 months using the extra months field. Third total ₹1,68,439. Plan 1 showed lowest interest, ₹8,511 below the highest. Add disabled after three. This ranking excludes fees.
- **B3** Reset, then ₹5,000 monthly plus ₹30,000 after EMI 4. Five months and ₹3,930 saved. Month four paid ₹48,327 including ₹990 interest, leaving ₹51,674. Year 1 and total both ₹1,55,998, ending ₹0.
- **B4** Saved & history showed name entry, Save and Restore controls. No named data added to the live account. Browser persistence across restarts remains unverified.
- **B5** PDF and Excel each emitted a Chrome download event. Share preview included seven months, ₹5,998 interest and Copy. Nothing transmitted.

## T · Independent technical checks

- **T1** Node executed the repository EMI expression and schedule function. Python Decimal (80 digits) independently used monthly r = annual percent / 1200, reducing EMI = P r (1+r)^n / ((1+r)^n − 1), zero rate P/n, flat interest P r n and flat EMI (P + interest)/n. Each month accrue opening balance × r, subtract payment less interest from principal, cap at payoff. Add extras from month one and lump after the specified EMI. Flat principal equals payment / (1 + r n), capped at outstanding principal. This mirrors the assumption of full flat interest. No fees, rebates or monthly paise rounding.
- Compared EMI, each payment including final, principal, interest, closing balance, total interest, total paid and savings with tolerance ₹0.005 and exact term. **215/215 passed** (10 boundary/reference cases and 205 scenario runs, including repeated inputs). Maximum absolute error below ₹0.000004. This validates arithmetic under these assumptions only. F01 displayed EMI × 12 falls ₹4 below displayed total because of independent rounding.
- **T2** Local execution with mock DOM and storage checked navigation, saved comparison state, restoration of combined extras and a 20-entry history cap. Selecting Plan 1 (₹1,50,000), editing principal to ₹35,00,000 and recalculating left selectedLoan() at ₹1,50,000 and currentLoan() at ₹35,00,000. Export uses the former and Save uses the latter. The selection is explicit but easy to overlook. Real confusion remains hypothetical.
- **T3** Separate local runs of the same export functions produced 36 and 611 month files. PyMuPDF read 2 and 20 pages with totals ₹1,79,357.27 and ₹9,18,602.66. Openpyxl read both closing balances as zero. These were separate from the browser download events.
- **T4** Static inspection only. Manifest declares standalone mode and 192/512 icons. Worker v10 precaches root and shell assets and matches exact requests. A query URL may miss offline. Range limits and handle-only pointer logic exist. Physical dragging, small-screen layout, installation, airplane-mode reopening, native WhatsApp, OS file handling and actual named save/delete need device testing.

## Reference cases

Each input lists principal, annual percent, months, flat flag, monthly extra, lump, and EMI number. Full precision comparisons precede displayed rounding.

|ID|Input|EMI|Interest|Final payment|Months|Savings|
|---|---|---|---|---|---|---|
|F01|[150000, 12, 12, False, 0, 0, 1]|13327.32|9927.82|13327.32|12|0.0|
|F02|[150000, 12, 12, False, 5000, 30000, 4]|13327.32|5997.75|16033.84|7|3930.07|
|F03|[150000, 12, 12, True, 0, 0, 1]|14000|18000|14000|12|0|
|F04|[150000, 12, 12, True, 5000, 0, 1]|14000|18000|16000.0|9|0|
|F05|[100, 0, 3, False, 0, 0, 1]|33.33|0|33.33|3|0.0|
|F06|[999.99, 19, 1, False, 0, 0, 1]|1015.82|15.83|1015.82|1|0.0|
|F07|[100000000, 8.75, 611, False, 0, 0, 1]|737878.97|350844049.03|737878.97|611|0.0|
|F08|[10000, 0, 24, True, 0, 99999, 2]|416.67|0|9583.33|2|0.0|
|F09|[3500000, 8.5, 240, False, 0, 500000, 12]|30373.81|2313323.2|28279.71|175|1476391.96|
|F10|[150000, 12, 12, False, 5000, 0, 1]|13327.32|7298.67|10680.13|9|2629.15|
