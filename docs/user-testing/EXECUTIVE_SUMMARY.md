# LoanLens · Release decision after Dealer Quotes

25 December 2026 · **Simulated panel, zero human participants.** All opinions, ratings and intentions are hypothetical. [QA](QA_REPORT.md) distinguishes live interactions, code tests and unverified device behaviour.

**Continue the beta.** Dealer Quotes solves a practical problem. A shopper can compare total payments from a showroom without knowing the interest rate. Before wider promotion, make the financing difference easier to explain and test storage choices and offline launch on phones.

## What keeps people coming back?

The schedule, three-way quote comparison and early repayment examples help answer different decisions. In U083, ₹1,04,000 less ₹30,000 leaves ₹74,000. Assuming no additional upfront charges, the 12, 18 and 24-month offers cost ₹1,18,560, ₹1,24,140 and ₹1,28,640 including the deposit. The smallest monthly debit costs ₹10,080 more overall than the shortest plan.

## What could prevent adoption?

- **A misunderstood difference.** In live Chrome, assuming 12% flat on the first quote implied ₹79,071.43 financed. Entering a hypothetical ₹5,000 financed fee reduced the remaining difference to ₹71.43. The actual dealer rate and charges are unknown. A separate ₹6,000 upfront charge changed the cheapest plan to B.
- **Incomparable offers.** The dialog uses one down payment. Different trade-in values need separate runs. A ₹16 shortfall in U001 also illustrates why a confirmed final payment matters.
- **Uncertainty after returning.** Standard history can reopen amounts on a shared device, while dealer drafts vanish on reload. Make the distinction explicit before entry. Explain why rounded savings can differ by ₹1.

## How much confidence to place in this

**Simulated** · 100 profiles, 7.54/10 overall, 93 scripted returns and 74 recommendations. Twenty dealer questionnaires were reassessed. The other 80 retained prior opinions and received new calculation tasks. The most assigned concerns were multiple windfalls (11), editing offers (10), calendar dates (10) and interpreting dealer gaps (9). These figures cannot predict real adoption.

**Verified** · 303 schedule cases covering 13,856 monthly rows and 63 dealer cases passed independent checks under the stated assumptions. Live Chrome covered selected interactions. Install, actual mobile responsiveness, native sharing and cold offline use remain open. No production code changes.

[QA](QA_REPORT.md) · [Product analysis](PRODUCT_ANALYSIS.md) · [Roadmap](IMPROVEMENT_ROADMAP.md) · [Journeys](USER_PERSONAS.md) · [Feedback](USER_FEEDBACK.md) · [Data](TEST_DATA.json)
