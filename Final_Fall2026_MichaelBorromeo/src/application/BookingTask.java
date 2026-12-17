package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BookingTask implements Runnable {
	private ServiceBooking booking;

	public BookingTask(ServiceBooking booking) {
		this.booking = booking;
	}

	@Override
	public void run() {
		String sql = "INSERT INTO service_booking " + "(customer_id, customer_name, phone_number, "
				+ "vehicle_registration, vehicle_model, service_type, " + "appointment_date, appointment_time) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection connection = DBConnection.getConnection();

				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, booking.getCustomerId());
			statement.setString(2, booking.getCustomerName());
			statement.setString(3, booking.getPhoneNumber());
			statement.setString(4, booking.getVehicleRegistration());
			statement.setString(5, booking.getVehicleModel());
			statement.setString(6, booking.getServiceType());
			statement.setDate(7, java.sql.Date.valueOf(booking.getAppointmentDate()));
			statement.setString(8, booking.getAppointmentTime());

			statement.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
