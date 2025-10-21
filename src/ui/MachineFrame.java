package ui;

import entities.Machine;
import entities.Salle;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import services.MachineService;
import services.SalleService;

public class MachineFrame extends JFrame {
    
    MachineService machineService = new MachineService();
    SalleService salleService = new SalleService();
    DefaultTableModel machineModel = new DefaultTableModel(new String[]{"ID", "Référence", "Date Achat", "Salle"}, 0);
    JTable machineTable = new JTable(machineModel);
    
    public MachineFrame() {
        // Basic frame setup
        setTitle("Gestion des Machines");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout(10, 10));

        // ---------- HEADER ----------
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(70, 160, 70)); 
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Gestion des Machines");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        header.add(titleLabel, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        // ---------- FORM ----------
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Ajouter une Machine"));

        JTextField machineRef = new JTextField(10);
        JComboBox<Salle> salleCombo = new JComboBox<>();
        JButton addButton = new JButton("Ajouter");
        JButton refreshButton = new JButton("Rafraîchir");
        JButton deleteButton = new JButton("Supprimer");
        JButton retourButton = new JButton("Retour Salles");

        // Fill salle combo
        for (Salle s : salleService.findAll()) {
            salleCombo.addItem(s);
        }

        formPanel.add(new JLabel("Référence :"));
        formPanel.add(machineRef);
        formPanel.add(new JLabel("Salle :"));
        formPanel.add(salleCombo);
        formPanel.add(addButton);
        formPanel.add(refreshButton);
        formPanel.add(deleteButton);
        formPanel.add(retourButton);

        add(formPanel, BorderLayout.SOUTH);

        // ---------- TABLE ----------
        machineTable.setRowHeight(24);
        machineTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        machineTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        machineTable.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(machineTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Liste des Machines"));
        add(scrollPane, BorderLayout.CENTER);

        // ---------- ACTIONS ----------
        addButton.addActionListener(e -> {
            String ref = machineRef.getText().trim();
            Salle salle = (Salle) salleCombo.getSelectedItem();

            if (!ref.isEmpty() && salle != null) {
                Machine m = new Machine(ref, new Date(), salle); // current date
                machineService.create(m);
                machineRef.setText("");
                rafraichirMachine();
            }
        });

        refreshButton.addActionListener(e -> rafraichirMachine());

        deleteButton.addActionListener(e -> {
            int row = machineTable.getSelectedRow();
            if (row != -1) {
                int id = (int) machineTable.getValueAt(row, 0);
                machineService.delete(machineService.findById(id));
                rafraichirMachine();
            }
        });

        retourButton.addActionListener(e -> {
            new SalleFrame();
            this.dispose();
        });

        // Load data on startup
        rafraichirMachine();

        setVisible(true);
    }

    // ---------- REFRESH TABLE ----------
    private void rafraichirMachine() {
        machineModel.setRowCount(0);
        for (Machine m : machineService.findAll()) {
            machineModel.addRow(new Object[]{
                m.getId(),
                m.getRef(),
                m.getDateAchat(),
                (m.getSalle() != null) ? m.getSalle().getCode() : "—"
            });
        }
    }
}
