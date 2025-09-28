import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame {
    private JComboBox<String> roleComboBox;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton signInButton;

    public Login() {
        ImageIcon appIcon = new ImageIcon("school.png");
        setIconImage(appIcon.getImage());

        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(620, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(245, 245, 247));

        // Main container panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        mainPanel.setBackground(new Color(245, 245, 247));

        // Header panel with proper sizing
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(18, 83, 178));
        headerPanel.setPreferredSize(new Dimension(500, 80));
        headerPanel.setMaximumSize(new Dimension(500, 80));
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 25));
        headerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLabel = new JLabel("STUDENT MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        // Subtitle with proper spacing
        JLabel subtitleLabel = new JLabel("Sign in to your account to continue");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(100, 100, 100));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(25, 0, 25, 0));

        // Login card with better layout
        JPanel loginCard = new JPanel();
        loginCard.setLayout(new BoxLayout(loginCard, BoxLayout.Y_AXIS));
        loginCard.setBackground(Color.WHITE);
        loginCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));
        loginCard.setPreferredSize(new Dimension(400, 350));
        loginCard.setMaximumSize(new Dimension(400, 350));
        loginCard.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Login title
        JLabel loginTitle = new JLabel("Login");
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        loginTitle.setForeground(new Color(30, 30, 30));
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 25, 0));
        loginCard.add(loginTitle);

        // Role section
        JPanel rolePanel = createFieldPanel("Role", createRoleComboBox());
        loginCard.add(rolePanel);
        loginCard.add(Box.createVerticalStrut(15));

        // Username section
        JPanel usernamePanel = createFieldPanel("Username", createUsernameField());
        loginCard.add(usernamePanel);
        loginCard.add(Box.createVerticalStrut(15));

        // Password section
        JPanel passwordPanel = createFieldPanel("Password", createPasswordField());
        loginCard.add(passwordPanel);
        loginCard.add(Box.createVerticalStrut(25));

        // Sign in button
        signInButton = new JButton("Sign In");
        signInButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        signInButton.setBackground(new Color(18, 83, 178));

        signInButton.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        signInButton.setPreferredSize(new Dimension(340, 45));
        signInButton.setMaximumSize(new Dimension(340, 45));
        signInButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        signInButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signInButton.setFocusPainted(false);
        signInButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });

        // Add hover effect to button
        signInButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                signInButton.setBackground(new Color(15, 70, 150));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                signInButton.setBackground(new Color(18, 83, 178));
            }
        });

        loginCard.add(signInButton);

        // Add components to main panel
        mainPanel.add(headerPanel);
        mainPanel.add(subtitleLabel);
        mainPanel.add(loginCard);
        mainPanel.add(Box.createVerticalGlue());

        add(mainPanel);
        setVisible(true);
    }


    private JPanel createFieldPanel(String labelText, JComponent field) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(new Color(60, 60, 60));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(field);

        return panel;
    }

    private JComboBox<String> createRoleComboBox() {
        String[] roles = {"Select your role", "Admin", "Instructor", "Student"};
        roleComboBox = new JComboBox<>(roles);
        roleComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        roleComboBox.setBackground(Color.WHITE);
        roleComboBox.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        roleComboBox.setPreferredSize(new Dimension(340, 40));
        roleComboBox.setMaximumSize(new Dimension(340, 40));
        return roleComboBox;
    }

    private JTextField createUsernameField() {
        usernameField = new JTextField();
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setText("Enter your username");
        usernameField.setForeground(new Color(150, 150, 150));
        usernameField.setBackground(Color.WHITE);
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        usernameField.setPreferredSize(new Dimension(340, 40));
        usernameField.setMaximumSize(new Dimension(340, 40));

        usernameField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (usernameField.getText().equals("Enter your username")) {
                    usernameField.setText("");
                    usernameField.setForeground(Color.BLACK);
                }
                usernameField.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(18, 83, 178), 2),
                        BorderFactory.createEmptyBorder(7, 11, 7, 11)
                ));
            }

            public void focusLost(java.awt.event.FocusEvent evt) {
                if (usernameField.getText().isEmpty()) {
                    usernameField.setText("Enter your username");
                    usernameField.setForeground(new Color(150, 150, 150));
                }
                usernameField.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(200, 200, 200)),
                        BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
            }
        });

        return usernameField;
    }

    private JPasswordField createPasswordField() {
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setEchoChar((char) 0);
        passwordField.setText("Enter your password");
        passwordField.setForeground(new Color(150, 150, 150));
        passwordField.setBackground(Color.WHITE);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        passwordField.setPreferredSize(new Dimension(340, 40));
        passwordField.setMaximumSize(new Dimension(340, 40));

        passwordField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (new String(passwordField.getPassword()).equals("Enter your password")) {
                    passwordField.setText("");
                    passwordField.setForeground(Color.BLACK);
                    passwordField.setEchoChar('•');
                }
                passwordField.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(18, 83, 178), 2),
                        BorderFactory.createEmptyBorder(7, 11, 7, 11)
                ));
            }

            public void focusLost(java.awt.event.FocusEvent evt) {
                if (new String(passwordField.getPassword()).isEmpty()) {
                    passwordField.setText("Enter your password");
                    passwordField.setForeground(new Color(150, 150, 150));
                    passwordField.setEchoChar((char) 0);
                }
                passwordField.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(200, 200, 200)),
                        BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
            }
        });

        return passwordField;
    }

    private void handleLogin() {
        String selectedRole = (String) roleComboBox.getSelectedItem();
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.equals("Enter your username")) username = "";
        if (password.equals("Enter your password")) password = "";

        if ("Select your role".equals(selectedRole)) {
            JOptionPane.showMessageDialog(this, "Please select your role!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this, "Welcome, " + username + "!\nRole: " + selectedRole,
                "Login Successful", JOptionPane.INFORMATION_MESSAGE);
    }


}