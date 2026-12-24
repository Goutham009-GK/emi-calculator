# Product analysis

24 December 2026 · **Synthetic study, zero participants.** Scenarios, comments, intent and scores are authored. Only calculations were replayed for every profile. [QA](QA_REPORT.md) separates live interactions, code tests and untested hypotheses.

**Decision.** Keep the current version available as an estimate tool in a limited beta. Before broader promotion, make the money received, the assumptions behind savings and the storage choice easy to verify.

## Simulated outcomes


Measure | Mean out of 10
--- | ---
Ease | 7.66
Design | 8.02
Clarity | 7.13
Usefulness | 7.81
Mobile | 7.21
Overall | 7.56

**92% reuse · 74% recommend**, out of exactly 100 scripted profiles. Each has one primary benefit and one concern. Counts reflect the scenario allocation. They cannot estimate market frequency.

The earlier [V4 study](https://github.com/Goutham009-GK/emi-calculator/tree/1482a335178602c8ea9549bd751ba923e4ec347e/docs/user-testing) supplied the cohort and baseline category ratings. We retained IDs and refreshed quotes and comments to account for fees, naming, private mode, validation and the worked example. For F, C, S, I and T we modelled a 0–2 point uplift in ease, clarity and usefulness capped at 10. Overall is the rounded five-category mean with synthetic variation of ±0.3 or ±0.6 or zero and a 0.9 penalty for unsupported deferral. Seed 2412. Reuse requires 7 overall or 6 with usefulness ≥8. Recommendation requires 8 or 7 with clarity ≥7 outside S and M. A stricter overall ≥8 rule alone gives 60 recommendations. Scores reflect these choices. No measured version uplift can be inferred.


Most useful | Simulated mentions
--- | ---
Compare | 29
Schedule | 24
Prepay | 12
Rate example | 11
Live EMI | 9
History | 8
Exports | 7


Cohort | Profiles | Mean overall
--- | --- | ---
Students and first-time borrowers | 15 | 7.53
Salaried employees | 20 | 7.55
Private-sector professionals | 10 | 7.80
Self-employed and business owners | 10 | 7.30
Personal-loan users | 10 | 7.40
Home and land loan users | 10 | 7.70
Vehicle and two-wheeler buyers | 10 | 7.30
Financially experienced users | 5 | 8.20
Users with limited technical knowledge | 5 | 7.80
Users comparing multiple loan offers | 5 | 7.40


## Feature review

Observations in the second column use the QA evidence IDs. The third column gives hypotheses from the simulation.


Feature | Evidence | Simulated response and opportunity
--- | --- | ---
Amount, rate, term | L1 live, I1 harness, month limits in code | U006 values manual entry below ₹10,000. Explain slider steps and accept clean currency pastes.
Preset, lock, undo | L1 partial live | U023 needs to preserve exact amounts. Make locked scope and undo result clear.
Flat and reducing | L3 live, F01–04, C1 | U034 questions unchanged interest. Repeat the flat assumption at payoff.
Fees and comparison | L3 live, C1 source, F14 model | U056 sees lower EMI on A but lower cost on B. Highlight ₹3,000 less cash on A.
Prepayment | L2 live, F02, F08–11, F16–17 | U061 can enter a refund but needs a separate bonus. Show recurring cash due including extras.
Monthly and annual schedule | L2 live summary, grouping in source | U067 wants a pension deadline. Add an optional first month and link the last debit.
PDF and Excel | L5 events and X1 content | U048 needs the machine reference on exported copies. Offer an opt-in label.
Sharing | L5 preview only | U026 needs a recognisable quote. Let the sender preview any name before inclusion.
Named loans, history, private | L4 live, S1 source | U058 wants control over recall. Explain that switching modes leaves old records intact.
Theme and mobile | L4 theme, I1 mocked drag, CSS only | U091 may miss drag behaviour. Test fine adjustments with keyboard open in both themes.
Install and offline | W1 mocked navigation only | A returning commuter might expect offline startup. Verify it before advertising reliability.


## Issue register

Severity reflects plausible decision impact. High means a material privacy or loan-fit concern. Medium adds confusion or repeated work. Low has a simple workaround. No Critical failure was observed. All counts are assigned simulated concerns. IDs identify limitations or hypotheses, not confirmed defects in every case.


ID | Severity | Concern | Count | Evidence and example | Resolution
--- | --- | --- | --- | --- | ---
F | Medium | Costs differ when net proceeds differ | 12 | L3, F14, C1 · U001 | Flag unequal payouts next to lowest cost
P | Medium | Only one dated lump sum | 12 | L2, F11 · U009 | Support a list and cap events at payoff
T | Medium | Flat settlement depends on lender terms | 11 | F04, C1 · U008 | Carry the no-rebate assumption into the payoff headline
C | Medium | Re-entering the calculator to change a pinned offer | 11 | L3, C1 · U002 | Add edit and cancel inside each card
D | Medium | Month numbers need a calendar | 10 | L2 · U007 | Allow optional month labels across schedule and export
I | Low | Exact entry versus coarse slider | 9 | I1 · U006 | Offer small increments beside typed amounts
R | Medium | Rounded figures appear inconsistent | 8 | L2, X1 · U004 | Show exact values together on demand
S | High | Automatic recall on shared screens | 8 | L4, S1 · U005 | Ask before first automatic save and explain existing history
E | Medium | Documents lose deal identity | 7 | X1 · U026 | Include a consented label in filenames and headers
V | Low | Deposits outside the loan total | 6 | C1, U076 · U076 | Separate initial cash from financed costs
M | High | Immediate repayment assumption | 6 | F01, L2 · U003 | State full disbursal and normal first period immediately, research exceptions


## Review perspectives

Three UX reviews focused on entry, comprehension and return visits. Keep fast live feedback, put paise next to savings and ask about local recall early. Two finance reviews separated amortization from offer comparability. Even sound payments can describe different net amounts. Two QA reviews covered calculation and browser state. Device testing has the biggest remaining evidence gap. The product decision weighs these risks above the number of scripted mentions. These are analytical roles in one simulation.

[Personas](USER_PERSONAS.md) · [Responses](USER_FEEDBACK.md) · [Machine-readable inputs and results](TEST_DATA.json) · [Priorities](IMPROVEMENT_ROADMAP.md)
