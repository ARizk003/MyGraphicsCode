package Book;

import javax.media.opengl.GLCanvas;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LineGraphApp extends JFrame implements ActionListener {

    JTextField ajtf = new JTextField("3", 3);
    JTextField bjtf = new JTextField("2", 3);
    JTextField cjtf = new JTextField("-1", 6);
    private GLCanvas glcanvas;
    private LineEventListener listener = new LineEventListener();

    public LineGraphApp() {

        super("Line Graph");

        glcanvas = new GLCanvas();
        glcanvas.addGLEventListener(listener);
        add(glcanvas, BorderLayout.CENTER);

        JPanel jp = new JPanel();

        jp.add(new JLabel("x: "));
        jp.add(ajtf);
        jp.add(new JLabel(" y:"));
        jp.add(bjtf);
        jp.add(new JLabel("slope: "));
        jp.add(cjtf);

        JButton jb = new JButton("Redraw");
        jb.addActionListener(this);
        jp.add(jb);

        add(jp, BorderLayout.SOUTH);


        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(this);
        setVisible(true);
    }

    public static void main(String[] args) {
        final LineGraphApp app = new LineGraphApp();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        listener.a = Double.parseDouble(ajtf.getText());
        listener.b = Double.parseDouble(bjtf.getText());
        listener.c = Double.parseDouble(cjtf.getText());

        glcanvas.repaint();

    }
}
