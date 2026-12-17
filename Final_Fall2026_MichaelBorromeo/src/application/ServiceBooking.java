package application;

import java.time.LocalDate;

public class ServiceBooking {
	private int bookingId;
	private String customerId;
	private String customerName;
	private String phoneNumber;
	private String vehicleRegistration;
	private String vehicleModel;
	private String serviceType;
	private LocalDate appointmentDate;
	private String appointmentTime;

	public ServiceBooking(int bookingId, String customerId, String customerName, String phoneNumber,
			String vehicleRegistration, String vehicleModel, String serviceType, LocalDate appointmentDate,
			String appointmentTime) {
		this.bookingId = bookingId;
		this.customerId = customerId;
		this.customerName = customerName;
		this.phoneNumber = phoneNumber;
		this.vehicleRegistration = vehicleRegistration;
		this.vehicleModel = vehicleModel;
		this.serviceType = serviceType;
		this.appointmentDate = appointmentDate;
		this.appointmentTime = appointmentTime;
	}

	public int getBookingId() {
		return bookingId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public String getVehicleRegistration() {
		return vehicleRegistration;
	}

	public String getVehicleModel() {
		return vehicleModel;
	}

	public String getServiceType() {
		return serviceType;
	}

	public LocalDate getAppointmentDate() {
		return appointmentDate;
	}

	public String getAppointmentTime() {
		return appointmentTime;
	}
}
