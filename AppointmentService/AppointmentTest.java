import static org.junit.jupiter.api.Assertions.*;

import java.util.Calendar;
import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppointmentTest {

    // a date safely in the future, rebuilt before each test
    private Date futureDate;

    @BeforeEach
    void setUp() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, 7); // one week from now
        futureDate = cal.getTime();
    }

    // ── Constructor – happy path ──────────────────────────────────────────────

    @Test
    void testValidAppointmentCreation() {
        Appointment appt = new Appointment("A001", futureDate, "Annual checkup");
        assertEquals("A001",           appt.getAppointmentId());
        assertEquals(futureDate,        appt.getAppointmentDate());
        assertEquals("Annual checkup", appt.getDescription());
    }

    // ── Appointment ID validation ─────────────────────────────────────────────

    @Test
    void testNullAppointmentIdThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment(null, futureDate, "Checkup"));
    }

    @Test
    void testAppointmentIdTooLongThrows() {
        // 11 characters - should fail
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment("12345678901", futureDate, "Checkup"));
    }

    @Test
    void testAppointmentIdExactly10CharactersAllowed() {
        Appointment appt = new Appointment("1234567890", futureDate, "Checkup");
        assertEquals("1234567890", appt.getAppointmentId());
    }

    // ── Appointment ID is not updatable ──────────────────────────────────────

    @Test
    void testAppointmentIdNotUpdatable() {
        Appointment appt = new Appointment("A001", futureDate, "Checkup");
        // Appointment has no setAppointmentId() — verify via reflection absence
        assertThrows(NoSuchMethodException.class,
            () -> Appointment.class.getMethod("setAppointmentId", String.class));
    }

    // ── Appointment Date validation ───────────────────────────────────────────

    @Test
    void testNullAppointmentDateThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment("A001", null, "Checkup"));
    }

    @Test
    void testPastAppointmentDateThrows() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, -1); // yesterday
        Date pastDate = cal.getTime();
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment("A001", pastDate, "Checkup"));
    }

    @Test
    void testFutureDateAllowed() {
        assertDoesNotThrow(() -> new Appointment("A001", futureDate, "Checkup"));
    }

    @Test
    void testSetAppointmentDateToFutureSucceeds() {
        Appointment appt = new Appointment("A001", futureDate, "Checkup");
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MONTH, 1);
        Date newDate = cal.getTime();
        appt.setAppointmentDate(newDate);
        assertEquals(newDate, appt.getAppointmentDate());
    }

    @Test
    void testSetAppointmentDateToNullThrows() {
        Appointment appt = new Appointment("A001", futureDate, "Checkup");
        assertThrows(IllegalArgumentException.class,
            () -> appt.setAppointmentDate(null));
    }

    @Test
    void testSetAppointmentDateToPastThrows() {
        Appointment appt = new Appointment("A001", futureDate, "Checkup");
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, -1);
        assertThrows(IllegalArgumentException.class,
            () -> appt.setAppointmentDate(cal.getTime()));
    }

    // ── Description validation ────────────────────────────────────────────────

    @Test
    void testNullDescriptionThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment("A001", futureDate, null));
    }

    @Test
    void testDescriptionTooLongThrows() {
        // 51 characters — should fail
        String longDesc = "A".repeat(51);
        assertThrows(IllegalArgumentException.class,
            () -> new Appointment("A001", futureDate, longDesc));
    }

    @Test
    void testDescriptionExactly50CharactersAllowed() {
        String maxDesc = "A".repeat(50);
        Appointment appt = new Appointment("A001", futureDate, maxDesc);
        assertEquals(maxDesc, appt.getDescription());
    }

    @Test
    void testSetDescriptionSucceeds() {
        Appointment appt = new Appointment("A001", futureDate, "Old description");
        appt.setDescription("New description");
        assertEquals("New description", appt.getDescription());
    }

    @Test
    void testSetDescriptionNullThrows() {
        Appointment appt = new Appointment("A001", futureDate, "Checkup");
        assertThrows(IllegalArgumentException.class,
            () -> appt.setDescription(null));
    }

    @Test
    void testSetDescriptionTooLongThrows() {
        Appointment appt = new Appointment("A001", futureDate, "Checkup");
        assertThrows(IllegalArgumentException.class,
            () -> appt.setDescription("A".repeat(51)));
    }
}