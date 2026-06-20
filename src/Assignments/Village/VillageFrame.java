package Assignments.Village;

import javax.media.opengl.GLCanvas;
import javax.swing.*;

public class VillageFrame extends JFrame {

    private GLCanvas glcanvas;
    private VillageDisplay listener = new VillageDisplay();

    public VillageFrame() {
        super("Village");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        glcanvas = new GLCanvas();
        glcanvas.addGLEventListener(listener);
        add(glcanvas);
        setSize(800, 450);
        setVisible(true);
        setLocationRelativeTo(this);
    }

    public static void main(String[] args) {
        final VillageFrame app = new VillageFrame();


    }
}
