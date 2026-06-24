import java.util.HashMap;
import java.util.Map;

public class AppointmentService {

    // in-memory storage keyed by appointment ID
    private final Map<String, Appointment> appointments = new HashMap<>();

    /**
     * Adds a new appointment to the service
     * Throws an exception if an appointment with the same ID already exists
     */
    public void addAppointment(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment must not be null.");
        }
        String id = appointment.getAppointmentId();
        if (appointments.containsKey(id)) {
            throw new IllegalArgumentException(
                "An appointment with ID '" + id + "' already exists.");
        }
        appointments.put(id, appointment);
    }

    /**
     * Deletes an appointment by its ID
     * Throws an exception if no appointment with that ID is found
     */
    public void deleteAppointment(String appointmentId) {
        if (appointmentId == null || !appointments.containsKey(appointmentId)) {
            throw new IllegalArgumentException(
                "No appointment found with ID '" + appointmentId + "'.");
        }
        appointments.remove(appointmentId);
    }

    /**
     * Retrieves an appointment by its ID (used by tests to verify state)
     * Returns null if not found
     */
    public Appointment getAppointment(String appointmentId) {
        return appointments.get(appointmentId);
    }
}