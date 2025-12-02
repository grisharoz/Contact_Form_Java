// Import necessary libraries for GUI components and event handling
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ContactForm extends JFrame {
    // Declare form components as instance variables
    public JTextField firstName, lastName, Email;
    JRadioButton male, female;
    JCheckBox checkbox;

    public ContactForm() {
        super("Contact Form");
        super.setBounds(200, 100, 300, 230);

        // Terminate program when window is closed
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Get container and set layout manager
        Container container = super.getContentPane();
        container.setLayout(new GridLayout(9, 2, 2, 10));

        // Create labels and text fields for user input
        JLabel strfirstName = new JLabel("Enter your first Name:");
        firstName = new JTextField("", 1);

        JLabel strlastName = new JLabel("Enter your last Name:");
        lastName = new JTextField("", 1);

        JLabel strEmail = new JLabel("Enter your email:");
        Email = new JTextField("@", 1);

        // Add components to container in order
        container.add(strfirstName);
        container.add(firstName);
        container.add(strlastName);
        container.add(lastName);
        container.add(strEmail);
        container.add(Email);

        // Create radio buttons for gender selection
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        female.setSelected(true); // Set female as default selection

        // Group radio buttons so only one can be selected at a time
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(female);
        buttonGroup.add(male);

        // Create checkbox for agreement and submit button
        checkbox = new JCheckBox("Agree", false);
        JButton send_button = new JButton("Send");

        // Add remaining components to container
        container.add(male);
        container.add(female);
        container.add(checkbox);
        container.add(send_button);

        // Add action listener to handle button click events
        send_button.addActionListener(new ButtonEvent());
    }

    // Inner class to handle button click events
    public class ButtonEvent implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Get user input from text fields
            String name = firstName.getText();
            String last_Name = lastName.getText();
            String email = Email.getText();

            // Determine selected gender
            String isMale = "Male";
            if(!male.isSelected())
                isMale = "Female";

            // Check agreement status
            boolean checkBoxx = checkbox.isSelected();
            String agreementStatus;

            // Set message based on checkbox state
            if(checkBoxx) {
                agreementStatus = "Successfully (Agreed)";
                System.out.println("Successfully!");
            } else {
                agreementStatus = "Error (Not agreed)";
                System.out.println("Error!");
            }

            // Display confirmation dialog with user information
            JOptionPane.showMessageDialog(
                    null,
                    "Your first Name: " + name + "\n" +
                            "Your email: " + email + "\n" +
                            "Your gender: " + isMale + "\n" +
                            "Are you agree?: " + agreementStatus,
                    "Hello, " + name,
                    JOptionPane.PLAIN_MESSAGE
            );
        }
    }
}



