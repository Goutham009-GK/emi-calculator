# LoanLens · Product analysis

27 December 2026 · **100 simulated profiles, zero human participants.** All opinions, ratings and intentions are synthetic. [Evidence and limitations](QA_REPORT.md) · [Study overview](EXECUTIVE_SUMMARY.md)

## Decision

Keep the fast calculator and make the assumptions behind each result easier to see. The strongest evidence for a limited pilot is the agreement between independent calculations and the sampled outputs. The largest unresolved release risk is whether someone can correctly interpret a plausible result when the loan terms differ.

**Simulated results** averaged 7.65/10 overall. 93 of 100 would reuse LoanLens and 77 would recommend it. These figures describe the written scenarios and cannot forecast adoption.


| Simulated measure | Mean out of 10 |
|---|---|
| Ease | 7.50 |
| Design | 7.97 |
| Clarity | 7.28 |
| Usefulness | 7.95 |
| Mobile | 7.16 |
| Overall | 7.65 |

### How the simulation was constructed

Repeated synthetic panel from 25 December at eb8cb6a90ae973eea2b3bb23c8de4c8d086fd56b. Retain the panel for regression coverage. Reframe every decision context and rerun all loans. Reassess ten deposit and saved-quote profiles (+1 clarity and satisfaction, both intentions yes), adjust three paste tasks (−1 ease), and rescore U001 for the shortfall notice. Other scores and intentions carry forward. These are scenario design choices, never measured changes. The previous panel is preserved in the [parent revision](https://github.com/Goutham009-GK/emi-calculator/tree/eb8cb6a90ae973eea2b3bb23c8de4c8d086fd56b/docs/user-testing). We used the requested roles as review perspectives. Three UX passes examined discovery, comprehension and mobile use. Two finance passes covered amortisation and dealer cash flows. Two QA passes focused on live behaviour and source tests. Product prioritisation weighed misinterpretation, reach within the scenarios and effort. These roles are simulated.

Each fictional borrower has one primary friction and one favourite. The chosen task mix directly shapes these counts. No independent sampling, statistical inference or real device ratings. All averages are unweighted. The six category ratings are independent judgments. Overall is the sixth rating. Reuse and recommendation are explicit yes/no fields. Mobile includes 24 desktop-first profiles considering an Android follow-up, 52 Android-first and 24 iPhone profiles.


| Requested segment | Profiles | Mean overall | Would return | Would recommend |
|---|---|---|---|---|
| Salaried employees | 20 | 7.45 | 19 | 14 |
| Students and first-time borrowers | 15 | 7.53 | 12 | 12 |
| Private-sector professionals | 10 | 7.80 | 10 | 7 |
| Self-employed and business owners | 10 | 7.20 | 8 | 5 |
| Personal-loan users | 10 | 7.40 | 10 | 7 |
| Home and land loan users | 10 | 7.70 | 9 | 8 |
| Vehicle and two-wheeler buyers | 10 | 8.10 | 10 | 9 |
| Financially experienced users | 5 | 8.20 | 5 | 5 |
| Users with limited technical knowledge | 5 | 7.80 | 5 | 5 |
| Users comparing multiple loan offers | 5 | 8.20 | 5 | 5 |

## What might bring people back


| Favourite in simulation | Profiles |
|---|---|
| Schedule | 23 |
| Dealer quotes | 20 |
| Compare | 17 |
| Prepay | 11 |
| History | 8 |
| Live EMI | 8 |
| Rate example | 7 |
| Exports | 6 |

Schedule led because it connects a headline amount to the last debit. Dealer quotes convert a shop conversation into a total rupee commitment. Compare keeps alternatives visible while Prepay gives a reason to revisit after a bonus. The seven simulated non-returners illustrate where the model runs out. Five involve deferred starts or staged disbursals including the dairy chiller (U051), one needs seasonal payments and one needs an irregular last debit.

## Feature review

References point to [QA evidence](QA_REPORT.md). The middle column is simulated or a design hypothesis where marked. No field observations were collected.


| Feature and evidence | Simulated reaction or hypothesis | Limit and action |
|---|---|---|
| Reducing and flat · L1 F14–15 | U092 values seeing both totals | Keep examples visible when changing method. Repeat the settlement caveat. |
| Entry, presets, slider, lock and Undo · L1 X1 | U062 expects message paste to work | Unify ₹ parsing. Preserve precise entries when editing rates. |
| Processing fees · U028 code case | U056 needs the entire outstanding debt funded | The existing net notice helps. Highlight missing cash next to cost. |
| Monthly and one-off extras · L3 F06–10 F16 | U068 expects recurring refunds | One event plus monthly works. Test multiple events and closure fees before extending. |
| Three calculator plans · L4 | U096 wants to edit a single term | Remove and schedule actions are visible. Offer replace with cancel. |
| Dealer offers and named sets · L2 Q1 | U083 questions the implied amount | Per-offer deposits and saved sets now work in the sample. Clarify the difference between rate and outlay. |
| Monthly and yearly rows · L3 F06 | U027 thinks in school years | Relative years need calendar context. Offer optional dates. |
| PDF and Excel · L3 E1 | U071 struggles to identify two files | Offer an opt-in reference. Check print and spreadsheet rendering. |
| Share · L3 | Hypothesis — recipients may rely on rounded savings | Preview works. Check native handoff and cancellation without external delivery. |
| Saved loans, history and privacy · L5 S1 | U019 worries about shared screens | Explain persistent cards separately from history. Test clean launch. |
| Dark mode · L1 | Hypothesis — evening use benefits from theme choice | Toggle state changed. Check chart and muted text contrast. |
| Mobile layout · S2 | U091 needs finer touch control | Narrow CSS only inspected. Measure overflow, focus and keyboard obstruction. |
| PWA install and offline · S2 | Hypothesis — a showroom may have poor reception | Mock cache fallback passed. Verify installed launch and update on devices. |

## Issue register

Counts are simulated primary concerns, never defect incidence. Severity reflects potential consequence. High means a decision could change, Medium means rework or uncertainty, Low means recoverable inconvenience. No critical failure was reproduced. X is a confirmed input inconsistency. Other entries combine observed or inspected limits with hypotheses about interpretation. M, G and F warrant attention even with current warnings. J and V describe discoverability of existing controls.


| ID | Concern | Severity | Simulated count | Evidence or case | Suggested resolution |
|---|---|---|---|---|---|
| P | Only one dated windfall fits | Medium | 11 | U009 U068 L3 | Add a dated payment list with payoff caps. Reconcile the last debit and exports for same-month entries. |
| C | Changing a pinned calculator plan takes a round trip | Medium | 10 | U066 L4 | Edit a copy in Calculator. Confirm replacement and retain the other two plans on cancel. |
| D | Loan years require manual calendar mapping | Medium | 10 | U027 L3 | Allow a start month. Keep relative numbers and test December rollover in files. |
| G | A rate mismatch may be read as proof of fees despite the disclaimer | High | 9 | U083 L2 | Place a request for sanctioned principal, dates and itemised fees beside the gap. Test whether users distinguish estimates from facts. |
| R | Rounded EMI times months differs from the displayed total | Medium | 8 | U004 F02 L1 | Expose the unrounded basis with a paise toggle and explain residuals near the total. |
| S | History off can be mistaken for no device storage | Medium | 8 | U019 L5 S1 | List saved offers, named loans and recents separately before a shared-device session. |
| F | Lowest cost can leave an invoice underfunded despite the payout warning | High | 7 | U028 U056 | Show the shortfall against an optional required amount beside the winner. Preserve the cost ranking. |
| T | Flat early payoff may be read as lender policy | Medium | 7 | U060 F07 | Repeat the full-interest assumption at the saved amount and link to the lender terms checklist. |
| E | Exported schedules lose the offer name | Medium | 6 | U071 E1 | Include a user-approved label in the file and header. Default to anonymous. |
| V | The default deposit and an override compete for attention | Low | 6 | U076 L2 | Mark each effective deposit as inherited or custom and offer reset to default. |
| M | First payment assumed immediately after one period | High | 5 | U003 F03 | State full drawdown and first EMI after one month before quoting totals. Ask borrowers to verify staged loans. |
| I | Slider steps can displace typed values | Low | 5 | U006 L1 | Offer small step buttons without snapping a typed value until intentional movement. |
| J | Named saves and unsaved edits have different lifetimes | Low | 4 | U080 L2 | Pair the existing unsaved message with a last-saved time beside the title. |
| X | ₹ prefix fails in Calculator only | Low | 3 | X1 U062 | Accept one leading ₹ and surrounding spaces in all INR fields. Keep invalid grouping blocked. |
| B | A confirmed uneven last instalment cannot be entered | Medium | 1 | U001 Q1 | Keep the pause until a final debit is supplied. Validate subsidy and balloon cases separately. |

## Questions for real borrowers

Start with the bike offers and ask which minimises cash spent and which fits a ₹5,000 monthly limit. Only C fits the limit. Then ask whether U028 can fully pay the invoice, what F07 saves, and which records survive switching history off. Record independent answers, time to find the evidence, corrections and abandoned attempts. Focus on causes of errors before extending the questionnaire.