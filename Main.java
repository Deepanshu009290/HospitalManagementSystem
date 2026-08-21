import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class HospitalManagementSystem extends JFrame {

    // Data Storage (Collections)
    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Doctor> doctors = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();

    // GUI Components
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JTextArea displayArea;

    public HospitalManagementSystem() {
        setTitle("Hospital Management System");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createDashboard(), "Dashboard");
        mainPanel.add(createPatientPanel(), "Patient");
        mainPanel.add(createDoctorPanel(), "Doctor");
        mainPanel.add(createAppointmentPanel(), "Appointment");

        add(mainPanel);
        loadData(); // Load data from files on startup
    }

    // --- MAIN DASHBOARD ---
    private JPanel createDashboard() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("HOSPITAL MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        JButton btnPatient = new JButton("Patient Management");
        JButton btnDoctor = new JButton("Doctor Management");
        JButton btnAppointment = new JButton("Appointment Management");
        JButton btnExit = new JButton("Exit");

        styleButton(btnPatient); styleButton(btnDoctor);
        styleButton(btnAppointment); styleButton(btnExit);

        gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(btnPatient, gbc);
        gbc.gridx = 1;
        panel.add(btnDoctor, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(btnAppointment, gbc);
        gbc.gridx = 1;
        panel.add(btnExit, gbc);

        // Action Listeners
        btnPatient.addActionListener(e -> cardLayout.show(mainPanel, "Patient"));
        btnDoctor.addActionListener(e -> cardLayout.show(mainPanel, "Doctor"));
        btnAppointment.addActionListener(e -> cardLayout.show(mainPanel, "Appointment"));
        btnExit.addActionListener(e -> { saveData(); System.exit(0); });

        return panel;
    }

    // --- PATIENT MODULE ---
    private JPanel createPatientPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Patient"));

        JTextField txtId = new JTextField();
        JTextField txtName = new JTextField();
        JTextField txtAge = new JTextField();
        JTextField txtGender = new JTextField();
        JTextField txtPhone = new JTextField();
        JTextField txtDisease = new JTextField();

        inputPanel.add(new JLabel("Patient ID:")); inputPanel.add(txtId);
        inputPanel.add(new JLabel("Name:")); inputPanel.add(txtName);
        inputPanel.add(new JLabel("Age:")); inputPanel.add(txtAge);
        inputPanel.add(new JLabel("Gender:")); inputPanel.add(txtGender);
        inputPanel.add(new JLabel("Phone:")); inputPanel.add(txtPhone);
        inputPanel.add(new JLabel("Disease:")); inputPanel.add(txtDisease);

        JButton btnAdd = new JButton("Add Patient");
        JButton btnView = new JButton("View All Patients");
        JButton btnBack = new JButton("Back to Dashboard");

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.add(btnAdd); btnPanel.add(btnView); btnPanel.add(btnBack);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(displayArea);

        inputPanel.add(new JLabel("")); inputPanel.add(new JLabel("")); // Spacer
        inputPanel.add(new JLabel("")); inputPanel.add(new JLabel("")); // Spacer

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                int age = Integer.parseInt(txtAge.getText());
                Patient p = new Patient(id, txtName.getText(), age, txtGender.getText(), txtPhone.getText(), txtDisease.getText());
                patients.add(p);
                JOptionPane.showMessageDialog(this, "Patient Added Successfully!");
                clearFields(txtId, txtName, txtAge, txtGender, txtPhone, txtDisease);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input! Please check ID and Age.");
            }
        });

        btnView.addActionListener(e -> {
            displayArea.setText("--- PATIENT LIST ---\n");
            for (Patient p : patients) {
                displayArea.append("ID: " + p.id + " | Name: " + p.name + " | Age: " + p.age + " | Disease: " + p.disease + "\n");
            }
        });

        btnBack.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));
        return panel;
    }

    // --- DOCTOR MODULE ---
    private JPanel createDoctorPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Doctor"));

        JTextField txtId = new JTextField();
        JTextField txtName = new JTextField();
        JTextField txtSpec = new JTextField();
        JTextField txtPhone = new JTextField();

        inputPanel.add(new JLabel("Doctor ID:")); inputPanel.add(txtId);
        inputPanel.add(new JLabel("Name:")); inputPanel.add(txtName);
        inputPanel.add(new JLabel("Specialization:")); inputPanel.add(txtSpec);
        inputPanel.add(new JLabel("Phone:")); inputPanel.add(txtPhone);

        JButton btnAdd = new JButton("Add Doctor");
        JButton btnView = new JButton("View All Doctors");
        JButton btnBack = new JButton("Back to Dashboard");

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.add(btnAdd); btnPanel.add(btnView); btnPanel.add(btnBack);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(displayArea);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                Doctor d = new Doctor(id, txtName.getText(), txtSpec.getText(), txtPhone.getText());
                doctors.add(d);
                JOptionPane.showMessageDialog(this, "Doctor Added Successfully!");
                clearFields(txtId, txtName, txtSpec, txtPhone);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input! Please check ID.");
            }
        });

        btnView.addActionListener(e -> {
            displayArea.setText("--- DOCTOR LIST ---\n");
            for (Doctor d : doctors) {
                displayArea.append("ID: " + d.id + " | Name: " + d.name + " | Spec: " + d.specialization + "\n");
            }
        });

        btnBack.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));
        return panel;
    }

    // --- APPOINTMENT MODULE ---
    private JPanel createAppointmentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Book Appointment"));

        JTextField txtAppId = new JTextField();
        JTextField txtPatId = new JTextField();
        JTextField txtDocId = new JTextField();
        JTextField txtDate = new JTextField();

        inputPanel.add(new JLabel("Appointment ID:")); inputPanel.add(txtAppId);
        inputPanel.add(new JLabel("Patient ID:")); inputPanel.add(txtPatId);
        inputPanel.add(new JLabel("Doctor ID:")); inputPanel.add(txtDocId);
        inputPanel.add(new JLabel("Date (DD-MM-YYYY):")); inputPanel.add(txtDate);

        JButton btnBook = new JButton("Book Appointment");
        JButton btnView = new JButton("View Appointments");
        JButton btnBack = new JButton("Back to Dashboard");

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.add(btnBook); btnPanel.add(btnView); btnPanel.add(btnBack);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(displayArea);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        btnBook.addActionListener(e -> {
            try {
                int appId = Integer.parseInt(txtAppId.getText());
                int patId = Integer.parseInt(txtPatId.getText());
                int docId = Integer.parseInt(txtDocId.getText());
                Appointment a = new Appointment(appId, patId, docId, txtDate.getText());
                appointments.add(a);
                JOptionPane.showMessageDialog(this, "Appointment Booked!");
                clearFields(txtAppId, txtPatId, txtDocId, txtDate);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input! IDs must be numbers.");
            }
        });

        btnView.addActionListener(e -> {
            displayArea.setText("--- APPOINTMENTS ---\n");
            for (Appointment a : appointments) {
                displayArea.append("App ID: " + a.appId + " | Patient ID: " + a.patId + " | Doctor ID: " + a.docId + " | Date: " + a.date + "\n");
            }
        });

        btnBack.addActionListener(e -> cardLayout.show(mainPanel, "Dashboard"));
        return panel;
    }

    // --- FILE HANDLING (Save & Load) ---
    private void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("hospital_data.dat"))) {
            oos.writeObject(patients);
            oos.writeObject(doctors);
            oos.writeObject(appointments);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadData() {
        File file = new File("hospital_data.dat");
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                patients = (ArrayList<Patient>) ois.readObject();
                doctors = (ArrayList<Doctor>) ois.readObject();
                appointments = (ArrayList<Appointment>) ois.readObject();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // --- HELPER METHODS ---
    private void styleButton(JButton btn) {
        btn.setPreferredSize(new Dimension(200, 40));
        btn.setFont(new Font("Arial", Font.PLAIN, 16));
    }

    private void clearFields(JTextField... fields) {
        for (JTextField f : fields) f.setText("");
    }

    // --- OOP MODEL CLASSES (Inner Classes for single-file convenience) ---
    static class Patient implements Serializable {
        int id; String name; int age; String gender, phone, disease;
        public Patient(int id, String name, int age, String gender, String phone, String disease) {
            this.id = id; this.name = name; this.age = age; this.gender = gender; this.phone = phone; this.disease = disease;
        }
    }

    static class Doctor implements Serializable {
        int id; String name, specialization, phone;
        public Doctor(int id, String name, String specialization, String phone) {
            this.id = id; this.name = name; this.specialization = specialization; this.phone = phone;
        }
    }

    static class Appointment implements Serializable {
        int appId, patId, docId; String date;
        public Appointment(int appId, int patId, int docId, String date) {
            this.appId = appId; this.patId = patId; this.docId = docId; this.date = date;
        }
    }

    // --- MAIN METHOD ---
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HospitalManagementSystem app = new HospitalManagementSystem();
            app.setVisible(true);
        });
    }
}