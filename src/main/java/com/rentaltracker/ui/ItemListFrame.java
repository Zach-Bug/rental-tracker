package com.rentaltracker.ui;

import com.rentaltracker.model.RentalItem;
import com.rentaltracker.model.RentalItem.ItemType;
import com.rentaltracker.model.RentalItem.Status;
import com.rentaltracker.repository.InMemoryItemRepository;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Prototype screen for rental item listings (US-02, US-03).
 * Shows all items with status, lets staff filter/search, add items and change status.
 */
public class ItemListFrame extends JFrame {

    private static final String ALL = "All";

    private final InMemoryItemRepository repo;

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[] {"ID", "Type", "Description", "Size", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);

    private final JComboBox<Object> typeFilter =
            new JComboBox<>(new Object[] {ALL, ItemType.KAYAK, ItemType.MOUNTAIN_BIKE});
    private final JComboBox<Object> statusFilter =
            new JComboBox<>(new Object[] {ALL, Status.AVAILABLE, Status.RENTED, Status.UNAVAILABLE});
    private final JTextField searchField = new JTextField(14);

    private final JTextField idField = new JTextField(7);
    private final JComboBox<ItemType> typeBox = new JComboBox<>(ItemType.values());
    private final JTextField descField = new JTextField(16);
    private final JTextField sizeField = new JTextField(5);

    private final JComboBox<Status> statusBox = new JComboBox<>(Status.values());

    private final JLabel message = new JLabel(" ");

    public ItemListFrame(InMemoryItemRepository repo) {
        super("Rental Tracker - Item Listings (Iteration 2 prototype)");
        this.repo = repo;
        buildLayout();
        refresh();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(760, 520);
        setLocationRelativeTo(null);
    }

    private void buildLayout() {
        // Top: filters and search
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Type:"));
        top.add(typeFilter);
        top.add(new JLabel("Status:"));
        top.add(statusFilter);
        top.add(new JLabel("Search ID/description:"));
        top.add(searchField);
        typeFilter.addActionListener(e -> refresh());
        statusFilter.addActionListener(e -> refresh());
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                refresh();
            }
        });

        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(24);

        // Bottom: add-item form, status change, message line
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addPanel.setBorder(BorderFactory.createTitledBorder("Add rental item"));
        addPanel.add(new JLabel("ID:"));
        addPanel.add(idField);
        addPanel.add(new JLabel("Type:"));
        addPanel.add(typeBox);
        addPanel.add(new JLabel("Description:"));
        addPanel.add(descField);
        addPanel.add(new JLabel("Size:"));
        addPanel.add(sizeField);
        JButton addButton = new JButton("Add item");
        addButton.addActionListener(e -> onAdd());
        addPanel.add(addButton);

        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setBorder(BorderFactory.createTitledBorder("Change status of selected item"));
        statusPanel.add(statusBox);
        JButton statusButton = new JButton("Update status");
        statusButton.addActionListener(e -> onUpdateStatus());
        statusPanel.add(statusButton);

        JPanel messagePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        messagePanel.add(message);

        JPanel bottom = new JPanel();
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
        bottom.add(addPanel);
        bottom.add(statusPanel);
        bottom.add(messagePanel);

        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    /** Reloads the table from the repository, applying the current filters. */
    private void refresh() {
        tableModel.setRowCount(0);
        Object type = typeFilter.getSelectedItem();
        Object status = statusFilter.getSelectedItem();
        String query = searchField.getText().trim().toLowerCase();

        for (RentalItem item : repo.findAll()) {
            if (!ALL.equals(type) && type != item.getType()) {
                continue;
            }
            if (!ALL.equals(status) && status != item.getStatus()) {
                continue;
            }
            if (!query.isEmpty() && !matches(item, query)) {
                continue;
            }
            tableModel.addRow(new Object[] {
                    item.getId(), item.getType(), item.getDescription(),
                    item.getSize(), item.getStatus()});
        }
    }

    private boolean matches(RentalItem item, String query) {
        boolean idMatch = item.getId().toLowerCase().contains(query);
        boolean descMatch = item.getDescription() != null
                && item.getDescription().toLowerCase().contains(query);
        return idMatch || descMatch;
    }

    private void onAdd() {
        String id = idField.getText().trim();
        if (id.isEmpty()) {
            message.setText("Item ID is required.");
            return;
        }
        RentalItem item = new RentalItem(id, (ItemType) typeBox.getSelectedItem(),
                descField.getText().trim(), sizeField.getText().trim());
        if (!repo.add(item)) {
            message.setText("An item with ID " + id + " already exists. Choose a different ID.");
            return;
        }
        idField.setText("");
        descField.setText("");
        sizeField.setText("");
        refresh();
        message.setText("Added " + item + ".");
    }

    private void onUpdateStatus() {
        int row = table.getSelectedRow();
        if (row < 0) {
            message.setText("Select an item in the table first.");
            return;
        }
        String id = (String) tableModel.getValueAt(row, 0);
        RentalItem item = repo.findById(id);
        item.setStatus((Status) statusBox.getSelectedItem());
        refresh();
        message.setText("Updated " + item + ".");
    }
}
