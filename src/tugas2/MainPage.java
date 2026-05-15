/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas2;

import javax.swing.*; 
import java.awt.*; 
import java.awt.event.*;

public class MainPage extends JFrame {
    JLabel lWelcome = new JLabel();
    JLabel lDesc = new JLabel("Tentukan panjang, lebar, dan tinggi untuk menghitung Balok");
    
    JTextField fPanjang = new JTextField();
    JTextField fLebar = new JTextField();
    JTextField fTinggi = new JTextField();
    
    JButton bHitung = new JButton("Hitung");
    JButton bReset = new JButton("Reset");
    
    JLabel vLuasP = new JLabel("[Hasil berupa angka]");
    JLabel vKelilingP = new JLabel("[Hasil berupa angka]");
    JLabel vVolumeB = new JLabel("[Hasil berupa angka]");
    JLabel vLuasPB = new JLabel("[Hasil berupa angka]");

    public MainPage(String username, String panggilan) {
        setTitle("Halaman Utama");
        setSize(500, 600);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        lWelcome.setText("Welcome, " + panggilan + username);
        lWelcome.setFont(new Font("Arial", Font.BOLD, 20));

        // Layouting Panel Atas
        JPanel pHeader = new JPanel(new GridLayout(2, 1));
        pHeader.add(lWelcome);
        pHeader.add(lDesc);
        pHeader.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        // Panel Input
        JPanel pInput = new JPanel(new GridLayout(3, 2, 10, 10));
        pInput.add(new JLabel("Panjang")); pInput.add(fPanjang);
        pInput.add(new JLabel("Lebar"));   pInput.add(fLebar);
        pInput.add(new JLabel("Tinggi"));  pInput.add(fTinggi);
        pInput.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));

        // Panel Tombol & Hasil (Digabung di Center)
        JPanel pCenter = new JPanel();
        pCenter.setLayout(new BoxLayout(pCenter, BoxLayout.Y_AXIS));
        
        JPanel pButtons = new JPanel(new GridLayout(2, 1, 5, 5));
        pButtons.add(bHitung); pButtons.add(bReset);
        
        JPanel pOutput = new JPanel(new GridLayout(5, 2, 5, 5));
        JLabel lHasil = new JLabel("Hasil");
        lHasil.setHorizontalAlignment(SwingConstants.CENTER);
        pOutput.add(new JLabel("")); pOutput.add(lHasil);
        pOutput.add(new JLabel("Luas Persegi")); pOutput.add(vLuasP);
        pOutput.add(new JLabel("Keliling Persegi")); pOutput.add(vKelilingP);
        pOutput.add(new JLabel("Volume Balok")); pOutput.add(vVolumeB);
        pOutput.add(new JLabel("Luas Permukaan Balok")); pOutput.add(vLuasPB);

        pCenter.add(pInput);
        pCenter.add(pButtons);
        pCenter.add(pOutput);
        pCenter.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));

        add(pHeader, BorderLayout.NORTH);
        add(pCenter, BorderLayout.CENTER);

        // Event Handling Hitung
        bHitung.addActionListener(e -> {
            try {
                double p = Double.parseDouble(fPanjang.getText());
                double l = Double.parseDouble(fLebar.getText());
                double t = Double.parseDouble(fTinggi.getText());

                vLuasP.setText(String.valueOf(p * l));
                vKelilingP.setText(String.valueOf(2 * (p + l)));
                vVolumeB.setText(String.valueOf(p * l * t));
                vLuasPB.setText(String.valueOf(2 * (p*l + p*t + l*t)));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Input harus angka!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Reset
        bReset.addActionListener(e -> {
            fPanjang.setText(""); fLebar.setText(""); fTinggi.setText("");
            vLuasP.setText("[Hasil berupa angka]");
            vKelilingP.setText("[Hasil berupa angka]");
            vVolumeB.setText("[Hasil berupa angka]");
            vLuasPB.setText("[Hasil berupa angka]");
        });

        setVisible(true);
    }
}
