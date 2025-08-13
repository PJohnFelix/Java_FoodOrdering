/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package items;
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
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException; // Add this import

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
/**
 *
 * @author P.John Felix
 */


public class bill2 extends javax.swing.JFrame {
String billamount;
    private final JTable table;

    public bill2() {
        initComponents();
        table = new JTable();
        jScrollPane1.setViewportView(table);
        add(jScrollPane1);
        displayTableData();
        insert();
        Insertit();
    }
private void displayTableData() {
   try {
    // Replace these values with your actual database details
    String url = "jdbc:mysql://localhost:3306/user";
    String user = "root";
    String password = "John@2005";
    int totalAmount = 0;

    // Load the JDBC driver
    Class.forName("com.mysql.cj.jdbc.Driver");

    // Establish the database connection
    try (Connection connection = DriverManager.getConnection(url, user, password)) {
        String query = "SELECT item, quantity, amount FROM whiterice";
        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            // Create DefaultTableModel to hold data for JTable
            DefaultTableModel model = new DefaultTableModel();
            table.setModel(model);

            // Retrieve column names
            for (int i = 1; i <= resultSet.getMetaData().getColumnCount(); i++) {
                model.addColumn(resultSet.getMetaData().getColumnName(i));
            }

            // Retrieve data from the result set
            while (resultSet.next()) {
                Object[] rowData = new Object[4];
                rowData[0] = resultSet.getString("item");
                rowData[1] = resultSet.getInt("quantity");
                double amount = resultSet.getDouble("amount");
                rowData[2] = amount;
                rowData[3] = false;

                totalAmount += amount; // Accumulate total amount
                model.addRow(rowData);
            }

            // Display total amount in a separate row
            Object[] totalRow = {"Total Amount", "", totalAmount, false};
            model.addRow(totalRow);

            // Update the value in your AMOUNT field
            // Update the value in your AMOUNT field
 billamount = Integer.toString(totalAmount);
//totalamount123.setText(billamount);
System.out.println(billamount);
        }
    }

} catch (ClassNotFoundException | SQLException ex) {
    ex.printStackTrace();
    // Handle exceptions more gracefully in a production environment
}
}
void insert() {
    String url = "jdbc:mysql://localhost:3306/user";
    String user = "root";
    String pass = "John@2005";
    String querySelect = "SELECT * FROM totalamount WHERE amount = ?";
    String queryInsert = "INSERT INTO totalamount(amount) VALUES(?)";
    String queryUpdate = "UPDATE totalamount SET amount = ? WHERE amount = ?";

    try (Connection connection = DriverManager.getConnection(url, user, pass);
         PreparedStatement selectStatement = connection.prepareStatement(querySelect);
         PreparedStatement insertStatement = connection.prepareStatement(queryInsert);
         PreparedStatement updateStatement = connection.prepareStatement(queryUpdate)) {

        // Check if the amount already exists
        selectStatement.setString(1, billamount);
        try (ResultSet resultSet = selectStatement.executeQuery()) {
            if (resultSet.next()) {
                // Row with the same amount exists, update the existing row
                updateStatement.setString(1, billamount);
                updateStatement.setString(2, billamount);
                updateStatement.executeUpdate();
            } else {
                // Row with the amount doesn't exist, insert a new row
                insertStatement.setString(1, billamount);
                insertStatement.executeUpdate();
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
void Insertit() {
    String url = "jdbc:mysql://localhost:3306/user";
    String user = "root";
    String pass = "John@2005";
    String querySelect = "SELECT * FROM daily WHERE Amount = ?";
    String queryInsert = "INSERT INTO daily(Amount) VALUES(?)";
    String queryUpdate = "UPDATE daily SET Amount = ? WHERE Amount = ?";

    try (Connection connection = DriverManager.getConnection(url, user, pass);
         PreparedStatement selectStatement = connection.prepareStatement(querySelect);
         PreparedStatement insertStatement = connection.prepareStatement(queryInsert);
         PreparedStatement updateStatement = connection.prepareStatement(queryUpdate)) {

        // Check if the amount already exists
        selectStatement.setString(1, billamount);
        try (ResultSet resultSet = selectStatement.executeQuery()) {
            if (resultSet.next()) {
                // Row with the same amount exists, update the existing row
                updateStatement.setString(1, billamount);
                updateStatement.setString(2, billamount);
                updateStatement.executeUpdate();
            } else {
                // Row with the amount doesn't exist, insert a new row
                insertStatement.setString(1, billamount);
                insertStatement.executeUpdate();
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

void updateExistingRow() {
    String url = "jdbc:mysql://localhost:3306/user";
    String user = "root";
    String pass = "John@2005";
    String query = "UPDATE totalamount SET amount = ?";

    try (Connection connection = DriverManager.getConnection(url, user, pass);
         PreparedStatement updateStatement = connection.prepareStatement(query)) {

        updateStatement.setString(1, billamount);

        int rowsUpdated = updateStatement.executeUpdate();
        
        if (rowsUpdated > 0) {
            System.out.println(rowsUpdated + " row(s) updated.");
        } else {
            System.out.println("No rows updated.");
        }

    } catch (SQLException e) {
        e.printStackTrace();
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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 0, 0));
        setLocation(new java.awt.Point(400, 200));
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        modelbill.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "S.NO", "Items", "Quantity", "Price", "todelete"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        modelbill.setColumnSelectionAllowed(true);
        jScrollPane1.setViewportView(modelbill);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 485, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(42, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
        java.util.logging.Logger.getLogger(bill2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (InstantiationException ex) {
        java.util.logging.Logger.getLogger(bill2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (IllegalAccessException ex) {
        java.util.logging.Logger.getLogger(bill2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (javax.swing.UnsupportedLookAndFeelException ex) {
        java.util.logging.Logger.getLogger(bill2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }
    //</editor-fold>

    /* Create and display the form */
    SwingUtilities.invokeLater(new Runnable() {
        @Override
        public void run() {
            bill2 myBill = new bill2();
            myBill.setVisible(true);
            myBill.displayTableData();
            myBill.insert();
        }
    });
}

  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable modelbill;
    // End of variables declaration//GEN-END:variables
}
