package com.gym.ui;

import com.gym.dao.PlanDao;
import com.gym.dao.impl.PlanDaoImpl;
import com.gym.model.MembershipPlan;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.util.List;

public class PlansPanel extends JPanel {
    private final PlanDao planDao = new PlanDaoImpl();
    private final PlansTableModel tableModel = new PlansTableModel();
    private final JTable table = new JTable(tableModel);
    private final JTextField tfSearch = new JTextField();
    private final JTextField tfName = new JTextField();
    private final JSpinner spDuration = new JSpinner(new SpinnerNumberModel(1,1,60,1));
    private final JSpinner spPrice = new JSpinner(new SpinnerNumberModel(0.0,0.0,1000000.0,100.0));
    private final JTextArea taDesc = new JTextArea(3, 20);

    public PlansPanel() {
        setLayout(new BorderLayout(10, 10));
        JPanel top = new JPanel(new BorderLayout(5,5));
        top.add(new JLabel("Search:"), BorderLayout.WEST);
        top.add(tfSearch, BorderLayout.CENTER);
        JButton btnSearch = new JButton("Go");
        top.add(btnSearch, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Plan Details"));
        form.add(new JLabel("Name"));
        form.add(tfName);
        form.add(new JLabel("Duration (months)"));
        form.add(spDuration);
        form.add(new JLabel("Price"));
        form.add(spPrice);
        form.add(new JLabel("Description"));
        form.add(new JScrollPane(taDesc));

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        actions.add(btnAdd);
        actions.add(btnUpdate);
        actions.add(btnDelete);

        JPanel south = new JPanel(new BorderLayout());
        south.add(form, BorderLayout.CENTER);
        south.add(actions, BorderLayout.SOUTH);
        add(south, BorderLayout.SOUTH);

        btnSearch.addActionListener(e -> reload());
        btnAdd.addActionListener(e -> onAdd());
        btnUpdate.addActionListener(e -> onUpdate());
        btnDelete.addActionListener(e -> onDelete());
        table.getSelectionModel().addListSelectionListener(e -> onSelect());

        reload();
    }

    private void reload() {
        tableModel.setData(planDao.findAll(tfSearch.getText()));
    }

    private void onAdd() {
        try {
            MembershipPlan p = readForm(null);
            planDao.create(p);
            reload();
            clearForm();
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void onUpdate() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row to update"); return; }
        MembershipPlan selected = tableModel.getAt(row);
        try {
            MembershipPlan p = readForm(selected.getId());
            planDao.update(p);
            reload();
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void onDelete() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row to delete"); return; }
        MembershipPlan selected = tableModel.getAt(row);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete plan #" + selected.getId() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                planDao.delete(selected.getId());
                reload();
                clearForm();
            } catch (Exception ex) {
                showError(ex);
            }
        }
    }

    private void onSelect() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        MembershipPlan p = tableModel.getAt(row);
        tfName.setText(p.getName());
        spDuration.setValue(p.getDurationMonths());
        spPrice.setValue(p.getPrice());
        taDesc.setText(p.getDescription());
    }

    private MembershipPlan readForm(Integer id) {
        String name = tfName.getText().trim();
        if (name.isBlank()) throw new IllegalArgumentException("Name is required");
        int months = (Integer) spDuration.getValue();
        double price = (Double) spPrice.getValue();
        String desc = taDesc.getText();
        return new MembershipPlan(id, name, months, price, desc);
    }

    private void clearForm() {
        tfName.setText("");
        spDuration.setValue(1);
        spPrice.setValue(0.0);
        taDesc.setText("");
        table.clearSelection();
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private static class PlansTableModel extends AbstractTableModel {
        private List<MembershipPlan> data = java.util.List.of();
        private final String[] cols = {"ID", "Name", "Months", "Price", "Description"};

        public void setData(List<MembershipPlan> list) { this.data = list; fireTableDataChanged(); }
        public MembershipPlan getAt(int row) { return data.get(row); }

        @Override public int getRowCount() { return data.size(); }
        @Override public int getColumnCount() { return cols.length; }
        @Override public String getColumnName(int column) { return cols[column]; }
        @Override public Object getValueAt(int rowIndex, int columnIndex) {
            MembershipPlan p = data.get(rowIndex);
            return switch (columnIndex) {
                case 0 -> p.getId();
                case 1 -> p.getName();
                case 2 -> p.getDurationMonths();
                case 3 -> p.getPrice();
                case 4 -> p.getDescription();
                default -> null;
            };
        }
    }
}


