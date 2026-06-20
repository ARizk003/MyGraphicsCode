package Book.CH3.BouncingExample;

import com.sun.opengl.util.Animator;

import javax.media.opengl.GLCanvas;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class BouncingFrame extends JFrame implements ActionListener ,KeyListener {

    private static Animator animator = null;
    private GLCanvas canvas;
    private BouncingDisplay listener = new BouncingDisplay();

//    private JButton incStep;
//    private JButton decStep;
//
//    private JButton rest;





    public static void main(String[] args) {
        BouncingFrame app = new BouncingFrame();

    }

    public BouncingFrame() {
        super("Bouncing Ball");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        canvas = new GLCanvas();
        canvas.addGLEventListener(listener);
        animator = new Animator(canvas);

        add(canvas, BorderLayout.CENTER);
        setSize(500, 300);

        JPanel panel = new JPanel();


//        incStep = new JButton("Inc Step");
//        incStep.setActionCommand("incStep");
//        incStep.addActionListener(this);
//        panel.add(incStep);
//
//
//        decStep = new JButton("Dec Step");
//        decStep.setActionCommand("decStep");
//        decStep.addActionListener(this);
////        decStep.addActionListener((ActionListener) currentStep);
//        panel.add(decStep);
//
//        rest = new JButton("Rest");
//        rest.setActionCommand("rest");
//        rest.addActionListener(this);
//        panel.add(rest);


        add(panel, BorderLayout.SOUTH);





        setLocationRelativeTo(this);
        animator.start();
        setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent e) {
//        if (e.getSource().equals(incStep)) {
//
//            listener.setStep(listener.getStep() + 1.0f);
//
////            currentStep.setText("step size" + listener.getStep());
//
//        } else if (e.getSource().equals(decStep)) {
//            if (listener.getStep() > 0.0f)
//                listener.setStep(listener.getStep() - 1.0f);
//
////            currentStep.setText("step size" + listener.getStep());
//        }
//        else if(e.getSource().equals(rest)){
//            listener.set

        }

    @Override
    public void keyTyped(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_UP){
            listener.setWhatToDraw("rest");
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}



