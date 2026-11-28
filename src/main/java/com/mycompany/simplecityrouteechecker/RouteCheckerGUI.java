/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simplecityrouteechecker;

/**
 *
 * @author sival
 */



import javax.swing.*;
import java.awt.*;

public class RouteCheckerGUI extends JFrame {

    private Graph graph;

    private JTextField cityInput;

    private JComboBox<String> roadCity1;
    private JComboBox<String> roadCity2;

    private JComboBox<String> startCity;
    private JComboBox<String> destinationCity;

    private JTextArea output;

    public RouteCheckerGUI() {

        graph = new Graph();

        setTitle("Simple City Route Checker");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "SIMPLE CITY ROUTE CHECKER",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        add(heading, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(4, 1, 10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        );

        // Add City Panel

        JPanel cityPanel = new JPanel(new FlowLayout());

        cityPanel.setBorder(
                BorderFactory.createTitledBorder("Add City")
        );

        cityInput = new JTextField(15);

        JButton addCityButton = new JButton("Add City");

        cityPanel.add(new JLabel("City Name:"));
        cityPanel.add(cityInput);
        cityPanel.add(addCityButton);

        mainPanel.add(cityPanel);

        // Add Road Panel

        JPanel roadPanel = new JPanel(new FlowLayout());

        roadPanel.setBorder(
                BorderFactory.createTitledBorder("Add Road")
        );

        roadCity1 = new JComboBox<>();
        roadCity2 = new JComboBox<>();

        JButton addRoadButton = new JButton("Add Road");

        roadPanel.add(new JLabel("City 1:"));
        roadPanel.add(roadCity1);

        roadPanel.add(new JLabel("City 2:"));
        roadPanel.add(roadCity2);

        roadPanel.add(addRoadButton);

        mainPanel.add(roadPanel);

        // Route Search Panel

        JPanel searchPanel = new JPanel(new FlowLayout());

        searchPanel.setBorder(
                BorderFactory.createTitledBorder("Find Route")
        );

        startCity = new JComboBox<>();
        destinationCity = new JComboBox<>();

        JButton bfsButton = new JButton("Find Route BFS");
        JButton dfsButton = new JButton("Find Route DFS");

        searchPanel.add(new JLabel("Start City:"));
        searchPanel.add(startCity);

        searchPanel.add(new JLabel("Destination:"));
        searchPanel.add(destinationCity);

        searchPanel.add(bfsButton);
        searchPanel.add(dfsButton);

        mainPanel.add(searchPanel);

        // Display Cities Panel

        JPanel displayPanel = new JPanel(new FlowLayout());

        JButton displayButton =
                new JButton("Display All Cities");

        JButton clearButton =
                new JButton("Clear Output");

        displayPanel.add(displayButton);
        displayPanel.add(clearButton);

        mainPanel.add(displayPanel);

        add(mainPanel, BorderLayout.CENTER);

        // Output Area

        output = new JTextArea(8, 40);

        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(output);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Results")
        );

        add(scrollPane, BorderLayout.SOUTH);

        // Add City Action

        addCityButton.addActionListener(e -> {

            String name = cityInput.getText().trim();

            if (graph.addCity(name)) {

                output.append("City added: " + name + "\n");

                cityInput.setText("");

                refreshCityLists();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid city name, duplicate city or city limit reached!"
                );
            }
        });

        // Add Road Action

        addRoadButton.addActionListener(e -> {

            String city1 = (String) roadCity1.getSelectedItem();
            String city2 = (String) roadCity2.getSelectedItem();

            if (city1 == null || city2 == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please add at least two cities!"
                );

                return;
            }

            if (graph.addRoad(city1, city2)) {

                output.append(
                        "Road added: " + city1
                        + " <--> " + city2 + "\n"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Cannot add this road!"
                );
            }
        });

        // BFS Action

        bfsButton.addActionListener(e -> {

            String start =
                    (String) startCity.getSelectedItem();

            String end =
                    (String) destinationCity.getSelectedItem();

            if (start == null || end == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please add cities first!"
                );

                return;
            }

            output.append("\n" +
                    BFS.findPath(graph, start, end) + "\n");
        });

        // DFS Action

        dfsButton.addActionListener(e -> {

            String start =
                    (String) startCity.getSelectedItem();

            String end =
                    (String) destinationCity.getSelectedItem();

            if (start == null || end == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please add cities first!"
                );

                return;
            }

            output.append("\n" +
                    DFS.findPath(graph, start, end) + "\n");
        });

        // Display Cities Action

        displayButton.addActionListener(e -> {

            output.append("\nALL CITIES:\n");

            String[] cities = graph.getAllCities();

            if (cities.length == 0) {
                output.append("No cities available.\n");
            }

            for (String city : cities) {
                output.append("- " + city + "\n");
            }
        });

        // Clear Output Action

        clearButton.addActionListener(e -> {
            output.setText("");
        });
    }

    private void refreshCityLists() {

        String[] cities = graph.getAllCities();

        roadCity1.removeAllItems();
        roadCity2.removeAllItems();

        startCity.removeAllItems();
        destinationCity.removeAllItems();

        for (String city : cities) {

            roadCity1.addItem(city);
            roadCity2.addItem(city);

            startCity.addItem(city);
            destinationCity.addItem(city);
        }
    }
}
