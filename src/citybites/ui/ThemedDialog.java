package citybites.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Utility class for creating themed alert dialogs that match the City Bites design theme.
 * Provides styled message dialogs with custom colors, fonts, and buttons.
 */
public class ThemedDialog {
    private static final Color THEME_COLOR = new Color(255, 87, 34);
    private static final Color THEME_DARK = new Color(230, 70, 20);
    private static final Color BACKGROUND_COLOR = new Color(255, 255, 255);
    private static final Color TEXT_COLOR = new Color(60, 60, 60);
    private static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 14);
    private static final Font MESSAGE_FONT = new Font("Arial", Font.PLAIN, 13);
    
    /**
     * Shows a themed information message dialog.
     */
    public static void showInfo(Component parent, String message, String title) {
        showThemedDialog(parent, message, title, JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Shows a themed warning message dialog.
     * @param parent
     * @param message
     * @param title
     */
    public static void showWarning(Component parent, String message, String title) {
        showThemedDialog(parent, message, title, JOptionPane.WARNING_MESSAGE);
    }
    
    /**
     * Shows a themed error message dialog.
     * @param parent
     * @param message
     * @param title
     */
    public static void showError(Component parent, String message, String title) {
        showThemedDialog(parent, message, title, JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Shows a themed confirmation dialog with Yes/No buttons.
     * Returns JOptionPane.YES_OPTION or JOptionPane.NO_OPTION.
     * @param parent
     * @param message
     * @param title
     * @return 
     */
    public static int showConfirm(Component parent, String message, String title) {
        return showThemedConfirmDialog(parent, message, title);
    }
    
    /**
     * Creates and displays a custom themed dialog with City Bites styling.
     */
    private static void showThemedDialog(Component parent, String message, String title, int messageType) {
        // Get the parent window
        Window parentWindow = parent != null ? SwingUtilities.getWindowAncestor(parent) : null;
        Frame parentFrame = null;
        if (parentWindow instanceof Frame) {
            parentFrame = (Frame) parentWindow;
        } else if (parentWindow instanceof Dialog) {
            parentFrame = (Frame) ((Dialog) parentWindow).getOwner();
        }
        
        // Create custom dialog
        JDialog dialog = new JDialog(parentFrame, title, true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        // Main panel with theme colors
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 25, 20, 25));
        
        // Icon panel
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        iconPanel.setBackground(BACKGROUND_COLOR);
        JLabel iconLabel = new JLabel();
        iconLabel.setIcon(getIconForType(messageType));
        iconPanel.add(iconLabel);
        
        // Message panel
        JPanel messagePanel = new JPanel(new BorderLayout());
        messagePanel.setBackground(BACKGROUND_COLOR);
        messagePanel.setBorder(new EmptyBorder(0, 15, 0, 0));
        
        // Title label
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(THEME_COLOR);
        titleLabel.setBorder(new EmptyBorder(0, 0, 10, 0));
        
        // Message label
        JLabel messageLabel = new JLabel("<html><div style='width:350px;'>" + 
            message.replace("\n", "<br>") + "</div></html>");
        messageLabel.setFont(MESSAGE_FONT);
        messageLabel.setForeground(TEXT_COLOR);
        
        messagePanel.add(titleLabel, BorderLayout.NORTH);
        messagePanel.add(messageLabel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(new EmptyBorder(15, 0, 0, 0));
        
        JButton okButton = createThemedButton("OK");
        okButton.addActionListener(e -> dialog.dispose());
        buttonPanel.add(okButton);
        
        // Add components to main panel
        JPanel contentPanel = new JPanel(new BorderLayout(0, 0));
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.add(iconPanel, BorderLayout.WEST);
        contentPanel.add(messagePanel, BorderLayout.CENTER);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(mainPanel);
        dialog.pack();
        dialog.setLocationRelativeTo(parent);
        dialog.setResizable(false);
        dialog.setVisible(true);
    }
    
    /**
     * Creates a themed button matching the City Bites design.
     */
    private static JButton createThemedButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(THEME_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(100, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add hover effects
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(THEME_DARK);
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(THEME_COLOR);
            }
        });
        
        return button;
    }
    
    /**
     * Creates and displays a custom themed confirmation dialog with Yes/No buttons.
     */
    private static int showThemedConfirmDialog(Component parent, String message, String title) {
        // Get the parent window
        Window parentWindow = parent != null ? SwingUtilities.getWindowAncestor(parent) : null;
        Frame parentFrame = null;
        if (parentWindow instanceof Frame) {
            parentFrame = (Frame) parentWindow;
        } else if (parentWindow instanceof Dialog) {
            parentFrame = (Frame) ((Dialog) parentWindow).getOwner();
        }
        
        // Create custom dialog
        JDialog dialog = new JDialog(parentFrame, title, true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        // Use array to store result
        final int[] result = {JOptionPane.NO_OPTION};
        
        // Main panel with theme colors
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 25, 20, 25));
        
        // Icon panel
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        iconPanel.setBackground(BACKGROUND_COLOR);
        JLabel iconLabel = new JLabel();
        iconLabel.setIcon(UIManager.getIcon("OptionPane.questionIcon"));
        iconPanel.add(iconLabel);
        
        // Message panel
        JPanel messagePanel = new JPanel(new BorderLayout());
        messagePanel.setBackground(BACKGROUND_COLOR);
        messagePanel.setBorder(new EmptyBorder(0, 15, 0, 0));
        
        // Title label
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(THEME_COLOR);
        titleLabel.setBorder(new EmptyBorder(0, 0, 10, 0));
        
        // Message label
        JLabel messageLabel = new JLabel("<html><div style='width:350px;'>" + 
            message.replace("\n", "<br>") + "</div></html>");
        messageLabel.setFont(MESSAGE_FONT);
        messageLabel.setForeground(TEXT_COLOR);
        
        messagePanel.add(titleLabel, BorderLayout.NORTH);
        messagePanel.add(messageLabel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(new EmptyBorder(15, 0, 0, 0));
        
        JButton yesButton = createThemedButton("Yes");
        yesButton.addActionListener(e -> {
            result[0] = JOptionPane.YES_OPTION;
            dialog.dispose();
        });
        
        JButton noButton = createThemedButton("No");
        noButton.setBackground(new Color(150, 150, 150));
        noButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                noButton.setBackground(new Color(120, 120, 120));
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                noButton.setBackground(new Color(150, 150, 150));
            }
        });
        noButton.addActionListener(e -> {
            result[0] = JOptionPane.NO_OPTION;
            dialog.dispose();
        });
        
        buttonPanel.add(yesButton);
        buttonPanel.add(noButton);
        
        // Add components to main panel
        JPanel contentPanel = new JPanel(new BorderLayout(0, 0));
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.add(iconPanel, BorderLayout.WEST);
        contentPanel.add(messagePanel, BorderLayout.CENTER);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(mainPanel);
        dialog.pack();
        dialog.setLocationRelativeTo(parent);
        dialog.setResizable(false);
        dialog.setVisible(true);
        
        return result[0];
    }
    
    /**
     * Gets the appropriate icon for the message type.
     */
    private static Icon getIconForType(int messageType) {
        // Use system icons but we can customize these later
        switch (messageType) {
            case JOptionPane.ERROR_MESSAGE:
                return UIManager.getIcon("OptionPane.errorIcon");
            case JOptionPane.WARNING_MESSAGE:
                return UIManager.getIcon("OptionPane.warningIcon");
            case JOptionPane.INFORMATION_MESSAGE:
                return UIManager.getIcon("OptionPane.informationIcon");
            default:
                return UIManager.getIcon("OptionPane.informationIcon");
        }
    }
}

