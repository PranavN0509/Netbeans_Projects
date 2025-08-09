// Java program to convert from 
// rupee to the dollar and vice-versa 
// using Java Swing 

import javax.swing.*; 
import java.awt.*; 
import java.awt.event.*;
public class Currency{
	// Function to convert from rupee 
    // to the dollar and vice-versa 
    // using Java Swing 
    public static void converter() 
    { 
  
        // Creating a new frame using JFrame 
        JFrame f = new JFrame("Currency Converter");
        
        // Creating two labels 
        JLabel l1, l2,l3,l4,l5,l6; 
  
        // Creating two text fields. 
        // One for rupee and one for 
        // the dollar 
        JTextField t1,t2,t3,t4,t5,t6; 
  
        // Creating three buttons 
        JButton b1, b2, b3,b4,b5; 
  
        // Naming the labels and setting 
        // the bounds for the labels 
        l1 = new JLabel("Rupees:"); 
        l1.setBounds(50, 40, 60, 40); 
        l2 = new JLabel("Dollars:"); 
        l2.setBounds(450, 40, 60, 40); 
        l3= new JLabel("Francs:");
        l3.setBounds(450,90,60,40);
        l4= new JLabel("Euros:");
        l4.setBounds(450,140,60,40);
        l5= new JLabel("Dhiram:");
        l5.setBounds(450,190,60,40);
        l6= new JLabel("Baht:");
        l6.setBounds(450,240,60,40);
       
        
  
        // Initializing the text fields with 
        // 0 by default and setting the 
        // bounds for the text fields 
        t1 = new JTextField(""); 
        t1.setBounds(100, 40, 150, 30); 
        t2 = new JTextField(""); 
        t2.setBounds(500, 40, 150, 30);
        t3 = new JTextField(""); 
        t3.setBounds(500, 90, 150, 30); 
        t4 = new JTextField(""); 
        t4.setBounds(500, 140, 150, 30); 
        t5 = new JTextField(""); 
        t5.setBounds(500, 190, 150, 30); 
        t6 = new JTextField(""); 
        t6.setBounds(500, 240, 150, 30); 
  
  
        // Creating a button for INR, 
        // one button for the dollar 
        // and one button to close 
        // and setting the bounds 
        b1 = new JButton("Convert"); 
        b1.setBounds(100, 80, 190, 30); 
//        b2 = new JButton("Convert to INR"); 
//        b2.setBounds(500, 80, 190, 30); 
        b3 = new JButton("Close"); 
        b3.setBounds(250, 300, 190, 30); 
  
        // Adding action listener 
        b1.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e) 
            { 
                // Converting to double 
                double d = Double.parseDouble(t1.getText()); 
  
                // Converting rupees to dollars 
                double d1 = (d /82.32); 
                double d2 = (d /82.45); 
                double d3 = (d /79.96); 
                double d4 = (d /22.43); 
                double d5 = (d /2.17); 
    
  
                // Getting the string value of the 
                // calculated value 
                String str1 = String.valueOf(d1); 
                String str2 = String.valueOf(d2);
                String str3 = String.valueOf(d3);
                String str4 = String.valueOf(d4);
                String str5 = String.valueOf(d5);
        
  
                // Placing it in the text box 
                t2.setText(str1); 
                t3.setText(str2);
                t4.setText(str3);
                t5.setText(str4);
                t6.setText(str5);
        
            } 
        }); 
  
        // Adding action listener 
//        b2.addActionListener(new ActionListener() { 
//            public void actionPerformed(ActionEvent e) 
//            { 
//                // Converting to double 
//                double d2 
//                    = Double.parseDouble(t2.getText()); 
//  
//                // converting Dollars to rupees 
//                double d3 = (d2 * 82.32); 
//  
//                // Getting the string value of the 
//                // calculated value 
//                String str2 = String.valueOf(d3); 
//  
//                // Placing it in the text box 
//                t1.setText(str2); 
//            } 
//        }); 
  
        // Action listener to close the form 
        b3.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e) 
            { 
                f.dispose(); 
            } 
        }); 
  
        // Default method for closing the frame 
        f.addWindowListener(new WindowAdapter() { 
            public void windowClosing(WindowEvent e) 
            { 
                System.exit(0); 
            } 
        }); 
  
        // Adding the created objects 
        // to the form 
        f.add(l1); 
        f.add(l2);
        f.add(l3);
        f.add(l4);
        f.add(l5);
        f.add(l6);
        
        
        f.add(t1); 
        f.add(t2);
        f.add(t3);
        f.add(t4);
        f.add(t5);
        f.add(t6);
        
        f.add(b1); 
//        f.add(b2); 
        f.add(b3); 
  
        f.setLayout(null); 
        f.setSize(800,500); 
        f.setVisible(true); 
    } 
  

	public static void main(String[] args) {
		  converter(); 
		}
}
