package org.example.cookiesauthendication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

@SpringBootApplication
public class CookiesAuthendicationApplication {

    public static void main(String[] args)
    {

        // Create Frame
//        JFrame frame = new JFrame("Login");
//        frame.setSize(350, 200);
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setLocationRelativeTo(null); // center screen
//
//        // Create Panel
//        JPanel panel = new JPanel();
//        panel.setLayout(new GridLayout(3, 2, 10, 10));
//        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
//
//        // Components
//        JLabel userLabel = new JLabel("Username:");
//        JTextField userText = new JTextField();
//
//        JLabel passLabel = new JLabel("Password:");
//        JPasswordField passText = new JPasswordField();
//
//        JButton loginButton = new JButton("Login");
//
//        // Add components
//        panel.add(userLabel);
//        panel.add(userText);
//        panel.add(passLabel);
//        panel.add(passText);
//        panel.add(new JLabel()); // empty space
//        panel.add(loginButton);
//
//        // Button action
//        loginButton.addActionListener(e -> {
//            String username = userText.getText();
//            String password = new String(passText.getPassword());
//
//            if (username.isEmpty() || password.isEmpty()) {
//                JOptionPane.showMessageDialog(frame,
//                        "Please enter username and password",
//                        "Error",
//                        JOptionPane.ERROR_MESSAGE);
//            } else {
//                JOptionPane.showMessageDialog(frame,
//                        "Username: " + username + "\nPassword: " + password,
//                        "Login Clicked",
//                        JOptionPane.INFORMATION_MESSAGE);
//            }
//        });
//
//        frame.add(panel);
//        frame.setVisible(true);
        SpringApplication.run(CookiesAuthendicationApplication.class, args);
    }

}
