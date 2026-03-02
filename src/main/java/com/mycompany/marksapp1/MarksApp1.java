package com.mycompany.marksapp1;
import javax.swing.*;

public class MarksApp1 {

    public static void main(String[] args) {
        String name;
        name = JOptionPane.showInputDialog("Enter your name");
        String teacher;
        teacher = "Mr Smith";
        String input = JOptionPane.showInputDialog("Enter your mark");
        int mark = Integer.parseInt(input); //Changed string input to integer
                JOptionPane.showMessageDialog(null,( name )+ (" ") + ( mark + "%" ));

        
        if((mark > 100) ||(mark < 0)) {
            JOptionPane.showMessageDialog( null,"Invalid mark");
        }
        else if (mark >= 50){
            JOptionPane.showMessageDialog(null, "You passed");
        }
        else{
            JOptionPane.showMessageDialog(null, "You failed");
        }
 
        
        
    }
}
