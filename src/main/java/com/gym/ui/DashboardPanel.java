package com.gym.ui;

import com.gym.dao.StatsDao;
import com.gym.dao.impl.StatsDaoImpl;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private final StatsDao statsDao = new StatsDaoImpl();

    private final JLabel lblWeek = new JLabel("0", SwingConstants.CENTER);
    private final JLabel lblMonth = new JLabel("0", SwingConstants.CENTER);
    private final JLabel lblExpired = new JLabel("0", SwingConstants.CENTER);

    public DashboardPanel() {
        setLayout(new BorderLayout(10, 10));
        JPanel grid = new JPanel(new GridLayout(1, 3, 10, 10));
        grid.add(createCard("Registered (Last 7 Days)", lblWeek, new Color(225, 245, 254)));
        grid.add(createCard("Registered (This Month)", lblMonth, new Color(232, 245, 233)));
        grid.add(createCard("Plans Expired", lblExpired, new Color(255, 235, 238)));

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> refresh());

        add(grid, BorderLayout.CENTER);
        add(btnRefresh, BorderLayout.SOUTH);
        refresh();
    }

    private JPanel createCard(String title, JLabel valueLabel, Color bg) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));
        valueLabel.setFont(valueLabel.getFont().deriveFont(Font.BOLD, 42f));
        panel.add(valueLabel, BorderLayout.CENTER);
        panel.setBackground(bg);
        return panel;
    }

    private void refresh() {
        lblWeek.setText(Integer.toString(statsDao.countMembersRegisteredLast7Days()));
        lblMonth.setText(Integer.toString(statsDao.countMembersRegisteredThisMonth()));
        lblExpired.setText(Integer.toString(statsDao.countMembersWithExpiredPlans()));
    }
}


