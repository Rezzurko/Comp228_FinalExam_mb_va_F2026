package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.time.LocalDate;
import javafx.application.Platform;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main extends Application {
	private TextField customerIdField;
	private TextField customerNameField;
	private TextField phoneNumberField;
	private TextField vehicleRegistrationField;
	private TextField vehicleModelField;
	private ComboBox<String> serviceTypeComboBox;
	private DatePicker appointmentDatePicker;
	private ComboBox<String> appointmentTimeComboBox;
	private TableView<ServiceBooking> bookingTable;
	private Label statusLabel;

	@Override
	public void start(Stage primaryStage) {
		BorderPane root = new BorderPane();
		root.setPadding(new Insets(20));

		Label titleLabel = new Label("Vehicle Service Booking System");
		titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

		customerIdField = new TextField();
		customerIdField.setPromptText("Customer ID");

		customerNameField = new TextField();
		customerNameField.setPromptText("Customer Name");

		phoneNumberField = new TextField();
		phoneNumberField.setPromptText("Phone Number");

		vehicleRegistrationField = new TextField();
		vehicleRegistrationField.setPromptText("Vehicle Registration");

		vehicleModelField = new TextField();
		vehicleModelField.setPromptText("Vehicle Make and Model");

		serviceTypeComboBox = new ComboBox<>();
		serviceTypeComboBox.getItems().addAll("Oil Change", "Tire Service", "Brake Inspection", "General Maintenance");
		serviceTypeComboBox.setPromptText("Select Service Type");

		appointmentDatePicker = new DatePicker();
		appointmentDatePicker.setPromptText("Appointment Date");
		appointmentTimeComboBox = new ComboBox<>();
		appointmentTimeComboBox.getItems().addAll("09:00 AM", "10:00 AM", "11:00 AM", "12:00 PM", "01:00 PM",
				"02:00 PM", "03:00 PM", "04:00 PM");
		appointmentTimeComboBox.setPromptText("Select Appointment Time");

		GridPane formGrid = new GridPane();

		formGrid.setHgap(10);
		formGrid.setVgap(12);
		formGrid.setPadding(new Insets(20));

		formGrid.add(new Label("Customer ID:"), 0, 0);
		formGrid.add(customerIdField, 1, 0);

		formGrid.add(new Label("Customer Name:"), 0, 1);
		formGrid.add(customerNameField, 1, 1);

		formGrid.add(new Label("Phone Number:"), 0, 2);
		formGrid.add(phoneNumberField, 1, 2);

		formGrid.add(new Label("Vehicle Registration:"), 0, 3);
		formGrid.add(vehicleRegistrationField, 1, 3);

		formGrid.add(new Label("Vehicle Make and Model:"), 0, 4);
		formGrid.add(vehicleModelField, 1, 4);

		formGrid.add(new Label("Service Type:"), 0, 5);
		formGrid.add(serviceTypeComboBox, 1, 5);

		formGrid.add(new Label("Appointment Date:"), 0, 6);
		formGrid.add(appointmentDatePicker, 1, 6);

		formGrid.add(new Label("Appointment Time:"), 0, 7);
		formGrid.add(appointmentTimeComboBox, 1, 7);

		Button bookButton = new Button("Book Service");
		bookButton.setOnAction(e -> bookService());

		Button viewButton = new Button("View Bookings");
		viewButton.setOnAction(e -> viewBookings());

		HBox buttonBox = new HBox(15, bookButton, viewButton);
		buttonBox.setAlignment(Pos.CENTER);

		statusLabel = new Label("Ready to accept bookings.");
		bookingTable = new TableView<>();

		TableColumn<ServiceBooking, Integer> idColumn = new TableColumn<>("Booking ID");
		idColumn.setCellValueFactory(new PropertyValueFactory<>("bookingId"));

		TableColumn<ServiceBooking, String> customerColumn = new TableColumn<>("Customer Name");
		customerColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));

		TableColumn<ServiceBooking, String> phoneColumn = new TableColumn<>("Phone");
		phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));

		TableColumn<ServiceBooking, String> registrationColumn = new TableColumn<>("Registration");
		registrationColumn.setCellValueFactory(new PropertyValueFactory<>("vehicleRegistration"));

		TableColumn<ServiceBooking, String> modelColumn = new TableColumn<>("Vehicle Model");
		modelColumn.setCellValueFactory(new PropertyValueFactory<>("vehicleModel"));

		TableColumn<ServiceBooking, String> serviceColumn = new TableColumn<>("Service");
		serviceColumn.setCellValueFactory(new PropertyValueFactory<>("serviceType"));

		TableColumn<ServiceBooking, LocalDate> dateColumn = new TableColumn<>("Appointment Date");
		dateColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentDate"));

		TableColumn<ServiceBooking, String> timeColumn = new TableColumn<>("Appointment Time");
		timeColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentTime"));

		bookingTable.getColumns().addAll(idColumn, customerColumn, phoneColumn, registrationColumn, modelColumn,
				serviceColumn, dateColumn, timeColumn);
		bookingTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

		VBox topBox = new VBox(15, titleLabel, formGrid, buttonBox, statusLabel);
		topBox.setAlignment(Pos.CENTER);
		root.setTop(topBox);
		root.setCenter(bookingTable);

		BorderPane.setMargin(bookingTable, new Insets(20, 0, 0, 0));
		Scene scene = new Scene(root, 1100, 750);

		primaryStage.setTitle("Vehicle Service Booking System");
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}

	private void bookService() {
		String customerId = customerIdField.getText().trim();
		String customerName = customerNameField.getText().trim();
		String phoneNumber = phoneNumberField.getText().trim();
		String vehicleRegistration = vehicleRegistrationField.getText().trim();
		String vehicleModel = vehicleModelField.getText().trim();
		String serviceType = serviceTypeComboBox.getValue();
		LocalDate appointmentDate = appointmentDatePicker.getValue();
		String appointmentTime = appointmentTimeComboBox.getValue();

		if (customerId.isEmpty() || customerName.isEmpty() || phoneNumber.isEmpty() || vehicleRegistration.isEmpty()
				|| vehicleModel.isEmpty() || serviceType == null || appointmentDate == null
				|| appointmentTime == null) {
			statusLabel.setText("Please complete all fields.");

			return;
		}

		if (!phoneNumber.matches("[0-9]{10}")) {
			statusLabel.setText("Phone number must contain 10 digits.");

			return;
		}

		if (!vehicleRegistration.matches("[A-Za-z0-9-]+")) {
			statusLabel.setText("Invalid vehicle registration.");

			return;
		}

		if (appointmentDate.isBefore(LocalDate.now())) {
			statusLabel.setText("Appointment date cannot be in the past.");

			return;
		}

		ServiceBooking booking = new ServiceBooking(0, customerId, customerName, phoneNumber, vehicleRegistration,
				vehicleModel, serviceType, appointmentDate, appointmentTime);

		statusLabel.setText("Saving booking...");

		Thread thread = new Thread(() -> {
			new BookingTask(booking).run();

			Platform.runLater(() -> {
				statusLabel.setText("Booking saved successfully!");
			});
		});

		thread.setDaemon(true);
		thread.start();
	}

	private void viewBookings() {
		bookingTable.getItems().clear();

		String sql = "SELECT * FROM service_booking";

		try (Connection connection = DBConnection.getConnection();

				PreparedStatement statement = connection.prepareStatement(sql);

				ResultSet resultSet = statement.executeQuery()) {
			while (resultSet.next()) {
				ServiceBooking booking = new ServiceBooking(resultSet.getInt("booking_id"),
						resultSet.getString("customer_id"), resultSet.getString("customer_name"),
						resultSet.getString("phone_number"), resultSet.getString("vehicle_registration"),
						resultSet.getString("vehicle_model"), resultSet.getString("service_type"),
						resultSet.getDate("appointment_date").toLocalDate(), resultSet.getString("appointment_time"));

				bookingTable.getItems().add(booking);
			}

			statusLabel.setText("Bookings loaded successfully!");
		} catch (SQLException e) {
			statusLabel.setText("Unable to retrieve bookings.");

			e.printStackTrace();
		}
	}
}
