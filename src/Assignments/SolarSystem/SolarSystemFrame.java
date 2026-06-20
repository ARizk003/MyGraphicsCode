package Assignments.SolarSystem;

import javax.media.opengl.GL;
import javax.media.opengl.GLCanvas;
import javax.media.opengl.GLJPanel;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;



/*Requirements:

//TODO:
//    1. Scene Composition:
//    - A central sun represented by a yellow circle.
//    - Two orbiting planets: Earth and Mars, each represented by colored circles.
//    - Dotted orbit paths for each planet using small circles.

//     2. Transformations:
//    - Use glRotatef and glTranslatef to simulate planetary orbits.
//    - Use glScalef to implement zoom functionality.
//    - Use glOrtho(-400, 400, -225, 225, -1, 1) for projection setup.


//    3. Interactivity:
//    - Add buttons to:
//    - Rotate planets clockwise
//    - Rotate planets anti-clockwise
//    - Increase rotation step size
//    - Decrease rotation step size
//    - Zoom in and Zoom out
//    - Display the current step size using a JLabel.


//    4. Color Handling:
//    - Implement a method setHexColor(GL gl, String hex) to convert hex color codes to normalized RGB values.
//    - Use hex codes for all colors in the scene.
*/

public class SolarSystemFrame extends JFrame implements ActionListener {

    private JButton rotate;
    private JButton antiRotate;
    private JButton incStep;
    private JButton decStep;

    private JLabel currentStep;
    private JButton zoomIn;
    private JButton zoomOut;
    private GLCanvas glcanvas;
    private SolarSystemDisplay listener = new SolarSystemDisplay();


    public SolarSystemFrame() {
        super("Solar System");

        glcanvas = new GLCanvas();

        GLJPanel glpanel = new GLJPanel();
        GLJPanel glEastPanel = new GLJPanel();


        JPanel panel = new JPanel();
        JPanel eastPanel = new JPanel();


        rotate = new JButton("rotate");
        rotate.setActionCommand("rotatePalnets");
        rotate.addActionListener(this);
        glpanel.add(rotate);

        antiRotate = new JButton("antiRotate");
        antiRotate.setActionCommand("antiRotatePlanets");
        antiRotate.addActionListener(this);
        glpanel.add(antiRotate);


        incStep = new JButton("Inc Step");
        incStep.setActionCommand("incStep");
        incStep.addActionListener(this);
        panel.add(incStep);


        decStep = new JButton("Dec Step");
        decStep.setActionCommand("decStep");
        decStep.addActionListener(this);
        decStep.addActionListener((ActionListener) currentStep);
        panel.add(decStep);


        zoomIn = new JButton("ZoomIn");
        zoomIn.setActionCommand("zoomIn");
        zoomIn.addActionListener(this);
        eastPanel.add(zoomIn);


        zoomOut = new JButton("ZoomOut");
        zoomOut.setActionCommand("zoomOut");
        zoomOut.addActionListener(this);
        eastPanel.add(zoomOut);

        currentStep = new JLabel("step size");


        panel.add(currentStep);


        JLabel currentStep;


        add(panel, BorderLayout.SOUTH);
        add(eastPanel, BorderLayout.EAST);

        add(glpanel , BorderLayout.WEST);


        add(glcanvas, BorderLayout.CENTER);
        glcanvas.addGLEventListener(listener);


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 450);
        setVisible(true);
        setLocationRelativeTo(this);
    }

    public static void main(String[] args) {
        final SolarSystemFrame app = new SolarSystemFrame();


    }

    @Override
    public void actionPerformed(ActionEvent e) {


        if (e.getSource().equals(incStep)) {

            listener.setStep(listener.getStep() + 1.0f);

            currentStep.setText("step size" + listener.getStep());

        } else if (e.getSource().equals(decStep)) {
            if (listener.getStep() > 0.0f)
                listener.setStep(listener.getStep() - 1.0f);

            currentStep.setText("step size" + listener.getStep());
        }
//        if (e.getSource().equals(rotate) || e.getSource().equals(antiRotate))
        else {
            listener.setWhatToDraw(e.getActionCommand());
            glcanvas.repaint();
        }


//        if (e.getSource().equals(zoomIn) || e.getSource().equals(zoomOut)) {
//
//            listener.setZoom(e.getActionCommand());
//            glcanvas.repaint();
////            listener.setWhatToDraw(e.getActionCommand());
////            glcanvas.repaint();
//
//            System.out.println("zoomIn");
//        }

    }


}
