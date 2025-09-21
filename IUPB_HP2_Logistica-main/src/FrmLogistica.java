import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

// CLASE BASE (sin cambios)
abstract class Envio {
    protected String codigo;
    protected String cliente;
    protected double peso;
    protected double distancia;

    public Envio(String codigo, String cliente, double peso, double distancia) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.peso = peso;
        this.distancia = distancia;
    }

    public String getCodigo() { return codigo; }
    public String getCliente() { return cliente; }
    public double getPeso() { return peso; }
    public double getDistancia() { return distancia; }

    public abstract double calcularTarifa();
}

// SUBCLASES (sin cambios)
class Terrestre extends Envio {
    public Terrestre(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return distancia * 1500 + peso * 2000;
    }
}

class Aereo extends Envio {
    public Aereo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return distancia * 5000 + peso * 4000;
    }
}

class Maritimo extends Envio {
    public Maritimo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return distancia * 800 + peso * 1000;
    }
}

// INTERFAZ GRÁFICA MODIFICADA
public class FrmLogistica extends JFrame {

    public String[] encabezados = new String[] { "Código", "Cliente", "Peso", "Distancia", "Tipo", "Costo" };

    private JTable tblEnvios;
    private JPanel pnlEditarEnvio;
    private JPanel pnlEliminarEnvio; // Nuevo panel para eliminar envíos

    private JTextField txtNumero, txtCliente, txtPeso, txtDistancia;
    private JTextField txtCodigoEliminar; // Campo para código a eliminar
    private JComboBox cmbTipoEnvio;

    public FrmLogistica() {
        setSize(600, 400);
        setTitle("Operador Logístico");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        JToolBar tbLogistica = new JToolBar();
        
        JButton btnAgregarEnvio = new JButton();
        btnAgregarEnvio.setIcon(new ImageIcon(getClass().getResource("/iconos/AgregarEnvio.png")));
        btnAgregarEnvio.setToolTipText("Agregar Envío");
        btnAgregarEnvio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                agregarEnvio();
            }
        });
        tbLogistica.add(btnAgregarEnvio);

        JButton btnQuitarEnvio = new JButton();
        btnQuitarEnvio.setIcon(new ImageIcon(getClass().getResource("/iconos/QuitarEnvio.png")));
        btnQuitarEnvio.setToolTipText("Eliminar Envío por Código");
        btnQuitarEnvio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                eliminarEnvio();
            }
        });
        tbLogistica.add(btnQuitarEnvio);

        JPanel pnlEnvios = new JPanel();
        pnlEnvios.setLayout(new BoxLayout(pnlEnvios, BoxLayout.Y_AXIS));
        pnlEditarEnvio = new JPanel();
        pnlEditarEnvio.setPreferredSize(new Dimension(pnlEditarEnvio.getWidth(), 250));
        pnlEditarEnvio.setLayout(null);

        JLabel lblNumero = new JLabel("Número");
        lblNumero.setBounds(10, 10, 100, 25);
        pnlEditarEnvio.add(lblNumero);

        txtNumero = new JTextField();
        txtNumero.setBounds(110, 10, 100, 25);
        pnlEditarEnvio.add(txtNumero);

        JLabel lblCliente = new JLabel("Cliente");
        lblCliente.setBounds(10, 40, 100, 25);
        pnlEditarEnvio.add(lblCliente);

        txtCliente = new JTextField();
        txtCliente.setBounds(110, 40, 100, 25);
        pnlEditarEnvio.add(txtCliente);

        JLabel lblPeso = new JLabel("Peso (Kg)");
        lblPeso.setBounds(10, 70, 100, 25);
        pnlEditarEnvio.add(lblPeso);

        txtPeso = new JTextField();
        txtPeso.setBounds(110, 70, 100, 25);
        pnlEditarEnvio.add(txtPeso);

        JLabel lblTipo = new JLabel("Tipo");
        lblTipo.setBounds(220, 10, 100, 25);
        pnlEditarEnvio.add(lblTipo);

        cmbTipoEnvio = new JComboBox();
        cmbTipoEnvio.setBounds(320, 10, 100, 25);
        String[] opciones = new String[] { "Terrestre", "Aéreo", "Marítimo" };
        DefaultComboBoxModel mdlTipoEnvio = new DefaultComboBoxModel(opciones);
        cmbTipoEnvio.setModel(mdlTipoEnvio);
        pnlEditarEnvio.add(cmbTipoEnvio);

        JLabel lblDistancia = new JLabel("Distancia (Km)");
        lblDistancia.setBounds(220, 40, 100, 25);
        pnlEditarEnvio.add(lblDistancia);

        txtDistancia = new JTextField();
        txtDistancia.setBounds(320, 40, 100, 25);
        pnlEditarEnvio.add(txtDistancia);

        JButton btnGuardarEnvio = new JButton("Guardar");
        btnGuardarEnvio.setBounds(220, 70, 100, 25);
        btnGuardarEnvio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                guardarEnvio();
            }
        });
        pnlEditarEnvio.add(btnGuardarEnvio);

        JButton btnCancelarEnvio = new JButton("Cancelar");
        btnCancelarEnvio.setBounds(320, 70, 100, 25);
        btnCancelarEnvio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                cancelarEnvio();
            }
        });
        pnlEditarEnvio.add(btnCancelarEnvio);

        pnlEditarEnvio.setVisible(false);
        pnlEliminarEnvio = new JPanel();
        pnlEliminarEnvio.setPreferredSize(new Dimension(pnlEliminarEnvio.getWidth(), 70));
        pnlEliminarEnvio.setLayout(null);

        JLabel lblCodigoEliminar = new JLabel("Código a eliminar:");
        lblCodigoEliminar.setBounds(10, 10, 120, 25);
        pnlEliminarEnvio.add(lblCodigoEliminar);

        txtCodigoEliminar = new JTextField();
        txtCodigoEliminar.setBounds(140, 10, 100, 25);
        pnlEliminarEnvio.add(txtCodigoEliminar);

        JButton btnConfirmarEliminar = new JButton("Eliminar");
        btnConfirmarEliminar.setBounds(250, 10, 100, 25);
        btnConfirmarEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                confirmarEliminacion();
            }
        });
        pnlEliminarEnvio.add(btnConfirmarEliminar);

        JButton btnCancelarEliminar = new JButton("Cancelar");
        btnCancelarEliminar.setBounds(360, 10, 100, 25);
        btnCancelarEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                cancelarEliminacion();
            }
        });
        pnlEliminarEnvio.add(btnCancelarEliminar);

        pnlEliminarEnvio.setVisible(false);

        // Tabla de envíos
        tblEnvios = new JTable();
        JScrollPane spListaEnvios = new JScrollPane(tblEnvios);

        DefaultTableModel dtm = new DefaultTableModel(null, encabezados);
        tblEnvios.setModel(dtm);

        pnlEnvios.add(pnlEditarEnvio);
        pnlEnvios.add(pnlEliminarEnvio);
        pnlEnvios.add(spListaEnvios);

        JScrollPane spEnvios = new JScrollPane(pnlEnvios);
        spEnvios.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        getContentPane().add(tbLogistica, BorderLayout.NORTH);
        getContentPane().add(pnlEnvios, BorderLayout.CENTER);
    }

    // MÉTODOS
    public void agregarEnvio() {
        if (pnlEliminarEnvio.isVisible()) {
            pnlEliminarEnvio.setVisible(false);
        }
        pnlEditarEnvio.setVisible(true);
    }

    public void eliminarEnvio() {
        // Ocultar panel de agregar si está visible
        if (pnlEditarEnvio.isVisible()) {
            pnlEditarEnvio.setVisible(false);
        }
        pnlEliminarEnvio.setVisible(true);
    }

    public void confirmarEliminacion() {
        String codigo = txtCodigoEliminar.getText().trim();
        
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un código para eliminar", 
                                         "Código vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        DefaultTableModel model = (DefaultTableModel) tblEnvios.getModel();
        boolean encontrado = false;
        
        for (int i = 0; i < model.getRowCount(); i++) {
            String codigoEnTabla = model.getValueAt(i, 0).toString();
            if (codigoEnTabla.equals(codigo)) {
                model.removeRow(i);
                encontrado = true;
                JOptionPane.showMessageDialog(this, "Envío con código " + codigo + " eliminado correctamente", 
                                             "Eliminación exitosa", JOptionPane.INFORMATION_MESSAGE);
                break;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(this, "No se encontró ningún envío con el código: " + codigo, 
                                         "Código no encontrado", JOptionPane.ERROR_MESSAGE);
        }
        txtCodigoEliminar.setText("");
        pnlEliminarEnvio.setVisible(false);
    }

    public void cancelarEliminacion() {
        txtCodigoEliminar.setText("");
        pnlEliminarEnvio.setVisible(false);
    }

    public void guardarEnvio() {
        String codigo = txtNumero.getText();
            String cliente = txtCliente.getText();
            double peso = Double.parseDouble(txtPeso.getText());
            double distancia = Double.parseDouble(txtDistancia.getText());
            String tipo = cmbTipoEnvio.getSelectedItem().toString();

            Envio envio = null;
            switch (tipo) {
                case "Terrestre":
                    envio = new Terrestre(codigo, cliente, peso, distancia);
                    break;
                case "Aéreo":
                    envio = new Aereo(codigo, cliente, peso, distancia);
                    break;
                case "Marítimo":
                    envio = new Maritimo(codigo, cliente, peso, distancia);
                    break;
            }

            if (envio != null) {
                double costo = envio.calcularTarifa();

                DefaultTableModel model = (DefaultTableModel) tblEnvios.getModel();
                model.addRow(new Object[] {
                    envio.getCodigo(),
                    envio.getCliente(),
                    envio.getPeso(),
                    envio.getDistancia(),
                    tipo,
                    costo
                });
            }

            pnlEditarEnvio.setVisible(false);
            limpiarCampos();
        }

    public void cancelarEnvio() {
        pnlEditarEnvio.setVisible(false);
        limpiarCampos();
    }

    private void limpiarCampos() {
        txtNumero.setText("");
        txtCliente.setText("");
        txtPeso.setText("");
        txtDistancia.setText("");
        cmbTipoEnvio.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        FrmLogistica frame = new FrmLogistica();
        frame.setVisible(true);
    }
}