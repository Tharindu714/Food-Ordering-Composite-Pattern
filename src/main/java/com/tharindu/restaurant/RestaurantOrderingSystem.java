package com.tharindu.restaurant;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

// Composite pattern interfaces and classes
interface MenuComponent {
    double getPrice();
    boolean isComposite();
    List<MenuComponent> getChildren();
}

class MenuItem implements MenuComponent {
    private final String name;
    private final double price;
    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() { return price; }
    public boolean isComposite() { return false; }
    public List<MenuComponent> getChildren() { return null; }
    @Override
    public String toString() { return name + " (Rs." + price + ")"; }
}

class Menu implements MenuComponent {
    private final String name;
    private final List<MenuComponent> children = new ArrayList<>();
    public Menu(String name) { this.name = name; }
    public void add(MenuComponent component) { children.add(component); }
    public double getPrice() {
        return children.stream().mapToDouble(MenuComponent::getPrice).sum();
    }
    public boolean isComposite() { return true; }
    public List<MenuComponent> getChildren() { return children; }
    @Override
    public String toString() { return name + " (Menu)"; }
}

// GUI
public class RestaurantOrderingSystem extends JFrame {
    private JTree menuTree;
    private DefaultListModel<MenuComponent> orderModel;
    private JList<MenuComponent> orderList;
    private JLabel totalLabel;

    public RestaurantOrderingSystem() {
        setTitle("🍴 Fresh Dine Ordering System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        Color cream = new Color(255, 253, 208);
        Color forest = new Color(34, 83, 64);
        getContentPane().setBackground(cream);

        Menu allMenu = createMenuStructure();
        DefaultMutableTreeNode root = createTreeNodes(allMenu);
        menuTree = new JTree(new DefaultTreeModel(root));
        menuTree.setFont(menuTree.getFont().deriveFont(16f));
        JScrollPane treeScroll = new JScrollPane(menuTree);
        treeScroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(forest, 2),
                "📋 Menu",
                TitledBorder.LEADING, TitledBorder.TOP,
                menuTree.getFont().deriveFont(18f),
                forest
        ));
        treeScroll.getViewport().setBackground(cream);

        orderModel = new DefaultListModel<>();
        orderList = new JList<>(orderModel);
        orderList.setFont(orderList.getFont().deriveFont(16f));
        JScrollPane orderScroll = new JScrollPane(orderList);
        orderScroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(forest, 2),
                "🛒 Your Order",
                TitledBorder.LEADING, TitledBorder.TOP,
                orderList.getFont().deriveFont(18f),
                forest
        ));
        orderScroll.getViewport().setBackground(cream);

        JButton addBtn = new JButton("➕ Add 🍕/🍔/🍹");
        addBtn.setFont(addBtn.getFont().deriveFont(16f));
        addBtn.setBackground(forest);
        addBtn.setForeground(cream);
        addBtn.addActionListener(this::onAdd);

        JButton removeBtn = new JButton("❌ Remove 🗑️");
        removeBtn.setFont(removeBtn.getFont().deriveFont(16f));
        removeBtn.setBackground(forest);
        removeBtn.setForeground(cream);
        removeBtn.addActionListener(this::onRemove);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(cream);
        btnPanel.add(addBtn);
        btnPanel.add(removeBtn);

        totalLabel = new JLabel("Total: Rs.0.00  💰");
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        totalLabel.setForeground(forest);

        JPanel rightPanel = new JPanel(new BorderLayout(10,10));
        rightPanel.setBackground(cream);
        rightPanel.add(orderScroll, BorderLayout.CENTER);
        rightPanel.add(btnPanel, BorderLayout.NORTH);
        rightPanel.add(totalLabel, BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, treeScroll, rightPanel);
        split.setDividerLocation(300);
        split.setBackground(cream);
        getContentPane().add(split, BorderLayout.CENTER);
    }

    private Menu createMenuStructure() {
        Menu lunch = new Menu("Lunch Menu");
        lunch.add(new MenuItem("Pizza", 1500.00));
        lunch.add(new MenuItem("Burger", 600.00));

        Menu dessert = new Menu("Dessert Menu");
        dessert.add(new MenuItem("Ice Cream", 250.00));
        dessert.add(new MenuItem("Cake", 365.50));

        Menu drinks = new Menu("Drinks Menu");
        drinks.add(new MenuItem("Soda", 210.00));
        drinks.add(new MenuItem("Juice", 250.00));

        Menu all = new Menu("All Menus");
        all.add(lunch);
        all.add(dessert);
        all.add(drinks);
        return all;
    }

    private DefaultMutableTreeNode createTreeNodes(MenuComponent component) {
        DefaultMutableTreeNode node = new DefaultMutableTreeNode(component);
        if (component.isComposite()) {
            for (MenuComponent child : component.getChildren()) {
                node.add(createTreeNodes(child));
            }
        }
        return node;
    }

    private void onAdd(ActionEvent e) {
        var sel = menuTree.getSelectionPath();
        if (sel == null) return;
        DefaultMutableTreeNode node = (DefaultMutableTreeNode) sel.getLastPathComponent();
        MenuComponent mc = (MenuComponent) node.getUserObject();
        orderModel.addElement(mc);
        updateTotal();
    }

    private void onRemove(ActionEvent e) {
        int idx = orderList.getSelectedIndex();
        if (idx >= 0) orderModel.remove(idx);
        updateTotal();
    }

    private void updateTotal() {
        double sum = 0;
        for (int i = 0; i < orderModel.size(); i++) {
            sum += orderModel.get(i).getPrice();
        }
        totalLabel.setText(String.format("Total: Rs.%.2f  💰", sum));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            var frame = new RestaurantOrderingSystem();
            frame.setVisible(true);
        });
    }
}
