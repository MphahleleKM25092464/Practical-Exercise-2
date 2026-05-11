/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jsandwich1;
import javax.swing.*;
import java.awt.*;

public class JSandwich1 extends JFrame {
    
    // Prices arrays
    private double[] ingPrices = {10.00, 17.00, 20.50};
    private double[] brdPrices = {0.00, 1.00, 0.50};
    
   
    private JList<String> ingredientList = new JList<>(new String[]{"Chicken", "Roast Beef", "Veggie Patty"});
    private JList<String> breadList = new JList<>(new String[]{"White Bread", "Rye Bread", "Whole Wheat"});
    private JLabel priceLabel = new JLabel("Total Price: R0.00");

    public JSandwich1() {
        super("Sublime Sandwich Shop");
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));

        
        ingredientList.addListSelectionListener(e -> calculateTotal());
        breadList.addListSelectionListener(e -> calculateTotal());

     
        add(new JLabel("Welcome to Sublime Sandwich Shop!"));
        System.out.println("");
        add(new JLabel("Select Main Ingredient:"));
        add(new JScrollPane(ingredientList)); 
        add(new JLabel("Select Bread Type:"));
        add(new JScrollPane(breadList));
        add(priceLabel);
        
     
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(260, 350); 
        setVisible(true);
    }

 
    private void calculateTotal() {
        int i = ingredientList.getSelectedIndex();
        int b = breadList.getSelectedIndex();

       
        if (i >= 0 && b >= 0) {
            priceLabel.setText(String.format("Total Price: R%.2f", ingPrices[i] + brdPrices[b]));
        }
    }

    public static void main(String[] args) {
        new JSandwich1(); 
    }
}