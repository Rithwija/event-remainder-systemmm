package com.rithwija;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class ReminderApp extends JFrame {

    private reminderManager manager;

    private JPanel eventsPanel;

    private static final String FILE_NAME = "events.txt";

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public ReminderApp() {

        manager = new reminderManager();

        setupUI();

        loadEventsFromFile();

        refreshEventDisplay();

        new EventCheckerThread(manager).start();
    }

    // ================= UI =================
    private void setupUI() {

        setTitle("Event Reminder Dashboard");

        setSize(1200, 750);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        mainPanel.setBackground(
                new Color(10,15,30)
        );

        // ================= SIDEBAR =================
        JPanel sidebar = new JPanel();

        sidebar.setPreferredSize(
                new Dimension(250, getHeight())
        );

        sidebar.setBackground(
                new Color(17,24,39)
        );

        sidebar.setLayout(
                new BoxLayout(sidebar, BoxLayout.Y_AXIS)
        );

        sidebar.setBorder(
                new EmptyBorder(30,20,30,20)
        );

        JLabel logo =
                new JLabel("📅 Reminder");

        logo.setForeground(Color.WHITE);

        logo.setFont(
                new Font("SansSerif", Font.BOLD, 32)
        );

        logo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JButton addBtn =
                createButton(
                        "➕ Add Event",
                        new Color(34,197,94)
                );

        JButton viewBtn =
                createButton(
                        "📋 View Events",
                        new Color(59,130,246)
                );

        JButton removeBtn =
                createButton(
                        "🗑 Remove Event",
                        new Color(239,68,68)
                );

        JButton exitBtn =
                createButton(
                        "🚪 Exit",
                        new Color(168,85,247)
                );

        sidebar.add(logo);

        sidebar.add(Box.createVerticalStrut(50));

        sidebar.add(addBtn);

        sidebar.add(Box.createVerticalStrut(20));

        sidebar.add(viewBtn);

        sidebar.add(Box.createVerticalStrut(20));

        sidebar.add(removeBtn);

        sidebar.add(Box.createVerticalStrut(20));

        sidebar.add(exitBtn);

        // ================= HEADER =================
        JPanel header =
                new JPanel(new BorderLayout());

        header.setBackground(
                new Color(10,15,30)
        );

        header.setBorder(
                new EmptyBorder(30,40,20,40)
        );

        JLabel title =
                new JLabel(
                        "Event Reminder Dashboard"
                );

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("SansSerif", Font.BOLD, 40)
        );

        JLabel subtitle =
                new JLabel(
                        "Manage your daily tasks and reminders"
                );

        subtitle.setForeground(
                new Color(148,163,184)
        );

        subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 18)
        );

        JPanel textPanel = new JPanel();

        textPanel.setOpaque(false);

        textPanel.setLayout(
                new BoxLayout(
                        textPanel,
                        BoxLayout.Y_AXIS
                )
        );

        textPanel.add(title);

        textPanel.add(Box.createVerticalStrut(8));

        textPanel.add(subtitle);

        header.add(textPanel, BorderLayout.WEST);

        // ================= CENTER =================
        JPanel centerPanel =
                new JPanel(new BorderLayout());

        centerPanel.setBackground(
                new Color(15,23,42)
        );

        centerPanel.setBorder(
                new EmptyBorder(20,30,30,30)
        );

        JPanel cardPanel =
                new JPanel(new BorderLayout());

        cardPanel.setBackground(
                new Color(30,41,59)
        );

        cardPanel.setBorder(
                new EmptyBorder(25,25,25,25)
        );

        JLabel eventHeading =
                new JLabel("📌 Upcoming Events");

        eventHeading.setForeground(Color.WHITE);

        eventHeading.setFont(
                new Font("SansSerif", Font.BOLD, 30)
        );

        eventHeading.setBorder(
                new EmptyBorder(0,0,20,0)
        );

        // ================= EVENTS PANEL =================
        eventsPanel = new JPanel();

        eventsPanel.setLayout(
                new BoxLayout(
                        eventsPanel,
                        BoxLayout.Y_AXIS
                )
        );

        eventsPanel.setBackground(
                new Color(15,23,42)
        );

        JScrollPane scrollPane =
                new JScrollPane(eventsPanel);

        scrollPane.setBorder(null);

        scrollPane.getViewport().setBackground(
                new Color(15,23,42)
        );

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(16);

        cardPanel.add(
                eventHeading,
                BorderLayout.NORTH
        );

        cardPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        centerPanel.add(cardPanel);

        JPanel content =
                new JPanel(new BorderLayout());

        content.setBackground(
                new Color(10,15,30)
        );

        content.add(header, BorderLayout.NORTH);

        content.add(centerPanel, BorderLayout.CENTER);

        mainPanel.add(sidebar, BorderLayout.WEST);

        mainPanel.add(content, BorderLayout.CENTER);

        setContentPane(mainPanel);

        // ================= ACTIONS =================
        addBtn.addActionListener(
                e -> addEventDialog()
        );

        viewBtn.addActionListener(
                e -> refreshEventDisplay()
        );

        removeBtn.addActionListener(
                e -> removeEventDialog()
        );

        exitBtn.addActionListener(
                e -> System.exit(0)
        );

        setVisible(true);
    }

    // ================= BUTTON =================
    private JButton createButton(
            String text,
            Color color
    ) {

        JButton button = new JButton(text);

        button.setMaximumSize(
                new Dimension(210,60)
        );

        button.setPreferredSize(
                new Dimension(210,60)
        );

        button.setBackground(color);

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setFont(
                new Font("SansSerif", Font.BOLD, 18)
        );

        button.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        button.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    public void mouseEntered(
                            java.awt.event.MouseEvent evt
                    ) {

                        button.setBackground(
                                color.brighter()
                        );
                    }

                    public void mouseExited(
                            java.awt.event.MouseEvent evt
                    ) {

                        button.setBackground(color);
                    }
                });

        return button;
    }

    // ================= MODERN FIELD =================
    private JTextField modernField() {

        JTextField field = new JTextField();

        field.setPreferredSize(
                new Dimension(300,45)
        );

        field.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        45
                )
        );

        field.setBackground(
                new Color(30,41,59)
        );

        field.setForeground(Color.WHITE);

        field.setCaretColor(Color.WHITE);

        field.setFont(
                new Font("SansSerif", Font.PLAIN, 18)
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(59,130,246),
                                1
                        ),
                        new EmptyBorder(
                                10,
                                15,
                                10,
                                15
                        )
                )
        );

        return field;
    }

    // ================= LABEL =================
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setForeground(Color.WHITE);

        label.setFont(
                new Font("SansSerif", Font.BOLD, 16)
        );

        return label;
    }

    // ================= ADD EVENT =================
    private void addEventDialog() {

        JDialog dialog =
                new JDialog(this,
                        "Create Event",
                        true);

        dialog.setSize(550,500);

        dialog.setLocationRelativeTo(this);

        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel();

        panel.setBackground(
                new Color(15,23,42)
        );

        panel.setBorder(
                new EmptyBorder(25,25,25,25)
        );

        panel.setLayout(
                new GridLayout(0,1,15,15)
        );

        JLabel heading =
                new JLabel(
                        "✨ Create New Event"
                );

        heading.setForeground(Color.WHITE);

        heading.setFont(
                new Font("SansSerif", Font.BOLD, 30)
        );

        JTextField titleField = modernField();

        JTextField descField = modernField();

        // ================= DATE PICKER =================
        JDateChooser dateChooser =
                new JDateChooser();

        dateChooser.setDateFormatString(
                "yyyy-MM-dd"
        );

        dateChooser.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        18)
        );

        panel.add(heading);

        panel.add(createLabel("Event Name"));

        panel.add(titleField);

        panel.add(createLabel("Description"));

        panel.add(descField);

        panel.add(createLabel("Choose Date"));

        panel.add(dateChooser);

        JButton createBtn =
                createButton(
                        "Create Event",
                        new Color(59,130,246)
                );

        createBtn.addActionListener(e -> {

            try {

                java.util.Date selectedDate =
                        dateChooser.getDate();

                LocalDate date =
                        selectedDate.toInstant()
                                .atZone(
                                        ZoneId.systemDefault()
                                )
                                .toLocalDate();

                Event event =
                        new Event(
                                titleField.getText(),
                                descField.getText(),
                                date
                        );

                manager.addEvent(event);

                saveEventToFile(event);

                refreshEventDisplay();

                JOptionPane.showMessageDialog(
                        dialog,
                        "✅ Event Added Successfully"
                );

                dialog.dispose();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        dialog,
                        "❌ Invalid Input"
                );
            }
        });

        panel.add(createBtn);

        dialog.add(panel);

        dialog.setVisible(true);
    }

    // ================= REMOVE EVENT =================
    private void removeEventDialog() {

        JDialog dialog =
                new JDialog(this,
                        "Remove Event",
                        true);

        dialog.setSize(500,320);

        dialog.setLocationRelativeTo(this);

        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel();

        panel.setBackground(
                new Color(15,23,42)
        );

        panel.setBorder(
                new EmptyBorder(25,25,25,25)
        );

        panel.setLayout(
                new GridLayout(0,1,15,15)
        );

        JLabel heading =
                new JLabel("🗑 Remove Event");

        heading.setForeground(Color.WHITE);

        heading.setFont(
                new Font("SansSerif", Font.BOLD, 30)
        );

        JTextField indexField =
                modernField();

        panel.add(heading);

        panel.add(
                createLabel(
                        "Enter Event Number"
                )
        );

        panel.add(indexField);

        JButton deleteBtn =
                createButton(
                        "Delete Event",
                        new Color(239,68,68)
                );

        deleteBtn.addActionListener(e -> {

            try {

                int index =
                        Integer.parseInt(
                                indexField.getText()
                        );

                manager.removeEvent(index);

                saveAllEventsToFile();

                refreshEventDisplay();

                JOptionPane.showMessageDialog(
                        dialog,
                        "✅ Event Deleted Successfully"
                );

                dialog.dispose();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        dialog,
                        "❌ Invalid Event Number"
                );
            }
        });

        panel.add(deleteBtn);

        dialog.add(panel);

        dialog.setVisible(true);
    }

    // ================= DISPLAY EVENTS =================
    private void refreshEventDisplay() {

        eventsPanel.removeAll();

        java.util.List<Event> all =
                manager.getEvents();

        if (all.isEmpty()) {

            JLabel empty =
                    new JLabel("📭 No Events Found");

            empty.setForeground(Color.WHITE);

            empty.setFont(
                    new Font(
                            "SansSerif",
                            Font.BOLD,
                            24
                    )
            );

            empty.setAlignmentX(
                    Component.CENTER_ALIGNMENT
            );

            eventsPanel.add(
                    Box.createVerticalStrut(40)
            );

            eventsPanel.add(empty);

        } else {

            for (int i = 0; i < all.size(); i++) {

                Event e = all.get(i);

                JPanel card =
                        new JPanel(new BorderLayout());

                card.setMaximumSize(
                        new Dimension(800,180)
                );

                card.setBackground(
                        new Color(30,41,59)
                );

                card.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        new Color(59,130,246),
                                        2,
                                        true
                                ),
                                new EmptyBorder(
                                        20,
                                        20,
                                        20,
                                        20
                                )
                        )
                );

                JLabel title =
                        new JLabel(
                                "📌 " + e.getTitle()
                        );

                title.setForeground(Color.WHITE);

                title.setFont(
                        new Font(
                                "SansSerif",
                                Font.BOLD,
                                24
                        )
                );

                JTextArea desc =
                        new JTextArea(
                                "📖 "
                                        + e.getDescription()
                                        + "\n\n📅 Date : "
                                        + e.getDate()
                        );

                desc.setEditable(false);

                desc.setLineWrap(true);

                desc.setWrapStyleWord(true);

                desc.setBackground(
                        new Color(30,41,59)
                );

                desc.setForeground(
                        new Color(203,213,225)
                );

                desc.setFont(
                        new Font(
                                "SansSerif",
                                Font.PLAIN,
                                17
                        )
                );

                card.add(title, BorderLayout.NORTH);

                card.add(desc, BorderLayout.CENTER);

                eventsPanel.add(card);

                eventsPanel.add(
                        Box.createVerticalStrut(20)
                );
            }
        }

        eventsPanel.revalidate();

        eventsPanel.repaint();
    }

    // ================= SAVE SINGLE EVENT =================
    private void saveEventToFile(Event e) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(
                                     FILE_NAME,
                                     true
                             )
                     )) {

            bw.write(
                    e.getTitle()
                            + "|"
                            + e.getDescription()
                            + "|"
                            + e.getDate()
                            + "\n"
            );

        } catch (IOException ex) {

            System.out.println(
                    "Error Saving Event"
            );
        }
    }

    // ================= SAVE ALL EVENTS =================
    private void saveAllEventsToFile() {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(FILE_NAME)
                     )) {

            for (Event e : manager.getEvents()) {

                bw.write(
                        e.getTitle()
                                + "|"
                                + e.getDescription()
                                + "|"
                                + e.getDate()
                                + "\n"
                );
            }

        } catch (IOException ex) {

            System.out.println(
                    "Error Saving Events"
            );
        }
    }

    // ================= LOAD EVENTS =================
    private void loadEventsFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists()) return;

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(file)
                     )) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts =
                        line.split("\\|");

                if (parts.length == 3) {

                    String title = parts[0];

                    String desc = parts[1];

                    LocalDate date =
                            LocalDate.parse(
                                    parts[2],
                                    formatter
                            );

                    manager.addEvent(
                            new Event(
                                    title,
                                    desc,
                                    date
                            )
                    );
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Error Loading Events"
            );
        }
    }

    // ================= MAIN =================
public static void main(String[] args) {

    String docker = System.getenv("RUNNING_IN_DOCKER");

    // Docker Console Mode
    if (docker != null && docker.equals("true")) {

        reminderManager manager = new reminderManager();

        manager.startConsoleMode();

        return;
    }

    // Local GUI Mode
    javax.swing.SwingUtilities.invokeLater(
            ReminderApp::new
    );
}
}