package citybites.ui;

import citybites.data.DataManager;
import citybites.model.FoodItem;
import citybites.model.Order;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class AdminDashboard extends JFrame {
    private DefaultTableModel foodTableModel, orderTableModel;
    private JTable foodTable, orderTable;
    private JTextField nameField, priceField;
    private JLabel imagePreviewLabel;
    private JButton selectImageButton;
    private String selectedImagePath;
    private JScrollPane orderScroll;
    private final LoginFrame parentFrame;
    
    public AdminDashboard(LoginFrame parent) {
        this.parentFrame = parent;
        initializeComponents();
        setupLayout();
        loadFoodItems();
        loadOrders();
    }
    
    private void initializeComponents() {
        setTitle("CITY Bites - Admin Dashboard");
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
        
        nameField = new JTextField(15);
        priceField = new JTextField(15);
        selectedImagePath = null;
        
        imagePreviewLabel = new JLabel("No image selected");
        imagePreviewLabel.setHorizontalAlignment(JLabel.CENTER);
        imagePreviewLabel.setVerticalAlignment(JLabel.CENTER);
        imagePreviewLabel.setPreferredSize(new Dimension(100, 100));
        imagePreviewLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        imagePreviewLabel.setOpaque(true);
        imagePreviewLabel.setBackground(Color.WHITE);
        
        selectImageButton = new JButton("Select Image");
        selectImageButton.addActionListener(e -> selectImage());
        
        String[] foodColumns = {"Image", "Name", "Price"};
        foodTableModel = new DefaultTableModel(foodColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        foodTable = new JTable(foodTableModel);
        foodTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        foodTable.getTableHeader().setReorderingAllowed(false);
        foodTable.setRowHeight(80);
        
        // Set custom renderer for image column
        foodTable.getColumn("Image").setCellRenderer(new ImageRenderer());
        foodTable.getColumn("Image").setPreferredWidth(100);
        
        // Add selection listener to populate fields
        foodTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = foodTable.getSelectedRow();
                if (selectedRow >= 0) {
                    FoodItem item = DataManager.getFoodItem(selectedRow);
                    if (item != null) {
                        nameField.setText(item.getName());
                        priceField.setText(String.format("%.2f", item.getPrice()));
                        
                        // Load image if exists
                        if (item.getImagePath() != null && !item.getImagePath().isEmpty()) {
                            File imageFile = new File(item.getImagePath());
                            if (imageFile.exists()) {
                                ImageIcon icon = new ImageIcon(item.getImagePath());
                                Image image = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                                imagePreviewLabel.setIcon(new ImageIcon(image));
                                imagePreviewLabel.setText("");
                                selectedImagePath = item.getImagePath();
                            } else {
                                imagePreviewLabel.setIcon(null);
                                imagePreviewLabel.setText("Image not found");
                                selectedImagePath = null;
                            }
                        } else {
                            imagePreviewLabel.setIcon(null);
                            imagePreviewLabel.setText("No image selected");
                            selectedImagePath = null;
                        }
                    }
                }
            }
        });
        
        String[] orderColumns = {"Customer", "Items", "Quantity", "Total"};
        orderTableModel = new DefaultTableModel(orderColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        orderTable = new JTable(orderTableModel);
        orderTable.getTableHeader().setReorderingAllowed(false);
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
        JLabel titleLabel = new JLabel("ADMIN DASHBOARD");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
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
        
        // Food Management Panel
        JPanel foodPanel = new JPanel(new BorderLayout());
        foodPanel.setOpaque(true);
        foodPanel.setBackground(new Color(255, 255, 255, 245));
        foodPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(255, 87, 34, 150), 2),
                "Food Items Management",
                0, 0,
                new Font("Arial", Font.BOLD, 16),
                new Color(255, 87, 34)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        foodTable.setBackground(Color.WHITE);
        foodTable.setFont(new Font("Arial", Font.PLAIN, 13));
        foodTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        foodTable.getTableHeader().setBackground(new Color(255, 87, 34));
        foodTable.getTableHeader().setForeground(Color.WHITE);
        
        nameField.setFont(new Font("Arial", Font.PLAIN, 13));
        nameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        
        priceField.setFont(new Font("Arial", Font.PLAIN, 13));
        priceField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        
        imagePreviewLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        imagePreviewLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        
        selectImageButton.setFont(new Font("Arial", Font.PLAIN, 12));
        selectImageButton.setBackground(new Color(100, 100, 100));
        selectImageButton.setForeground(Color.WHITE);
        selectImageButton.setFocusPainted(false);
        selectImageButton.setBorderPainted(false);
        selectImageButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JScrollPane foodScroll = new JScrollPane(foodTable);
        foodScroll.setPreferredSize(new Dimension(0, 300));
        foodScroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        foodPanel.add(foodScroll, BorderLayout.CENTER);
        
        JPanel foodControlPanel = new JPanel(new GridBagLayout());
        foodControlPanel.setOpaque(false);
        foodControlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = 0;
        foodControlPanel.add(nameLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        foodControlPanel.add(nameField, gbc);
        
        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        foodControlPanel.add(priceLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        foodControlPanel.add(priceField, gbc);
        
        JLabel imageLabel = new JLabel("Image:");
        imageLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        foodControlPanel.add(imageLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setOpaque(false);
        imagePanel.add(imagePreviewLabel, BorderLayout.CENTER);
        imagePanel.add(selectImageButton, BorderLayout.SOUTH);
        foodControlPanel.add(imagePanel, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.weightx = 0;
        JPanel foodButtonPanel = new JPanel(new FlowLayout());
        foodButtonPanel.setOpaque(false);
        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        addButton.setFont(new Font("Arial", Font.BOLD, 12));
        addButton.setBackground(new Color(255, 87, 34));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setBorderPainted(false);
        addButton.setPreferredSize(new Dimension(90, 32));
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        updateButton.setFont(new Font("Arial", Font.BOLD, 12));
        updateButton.setBackground(new Color(255, 152, 0));
        updateButton.setForeground(Color.WHITE);
        updateButton.setFocusPainted(false);
        updateButton.setBorderPainted(false);
        updateButton.setPreferredSize(new Dimension(90, 32));
        updateButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteButton.setFont(new Font("Arial", Font.BOLD, 12));
        deleteButton.setBackground(new Color(211, 47, 47));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.setBorderPainted(false);
        deleteButton.setPreferredSize(new Dimension(90, 32));
        deleteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.addActionListener(e -> addFoodItem());
        updateButton.addActionListener(e -> updateFoodItem());
        deleteButton.addActionListener(e -> deleteFoodItem());
        foodButtonPanel.add(addButton);
        foodButtonPanel.add(updateButton);
        foodButtonPanel.add(deleteButton);
        foodControlPanel.add(foodButtonPanel, gbc);
        
        foodPanel.add(foodControlPanel, BorderLayout.SOUTH);
        
        // Orders Panel
        JPanel orderPanel = new JPanel(new BorderLayout());
        orderPanel.setOpaque(true);
        orderPanel.setBackground(new Color(255, 255, 255, 245));
        orderPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(255, 87, 34, 150), 2),
                "Customer Orders",
                0, 0,
                new Font("Arial", Font.BOLD, 16),
                new Color(255, 87, 34)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        orderTable.setBackground(Color.WHITE);
        orderTable.setFont(new Font("Arial", Font.PLAIN, 13));
        orderTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        orderTable.getTableHeader().setBackground(new Color(255, 87, 34));
        orderTable.getTableHeader().setForeground(Color.WHITE);
        
        orderScroll = new JScrollPane(orderTable);
        orderScroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        orderPanel.add(orderScroll, BorderLayout.CENTER);
        
        JButton refreshButton = new JButton("Refresh Orders");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 13));
        refreshButton.setBackground(new Color(255, 87, 34));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.setBorderPainted(false);
        refreshButton.setPreferredSize(new Dimension(160, 35));
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.setEnabled(true);
        refreshButton.addActionListener(e -> refreshOrders());
        JPanel orderButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        orderButtonPanel.setOpaque(false);
        orderButtonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        orderButtonPanel.add(refreshButton);
        orderPanel.add(orderButtonPanel, BorderLayout.SOUTH);
        
        centerPanel.add(foodPanel);
        centerPanel.add(orderPanel);
        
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
     * Loads all food items from DataManager and displays them in the food items table.
     * Loads and scales images to 80x80 pixels for display. Shows empty icon if image not found.
     */
    private void loadFoodItems() {
        foodTableModel.setRowCount(0);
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
            foodTableModel.addRow(new Object[]{
                icon != null ? icon : new ImageIcon(), // Use empty icon if no image
                item.getName(), 
                String.format("$%.2f", item.getPrice())
            });
        }
    }
    
    /**
     * Opens file chooser to select an image file for food items.
     * Automatically copies selected image to 'images' folder in project root,
     * creates folder if it doesn't exist, handles duplicate filenames with timestamp,
     * updates preview label, and stores relative path for use in FoodItem.
     */
    private void selectImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
            @Override
            public boolean accept(File f) {
                if (f.isDirectory()) {
                    return true;
                }
                String name = f.getName().toLowerCase();
                return name.endsWith(".jpg") || name.endsWith(".jpeg") || 
                       name.endsWith(".png") || name.endsWith(".gif") || 
                       name.endsWith(".bmp");
            }
            
            @Override
            public String getDescription() {
                return "Image Files (*.jpg, *.jpeg, *.png, *.gif, *.bmp)";
            }
        });
        
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            
            try {
                // Create images directory if it doesn't exist
                File imagesDir = new File("images");
                if (!imagesDir.exists()) {
                    imagesDir.mkdirs();
                }
                
                // Copy the selected image to the images folder
                String fileName = selectedFile.getName();
                File destinationFile = new File(imagesDir, fileName);
                
                // If file already exists, add a timestamp to make it unique
                if (destinationFile.exists()) {
                    String nameWithoutExt = fileName.substring(0, fileName.lastIndexOf('.'));
                    String extension = fileName.substring(fileName.lastIndexOf('.'));
                    destinationFile = new File(imagesDir, nameWithoutExt + "_" + System.currentTimeMillis() + extension);
                }
                
                // Copy the file
                java.nio.file.Files.copy(
                    selectedFile.toPath(),
                    destinationFile.toPath(),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
                );
                
                // Store the relative path
                selectedImagePath = "images/" + destinationFile.getName();
                
                // Update preview
                ImageIcon icon = new ImageIcon(selectedImagePath);
                Image image = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                imagePreviewLabel.setIcon(new ImageIcon(image));
                imagePreviewLabel.setText("");
                
            } catch (IOException e) {
                ThemedDialog.showError(this, 
                    "Error copying image: " + e.getMessage(), 
                    "Image Error");
                selectedImagePath = selectedFile.getAbsolutePath(); // Fallback to original path
            }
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
     * Loads all customer orders from DataManager and displays them in the orders table.
     * Formats order items and quantities as comma-separated strings,
     * displays customer username, items, quantities, and total amount for each order.
     */
    private void loadOrders() {
        orderTableModel.setRowCount(0);
        List<Order> orders = DataManager.getOrders();
        for (Order order : orders) {
            StringBuilder itemsStr = new StringBuilder();
            StringBuilder quantitiesStr = new StringBuilder();
            for (Order.OrderItem item : order.getItems()) {
                if (itemsStr.length() > 0) {
                    itemsStr.append(", ");
                    quantitiesStr.append(", ");
                }
                itemsStr.append(item.getFoodItem().getName());
                quantitiesStr.append(item.getQuantity());
            }
            orderTableModel.addRow(new Object[]{
                order.getCustomerUsername(),
                itemsStr.toString(),
                quantitiesStr.toString(),
                String.format("$%.2f", order.getTotalAmount())
            });
        }
        // Fire table data changed to ensure UI updates
        orderTableModel.fireTableDataChanged();
    }
    
    /**
     * Clears all customer orders from the system.
     * Shows confirmation dialog before deletion, clears orders from DataManager,
     * refreshes the orders table display, and shows success message.
     * This action permanently deletes all orders and cannot be undone.
     */
    private void refreshOrders() {
        try {
            int currentOrderCount = orderTableModel.getRowCount();
            
            if (currentOrderCount == 0) {
                ThemedDialog.showInfo(this, 
                    "No orders to clear.", 
                    "No Orders");
                return;
            }
            
            // Ask for confirmation before clearing orders
            int confirm = ThemedDialog.showConfirm(this, 
                "Are you sure you want to clear all " + currentOrderCount + " order(s)?\n" +
                "This action cannot be undone.", 
                "Clear All Orders");
            
            if (confirm == JOptionPane.YES_OPTION) {
                // Clear all orders from DataManager
                DataManager.clearAllOrders();
                
                // Clear selection
                orderTable.clearSelection();
                
                // Reload orders (which will now be empty)
                loadOrders();
                
                // Force UI update
                orderTable.revalidate();
                orderTable.repaint();
                if (orderScroll != null) {
                    orderScroll.revalidate();
                    orderScroll.repaint();
                }
                
                // Show confirmation message
                ThemedDialog.showInfo(this, 
                    "All orders have been cleared successfully!", 
                    "Orders Cleared");
            }
        } catch (HeadlessException e) {
            ThemedDialog.showError(this, 
                "Error clearing orders: " + e.getMessage(), 
                "Error");
        }
    }
    
    /**
     * Adds a new food item to the menu.
     * Validates name and price input, creates FoodItem with optional image path,
     * adds to DataManager, refreshes food table, clears input fields, and shows success message.
     */
    private void addFoodItem() {
        String name = nameField.getText().trim();
        String priceStr = priceField.getText().trim();
        
        if (name.isEmpty() || priceStr.isEmpty()) {
            ThemedDialog.showWarning(this, "Please enter both name and price.", 
                "Missing Information");
            return;
        }
        
        try {
            double price = Double.parseDouble(priceStr);
            if (price <= 0) {
                ThemedDialog.showWarning(this, "Price must be greater than 0.", 
                    "Invalid Price");
                return;
            }
            FoodItem newItem = new FoodItem(name, price, selectedImagePath);
            DataManager.addFoodItem(newItem);
            loadFoodItems();
            nameField.setText("");
            priceField.setText("");
            selectedImagePath = null;
            imagePreviewLabel.setIcon(null);
            imagePreviewLabel.setText("No image selected");
            ThemedDialog.showInfo(this, "Food item added successfully.", 
                "Item Added");
        } catch (NumberFormatException e) {
            ThemedDialog.showError(this, "Invalid price format.", 
                "Invalid Format");
        }
    }
    
    /**
     * Updates an existing food item in the menu.
     * Validates selection and input fields, preserves existing image if no new one selected,
     * updates FoodItem in DataManager, refreshes table, clears fields, and shows success message.
     */
    private void updateFoodItem() {
        int selectedRow = foodTable.getSelectedRow();
        if (selectedRow == -1) {
            ThemedDialog.showWarning(this, "Please select a food item to update.", 
                "No Item Selected");
            return;
        }
        
        String name = nameField.getText().trim();
        String priceStr = priceField.getText().trim();
        
        if (name.isEmpty() || priceStr.isEmpty()) {
            ThemedDialog.showWarning(this, "Please enter both name and price.", 
                "Missing Information");
            return;
        }
        
        try {
            double price = Double.parseDouble(priceStr);
            if (price <= 0) {
                ThemedDialog.showWarning(this, "Price must be greater than 0.", 
                    "Invalid Price");
                return;
            }
            // Use existing image path if no new image is selected
            String imagePath = selectedImagePath;
            if (imagePath == null) {
                FoodItem existingItem = DataManager.getFoodItem(selectedRow);
                if (existingItem != null) {
                    imagePath = existingItem.getImagePath();
                }
            }
            DataManager.updateFoodItem(selectedRow, new FoodItem(name, price, imagePath));
            loadFoodItems();
            nameField.setText("");
            priceField.setText("");
            selectedImagePath = null;
            imagePreviewLabel.setIcon(null);
            imagePreviewLabel.setText("No image selected");
            ThemedDialog.showInfo(this, "Food item updated successfully.", 
                "Item Updated");
        } catch (NumberFormatException e) {
            ThemedDialog.showError(this, "Invalid price format.", 
                "Invalid Format");
        }
    }
    
    /**
     * Deletes a selected food item from the menu.
     * Validates selection, shows confirmation dialog, removes item from DataManager,
     * refreshes table, clears input fields, and shows success message.
     */
    private void deleteFoodItem() {
        int selectedRow = foodTable.getSelectedRow();
        if (selectedRow == -1) {
            ThemedDialog.showWarning(this, "Please select a food item to delete.", 
                "No Item Selected");
            return;
        }
        
        int confirm = ThemedDialog.showConfirm(this, 
            "Are you sure you want to delete this food item?", 
            "Confirm Delete");
        if (confirm == JOptionPane.YES_OPTION) {
            DataManager.removeFoodItem(selectedRow);
            loadFoodItems();
            nameField.setText("");
            priceField.setText("");
            selectedImagePath = null;
            imagePreviewLabel.setIcon(null);
            imagePreviewLabel.setText("No image selected");
            ThemedDialog.showInfo(this, "Food item deleted successfully.", 
                "Item Deleted");
        }
    }
    
    private void handleLogout() {
        int confirm = ThemedDialog.showConfirm(this, 
            "Are you sure you want to logout?", 
            "Logout");
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            parentFrame.setVisible(true);
        }
    }
}

