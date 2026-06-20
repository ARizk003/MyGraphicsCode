package Assignments.Boat;

import Assignments.SolarSystem.SolarSystemDisplay;
import Assignments.SolarSystem.SolarSystemFrame;

import javax.media.opengl.GLCanvas;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BoatFrame extends JFrame implements ActionListener {
    private JButton moveLeft;
    private JButton moveRight;
    private JButton incStep;
    private JButton decStep;

    private JLabel currentStep;
    private JButton zoomIn;
    private JButton zoomOut;
    private GLCanvas glcanvas;
    private BoatDisplay listener = new BoatDisplay();


    public BoatFrame() {
        super("Boat");

        glcanvas = new GLCanvas();


        JPanel panel = new JPanel();
        JPanel eastPanel = new JPanel();


        moveLeft = new JButton("moveLeft");
        moveLeft.setActionCommand("moveLeftPalnets");
        moveLeft.addActionListener(this);
        panel.add(moveLeft);

        moveRight = new JButton("moveRight");
        moveRight.setActionCommand("moveRightPlanets");
        moveRight.addActionListener(this);
        panel.add(moveRight);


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


        add(glcanvas, BorderLayout.CENTER);
        glcanvas.addGLEventListener(listener);


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 450);
        setVisible(true);
        setLocationRelativeTo(this);
    }

    public static void main(String[] args) {
        final BoatFrame app = new BoatFrame();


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
//        if (e.getSource().equals(moveLeft) || e.getSource().equals(moveRight))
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
