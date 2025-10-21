package ui;

import entities.Salle;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import services.SalleService;

public class SalleFrame extends JFrame {
    SalleService salleService = new SalleService();
    DefaultTableModel salleModel = new DefaultTableModel(new String[]{"ID", "Reference", "# Machines"}, 0);
    JTable salleTable = new JTable(salleModel);

    public SalleFrame() {
        // Basic frame setup
        setTitle("Gestion des Salles");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window on screen
        setLayout(new BorderLayout(10, 10));

        // ---------- HEADER ----------
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(60, 130, 200)); // blue tone
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Gestion des Salles");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        header.add(titleLabel, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        // ---------- FORM ----------
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Ajouter une Salle"));

        JTextField salleCode = new JTextField(15);
        JButton addButton = new JButton("Ajouter");
        JButton refreshButton = new JButton("Rafraîchir");
        JButton deletButton = new JButton("Supprimer");
        JButton machineButton= new JButton("Gerer Machine");

        formPanel.add(new JLabel("Nom / Code :"));
        formPanel.add(salleCode);
        formPanel.add(addButton);
        formPanel.add(refreshButton);
        formPanel.add(deletButton);
        formPanel.add(machineButton);

        add(formPanel, BorderLayout.SOUTH);

        // ---------- TABLE ----------
        salleTable.setRowHeight(24);
        salleTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        salleTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        salleTable.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(salleTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Liste des Salles"));
        add(scrollPane, BorderLayout.CENTER);

        // ---------- ACTIONS ----------
        addButton.addActionListener((ActionEvent e) -> {
            String code = salleCode.getText().trim();
            if (!code.isEmpty()) {
                salleService.create(new Salle(code));
                salleCode.setText("");
                rafraichirSalle();
            } 
        });

        refreshButton.addActionListener(e -> rafraichirSalle());
        
        deletButton.addActionListener((ActionEvent e)->{
        
        int row =salleTable.getSelectedRow();
        
        if(row!=-1) {
            int id= (int)salleTable.getValueAt(row, 0);
            salleService.delete(salleService.findById(id));}
         rafraichirSalle();
        });
        
        machineButton.addActionListener((ActionEvent e)->{
         new MachineFrame();
         this.dispose();
         
        
        });

        // Load data on startup
        rafraichirSalle();

        setVisible(true);
    }

    // ---------- REFRESH TABLE ----------
    private void rafraichirSalle() {
        salleModel.setRowCount(0);
        for(Salle s:salleService.findAll()){
        salleModel.addRow(new Object[]{s.getId(),s.getCode(),s.getMachines().size()});
        }
     
    }

  
}
