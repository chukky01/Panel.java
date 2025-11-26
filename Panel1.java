import javax.swing.*;          // Import Swing components for GUI building
import java.awt.*;             // Import AWT classes for layout and colors


public class Panel1 {
    // Main entry point - creates instance and starts GUI
    public static void main(String[] args) {
        Panel1 gui = new Panel1();  // Create instance of this class
        gui.go();                   // Call method to build and show GUI
    }

    // Builds and displays the GUI
    public void go(){
        JFrame frame = new JFrame();        // Create main application window
        JPanel panel = new JPanel();        // Create panel to hold components
        panel.setBackground(Color.darkGray); // Set panel background to dark gray

        // Set panel layout to vertical stacking (Y_AXIS)
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JButton button = new JButton("Shock Me");   // Create first button
        JButton button2 = new JButton("Bliss");     // Create second button
        panel.add(button);      // Add first button to panel
        panel.add(button2);     // Add second button to panel

        // Add panel to right side (EAST) of frame's content pane
        frame.getContentPane().add(BorderLayout.EAST, panel);
        
        frame.setSize(200,200);     // Set window size to 200x200 pixels
        frame.setVisible(true);     // Make window visible
    }
}
