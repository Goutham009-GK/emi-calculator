# LoanLens · Improvement roadmap

27 December 2026 · **500 simulated profiles, zero human participants.** All opinions, ratings and intentions are synthetic. [Evidence and limitations](QA_REPORT.md) · [Study overview](EXECUTIVE_SUMMARY.md)

## Priority after expansion

Keep funding adequacy in the immediate work. Test optional required cash and monthly ceiling fields together. U108 must show the ₹4,380 gap beside A. U101 should distinguish the least expensive quote from offers within budget. Do not assume borrowers can fund the difference. Keep calculator card editing first in version 5 and prototype repeated extras next. The scenario counts justify testing these workflows, not adding them without validation.

## Release recommendation

Run a limited pilot after the checks below. Rank by risk of a mistaken borrowing decision first, then task frequency in this panel and engineering effort. User value and business value are judgments about utility and trust. Complexity estimates describe relative implementation and regression effort. No revenue or adoption effect has been measured. V5 is the requested planning label.


| Rank | ID | Phase | Request | User value | Complexity | Business value |
|---|---|---|---|---|---|---|
| 1 | M | Now | Disbursal and grace-period notice | High | Low | High |
| 2 | F | Now | Funding target | High | Low | High |
| 3 | G | Now | Lender checklist beside gap | High | Low | High |
| 4 | X | Now | Consistent currency paste | Medium | Low | Medium |
| 5 | R | Now | Exact EMI on the main screen | High | Low | High |
| 6 | S | Now | Storage summary | High | Low | High |
| 7 | T | Now | Settlement assumption beside savings | Medium | Low | High |
| 8 | C | V5 | Edit a pinned plan | High | Medium | High |
| 9 | P | V5 | Multiple one-time events | High | High | High |
| 10 | D | V5 | First EMI date | High | Medium | Medium |
| 11 | E | V5 | Optional document reference | Medium | Low | Medium |
| 12 | I | V5 | Fine adjustment | Medium | Low | Medium |
| 13 | V | V5 | Deposit source label | Medium | Low | Medium |
| 14 | J | V5 | Last saved time beside edit status | Medium | Low | Medium |
| 15 | B | Later | Final instalment override | Medium | High | Medium |

## Before broader release

1. **Make assumptions testable (M, F, G, T).** State the first due period and full drawdown assumption near inputs. U028 should show ₹4,980 still needed even when A wins. U083 should prompt for lender documentation without identifying the gap as a fee. F07 should show six months saved and ₹0 interest saved under full flat interest.
2. **Reduce entry and reconciliation errors (X, R).** Accept ₹74,000 in both workflows, reject malformed groups and explain the F02 one-paisa residual. Preserve full internal precision. Repeat all 1,094 loan and 198 dealer cases before changing any numeric handling.
3. **Clarify retention (S).** Test a clean browser, history enabled, history disabled and private mode. Check what carries across tabs and reloads, what remains when exiting private mode and how storage failures are explained. Respect existing opt-in choices.
4. **Finish device QA.** Test Android Chrome and iPhone Safari at narrow widths, landscape and increased text size. Check visibility of input, result, dock and last schedule column while typing. Verify both themes, keyboard navigation, share cancellation, opening files, installation where supported, an offline restart after a successful load and reconnection after a new build. Capture browser versions and screenshots of failures.
5. **Observe real decisions.** Recruit first-time borrowers, vehicle buyers and people with nonstandard schedules for a small moderated pilot. Use the four questions in PRODUCT_ANALYSIS.md. Log answers before prompting. Investigate any false fee diagnosis or assumption that underfunded proceeds cover the invoice before expanding. Do not use simulated ratings as a release threshold.

## Version 5

- Start with C. Edit B in a full three-plan set and cancel. All names, inputs and rankings must remain unchanged. Commit one edit and verify the other two cards and exports.
- Prototype P only after borrowers confirm repeated events matter. Check two payments in one month, payoff before the next event, and a payment above balance. Keep the current single-event results unchanged.
- Combine D and E in a schedule pass. Test month 13, December rollover and a partial last year. Check that anonymous export remains the default and a chosen label agrees across PDF and workbook.
- Test I, V and J as small usability changes. Preserve a typed ₹8,500, visibly distinguish custom deposits from the default and pair the existing unsaved message with the last saved time. Reopen the bike comparison to verify B retains its override.

## Later, subject to evidence

Investigate B using a real uneven final-payment schedule with consent. Require confirmed amounts before ranking. Consider staged draws, interest-only periods or closure penalties only after gathering representative lender schedules and defining reconciliation rules. Defer accounts and sync until local retention is understood. Keep the existing dealer deposit, quote save, shortfall and fee warning features under regression tests.
