# EMI Calculator — Project Guide

## 1. Purpose

A lightweight, mobile-first EMI calculator for estimating repayments on loans commonly offered in India. It is a client-side Progressive Web App (PWA), so calculations happen in the browser and no account or backend is required.

## 2. Current features

- Loan principal entered in INR, with Indian digit grouping.
- Annual interest rate input, including decimal rates.
- Tenure entered as years plus additional months.
- Two calculation modes:
  - **Reducing balance:** interest is calculated on the outstanding principal.
  - **Flat rate:** interest is calculated on the original principal for the full tenure.
- Displays estimated monthly EMI, principal, total interest, total repayment and tenure.
- Visual principal-versus-interest split.
- Optional extra monthly principal payment estimate in reducing-balance mode.
- Explicit **Calculate EMI** action; changing inputs does not automatically refresh the result.
- Reset to the default example values.
- Installable on Android and supports app-shell caching for offline use after the first successful load.

## 3. Calculation logic

Let:

- (P) = principal / loan amount
- (R) = annual interest rate in percent
- (r = R / 1200) = monthly interest rate as a decimal
- (n) = total number of monthly instalments

### Reducing-balance EMI

For a non-zero monthly rate:

`EMI = P × r × (1+r)^n / ((1+r)^n - 1)`

For a zero-interest loan:

`EMI = P / n`

Total repayment is `EMI × n`; estimated interest is total repayment minus principal.

### Flat-rate EMI

`Total interest = P × (R / 100) × (n / 12)`

`EMI = (P + Total interest) / n`

Flat-rate and reducing-balance rates are not directly comparable: a flat rate generally results in a higher effective borrowing cost for the same stated annual percentage.

### Extra monthly payment estimate

For reducing-balance mode, the calculator simulates monthly interest and payments using the regular EMI plus the entered extra amount, reducing the outstanding balance until it is paid off. It reports an estimated payoff duration and total paid. This is an illustrative estimate, not a lender amortization schedule.

## 4. Example test case

Inputs: principal ₹1,50,000, annual rate 12%, tenure 1 year, reducing-balance mode.

Expected approximate result:
- Monthly EMI: ₹13,328
- Total repayment: approximately ₹1,59,9xx
- Total interest: approximately ₹9,9xx

The displayed values are rounded to whole rupees. Use this as a smoke test rather than a lender quote.

## 5. Technology and repository structure

- `index.html`: user interface, styling and calculation logic.
- `manifest.webmanifest`: installable PWA metadata.
- `sw.js`: service worker and app-shell cache.
- `icon.svg`: app icon.
- Hosting: GitHub Pages (static hosting).
- No backend, database, login, analytics or third-party API is required.

## 6. Publish and install

1. Open the repository's **Settings → Pages**.
2. Set source to **Deploy from a branch**.
3. Select `main` and `/(root)`, then save.
4. Open the published GitHub Pages URL after deployment completes.
5. On Android Chrome, open **⋮ → Add to Home screen** or **Install app**.

## 7. Known limitations and cautions

- Results are estimates and may differ from a lender's official schedule because of fees, insurance, taxes, payment dates, rounding and lender-specific rules.
- The calculator does not model processing fees, prepayment penalties, changing rates, moratoriums, missed payments, balloon payments or lender-specific compounding.
- Flat-rate calculations are a simplified comparison and should not be treated as an APR disclosure.
- Extra-payment payoff estimates assume the extra amount is applied to principal monthly and that the regular EMI remains unchanged.
- The service worker caches the app shell; a first visit still requires network access.

## 8. Potential future improvements

- Month-by-month amortization schedule and downloadable CSV/PDF.
- Processing fee and other charges in total borrowing cost.
- One-time prepayment and changing monthly extra-payment scenarios.
- Side-by-side comparison of two loan offers.
- Input validation and clearer warnings for unrealistic loan terms.
- Automated calculation tests for zero interest, short tenure, flat rate and extra-payment edge cases.
