package Shift_Based_Cipher;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// Main GUI class for Text Encoder & Decoder
public class TextEncoderDecoder extends JFrame {
    
    private JTextField inputField;   // field for message input
    private JTextField shiftField;   // field for shift value input
    private JTextArea outputArea;    // area to display results
    private int shiftValue = 3;      // default shift value

    public TextEncoderDecoder(){
        super("Text Encoder & Decoder");  // Window title

        setLayout(new BorderLayout(10,10));  // Main layout with gaps

        // Input Panel
        JPanel inputPanel = new JPanel(new GridBagLayout()); // flexible layout
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5); // spacing around components

        // "Enter Message" Label
        gbc.gridx=0; gbc.gridy=0;
        gbc.anchor=GridBagConstraints.WEST;
        inputPanel.add(new JLabel("Enter Message:"), gbc);

        // Message Input Field
        gbc.gridx=1; gbc.gridy=0; gbc.gridwidth=2;
        gbc.fill=GridBagConstraints.HORIZONTAL; gbc.weightx=1;
        inputField = new JTextField(20);
        inputPanel.add(inputField, gbc);

        // "Enter Shift Value" Label
        gbc.gridx=0; gbc.gridy=1; gbc.gridwidth=1;
        gbc.fill=GridBagConstraints.NONE; gbc.weightx=0;
        inputPanel.add(new JLabel("Enter Shift Value:"), gbc);

        // Shift Input Field
        gbc.gridx=1; gbc.gridy=1;
        gbc.fill=GridBagConstraints.HORIZONTAL; gbc.weightx=1;
        shiftField = new JTextField(String.valueOf(shiftValue));
        inputPanel.add(shiftField, gbc);

        // Update Shift Button
        gbc.gridx=2; gbc.gridy=1; gbc.fill=GridBagConstraints.NONE;
        JButton updateShiftBtn = new JButton("Update Shift");
        inputPanel.add(updateShiftBtn, gbc);

        // Add Input Panel to top
        add(inputPanel, BorderLayout.NORTH);

        //  Output Area 
        outputArea = new JTextArea(10,40);
        outputArea.setEditable(false); // read-only
        JScrollPane scroll = new JScrollPane(outputArea);
        scroll.setBorder(BorderFactory.createTitledBorder("Output"));
        add(scroll, BorderLayout.CENTER);

        // Button Panel 
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,20,10));
        JButton encodeBtn = new JButton("Encode");
        JButton decodeBtn = new JButton("Decode");
        JButton exitBtn = new JButton("Exit");

        // Set same size for buttons
        Dimension btnsize = new Dimension(100,30);
        encodeBtn.setPreferredSize(btnsize);
        decodeBtn.setPreferredSize(btnsize);
        exitBtn.setPreferredSize(btnsize);

        // Add buttons to panel
        buttonPanel.add(encodeBtn);
        buttonPanel.add(decodeBtn);
        buttonPanel.add(exitBtn);

        // Add button panel at bottom
        add(buttonPanel, BorderLayout.SOUTH);

        // Button Actions 
        // Encode button action
        encodeBtn.addActionListener(e -> {
            String message = inputField.getText();
            if(message.isEmpty()){
                JOptionPane.showMessageDialog(this,"Please enter a message to encode.");
                return;
            }
            int shift = getShiftValue();
            String encoded = encode(message, shift);
            outputArea.append("Encoded Message: "+encoded+"\n");
        });

        // Decode button action
        decodeBtn.addActionListener(e -> {
            String message = inputField.getText();
            if(message.isEmpty()){
                JOptionPane.showMessageDialog(this,"Please enter a message to decode.");
                return;
            }
            int shift = getShiftValue();
            String decoded = decode(message, shift);
            outputArea.append("Decoded Message: "+decoded+"\n");
        });

        // Update shift button action
        updateShiftBtn.addActionListener(e -> {
            try {
                shiftValue = Integer.parseInt(shiftField.getText());
                JOptionPane.showMessageDialog(this,"Shift value updated to "+shiftValue);
            } catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,"Invalid shift value. Please enter a number.");
            }
        });

        // Exit button action
        exitBtn.addActionListener(e -> System.exit(0));

        // Window Settings 
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    //  Encode Method 
    public static String encode(String message, int shift){
        StringBuilder encoded = new StringBuilder();

        for(char ch : message.toCharArray()){
            if(Character.isUpperCase(ch)){
                // Shift uppercase letters
                char c = (char) ((ch - 'A' + shift) % 26 + 'A');
                encoded.append(c);
            }
            else if(Character.isLowerCase(ch)){
                // Shift lowercase letters
                char c = (char) ((ch - 'a' + shift) % 26 + 'a');
                encoded.append(c);
            }
            else{
                // Keep symbols, spaces, numbers unchanged
                encoded.append(ch);
            }
        }
        return encoded.toString();
    }

    // Decode Method 
    public static String decode(String message, int shift){
        return encode(message, 26 - (shift % 26)); // reverse shift
    }

    // Get Shift Value
    private int getShiftValue(){
        try{
            return Integer.parseInt(shiftField.getText());
        } catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this,"Invalid shift value. Using default value: "+shiftValue);
            return shiftValue;
        }
    }

    // Main Method
    public static void main(String[] args){
        SwingUtilities.invokeLater(TextEncoderDecoder::new); // Run GUI in Event Dispatch Thread(Method Reference)
    }
}
