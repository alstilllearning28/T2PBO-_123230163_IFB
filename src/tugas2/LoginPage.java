/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas2;

import javax.swing.*; 
import java.awt.*;
import java.awt.event.*;


public class LoginPage extends JFrame {
    // Komponen
    JLabel lTitle = new JLabel("Selamat Datang");
    JLabel lSubTitle = new JLabel("Silakan masuk untuk melanjutkan.");
    JLabel lUsername = new JLabel("Username");
    JTextField fUsername = new JTextField();
    JLabel lPassword = new JLabel("Password");
    JPasswordField fPassword = new JPasswordField();
    JLabel lGender = new JLabel("Jenis Kelamin");
    JRadioButton rLaki = new JRadioButton("Laki-laki");
    JRadioButton rPerempuan = new JRadioButton("Perempuan");
    JButton bLogin = new JButton("Login");
    ButtonGroup groupGender = new ButtonGroup();

    public LoginPage() {
        setTitle("Login Page");
        setSize(450, 500);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel Header
        JPanel pHeader = new JPanel(new GridLayout(2, 1));
        lTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lSubTitle.setFont(new Font("Arial", Font.PLAIN, 14)); 
        lSubTitle.setHorizontalAlignment(SwingConstants.CENTER);
        pHeader.add(lTitle);
        pHeader.add(lSubTitle);
        pHeader.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        // Panel Form
        JPanel pForm = new JPanel(new GridLayout(7, 1, 5, 5));
        pForm.add(lUsername);
        pForm.add(fUsername);
        pForm.add(lPassword);
        pForm.add(fPassword);
        pForm.add(lGender);
        
        JPanel pRadio = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 0));
        groupGender.add(rLaki);
        groupGender.add(rPerempuan);
        pRadio.add(rLaki);
        pRadio.add(rPerempuan);
        pForm.add(pRadio);
        pForm.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        // Panel Tombol
        JPanel pFooter = new JPanel(new GridLayout(1, 1));
        pFooter.add(bLogin);
        pFooter.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        add(pHeader, BorderLayout.NORTH);
        add(pForm, BorderLayout.CENTER);
        add(pFooter, BorderLayout.SOUTH);

        // Event Handling
        bLogin.addActionListener(e -> {
            String user = fUsername.getText();
            String pass = new String(fPassword.getPassword());
            String panggilan = rLaki.isSelected() ? "Mr. " : "Mrs. ";

            if (pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Password tidak boleh kosong!", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!rLaki.isSelected() && !rPerempuan.isSelected()) {
                JOptionPane.showMessageDialog(this, "Pilih jenis kelamin!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
               
                MainPage hitung = new MainPage(user, panggilan);
                hitung.setVisible(true);
                this.dispose(); 
            }
        });
    }
}
