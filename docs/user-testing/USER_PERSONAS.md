# LoanLens · 100 borrower journeys

25 December 2026 · **Synthetic study, zero participants.** Scenarios, comments, intent and scores are authored. Only calculations were replayed for every profile. [QA](QA_REPORT.md) separates live interactions, code tests and untested hypotheses.

This panel repeats the earlier base tasks and adds a new decision per borrower. Dealer offers are separate counterquotes for the same purchase category, independent of base plans. F and U in dealer rows mean financed and upfront fees in INR. Each dealer offer lists the EMI, months, quoted annual method, outlay and signed financing gap. Gaps are estimates, never proof of fees. Each line gives annual rate, original months, then tested EMI and interest rounded to rupees. A, B and C follow input order. All decisions are simulated.

## Students and first-time borrowers

### U001 · Asha · laptop

Age 25 · Finance intermediate · Tech intermediate · Calculator experience new · Android

For laptop, put a 2% fee on A only and compare the net payout with B. Check whether ₹74,480 covers the invoice.

- A · ₹76,000 at 0% reducing for 48 months, ₹1,520 fee → EMI ₹1,583, interest ₹0
- B · ₹76,000 at 0.5% reducing for 48 months → EMI ₹1,600, interest ₹778

B has the lowest modelled interest plus fees. A and B differ by ₹742. A releases ₹74,480 after the deduction.

**Dealer follow-up** · Shortfall amount and final debit. Check ₹95,000 cash price with ₹19,000 down.

- A · ₹1,583 × 48, 0.0% flat, F ₹0, U ₹0 → ₹94,984 outlay, gap -16.00 INR
- B · ₹1,471 × 54, 0.0% reducing, F ₹500, U ₹0 → ₹98,434 outlay, gap +2,934.00 INR
- C · ₹1,393 × 60, 0.0% flat, F ₹0, U ₹1,000 → ₹1,03,580 outlay, gap +7,580.00 INR

Ranking paused because A falls ₹16 short.

### U002 · Dev · hostel

Age 23 · Finance basic · Tech advanced · Calculator experience new · Android

For hostel, name each card and try to revise one term without replacing the others. Retain the 13.5% offer while negotiating B.

- A · ₹95,000 at 13.5% reducing for 9 months → EMI ₹11,158, interest ₹5,423
- B · ₹95,000 at 13.5% reducing for 21 months → EMI ₹5,104, interest ₹12,194

A has the lowest modelled interest plus fees. A and B differ by ₹6,771.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹16,463, cost including fee ₹3,775, 6 debits, last debit ₹16462.58. Cost change vs B −₹8,419.

### U003 · Noor · design course

Age 20 · Finance advanced · Tech intermediate · Calculator experience frequent · Desktop then Android

For design course, check month one against a proposed six-month deferral. Mark where a six-month wait would change the first ₹14,597 debit.

- A · ₹1,63,000 at 13.5% reducing for 12 months → EMI ₹14,597, interest ₹12,164
- B · ₹1,63,000 at 15% reducing for 12 months → EMI ₹14,712, interest ₹13,545

A has the lowest modelled interest plus fees. A and B differ by ₹1,381. Neither models the delay.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹14,770, cost including fee ₹14,238, 12 debits, last debit ₹14769.85. Cost change vs B ₹693.

### U004 · Ravi · camera

Age 25 · Finance advanced · Tech intermediate · Calculator experience occasional · iPhone

For camera, reconcile the headline with the last debit. Multiply the displayed ₹938 by 48 and check the gap.

- A · ₹37,000 at 10% reducing for 48 months → EMI ₹938, interest ₹8,044
- B · ₹37,000 at 11.5% reducing for 48 months → EMI ₹965, interest ₹9,334

A has the lowest modelled interest plus fees. A and B differ by ₹1,290.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹1,016, cost including fee ₹8,724, 45 debits, last debit ₹1016.09. Cost change vs B −₹610.

### U005 · Isha · coaching

Age 22 · Finance advanced · Tech advanced · Calculator experience new · Android

For coaching, check what a second browser user could see before choosing private mode. Decide whether to leave the ₹94,000 estimate in history.

- A · ₹94,000 at 9.5% reducing for 24 months → EMI ₹4,316, interest ₹9,583
- B · ₹94,000 at 11% reducing for 24 months → EMI ₹4,381, interest ₹11,147

A has the lowest modelled interest plus fees. A and B differ by ₹1,564.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹4,414, cost including fee ₹11,935, 24 debits, last debit ₹4413.94. Cost change vs B ₹787.

### U006 · Joel · books

Age 23 · Finance advanced · Tech basic · Calculator experience frequent · Desktop then Android

For books, paste the principal and check the nearest slider value before editing the rate. Keep ₹8,500 intact when switching rates.

- A · ₹8,500 at 16% reducing for 18 months → EMI ₹534, interest ₹1,117
- B · ₹8,500 at 17.5% reducing for 18 months → EMI ₹540, interest ₹1,226

A has the lowest modelled interest plus fees. A and B differ by ₹109.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹635, cost including fee ₹1,025, 15 debits, last debit ₹635.01. Cost change vs B −₹201.

### U007 · Tara · internship deposit

Age 23 · Finance basic · Tech basic · Calculator experience occasional · Desktop then Android

For internship deposit, find the final debit and align the year breakdown with a personal deadline. Map month 60 to a calendar deadline.

- A · ₹1,57,000 at 15% reducing for 60 months → EMI ₹3,735, interest ₹67,101
- B · ₹1,57,000 at 15.5% reducing for 60 months → EMI ₹3,776, interest ₹69,581

A has the lowest modelled interest plus fees. A and B differ by ₹2,480.

**Follow-up** · Extend B by six months and check the final debit. EMI ₹3,550, cost including fee ₹77,269, 66 debits, last debit ₹3549.54. Cost change vs B ₹7,688.

### U008 · Aman · college scooter

Age 23 · Finance advanced · Tech intermediate · Calculator experience new · Android

For college scooter, read the example and check flat early settlement assumptions. Explain the ₹14,441 gap to a second borrower.

- A · ₹1,64,000 at 9.5% reducing for 24 months → EMI ₹7,530, interest ₹16,719
- B · ₹1,64,000 at 9.5% flat for 24 months → EMI ₹8,132, interest ₹31,160

A has the lowest modelled interest plus fees. A and B differ by ₹14,441.

**Dealer follow-up** · Gap explanation by component. Check ₹2,05,000 cash price with ₹41,000 down.

- A · ₹7,482 × 24, 4.75% flat, F ₹0, U ₹0 → ₹2,20,568 outlay, gap -10.96 INR
- B · ₹6,252 × 30, 4.75% reducing, F ₹500, U ₹0 → ₹2,28,560 outlay, gap +12,022.84 INR
- C · ₹5,478 × 36, 4.75% flat, F ₹0, U ₹1,000 → ₹2,39,208 outlay, gap +8,610.94 INR

A has the lowest outlay at ₹2,20,568.

### U009 · Zoya · dental kit

Age 18 · Finance basic · Tech advanced · Calculator experience new · Android

For dental kit, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 5.

- A · ₹57,000 at 16% reducing for 30 months → EMI ₹2,318, interest ₹12,532
- B · ₹57,000 at 16% reducing for 30 months, ₹570 monthly plus ₹6,840 after EMI 5 → EMI ₹2,318, interest ₹7,853

B closes 9 months earlier and saves ₹4,679 before charges.

**Follow-up** · Remove the lump sum from B and keep the monthly extra. EMI ₹2,318, cost including fee ₹9,588, 24 debits, last debit ₹169.75. Cost change vs B ₹1,735.

### U010 · Jay · exam fees

Age 26 · Finance intermediate · Tech intermediate · Calculator experience occasional · Desktop then Android

For exam fees, paste the principal and check the nearest slider value before editing the rate. Keep ₹1,65,000 intact when switching rates.

- A · ₹1,65,000 at 16% reducing for 48 months → EMI ₹4,676, interest ₹59,455
- B · ₹1,65,000 at 16.5% reducing for 48 months → EMI ₹4,719, interest ₹61,488

A has the lowest modelled interest plus fees. A and B differ by ₹2,033.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹4,942, cost including fee ₹57,374, 45 debits, last debit ₹4941.65. Cost change vs B −₹4,114.

### U011 · Bina · tablet

Age 21 · Finance basic · Tech intermediate · Calculator experience new · Desktop then Android

For tablet, put a 2% fee on A only and compare the net payout with B. Check whether ₹1,36,220 covers the invoice.

- A · ₹1,39,000 at 15% reducing for 60 months, ₹2,780 fee → EMI ₹3,307, interest ₹59,408
- B · ₹1,39,000 at 15.5% reducing for 60 months → EMI ₹3,343, interest ₹61,604

B has the lowest modelled interest plus fees. A and B differ by ₹584. A releases ₹1,36,220 after the deduction.

**Dealer follow-up** · Opt-in quote retention. Check ₹1,74,000 cash price with ₹35,000 down.

- A · ₹3,185 × 60, 7.5% flat, F ₹0, U ₹0 → ₹2,26,100 outlay, gap -18.18 INR
- B · ₹3,091 × 66, 7.5% reducing, F ₹500, U ₹0 → ₹2,39,006 outlay, gap +27,244.09 INR
- C · ₹3,031 × 72, 7.5% flat, F ₹0, U ₹1,000 → ₹2,54,232 outlay, gap +11,504.83 INR

A has the lowest outlay at ₹2,26,100.

### U012 · Luis · language school

Age 26 · Finance intermediate · Tech intermediate · Calculator experience new · Android

For language school, check month one against a proposed six-month deferral. Mark where a six-month wait would change the first ₹5,381 debit.

- A · ₹1,62,000 at 12% reducing for 36 months → EMI ₹5,381, interest ₹31,706
- B · ₹1,62,000 at 12.5% reducing for 36 months → EMI ₹5,419, interest ₹33,102

A has the lowest modelled interest plus fees. A and B differ by ₹1,396. Neither models the delay.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹5,826, cost including fee ₹30,270, 33 debits, last debit ₹5826.36. Cost change vs B −₹2,832.

### U013 · Meera · room deposit

Age 19 · Finance advanced · Tech advanced · Calculator experience new · Android

For room deposit, name each card and try to revise one term without replacing the others. Retain the 12% offer while negotiating B.

- A · ₹50,000 at 12% reducing for 24 months → EMI ₹2,354, interest ₹6,488
- B · ₹50,000 at 12% reducing for 36 months → EMI ₹1,661, interest ₹9,786

A has the lowest modelled interest plus fees. A and B differ by ₹3,298.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹1,679, cost including fee ₹10,433, 36 debits, last debit ₹1678.68. Cost change vs B ₹647.

### U014 · Yash · lab computer

Age 21 · Finance intermediate · Tech intermediate · Calculator experience frequent · Android

For lab computer, reconcile the headline with the last debit. Multiply the displayed ₹3,896 by 48 and check the gap.

- A · ₹1,40,000 at 15% reducing for 48 months → EMI ₹3,896, interest ₹47,023
- B · ₹1,40,000 at 16% reducing for 48 months → EMI ₹3,968, interest ₹50,447

A has the lowest modelled interest plus fees. A and B differ by ₹3,424.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹4,157, cost including fee ₹47,079, 45 debits, last debit ₹4157.31. Cost change vs B −₹3,368.

### U015 · Ali · certification

Age 19 · Finance advanced · Tech basic · Calculator experience new · iPhone

For certification, check what a second browser user could see before choosing private mode. Decide whether to leave the ₹94,000 estimate in history.

- A · ₹94,000 at 11.25% reducing for 24 months → EMI ₹4,392, interest ₹11,409
- B · ₹94,000 at 12.75% reducing for 24 months → EMI ₹4,458, interest ₹12,990

A has the lowest modelled interest plus fees. A and B differ by ₹1,580.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹4,491, cost including fee ₹13,785, 24 debits, last debit ₹4491.04. Cost change vs B ₹795.

## Salaried employees

### U016 · Anu · relocation

Age 61 · Finance advanced · Tech advanced · Calculator experience frequent · Android

For relocation, name each card and try to revise one term without replacing the others. Retain the 13.5% offer while negotiating B.

- A · ₹4,93,000 at 13.5% reducing for 12 months → EMI ₹44,149, interest ₹36,790
- B · ₹4,93,000 at 13.5% reducing for 24 months → EMI ₹23,554, interest ₹72,298

A has the lowest modelled interest plus fees. A and B differ by ₹35,508.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹57,905, cost including fee ₹28,145, 9 debits, last debit ₹57904.98. Cost change vs B −₹44,153.

### U017 · Ben · kitchen

Age 27 · Finance intermediate · Tech advanced · Calculator experience new · Android

For kitchen, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 7.

- A · ₹5,46,000 at 15% reducing for 24 months → EMI ₹26,474, interest ₹89,369
- B · ₹5,46,000 at 15% reducing for 24 months, ₹5,460 monthly plus ₹65,520 after EMI 7 → EMI ₹26,474, interest ₹61,885

B closes 7 months earlier and saves ₹27,484 before charges.

**Follow-up** · Remove the lump sum from B and keep the monthly extra. EMI ₹26,474, cost including fee ₹72,147, 20 debits, last debit ₹11406.43. Cost change vs B ₹10,262.

### U018 · Kiran · roof repair

Age 65 · Finance basic · Tech advanced · Calculator experience new · iPhone

For roof repair, find the final debit and align the year breakdown with a personal deadline. Map month 30 to a calendar deadline.

- A · ₹3,79,000 at 16% reducing for 30 months → EMI ₹15,411, interest ₹83,328
- B · ₹3,79,000 at 17.5% reducing for 30 months → EMI ₹15,688, interest ₹91,646

A has the lowest modelled interest plus fees. A and B differ by ₹8,318.

**Follow-up** · Extend B by six months and check the final debit. EMI ₹13,607, cost including fee ₹1,10,848, 36 debits, last debit ₹13606.88. Cost change vs B ₹19,202.

### U019 · Riya · nursery fees

Age 28 · Finance basic · Tech intermediate · Calculator experience occasional · Android

For nursery fees, check what a second browser user could see before choosing private mode. Decide whether to leave the ₹1,96,000 estimate in history.

- A · ₹1,96,000 at 12% reducing for 30 months → EMI ₹7,595, interest ₹31,839
- B · ₹1,96,000 at 13% reducing for 30 months → EMI ₹7,687, interest ₹34,623

A has the lowest modelled interest plus fees. A and B differ by ₹2,784.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹7,757, cost including fee ₹36,724, 30 debits, last debit ₹7757.45. Cost change vs B ₹2,101.

### U020 · Max · furniture

Age 67 · Finance advanced · Tech basic · Calculator experience new · Desktop then Android

For furniture, read the example and check flat early settlement assumptions. Explain the ₹16,075 gap to a second borrower.

- A · ₹2,45,000 at 9.5% reducing for 18 months → EMI ₹14,658, interest ₹18,838
- B · ₹2,45,000 at 9.5% flat for 18 months → EMI ₹15,551, interest ₹34,912

A has the lowest modelled interest plus fees. A and B differ by ₹16,075.

**Dealer follow-up** · Gap explanation by component. Check ₹3,06,000 cash price with ₹61,000 down.

- A · ₹14,581 × 18, 4.75% flat, F ₹0, U ₹0 → ₹3,23,458 outlay, gap +1.63 INR
- B · ₹11,382 × 24, 4.75% reducing, F ₹500, U ₹0 → ₹3,34,168 outlay, gap +14,603.43 INR
- C · ₹9,545 × 30, 4.75% flat, F ₹0, U ₹1,000 → ₹3,48,350 outlay, gap +10,955.31 INR

A has the lowest outlay at ₹3,23,458.

### U021 · Uma · appliances

Age 31 · Finance intermediate · Tech intermediate · Calculator experience new · Android

For appliances, put a 2% fee on A only and compare the net payout with B. Check whether ₹4,93,920 covers the invoice.

- A · ₹5,04,000 at 12% reducing for 48 months, ₹10,080 fee → EMI ₹13,272, interest ₹1,33,068
- B · ₹5,04,000 at 13.5% reducing for 48 months → EMI ₹13,646, interest ₹1,51,030

A has the lowest modelled interest plus fees. A and B differ by ₹7,882. A releases ₹4,93,920 after the deduction.

**Dealer follow-up** · Gap explanation by component. Check ₹6,30,000 cash price with ₹1,26,000 down.

- A · ₹13,020 × 48, 6.0% flat, F ₹0, U ₹0 → ₹7,50,960 outlay, gap +0.00 INR
- B · ₹12,273 × 54, 6.0% reducing, F ₹500, U ₹0 → ₹7,88,742 outlay, gap +75,047.66 INR
- C · ₹11,760 × 60, 6.0% flat, F ₹0, U ₹1,000 → ₹8,32,600 outlay, gap +38,769.23 INR

A has the lowest outlay at ₹7,50,960.

### U022 · Neel · solar panels

Age 30 · Finance advanced · Tech advanced · Calculator experience frequent · iPhone

For solar panels, reconcile the headline with the last debit. Multiply the displayed ₹9,338 by 18 and check the gap.

- A · ₹1,54,000 at 11.25% reducing for 18 months → EMI ₹9,338, interest ₹14,078
- B · ₹1,54,000 at 12.25% reducing for 18 months → EMI ₹9,409, interest ₹15,364

A has the lowest modelled interest plus fees. A and B differ by ₹1,286.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹11,125, cost including fee ₹12,875, 15 debits, last debit ₹11124.97. Cost change vs B −₹2,490.

### U023 · Eva · rental bond

Age 66 · Finance basic · Tech intermediate · Calculator experience frequent · Desktop then Android

For rental bond, paste the principal and check the nearest slider value before editing the rate. Keep ₹3,41,000 intact when switching rates.

- A · ₹3,41,000 at 9.5% reducing for 30 months → EMI ₹12,815, interest ₹43,437
- B · ₹3,41,000 at 11% reducing for 30 months → EMI ₹13,053, interest ₹50,585

A has the lowest modelled interest plus fees. A and B differ by ₹7,148.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹13,173, cost including fee ₹54,188, 30 debits, last debit ₹13172.93. Cost change vs B ₹3,603.

### U024 · Raj · family trip

Age 33 · Finance advanced · Tech advanced · Calculator experience new · Desktop then Android

For family trip, name each card and try to revise one term without replacing the others. Retain the 11.25% offer while negotiating B.

- A · ₹5,31,000 at 11.25% reducing for 36 months → EMI ₹17,447, interest ₹97,099
- B · ₹5,31,000 at 11.25% reducing for 48 months → EMI ₹13,789, interest ₹1,30,849

A has the lowest modelled interest plus fees. A and B differ by ₹33,750.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹18,783, cost including fee ₹88,833, 33 debits, last debit ₹18782.82. Cost change vs B −₹42,016.

### U025 · Sai · hospital bill

Age 26 · Finance advanced · Tech advanced · Calculator experience new · Desktop then Android

For hospital bill, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 5.

- A · ₹3,57,000 at 15% reducing for 36 months → EMI ₹12,376, interest ₹88,519
- B · ₹3,57,000 at 15% reducing for 36 months, ₹3,570 monthly plus ₹42,840 after EMI 5 → EMI ₹12,376, interest ₹52,202

B closes 13 months earlier and saves ₹36,317 before charges.

**Follow-up** · Remove the lump sum from B and keep the monthly extra. EMI ₹12,376, cost including fee ₹64,440, 27 debits, last debit ₹6856.74. Cost change vs B ₹12,239.

### U026 · Diya · home office

Age 43 · Finance intermediate · Tech intermediate · Calculator experience occasional · Desktop then Android

For home office, export both quotes and identify them without opening both files. Distinguish the 16% document from the 16.5% document.

- A · ₹2,39,000 at 16% reducing for 12 months → EMI ₹21,685, interest ₹21,216
- B · ₹2,39,000 at 16.5% reducing for 12 months → EMI ₹21,741, interest ₹21,895

A has the lowest modelled interest plus fees. A and B differ by ₹679.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹28,414, cost including fee ₹16,730, 9 debits, last debit ₹28414.48. Cost change vs B −₹5,165.

### U027 · Ajay · school bus

Age 52 · Finance basic · Tech intermediate · Calculator experience frequent · Desktop then Android

For school bus, find the final debit and align the year breakdown with a personal deadline. Map month 24 to a calendar deadline.

- A · ₹4,26,000 at 9.5% reducing for 24 months → EMI ₹19,560, interest ₹43,430
- B · ₹4,26,000 at 10.5% reducing for 24 months → EMI ₹19,756, interest ₹48,149

A has the lowest modelled interest plus fees. A and B differ by ₹4,719.

**Follow-up** · Extend B by six months and check the final debit. EMI ₹16,207, cost including fee ₹60,206, 30 debits, last debit ₹16206.88. Cost change vs B ₹12,058.

### U028 · Reva · wedding

Age 36 · Finance intermediate · Tech advanced · Calculator experience frequent · Desktop then Android

For wedding, put a 2% fee on A only and compare the net payout with B. Check whether ₹2,44,020 covers the invoice.

- A · ₹2,49,000 at 15% reducing for 60 months, ₹4,980 fee → EMI ₹5,924, interest ₹1,06,422
- B · ₹2,49,000 at 16.5% reducing for 60 months → EMI ₹6,122, interest ₹1,18,293

A has the lowest modelled interest plus fees. A and B differ by ₹6,891. A releases ₹2,44,020 after the deduction.

**Follow-up** · Give B the same deduction as A and check its cost. EMI ₹6,122, cost including fee ₹1,23,273, 60 debits, last debit ₹6121.55. Cost change vs B ₹4,980.

### U029 · Neil · insulation

Age 35 · Finance advanced · Tech intermediate · Calculator experience frequent · iPhone

For insulation, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 5.

- A · ₹5,24,000 at 16% reducing for 30 months → EMI ₹21,307, interest ₹1,15,208
- B · ₹5,24,000 at 16% reducing for 30 months, ₹5,240 monthly plus ₹62,880 after EMI 5 → EMI ₹21,307, interest ₹72,193

B closes 9 months earlier and saves ₹43,015 before charges.

**Follow-up** · Remove the lump sum from B and keep the monthly extra. EMI ₹21,307, cost including fee ₹88,140, 24 debits, last debit ₹1560.50. Cost change vs B ₹15,947.

### U030 · Sana · moving van

Age 33 · Finance intermediate · Tech basic · Calculator experience occasional · Desktop then Android

For moving van, check what a second browser user could see before choosing private mode. Decide whether to leave the ₹3,29,000 estimate in history.

- A · ₹3,29,000 at 12% reducing for 36 months → EMI ₹10,928, interest ₹64,390
- B · ₹3,29,000 at 13% reducing for 36 months → EMI ₹11,085, interest ₹70,071

A has the lowest modelled interest plus fees. A and B differ by ₹5,681.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹11,911, cost including fee ₹64,065, 33 debits, last debit ₹11911.08. Cost change vs B −₹6,006.

### U031 · Vinay · cycle

Age 36 · Finance advanced · Tech basic · Calculator experience new · iPhone

For cycle, paste the principal and check the nearest slider value before editing the rate. Keep ₹29,900 intact when switching rates.

- A · ₹29,900 at 11.25% reducing for 60 months → EMI ₹654, interest ₹9,330
- B · ₹29,900 at 12.25% reducing for 60 months → EMI ₹669, interest ₹10,234

A has the lowest modelled interest plus fees. A and B differ by ₹904.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹680, cost including fee ₹10,919, 60 debits, last debit ₹680.32. Cost change vs B ₹685.

### U032 · Arun · extension

Age 29 · Finance basic · Tech advanced · Calculator experience occasional · Android

For extension, check month one against a proposed six-month deferral. Mark where a six-month wait would change the first ₹13,850 debit.

- A · ₹4,17,000 at 12% reducing for 36 months → EMI ₹13,850, interest ₹81,613
- B · ₹4,17,000 at 12.5% reducing for 36 months → EMI ₹13,950, interest ₹85,206

A has the lowest modelled interest plus fees. A and B differ by ₹3,593. Neither models the delay.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹14,997, cost including fee ₹77,917, 33 debits, last debit ₹14997.49. Cost change vs B −₹7,289.

### U033 · Preeti · childcare

Age 24 · Finance advanced · Tech advanced · Calculator experience frequent · Android

For childcare, find the final debit and align the year breakdown with a personal deadline. Map month 9 to a calendar deadline.

- A · ₹2,05,000 at 16% reducing for 9 months → EMI ₹24,323, interest ₹13,908
- B · ₹2,05,000 at 17.5% reducing for 9 months → EMI ₹24,471, interest ₹15,236

A has the lowest modelled interest plus fees. A and B differ by ₹1,328.

**Follow-up** · Extend B by six months and check the final debit. EMI ₹15,315, cost including fee ₹24,724, 15 debits, last debit ₹15314.93. Cost change vs B ₹9,488.

### U034 · Avi · fridge

Age 33 · Finance intermediate · Tech basic · Calculator experience frequent · Desktop then Android

For fridge, read the example and check flat early settlement assumptions. Explain the ₹4,771 gap to a second borrower.

- A · ₹35,000 at 15% reducing for 24 months → EMI ₹1,697, interest ₹5,729
- B · ₹35,000 at 15% flat for 24 months → EMI ₹1,896, interest ₹10,500

A has the lowest modelled interest plus fees. A and B differ by ₹4,771.

**Dealer follow-up** · Gap explanation by component. Check ₹44,000 cash price with ₹9,000 down.

- A · ₹1,677 × 24, 7.5% flat, F ₹0, U ₹0 → ₹49,248 outlay, gap -1.74 INR
- B · ₹1,415 × 30, 7.5% reducing, F ₹500, U ₹0 → ₹51,450 outlay, gap +3,098.26 INR
- C · ₹1,249 × 36, 7.5% flat, F ₹0, U ₹1,000 → ₹54,964 outlay, gap +1,705.31 INR

A has the lowest outlay at ₹49,248.

### U035 · Maya · course upgrade

Age 32 · Finance basic · Tech basic · Calculator experience new · Android

For course upgrade, export both quotes and identify them without opening both files. Distinguish the 15% document from the 16.5% document.

- A · ₹99,000 at 15% reducing for 12 months → EMI ₹8,936, interest ₹8,227
- B · ₹99,000 at 16.5% reducing for 12 months → EMI ₹9,006, interest ₹9,070

A has the lowest modelled interest plus fees. A and B differ by ₹843.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹9,041, cost including fee ₹9,492, 12 debits, last debit ₹9041.02. Cost change vs B ₹423.

## Private-sector professionals

### U036 · Nikhil · workstation

Age 63 · Finance intermediate · Tech intermediate · Calculator experience new · iPhone

For workstation, export both quotes and identify them without opening both files. Distinguish the 16% document from the 17% document.

- A · ₹2,94,000 at 16% reducing for 30 months → EMI ₹11,955, interest ₹64,640
- B · ₹2,94,000 at 17% reducing for 30 months → EMI ₹12,098, interest ₹68,934

A has the lowest modelled interest plus fees. A and B differ by ₹4,294.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹13,180, cost including fee ₹61,856, 27 debits, last debit ₹13179.85. Cost change vs B −₹7,078.

### U037 · Tina · executive MBA

Age 33 · Finance advanced · Tech basic · Calculator experience new · Android

For executive MBA, check month one against a proposed six-month deferral. Mark where a six-month wait would change the first ₹16,794 debit.

- A · ₹3,43,000 at 16% reducing for 24 months → EMI ₹16,794, interest ₹60,064
- B · ₹3,43,000 at 17.5% reducing for 24 months → EMI ₹17,041, interest ₹65,989

A has the lowest modelled interest plus fees. A and B differ by ₹5,925. Neither models the delay.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹17,165, cost including fee ₹68,970, 24 debits, last debit ₹17165.43. Cost change vs B ₹2,981.

### U038 · Abel · EV charger

Age 32 · Finance basic · Tech advanced · Calculator experience frequent · Android

For EV charger, name each card and try to revise one term without replacing the others. Retain the 13.5% offer while negotiating B.

- A · ₹2,26,000 at 13.5% reducing for 12 months → EMI ₹20,239, interest ₹16,865
- B · ₹2,26,000 at 13.5% reducing for 24 months → EMI ₹10,798, interest ₹33,143

A has the lowest modelled interest plus fees. A and B differ by ₹16,277.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹26,545, cost including fee ₹12,902, 9 debits, last debit ₹26544.68. Cost change vs B −₹20,240.

### U039 · Pia · standing desk

Age 36 · Finance advanced · Tech intermediate · Calculator experience occasional · Android

For standing desk, paste the principal and check the nearest slider value before editing the rate. Keep ₹1,71,000 intact when switching rates.

- A · ₹1,71,000 at 10% reducing for 12 months → EMI ₹15,034, interest ₹9,403
- B · ₹1,71,000 at 11.5% reducing for 12 months → EMI ₹15,153, interest ₹10,838

A has the lowest modelled interest plus fees. A and B differ by ₹1,435.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹15,213, cost including fee ₹11,558, 12 debits, last debit ₹15213.15. Cost change vs B ₹720.

### U040 · Vik · overseas transfer

Age 37 · Finance basic · Tech basic · Calculator experience frequent · iPhone

For overseas transfer, put a 2% fee on A only and compare the net payout with B. Check whether ₹3,59,660 covers the invoice.

- A · ₹3,67,000 at 12% reducing for 18 months, ₹7,340 fee → EMI ₹22,380, interest ₹35,847
- B · ₹3,67,000 at 13.5% reducing for 18 months → EMI ₹22,637, interest ₹40,466

B has the lowest modelled interest plus fees. A and B differ by ₹2,722. A releases ₹3,59,660 after the deduction.

**Follow-up** · Give B the same deduction as A and check its cost. EMI ₹22,637, cost including fee ₹47,806, 18 debits, last debit ₹22636.97. Cost change vs B ₹7,340.

### U041 · Lila · sound studio

Age 47 · Finance advanced · Tech basic · Calculator experience new · Desktop then Android

For sound studio, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 3.

- A · ₹7,22,000 at 11.25% reducing for 36 months → EMI ₹23,723, interest ₹1,32,025
- B · ₹7,22,000 at 11.25% reducing for 36 months, ₹7,220 monthly plus ₹86,640 after EMI 3 → EMI ₹23,723, interest ₹76,624

B closes 12 months earlier and saves ₹55,402 before charges.

**Follow-up** · Remove the lump sum from B and keep the monthly extra. EMI ₹23,723, cost including fee ₹96,628, 27 debits, last debit ₹14112.21. Cost change vs B ₹20,005.

### U042 · Om · equipment

Age 23 · Finance intermediate · Tech advanced · Calculator experience frequent · Android

For equipment, reconcile the headline with the last debit. Multiply the displayed ₹16,891 by 60 and check the gap.

- A · ₹7,10,000 at 15% reducing for 60 months → EMI ₹16,891, interest ₹3,03,451
- B · ₹7,10,000 at 16% reducing for 60 months → EMI ₹17,266, interest ₹3,25,949

A has the lowest modelled interest plus fees. A and B differ by ₹22,498.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹17,862, cost including fee ₹3,08,154, 57 debits, last debit ₹17862.34. Cost change vs B −₹17,796.

### U043 · Dia · sabbatical

Age 50 · Finance intermediate · Tech basic · Calculator experience occasional · iPhone

For sabbatical, check what a second browser user could see before choosing private mode. Decide whether to leave the ₹7,97,000 estimate in history.

- A · ₹7,97,000 at 11.25% reducing for 24 months → EMI ₹37,239, interest ₹96,737
- B · ₹7,97,000 at 11.75% reducing for 24 months → EMI ₹37,425, interest ₹1,01,190

A has the lowest modelled interest plus fees. A and B differ by ₹4,453.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹37,704, cost including fee ₹1,07,894, 24 debits, last debit ₹37703.92. Cost change vs B ₹6,704.

### U044 · Sam · lease buyout

Age 43 · Finance basic · Tech basic · Calculator experience new · Android

For lease buyout, read the example and check flat early settlement assumptions. Explain the ₹35,624 gap to a second borrower.

- A · ₹1,21,000 at 13.5% reducing for 60 months → EMI ₹2,784, interest ₹46,051
- B · ₹1,21,000 at 13.5% flat for 60 months → EMI ₹3,378, interest ₹81,675

A has the lowest modelled interest plus fees. A and B differ by ₹35,624.

**Follow-up** · Pay an extra 1% of principal each month under B. EMI ₹3,378, cost including fee ₹81,675, 45 debits, last debit ₹806.67. Cost change vs B ₹0.

### U045 · Gita · renovation

Age 42 · Finance intermediate · Tech advanced · Calculator experience occasional · Desktop then Android

For renovation, find the final debit and align the year breakdown with a personal deadline. Map month 12 to a calendar deadline.

- A · ₹3,28,000 at 16% reducing for 12 months → EMI ₹29,760, interest ₹29,117
- B · ₹3,28,000 at 17% reducing for 12 months → EMI ₹29,915, interest ₹30,982

A has the lowest modelled interest plus fees. A and B differ by ₹1,865.

**Follow-up** · Extend B by six months and check the final debit. EMI ₹20,772, cost including fee ₹45,901, 18 debits, last debit ₹20772.27. Cost change vs B ₹14,919.

## Self-employed and business owners

### U046 · Hari · bakery oven

Age 49 · Finance basic · Tech intermediate · Calculator experience frequent · iPhone

For bakery oven, put a 2% fee on A only and compare the net payout with B. Check whether ₹5,37,040 covers the invoice.

- A · ₹5,48,000 at 13.5% reducing for 9 months, ₹10,960 fee → EMI ₹64,365, interest ₹31,285
- B · ₹5,48,000 at 14.5% reducing for 9 months → EMI ₹64,626, interest ₹33,638

B has the lowest modelled interest plus fees. A and B differ by ₹8,606. A releases ₹5,37,040 after the deduction.

**Dealer follow-up** · Gap explanation by component. Check ₹6,85,000 cash price with ₹1,37,000 down.

- A · ₹63,971 × 9, 6.75% flat, F ₹0, U ₹0 → ₹7,12,739 outlay, gap -3.33 INR
- B · ₹40,072 × 15, 6.75% reducing, F ₹500, U ₹0 → ₹7,38,080 outlay, gap +26,372.21 INR
- C · ₹30,091 × 21, 6.75% flat, F ₹0, U ₹1,000 → ₹7,69,911 outlay, gap +17,152.38 INR

A has the lowest outlay at ₹7,12,739.

### U047 · Nita · textile stock

Age 26 · Finance intermediate · Tech intermediate · Calculator experience frequent · Android

For textile stock, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 3.

- A · ₹4,80,000 at 9.5% reducing for 18 months → EMI ₹28,717, interest ₹36,906
- B · ₹4,80,000 at 9.5% reducing for 18 months, ₹4,800 monthly plus ₹57,600 after EMI 3 → EMI ₹28,717, interest ₹25,879

B closes 4 months earlier and saves ₹11,027 before charges.

**Follow-up** · Remove the lump sum from B and keep the monthly extra. EMI ₹28,717, cost including fee ₹31,498, 16 debits, last debit ₹8743.26. Cost change vs B ₹5,619.

### U048 · Kabir · printing press

Age 32 · Finance intermediate · Tech intermediate · Calculator experience frequent · Android

For printing press, export both quotes and identify them without opening both files. Distinguish the 13.5% document from the 14.5% document.

- A · ₹9,02,000 at 13.5% reducing for 12 months → EMI ₹80,776, interest ₹67,311
- B · ₹9,02,000 at 14.5% reducing for 12 months → EMI ₹81,200, interest ₹72,404

A has the lowest modelled interest plus fees. A and B differ by ₹5,093.

**Dealer follow-up** · Opt-in quote retention. Check ₹11,28,000 cash price with ₹2,26,000 down.

- A · ₹80,240 × 12, 6.75% flat, F ₹0, U ₹0 → ₹11,88,880 outlay, gap -4.68 INR
- B · ₹55,937 × 18, 6.75% reducing, F ₹500, U ₹0 → ₹12,32,866 outlay, gap +52,521.12 INR
- C · ₹44,160 × 24, 6.75% flat, F ₹0, U ₹1,000 → ₹12,86,840 outlay, gap +31,779.74 INR

A has the lowest outlay at ₹11,88,880.

### U049 · Veda · tailoring unit

Age 34 · Finance basic · Tech advanced · Calculator experience frequent · Android

For tailoring unit, read the example and check flat early settlement assumptions. Explain the ₹82,039 gap to a second borrower.

- A · ₹7,45,000 at 9.5% reducing for 30 months → EMI ₹27,997, interest ₹94,899
- B · ₹7,45,000 at 9.5% flat for 30 months → EMI ₹30,731, interest ₹1,76,938

A has the lowest modelled interest plus fees. A and B differ by ₹82,039.

**Follow-up** · Pay an extra 1% of principal each month under B. EMI ₹30,731, cost including fee ₹1,76,938, 25 debits, last debit ₹5587.50. Cost change vs B ₹0.

### U050 · John · food cart

Age 43 · Finance advanced · Tech basic · Calculator experience new · Android

For food cart, paste the principal and check the nearest slider value before editing the rate. Keep ₹13,20,000 intact when switching rates.

- A · ₹13,20,000 at 10% reducing for 18 months → EMI ₹79,275, interest ₹1,06,956
- B · ₹13,20,000 at 10.5% reducing for 18 months → EMI ₹79,580, interest ₹1,12,432

A has the lowest modelled interest plus fees. A and B differ by ₹5,476.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹94,285, cost including fee ₹94,278, 15 debits, last debit ₹94285.18. Cost change vs B −₹18,155.

### U051 · Rani · dairy chiller

Age 28 · Finance advanced · Tech basic · Calculator experience new · Android

For dairy chiller, check month one against a proposed six-month deferral. Mark where a six-month wait would change the first ₹5,444 debit.

- A · ₹91,000 at 9.5% reducing for 18 months → EMI ₹5,444, interest ₹6,997
- B · ₹91,000 at 11% reducing for 18 months → EMI ₹5,507, interest ₹8,129

A has the lowest modelled interest plus fees. A and B differ by ₹1,133. Neither models the delay.

**Dealer follow-up** · Gap explanation by component. Check ₹1,14,000 cash price with ₹23,000 down.

- A · ₹5,416 × 18, 4.75% flat, F ₹0, U ₹0 → ₹1,20,488 outlay, gap +3.97 INR
- B · ₹4,228 × 24, 4.75% reducing, F ₹500, U ₹0 → ₹1,24,472 outlay, gap +5,118.99 INR
- C · ₹3,545 × 30, 4.75% flat, F ₹0, U ₹1,000 → ₹1,30,350 outlay, gap +4,061.45 INR

A has the lowest outlay at ₹1,20,488.

### U052 · Omar · clinic fitout

Age 52 · Finance basic · Tech basic · Calculator experience frequent · iPhone

For clinic fitout, name each card and try to revise one term without replacing the others. Retain the 12% offer while negotiating B.

- A · ₹13,40,000 at 12% reducing for 60 months → EMI ₹29,808, interest ₹4,48,454
- B · ₹13,40,000 at 12% reducing for 72 months → EMI ₹26,197, interest ₹5,46,203

A has the lowest modelled interest plus fees. A and B differ by ₹97,749.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹30,956, cost including fee ₹4,24,497, 57 debits, last debit ₹30956.09. Cost change vs B −₹1,21,705.

### U053 · Neha · salon chairs

Age 53 · Finance basic · Tech intermediate · Calculator experience occasional · Android

For salon chairs, check what a second browser user could see before choosing private mode. Decide whether to leave the ₹2,86,000 estimate in history.

- A · ₹2,86,000 at 12% reducing for 9 months → EMI ₹33,388, interest ₹14,490
- B · ₹2,86,000 at 12.5% reducing for 9 months → EMI ₹33,456, interest ₹15,102

A has the lowest modelled interest plus fees. A and B differ by ₹612.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹33,558, cost including fee ₹16,021, 9 debits, last debit ₹33557.86. Cost change vs B ₹919.

### U054 · Irfan · delivery stock

Age 62 · Finance basic · Tech basic · Calculator experience new · Android

For delivery stock, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 7.

- A · ₹11,78,000 at 11.25% reducing for 60 months → EMI ₹25,760, interest ₹3,67,581
- B · ₹11,78,000 at 11.25% reducing for 60 months, ₹11,780 monthly plus ₹1,41,360 after EMI 7 → EMI ₹25,760, interest ₹1,80,825

B closes 27 months earlier and saves ₹1,86,756 before charges.

**Follow-up** · Remove the lump sum from B and keep the monthly extra. EMI ₹25,760, cost including fee ₹2,23,673, 38 debits, last debit ₹12704.14. Cost change vs B ₹42,848.

### U055 · Lara · pottery kiln

Age 49 · Finance basic · Tech advanced · Calculator experience new · Android

For pottery kiln, find the final debit and align the year breakdown with a personal deadline. Map month 18 to a calendar deadline.

- A · ₹8,15,000 at 11.25% reducing for 18 months → EMI ₹49,417, interest ₹74,504
- B · ₹8,15,000 at 12.25% reducing for 18 months → EMI ₹49,795, interest ₹81,311

A has the lowest modelled interest plus fees. A and B differ by ₹6,807.

**Follow-up** · Extend B by six months and check the final debit. EMI ₹38,460, cost including fee ₹1,08,042, 24 debits, last debit ₹38460.10. Cost change vs B ₹26,731.

## Personal-loan users

### U056 · Akash · debt consolidation

Age 33 · Finance intermediate · Tech advanced · Calculator experience frequent · iPhone

For debt consolidation, put a 2% fee on A only and compare the net payout with B. Check whether ₹1,47,000 covers the invoice.

- A · ₹1,50,000 at 12% reducing for 12 months, ₹3,000 fee → EMI ₹13,327, interest ₹9,928
- B · ₹1,50,000 at 15% reducing for 12 months → EMI ₹13,539, interest ₹12,465

B has the lowest modelled interest plus fees. A and B differ by ₹463. A releases ₹1,47,000 after the deduction.

**Follow-up** · Give B the same deduction as A and check its cost. EMI ₹13,539, cost including fee ₹15,465, 12 debits, last debit ₹13538.75. Cost change vs B ₹3,000.

### U057 · Simi · medical travel

Age 68 · Finance advanced · Tech intermediate · Calculator experience occasional · iPhone

For medical travel, name each card and try to revise one term without replacing the others. Retain the 13.5% offer while negotiating B.

- A · ₹2,59,000 at 13.5% reducing for 30 months → EMI ₹10,220, interest ₹47,601
- B · ₹2,59,000 at 13.5% reducing for 42 months → EMI ₹7,772, interest ₹67,417

A has the lowest modelled interest plus fees. A and B differ by ₹19,816.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹7,868, cost including fee ₹71,438, 42 debits, last debit ₹7867.58. Cost change vs B ₹4,021.

### U058 · Jaya · emergency repair

Age 25 · Finance intermediate · Tech intermediate · Calculator experience frequent · Desktop then Android

For emergency repair, check what a second browser user could see before choosing private mode. Decide whether to leave the ₹3,49,000 estimate in history.

- A · ₹3,49,000 at 15% reducing for 24 months → EMI ₹16,922, interest ₹57,124
- B · ₹3,49,000 at 16% reducing for 24 months → EMI ₹17,088, interest ₹61,115

A has the lowest modelled interest plus fees. A and B differ by ₹3,991.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹19,164, cost including fee ₹53,444, 21 debits, last debit ₹19163.98. Cost change vs B −₹7,671.

### U059 · Pavan · education dues

Age 40 · Finance advanced · Tech basic · Calculator experience occasional · Android

For education dues, reconcile the headline with the last debit. Multiply the displayed ₹11,152 by 60 and check the gap.

- A · ₹5,10,000 at 11.25% reducing for 60 months → EMI ₹11,152, interest ₹1,59,140
- B · ₹5,10,000 at 12.25% reducing for 60 months → EMI ₹11,409, interest ₹1,74,552

A has the lowest modelled interest plus fees. A and B differ by ₹15,413.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹11,604, cost including fee ₹1,86,244, 60 debits, last debit ₹11604.07. Cost change vs B ₹11,692.

### U060 · Aria · dental work

Age 54 · Finance advanced · Tech basic · Calculator experience new · Desktop then Android

For dental work, read the example and check flat early settlement assumptions. Explain the ₹15,081 gap to a second borrower.

- A · ₹1,63,000 at 10% reducing for 24 months → EMI ₹7,522, interest ₹17,519
- B · ₹1,63,000 at 10% flat for 24 months → EMI ₹8,150, interest ₹32,600

A has the lowest modelled interest plus fees. A and B differ by ₹15,081.

**Follow-up** · Pay an extra 1% of principal each month under B. EMI ₹8,150, cost including fee ₹32,600, 20 debits, last debit ₹9780.00. Cost change vs B ₹0.

### U061 · Sid · family event

Age 44 · Finance advanced · Tech basic · Calculator experience occasional · iPhone

For family event, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 7.

- A · ₹1,05,000 at 9.5% reducing for 24 months → EMI ₹4,821, interest ₹10,705
- B · ₹1,05,000 at 9.5% reducing for 24 months, ₹1,050 monthly plus ₹12,600 after EMI 7 → EMI ₹4,821, interest ₹7,451

B closes 6 months earlier and saves ₹3,254 before charges.

**Follow-up** · Remove the lump sum from B and keep the monthly extra. EMI ₹4,821, cost including fee ₹8,672, 20 debits, last debit ₹2122.42. Cost change vs B ₹1,221.

### U062 · Kim · rent arrears

Age 50 · Finance basic · Tech advanced · Calculator experience frequent · iPhone

For rent arrears, paste the principal and check the nearest slider value before editing the rate. Keep ₹74,000 intact when switching rates.

- A · ₹74,000 at 16% reducing for 48 months → EMI ₹2,097, interest ₹26,665
- B · ₹74,000 at 17% reducing for 48 months → EMI ₹2,135, interest ₹28,493

A has the lowest modelled interest plus fees. A and B differ by ₹1,828.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹2,235, cost including fee ₹26,583, 45 debits, last debit ₹2235.17. Cost change vs B −₹1,911.

### U063 · Zain · house painting

Age 45 · Finance intermediate · Tech advanced · Calculator experience occasional · iPhone

For house painting, find the final debit and align the year breakdown with a personal deadline. Map month 30 to a calendar deadline.

- A · ₹5,04,000 at 9.5% reducing for 30 months → EMI ₹18,940, interest ₹64,200
- B · ₹5,04,000 at 10% reducing for 30 months → EMI ₹19,057, interest ₹67,709

A has the lowest modelled interest plus fees. A and B differ by ₹3,509.

**Follow-up** · Extend B by six months and check the final debit. EMI ₹16,263, cost including fee ₹81,456, 36 debits, last debit ₹16262.66. Cost change vs B ₹13,747.

### U064 · Indu · legal costs

Age 31 · Finance basic · Tech basic · Calculator experience occasional · Android

For legal costs, export both quotes and identify them without opening both files. Distinguish the 11.25% document from the 12.75% document.

- A · ₹1,42,000 at 11.25% reducing for 48 months → EMI ₹3,687, interest ₹34,992
- B · ₹1,42,000 at 12.75% reducing for 48 months → EMI ₹3,792, interest ₹40,012

A has the lowest modelled interest plus fees. A and B differ by ₹5,020.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹3,986, cost including fee ₹37,381, 45 debits, last debit ₹3986.24. Cost change vs B −₹2,631.

### U065 · Naveen · plumbing

Age 68 · Finance advanced · Tech basic · Calculator experience occasional · iPhone

For plumbing, put a 2% fee on A only and compare the net payout with B. Check whether ₹2,40,100 covers the invoice.

- A · ₹2,45,000 at 12% reducing for 24 months, ₹4,900 fee → EMI ₹11,533, interest ₹31,792
- B · ₹2,45,000 at 12.5% reducing for 24 months → EMI ₹11,590, interest ₹33,167

B has the lowest modelled interest plus fees. A and B differ by ₹3,525. A releases ₹2,40,100 after the deduction.

**Follow-up** · Give B the same deduction as A and check its cost. EMI ₹11,590, cost including fee ₹38,067, 24 debits, last debit ₹11590.29. Cost change vs B ₹4,900.

## Home and land loan users

### U066 · Sara · first flat

Age 37 · Finance intermediate · Tech advanced · Calculator experience frequent · Android

For first flat, name each card and try to revise one term without replacing the others. Retain the 8.5% offer while negotiating B.

- A · ₹35,00,000 at 8.5% reducing for 240 months → EMI ₹30,374, interest ₹37,89,715
- B · ₹35,00,000 at 9% reducing for 240 months → EMI ₹31,490, interest ₹40,57,698

A has the lowest modelled interest plus fees. A and B differ by ₹2,67,983.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹31,634, cost including fee ₹39,97,156, 237 debits, last debit ₹31633.57. Cost change vs B −₹60,542.

### U067 · Manu · plot

Age 29 · Finance advanced · Tech basic · Calculator experience frequent · iPhone

For plot, find the final debit and align the year breakdown with a personal deadline. Map month 180 to a calendar deadline.

- A · ₹53,90,000 at 8% reducing for 180 months → EMI ₹51,510, interest ₹38,81,737
- B · ₹53,90,000 at 9% reducing for 180 months → EMI ₹54,669, interest ₹44,50,414

A has the lowest modelled interest plus fees. A and B differ by ₹5,68,678.

**Follow-up** · Extend B by six months and check the final debit. EMI ₹53,837, cost including fee ₹46,23,736, 186 debits, last debit ₹53837.29. Cost change vs B ₹1,73,322.

### U068 · Rita · townhouse

Age 60 · Finance intermediate · Tech basic · Calculator experience new · Android

For townhouse, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 5.

- A · ₹30,26,000 at 8.25% reducing for 120 months → EMI ₹37,115, interest ₹14,27,762
- B · ₹30,26,000 at 8.25% reducing for 120 months, ₹30,260 monthly plus ₹3,63,120 after EMI 5 → EMI ₹37,115, interest ₹4,72,029

B closes 73 months earlier and saves ₹9,55,733 before charges.

**Follow-up** · Remove the lump sum from B and keep the monthly extra. EMI ₹37,115, cost including fee ₹6,05,499, 54 debits, last debit ₹60640.56. Cost change vs B ₹1,33,470.

### U069 · Adi · construction

Age 33 · Finance basic · Tech advanced · Calculator experience frequent · Android

For construction, check month one against a proposed six-month deferral. Mark where a six-month wait would change the first ₹69,210 debit.

- A · ₹71,34,000 at 8.25% reducing for 180 months → EMI ₹69,210, interest ₹53,23,766
- B · ₹71,34,000 at 9.25% reducing for 180 months → EMI ₹73,423, interest ₹60,82,064

A has the lowest modelled interest plus fees. A and B differ by ₹7,58,298. Neither models the delay.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹76,662, cost including fee ₹66,65,219, 180 debits, last debit ₹76662.33. Cost change vs B ₹5,83,155.

### U070 · Anil · farmhouse

Age 57 · Finance advanced · Tech intermediate · Calculator experience frequent · Android

For farmhouse, reconcile the headline with the last debit. Multiply the displayed ₹50,050 by 120 and check the gap.

- A · ₹39,51,000 at 9% reducing for 120 months → EMI ₹50,050, interest ₹20,54,952
- B · ₹39,51,000 at 10.5% reducing for 120 months → EMI ₹53,313, interest ₹24,46,538

A has the lowest modelled interest plus fees. A and B differ by ₹3,91,586.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹54,089, cost including fee ₹23,77,447, 117 debits, last debit ₹54089.29. Cost change vs B −₹69,091.

### U071 · Lina · apartment

Age 61 · Finance intermediate · Tech intermediate · Calculator experience occasional · Android

For apartment, export both quotes and identify them without opening both files. Distinguish the 8.5% document from the 9% document.

- A · ₹37,20,000 at 8.5% reducing for 300 months → EMI ₹29,954, interest ₹52,66,334
- B · ₹37,20,000 at 9% reducing for 300 months → EMI ₹31,218, interest ₹56,45,431

A has the lowest modelled interest plus fees. A and B differ by ₹3,79,097.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹33,150, cost including fee ₹62,25,094, 300 debits, last debit ₹33150.31. Cost change vs B ₹5,79,662.

### U072 · Dinesh · refinance

Age 60 · Finance basic · Tech basic · Calculator experience frequent · Desktop then Android

For refinance, put a 2% fee on A only and compare the net payout with B. Check whether ₹56,63,420 covers the invoice.

- A · ₹57,79,000 at 8.5% reducing for 120 months, ₹1,15,580 fee → EMI ₹71,651, interest ₹28,19,160
- B · ₹57,79,000 at 10% reducing for 120 months → EMI ₹76,370, interest ₹33,85,389

A has the lowest modelled interest plus fees. A and B differ by ₹4,50,650. A releases ₹56,63,420 after the deduction.

**Follow-up** · Give B the same deduction as A and check its cost. EMI ₹76,370, cost including fee ₹35,00,969, 120 debits, last debit ₹76369.91. Cost change vs B ₹1,15,580.

### U073 · Nora · land registration

Age 33 · Finance advanced · Tech basic · Calculator experience occasional · Android

For land registration, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 7.

- A · ₹63,99,000 at 8.5% reducing for 180 months → EMI ₹63,013, interest ₹49,43,427
- B · ₹63,99,000 at 8.5% reducing for 180 months, ₹63,990 monthly plus ₹7,67,880 after EMI 7 → EMI ₹63,013, interest ₹12,06,119

B closes 126 months earlier and saves ₹37,37,308 before charges.

**Follow-up** · Remove the lump sum from B and keep the monthly extra. EMI ₹63,013, cost including fee ₹15,44,073, 63 debits, last debit ₹68856.92. Cost change vs B ₹3,37,954.

### U074 · Balu · resale flat

Age 23 · Finance advanced · Tech intermediate · Calculator experience frequent · Android

For resale flat, read the example and check flat early settlement assumptions. Explain the ₹11,49,834 gap to a second borrower.

- A · ₹21,93,000 at 9% reducing for 180 months → EMI ₹22,243, interest ₹18,10,716
- B · ₹21,93,000 at 9% flat for 180 months → EMI ₹28,631, interest ₹29,60,550

A has the lowest modelled interest plus fees. A and B differ by ₹11,49,834.

**Follow-up** · Pay an extra 1% of principal each month under B. EMI ₹28,631, cost including fee ₹29,60,550, 102 debits, last debit ₹46905.83. Cost change vs B ₹0.

### U075 · Jai · duplex

Age 51 · Finance advanced · Tech intermediate · Calculator experience frequent · Android

For duplex, find the final debit and align the year breakdown with a personal deadline. Map month 180 to a calendar deadline.

- A · ₹29,95,000 at 8.5% reducing for 180 months → EMI ₹29,493, interest ₹23,13,731
- B · ₹29,95,000 at 10% reducing for 180 months → EMI ₹32,184, interest ₹27,98,196

A has the lowest modelled interest plus fees. A and B differ by ₹4,84,465.

**Follow-up** · Extend B by six months and check the final debit. EMI ₹31,738, cost including fee ₹29,08,283, 186 debits, last debit ₹31738.08. Cost change vs B ₹1,10,087.

## Vehicle and two-wheeler buyers

### U076 · Mira · hatchback

Age 62 · Finance advanced · Tech basic · Calculator experience new · iPhone

For hatchback, reduce principal by the additional deposit and reconstruct full cash outlay. Account for the ₹80,000 deposit separately.

- A · ₹8,00,000 at 9.5% reducing for 48 months → EMI ₹20,099, interest ₹1,64,728
- B · ₹7,20,000 at 9.5% reducing for 48 months → EMI ₹18,089, interest ₹1,48,256

B needs ₹80,000 more upfront. With that deposit the overall outlay falls by ₹16,473.

**Dealer follow-up** · Separate deposit per offer. Check ₹10,00,000 cash price with ₹2,00,000 down.

- A · ₹19,833 × 48, 4.75% flat, F ₹0, U ₹0 → ₹11,51,984 outlay, gap -13.45 INR
- B · ₹18,648 × 54, 4.75% reducing, F ₹500, U ₹0 → ₹12,06,992 outlay, gap +104,539.41 INR
- C · ₹17,833 × 60, 4.75% flat, F ₹0, U ₹1,000 → ₹12,70,980 outlay, gap +64,630.30 INR

A has the lowest outlay at ₹11,51,984.

### U077 · Rohan · motorcycle

Age 31 · Finance advanced · Tech advanced · Calculator experience new · iPhone

For motorcycle, reduce principal by the additional deposit and reconstruct full cash outlay. Account for the ₹41,300 deposit separately.

- A · ₹4,13,000 at 13.5% reducing for 60 months → EMI ₹9,503, interest ₹1,57,184
- B · ₹3,71,700 at 13.5% reducing for 60 months → EMI ₹8,553, interest ₹1,41,466

B needs ₹41,300 more upfront. With that deposit the overall outlay falls by ₹15,718.

**Dealer follow-up** · Separate deposit per offer. Check ₹5,16,000 cash price with ₹1,03,000 down.

- A · ₹9,206 × 60, 6.75% flat, F ₹0, U ₹0 → ₹6,55,360 outlay, gap -20.56 INR
- B · ₹8,925 × 66, 6.75% reducing, F ₹500, U ₹0 → ₹6,92,050 outlay, gap +77,431.39 INR
- C · ₹8,748 × 72, 6.75% flat, F ₹0, U ₹1,000 → ₹7,33,856 outlay, gap +35,296.09 INR

A has the lowest outlay at ₹6,55,360.

### U078 · Esha · moped

Age 59 · Finance advanced · Tech intermediate · Calculator experience frequent · Desktop then Android

For moped, read the example and check flat early settlement assumptions. Explain the ₹22,107 gap to a second borrower.

- A · ₹83,700 at 15% reducing for 48 months → EMI ₹2,329, interest ₹28,113
- B · ₹83,700 at 15% flat for 48 months → EMI ₹2,790, interest ₹50,220

A has the lowest modelled interest plus fees. A and B differ by ₹22,107.

**Dealer follow-up** · Gap explanation by component. Check ₹1,04,700 cash price with ₹21,000 down.

- A · ₹2,267 × 48, 7.5% flat, F ₹0, U ₹0 → ₹1,29,816 outlay, gap +4.62 INR
- B · ₹2,143 × 54, 7.5% reducing, F ₹500, U ₹0 → ₹1,36,722 outlay, gap +13,760.19 INR
- C · ₹2,058 × 60, 7.5% flat, F ₹0, U ₹1,000 → ₹1,45,480 outlay, gap +6,103.64 INR

A has the lowest outlay at ₹1,29,816.

### U079 · Alex · van

Age 30 · Finance intermediate · Tech intermediate · Calculator experience new · Android

For van, reduce principal by the additional deposit and reconstruct full cash outlay. Account for the ₹27,000 deposit separately.

- A · ₹2,70,000 at 12% reducing for 30 months → EMI ₹10,462, interest ₹43,860
- B · ₹2,43,000 at 12% reducing for 30 months → EMI ₹9,416, interest ₹39,474

B needs ₹27,000 more upfront. With that deposit the overall outlay falls by ₹4,386.

**Dealer follow-up** · Separate deposit per offer. Check ₹3,38,000 cash price with ₹68,000 down.

- A · ₹10,350 × 30, 6.0% flat, F ₹0, U ₹0 → ₹3,78,500 outlay, gap +0.00 INR
- B · ₹9,075 × 36, 6.0% reducing, F ₹500, U ₹0 → ₹3,94,700 outlay, gap +27,804.47 INR
- C · ₹8,229 × 42, 6.0% flat, F ₹0, U ₹1,000 → ₹4,14,618 outlay, gap +15,634.71 INR

A has the lowest outlay at ₹3,78,500.

### U080 · Veer · electric cycle

Age 58 · Finance basic · Tech advanced · Calculator experience frequent · Desktop then Android

For electric cycle, paste the principal and check the nearest slider value before editing the rate. Keep ₹67,000 intact when switching rates.

- A · ₹67,000 at 15% reducing for 12 months → EMI ₹6,047, interest ₹5,568
- B · ₹67,000 at 16.5% reducing for 12 months → EMI ₹6,095, interest ₹6,138

A has the lowest modelled interest plus fees. A and B differ by ₹570.

**Dealer follow-up** · Opt-in quote retention. Check ₹84,000 cash price with ₹17,000 down.

- A · ₹6,002 × 12, 7.5% flat, F ₹0, U ₹0 → ₹89,024 outlay, gap -0.93 INR
- B · ₹4,197 × 18, 7.5% reducing, F ₹500, U ₹0 → ₹92,546 outlay, gap +3,741.39 INR
- C · ₹3,322 × 24, 7.5% flat, F ₹0, U ₹1,000 → ₹97,728 outlay, gap +2,328.70 INR

A has the lowest outlay at ₹89,024.

### U081 · Rosa · used car

Age 48 · Finance advanced · Tech basic · Calculator experience frequent · Android

For used car, put a 2% fee on A only and compare the net payout with B. Check whether ₹1,33,280 covers the invoice.

- A · ₹1,36,000 at 16% reducing for 36 months, ₹2,720 fee → EMI ₹4,781, interest ₹36,129
- B · ₹1,36,000 at 17.5% reducing for 36 months → EMI ₹4,883, interest ₹39,777

A has the lowest modelled interest plus fees. A and B differ by ₹928. A releases ₹1,33,280 after the deduction.

**Dealer follow-up** · Gap explanation by component. Check ₹1,70,000 cash price with ₹34,000 down.

- A · ₹4,684 × 36, 8.0% flat, F ₹0, U ₹0 → ₹2,02,624 outlay, gap -12.90 INR
- B · ₹4,258 × 42, 8.0% reducing, F ₹500, U ₹0 → ₹2,12,836 outlay, gap +19,032.17 INR
- C · ₹3,967 × 48, 8.0% flat, F ₹0, U ₹1,000 → ₹2,25,416 outlay, gap +8,254.55 INR

A has the lowest outlay at ₹2,02,624.

### U082 · Varun · pickup

Age 46 · Finance basic · Tech advanced · Calculator experience new · iPhone

For pickup, reduce principal by the additional deposit and reconstruct full cash outlay. Account for the ₹44,000 deposit separately.

- A · ₹4,40,000 at 12% reducing for 18 months → EMI ₹26,832, interest ₹42,978
- B · ₹3,96,000 at 12% reducing for 18 months → EMI ₹24,149, interest ₹38,680

B needs ₹44,000 more upfront. With that deposit the overall outlay falls by ₹4,298.

**Dealer follow-up** · Separate deposit per offer. Check ₹5,50,000 cash price with ₹1,10,000 down.

- A · ₹26,644 × 18, 6.0% flat, F ₹0, U ₹0 → ₹5,89,592 outlay, gap -7.34 INR
- B · ₹20,900 × 24, 6.0% reducing, F ₹500, U ₹0 → ₹6,11,600 outlay, gap +31,063.90 INR
- C · ₹17,600 × 30, 6.0% flat, F ₹0, U ₹1,000 → ₹6,39,000 outlay, gap +19,130.43 INR

A has the lowest outlay at ₹5,89,592.

### U083 · Leah · scooter

Age 24 · Finance basic · Tech basic · Calculator experience frequent · Android

For scooter, name each card and try to revise one term without replacing the others. Retain the 11.25% offer while negotiating B.

- A · ₹57,100 at 11.25% reducing for 48 months → EMI ₹1,483, interest ₹14,071
- B · ₹57,100 at 11.25% reducing for 60 months → EMI ₹1,249, interest ₹17,817

A has the lowest modelled interest plus fees. A and B differ by ₹3,747.

**Dealer follow-up** · Gap explanation by component. Check ₹1,04,000 cash price with ₹30,000 down.

- A · ₹7,380 × 12, 12% flat, F ₹0, U ₹0 → ₹1,18,560 outlay, gap +5,071.43 INR
- B · ₹5,230 × 18, 12% reducing, F ₹0, U ₹0 → ₹1,24,140 outlay, gap +11,762.94 INR
- C · ₹4,110 × 24, 12% flat, F ₹0, U ₹0 → ₹1,28,640 outlay, gap +5,548.39 INR

A has the lowest outlay at ₹1,18,560.

### U084 · Arif · taxi

Age 43 · Finance advanced · Tech basic · Calculator experience new · Android

For taxi, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 7.

- A · ₹7,50,000 at 12% reducing for 36 months → EMI ₹24,911, interest ₹1,46,786
- B · ₹7,50,000 at 12% reducing for 36 months, ₹7,500 monthly plus ₹90,000 after EMI 7 → EMI ₹24,911, interest ₹89,341

B closes 12 months earlier and saves ₹57,445 before charges.

**Dealer follow-up** · Opt-in quote retention. Check ₹9,38,000 cash price with ₹1,88,000 down.

- A · ₹24,583 × 36, 6.0% flat, F ₹0, U ₹0 → ₹10,72,988 outlay, gap -10.17 INR
- B · ₹22,232 × 42, 6.0% reducing, F ₹500, U ₹0 → ₹11,21,744 outlay, gap +89,831.80 INR
- C · ₹20,625 × 48, 6.0% flat, F ₹0, U ₹1,000 → ₹11,79,000 outlay, gap +48,387.10 INR

A has the lowest outlay at ₹10,72,988.

### U085 · Mina · SUV

Age 55 · Finance advanced · Tech basic · Calculator experience new · Android

For SUV, reduce principal by the additional deposit and reconstruct full cash outlay. Account for the ₹51,500 deposit separately.

- A · ₹5,15,000 at 13.5% reducing for 48 months → EMI ₹13,944, interest ₹1,54,327
- B · ₹4,63,500 at 13.5% reducing for 48 months → EMI ₹12,550, interest ₹1,38,894

B needs ₹51,500 more upfront. With that deposit the overall outlay falls by ₹15,433.

**Dealer follow-up** · Separate deposit per offer. Check ₹6,44,000 cash price with ₹1,29,000 down.

- A · ₹13,626 × 48, 6.75% flat, F ₹0, U ₹0 → ₹7,83,048 outlay, gap -1.57 INR
- B · ₹12,863 × 54, 6.75% reducing, F ₹500, U ₹0 → ₹8,23,602 outlay, gap +82,089.19 INR
- C · ₹12,339 × 60, 6.75% flat, F ₹0, U ₹1,000 → ₹8,70,340 outlay, gap +38,525.23 INR

A has the lowest outlay at ₹7,83,048.

## Financially experienced users

### U086 · Tej · bond backed credit

Age 26 · Finance advanced · Tech advanced · Calculator experience new · Android

For bond backed credit, reconcile the headline with the last debit. Multiply the displayed ₹1,16,722 by 18 and check the gap.

- A · ₹18,71,000 at 15% reducing for 18 months → EMI ₹1,16,722, interest ₹2,29,995
- B · ₹18,71,000 at 15.5% reducing for 18 months → EMI ₹1,17,163, interest ₹2,37,928

A has the lowest modelled interest plus fees. A and B differ by ₹7,933.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹1,38,008, cost including fee ₹1,99,123, 15 debits, last debit ₹138008.18. Cost change vs B −₹38,806.

### U087 · Pooja · bridge finance

Age 57 · Finance advanced · Tech basic · Calculator experience new · Android

For bridge finance, put a 2% fee on A only and compare the net payout with B. Check whether ₹4,16,500 covers the invoice.

- A · ₹4,25,000 at 15% reducing for 18 months, ₹8,500 fee → EMI ₹26,514, interest ₹52,244
- B · ₹4,25,000 at 15.5% reducing for 18 months → EMI ₹26,614, interest ₹54,046

B has the lowest modelled interest plus fees. A and B differ by ₹6,698. A releases ₹4,16,500 after the deduction.

**Follow-up** · Give B the same deduction as A and check its cost. EMI ₹26,614, cost including fee ₹62,546, 18 debits, last debit ₹26613.65. Cost change vs B ₹8,500.

### U088 · Jatin · capital equipment

Age 67 · Finance advanced · Tech basic · Calculator experience new · Android

For capital equipment, export both quotes and identify them without opening both files. Distinguish the 12% document from the 13% document.

- A · ₹10,14,000 at 12% reducing for 9 months → EMI ₹1,18,375, interest ₹51,373
- B · ₹10,14,000 at 13% reducing for 9 months → EMI ₹1,18,857, interest ₹55,714

A has the lowest modelled interest plus fees. A and B differ by ₹4,341.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹1,75,465, cost including fee ₹38,793, 6 debits, last debit ₹175465.45. Cost change vs B −₹16,921.

### U089 · Faye · staff advance

Age 64 · Finance advanced · Tech intermediate · Calculator experience occasional · iPhone

For staff advance, read the example and check flat early settlement assumptions. Explain the ₹4,44,039 gap to a second borrower.

- A · ₹24,65,000 at 16% reducing for 30 months → EMI ₹1,00,232, interest ₹5,41,961
- B · ₹24,65,000 at 16% flat for 30 months → EMI ₹1,15,033, interest ₹9,86,000

A has the lowest modelled interest plus fees. A and B differ by ₹4,44,039.

**Follow-up** · Pay an extra 1% of principal each month under B. EMI ₹1,15,033, cost including fee ₹9,86,000, 25 debits, last debit ₹98600.00. Cost change vs B ₹0.

### U090 · Ashok · portfolio loan

Age 43 · Finance advanced · Tech intermediate · Calculator experience frequent · Android

For portfolio loan, apply B extras then try adding a second windfall three months later. Check the balance just after instalment 5.

- A · ₹26,30,000 at 9.5% reducing for 24 months → EMI ₹1,20,755, interest ₹2,68,123
- B · ₹26,30,000 at 9.5% reducing for 24 months, ₹26,300 monthly plus ₹3,15,600 after EMI 5 → EMI ₹1,20,755, interest ₹1,81,187

B closes 7 months earlier and saves ₹86,935 before charges.

**Follow-up** · Remove the lump sum from B and keep the monthly extra. EMI ₹1,20,755, cost including fee ₹2,17,209, 20 debits, last debit ₹53161.57. Cost change vs B ₹36,021.

## Users with limited technical knowledge

### U091 · Joy · sewing machine

Age 45 · Finance intermediate · Tech basic · Calculator experience new · Android

For sewing machine, paste the principal and check the nearest slider value before editing the rate. Keep ₹93,000 intact when switching rates.

- A · ₹93,000 at 13.5% reducing for 24 months → EMI ₹4,443, interest ₹13,638
- B · ₹93,000 at 14% reducing for 24 months → EMI ₹4,465, interest ₹14,165

A has the lowest modelled interest plus fees. A and B differ by ₹526.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹4,498, cost including fee ₹14,957, 24 debits, last debit ₹4498.22. Cost change vs B ₹793.

### U092 · Madhu · water pump

Age 62 · Finance basic · Tech basic · Calculator experience new · Android

For water pump, read the example and check flat early settlement assumptions. Explain the ₹7,124 gap to a second borrower.

- A · ₹1,18,000 at 13.5% reducing for 12 months → EMI ₹10,567, interest ₹8,806
- B · ₹1,18,000 at 13.5% flat for 12 months → EMI ₹11,161, interest ₹15,930

A has the lowest modelled interest plus fees. A and B differ by ₹7,124.

**Follow-up** · Pay an extra 1% of principal each month under B. EMI ₹11,161, cost including fee ₹15,930, 11 debits, last debit ₹10521.67. Cost change vs B ₹0.

### U093 · Rafi · phone

Age 52 · Finance advanced · Tech basic · Calculator experience new · Android

For phone, check what a second browser user could see before choosing private mode. Decide whether to leave the ₹15,000 estimate in history.

- A · ₹15,000 at 12% reducing for 12 months → EMI ₹1,333, interest ₹993
- B · ₹15,000 at 12.5% reducing for 12 months → EMI ₹1,336, interest ₹1,035

A has the lowest modelled interest plus fees. A and B differ by ₹42.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹1,342, cost including fee ₹1,098, 12 debits, last debit ₹1341.52. Cost change vs B ₹63.

### U094 · Umair · spectacles

Age 63 · Finance basic · Tech basic · Calculator experience new · Android

For spectacles, reconcile the headline with the last debit. Multiply the displayed ₹844 by 12 and check the gap.

- A · ₹9,600 at 10% reducing for 12 months → EMI ₹844, interest ₹528
- B · ₹9,600 at 11% reducing for 12 months → EMI ₹848, interest ₹582

A has the lowest modelled interest plus fees. A and B differ by ₹54.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹1,116, cost including fee ₹445, 9 debits, last debit ₹1116.15. Cost change vs B −₹136.

### U095 · Aditi · freezer

Age 53 · Finance basic · Tech basic · Calculator experience occasional · iPhone

For freezer, find the final debit and align the year breakdown with a personal deadline. Map month 9 to a calendar deadline.

- A · ₹88,000 at 11.25% reducing for 9 months → EMI ₹10,242, interest ₹4,176
- B · ₹88,000 at 12.75% reducing for 9 months → EMI ₹10,305, interest ₹4,741

A has the lowest modelled interest plus fees. A and B differ by ₹565.

**Follow-up** · Extend B by six months and check the final debit. EMI ₹6,378, cost including fee ₹7,664, 15 debits, last debit ₹6377.63. Cost change vs B ₹2,924.

## Users comparing multiple loan offers

### U096 · Kunal · balance transfer

Age 62 · Finance advanced · Tech basic · Calculator experience occasional · Android

For balance transfer, name each card and try to revise one term without replacing the others. Retain the 9.5% offer while negotiating B.

- A · ₹6,83,000 at 9.5% reducing for 12 months → EMI ₹59,888, interest ₹35,654
- B · ₹6,83,000 at 9.5% reducing for 24 months → EMI ₹31,360, interest ₹69,630
- C · ₹6,83,000 at 10.25% reducing for 18 months → EMI ₹41,098, interest ₹56,758

A has the lowest modelled interest plus fees. A and B differ by ₹33,976.

**Follow-up** · Shorten the original term by three months at B’s rate. EMI ₹78,924, cost including fee ₹27,320, 9 debits, last debit ₹78924.40. Cost change vs B −₹42,311.

### U097 · Zara · study refinance

Age 30 · Finance intermediate · Tech advanced · Calculator experience occasional · Desktop then Android

For study refinance, put a 2% fee on A only and compare the net payout with B. Check whether ₹4,19,440 covers the invoice.

- A · ₹4,28,000 at 11.25% reducing for 36 months, ₹8,560 fee → EMI ₹14,063, interest ₹78,264
- B · ₹4,28,000 at 11.75% reducing for 36 months → EMI ₹14,165, interest ₹81,928
- C · ₹4,28,000 at 12% reducing for 42 months → EMI ₹12,530, interest ₹98,259

B has the lowest modelled interest plus fees. A and B differ by ₹4,896. A releases ₹4,19,440 after the deduction.

**Follow-up** · Give B the same deduction as A and check its cost. EMI ₹14,165, cost including fee ₹90,488, 36 debits, last debit ₹14164.67. Cost change vs B ₹8,560.

### U098 · Jayant · fleet van

Age 25 · Finance basic · Tech basic · Calculator experience frequent · Desktop then Android

For fleet van, reduce principal by the additional deposit and reconstruct full cash outlay. Account for the ₹70,700 deposit separately.

- A · ₹7,07,000 at 13.5% reducing for 12 months → EMI ₹63,313, interest ₹52,759
- B · ₹6,36,300 at 13.5% reducing for 12 months → EMI ₹56,982, interest ₹47,483
- C · ₹5,65,600 at 14.25% reducing for 18 months → EMI ₹35,086, interest ₹65,939

B needs ₹70,700 more upfront. With that deposit the overall outlay falls by ₹5,276.

**Dealer follow-up** · Separate deposit per offer. Check ₹8,84,000 cash price with ₹1,77,000 down.

- A · ₹62,894 × 12, 6.75% flat, F ₹0, U ₹0 → ₹9,31,728 outlay, gap +5.15 INR
- B · ₹43,844 × 18, 6.75% reducing, F ₹500, U ₹0 → ₹9,66,192 outlay, gap +41,055.45 INR
- C · ₹34,614 × 24, 6.75% flat, F ₹0, U ₹1,000 → ₹10,08,736 outlay, gap +24,925.99 INR

A has the lowest outlay at ₹9,31,728.

### U099 · Nidhi · shop upgrade

Age 41 · Finance basic · Tech intermediate · Calculator experience occasional · Desktop then Android

For shop upgrade, name each card and try to revise one term without replacing the others. Retain the 13.5% offer while negotiating B.

- A · ₹3,41,000 at 13.5% reducing for 12 months → EMI ₹30,537, interest ₹25,447
- B · ₹3,41,000 at 13.5% reducing for 24 months → EMI ₹16,292, interest ₹50,007
- C · ₹3,41,000 at 14.25% reducing for 18 months → EMI ₹21,153, interest ₹39,755

A has the lowest modelled interest plus fees. A and B differ by ₹24,560.

**Follow-up** · Stress B with a 0.75 percentage point increase. EMI ₹16,413, cost including fee ₹52,905, 24 debits, last debit ₹16412.70. Cost change vs B ₹2,898.

### U100 · Tom · electronics

Age 52 · Finance advanced · Tech advanced · Calculator experience frequent · iPhone

For electronics, read the example and check flat early settlement assumptions. Explain the ₹30,807 gap to a second borrower.

- A · ₹1,23,000 at 11.25% reducing for 60 months → EMI ₹2,690, interest ₹38,381
- B · ₹1,23,000 at 11.25% flat for 60 months → EMI ₹3,203, interest ₹69,188
- C · ₹1,23,000 at 12% reducing for 66 months → EMI ₹2,555, interest ₹45,615

A has the lowest modelled interest plus fees. A and B differ by ₹30,807.

**Follow-up** · Pay an extra 1% of principal each month under B. EMI ₹3,203, cost including fee ₹69,188, 44 debits, last debit ₹1563.12. Cost change vs B ₹0.
