# LoanLens — Project guide

[Open the calculator](https://goutham009-gk.github.io/emi-calculator/) · [README](../README.md)

## Dealer quotes · Reverse EMI

Open **Dealer quotes** in Calculator or **Compare dealer EMIs** in Compare. Enter one on-road cash price and a default down payment. Add up to three offers. Each accepts a dealer name and an optional deposit override. A blank override inherits the default. Enter 0 for no deposit. **View breakdown** jumps to results.

The lowest total outlay includes the actual down payment, all equal monthly payments and separate upfront fees. The spread shows the difference from the most expensive offer. If payments fall short, verify the indicated amount with the dealer. A subsidy, advance payment or special last debit needs separate confirmation. Incomplete offers and shortfalls pause ranking.

**Save comparison** keeps a named set of offers on this browser under `loanlens.dealer.v1`. Open **Saved comparisons** to load or delete a set. Edit in place and choose **Update saved** or change the name and choose **Save as new**. A new comparison clears the form while preserving saved sets. Deleting a saved copy leaves the current working inputs visible. Unsaved inputs disappear on reload or private mode changes. Private mode hides saved sets and prevents new dealer saves. Local storage is accessible to others using this browser profile.

Financed fees increase assumed principal. Upfront fees only affect outlay. Exclude items already included in the price. With monthly EMI E, n payments and principal P, annual flat percent is 1200 × (En − P)/(Pn). The reducing estimate solves the ordinary annuity by bisection and annualises the monthly rate by multiplying by 12. Neither is an APR disclosure.

Enter an optional quoted annual percentage and method to infer principal. For monthly rate r, flat principal is En/(1+rn), reducing principal is E × (1−(1+r)^−n)/r, and both use En at zero. The signed gap compares inferred and assumed principal. Verify any difference against the lender's fee breakdown, payment dates and Key Facts Statement. It does not confirm hidden charges.

Run `node tests/dealer-quotes.mjs` from the repository root for calculation checks.

## V5 · Offers and fees

Enter an optional processing fee in rupees. LoanLens assumes it is deducted once at disbursal. Net cash equals principal minus fee. Borrowing cost equals interest plus fee, without an APR adjustment. EMI and schedule payments exclude this upfront deduction. The rate explanation uses the current inputs to compare both methods before prepayments.

Prepay updates automatically. **View schedule** opens the revised payments. Regular EMI and final payment appear to two decimal places. Prepay shows both totals and savings to paise. Calculations use unrounded amounts, so separately rounded values can differ slightly.

## Safeguards

- Enter 150000, 1,50,000 or 150,000. Invalid grouping such as 1,5 stays visible for correction. Amounts accept up to two decimal places.
- On **Schedule**, Save, PDF, Excel and Share use the selected loan. Changing calculator inputs returns Schedule to the current calculation. On other screens Save uses the calculator.
- Choose **Go private** before entering details to pause loan history and hide named saves. Entering and leaving private mode resets inputs and undo after confirmation. Existing history remains on this device. The private flag lasts for the tab when session storage is available. Downloads and shared copies can persist.

## 1. Calculator

**The EMI recalculates automatically on input.** Enter a positive INR amount, annual rate (0–100%), years (0–50) and additional months (0–11). The total term must be at least one month. Invalid inputs clear the estimate and display a validation message.

Choose **Reducing balance** or **Flat rate**. Type exact values, use a quick amount button or drag a slider handle horizontally. Tap the chart to switch between principal and interest percentages. **Lock** freezes loan details while allowing prepayment experiments. Unlock to use **Undo** or **Reset calculator**.

## 2. V3 and V3.1 workflows

Switching between the four bottom tabs preserves inputs. Outside Calculator, expand the loan summary to review the original estimate.

### Prepay

Enter a monthly extra starting with the first payment, a one-time extra after a numbered EMI, or both. The estimate updates as you edit. Use **View schedule** to inspect the result. Review the original and revised terms, total paid, interest saved and final payment.

### Compare

Tap **+ Add plan** before entering extras to capture the baseline. Change the loan or prepayment inputs, then add another plan. Each card retains its own values. Enter an optional unique name. For equal principals, the lowest interest plus processing fee is highlighted when costs differ. When fees differ on equal principals, each card calls out the cash received after the deduction. Remove a card to free one of the three slots. Cards persist locally under `loanlens.offers.v5` separately from history. Private mode hides these and discards temporary offers on exit.

### Schedule

Use the selector or a card’s **View schedule** shortcut. Each row shows payment, principal, interest and remaining principal. An asterisk marks a one-time payment. Arrows move through 12-month blocks. The total covers the whole loan. Expand a year for its totals and a shortcut to its months.

## 3. V4 storage and exports

| Control | Behaviour |
| --- | --- |
| Saved & history → Save | On Schedule, save the selected plan. Elsewhere save the current calculator inputs and extras. |
| Restore / Delete | Restore inputs to Calculator or Prepay, or confirm deletion of one entry. |
| Remember my last 20 calculations | Off for new users. Existing browser preferences are retained. Repeated inputs move to the top. The latest calculation reopens on launch. Turning this off stops automatic recording and restoration. |
| Clear history | Removes recent calculations while preserving named loans. Delete named loans separately. |
| Schedule → PDF / Excel | Downloads every month of the selected plan, including totals, as a PDF or .xlsx workbook. |
| Schedule → Share | Preview a summary. Choose WhatsApp from the device share menu if available, or use Copy. |

LoanLens stores named loans, history and the remember setting in browser local storage under `loanlens.v4`. There is no account sync. Clearing site data erases local saves. On shared devices, disable automatic history and remove stored entries. Exported files remain separate.

## 4. Calculation logic

The formula variables are below.

- (P) = principal / loan amount
- (R) = annual interest rate in percent
- (r = R / 1200) = monthly interest rate as a decimal
- (n) = total number of monthly instalments

### Reducing-balance EMI

For a non-zero monthly rate:

`EMI = P × r × (1+r)^n / ((1+r)^n - 1)`

For a zero-interest loan:

`EMI = P / n`

Before prepayments, total repayment is `EMI × n`. Estimated interest is total repayment minus principal.

### Flat-rate EMI

`Total interest = P × (R / 100) × (n / 12)`

`EMI = (P + Total interest) / n`

Flat-rate and reducing-balance rates are not directly comparable: a flat rate generally results in a higher effective borrowing cost for the same stated annual percentage.

### Prepayment assumptions

Reducing-balance interest accrues on outstanding principal. Extra payments reduce principal while the regular EMI stays fixed. Flat-rate simulations retain full contractual interest and allocate each payment proportionally between principal and interest. This can shorten the term with zero interest savings. Both models cap payments at the amount due and stop at payoff.

## 5. Checks after a change

Use ₹1,50,000 over 12 months. Change the rate or method and verify the results update immediately.

| Method | Annual rate | EMI | Interest | Total |
| --- | ---: | ---: | ---: | ---: |
| Reducing balance | 12% | ₹13,327 | ₹9,928 | ₹1,59,928 |
| Flat rate | 12% | ₹14,000 | ₹18,000 | ₹1,68,000 |
| Either | 0% | ₹12,500 | ₹0 | ₹1,50,000 |

The app rounds displayed figures independently. The first example uses an unrounded EMI of about ₹13,327.3183 to compute the total.

- Add ₹5,000 monthly at 12%. Both plans should end in month 9. Reducing balance saves about ₹2,629 in interest and flat rate saves ₹0.
- Save a named plan and reload. Verify that it restores correctly and normal comparison cards persist.
- Export a multi-year schedule in both formats. Check the last month, zero closing balance and full-term totals against the selected plan.

## 6. Technology and repository structure

- `index.html`: user interface, styling and calculation logic.
- `manifest.webmanifest`: installable PWA metadata.
- `sw.js`: service worker and app-shell cache.
- `icon.svg`, `lens-192.png` and `lens-512.png` provide icon assets.
- Hosting: GitHub Pages (static hosting).
- No backend, database, login, analytics or third-party API is required.

## 7. Publish and install

1. Open the repository's **Settings → Pages**.
2. Set source to **Deploy from a branch**.
3. Select `main` and `/(root)`, then save.
4. Open the published GitHub Pages URL after deployment completes.
5. On Android Chrome, open **⋮ → Add to Home screen** or **Install app**.

### Updating an installed app

If Prepay still shows **Check savings**, save any work you want to keep, connect to the internet and open [LoanLens](https://goutham009-gk.github.io/emi-calculator/). Reload once, then fully close and reopen the installed app. An older service worker may serve the previous screen during the first visit. In V5, entering an extra payment updates savings immediately and **View schedule** appears below the results.

Avoid clearing site data or reinstalling to force an update. You could lose locally saved loans, history and comparison offers.

### Offline behaviour and release checks

The v15 service worker in [sw.js](../sw.js) tries the network first for the app root and `index.html`, including URLs with query strings. It stores successful, non-redirected HTML responses under one cached index key. If the request fails, times out after five seconds or returns unsuitable content, the worker tries that cached copy. Icons and the manifest use a cache-first strategy. An already open screen needs a new navigation to show changed HTML.

Before release, test on a device with the previous version installed.

1. Save a test loan and comparison offer. Reopen online and confirm the new Prepay screen and both saved records.
2. Once the new worker is active, go offline. Reopen the root, `?v=5.0.1` and `index.html?x=1`. Verify that the calculator loads and updates.
3. Reconnect and reload. Confirm that saved records remain available. A query parameter is a test case, not a release identifier.

## 8. Known limitations and cautions

- Results are estimates and may differ from a lender's official schedule because of fees, insurance, taxes, payment dates, rounding and lender-specific rules.
- Outside Dealer quotes, the calculator does not model financed fees. The app does not model prepayment penalties, changing rates, moratoriums, missed payments, balloon payments or lender-specific compounding.
- Flat-rate calculations are a simplified comparison and should not be treated as an APR disclosure.
- The service worker caches the app shell. A first visit still requires network access.

