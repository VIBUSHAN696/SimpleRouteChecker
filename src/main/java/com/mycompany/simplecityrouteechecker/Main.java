/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.simplecityrouteechecker;

/**
 *
 * @author sival
 */


import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            RouteCheckerGUI gui = new RouteCheckerGUI();

            gui.setVisible(true);

        });
    }
}

