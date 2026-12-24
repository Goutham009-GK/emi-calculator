# Product analysis

**Simulation · 24 December 2026.** No people were recruited. Profiles, actions, impressions and ratings are synthetic. Numeric estimates come from executing the repository calculation code. See [QA evidence](QA_REPORT.md).

**Simulated only** · Overall 7.32/10 · 81% would reuse · 63% would recommend.

## Interpretation

Three UX perspectives cover discovery, comprehension and phone use. Two finance perspectives cover amortization and offer comparability. QA covers browser workflows and independent arithmetic. Product prioritization weighs decision risk before feature popularity. These are analytical roles within a simulation.

The 100 fictional briefs were deliberately selected to surface friction. Each has one primary issue and a related favourite feature. Counts therefore reflect scenario design. Seed 877 varied inputs and ratings. Ease starts at 6–8 adjusted for proficiency and input/comparison friction. Clarity starts at 6–8 with penalties for rate, rounding, deposit or fee ambiguity. Design is sampled from 7–9. Usefulness starts at 7–9 with a two-point penalty for unsupported payment, deposit or fee needs. Mobile is ease ±1 including hypothetical phone follow-ups. Overall is the rounded mean with usefulness counted twice plus up to one point of variation. Reuse requires overall ≥7. Recommendation also requires ease and clarity ≥6. These thresholds and favourable starting ranges shape every percentage. No statistical inference is warranted.


|Segment|N|Ease|Design|Clarity|Usefulness|Mobile|Overall|
|---|---|---|---|---|---|---|---|
|Students and first-time borrowers|15|6.87|8|6.93|7.53|6.8|7.27|
|Salaried employees|20|7.25|8|7|7.65|6.95|7.75|
|Private-sector professionals|10|7.6|7.8|6.8|7|7.3|7.5|
|Self-employed and business owners|10|7.3|8.2|6.2|7.6|7.5|7.5|
|Personal-loan users|10|7.3|8|6.5|7.6|7.2|7|
|Home and land loan users|10|7.4|8.1|6.8|7.3|7.6|7.5|
|Vehicle and two-wheeler buyers|10|7.3|7.9|5.8|6.9|7.3|6.6|
|Financially experienced users|5|7.2|8|7.4|7.4|7.8|7|
|Users with limited technical knowledge|5|6.8|8.4|6.8|7.8|7|7.4|
|Users comparing multiple loan offers|5|7|8|5.6|7|7.4|7|
|All|100|7.22|8.02|6.64|7.41|7.21|7.32|

## Feature review


|Feature|Simulated preference or concern|Evidence|Opportunity|
|---|---|---|---|
|Calculator and chart|Fast typed checks, rounding uncertainty|B1, F01. Chart visible|Explain rounding near total|
|Presets, sliders, undo and lock|Exact amounts between stops|B1, T4. Touch pending|Show exact entry hint|
|Prepay|Useful bonus test, repeated bonuses missing|B3, F04|Explain flat allocation and support repeated events|
|Compare|Quick shortlist, hard to retain lender identity|B2|Name and preserve offers|
|Schedule|Year totals help, missing calendar dates|B3, T1|Optional start month|
|PDF and Excel|Reusable records lack identifying titles|B5, T3|Opt-in reference|
|Share|Preview helps check figures, wrong-plan risk|B5, T2|Show active plan above preview|
|Saved loans and history|Convenient recall, shared-device concern|B4, T2|Private mode and visible retention|
|Theme and mobile|Touch discoverability needs testing|B1, T4|Test narrow screen, zoom and drag|
|Install and offline|Hypothesis: repeat access matters away from connectivity|T4 only|Test first install and cached launch|

### Favourite features by assigned scenario


|Feature|Simulated mentions|
|---|---|
|Compare|40|
|Schedule|24|
|Prepay|12|
|Live EMI|9|
|History|8|
|Exports|7|

## Issue register

Counts are fictional primary concerns. X emerged from QA alone. Evidence describes the trigger. Severity and human impact are judgments. No critical defect was demonstrated within scope.

|ID|Issue|Severity|Simulated N|Evidence|Resolution|
|---|---|---|---|---|---|
|I|Amount interpretation|High|9|B1 / slider ranges|Validate grouping and flag values outside slider steps|
|S|Unexpected recall on shared devices|High|8|B4 / default remember=true|Offer a private session before entry|
|C|Temporary numbered offers|Medium|11|B2 / plans Map|Save named comparison sets locally|
|F|Interest excludes charges|Medium|12|B2 / footer|Add optional fees and separate net cash received|
|T|Flat payoff assumptions|Medium|11|B2 / F04|Show one worked flat versus reducing example|
|R|Independent rounding|Low|8|F01|Expose paise and explain final rounding|
|D|Months lack dates|Low|10|B3|Add an optional first EMI date|
|P|Only one lump sum|Medium|12|B3|Allow a dated list of extra payments|
|E|Unlabelled report context|Low|7|B5 / lines(x)|Offer an optional report title|
|V|Deposit outside loan totals|Medium|6|Compare formula|Show deposit alongside total outlay|
|M|Immediate full disbursal assumed|Medium|6|schedule()|Explain unsupported repayment starts before entry|
|X|Save and export can target different plans|High|0|T2|Label both actions with principal and plan name|
