# LoanLens · 500-profile product analysis

27 December 2026 · **500 simulated profiles, zero human participants.** All opinions, ratings and intentions are synthetic. [Evidence and limitations](QA_REPORT.md) · [Study overview](EXECUTIVE_SUMMARY.md)

## What changed with wider coverage

Compare’s editing workflow leads the combined exercise (63 profiles), ahead of repeated prepayments (58), payout adequacy (55) and calendar dates (54). The original panel put repeated payments first. Keep funding clarity ahead of convenience work because a small shortfall can make an otherwise cheap plan unusable. The application build is unchanged.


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

## Study design

Repeated baseline U001–U100 from 3090bdd. U101–U500 use new synthetic inputs and task-specific, templated responses. Seed 50027 selects terms and one primary task per profile within segment. Seed 204 selects rating variants. A task determines its primary friction and favourite. Ease reflects input complexity and tech comfort, clarity reflects terminology and financial familiarity, usefulness reflects unsupported terms, mobile and design are hypothetical. Overall is a rounded five-score mean with a scenario adjustment and an irregular-payment penalty. Reuse requires overall ≥6 and excludes delayed or uneven payments and low-utility multi-payment cases. Recommendation additionally needs overall ≥7, clarity ≥7 and ease ≥6. Baseline scoring differs. The counts describe scenario coverage. No real-user inference or before/after performance comparison is valid. The 400 additions have distinct input sets. Segment weights match the original panel. For the combined averages each profile counts once. Device mix is 253 Android, 112 iPhone and 135 desktop with an Android follow-up. These describe personas, not devices tested. The baseline scoring notes remain in TEST_DATA.json. The synthetic review covers discovery, terminology, mobile use, finance, QA and prioritisation.


| Segment | Profiles | Mean overall | Would reuse | Would recommend |
|---|---|---|---|---|
| Salaried employees | 100 | 7.60 | 95 | 76 |
| Students and first-time borrowers | 75 | 7.49 | 53 | 48 |
| Private-sector professionals | 50 | 7.48 | 42 | 32 |
| Self-employed and business owners | 50 | 7.62 | 44 | 36 |
| Personal-loan users | 50 | 7.82 | 50 | 42 |
| Home and land loan users | 50 | 7.46 | 40 | 34 |
| Vehicle and two-wheeler buyers | 50 | 7.76 | 47 | 40 |
| Financially experienced users | 25 | 7.60 | 25 | 21 |
| Users with limited technical knowledge | 25 | 7.64 | 25 | 18 |
| Users comparing multiple loan offers | 25 | 7.88 | 25 | 21 |

## Reasons to return


| Most useful feature | Baseline | Added | Combined |
|---|---|---|---|
| Schedule | 23 | 101 | 124 |
| Compare | 17 | 101 | 118 |
| Dealer quotes | 20 | 46 | 66 |
| Prepay | 11 | 47 | 58 |
| Exports | 6 | 37 | 43 |
| History | 8 | 27 | 35 |
| Live EMI | 8 | 23 | 31 |
| Rate example | 7 | 18 | 25 |

Schedule and Compare let borrowers revisit a decision after a revised offer. Saved dealer sets support a second visit. A new bonus can make Prepay useful again. Test these hypotheses by asking borrowers to recover a previous decision and change one term without assistance.

## Two decisions worth testing

- U108 needs ₹2,92,000 for the full invoice. A saves ₹2,754.23 in cost but releases ₹2,87,620. The borrower must supply ₹4,380 or seek other terms. LoanLens already flags unequal payouts.
- U101 compares an 18-month tuition loan with longer terms. The cheapest plan can exceed the monthly ceiling. A useful comparison should keep the cost ordering visible and identify which options fit an entered cash requirement and EMI ceiling. The stress-test setup is documented in QA_REPORT.md.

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

One primary issue per profile. Counts reflect simulation design. X is a reproduced input inconsistency. Other rows combine verified or inspected behaviour with hypothetical user impact. High means a possible change in borrowing decision, Medium means uncertainty or rework, Low means recoverable inconvenience. No critical fault was reproduced. The evidence column gives representative cases.


| ID | Concern | Severity | Original | Added | Combined | Evidence | Resolution |
|---|---|---|---|---|---|---|---|
| C | Changing a pinned calculator plan takes a round trip | Medium | 10 | 53 | 63 | U066 L4 | Edit a copy in Calculator. Confirm replacement and retain the other two plans on cancel. |
| P | Only one dated windfall fits | Medium | 11 | 47 | 58 | U009 U068 L3 | Add a dated payment list with payoff caps. Reconcile the last debit and exports for same-month entries. |
| F | Lowest cost can leave an invoice underfunded despite the payout warning | High | 7 | 48 | 55 | U028 U056 | Show the shortfall against an optional required amount beside the winner. Preserve the cost ranking. |
| D | Loan years require manual calendar mapping | Medium | 10 | 44 | 54 | U027 L3 | Allow a start month. Keep relative numbers and test December rollover in files. |
| E | Exported schedules lose the offer name | Medium | 6 | 37 | 43 | U071 E1 | Include a user-approved label in the file and header. Default to anonymous. |
| M | First payment assumed immediately after one period | High | 5 | 32 | 37 | U003 F03 | State full drawdown and first EMI after one month before quoting totals. Ask borrowers to verify staged loans. |
| S | History off can be mistaken for no device storage | Medium | 8 | 27 | 35 | U019 L5 S1 | List saved offers, named loans and recents separately before a shared-device session. |
| R | Rounded EMI times months differs from the displayed total | Medium | 8 | 25 | 33 | U004 F02 L1 | Expose the unrounded basis with a paise toggle and explain residuals near the total. |
| T | Flat early payoff may be read as lender policy | Medium | 7 | 18 | 25 | U060 F07 | Repeat the full-interest assumption at the saved amount and link to the lender terms checklist. |
| G | A rate mismatch may be read as proof of fees despite the disclaimer | High | 9 | 14 | 23 | U083 L2 | Place a request for sanctioned principal, dates and itemised fees beside the gap. Test whether users distinguish estimates from facts. |
| V | The default deposit and an override compete for attention | Low | 6 | 16 | 22 | U076 L2 | Mark each effective deposit as inherited or custom and offer reset to default. |
| J | Named saves and unsaved edits have different lifetimes | Low | 4 | 13 | 17 | U080 L2 | Pair the existing unsaved message with a last-saved time beside the title. |
| I | Slider steps can displace typed values | Low | 5 | 11 | 16 | U006 L1 | Offer small step buttons without snapping a typed value until intentional movement. |
| X | ₹ prefix fails in Calculator only | Low | 3 | 12 | 15 | X1 U062 | Accept one leading ₹ and surrounding spaces in all INR fields. Keep invalid grouping blocked. |
| B | A confirmed uneven last instalment cannot be entered | Medium | 1 | 3 | 4 | U001 Q1 | Keep the pause until a final debit is supplied. Validate subsidy and balloon cases separately. |

## Questions for real borrowers

Start with the bike offers and ask which minimises cash spent and which fits a ₹5,000 monthly limit. Only C fits the limit. Then ask whether U028 can fully pay the invoice, what F07 saves, and which records survive switching history off. Record independent answers, time to find the evidence, corrections and abandoned attempts. Focus on causes of errors before extending the questionnaire.