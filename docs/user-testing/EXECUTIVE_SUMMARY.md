# LoanLens · Public release decision

24 December 2026 · **Synthetic study, zero participants.** Scenarios, comments, intent and scores are authored. Only calculations were replayed for every profile. [QA](QA_REPORT.md) separates live interactions, code tests and untested hypotheses.

**Keep a limited beta while closing three trust gaps.** LoanLens is useful for fixed monthly estimates. A borrower needs to understand the cash received, reconcile savings and control which figures reopen on a shared screen.

## What would keep people using it?

Live EMI changes, three-way comparison and a schedule that shows the final debit form a practical sequence. In live Chrome, switching ₹1,50,000 for one year from 12% to 15% moved EMI from ₹13,327 to ₹13,539. Adding ₹1,000 monthly and ₹10,000 after EMI 3 at 12% shortened repayment to 11 months.

**Simulated only** · 7.56/10 overall, 92 of 100 would reuse and 74 would recommend under the study scoring rules. Compare led with 29 primary mentions, followed by Schedule with 24. Net proceeds and multiple windfalls each accounted for 12 assigned concerns. These counts describe the scenarios chosen.

## What could stop adoption?

- **Cost versus cash.** In U056 the 12% offer has a lower EMI. A ₹3,000 fee leaves ₹1,47,000 in hand and makes it ₹462.86 more expensive than the fee-free 15% offer. Show both net amounts beside the ranking.
- **Trust in savings.** Live rounded totals suggest ₹1,528 saved. Full precision supports ₹1,527.36. Show paise together and distinguish the base EMI from the debit including extras.
- **Privacy and fit.** Ask before automatic recall. Make flat no-rebate and immediate repayment assumptions visible before a borrower relies on them.

## Release evidence

All 205 scenario plans and 17 controls matched an independent monthly model within half a paisa. Live checks covered selected interactions and download events. Real-phone responsiveness, installation, cold offline recovery and external sharing remain open. Validate these before wider promotion. No production code was changed.

[QA and controls](QA_REPORT.md) · [Analysis and issues](PRODUCT_ANALYSIS.md) · [Roadmap](IMPROVEMENT_ROADMAP.md) · [100 journeys](USER_PERSONAS.md) · [100 responses](USER_FEEDBACK.md) · [JSON](TEST_DATA.json)
