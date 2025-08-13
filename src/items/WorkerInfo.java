/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package items;

/**
 *
 * @author P.John Felix
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JTable;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableModel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.lang.*;

public class WorkerInfo extends javax.swing.JFrame {

    /**
     * Creates new form WorkerInfo
     */
  private final JTable table;
    //private javax.swing.JButton addButton;
    private javax.swing.JButton deleteButton;

    public WorkerInfo() {
        initComponents();
        table = new JTable();
        jScrollPane1.setViewportView(table);
        add(jScrollPane1);
        displayTableData();
        addDeleteButton();
       // addAddButton();
    }
 /*private void addAddButton() {
        addButton = new javax.swing.JButton();
        addButton.setText("Add");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addedButtonActionPerformed(evt);
            }
        });
        getContentPane().add(addButton);
        addButton.setBounds(310, 470, 90, 32);
    }
  private void addAddButton() {
        addButton = new javax.swing.JButton();
        addButton.setText("Add");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });
        getContentPane().add(addButton);
        addButton.setBounds(310, 470, 90, 32);
    }*/
     private void addDeleteButton() {
        deleteButton = new javax.swing.JButton();
        deleteButton.setText("Delete");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletedButtonActionPerformed(evt);
            }
        });
     }
        private void deleteRecordFromDatabase(String idToDelete) {
            String url = "jdbc:mysql://localhost:3306/user";
    String user = "root";
    String password = "John@2005";
     
        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "DELETE FROM worker WHERE id=?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, idToDelete);
                statement.executeUpdate();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            // Handle exceptions more gracefully in a production environment
        }
    }
        /* private void addWorkerToDatabase(String name, long mobile) {
        String url = "jdbc:mysql://localhost:3306/user";
        String user = "root";
        String password = "John@2005";

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "INSERT INTO worker (name, mobile) VALUES (?, ?)";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, name);
                statement.setLong(2, mobile);
                statement.executeUpdate();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            // Handle exceptions more gracefully in a production environment
        }
    }
        /* private void displayTableData() {
             // ... (existing code)
             
             table.addMouseListener(new java.awt.event.MouseAdapter() {
                 @Override
                 public void mouseClicked(java.awt.event.MouseEvent evt) {
                     int selectedRow = table.getSelectedRow();
                     if (selectedRow != -1) {
                         deleteButton.setEnabled(true); // Enable the delete button when a row is selected
                     }
                 }
             });
             
             // ... (existing code)
    }*/
private void displayTableData() {
    try {
        // ... (your database connection code)
  String url = "jdbc:mysql://localhost:3306/user";
    String user = "root";
    String password = "John@2005";
     Class.forName("com.mysql.cj.jdbc.Driver");
        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String query = "SELECT id, name, mobile, salary FROM worker";
            try (PreparedStatement statement = connection.prepareStatement(query);
                 ResultSet resultSet = statement.executeQuery()) {

                DefaultTableModel model = new DefaultTableModel();
                table.setModel(model);  // Set the model to the correct table

                for (int i = 1; i <= resultSet.getMetaData().getColumnCount(); i++) {
                    model.addColumn(resultSet.getMetaData().getColumnName(i));
                }

                while (resultSet.next()) {
                    Object[] rowData = new Object[5];
                    rowData[0] = resultSet.getString("id");
                    rowData[1] = resultSet.getString("name");
                    rowData[2] = resultSet.getLong("mobile");
                    rowData[3] = resultSet.getInt("salary");
                    model.addRow(rowData);  // Add data to the model
                }
            }
        }
    } catch (ClassNotFoundException | SQLException ex) {
        ex.printStackTrace();
    }
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        modelbill = new javax.swing.JTable();
        addedbutton = new javax.swing.JButton();
        deletedButton = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(700, 100));
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        modelbill.setBackground(new java.awt.Color(0, 0, 0));
        modelbill.setForeground(new java.awt.Color(255, 255, 255));
        modelbill.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "id", "name", "mobile", "salary"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(modelbill);
        if (modelbill.getColumnModel().getColumnCount() > 0) {
            modelbill.getColumnModel().getColumn(0).setResizable(false);
            modelbill.getColumnModel().getColumn(1).setResizable(false);
            modelbill.getColumnModel().getColumn(2).setResizable(false);
            modelbill.getColumnModel().getColumn(3).setResizable(false);
        }

        addedbutton.setBackground(new java.awt.Color(51, 51, 255));
        addedbutton.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        addedbutton.setForeground(new java.awt.Color(255, 255, 255));
        addedbutton.setText("add");
        addedbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addedbuttonActionPerformed(evt);
            }
        });

        deletedButton.setBackground(new java.awt.Color(51, 51, 255));
        deletedButton.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        deletedButton.setForeground(new java.awt.Color(255, 255, 255));
        deletedButton.setText("delete");
        deletedButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletedButtonActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(204, 0, 0));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Exit");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(70, 70, 70)
                .addComponent(addedbutton)
                .addGap(134, 134, 134)
                .addComponent(deletedButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 139, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(51, 51, 51))
            .addComponent(jScrollPane1)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addedbutton)
                    .addComponent(deletedButton)
                    .addComponent(jButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void deletedButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletedButtonActionPerformed
 int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            String idToDelete = (String) model.getValueAt(selectedRow, 0); // Assuming 'id' is in the first column

            // Call a method to perform the deletion in the database
            deleteRecordFromDatabase(idToDelete);

            // Remove the selected row from the table model
            model.removeRow(selectedRow);
        }        // TODO add your handling code here:
    }//GEN-LAST:event_deletedButtonActionPerformed

    private void addedbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addedbuttonActionPerformed
AddWorker add=new AddWorker();
add.setVisible(true);// Implement the logic to add a worker to the database and update the table
         // Refresh the table data after adding a worker        // TODO add your handling code here:
    }//GEN-LAST:event_addedbuttonActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
 Adminmenu menu=new Adminmenu();
 menu.setVisible(true);// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(WorkerInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(WorkerInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(WorkerInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(WorkerInfo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new WorkerInfo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addedbutton;
    private javax.swing.JButton deletedButton;
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable modelbill;
    // End of variables declaration//GEN-END:variables
}
