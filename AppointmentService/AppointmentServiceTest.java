import static org.junit.jupiter.api.Assertions.*;

import java.util.Calendar;
import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppointmentServiceTest {

    private AppointmentService service;
    private Date futureDate;

    @BeforeEach
    void setUp() {
        service = new AppointmentService();

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 7);
        futureDate = cal.getTime();
    }

    // ── addAppointment ────────────────────────────────────────────────────────

    @Test
    void testAddAppointmentSucceeds() {
        Appointment appt = new Appointment("A001", futureDate, "Team sync");
        service.addAppointment(appt);
        assertNotNull(service.getAppointment("A001"),
            "Appointment should be retrievable after being added.");
    }

    @Test
    void testAddMultipleUniqueAppointments() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 7);
        Date date1 = cal.getTime();
        cal.add(Calendar.DAY_OF_YEAR, 1);
        Date date2 = cal.getTime();

        service.addAppointment(new Appointment("A001", date1, "Meeting one"));
        service.addAppointment(new Appointment("A002", date2, "Meeting two"));

        assertNotNull(service.getAppointment("A001"));
        assertNotNull(service.getAppointment("A002"));
    }

    @Test
    void testAddDuplicateAppointmentIdThrows() {
        Appointment appt1 = new Appointment("A001", futureDate, "Meeting one");
        service.addAppointment(appt1);

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 14);
        Appointment appt2 = new Appointment("A001", cal.getTime(), "Meeting two");

        assertThrows(IllegalArgumentException.class,
            () -> service.addAppointment(appt2),
            "Adding an appointment with a duplicate ID should throw.");
    }

    @Test
    void testAddNullAppointmentThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> service.addAppointment(null));
    }

    // ── deleteAppointment ─────────────────────────────────────────────────────

    @Test
    void testDeleteAppointmentSucceeds() {
        service.addAppointment(new Appointment("A001", futureDate, "Checkup"));
        service.deleteAppointment("A001");
        assertNull(service.getAppointment("A001"),
            "Appointment should be null after deletion.");
    }

    @Test
    void testDeleteNonExistentAppointmentThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> service.deleteAppointment("ZZZZ"),
            "Deleting a non-existent appointment ID should throw.");
    }

    @Test
    void testDeleteNullIdThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> service.deleteAppointment(null));
    }

    @Test
    void testDeleteOnlyRemovesTargetAppointment() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 7);
        Date date1 = cal.getTime();
        cal.add(Calendar.DAY_OF_YEAR, 1);
        Date date2 = cal.getTime();

        service.addAppointment(new Appointment("A001", date1, "Keep this"));
        service.addAppointment(new Appointment("A002", date2, "Delete this"));

        service.deleteAppointment("A002");

        assertNotNull(service.getAppointment("A001"),
            "A001 should still exist after deleting A002.");
        assertNull(service.getAppointment("A002"),
            "A002 should be gone after deletion.");
    }

    @Test
    void testDeletedAppointmentCanBeReplaced() {
        service.addAppointment(new Appointment("A001", futureDate, "Original"));
        service.deleteAppointment("A001");

        // re-adding with the same ID should now succeed
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 14);
        assertDoesNotThrow(() ->
            service.addAppointment(new Appointment("A001", cal.getTime(), "Replacement")));
    }
}