package citybites.ui;

import citybites.data.DataManager;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RegistrationFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField, confirmPasswordField;
    private JButton registerButton, loginButton;
    private BackgroundPanel backgroundPanel;
    private LoginFrame parentLoginFrame;
    
    public RegistrationFrame(LoginFrame parent) {
        this.parentLoginFrame = parent;
        initializeComponents();
        setupLayout();
        attachListeners();
    }
    
    private void initializeComponents() {
        setTitle("CITY Bites - Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setResizable(true);
        
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        confirmPasswordField = new JPasswordField(20);
        confirmPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));
        confirmPasswordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        registerButton = new JButton("Create Account");
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.setBackground(new Color(255, 87, 34));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setPreferredSize(new Dimension(200, 40));
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        loginButton = new JButton("Already have an account? Sign In");
        loginButton.setFont(new Font("Arial", Font.PLAIN, 12));
        loginButton.setPreferredSize(new Dimension(250, 30));
        loginButton.setBorderPainted(false);
        loginButton.setContentAreaFilled(false);
        loginButton.setForeground(new Color(255, 87, 34));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Create background panel with gradient
        backgroundPanel = new BackgroundPanel();
        backgroundPanel.setLayout(new BorderLayout());
        
        // Create semi-transparent card panel for the form
        JPanel cardPanel = new JPanel(new GridBagLayout());
        cardPanel.setOpaque(false);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Create the form panel with semi-transparent background
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(true);
        formPanel.setBackground(new Color(255, 255, 255, 240)); // Semi-transparent white
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(5, 5, 5, 5),
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 0, 0, 30), 1),
                BorderFactory.createEmptyBorder(35, 35, 35, 35)
            )
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Logo (small size)
        JLabel logoLabel = new JLabel();
        File logoFile = new File("images/logo.png");
        if (logoFile.exists()) {
            try {
                ImageIcon originalIcon = new ImageIcon(logoFile.getAbsolutePath());
                Image scaledImage = originalIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                logoLabel.setIcon(new ImageIcon(scaledImage));
            } catch (Exception e) {
                // Logo failed to load, continue without it
            }
        }
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 10, 0);
        if (logoLabel.getIcon() != null) {
            formPanel.add(logoLabel, gbc);
        }
        
        JLabel titleLabel = new JLabel("Welcome to City Bites");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(255, 87, 34));
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 10, 0);
        formPanel.add(titleLabel, gbc);
        
        JLabel subtitleLabel = new JLabel("Create your account to start ordering delicious meals");
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 13));
        subtitleLabel.setForeground(new Color(100, 100, 100));
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 25, 0);
        formPanel.add(subtitleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(8, 10, 8, 10);
        
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        usernameLabel.setForeground(new Color(60, 60, 60));
        gbc.gridy = 3;
        gbc.gridx = 0;
        formPanel.add(usernameLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(usernameField, gbc);
        
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        passwordLabel.setForeground(new Color(60, 60, 60));
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        formPanel.add(passwordLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(passwordField, gbc);
        
        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        confirmLabel.setForeground(new Color(60, 60, 60));
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        formPanel.add(confirmLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(confirmPasswordField, gbc);
        
        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.weightx = 0;
        gbc.insets = new Insets(20, 10, 10, 10);
        formPanel.add(registerButton, gbc);
        
        gbc.gridy = 7;
        gbc.insets = new Insets(15, 10, 0, 10);
        formPanel.add(loginButton, gbc);
        
        cardPanel.add(formPanel, new GridBagConstraints());
        backgroundPanel.add(cardPanel, BorderLayout.CENTER);
        
        add(backgroundPanel, BorderLayout.CENTER);
    }
    
    // Custom panel for background image/gradient
    private class BackgroundPanel extends JPanel {
        private Image backgroundImage;
        
        public BackgroundPanel() {
            // Try to load a background image if available
            // You can place a background image file in the project root or resources folder
            // For now, we'll use gradient as default
            backgroundImage = null;
            
            // Uncomment and modify the path if you want to use a specific image file:
            // File imgFile = new File("background.jpg");
            // if (imgFile.exists()) {
            //     backgroundImage = new ImageIcon(imgFile.getAbsolutePath()).getImage();
            // }
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            
            int width = getWidth();
            int height = getHeight();
            
            if (backgroundImage != null) {
                // Draw background image with overlay for readability
                g2d.drawImage(backgroundImage, 0, 0, width, height, this);
                
                // Add semi-transparent overlay to ensure form readability
                g2d.setColor(new Color(0, 0, 0, 100));
                g2d.fillRect(0, 0, width, height);
            } else {
                // Create a gradient background (food-themed colors)
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(255, 152, 0, 220),
                    0, height, new Color(255, 248, 240, 250)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, width, height);
                
                // Add some decorative circles for visual interest
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(255, 87, 34, 30));
                g2d.fillOval(-50, -50, 200, 200);
                g2d.fillOval(width - 150, height - 150, 250, 250);
                g2d.fillOval(width / 2, -100, 300, 300);
            }
            
            g2d.dispose();
        }
    }
    
    private void attachListeners() {
        registerButton.addActionListener(e -> handleRegistration());
        loginButton.addActionListener(e -> {
            this.setVisible(false);
            if (parentLoginFrame != null) {
                parentLoginFrame.setVisible(true);
            } else {
                new LoginFrame().setVisible(true);
            }
        });
    }
    
    /**
     * Handles new user registration.
     * Validates all input fields, checks password match and minimum length,
     * registers the user with DataManager, and redirects to login screen on success.
     * Shows appropriate error messages for validation failures.
     */
    private void handleRegistration() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        // Registration is only available for customers, not admins
        boolean isAdmin = false;
        
        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            ThemedDialog.showWarning(this, 
                "Please complete all required fields to create your account.", 
                "Missing Ingredients");
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            ThemedDialog.showWarning(this, 
                "The passwords you entered do not match. Please verify and try again.", 
                "Recipe Doesn't Match");
            return;
        }
        
        if (password.length() < 3) {
            ThemedDialog.showWarning(this, 
                "For your security, please choose a password with at least 3 characters.", 
                "Recipe Too Short");
            return;
        }
        
        if (DataManager.registerUser(username, password, isAdmin)) {
            ThemedDialog.showInfo(this, 
                "Welcome to City Bites! Your account has been created successfully.\n\nYou can now sign in to start ordering your favorite meals.", 
                "Welcome to City Bites!");
            this.setVisible(false);
            // Show login frame after successful registration
            if (parentLoginFrame != null) {
                parentLoginFrame.setVisible(true);
            } else {
                new LoginFrame().setVisible(true);
            }
        } else {
            ThemedDialog.showWarning(this, 
                "This username is already taken. Please choose a different username to continue.", 
                "Table Already Taken");
        }
    }
}

