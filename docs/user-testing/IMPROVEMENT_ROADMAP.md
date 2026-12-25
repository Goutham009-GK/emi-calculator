# Release priorities after Dealer Quotes

25 December 2026 · **Simulated panel, zero human participants.** All opinions, ratings and intentions are hypothetical. [QA](QA_REPORT.md) distinguishes live interactions, code tests and unverified device behaviour.

Ranks balance the risk of a wrong borrowing decision, practical workarounds and likely repeat use. Value and complexity are judgments. Business value refers to trust, retention and support burden.


Rank | ID | Change | User value | Complexity | Business value | Priority
--- | --- | --- | --- | --- | --- | ---
1 | G | Gap explanation by component | High | Medium | High | Now
2 | S | First-use storage choice | High | Medium | High | Now
3 | R | Paise view for totals and savings | High | Low | High | Now
4 | F | Equal-net comparison warning | High | Low | High | Now
5 | B | Shortfall amount and final debit | High | Medium | High | Now
6 | T | Flat settlement reminder beside shared savings | High | Low | Medium | Now
7 | E | Optional reference inside files | Medium | Medium | Medium | V5
8 | C | Edit a pinned plan | High | Medium | High | V5
9 | V | Separate deposit per offer | High | Medium | Medium | V5
10 | I | Fine adjustment controls | Medium | Low | Medium | V5
11 | D | First EMI date | High | Medium | Medium | V5
12 | P | Multiple one-time events | High | High | Medium | V5
13 | J | Opt-in quote retention | Medium | Medium | Medium | V5
14 | M | Deferred or staged disbursal model | High | High | Medium | Later

## Immediate dealer checks

- **G.** Show cash price, deposit, known financed fees, assumed principal and inferred amount in one place. Keep the rate method visible. Q1 must show ₹5,071.43 before a ₹5,000 financed fee and ₹71.43 after. Ask the shopper to explain why neither value proves an undisclosed fee.
- **B.** Show the missing rupees when instalments fall short. U001 needs ₹16 more to cover principal. Do not invent a last payment. Maintain the pause until the buyer confirms the actual final debit. Retest a genuine balloon and a subsidy.
- **Ranking.** Confirm that ₹6,000 paid upfront on A switches the winner to B without increasing principal. Keep this as a regression check.

## Immediate release checks

1. **S · Storage.** Offer a clear first-use choice before recording amounts. In a clean browser try private, reload, exit and confirm no test amount enters history or comparisons. Repeat with prior saved offers and verify those survive.
2. **F · Comparisons.** Keep interest plus fee ranking. Put unequal cash received beside the winner. For U056 show ₹1,47,000 versus ₹1,50,000. In U021 the cheaper plan releases less cash. Verify ties, unequal principal and a fee equal to principal.
3. **R and T · Payoff.** Show F11 exact original, new and saved amounts together. Distinguish base EMI from the monthly debit including extras. For F04 repeat that the model retains full flat interest. For M add a short full-disbursal assumption now.
4. **QA · Block broad rollout until checked.** On Android Chrome and iPhone Safari test 360–390px layouts, 320px narrow layout in emulation, landscape, zoom, keyboard and long INR values. Run a 20-year loan with 6 additional months, change both sliders, undo, lock, open Year 2 and compare rows 13–24 with export. Check screen-reader labels, private history, dark mode, PDF, Excel and native share cancellation. Install where supported, launch online, close, reopen offline, then update with an older worker present. Record versions and evidence. Treat untested items as open.

## Version 5 priorities

- **V and J.** Allow a deposit override per quote. For the same price and equal outlay, two deposit structures must tie. Add opt-in named drafts only after testing actual demand. Private quotes must never enter local history.

- **E and C.** Keep names through opt-in export and allow one pinned quote to be revised. Cancel must leave three original plans untouched. Check references are absent from anonymous exports.
- **I and D.** Add small step adjustments and optional first EMI month. Keep manual entries exact and show month numbers if no date is supplied. Check a December start and a partial last year.
- **P.** Prototype two dated payments. Test a second event after closure, same-month events and a lump larger than the balance. Reconcile schedule, export and shared summary before shipping.

## Later, conditional on evidence

For M collect representative deferral and staged drawdown terms before modelling interest. Avoid a generic grace switch that silently chooses a capitalization rule.

## Human validation plan

Recruit eight consenting testers across first borrowing, shared devices, home loans and dealer quotes. Use fictional figures. Have them explain Q1 and U056 without guidance, reconcile F11, revise a third quote and reopen a private session. Record task success, wrong choices, time and explanations. Proposed release gate is zero private-history leaks, all financial regression cases passing and at least seven of eight explaining the payout and regular debit correctly. Investigate any wrong borrowing decision regardless of the score. This small test guides iteration only.
