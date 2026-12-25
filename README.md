# LoanLens — EMI calculator

[Open LoanLens](https://goutham009-gk.github.io/emi-calculator/) · [Project guide](docs/PROJECT_GUIDE.md)

LoanLens is an installable, mobile-first loan planner for India. It runs in your browser without a login or backend.

**EMI updates automatically** as you change the loan amount, annual rate, tenure or interest method. Valid inputs immediately refresh the repayment total and principal–interest chart.

## Dealer quotes

Open **Dealer quotes** to compare up to three EMIs for one purchase. Set a default down payment, override it per dealer and include any known financed or upfront fees. See total outlay and implied rates. Enter the lender’s rate and method to investigate a difference in the amount financed. A difference alone cannot establish an undisclosed charge.

Name and save a comparison locally, then open it from **Saved comparisons** to edit, update, duplicate under a new name or delete it. Private mode hides saved comparisons and disables saving. Unsaved changes disappear on reload or private mode change.

## V5 · Offers and fees

Enter an optional processing fee in rupees. LoanLens assumes it is deducted once at disbursal. Net cash equals principal minus fee. Borrowing cost equals interest plus fee, without an APR adjustment. EMI and schedule payments exclude this upfront deduction. The rate explanation uses the current inputs to compare both methods before prepayments.

Prepay updates automatically. **View schedule** opens the revised payments. Regular EMI and final payment appear to two decimal places. Calculations use unrounded amounts.

## Safeguards

- Enter 150000, 1,50,000 or 150,000. Invalid grouping such as 1,5 stays visible for correction. Amounts accept up to two decimal places.
- On **Schedule**, Save, PDF, Excel and Share use the selected loan. Changing calculator inputs returns Schedule to the current calculation. On other screens Save uses the calculator.
- Choose **Go private** before entering details to pause loan history and hide named saves. Entering and leaving private mode resets inputs and undo after confirmation. Existing history remains on this device. The private flag lasts for the tab when session storage is available. Downloads and shared copies can persist.

## Try a comparison

1. In **Calculator**, choose **Reducing balance** or **Flat rate** and enter the loan details. Use **Lock** to keep them fixed while experimenting.
2. In **Compare**, tap **+ Add plan** to capture the original loan.
3. In **Prepay**, enter a monthly extra, a one-time amount after a chosen EMI, or both. Review the revised payoff term and total.
4. Return to **Compare** and add the revised plan. Name and compare up to three plans.
5. Choose **View schedule** on a card to inspect monthly payments and expandable yearly totals.

## Save, export and share

- **Saved & history** lets you name, restore and delete loans. Automatic history starts off for new users. Existing settings are retained. When enabled, history keeps up to 20 distinct calculations and reopens the latest one. You can disable it or clear history separately.
- **Schedule** lets you select the original loan, the prepayment scenario or a comparison plan. Download the full schedule as PDF or Excel (.xlsx), or preview and share a summary using the device share menu or Copy.

Saved data stays in this browser on this device. Clearing site data removes it. Comparison cards persist independently of history. Remove them individually. Private comparisons disappear on exit.

Flat-rate prepayments assume all contracted interest remains payable. Reducing-balance prepayments keep the EMI fixed and reduce outstanding principal.

## Publish with GitHub Pages

1. Open repository **Settings → Pages**.
2. Set **Build and deployment → Source** to **Deploy from a branch**.
3. Select branch `main` and folder `/(root)`, then Save.
4. Wait for the deployment. The expected site URL is:
   `https://goutham009-gk.github.io/emi-calculator/`
5. Open the URL in Android Chrome → ⋮ → **Add to Home screen** or **Install app**.

### Updating an installed app

If Prepay still shows **Check savings**, save any work you want to keep, connect to the internet and open [LoanLens](https://goutham009-gk.github.io/emi-calculator/). Reload once, then fully close and reopen the installed app. An older service worker may serve the previous screen during the first visit. In V5, entering an extra payment updates savings immediately and **View schedule** appears below the results.

Avoid clearing site data or reinstalling to force an update. You could lose locally saved loans, history and comparison offers.

A first online visit is required. After the service worker caches the calculator, it can reopen offline, including from links with query parameters.

## Important

This is an estimation tool, not a lender quote. Actual repayments can differ because of processing fees, insurance, taxes, payment dates, rounding, prepayment rules and lender-specific calculations.
