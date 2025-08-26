import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.*;

class ManejoFacturas {
    private String numero;
    private String cliente;
    private double monto;
    public ManejoFacturas(String numero, String cliente, double monto) {
        this.numero = numero;
        this.cliente = cliente;
        this.monto = monto;
    }
    public String getNumero() {
        return numero;
    }
    public String getCliente() {
        return cliente;
    }
    public double getMonto() {
        return monto;
    }
    @Override public String toString() {
        return "Factura Nº: " + numero + " | Cliente: " + cliente + " | Total de la factura: $" + monto;
    }
}


public class SistemaFacturas extends JFrame {
    private ArrayList<ManejoFacturas> listaDeFacturas = new ArrayList<>();
    private static final String ARCHIVO = "facturas.txt";
    public SistemaFacturas() {
        setTitle("Sistema de Facturas - @JuanFco.Garcia");
        setSize(250, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1, 10, 20));

        JButton btnRegistro = new JButton("Registrar factura");
        JButton btnConsulta = new JButton("Consultar factura");
        JButton btnMostrar = new JButton("Mostrar todas las facturas");
        
        add(btnRegistro);
        add(btnConsulta);
        add(btnMostrar);
        
        btnRegistro.addActionListener(e -> registrarFactura());
        btnConsulta.addActionListener(e -> consultarFactura());
        btnMostrar.addActionListener(e -> guardarYMostrar());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void registrarFactura() {
        String numero = JOptionPane.showInputDialog(this, "Ingrese número de factura: ");
        String cliente = JOptionPane.showInputDialog(this, "Ingrese nombre del cliente: ");
        double monto = 0;

        try {
            monto = Double.parseDouble(JOptionPane.showInputDialog(this, "Ingrese el total de la factura: "));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número inválido, porfavor ingresar los datos correctos.");
            return;
        }

        ManejoFacturas factura = new ManejoFacturas(numero, cliente, monto);
        listaDeFacturas.add(factura);
        JOptionPane.showMessageDialog(this, "Factura registrada correctamente.");
    }

    private void consultarFactura() {
        String numero = JOptionPane.showInputDialog(this, "Ingrese número de factura a consultar:");
        boolean encontrada = false;

        for (ManejoFacturas f : listaDeFacturas) {
            if (f.getNumero().equals(numero)) {
                JOptionPane.showMessageDialog(this, f.toString());
                encontrada = true;
                break;
            }
        }
        if (!encontrada) {
            JOptionPane.showMessageDialog(this, "La factura no se encuentra registrada, pruebe con otra consulta");
        }
    }

    private void guardarYMostrar() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (ManejoFacturas f : listaDeFacturas) {
                bw.write(f.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar en archivo.");
            return;
        }

        // Muestra el contenido del archivo
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                sb.append(linea).append("\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al leer archivo.");
            return;
        }
        // Despliega un nuevo cuadro de texto con la información solicitada
        JTextArea area = new JTextArea(sb.toString(), 10, 30);
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Facturas Registradas", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SistemaFacturas::new);
    }
}
