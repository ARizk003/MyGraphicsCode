package Assignments.Pyrmaids;

import Assignments.Village.VillageDisplay;
import Assignments.Village.VillageFrame;

import javax.media.opengl.GLCanvas;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PyramidsFrame extends JFrame implements ActionListener {

    private GLCanvas glcanvas;
    private PyramidsDisplay listener = new PyramidsDisplay();

    public PyramidsFrame() {
        super("Pyramids");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        glcanvas = new GLCanvas();
        glcanvas.addGLEventListener(listener);
        add(glcanvas);
        setSize(800, 450);
        setVisible(true);
        setLocationRelativeTo(this);
    }

    public static void main(String[] args) {
        final PyramidsFrame app = new PyramidsFrame();


    }



    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
