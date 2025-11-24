import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel main;
    private JSpinner spId;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JButton btnAgregar;
    private JList lstProductos;
    private JList listOrdenar;
    private JButton btnPrecio;
    private JButton btnID;
    private JTextField textBuscar;
    private JButton btnBuscarNombre;
    private JButton btnBuscarID;
    private JTextArea txtRespuesta;

    InventarioProductos inventario = new InventarioProductos();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public void fillJlist(JList list){
        DefaultListModel dlm = new DefaultListModel<>();
        for (Producto p : inventario.getInventario()){
            dlm.addElement(p);
        }
        list.setModel(dlm);
    }

    public Ventana() {
        SpinnerNumberModel snm = new SpinnerNumberModel(6,6,100,1);
        spId.setModel(snm);

        inventario.setDefault();
        fillJlist(lstProductos);
        fillJlist(listOrdenar);


        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = (int) spId.getValue();
                String nombre = txtNombre.getText();
                double precio = Double.parseDouble(txtPrecio.getText());
                Producto producto = new Producto(id, nombre, precio);
                if (inventario.checkId(producto)){
                    inventario.addProduct(producto);
                    JOptionPane.showMessageDialog(null, "Producto agregado.");
                    fillJlist(lstProductos);
                    fillJlist(listOrdenar);
                } else {
                    JOptionPane.showMessageDialog(null, "Ese ID ya existe.");
                }
            }
        });

        btnPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.ordenarPrecio();
                fillJlist(listOrdenar);
            }
        });
        btnID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.ordenarID();
                fillJlist(listOrdenar);
            }
        });

        btnBuscarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id= Integer.parseInt(textBuscar.getText());
                String busqueda = inventario.busqueda(id);
                if (busqueda.isEmpty()){
                    JOptionPane.showMessageDialog(null,"No se ha encontrado un producto con ese ID");
                } else txtRespuesta.setText(busqueda);

            }
        });

        btnBuscarNombre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre= textBuscar.getText();
                Producto aux = inventario.searchByName(nombre);
                if (inventario.searchByName(nombre)==null){
                    JOptionPane.showMessageDialog(null, "No se ha encontrado un producto con ese nombre");
                }
                txtRespuesta.setText(inventario.searchByName(nombre).toString());
            }
        });
    }
}
