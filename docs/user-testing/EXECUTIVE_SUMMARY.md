# LoanLens · Public release decision

27 December 2026 · **100 simulated profiles, zero human participants.** All opinions, ratings and intentions are synthetic. [Evidence and limitations](QA_REPORT.md) · [Study overview](EXECUTIVE_SUMMARY.md)

**Recommendation · Run a limited pilot before wider promotion.** Borrowers can use LoanLens to turn a monthly quote into a total cash commitment and to explore early repayment. The remaining risk is that a correct estimate can answer the wrong question.

## What the evidence supports

- **Live Chrome.** The bike example put a ₹1,04,000 cash price and ₹30,000 deposit into context. The ₹7,380 × 12 plan cost ₹1,18,560 overall. The ₹4,110 × 24 plan cost ₹1,28,640. Choosing the smaller monthly payment adds ₹10,080 if other charges remain equal. A custom deposit survived saving and reopening.
- **Independent code checks.** 225 loan variants including 19 controls matched the reference within half a paisa. All 60 dealer offers passed the specified cash-flow checks. This supports the tested assumptions only. Calculator rejected a ₹ prefix that Dealer quotes accepted.
- **Simulation.** **Simulated results** averaged 7.65/10 overall. 93 of 100 would reuse LoanLens and 77 would recommend it. These figures describe the written scenarios and cannot forecast adoption. The panel was reused from an earlier simulation with revised scenarios and targeted rescoring. The most valued tools were Schedule (23), Dealer quotes (20) and Compare (17). The most frequent concerns were one dated extra payment (11), editing a pinned plan (10) and mapping payments to dates (10).

## What could stop adoption

A borrower may need the full invoice amount, a grace period or a final debit that differs from the EMI. In U028 the lowest-cost plan leaves ₹4,980 unfunded. A dealer rate gap can also look like a hidden fee even with a warning. These are risks to test with people. The simulation cannot estimate their prevalence.

## What could sustain use

Saved quotes make a second showroom visit easier. The live prepayment case showed eight months and ₹7,947.68 saved, with a final debit of ₹3,362.27. A schedule that reconciles with the estimate gives borrowers a reason to return when their available cash changes.

## What to do next

Show the funding shortfall alongside cost, explain repayment assumptions and unify currency paste. Verify mobile installation, offline restart, native sharing and privacy transitions. Then observe borrowers choosing between the bike plans and explaining the payout. Prioritise plan editing, multiple windfalls and calendar dates based on those sessions.

[Personas](USER_PERSONAS.md) · [Feedback](USER_FEEDBACK.md) · [QA](QA_REPORT.md) · [Analysis and issue register](PRODUCT_ANALYSIS.md) · [Roadmap](IMPROVEMENT_ROADMAP.md) · [Structured results](TEST_DATA.json)
