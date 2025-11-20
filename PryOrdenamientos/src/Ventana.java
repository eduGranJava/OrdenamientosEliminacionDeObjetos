import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private JPanel principal;
    private JList lstTaller;
    private JButton btnOrdenarCodigo;
    private JButton btnOrdenarPrecio;
    private JButton btnOrdenarCilindraje;
    private JButton btnEliminar;
    private JButton btnEliminarIndice;

    private Taller miTaller = new Taller();

    public void llenarJlist(){
        DefaultListModel dlm = new DefaultListModel();
        for(Motocicleta m:miTaller.getTaller()){
            dlm.addElement(m);
        }
        lstTaller.setModel(dlm);
    }

    public Ventana() {
        llenarJlist();
        btnOrdenarCodigo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarPorId();
                llenarJlist();
            }
        });
        btnOrdenarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarPorPrecio();
                llenarJlist();
            }
        });
        btnOrdenarCilindraje.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarPorCilindraje();
                llenarJlist();
            }
        });
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(lstTaller.getSelectedIndex()!=-1){
                    Motocicleta aux = (Motocicleta)lstTaller.getSelectedValue();
                    for(Motocicleta m:miTaller.getTaller()){
                        if(m.getCodigo()==aux.getCodigo()){
                            aux=m;
                        }
                    }
                    miTaller.getTaller().remove(aux);
                    llenarJlist();
                } else {
                    JOptionPane.showMessageDialog(null, "Seleccione un objeto de la lista");
                }
            }
        });
        btnEliminarIndice.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(lstTaller.getSelectedIndex()!=-1){
                    int indice = lstTaller.getSelectedIndex();
                    miTaller.getTaller().remove(indice);
                    llenarJlist();
                } else {
                    JOptionPane.showMessageDialog(null, "Seleccione un objeto de la lista");
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
