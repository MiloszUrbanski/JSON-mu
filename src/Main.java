import com.fasterxml.jackson.databind.ObjectMapper;
import javax.swing.*;
import java.awt.*;
import java.io.File;

class UserProfile {
    private String name;
    private String lastName;
    private String email;

    public UserProfile() {}
    public UserProfile(String name, String lastName, String email) {
        this.name = name;
        this.lastName = lastName;
        this.email = email;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

class StorageManager {
    private static final String FILE_PATH = "profile.json";
    private static ObjectMapper mapper = new ObjectMapper();

    public static void save(UserProfile profile) throws Exception {
        mapper.writeValue(new File(FILE_PATH), profile);
    }

    public static UserProfile load() throws Exception {
        return mapper.readValue(new File(FILE_PATH), UserProfile.class);
    }
}

public class Main extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainContainer = new JPanel(cardLayout);

    private JTextField nameInput = new JTextField();
    private JTextField lastNameInput = new JTextField();
    private JTextField emailInput = new JTextField();

    private JLabel displayInfo = new JLabel("Brak danych", SwingConstants.CENTER);

    public Main() {
        setTitle("System Profilu");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainContainer.add(createFormView(), "FORM");
        mainContainer.add(createProfileView(), "VIEW");

        add(mainContainer);
        setVisible(true);
    }

    private JPanel createFormView() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Imię:"));
        panel.add(nameInput);
        panel.add(new JLabel("Nazwisko:"));
        panel.add(lastNameInput);
        panel.add(new JLabel("Email:"));
        panel.add(emailInput);

        JButton saveBtn = new JButton("Zapisz i Dalej");
        saveBtn.addActionListener(e -> {
            try {
                UserProfile profile = new UserProfile(
                        nameInput.getText(),
                        lastNameInput.getText(),
                        emailInput.getText()
                );
                StorageManager.save(profile);
                updateLabels();
                cardLayout.show(mainContainer, "VIEW");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Błąd zapisu!");
            }
        });

        panel.add(saveBtn);
        return panel;
    }

    private JPanel createProfileView() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(displayInfo, BorderLayout.CENTER);

        JButton backBtn = new JButton("Powrót do edycji");
        backBtn.addActionListener(e -> cardLayout.show(mainContainer, "FORM"));

        panel.add(backBtn, BorderLayout.SOUTH);
        return panel;
    }

    private void updateLabels() throws Exception {
        UserProfile p = StorageManager.load();
        String html = "<html><div style='text-align: center;'>" +
                "<b>Imię:</b> " + p.getName() + "<br>" +
                "<b>Nazwisko:</b> " + p.getLastName() + "<br>" +
                "<b>Email:</b> " + p.getEmail() + "</div></html>";
        displayInfo.setText(html);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}