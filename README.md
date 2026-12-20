# EMI Calculator

A responsive, installable EMI calculator for estimating loan repayments in India.

## Features

- Reducing-balance EMI and flat-rate EMI calculations.
- Loan amount, annual interest rate, years and additional months.
- Indian number formatting (for example, ₹1,50,000).
- Monthly EMI, principal, total interest, total repayment and tenure.
- Visual principal/interest split.
- Optional extra monthly principal payment estimate for reducing-balance loans.
- Explicit **Calculate EMI** button and reset action.
- Android-installable PWA with app-shell caching for offline use after first load.
- No backend, login or external API required.

## Calculation notes

- Reducing-balance EMI uses the standard monthly amortization formula.
- Flat-rate interest is calculated on the original principal for the full loan tenure.
- Flat and reducing rates are not directly comparable; a flat rate usually has a higher effective cost.
- Extra-payment results are estimates and assume monthly extra payments reduce principal while regular EMI remains unchanged.

For formulas, test cases, limitations and future plans, see [the Project Guide](docs/PROJECT_GUIDE.md).

## Publish with GitHub Pages

1. Open repository **Settings → Pages**.
2. Set **Build and deployment → Source** to **Deploy from a branch**.
3. Select branch `main` and folder `/(root)`, then Save.
4. Wait for the deployment. The expected site URL is:
   `https://goutham009-gk.github.io/emi-calculator/`
5. Open the URL in Android Chrome → ⋮ → **Add to Home screen** or **Install app**.

## Important

This is an estimation tool, not a lender quote. Actual repayments can differ because of processing fees, insurance, taxes, payment dates, rounding, prepayment rules and lender-specific calculations.
