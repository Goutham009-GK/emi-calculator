# Release decisions

**Simulation · 24 December 2026.** No people were recruited. Profiles, actions, impressions and ratings are synthetic. Numeric estimates come from executing the repository calculation code. See [QA evidence](QA_REPORT.md).

Ranked by the risk of acting on the wrong amount, then interpretability, then convenience. Value and effort are product judgments. Business value means trust and repeat use. No revenue estimates.


|Rank|ID|Request|User value|Effort|Business value|Priority|
|---|---|---|---|---|---|---|
|1|I|Validate grouping and flag values outside slider steps|High|Low|High|Immediate|
|2|X|Label both actions with principal and plan name|High|Low|High|Immediate|
|3|S|Offer a private session before entry|High|Medium|High|Immediate|
|4|T|Show one worked flat versus reducing example|High|Low|High|V5|
|5|C|Save named comparison sets locally|High|Medium|High|V5|
|6|R|Expose paise and explain final rounding|Medium|Low|Medium|V5|
|7|F|Add optional fees and separate net cash received|High|Medium|High|V5|
|8|M|Explain unsupported repayment starts before entry|Medium|Low|Medium|V5|
|9|E|Offer an optional report title|Medium|Low|Medium|Future|
|10|P|Allow a dated list of extra payments|High|High|Medium|Future|
|11|D|Add an optional first EMI date|Medium|Medium|Medium|Future|
|12|V|Show deposit alongside total outlay|Medium|Medium|Medium|Future|

## Before wider distribution

- QA and engineering should reject ambiguous commas before computing or storing values. Accept 150000 and 1,50,000. Test paste, blur, invalid extra amounts and recovery.
- Design should display the selected plan and principal beside Save, PDF, Excel and Share. Repeat T2 and require an explicit choice when targets differ.
- Offer private use before the first edit. Verify a private session writes no recent loan and that clearing history leaves named loans intact.
- On 320, 360 and 412 px Android screens, test touch scrolling across sliders, large text, both themes, keyboard obstruction, install, offline root and query launches, named save/restore/delete after restart, downloads and share cancellation. Record actual failures separately.

## V5

Start with a worked flat example and named comparisons. Ask borrowers to identify the lower interest offer and explain why early flat repayment saves time only under this assumption. Add optional fees only with a clear distinction between amount borrowed and money received. Verify ranking when fees reverse the interest-only result. Explain rounding and unsupported delayed starts.

## Later

Test demand for report references, multiple bonuses, calendar dates and deposits before building them. Defer account integration. Recruit consenting first-time borrowers, shared-phone users and experienced comparers for observed tasks using fictional inputs. Record unaided completion, wrong-plan exports, misread totals and time to recover. Any wrong-amount export warrants review before expansion.
