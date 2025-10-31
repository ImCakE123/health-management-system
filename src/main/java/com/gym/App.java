package com.gym;

import com.formdev.flatlaf.FlatLightLaf;
import com.gym.db.Database;
import com.gym.ui.DashboardPanel;
import com.gym.ui.MembersPanel;
import com.gym.ui.PlansPanel;

import javax.swing.*;
import java.awt.*;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { FlatLightLaf.setup(); } catch (Exception ignored) {}
            Database.initialize();
            JFrame frame = new JFrame("Health + Gym Manager");
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.setSize(1000, 700);
            frame.setLocationRelativeTo(null);

            JTabbedPane tabs = new JTabbedPane();
            tabs.addTab("Dashboard", new DashboardPanel());
            tabs.addTab("Members", new MembersPanel());
            tabs.addTab("Plans", new PlansPanel());
            frame.setLayout(new BorderLayout());
            frame.add(tabs, BorderLayout.CENTER);
            frame.setVisible(true);
        });
    }
}


