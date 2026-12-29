
## Test Results

| Test scenario | Input | Expected result | Actual result |
| :--- | :--- | :--- | :--- |
| Create patient and doctor objects | Created 3 patients (`p1`–`p3`) and 3 doctors (`d1`–`d3`) | Unique IDs across both subclasses | Patients got IDs `1, 2, 3`; doctors got IDs `4, 5, 6` |
| Invalid name, age or salary | `new Doctor("", -5, " ", -100)` or invalid setter | Safe constructor default or unchanged existing value | Defaults used / setters kept existing values unchanged |
| Charge 2000 to balance 10000 | Option 6: ID `1` (Ali Nurlybek, balance `10000.0`), amount `2000` | Balance becomes `12000.0` | Success; balance became `12000.0` |
| Pay 5000 from balance 15000 | Initial `p1.pay(5000)` check (start balance `15000.0`) | Returns `true`; balance becomes `10000.0` | Printed `Pay 5000 for p1: true` and `p1 balance now: 10000.0` |
| Pay more than balance | Option 7: ID `1`, amount `15000` (balance `12000.0`) | Rejected; balance unchanged | Rejected with error message; balance stayed unchanged |
| Zero, negative or nonfinite amount | Option 6/7: `0`, `-100`, `NaN`, `Infinity` | Rejected; balance unchanged | Rejected with error message; balance unchanged |
| Update a doctor specialization | `d1` (ID `4`, Dr. Arman Kaldykov) → `"Senior Cardiologist"` | Appointment displays updated value | Amina Serik's appointment (`2026-12-30`, `11:00`, `Room 203`) showed `Specialization: Senior Cardiologist` |
| Display department / appointment | Option 3 and Option 4 | Correct linked objects and owned details | `Therapy & Cardiology` showed ID 4 & 5; `Traumalogy` showed ID 6; all 3 appointments showed patient, doctor, date, time, and room |
| Unknown ID or invalid menu input | Option 5: ID `999`; menu input `"abc"` | Error message; menu continues | Printed error message and returned to menu |
| Select Exit | Option `0` | Application terminates normally | Program exited cleanly |