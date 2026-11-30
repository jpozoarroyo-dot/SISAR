/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Principal;
import Gestion.GestorCitas;
import Gestion.GestorPacientes;
import MisClases.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import MisClases.AtencionMedica;

public class VentanaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());
    private final GestorPacientes gPacientes = GestorPacientes.getInstance();
    private final GestorCitas gCitas = GestorCitas.getInstance();


    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnBuscarPaciente = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        txtDni = new javax.swing.JTextField();
        txtEdad = new javax.swing.JTextField();
        txtDireccion = new javax.swing.JTextField();
        txtMotivoIngreso = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblPaciente = new javax.swing.JTable();
        btnRegistrarPaciente = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        txtBuscarPaciente = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscarPaciente1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        txtDniCita = new javax.swing.JTextField();
        btnAgendarCita = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtHora = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtCodigoCita = new javax.swing.JTextField();
        btnAtenderCita = new javax.swing.JButton();
        btnCancelarCita = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblCitas = new javax.swing.JTable();
        btnReprogramar = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        txtCodigoCitaTriaje = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtMotivo = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtPeso = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtTalla = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txtPresion = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        cbPrioridad = new javax.swing.JComboBox<>();
        btnGuardarTriaje = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblTriaje = new javax.swing.JTable();
        jTextField1 = new javax.swing.JTextField();
        jButton8 = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        txtCodigoCitaAtencion = new javax.swing.JTextField();
        txtDiagnostico = new javax.swing.JTextField();
        txtTratamiento = new javax.swing.JTextField();
        cbDestino = new javax.swing.JComboBox<>();
        btnRegistrarAtencion = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblAtencion = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        txtReporte = new javax.swing.JTextArea();
        btnGenerarReporte = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel2.setText("Datos del paciente");

        jLabel3.setText("Nombre:");

        jLabel4.setText("DNI:");

        jLabel5.setText("Edad :");

        jLabel6.setText("Direccion:");

        jLabel7.setText("Malestar:");

        txtNombres.addActionListener(this::txtNombresActionPerformed);

        txtEdad.addActionListener(this::txtEdadActionPerformed);

        tblPaciente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Nombre", "DNI", "Edad", "Direccion", "Malestar"
            }
        ));
        tblPaciente.setGridColor(new java.awt.Color(102, 102, 102));
        tblPaciente.setShowHorizontalLines(true);
        tblPaciente.setShowVerticalLines(true);
        jScrollPane2.setViewportView(tblPaciente);

        btnRegistrarPaciente.setText("Registrar");
        btnRegistrarPaciente.addActionListener(this::btnRegistrarPacienteActionPerformed);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        txtBuscarPaciente.setText("Buscar:");

        btnBuscarPaciente1.setText("Buscar");
        btnBuscarPaciente1.addActionListener(this::btnBuscarPaciente1ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(126, 126, 126)
                        .addComponent(txtBuscarPaciente)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBuscarPaciente1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel5)
                                            .addComponent(jLabel4)))))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel6))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 354, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtEdad, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 126, Short.MAX_VALUE)
                                .addComponent(txtDni, javax.swing.GroupLayout.Alignment.LEADING))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtMotivoIngreso, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(80, 80, 80)
                                .addComponent(btnRegistrarPaciente)
                                .addGap(29, 29, 29)
                                .addComponent(btnLimpiar))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(jLabel2))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(129, 129, 129)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnRegistrarPaciente)
                        .addComponent(btnLimpiar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtMotivoIngreso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscarPaciente1)
                            .addComponent(txtBuscarPaciente))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        btnBuscarPaciente.addTab("Paciente", jPanel1);

        jPanel2.setForeground(new java.awt.Color(204, 204, 204));

        jLabel9.setText("DNI Paciente:");

        btnAgendarCita.setText("Agendar Cita");
        btnAgendarCita.addActionListener(this::btnAgendarCitaActionPerformed);

        jLabel10.setText("Fecha:");

        jLabel11.setText("Hora:");

        jLabel12.setText("Codigo de Cita:");

        btnAtenderCita.setText("Atender");
        btnAtenderCita.addActionListener(this::btnAtenderCitaActionPerformed);

        btnCancelarCita.setText("Cancelar");
        btnCancelarCita.addActionListener(this::btnCancelarCitaActionPerformed);

        tblCitas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Codigo", "Paciente", "Fecha", "Hora", "Estado"
            }
        ));
        tblCitas.setGridColor(new java.awt.Color(153, 153, 153));
        tblCitas.setShowGrid(true);
        jScrollPane3.setViewportView(tblCitas);

        btnReprogramar.setText("Programar");
        btnReprogramar.addActionListener(this::btnReprogramarActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtDniCita, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel10)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(88, 88, 88)
                                        .addComponent(jLabel12)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtCodigoCita, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel11)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(txtHora, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(btnAtenderCita)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnCancelarCita)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnReprogramar))))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(btnAgendarCita))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 629, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(68, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtDniCita, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(txtHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addComponent(btnAgendarCita)
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtCodigoCita, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAtenderCita)
                    .addComponent(btnCancelarCita)
                    .addComponent(btnReprogramar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 65, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(64, 64, 64))
        );

        btnBuscarPaciente.addTab("Cita", jPanel2);

        jLabel13.setText("Codigo de la Cita:");

        jLabel14.setText("Motivo:");

        txtMotivo.addActionListener(this::txtMotivoActionPerformed);

        jLabel15.setText("Peso(Kg)");

        jLabel16.setText("Talla (m):");

        jLabel17.setText("Presion:");

        jLabel18.setText("Prioridad:");

        cbPrioridad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ROJO", "AMARILLO", "VERDE", "AZUL" }));
        cbPrioridad.addActionListener(this::cbPrioridadActionPerformed);

        btnGuardarTriaje.setText("Guardar Triaje");
        btnGuardarTriaje.addActionListener(this::btnGuardarTriajeActionPerformed);

        tblTriaje.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Codigo Cita", "Paciente", "Motivo", "Peso", "Talla", "Presion", "Prioridad"
            }
        ));
        tblTriaje.setGridColor(new java.awt.Color(153, 153, 153));
        tblTriaje.setShowHorizontalLines(true);
        tblTriaje.setShowVerticalLines(true);
        jScrollPane4.setViewportView(tblTriaje);

        jButton8.setText("🏥 Observaciones adicionales");
        jButton8.addActionListener(this::jButton8ActionPerformed);

        jLabel23.setForeground(new java.awt.Color(255, 51, 51));
        jLabel23.setText("🔴 ROJO - EMERGENCIA");

        jLabel25.setForeground(new java.awt.Color(255, 255, 0));
        jLabel25.setText("🟡 AMARILLO - URGENTE");

        jLabel26.setForeground(new java.awt.Color(0, 204, 51));
        jLabel26.setText("🟢 VERDE - MENOS URGENTE");

        jLabel27.setForeground(new java.awt.Color(0, 51, 204));
        jLabel27.setText("🔵 AZUL - NO URGENTE");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 564, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(25, 25, 25)
                                        .addComponent(jLabel15)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtPeso, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(9, 9, 9)
                                        .addComponent(jLabel16)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtTalla, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel17)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(txtPresion, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(15, 15, 15)
                                        .addComponent(jLabel14)))
                                .addGap(61, 61, 61)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel25)
                                    .addComponent(jLabel26)
                                    .addComponent(jLabel27)
                                    .addComponent(jLabel23)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(22, 22, 22)
                                .addComponent(btnGuardarTriaje)))
                        .addContainerGap(50, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtCodigoCitaTriaje, javax.swing.GroupLayout.DEFAULT_SIZE, 104, Short.MAX_VALUE)
                            .addComponent(txtMotivo))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel18)
                        .addGap(26, 26, 26)
                        .addComponent(cbPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(txtCodigoCitaTriaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtMotivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14))
                        .addGap(21, 21, 21))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel25)
                        .addGap(9, 9, 9)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel15)
                        .addComponent(txtPeso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel16)
                        .addComponent(txtTalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel17)
                        .addComponent(txtPresion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel26))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel27)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addComponent(jButton8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGuardarTriaje))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

        btnBuscarPaciente.addTab("Triaje", jPanel3);

        jLabel19.setText("Codigo Cita:");

        jLabel20.setText("Diagnostico:");

        jLabel21.setText("Tratamiento:");

        jLabel22.setText("Destino:");

        cbDestino.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Alta domiciliaria", "Observacion", "Hospitalizacion", "Referencia" }));

        btnRegistrarAtencion.setText("Registrar Atencion");
        btnRegistrarAtencion.addActionListener(this::btnRegistrarAtencionActionPerformed);

        tblAtencion.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Codigo Cita", "Paciente", "Diagnostico", "Tratamiento", "Destino", "Estado"
            }
        ));
        tblAtencion.setGridColor(new java.awt.Color(153, 153, 153));
        tblAtencion.setSelectionBackground(new java.awt.Color(153, 153, 153));
        tblAtencion.setShowHorizontalLines(true);
        tblAtencion.setShowVerticalLines(true);
        jScrollPane5.setViewportView(tblAtencion);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(89, 89, 89)
                        .addComponent(jLabel22)
                        .addGap(18, 18, 18)
                        .addComponent(cbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 661, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel20)
                                        .addComponent(jLabel19))
                                    .addComponent(jLabel21))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtDiagnostico, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCodigoCitaAtencion, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTratamiento, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(71, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnRegistrarAtencion)
                .addGap(167, 167, 167))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(txtCodigoCitaAtencion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel20)
                    .addComponent(txtDiagnostico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTratamiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel21))
                .addGap(34, 34, 34)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22)
                    .addComponent(cbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRegistrarAtencion)
                .addGap(37, 37, 37)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

        btnBuscarPaciente.addTab("Atencion Medica", jPanel4);

        txtReporte.setColumns(20);
        txtReporte.setRows(5);
        jScrollPane6.setViewportView(txtReporte);

        btnGenerarReporte.setText("Generar Reporte");
        btnGenerarReporte.addActionListener(this::btnGenerarReporteActionPerformed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane6, javax.swing.GroupLayout.DEFAULT_SIZE, 749, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(288, 288, 288)
                .addComponent(btnGenerarReporte)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addComponent(btnGenerarReporte)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        btnBuscarPaciente.addTab("Reporte", jPanel5);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("SISAR - Sistema de Salud Rural ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(225, 225, 225))
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnBuscarPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 761, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBuscarPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 426, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtEdadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEdadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEdadActionPerformed

    private void btnRegistrarPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarPacienteActionPerformed
        // TODO add your handling code here:

    String dni = txtDni.getText().trim();
    String nombres = txtNombres.getText().trim();
    String edadTexto = txtEdad.getText().trim();
    String direccion = txtDireccion.getText().trim();
    String motivo = txtMotivoIngreso.getText().trim();

    // Validar campos obligatorios
    if (dni.isEmpty() || nombres.isEmpty() || edadTexto.isEmpty()
            || direccion.isEmpty() || motivo.isEmpty()) {

        JOptionPane.showMessageDialog(this,
                "Completa todos los campos.");
        return;
    }

    // Validar DNI: exactamente 8 números
    if (!dni.matches("\\d{8}")) {
        JOptionPane.showMessageDialog(this,
                "El DNI debe contener exactamente 8 números.");
        return;
    }

    try {

        int edad = Integer.parseInt(edadTexto);

        if (edad < 0 || edad > 120) {
            JOptionPane.showMessageDialog(this,
                    "Ingresa una edad válida entre 0 y 120.");
            return;
        }

        Paciente p = new Paciente("", dni, nombres,
                edad, direccion, motivo);

        if (gPacientes.registrarPaciente(p) != null) {

            DefaultTableModel mod = new DefaultTableModel(
                    new String[]{"Nombre", "DNI", "Edad", "Dirección", "Malestar"}, 0
            );

            gPacientes.getPacientes().forEach(pac ->
                    mod.addRow(new Object[]{
                        pac.getNombre(),
                        pac.getDni(),
                        pac.getEdad(),
                        pac.getDireccion(),
                        pac.getMotivoIngreso()
                    })
            );

            tblPaciente.setModel(mod);
            btnLimpiar.doClick();

            JOptionPane.showMessageDialog(this,
                    "Paciente registrado correctamente.");

        } else {

            JOptionPane.showMessageDialog(this,
                    "El DNI ya existe.");
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "La edad debe ser un número entero.");

}
    }//GEN-LAST:event_btnRegistrarPacienteActionPerformed

    private void txtNombresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombresActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
txtNombres.setText("");
txtDni.setText("");
txtEdad.setText("");
txtDireccion.setText("");
txtMotivoIngreso.setText("");

        
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnBuscarPaciente1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarPaciente1ActionPerformed
    DefaultTableModel mod = new DefaultTableModel(new String[]{"Nombre", "DNI", "Edad", "Direccion", "Malestar"}, 0);
gPacientes.buscarPorTexto(txtBuscar.getText().trim()).forEach(pac -> 
    mod.addRow(new Object[]{pac.getNombre(), pac.getDni(), pac.getEdad(), pac.getDireccion(), pac.getMotivoIngreso()})
);
tblPaciente.setModel(mod);

    }//GEN-LAST:event_btnBuscarPaciente1ActionPerformed

    private void btnAtenderCitaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtenderCitaActionPerformed
       

    String codigo = txtCodigoCita.getText().trim();

    if (codigo.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Ingresa el código de la cita.");
        return;
    }

    Cita c = gCitas.buscarCita(codigo);

    if (c == null) {
        JOptionPane.showMessageDialog(this, "Código de cita no encontrado.");
        return;
    }

    if (c.getEstado() == EstadoCita.CANCELADA) {
        JOptionPane.showMessageDialog(this, "No puedes atender una cita cancelada.");
        return;
    }

    if (c.getEstado() == EstadoCita.ATENDIDA) {
        JOptionPane.showMessageDialog(this, "Esta cita ya fue atendida.");
        return;
    }

    txtCodigoCitaAtencion.setText(c.getCodigo());

    btnBuscarPaciente.setSelectedIndex(3);

    JOptionPane.showMessageDialog(this, "Cita seleccionada. Completa los datos de atención.");

   

    }//GEN-LAST:event_btnAtenderCitaActionPerformed

    private void btnAgendarCitaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgendarCitaActionPerformed
 

    String dni = txtDniCita.getText().trim();
    String fecha = txtFecha.getText().trim();
    String hora = txtHora.getText().trim();

    // Validar campos vacíos
    if (dni.isEmpty() || fecha.isEmpty() || hora.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Completa el DNI, la fecha y la hora.");
        return;
    }

    // Buscar al paciente
    Paciente pac = gPacientes.buscarPorDni(dni);

    if (pac == null) {
        JOptionPane.showMessageDialog(this,
                "Paciente no encontrado. Regístralo primero.");
        return;
    }

    // Registrar la cita
    String codigo = gCitas.generarCodigo();

    Cita nuevaCita = new Cita(codigo, pac, fecha, hora);
    gCitas.registrarCita(nuevaCita);

    // Actualizar la tabla
    DefaultTableModel mod = new DefaultTableModel(
            new String[]{"Código", "Paciente", "Fecha", "Hora", "Estado"}, 0
    );

    gCitas.getCitas().forEach(c ->
            mod.addRow(new Object[]{
                c.getCodigo(),
                c.getPaciente().getNombre(),
                c.getFecha(),
                c.getHora(),
                c.getEstado()
            })
    );

    tblCitas.setModel(mod);

    txtDniCita.setText("");
    txtFecha.setText("");
    txtHora.setText("");

    JOptionPane.showMessageDialog(this,
            "Cita agendada correctamente. Código: " + codigo);



    }//GEN-LAST:event_btnAgendarCitaActionPerformed

    private void btnCancelarCitaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarCitaActionPerformed
       

    String codigo = txtCodigoCita.getText().trim();

    if (codigo.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Ingresa el código de la cita.");
        return;
    }

    Cita c = gCitas.buscarCita(codigo);

    if (c == null) {
        JOptionPane.showMessageDialog(this, "Código de cita no encontrado.");
        return;
    }

    if (c.getEstado() == EstadoCita.ATENDIDA) {
        JOptionPane.showMessageDialog(this, "No puedes cancelar una cita atendida.");
        return;
    }

    if (c.getEstado() == EstadoCita.CANCELADA) {
        JOptionPane.showMessageDialog(this, "Esta cita ya está cancelada.");
        return;
    }

    c.setEstado(EstadoCita.CANCELADA);

    DefaultTableModel mod = new DefaultTableModel(
        new String[]{"Código", "Paciente", "Fecha", "Hora", "Estado"}, 0
    );

    gCitas.getCitas().forEach(cita ->
        mod.addRow(new Object[]{
            cita.getCodigo(),
            cita.getPaciente().getNombre(),
            cita.getFecha(),
            cita.getHora(),
            cita.getEstado()
        })
    );

    tblCitas.setModel(mod);
    txtCodigoCita.setText("");

    JOptionPane.showMessageDialog(this, "Cita cancelada correctamente.");


    }//GEN-LAST:event_btnCancelarCitaActionPerformed

    private void cbPrioridadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbPrioridadActionPerformed
     
    }//GEN-LAST:event_cbPrioridadActionPerformed

    private void btnGuardarTriajeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarTriajeActionPerformed
       
        try {
    String codCita = txtCodigoCitaTriaje.getText().trim();
    Cita c = gCitas.buscarCita(codCita);

    if (c != null) {
        String motivo = txtMotivo.getText().trim();
        double peso = Double.parseDouble(txtPeso.getText().trim());
        double talla = Double.parseDouble(txtTalla.getText().trim());
        String presion = txtPresion.getText().trim();
        String prioridad = cbPrioridad.getSelectedItem().toString();

        c.asignarTriaje(motivo, peso, talla, presion, prioridad);

        DefaultTableModel mod = new DefaultTableModel(
            new String[]{"Codigo Cita", "Paciente", "Motivo", "Peso", "Talla", "Presion", "Prioridad"}, 0
        );

        gCitas.getCitas().forEach(cita -> {
            if (cita.getTriaje() != null) {
                Triaje tr = cita.getTriaje();
                mod.addRow(new Object[]{
                    cita.getCodigo(),
                    cita.getPaciente().getNombre(),
                    tr.getMotivoConsulta(),
                    tr.getPeso(),
                    tr.getTalla(),
                    tr.getPresionArterial(),
                    tr.getPrioridad()
                });
            }
        });
        tblTriaje.setModel(mod);

        txtCodigoCitaTriaje.setText("");
        txtMotivo.setText("");
        txtPeso.setText("");
        txtTalla.setText("");
        txtPresion.setText("");
        cbPrioridad.setSelectedIndex(0);

        JOptionPane.showMessageDialog(this, "Triaje registrado. IMC: " + c.getTriaje().calcularIMC());
    } else {
        JOptionPane.showMessageDialog(this, "Código de cita no encontrado.");
    }
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "Verifica que Peso y Talla sean números válidos.");
}

    }//GEN-LAST:event_btnGuardarTriajeActionPerformed

    private void btnRegistrarAtencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarAtencionActionPerformed
        // TODO add your handling code here:
        String codCita = txtCodigoCitaAtencion.getText().trim();
Cita c = gCitas.buscarCita(codCita);

if (c != null) {
    if (c.getTriaje() == null) {
        JOptionPane.showMessageDialog(this, "El paciente aún no tiene triaje registrado.");
        return;
    }

    String diagnostico = txtDiagnostico.getText().trim();
    String tratamiento = txtTratamiento.getText().trim();
    String destino = cbDestino.getSelectedItem().toString();

    if (diagnostico.isEmpty() || tratamiento.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Completa el diagnóstico y el tratamiento.");
        return;
    }

    c.registrarAtencion(diagnostico, tratamiento, destino);

    DefaultTableModel mod = new DefaultTableModel(
        new String[]{"Codigo Cita", "Paciente", "Diagnostico", "Tratamiento", "Destino", "Estado"}, 0
    );

    gCitas.getCitas().forEach(cita -> {
        if (cita.getAtencion() != null) {
            AtencionMedica at = cita.getAtencion();
            mod.addRow(new Object[]{
                cita.getCodigo(),
                cita.getPaciente().getNombre(),
                at.getDiagnostico(),
                at.getTratamiento(),
                at.getDestino(),
                cita.getEstado()
            });
        }
    });
    tblAtencion.setModel(mod);

    txtCodigoCitaAtencion.setText("");
    txtDiagnostico.setText("");
    txtTratamiento.setText("");
    cbDestino.setSelectedIndex(0);

    JOptionPane.showMessageDialog(this, "Atención médica registrada.");
} else {
    JOptionPane.showMessageDialog(this, "Código de cita no encontrado.");
}

    }//GEN-LAST:event_btnRegistrarAtencionActionPerformed

    private void btnGenerarReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarReporteActionPerformed
        // TODO add your handling code here:
        StringBuilder sb = new StringBuilder();
sb.append("====================================================\n");
sb.append("       REPORTE GENERAL - SISAR (SALUD RURAL)        \n");
sb.append("====================================================\n\n");

// 1. Estadísticas de Pacientes
sb.append("--- RESUMEN DE PACIENTES ---\n");
sb.append("Total de pacientes registrados : ").append(gPacientes.cantidadPacientes()).append("\n");
sb.append("Promedio de edad de pacientes  : ").append(gPacientes.promedioEdad()).append(" años\n\n");

// 2. Estadísticas de Citas por Estado
sb.append("--- ESTADO DE CITAS ---\n");
sb.append("Total de citas registradas     : ").append(gCitas.cantidadCitas()).append("\n");
sb.append("  * Programadas                : ").append(gCitas.contarPorEstado(EstadoCita.PROGRAMADA)).append("\n");
sb.append("  * Atendidas                  : ").append(gCitas.contarPorEstado(EstadoCita.ATENDIDA)).append("\n");
sb.append("  * Canceladas                 : ").append(gCitas.contarPorEstado(EstadoCita.CANCELADA)).append("\n\n");

// 3. Estadísticas de Triaje por Prioridad
sb.append("--- PACIENTES POR PRIORIDAD (TRIAJE) ---\n");
sb.append("  * Prioridad ROJO             : ").append(gCitas.contarPorPrioridad("ROJO")).append("\n");
sb.append("  * Prioridad AMARILLO         : ").append(gCitas.contarPorPrioridad("AMARILLO")).append("\n");
sb.append("  * Prioridad VERDE            : ").append(gCitas.contarPorPrioridad("VERDE")).append("\n");
sb.append("  * Prioridad AZUL             : ").append(gCitas.contarPorPrioridad("AZUL")).append("\n\n");

// 4. Recaudación (aplicando el 50% de descuento rural a mayores de 60 años)
sb.append("--- RECAUDACIÓN TOTAL (Tarifa base S/ 30.00) ---\n");
sb.append(String.format("Total recaudado (citas atendidas): S/ %.2f\n", gCitas.totalRecaudado()));
sb.append("====================================================\n");

txtReporte.setText(sb.toString());

    }//GEN-LAST:event_btnGenerarReporteActionPerformed

    private void btnReprogramarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReprogramarActionPerformed
        // TODO add your handling code here:
        String codigo = txtCodigoCita.getText().trim();
String nuevaFecha = txtFecha.getText().trim();
String nuevaHora = txtHora.getText().trim();

if (codigo.isEmpty() || nuevaFecha.isEmpty() || nuevaHora.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Completa el código, la nueva fecha y la nueva hora.");
    return;
}

Cita c = gCitas.buscarCita(codigo);

if (c == null) {
    JOptionPane.showMessageDialog(this, "Cita no encontrada.");
    return;
}

if (c.getEstado() != EstadoCita.PROGRAMADA) {
    JOptionPane.showMessageDialog(this, "Solo puedes reprogramar citas pendientes.");
    return;
}

c.reprogramar(nuevaFecha, nuevaHora);

DefaultTableModel mod = new DefaultTableModel(
    new String[]{"Código", "Paciente", "Fecha", "Hora", "Estado"}, 0
);

gCitas.getCitas().forEach(cita ->
    mod.addRow(new Object[]{
        cita.getCodigo(),
        cita.getPaciente().getNombre(),
        cita.getFecha(),
        cita.getHora(),
        cita.getEstado()
    })
);

tblCitas.setModel(mod);

txtCodigoCita.setText("");
txtFecha.setText("");
txtHora.setText("");

JOptionPane.showMessageDialog(this, "Cita reprogramada correctamente.");
    }//GEN-LAST:event_btnReprogramarActionPerformed

    private void txtMotivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMotivoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMotivoActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
     
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgendarCita;
    private javax.swing.JButton btnAtenderCita;
    private javax.swing.JTabbedPane btnBuscarPaciente;
    private javax.swing.JButton btnBuscarPaciente1;
    private javax.swing.JButton btnCancelarCita;
    private javax.swing.JButton btnGenerarReporte;
    private javax.swing.JButton btnGuardarTriaje;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrarAtencion;
    private javax.swing.JButton btnRegistrarPaciente;
    private javax.swing.JButton btnReprogramar;
    private javax.swing.JComboBox<String> cbDestino;
    private javax.swing.JComboBox<String> cbPrioridad;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTable tblAtencion;
    private javax.swing.JTable tblCitas;
    private javax.swing.JTable tblPaciente;
    private javax.swing.JTable tblTriaje;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JLabel txtBuscarPaciente;
    private javax.swing.JTextField txtCodigoCita;
    private javax.swing.JTextField txtCodigoCitaAtencion;
    private javax.swing.JTextField txtCodigoCitaTriaje;
    private javax.swing.JTextField txtDiagnostico;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtDniCita;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtHora;
    private javax.swing.JTextField txtMotivo;
    private javax.swing.JTextField txtMotivoIngreso;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtPeso;
    private javax.swing.JTextField txtPresion;
    private javax.swing.JTextArea txtReporte;
    private javax.swing.JTextField txtTalla;
    private javax.swing.JTextField txtTratamiento;
    // End of variables declaration//GEN-END:variables

}