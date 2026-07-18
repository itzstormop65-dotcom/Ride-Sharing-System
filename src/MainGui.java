import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import models.users.Rider;
import models.users.Driver;
import models.vehicles.Sedan;
import models.vehicles.SUV;
import models.vehicles.Bike;
import models.trip.Location;
import models.trip.RideRequest;
import models.trip.Trip;
import models.trip.Receipt;
import Services.RideMatchingService;

public class MainGui {

    // ── Shared data used across all screens ──
    private Rider rider;
    private Trip currentTrip;
    private ArrayList<Driver> driverList = new ArrayList<>();

    // ── Window & layout ──
    private JFrame frame;
    private JPanel cardPanel;
    private CardLayout cardLayout;

    // ── Screen name constants ──
    private static final String SCREEN_WELCOME = "welcome";
    private static final String SCREEN_RIDER_REG = "riderReg";
    private static final String SCREEN_RIDER_DASH = "riderDash";
    private static final String SCREEN_REQUEST_RIDE = "requestRide";
    private static final String SCREEN_TRIP = "trip";
    private static final String SCREEN_RECEIPT = "receipt";
    private static final String SCREEN_DRIVER_REG = "driverReg";
    private static final String SCREEN_DRIVER_DASH = "driverDash";

    // ── Colors ──
    private static final Color ACCENT_COLOR = new Color(41, 98, 195); // blue buttons
    private static final Color ACCENT_HOVER = new Color(21, 72, 160); // darker on hover
    private static final Color SUCCESS_COLOR = new Color(34, 139, 34); // dark green
    private static final Color ERROR_COLOR = new Color(180, 30, 30); // dark red
    private static final Color LABEL_COLOR = new Color(70, 70, 70); // dark gray for labels
    private static final Color BG_PANEL = new Color(245, 246, 250); // very light gray bg

    // ── Fonts ──
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 17);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 12);
    private static final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);

    // ENTRY POINT

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGui().run());
    }

    public void run() {

        // ── Dummy drivers for testing ──
        Sedan sedan = new Sedan("V001", "ABC-123", 4, "Toyota Corolla", "White");
        driverList.add(new Driver(101, "Ahmed", "ahmed@gmail.com", "0301-1111111", 0, sedan, true));

        SUV suv = new SUV("V002", "XYZ-456", 7, 25, "Honda CRV", "Black");
        driverList.add(new Driver(102, "Ali", "ali@gmail.com", "0302-2222222", 0, suv, true));

        Bike bike = new Bike("V003", "DEF-789", 1, "Yamaha 125", "Red");
        driverList.add(new Driver(103, "Usman", "usman@gmail.com", "0303-3333333", 0, bike, true));

        // ── Create window ──
        frame = new JFrame("Ride Sharing System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(460, 580);
        frame.setLocationRelativeTo(null);

        // ── CardLayout panel ──
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // ── Add all screens ──
        cardPanel.add(buildWelcomeScreen(), SCREEN_WELCOME);
        cardPanel.add(buildRiderRegScreen(), SCREEN_RIDER_REG);
        cardPanel.add(buildRiderDashScreen(), SCREEN_RIDER_DASH);
        cardPanel.add(buildRequestRideScreen(), SCREEN_REQUEST_RIDE);
        cardPanel.add(buildTripScreen(), SCREEN_TRIP);
        cardPanel.add(buildReceiptScreen(), SCREEN_RECEIPT);
        cardPanel.add(buildDriverRegScreen(), SCREEN_DRIVER_REG);
        cardPanel.add(buildDriverDashScreen(), SCREEN_DRIVER_DASH);

        frame.add(cardPanel);
        frame.setVisible(true);
        showScreen(SCREEN_WELCOME);
    }

    // Switch to a screen by name
    private void showScreen(String name) {
        cardLayout.show(cardPanel, name);
    }

    // Standard blue button with hover effect
    private JButton makeButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setForeground(Color.WHITE);
        btn.setBackground(ACCENT_COLOR);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setPreferredSize(new Dimension(220, 38));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(ACCENT_HOVER);
            }

            public void mouseExited(MouseEvent e) {
                btn.setBackground(ACCENT_COLOR);
            }
        });
        return btn;
    }

    // Plain text field with placeholder behavior
    private JTextField makeField(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(FONT_INPUT);
        field.setForeground(Color.GRAY);
        field.setText(placeholder);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(180, 180, 180), 1),
                new EmptyBorder(6, 10, 6, 10)));
        field.setPreferredSize(new Dimension(340, 36));
        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                }
            }
        });
        return field;
    }

    // Returns real text or "" if placeholder is still showing
    private String getFieldText(JTextField field, String placeholder) {
        String t = field.getText().trim();
        return t.equals(placeholder) ? "" : t;
    }

    // Small gray form label
    private JLabel makeLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(LABEL_COLOR);
        return lbl;
    }

    // Error label (red, starts empty)
    private JLabel makeErrorLabel() {
        JLabel lbl = new JLabel(" ");
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(ERROR_COLOR);
        return lbl;
    }

    // Adds a label + field pair to a vertical BoxLayout panel
    private void addFormRow(JPanel panel, String labelText, JTextField field) {
        panel.add(makeLabel(labelText));
        panel.add(Box.createVerticalStrut(3));
        panel.add(field);
        panel.add(Box.createVerticalStrut(10));
    }

    // White centered card panel with light gray outer background
    private JPanel makeCard(int width, int height) {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(210, 210, 210), 1),
                new EmptyBorder(28, 32, 28, 32)));
        if (width > 0 && height > 0)
            card.setPreferredSize(new Dimension(width, height));
        return card;
    }

    // Centers a card in a light gray background
    private JPanel wrapInBackground(JPanel card) {
        JPanel bg = new JPanel(new GridBagLayout());
        bg.setBackground(BG_PANEL);
        bg.add(card);
        return bg;
    }

    // SCREEN 1: Welcome

    private JPanel buildWelcomeScreen() {
        JPanel card = makeCard(340, 300);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Ride Sharing System", SwingConstants.CENTER);
        title.setFont(FONT_TITLE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(260, 1));

        JLabel sub = new JLabel("Select your role to continue", SwingConstants.CENTER);
        sub.setFont(FONT_SMALL);
        sub.setForeground(Color.GRAY);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton riderBtn = makeButton("I am a Rider");
        JButton driverBtn = makeButton("I am a Driver");
        riderBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        driverBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(8));
        card.add(sep);
        card.add(Box.createVerticalStrut(8));
        card.add(sub);
        card.add(Box.createVerticalStrut(24));
        card.add(riderBtn);
        card.add(Box.createVerticalStrut(10));
        card.add(driverBtn);

        riderBtn.addActionListener(e -> showScreen(SCREEN_RIDER_REG));
        driverBtn.addActionListener(e -> showScreen(SCREEN_DRIVER_REG));

        return wrapInBackground(card);
    }

    // SCREEN 2: Rider Registration

    private JTextField riderNameField, riderEmailField, riderPhoneField, riderAddressField;
    private JLabel riderErrorLabel;
    private JLabel welcomeRiderLabel;

    private JPanel buildRiderRegScreen() {
        riderNameField = makeField("e.g. Zulaikha Ashfaq");
        riderEmailField = makeField("e.g. zulaikha@email.com");
        riderPhoneField = makeField("e.g. 0300-1234567");
        riderAddressField = makeField("e.g. F-10 Islamabad");
        riderErrorLabel = makeErrorLabel();

        JPanel card = makeCard(360, 0);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Rider Registration", SwingConstants.CENTER);
        heading.setFont(FONT_HEADING);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton registerBtn = makeButton("Register as Rider");
        registerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(heading);
        card.add(Box.createVerticalStrut(18));
        addFormRow(card, "Full Name", riderNameField);
        addFormRow(card, "Email Address", riderEmailField);
        addFormRow(card, "Phone Number", riderPhoneField);
        addFormRow(card, "Saved Address", riderAddressField);
        card.add(riderErrorLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(registerBtn);

        registerBtn.addActionListener(e -> {
            String name = getFieldText(riderNameField, "e.g. Zulaikha Ashfaq");
            String email = getFieldText(riderEmailField, "e.g. zulaikha@email.com");
            String phone = getFieldText(riderPhoneField, "e.g. 0300-1234567");
            String address = getFieldText(riderAddressField, "e.g. F-10 Islamabad");

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                riderErrorLabel.setText("Please fill in Name, Email and Phone.");
                return;
            }
            rider = new Rider(1, name, email, phone, address);
            welcomeRiderLabel.setText("Welcome, " + name + "!");
            riderErrorLabel.setText(" ");
            showScreen(SCREEN_RIDER_DASH);
        });

        return wrapInBackground(card);
    }

    // SCREEN 3: Rider Dashboard

    private JPanel buildRiderDashScreen() {
        welcomeRiderLabel = new JLabel("Welcome!", SwingConstants.CENTER);
        welcomeRiderLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        welcomeRiderLabel.setForeground(SUCCESS_COLOR);
        welcomeRiderLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel card = makeCard(320, 240);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Rider Dashboard", SwingConstants.CENTER);
        heading.setFont(FONT_HEADING);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton requestBtn = makeButton("Request a Ride");
        requestBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(heading);
        card.add(Box.createVerticalStrut(12));
        card.add(new JSeparator());
        card.add(Box.createVerticalStrut(12));
        card.add(welcomeRiderLabel);
        card.add(Box.createVerticalStrut(20));
        card.add(requestBtn);

        requestBtn.addActionListener(e -> showScreen(SCREEN_REQUEST_RIDE));
        return wrapInBackground(card);
    }

    // SCREEN 4: Request Ride
    private JTextField pickupAddrField, pickupLatField, pickupLngField;
    private JTextField dropoffAddrField, dropoffLatField, dropoffLngField;
    private JComboBox<String> vehicleDropdown;
    private JLabel requestErrorLabel;

    private JLabel driverInfoLabel;
    private JLabel pinDisplayLabel;
    private JTextField pinInputField;
    private JButton endTripBtn, verifyPinBtn;
    private JLabel tripStatusLabel;
    private String correctPin;

    private JPanel buildRequestRideScreen() {
        pickupAddrField = makeField("Pickup Address (e.g. F-10 Markaz)");
        pickupLatField = makeField("Pickup Latitude (e.g. 33.6)");
        pickupLngField = makeField("Pickup Longitude (e.g. 73.0)");
        dropoffAddrField = makeField("Dropoff Address (e.g. Blue Area)");
        dropoffLatField = makeField("Dropoff Latitude (e.g. 33.7)");
        dropoffLngField = makeField("Dropoff Longitude (e.g. 73.1)");
        requestErrorLabel = makeErrorLabel();

        vehicleDropdown = new JComboBox<>(new String[] { "-- Select Vehicle Type --", "Sedan", "SUV", "Bike" });
        vehicleDropdown.setFont(FONT_INPUT);
        vehicleDropdown.setPreferredSize(new Dimension(340, 36));

        JPanel card = makeCard(370, 0);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Request a Ride", SwingConstants.CENTER);
        heading.setFont(FONT_HEADING);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton findBtn = makeButton("Find Driver");
        findBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(heading);
        card.add(Box.createVerticalStrut(15));
        addFormRow(card, "Pickup Address", pickupAddrField);
        addFormRow(card, "Pickup Latitude", pickupLatField);
        addFormRow(card, "Pickup Longitude", pickupLngField);
        addFormRow(card, "Dropoff Address", dropoffAddrField);
        addFormRow(card, "Dropoff Latitude", dropoffLatField);
        addFormRow(card, "Dropoff Longitude", dropoffLngField);
        card.add(makeLabel("Vehicle Type"));
        card.add(Box.createVerticalStrut(3));
        vehicleDropdown.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(vehicleDropdown);
        card.add(Box.createVerticalStrut(10));
        card.add(requestErrorLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(findBtn);

        JScrollPane scroll = new JScrollPane(wrapInBackground(card));
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG_PANEL);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BG_PANEL);
        wrapper.add(scroll, BorderLayout.CENTER);

        findBtn.addActionListener(e -> {
            String pAddr = getFieldText(pickupAddrField, "Pickup Address (e.g. F-10 Markaz)");
            String dAddr = getFieldText(dropoffAddrField, "Dropoff Address (e.g. Blue Area)");
            String vType = (String) vehicleDropdown.getSelectedItem();

            if (pAddr.isEmpty() || dAddr.isEmpty() || vType.startsWith("--")) {
                requestErrorLabel.setText("Please fill in all fields.");
                return;
            }

            double pLat, pLng, dLat, dLng;
            try {
                pLat = Double.parseDouble(getFieldText(pickupLatField, "Pickup Latitude (e.g. 33.6)"));
                pLng = Double.parseDouble(getFieldText(pickupLngField, "Pickup Longitude (e.g. 73.0)"));
                dLat = Double.parseDouble(getFieldText(dropoffLatField, "Dropoff Latitude (e.g. 33.7)"));
                dLng = Double.parseDouble(getFieldText(dropoffLngField, "Dropoff Longitude (e.g. 73.1)"));
            } catch (NumberFormatException ex) {
                requestErrorLabel.setText("Latitude and Longitude must be numbers.");
                return;
            }

            Location pickup = new Location(pLat, pLng, pAddr);
            Location dropoff = new Location(dLat, dLng, dAddr);
            RideRequest request = new RideRequest(rider, pickup, dropoff, vType);

            Driver matched = new RideMatchingService().findDriver(driverList, request);
            if (matched == null) {
                requestErrorLabel.setText("No driver available for " + vType + ".");
                return;
            }

            currentTrip = new Trip(matched, rider, request);

            driverInfoLabel.setText(
                    "<html><b>Driver:</b> " + matched.getName() +
                            "<br><b>Vehicle:</b> " + matched.getVehicle().getCategory() +
                            "<br><b>Pickup:</b> " + pAddr +
                            "<br><b>Dropoff:</b> " + dAddr + "</html>");

            correctPin = String.valueOf((int) (Math.random() * 9000) + 1000);
            pinDisplayLabel.setText("Your PIN:  " + correctPin);
            pinInputField.setText("");
            pinInputField.setForeground(Color.GRAY);
            endTripBtn.setEnabled(false);
            verifyPinBtn.setEnabled(true);
            tripStatusLabel.setText(" ");

            requestErrorLabel.setText(" ");
            showScreen(SCREEN_TRIP);
        });

        return wrapper;
    }

    // SCREEN 5: Trip

    private JPanel buildTripScreen() {
        driverInfoLabel = new JLabel("Driver info will appear here.");
        driverInfoLabel.setFont(FONT_INPUT);
        driverInfoLabel.setForeground(LABEL_COLOR);
        driverInfoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        pinDisplayLabel = new JLabel("Your PIN:  ----");
        pinDisplayLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        pinDisplayLabel.setForeground(new Color(41, 98, 195));
        pinDisplayLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        pinInputField = makeField("Enter 4-digit PIN");
        tripStatusLabel = new JLabel(" ", SwingConstants.CENTER);
        tripStatusLabel.setFont(FONT_SMALL);
        tripStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        verifyPinBtn = makeButton("Verify PIN & Start Trip");
        verifyPinBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        endTripBtn = makeButton("End Trip");
        endTripBtn.setBackground(new Color(180, 30, 30));
        endTripBtn.setEnabled(false);
        endTripBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        endTripBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (endTripBtn.isEnabled())
                    endTripBtn.setBackground(new Color(140, 20, 20));
            }

            public void mouseExited(MouseEvent e) {
                endTripBtn.setBackground(new Color(180, 30, 30));
            }
        });

        JPanel card = makeCard(360, 0);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Trip Details", SwingConstants.CENTER);
        heading.setFont(FONT_HEADING);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(heading);
        card.add(Box.createVerticalStrut(12));
        card.add(new JSeparator());
        card.add(Box.createVerticalStrut(12));
        card.add(driverInfoLabel);
        card.add(Box.createVerticalStrut(14));
        card.add(pinDisplayLabel);
        card.add(Box.createVerticalStrut(14));
        card.add(makeLabel("Enter PIN to verify:"));
        card.add(Box.createVerticalStrut(4));
        card.add(pinInputField);
        card.add(Box.createVerticalStrut(10));
        card.add(verifyPinBtn);
        card.add(Box.createVerticalStrut(8));
        card.add(endTripBtn);
        card.add(Box.createVerticalStrut(8));
        card.add(tripStatusLabel);

        verifyPinBtn.addActionListener(e -> {
            String entered = getFieldText(pinInputField, "Enter 4-digit PIN");
            if (entered.equals(correctPin)) {
                currentTrip.start();
                tripStatusLabel.setText("Trip started. Click End Trip when you arrive.");
                tripStatusLabel.setForeground(SUCCESS_COLOR);
                endTripBtn.setEnabled(true);
                verifyPinBtn.setEnabled(false);
            } else {
                tripStatusLabel.setText("Incorrect PIN. Please try again.");
                tripStatusLabel.setForeground(ERROR_COLOR);
            }
        });

        endTripBtn.addActionListener(e -> {
            currentTrip.end();
            Receipt receipt = new Receipt(currentTrip);
            receipt.PrintReceipt();

            receiptDetailsLabel.setText(
                    "<html>" +
                            "<b>Receipt ID:</b> " + receipt.getId() + "<br><br>" +
                            "<b>Rider:</b> " + currentTrip.getRider().getName() + "<br>" +
                            "<b>Driver:</b> " + currentTrip.getDriver().getName() + "<br>" +
                            "<b>Pickup:</b> " + currentTrip.getRequest().getPickup().getAddress() + "<br>" +
                            "<b>Dropoff:</b> " + currentTrip.getRequest().getDropoff().getAddress() + "<br><br>" +
                            "<b>Fare:  Rs. " + String.format("%.2f", currentTrip.getFare()) + "</b>" +
                            "</html>");
            showScreen(SCREEN_RECEIPT);
        });

        return wrapInBackground(card);
    }

    // SCREEN 6: Receipt
    private JLabel receiptDetailsLabel;

    private JPanel buildReceiptScreen() {
        receiptDetailsLabel = new JLabel("Receipt will appear here.");
        receiptDetailsLabel.setFont(FONT_INPUT);
        receiptDetailsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel card = makeCard(340, 0);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Trip Receipt", SwingConstants.CENTER);
        heading.setFont(FONT_HEADING);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton backBtn = makeButton("Back to Home");
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(heading);
        card.add(Box.createVerticalStrut(10));
        card.add(new JSeparator());
        card.add(Box.createVerticalStrut(14));
        card.add(receiptDetailsLabel);
        card.add(Box.createVerticalStrut(20));
        card.add(backBtn);

        backBtn.addActionListener(e -> {
            // Reset rider registration fields
            riderNameField.setText("e.g. Sara Khan");
            riderNameField.setForeground(Color.GRAY);
            riderEmailField.setText("e.g. sara@email.com");
            riderEmailField.setForeground(Color.GRAY);
            riderPhoneField.setText("e.g. 0300-1234567");
            riderPhoneField.setForeground(Color.GRAY);
            riderAddressField.setText("e.g. F-10 Islamabad");
            riderAddressField.setForeground(Color.GRAY);

            // Reset request fields
            pickupAddrField.setText("Pickup Address (e.g. F-10 Markaz)");
            pickupAddrField.setForeground(Color.GRAY);
            pickupLatField.setText("Pickup Latitude (e.g. 33.6)");
            pickupLatField.setForeground(Color.GRAY);
            pickupLngField.setText("Pickup Longitude (e.g. 73.0)");
            pickupLngField.setForeground(Color.GRAY);
            dropoffAddrField.setText("Dropoff Address (e.g. Blue Area)");
            dropoffAddrField.setForeground(Color.GRAY);
            dropoffLatField.setText("Dropoff Latitude (e.g. 33.7)");
            dropoffLatField.setForeground(Color.GRAY);
            dropoffLngField.setText("Dropoff Longitude (e.g. 73.1)");
            dropoffLngField.setForeground(Color.GRAY);
            vehicleDropdown.setSelectedIndex(0);

            showScreen(SCREEN_WELCOME);
        });

        return wrapInBackground(card);
    }

    // SCREEN 7: Driver Registration

    private JTextField driverNameField, driverEmailField, driverPhoneField;
    private JTextField plateField, modelField, colorField;
    private JComboBox<String> driverVehicleDropdown;
    private JLabel driverErrorLabel;
    private JLabel welcomeDriverLabel;

    private JPanel buildDriverRegScreen() {
        driverNameField = makeField("e.g. Ahmed Raza");
        driverEmailField = makeField("e.g. ahmed@email.com");
        driverPhoneField = makeField("e.g. 0301-9876543");
        plateField = makeField("e.g. ABC-123");
        modelField = makeField("e.g. Toyota Corolla");
        colorField = makeField("e.g. White");
        driverErrorLabel = makeErrorLabel();

        driverVehicleDropdown = new JComboBox<>(new String[] { "-- Select Vehicle Type --", "Sedan", "SUV", "Bike" });
        driverVehicleDropdown.setFont(FONT_INPUT);
        driverVehicleDropdown.setPreferredSize(new Dimension(340, 36));

        JPanel card = makeCard(370, 0);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Driver Registration", SwingConstants.CENTER);
        heading.setFont(FONT_HEADING);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton registerBtn = makeButton("Register as Driver");
        registerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(heading);
        card.add(Box.createVerticalStrut(15));
        addFormRow(card, "Full Name", driverNameField);
        addFormRow(card, "Email Address", driverEmailField);
        addFormRow(card, "Phone Number", driverPhoneField);
        addFormRow(card, "Plate Number", plateField);
        addFormRow(card, "Vehicle Model", modelField);
        addFormRow(card, "Vehicle Color", colorField);
        card.add(makeLabel("Vehicle Type"));
        card.add(Box.createVerticalStrut(3));
        driverVehicleDropdown.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(driverVehicleDropdown);
        card.add(Box.createVerticalStrut(10));
        card.add(driverErrorLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(registerBtn);

        JScrollPane scroll = new JScrollPane(wrapInBackground(card));
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG_PANEL);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BG_PANEL);
        wrapper.add(scroll, BorderLayout.CENTER);

        registerBtn.addActionListener(e -> {
            String name = getFieldText(driverNameField, "e.g. Ahmed Raza");
            String email = getFieldText(driverEmailField, "e.g. ahmed@email.com");
            String phone = getFieldText(driverPhoneField, "e.g. 0301-9876543");
            String plate = getFieldText(plateField, "e.g. ABC-123");
            String model = getFieldText(modelField, "e.g. Toyota Corolla");
            String color = getFieldText(colorField, "e.g. White");
            String vType = (String) driverVehicleDropdown.getSelectedItem();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || vType.startsWith("--")) {
                driverErrorLabel.setText("Please fill in Name, Email, Phone and Vehicle type.");
                return;
            }

            models.vehicles.Vehicle vehicle;
            if (vType.equals("Sedan"))
                vehicle = new Sedan("V100", plate, 4, model, color);
            else if (vType.equals("SUV"))
                vehicle = new SUV("V100", plate, 7, 0, model, color);
            else
                vehicle = new Bike("V100", plate, 1, model, color);

            Driver newDriver = new Driver(200, name, email, phone, 0, vehicle, true);
            driverList.add(newDriver);

            welcomeDriverLabel.setText("Welcome, " + name + "!  Status: Online");
            driverErrorLabel.setText(" ");
            showScreen(SCREEN_DRIVER_DASH);
        });

        return wrapper;
    }

    // SCREEN 8: Driver Dashboard

    private JPanel buildDriverDashScreen() {
        welcomeDriverLabel = new JLabel(" ", SwingConstants.CENTER);
        welcomeDriverLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        welcomeDriverLabel.setForeground(SUCCESS_COLOR);
        welcomeDriverLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel card = makeCard(320, 220);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Driver Dashboard", SwingConstants.CENTER);
        heading.setFont(FONT_HEADING);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel statusLabel = new JLabel("Status: Online", SwingConstants.CENTER);
        statusLabel.setFont(FONT_SMALL);
        statusLabel.setForeground(SUCCESS_COLOR);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(heading);
        card.add(Box.createVerticalStrut(10));
        card.add(new JSeparator());
        card.add(Box.createVerticalStrut(12));
        card.add(welcomeDriverLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(statusLabel);

        return wrapInBackground(card);
    }
}