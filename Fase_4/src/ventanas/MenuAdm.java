/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ventanas;
import Conexion.conexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author alvar
 */
public class MenuAdm extends javax.swing.JFrame {

    /**
     * Creates new form MenuAuxiliar
     */
    public MenuAdm() {
        initComponents();
    }
   
     private static conexion conex=new conexion();
     public void MostrarDatosPaciente()
     {
       DefaultTableModel tcpaciente=new DefaultTableModel();
      tcpaciente.addColumn("Identificacion");
      tcpaciente.addColumn("Nombres");
      tcpaciente.addColumn("Edad");
      tcpaciente.addColumn("Telefono");
      tcpaciente.addColumn("TipoDeVacuna");
      tcpaciente.addColumn("FechaPrimeraDosis");
      tcpaciente.addColumn("FechaSegundaDosis");
      tcpaciente.addColumn("Grupo");
      jTablaReg.setModel(tcpaciente);
      
      String []datos=new String[8];
      
         try {
            	Statement leer=conex.con.createStatement();

                ResultSet resultado = leer.executeQuery("SELECT * FROM paciente");
                
                while(resultado.next()){
                 datos[0]=resultado.getString(1);
                 datos[1]=resultado.getString(2);
                 datos[2]=resultado.getString(3);
                 datos[3]=resultado.getString(4);
                 datos[4]=resultado.getString(5);
                 datos[5]=resultado.getString(6);
                 datos[6]=resultado.getString(7);
                 datos[7]=resultado.getString(8);
                 tcpaciente.addRow(datos);
                 
                }
                jTablaReg.setModel(tcpaciente);
         } 
         catch (SQLException e) 
         {
             JOptionPane.showMessageDialog(null, e + "Error en la consulta");
             
         }
     }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jBotonSalir5 = new javax.swing.JButton();
        jBotonReg4 = new javax.swing.JButton();
        Panel = new javax.swing.JPanel();
        Btneliminar = new javax.swing.JButton();
        Btneditar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTablaReg = new javax.swing.JTable();
        jLabefondo5 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        MenuAdm = new javax.swing.JMenuBar();
        Menu1 = new javax.swing.JMenu();
        OPregistrar = new javax.swing.JMenuItem();
        Menu2 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        Menu3 = new javax.swing.JMenu();
        jMenuItem2 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setIconImage(getIconImage());
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jBotonSalir5.setBackground(new java.awt.Color(0, 0, 204));
        jBotonSalir5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jBotonSalir5.setText("SALIR");
        jBotonSalir5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBotonSalir5ActionPerformed(evt);
            }
        });
        getContentPane().add(jBotonSalir5, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 10, 100, -1));

        jBotonReg4.setBackground(new java.awt.Color(0, 255, 255));
        jBotonReg4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jBotonReg4.setText("REGRESAR");
        jBotonReg4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBotonReg4ActionPerformed(evt);
            }
        });
        getContentPane().add(jBotonReg4, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 40, 100, -1));

        Panel.setBackground(new java.awt.Color(255, 0, 0));
        getContentPane().add(Panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 770, 270));

        Btneliminar.setBackground(new java.awt.Color(51, 255, 255));
        Btneliminar.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        Btneliminar.setText("ELIMINAR");
        Btneliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtneliminarActionPerformed(evt);
            }
        });
        getContentPane().add(Btneliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 470, -1, -1));

        Btneditar.setBackground(new java.awt.Color(51, 255, 255));
        Btneditar.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        Btneditar.setText("EDITAR");
        Btneditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtneditarActionPerformed(evt);
            }
        });
        getContentPane().add(Btneditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 470, 90, -1));

        jTablaReg.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(jTablaReg);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 290, 690, 140));

        jLabefondo5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/rojos.jpg"))); // NOI18N
        getContentPane().add(jLabefondo5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 773, 530));

        jButton1.setText("jButton1");
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 470, -1, -1));

        jButton2.setText("jButton2");
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 480, -1, -1));

        MenuAdm.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(0, 0, 153)));

        Menu1.setForeground(new java.awt.Color(0, 0, 153));
        Menu1.setText("REGISTRAR USUARIOS");
        Menu1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Menu1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Menu1ActionPerformed(evt);
            }
        });

        OPregistrar.setBackground(new java.awt.Color(255, 255, 204));
        OPregistrar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        OPregistrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/userr.png"))); // NOI18N
        OPregistrar.setText("REGISTRAR");
        OPregistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPregistrarActionPerformed(evt);
            }
        });
        Menu1.add(OPregistrar);

        MenuAdm.add(Menu1);

        Menu2.setForeground(new java.awt.Color(102, 0, 0));
        Menu2.setText("REGISTRAR FUNCIONARIOS");
        Menu2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jMenuItem1.setBackground(new java.awt.Color(204, 204, 255));
        jMenuItem1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jMenuItem1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/userr.png"))); // NOI18N
        jMenuItem1.setText("REGISTRO");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        Menu2.add(jMenuItem1);

        MenuAdm.add(Menu2);

        Menu3.setForeground(new java.awt.Color(102, 0, 0));
        Menu3.setText("CONSULTAR DATOS");
        Menu3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jMenuItem2.setBackground(new java.awt.Color(204, 204, 255));
        jMenuItem2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jMenuItem2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/userr.png"))); // NOI18N
        jMenuItem2.setText("CONULTA");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        Menu3.add(jMenuItem2);

        MenuAdm.add(Menu3);

        setJMenuBar(MenuAdm);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jBotonSalir5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBotonSalir5ActionPerformed
       System.exit(0);
    }//GEN-LAST:event_jBotonSalir5ActionPerformed

    private void jBotonReg4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBotonReg4ActionPerformed
        Login LG = new Login();
        LG.setVisible(true);
        dispose();
    }//GEN-LAST:event_jBotonReg4ActionPerformed

    private void Menu1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Menu1ActionPerformed
        
    }//GEN-LAST:event_Menu1ActionPerformed

    private void OPregistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPregistrarActionPerformed
        RegistrarUser verPanel1 = new RegistrarUser();
        Panel.add(verPanel1);
        verPanel1.show();
    }//GEN-LAST:event_OPregistrarActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        RegistrarFun VerPanel1 = new RegistrarFun();
        Panel.add(VerPanel1);
        VerPanel1.show();
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void BtneliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtneliminarActionPerformed
        eliminarPaciente();
    }//GEN-LAST:event_BtneliminarActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
       MostrarDatosPaciente();
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void BtneditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtneditarActionPerformed
        actualizardatos();
    }//GEN-LAST:event_BtneditarActionPerformed
    public void actualizardatos()
    {
     int fila = jTablaReg.getSelectedRow();
     
     int id = Integer.parseInt(this.jTablaReg.getValueAt(fila, 0).toString());  
     String nombres = jTablaReg.getValueAt(fila, 1).toString();
     String edad = jTablaReg.getValueAt(fila, 2).toString();
     String telefono = jTablaReg.getValueAt(fila, 3).toString();
     String tipoDeVacuna = jTablaReg.getValueAt(fila, 4).toString();
     String fechaPrimeraDosis = jTablaReg.getValueAt(fila, 5).toString();
     String fechaSegundaDosis = jTablaReg.getValueAt(fila, 6).toString();
     String grupo = jTablaReg.getValueAt(fila, 7).toString();
     if (fila < 1)
     {
      JOptionPane.showMessageDialog(null, "Seleccione la fila a modificar antes de presionar el boton de EDITAR");
     }
        try 
        {
            PreparedStatement actu=conex.con.prepareStatement("UPDATE paciente SET Nombres =`"+nombres+"`, Edad =`"+edad+"`, Telefono =`"+telefono+"`, TipoDeVacuna =`"+tipoDeVacuna+"`, FechaPrimeraDosis =`"+fechaPrimeraDosis+"`, FechaSegundaDosis =`"+fechaSegundaDosis+"`, Grupo =`"+grupo+"` WHERE IdPaciente =`"+id+"`");
            actu.executeUpdate();
        } 
        catch (SQLException e4) 
        {
            JOptionPane.showMessageDialog(null, e4 + "Error al actualizar");
        }
         
    }
    public void eliminarPaciente()
    {
     int fila = jTablaReg.getSelectedRow();
     String valor = jTablaReg.getValueAt(fila, 0).toString();
        try 
        {
           PreparedStatement elimi=conex.con.prepareStatement("DELETE FROM paciente WHERE IdPaciente=`"+valor+"`");
           elimi.executeUpdate();
        } 
        catch (SQLException e3) 
        {
            JOptionPane.showMessageDialog(null, e3 + "Error al eliminar el PACIENTE");
        }
    }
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
            java.util.logging.Logger.getLogger(MenuAdm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuAdm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuAdm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuAdm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MenuAdm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JButton Btneditar;
    public static javax.swing.JButton Btneliminar;
    public static javax.swing.JMenu Menu1;
    public static javax.swing.JMenu Menu2;
    public static javax.swing.JMenu Menu3;
    public static javax.swing.JMenuBar MenuAdm;
    public static javax.swing.JMenuItem OPregistrar;
    public static javax.swing.JPanel Panel;
    public static javax.swing.JButton jBotonReg4;
    public static javax.swing.JButton jBotonSalir5;
    public static javax.swing.JButton jButton1;
    public static javax.swing.JButton jButton2;
    public static javax.swing.JLabel jLabefondo5;
    public static javax.swing.JMenuItem jMenuItem1;
    public static javax.swing.JMenuItem jMenuItem2;
    public static javax.swing.JScrollPane jScrollPane2;
    public static javax.swing.JTable jTablaReg;
    // End of variables declaration//GEN-END:variables
}
