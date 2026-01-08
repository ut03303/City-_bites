package citybites.ui;

import citybites.data.DataManager;
import citybites.model.FoodItem;
import citybites.model.Order;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerDashboard extends JFrame {
    private DefaultTableModel menuTableModel, cartTableModel;
    private JTable menuTable, cartTable;
    private JTextField quantityField;
    private JLabel totalLabel;
    private final Map<FoodItem, Integer> cart;
    private final String customerUsername;
    private final LoginFrame parentFrame;
    
    public CustomerDashboard(LoginFrame parent, String username) {
        this.parentFrame = parent;
        this.customerUsername = username;
        this.cart = new HashMap<>();
        initializeComponents();
        setupLayout();
        loadMenu();
        updateCartDisplay();
    }
    
    private void initializeComponents() {
        setTitle("CITY Bites - Customer Dashboard");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setResizable(true);
        
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                handleLogout();
            }
        });
        
        quantityField = new JTextField(10);
        quantityField.setText("1");
        
        String[] menuColumns = {"Image", "Food Item", "Price"};
        menuTableModel = new DefaultTableModel(menuColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        menuTable = new JTable(menuTableModel);
        menuTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        menuTable.getTableHeader().setReorderingAllowed(false);
        menuTable.setRowHeight(80);
        
        // Set custom renderer for image column
        menuTable.getColumn("Image").setCellRenderer(new ImageRenderer());
        menuTable.getColumn("Image").setPreferredWidth(100);
        
        String[] cartColumns = {"Item", "Quantity", "Price", "Total"};
        cartTableModel = new DefaultTableModel(cartColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        cartTable = new JTable(cartTableModel);
        cartTable.getTableHeader().setReorderingAllowed(false);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Create background panel
        BackgroundPanel backgroundPanel = new BackgroundPanel();
        backgroundPanel.setLayout(new BorderLayout());
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        // Logo on left side
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        logoPanel.setOpaque(false);
        JLabel logoLabel = new JLabel();
        File logoFile = new File("images/logo.png");
        if (logoFile.exists()) {
            try {
                ImageIcon originalIcon = new ImageIcon(logoFile.getAbsolutePath());
                Image scaledImage = originalIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                logoLabel.setIcon(new ImageIcon(scaledImage));
            } catch (Exception e) {
                logoLabel.setText("LOGO");
                logoLabel.setFont(new Font("Arial", Font.BOLD, 18));
                logoLabel.setForeground(Color.WHITE);
            }
        } else {
            logoLabel.setText("LOGO");
            logoLabel.setFont(new Font("Arial", Font.BOLD, 18));
            logoLabel.setForeground(Color.WHITE);
        }
        logoPanel.add(logoLabel);
        
        // Title next to logo
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        titlePanel.setOpaque(false);
        JLabel titleLabel = new JLabel("Welcome, " + customerUsername + "!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setOpaque(false);
        titlePanel.add(titleLabel);
        
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setOpaque(false);
        leftPanel.add(logoPanel, BorderLayout.WEST);
        leftPanel.add(titlePanel, BorderLayout.CENTER);
        topPanel.add(leftPanel, BorderLayout.WEST);
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 13));
        logoutButton.setBackground(new Color(255, 255, 255));
        logoutButton.setForeground(new Color(255, 87, 34));
        logoutButton.setFocusPainted(false);
        logoutButton.setBorderPainted(false);
        logoutButton.setPreferredSize(new Dimension(150, 35));
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.addActionListener(e -> handleLogout());
        topPanel.add(logoutButton, BorderLayout.EAST);
        
        backgroundPanel.add(topPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        centerPanel.setOpaque(false);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Menu Panel
        JPanel menuPanel = new JPanel(new BorderLayout());
        menuPanel.setOpaque(true);
        menuPanel.setBackground(new Color(255, 255, 255, 245));
        menuPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(255, 87, 34, 150), 2),
                "Menu",
                0, 0,
                new Font("Arial", Font.BOLD, 16),
                new Color(255, 87, 34)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        menuTable.setBackground(Color.WHITE);
        menuTable.setFont(new Font("Arial", Font.PLAIN, 13));
        menuTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        menuTable.getTableHeader().setBackground(new Color(255, 87, 34));
        menuTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane menuScroll = new JScrollPane(menuTable);
        menuScroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        menuPanel.add(menuScroll, BorderLayout.CENTER);
        
        quantityField.setFont(new Font("Arial", Font.PLAIN, 13));
        quantityField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        
        JPanel menuControlPanel = new JPanel(new GridBagLayout());
        menuControlPanel.setOpaque(false);
        menuControlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        
        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = 0;
        menuControlPanel.add(quantityLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        menuControlPanel.add(quantityField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton addToCartButton = new JButton("Add to Cart");
        addToCartButton.setFont(new Font("Arial", Font.BOLD, 13));
        addToCartButton.setBackground(new Color(255, 87, 34));
        addToCartButton.setForeground(Color.WHITE);
        addToCartButton.setFocusPainted(false);
        addToCartButton.setBorderPainted(false);
        addToCartButton.setPreferredSize(new Dimension(150, 35));
        addToCartButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addToCartButton.addActionListener(e -> addToCart());
        menuControlPanel.add(addToCartButton, gbc);
        
        menuPanel.add(menuControlPanel, BorderLayout.SOUTH);
        
        // Cart Panel
        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.setOpaque(true);
        cartPanel.setBackground(new Color(255, 255, 255, 245));
        cartPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(255, 87, 34, 150), 2),
                "Shopping Cart",
                0, 0,
                new Font("Arial", Font.BOLD, 16),
                new Color(255, 87, 34)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        cartTable.setBackground(Color.WHITE);
        cartTable.setFont(new Font("Arial", Font.PLAIN, 13));
        cartTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        cartTable.getTableHeader().setBackground(new Color(255, 87, 34));
        cartTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane cartScroll = new JScrollPane(cartTable);
        cartScroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        cartPanel.add(cartScroll, BorderLayout.CENTER);
        
        JPanel cartControlPanel = new JPanel(new GridBagLayout());
        cartControlPanel.setOpaque(false);
        cartControlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        
        totalLabel = new JLabel("Total: $0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalLabel.setForeground(new Color(255, 87, 34));
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        cartControlPanel.add(totalLabel, gbc);
        
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        JButton removeButton = new JButton("Remove");
        removeButton.setFont(new Font("Arial", Font.BOLD, 13));
        removeButton.setBackground(new Color(211, 47, 47));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFocusPainted(false);
        removeButton.setBorderPainted(false);
        removeButton.setPreferredSize(new Dimension(100, 35));
        removeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        removeButton.addActionListener(e -> removeFromCart());
        cartControlPanel.add(removeButton, gbc);
        
        gbc.gridx = 1;
        JButton checkoutButton = new JButton("Checkout");
        checkoutButton.setFont(new Font("Arial", Font.BOLD, 13));
        checkoutButton.setBackground(new Color(46, 125, 50));
        checkoutButton.setForeground(Color.WHITE);
        checkoutButton.setFocusPainted(false);
        checkoutButton.setBorderPainted(false);
        checkoutButton.setPreferredSize(new Dimension(120, 35));
        checkoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        checkoutButton.addActionListener(e -> checkout());
        cartControlPanel.add(checkoutButton, gbc);
        
        cartPanel.add(cartControlPanel, BorderLayout.SOUTH);
        
        centerPanel.add(menuPanel);
        centerPanel.add(cartPanel);
        
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);
        add(backgroundPanel, BorderLayout.CENTER);
    }
    
    // Custom panel for background image/gradient
    private class BackgroundPanel extends JPanel {
        private Image backgroundImage;
        
        public BackgroundPanel() {
            backgroundImage = null;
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
                g2d.drawImage(backgroundImage, 0, 0, width, height, this);
                g2d.setColor(new Color(0, 0, 0, 80));
                g2d.fillRect(0, 0, width, height);
            } else {
                // Gradient background
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(255, 152, 0, 180),
                    0, height, new Color(255, 248, 240, 250)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, width, height);
                
                // Decorative elements
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(255, 87, 34, 25));
                g2d.fillOval(-100, -100, 300, 300);
                g2d.fillOval(width - 200, height - 200, 350, 350);
            }
            
            g2d.dispose();
        }
    }
    
    /**
     * Loads all available food items from DataManager and displays them in the menu table.
     * Loads and scales images to 80x80 pixels for display. Shows empty icon if image not found.
     */
    private void loadMenu() {
        menuTableModel.setRowCount(0);
        List<FoodItem> items = DataManager.getFoodItems();
        for (FoodItem item : items) {
            ImageIcon icon = null;
            if (item.getImagePath() != null && !item.getImagePath().isEmpty()) {
                File imageFile = new File(item.getImagePath());
                if (imageFile.exists()) {
                    ImageIcon originalIcon = new ImageIcon(item.getImagePath());
                    Image image = originalIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                    icon = new ImageIcon(image);
                }
            }
            menuTableModel.addRow(new Object[]{
                icon != null ? icon : new ImageIcon(), // Use empty icon if no image
                item.getName(), 
                String.format("$%.2f", item.getPrice())
            });
        }
    }
    
    // Custom renderer for image column
    private class ImageRenderer extends JLabel implements TableCellRenderer {
        public ImageRenderer() {
            setOpaque(true);
            setHorizontalAlignment(JLabel.CENTER);
            setVerticalAlignment(JLabel.CENTER);
        }
        
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            if (value instanceof ImageIcon) {
                ImageIcon icon = (ImageIcon) value;
                if (icon.getIconWidth() > 0) {
                    setIcon(icon);
                    setText("");
                } else {
                    setIcon(null);
                    setText("No image");
                }
            } else {
                setIcon(null);
                setText("No image");
            }
            
            if (isSelected) {
                setBackground(table.getSelectionBackground());
                setForeground(table.getSelectionForeground());
            } else {
                setBackground(table.getBackground());
                setForeground(table.getForeground());
            }
            
            return this;
        }
    }
    
    /**
     * Updates the shopping cart display table and total amount.
     * Clears table, recalculates totals for all items, displays items with quantities and prices,
     * updates total label, and refreshes the cart table UI.
     */
    private void updateCartDisplay() {
        cartTableModel.setRowCount(0);
        double total = 0.0;
        
        for (Map.Entry<FoodItem, Integer> entry : cart.entrySet()) {
            FoodItem item = entry.getKey();
            int quantity = entry.getValue();
            double itemTotal = item.getPrice() * quantity;
            total += itemTotal;
            
            cartTableModel.addRow(new Object[]{
                item.getName(),
                quantity,
                String.format("$%.2f", item.getPrice()),
                String.format("$%.2f", itemTotal)
            });
        }
        
        totalLabel.setText("Total: $" + String.format("%.2f", total));
        cartTableModel.fireTableDataChanged();
        cartTable.revalidate();
        cartTable.repaint();
    }
    
    /**
     * Adds selected food item to the shopping cart with specified quantity.
     * Validates selection and quantity input, adds item to cart HashMap,
     * updates cart display, and shows success message.
     */
    private void addToCart() {
        int selectedRow = menuTable.getSelectedRow();
        if (selectedRow == -1) {
            ThemedDialog.showWarning(this, "Please select a food item from the menu.", 
                "No Item Selected");
            return;
        }
        
        String quantityStr = quantityField.getText().trim();
        if (quantityStr.isEmpty()) {
            ThemedDialog.showWarning(this, "Please enter a quantity.", 
                "Missing Quantity");
            return;
        }
        
        try {
            int quantity = Integer.parseInt(quantityStr);
            if (quantity <= 0) {
                ThemedDialog.showWarning(this, "Quantity must be greater than 0.", 
                    "Invalid Quantity");
                return;
            }
            
            FoodItem selectedItem = DataManager.getFoodItem(selectedRow);
            cart.put(selectedItem, cart.getOrDefault(selectedItem, 0) + quantity);
            updateCartDisplay();
            quantityField.setText("1");
            ThemedDialog.showInfo(this, 
                quantity + "x " + selectedItem.getName() + " added to cart!", 
                "Item Added");
        } catch (NumberFormatException e) {
            ThemedDialog.showError(this, "Invalid quantity format.", 
                "Invalid Input");
        }
    }
    
    /**
     * Removes selected item from the shopping cart.
     * Validates selection, finds item by name in cart HashMap,
     * removes it, updates cart display, and shows success message.
     */
    private void removeFromCart() {
        int selectedRow = cartTable.getSelectedRow();
        if (selectedRow == -1) {
            ThemedDialog.showWarning(this, "Please select an item from the cart to remove.", 
                "No Item Selected");
            return;
        }
        
        String itemName = (String) cartTableModel.getValueAt(selectedRow, 0);
        FoodItem itemToRemove = null;
        for (FoodItem item : cart.keySet()) {
            if (item.getName().equals(itemName)) {
                itemToRemove = item;
                break;
            }
        }
        
        if (itemToRemove != null) {
            cart.remove(itemToRemove);
            updateCartDisplay();
            cartTable.clearSelection();
            cartTable.revalidate();
            cartTable.repaint();
            ThemedDialog.showInfo(this, "Item removed from cart.", 
                "Item Removed");
        } else {
            ThemedDialog.showError(this, "Could not find item to remove.", 
                "Item Not Found");
        }
    }
    
    /**
     * Processes the checkout and creates an order.
     * Calculates total, shows order summary for confirmation,
     * creates Order object with all cart items, saves to DataManager,
     * clears the cart, and shows confirmation message.
     */
    private void checkout() {
        if (cart.isEmpty()) {
            ThemedDialog.showWarning(this, "Your cart is empty. Please add items to cart.", 
                "Empty Cart");
            return;
        }
        
        double total = 0.0;
        for (Map.Entry<FoodItem, Integer> entry : cart.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        
        StringBuilder summary = new StringBuilder("Order Summary:\n\n");
        for (Map.Entry<FoodItem, Integer> entry : cart.entrySet()) {
            summary.append(entry.getValue()).append("x ").append(entry.getKey().getName())
                .append(" - $").append(String.format("%.2f", entry.getKey().getPrice() * entry.getValue())).append("\n");
        }
        summary.append("\nTotal: $").append(String.format("%.2f", total));
        
        int confirm = ThemedDialog.showConfirm(this, 
            summary.toString() + "\n\nConfirm this order?", 
            "Confirm Order");
        
        if (confirm == JOptionPane.YES_OPTION) {
            Order order = new Order(customerUsername);
            for (Map.Entry<FoodItem, Integer> entry : cart.entrySet()) {
                order.addItem(entry.getKey(), entry.getValue());
            }
            DataManager.addOrder(order);
            cart.clear();
            updateCartDisplay();
            ThemedDialog.showInfo(this, 
                "Order placed successfully! Thank you for your order.", 
                "Order Confirmed");
        }
    }
    
    /**
     * Handles user logout.
     * Shows confirmation dialog, closes dashboard, and returns to homepage or login screen.
     */
    private void handleLogout() {
        int confirm = ThemedDialog.showConfirm(this, 
            "Are you sure you want to logout?", 
            "Logout");
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            if (parentFrame != null) {
                parentFrame.setVisible(true);
            } else {
                // If no parent frame, return to homepage
                new LoginFrame().setVisible(true);
            }
        }
    }
}

