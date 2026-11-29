# CS4013_Student-Record-System
A group project developed to manage student academic records, calculate Quality Credit Average (QCA), and determine whether students have successfully progressed to the next academic year based on their academic progression requirements. The system provides a way to store and manage student information while QCA calculations and progression checks.

## Results & QCA (Member 3: Bhumika)

### QCA

- QCA is calculated by adding the product of each grade point and its module credits, then dividing by the total credits of the modules that are counted. Grades F and NG count as zero points, which lowers the QCA. Grades P, N and administrative grades such as EX and I are not included at all.
- There is no separate programme QCA. Each student is registered on one programme, so their overall QCA equals their programme QCA.
- The weighted QCA that is used for final degree awards (1:2:2 across the years) is not part of these calculations, because it is only needed for the final awards.
- QCA values are shown to two decimal places.

### Repeats

- All repeats are limited to C3, because the handbook caps annual repeats and our system cannot distinguish them from link-in repeats, which are not capped.
- When a module is repeated, the better grade takes the place of the original in the semester it was first taken and is marked "(repeated)", so that semester's QCA can change.
- A repeat must be saved under a later year, because the system treats two results for the same student, module, year and semester as a duplicate, and it has no summer semester.

### Results

- Lecturers can only submit results for modules they teach. They cannot assign admin grades such as EX or W, because those grades are decided by the university, not by a lecturer.
- Each module runs in one semester, so a result entered for the wrong semester is rejected, because `modules.csv` stores only one semester per module.
- Bad lines in `results.csv` are skipped with a warning, so a single typo, such as an unknown module code, does not stop the program from starting.