# Software-Testing

Three Java service implementations each paired with JUnit unit tests, covering contact, task, and appointment management with full CRUD validation.

## Services

- **ContactService** - Contact model with ID, name, phone, and address fields; enforces character limits and null constraints
- **TaskService** - Task model with ID, name, and description fields; validates field lengths and rejects invalid updates
- **AppointmentService** - Appointment model with ID, date, and description fields; rejects past dates and oversized inputs

## About

- Implemented three CRUD-style service classes in Java, each enforcing strict input validation with `IllegalArgumentException` on null, oversized, or invalid field values.
- Wrote JUnit unit tests for each service and model class, covering valid construction, boundary conditions, invalid inputs, and update/delete operations.
- Demonstrated test-driven development practices by isolating each service layer with dedicated test suites across ContactTest, TaskTest, and AppointmentTest.

## Course

CS 320 - Software Testing and Automation | Southern New Hampshire University
