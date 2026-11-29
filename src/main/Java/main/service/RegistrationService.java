package main.service;

import main.model.Registration;
import main.repository.RegistrationRepository;

/**
 * Manages student registrations on programmes.
 * <p>
 * Registers students on programmes and allows registrations to be
 * looked up and updated. It checks that students and programmes exist
 * before creating a registration.
 *
 * @author Austin
 */
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final StudentService studentService;
    private final ProgrammeService programmeService;

    /**
     * Creates a registration service using the given repository and services.
     *
     * @param registrationRepository the repository used to save and find registrations
     * @param studentService         the service used to check whether students exist
     * @param programmeService       the service used to find programmes
     */
    public RegistrationService(RegistrationRepository registrationRepository, StudentService studentService,
            ProgrammeService programmeService) {
        this.registrationRepository = registrationRepository;
        this.studentService = studentService;
        this.programmeService = programmeService;
    }

    /**
     * Finds the registration belonging to a student.
     *
     * @param studentId the ID of the student
     * @return the student's registration, or null if no registration is found
     */
    public Registration findRegistration(String studentId) {
        return registrationRepository.findByStudent(studentId);
    }

    /**
     * Registers a student on a programme.
     * <p>
     * The new registration starts in Year 1 with status ACTIVE, and the start
     * year is set to the current year.
     *
     * @param studentId     the ID of the student to register
     * @param programmeCode the code of the programme, e.g. "LM051"
     * @throws IllegalArgumentException if the student does not exist, the
     *                                  programme does not exist, or the student
     *                                  is already registered
     */
    public void register(String studentId, String programmeCode) {

        if (!studentService.idExists(studentId)) {
            throw new IllegalArgumentException("Student " + studentId + " does not exist");
        }

        if (programmeService.findProgramme(programmeCode) == null) {
            throw new IllegalArgumentException("Programme " + programmeCode + " does not exist");
        }

        if (findRegistration(studentId) != null) {
            throw new IllegalArgumentException("Student " + studentId + " is already registered");
        }

        int thisYear = java.time.Year.now().getValue();
        Registration reg = new Registration(studentId, programmeCode, thisYear, 1, "ACTIVE");
        registrationRepository.save(reg);
    }

    /**
     * Updates a student's saved registration.
     * <p>
     * This method should be called after changing the registration using
     * advanceYear() or changeStatus(), so the updated details are saved.
     *
     * @param r the registration containing the updated details
     * @throws IllegalArgumentException if the student has no saved registration
     */
    public void updateRegistration(Registration r) {
        registrationRepository.update(r);
    }
}