package com.gym.ui;

import com.gym.dao.MemberDao;
import com.gym.dao.PlanDao;
import com.gym.dao.impl.MemberDaoImpl;
import com.gym.dao.impl.PlanDaoImpl;
import com.gym.model.Member;
import com.gym.model.MembershipPlan;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class MembersPanel extends JPanel {
    private final MemberDao memberDao = new MemberDaoImpl();
    private final PlanDao planDao = new PlanDaoImpl();

    private final MembersTableModel tableModel = new MembersTableModel();
    private final JTable table = new JTable(tableModel);
    private final JTextField tfSearch = new JTextField();

    private final JTextField tfName = new JTextField();
    private final JTextField tfPhone = new JTextField();
    private final JTextField tfEmail = new JTextField();
    private final JComboBox<MembershipPlan> cbPlan = new JComboBox<>();
    private final JTextField tfStart = new JTextField();
    private final JTextField tfEnd = new JTextField();

    public MembersPanel() {
        setLayout(new BorderLayout(10, 10));
        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.add(new JLabel("Search:"), BorderLayout.WEST);
        top.add(tfSearch, BorderLayout.CENTER);
        JButton btnSearch = new JButton("Go");
        top.add(btnSearch, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Member Details"));
        form.add(new JLabel("Full Name"));
        form.add(tfName);
        form.add(new JLabel("Phone"));
        form.add(tfPhone);
        form.add(new JLabel("Email"));
        form.add(tfEmail);
        form.add(new JLabel("Plan"));
        form.add(cbPlan);
        form.add(new JLabel("Start Date (YYYY-MM-DD)"));
        form.add(tfStart);
        form.add(new JLabel("End Date (YYYY-MM-DD)"));
        form.add(tfEnd);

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

        loadPlans();
        reload();
    }

    private void loadPlans() {
        cbPlan.removeAllItems();
        List<MembershipPlan> plans = planDao.findAll("");
        cbPlan.addItem(null);
        for (MembershipPlan p : plans) cbPlan.addItem(p);
    }

    private void reload() {
        tableModel.setData(memberDao.findAll(tfSearch.getText()));
    }

    private void onAdd() {
        try {
            Member m = readForm(null);
            memberDao.create(m);
            reload();
            clearForm();
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void onUpdate() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row to update"); return; }
        Member selected = tableModel.getAt(row);
        try {
            Member m = readForm(selected.getId());
            memberDao.update(m);
            reload();
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void onDelete() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row to delete"); return; }
        Member selected = tableModel.getAt(row);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete member #" + selected.getId() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                memberDao.delete(selected.getId());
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
        Member m = tableModel.getAt(row);
        tfName.setText(m.getFullName());
        tfPhone.setText(m.getPhone());
        tfEmail.setText(m.getEmail());
        tfStart.setText(m.getStartDate() == null ? "" : m.getStartDate().toString());
        tfEnd.setText(m.getEndDate() == null ? "" : m.getEndDate().toString());

        cbPlan.setSelectedItem(null);
        if (m.getPlanId() != null) {
            for (int i = 0; i < cbPlan.getItemCount(); i++) {
                MembershipPlan p = cbPlan.getItemAt(i);
                if (p != null && p.getId() != null && p.getId().equals(m.getPlanId())) { cbPlan.setSelectedIndex(i); break; }
            }
        }
    }

    private Member readForm(Integer id) {
        String name = tfName.getText().trim();
        if (name.isBlank()) throw new IllegalArgumentException("Full name is required");
        String phone = tfPhone.getText().trim();
        String email = tfEmail.getText().trim();
        MembershipPlan plan = (MembershipPlan) cbPlan.getSelectedItem();
        Integer planId = plan == null ? null : plan.getId();
        LocalDate start = tfStart.getText().isBlank() ? null : LocalDate.parse(tfStart.getText().trim());
        LocalDate end = tfEnd.getText().isBlank() ? null : LocalDate.parse(tfEnd.getText().trim());
        return new Member(id, name, phone, email, planId, start, end);
    }

    private void clearForm() {
        tfName.setText("");
        tfPhone.setText("");
        tfEmail.setText("");
        cbPlan.setSelectedItem(null);
        tfStart.setText("");
        tfEnd.setText("");
        table.clearSelection();
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private static class MembersTableModel extends AbstractTableModel {
        private java.util.List<Member> data = java.util.List.of();
        private final String[] cols = {"ID", "Full Name", "Phone", "Email", "PlanId", "Start", "End"};

        public void setData(List<Member> list) { this.data = list; fireTableDataChanged(); }
        public Member getAt(int row) { return data.get(row); }

        @Override public int getRowCount() { return data.size(); }
        @Override public int getColumnCount() { return cols.length; }
        @Override public String getColumnName(int column) { return cols[column]; }
        @Override public Object getValueAt(int rowIndex, int columnIndex) {
            Member m = data.get(rowIndex);
            return switch (columnIndex) {
                case 0 -> m.getId();
                case 1 -> m.getFullName();
                case 2 -> m.getPhone();
                case 3 -> m.getEmail();
                case 4 -> m.getPlanId();
                case 5 -> m.getStartDate();
                case 6 -> m.getEndDate();
                default -> null;
            };
        }
    }
}


