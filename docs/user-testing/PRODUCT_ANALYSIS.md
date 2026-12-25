# LoanLens · Adoption and usability

25 December 2026 · **Simulated panel, zero human participants.** All opinions, ratings and intentions are hypothetical. [QA](QA_REPORT.md) distinguishes live interactions, code tests and unverified device behaviour.

**Keep the public beta.** A shopper can now enter a quoted EMI without guessing an annual rate. The main remaining risk is interpreting the difference between an assumed principal and the principal implied by a quoted rate. Ask people to explain that number before relying on it as a sales tool.

## Simulated outcomes


Measure | Mean out of 10
--- | ---
Ease | 7.52
Design | 7.97
Clarity | 7.16
Usefulness | 7.96
Mobile | 7.16
Overall | 7.54

**93% reuse · 74% recommendation.** The prior panel was 7.56 overall, 92% reuse and 74% recommendation. The present 7.54 and one additional scripted return reflect design choices in the simulation. No measured improvement or decline follows.

The [previous panel](https://github.com/Goutham009-GK/emi-calculator/tree/cf4391c59eb7bcf1ac75e78a325e96fbcb22b9df/docs/user-testing) supplies 100 profiles and their starting tasks. We retained the prior questionnaires for 80 unchanged workflows and ran new financial sensitivity checks for each. Twenty profiles, including all ten vehicle buyers, reviewed three additional dealer quotes each. Their individual scores were authored for task fit, clarity, ease of recovery and usefulness. A rating of 5–6 signals material uncertainty, 7–8 a useful result with some friction and 9–10 a strong fit. Mobile and visual impressions are hypothetical. Reuse requires overall ≥7 or 6 with usefulness ≥8. Recommendation requires ≥8 or 7 with clarity ≥7 outside shared-device and deferral concerns. Each profile contributes one primary benefit and concern. Dealer users were assigned that benefit by design. No survey was administered.


Primary benefit | Simulated mentions
--- | ---
Schedule | 23
Dealer quotes | 20
Compare | 17
Prepay | 11
History | 8
Live EMI | 8
Rate example | 7
Exports | 6


Segment | Count | Mean overall
--- | --- | ---
Salaried employees | 20 | 7.45
Students and first-time borrowers | 15 | 7.40
Private-sector professionals | 10 | 7.80
Self-employed and business owners | 10 | 7.10
Personal-loan users | 10 | 7.40
Home and land loan users | 10 | 7.70
Vehicle and two-wheeler buyers | 10 | 7.40
Financially experienced users | 5 | 8.20
Users with limited technical knowledge | 5 | 7.80
Users comparing multiple loan offers | 5 | 8.00

## Feature review

Observations in the second column use the QA evidence IDs. The third column gives hypotheses from the simulation.


Feature | Evidence | Simulated response and opportunity
--- | --- | ---
Amount, rate, term | L1 live, I1 harness, month limits in code | U006 values manual entry below ₹10,000. Explain slider steps and accept clean currency pastes.
Preset, lock, undo | L1 partial live | U023 needs to preserve exact amounts. Make locked scope and undo result clear.
Flat and reducing | L3 live, F01–04, C1 | U089 questions flat allocation. Repeat the flat assumption at payoff.
Fees and comparison | L3 live, C1 source, F14 model | U056 sees lower EMI on A but lower cost on B. Highlight ₹3,000 less cash on A.
Prepayment | L2 live, F02, F08–11, F16–17 | U061 can enter a refund but needs a separate bonus. Show recurring cash due including extras.
Monthly and annual schedule | L2 live expansion, F18 row sums | U067 wants a pension deadline. Add an optional first month and link the last debit.
PDF and Excel | L5 events and X1 content | U088 needs the deal reference on exported copies. Offer an opt-in label.
Sharing | L5 preview only | U026 needs a recognisable quote. Let the sender preview any name before inclusion.
Named loans, history, private | L4 live, S1 source | U058 wants control over recall. Explain that switching modes leaves old records intact.
Theme and mobile | L4 theme, I1 mocked drag, CSS only | U091 may miss drag behaviour. Test fine adjustments with keyboard open in both themes.
Install and offline | W1 mocked navigation only | A returning commuter might expect offline startup. Verify it before advertising reliability.
Dealer quotes | Q1–Q3 and 63 calculation cases | U083 can question a gap. U001 needs a final debit correction. U076 needs different deposits.

## Issue register

High severity means a potential financial interpretation, privacy or scope mistake. Medium means additional work or uncertainty. Low means a simple workaround exists. No critical failure was demonstrated. Counts are exclusively simulated. The cited behaviour is separate from the hypothetical reaction.


ID | Severity | Concern | Count | Evidence and example | Resolution
--- | --- | --- | --- | --- | ---
P | Medium | Only one dated lump sum | 11 | L2, F11 · U009 | Support a list and cap events at payoff
C | Medium | Re-entering the calculator to change a pinned offer | 10 | L3, C1 · U002 | Add edit and cancel inside each card
D | Medium | Month numbers need a calendar | 10 | L2 · U007 | Allow optional month labels across schedule and export
G | High | Quoted rate gap can be mistaken for a fee | 9 | Q1 · U008 | Show known fees, rounding allowance and unexplained remainder together
R | Medium | Rounded figures appear inconsistent | 8 | L2, X1 · U004 | Show exact values together on demand
S | High | Automatic recall on shared screens | 8 | L4, S1 · U005 | Ask before first automatic save and explain existing history
I | Low | Exact entry versus coarse slider | 8 | I1 · U006 | Offer small increments beside typed amounts
F | Medium | Costs differ when net proceeds differ | 7 | L3, F14, C1 · U028 | Flag unequal payouts next to lowest cost
T | Medium | Flat settlement depends on lender terms | 7 | F04, C1 · U044 | Carry the no-rebate assumption into the payoff headline
E | Medium | Documents lose deal identity | 6 | X1 · U026 | Include a consented label in filenames and headers
V | Medium | One deposit shared across offers | 6 | Q1 shared input · U076 | Allow different deposits on the same cash price and compare full outlays
M | High | Immediate repayment assumption | 5 | F01, L2 · U003 | State full disbursal and normal first period immediately, research exceptions
J | Medium | Dealer drafts disappear on reload | 4 | Q3 source · U011 | Offer a named local copy with explicit consent outside private mode
B | Medium | Small final shortfall pauses all ranking | 1 | Q2 · U001 | Show the shortfall and request a confirmed last payment before ranking

## Review perspectives

Three UX reviews focused on entry, comprehension and return visits. Keep fast live feedback, put paise next to savings and ask about local recall early. Two finance reviews separated amortization from offer comparability. Even sound payments can describe different net amounts. Two QA reviews covered calculation and browser state. Device testing has the biggest remaining evidence gap. The product decision weighs these risks above the number of scripted mentions. These are analytical roles in one simulation.

[Personas](USER_PERSONAS.md) · [Responses](USER_FEEDBACK.md) · [Machine-readable inputs and results](TEST_DATA.json) · [Priorities](IMPROVEMENT_ROADMAP.md)
