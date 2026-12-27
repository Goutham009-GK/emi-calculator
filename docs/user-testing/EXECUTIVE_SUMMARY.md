# LoanLens · 500-profile release decision

27 December 2026 · **500 simulated profiles, zero human participants.** All opinions, ratings and intentions are synthetic. [Evidence and limitations](QA_REPORT.md) · [Study overview](EXECUTIVE_SUMMARY.md)

**Recommendation · Continue with a limited pilot.** Keep the fast EMI calculation and saved dealer quotes. Show whether the cheapest offer both funds the purchase and fits the monthly budget before investing in more features.

## Results and limits


| Simulated measure | Original 100 | Additional 400 | All 500 |
|---|---|---|---|
| Ease | 7.50 | 7.42 | 7.43 |
| Design | 7.97 | 7.99 | 7.98 |
| Clarity | 7.28 | 7.58 | 7.52 |
| Usefulness | 7.95 | 7.61 | 7.68 |
| Mobile | 7.16 | 7.41 | 7.36 |
| Overall | 7.65 | 7.61 | 7.61 |
| Reuse | 93 (93%) | 353 (88.25%) | 446 (89.2%) |
| Recommend | 77 (77%) | 291 (72.75%) | 368 (73.6%) |

The first 100 profiles are unchanged. The additional 400 use distinct loan inputs and a rule-based questionnaire. Favourite features, scores and intentions depend on the assigned tasks and scoring rules. A larger simulation expands coverage and cannot establish real adoption or a trend.

## Evidence behind the recommendation

- **New execution on unchanged source.** All 1,075 persona loan variants plus 19 controls matched the independent calculation within half a paisa. All 198 dealer offers passed the specified checks. Calculator still rejects the leading ₹ accepted by Dealer quotes. The earlier live Chrome observations are retained separately. Real-device installation, offline restart and native sharing remain open.
- **Adoption risk.** In 19 of 48 deliberately constructed fee exercises the lowest-cost option left a funding gap. U108 needed another ₹4,380. In 47 of 53 deliberately tight budget exercises the cheapest plan exceeded the assigned ceiling. These are examples of constraints that affect decisions, not prevalence estimates.
- **Reasons to return.** Schedule (124), Compare (118) and Dealer quotes (66) led the simulated favourites. They help borrowers check the final debit, reconsider a revised quote and compare total outlay with monthly burden.
- **Development priorities.** Fix currency paste, explain payment timing and fee assumptions and verify mobile behaviour first. Then test in-place editing (63 profiles), multiple windfalls (58) and calendar dates (54). Observe real borrowers explaining the bike plans, identifying the cash shortfall and revising one saved plan unaided.

[Personas](USER_PERSONAS.md) · [Individual responses](USER_FEEDBACK.md) · [Technical evidence](QA_REPORT.md) · [Analysis and issues](PRODUCT_ANALYSIS.md) · [Roadmap](IMPROVEMENT_ROADMAP.md) · [Structured data](TEST_DATA.json)
