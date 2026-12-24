# Improvement roadmap

24 December 2026 · **Synthetic study, zero participants.** Scenarios, comments, intent and scores are authored. Only calculations were replayed for every profile. [QA](QA_REPORT.md) separates live interactions, code tests and untested hypotheses.

Rank reflects decision impact, workarounds and testability. Value and complexity are product judgments. Business value means trust, repeat use or reduced support work. No revenue estimates were made.


Rank | ID | Request | User value | Complexity | Business value | Priority
--- | --- | --- | --- | --- | --- | ---
1 | S | First-use storage choice | High | Medium | High | Now
2 | F | Equal-net comparison warning | High | Low | High | Now
3 | R | Paise view for totals and savings | High | Low | High | Now
4 | T | Flat settlement reminder beside shared savings | High | Low | Medium | Now
5 | E | Optional reference inside files | Medium | Medium | Medium | V5
6 | C | Edit a pinned plan | High | Medium | High | V5
7 | I | Fine adjustment controls | Medium | Low | Medium | V5
8 | D | First EMI date | High | Medium | Medium | V5
9 | P | Multiple one-time events | High | High | Medium | V5
10 | V | Deposit line | Medium | Medium | Low | Later
11 | M | Deferred or staged disbursal model | High | High | Medium | Later


## Immediate release checks

1. **S · Storage.** Offer a clear first-use choice before recording amounts. In a clean browser try private, reload, exit and confirm no test amount enters history or comparisons. Repeat with prior saved offers and verify those survive.
2. **F · Comparisons.** Keep interest plus fee ranking. Put unequal cash received beside the winner. For U056 show ₹1,47,000 versus ₹1,50,000. In U021 the cheaper plan releases less cash. Verify ties, unequal principal and a fee equal to principal.
3. **R and T · Payoff.** Show F11 exact original, new and saved amounts together. Distinguish base EMI from the monthly debit including extras. For F04 repeat that the model retains full flat interest. For M add a short full-disbursal assumption now.
4. **QA · Block broad rollout until checked.** On Android Chrome and iPhone Safari test 360–390px layouts, 320px narrow layout in emulation, landscape, zoom, keyboard and long INR values. Run a 20-year loan with 6 additional months, change both sliders, undo, lock, open Year 2 and compare rows 13–24 with export. Check screen-reader labels, private history, dark mode, PDF, Excel and native share cancellation. Install where supported, launch online, close, reopen offline, then update with an older worker present. Record versions and evidence. Treat untested items as open.

## Version 5 priorities

- **E and C.** Keep names through opt-in export and allow one pinned quote to be revised. Cancel must leave three original plans untouched. Check references are absent from anonymous exports.
- **I and D.** Add small step adjustments and optional first EMI month. Keep manual entries exact and show month numbers if no date is supplied. Check a December start and a partial last year.
- **P.** Prototype two dated payments. Test a second event after closure, same-month events and a lump larger than the balance. Reconcile schedule, export and shared summary before shipping.

## Later, conditional on evidence

For V validate dealer worksheets against the deposit workaround. For M collect representative deferral and staged drawdown terms before modelling interest. Avoid a generic grace switch that silently chooses a capitalization rule.

## Human validation plan

Recruit eight consenting testers across first borrowing, shared devices, home loans and dealer quotes. Use fictional figures. Have them explain U056 without guidance, reconcile F11, revise a third quote and reopen a private session. Record task success, wrong choices, time and explanations. Proposed release gate is zero private-history leaks, all financial regression cases passing and at least seven of eight explaining the payout and regular debit correctly. Investigate any wrong borrowing decision regardless of the score. This small test guides iteration only.
