package Assignments.Fish;


//import com.sun.opengl.util.Animator;

//import javax.media.opengl.Animator;
import com.sun.opengl.util.Animator;

import java.awt.BorderLayout;
import javax.media.opengl.GLCanvas;
import javax.swing.JFrame;

public class FishFrame extends JFrame {

    private Animator animator;
    private GLCanvas glcanvas;
    private FishDisplay listener = new FishDisplay();

    public static void main(String[] args) {
        new FishFrame().animator.start();
    }

    public FishFrame() {
        super("Fish Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        glcanvas = new GLCanvas();
        glcanvas.addGLEventListener(listener);
        animator = new Animator(glcanvas);

        add(glcanvas, BorderLayout.CENTER);
        setSize(700, 700);
        setLocationRelativeTo(this);
        setVisible(true);
    }
}