package Book.CH3.BouncingExample;

import Assignments.DrawingUtilities.PrimitiveShapes;

import javax.media.opengl.GL;
import javax.media.opengl.GLAutoDrawable;
import javax.media.opengl.GLEventListener;

public class BouncingDisplay implements GLEventListener {


    PrimitiveShapes brush;


    private String whatToDraw = "";

    public String getWhatToDraw() {

        return whatToDraw;
    }

    public void setWhatToDraw(String whatToDraw) {

        this.whatToDraw = whatToDraw;
    }

    float step = 1.0f;
   public static float  slope =  (float)(2*Math.random()-1);

    public float getStep() {
        return step;
    }

    public void setStep(float step) {
        this.step = step;
    }
    float a = 250;
    float b = 150;



    float x = a;
    float y = b;



    boolean movingRight = true;
    boolean movingUp = true;



    float a1 ;
    float b1;

    float x1;
    float y1 ;

    float slope1;

    float movingRight1;
    float movingUp1 ;


    float a2 ;
    float b2;

    float x2;
    float y2 ;

    float slope2;

    float movingRight2;
    float movingUp2 ;


    @Override
    public void init(GLAutoDrawable glAutoDrawable) {
        GL gl = glAutoDrawable.getGL();

        gl.glClearColor(0.725f, 0.722f, 1.0f, 0.0f);

//        gl.glPointSize(5.0f);

//        gl.glViewport();
        gl.glMatrixMode(GL.GL_PROJECTION);
        gl.glLoadIdentity();
        gl.glOrtho(0, 500, 0, 300, 0, 1);
    }

    @Override
    public void display(GLAutoDrawable glAutoDrawable) {
        GL gl = glAutoDrawable.getGL();

        brush = new PrimitiveShapes(gl);
        gl.glClear(GL.GL_COLOR_BUFFER_BIT);

        float red = 0.1f;
        float blue = 0.5f;
        float green = 0.1f;
        gl.glColor3f(red, green, blue);



        switch (whatToDraw){
            case "rest":
                slope =  (float)(2*Math.random()-1);
                a = 0 ;
                b = 0 ;
                x=0;
                y=0;
//                motion1(gl);
            break;

            case "incstep" :
                x *=1.3;
                break;
            case "decstep" :
                x /= 1.1;
                break;


        }

        motion1(gl);




    }

    @Override
    public void reshape(GLAutoDrawable glAutoDrawable, int i, int i1, int i2, int i3) {

    }

    @Override
    public void displayChanged(GLAutoDrawable glAutoDrawable, boolean b, boolean b1) {

    }


    public void motion1(GL gl) {

        y = (slope * (x - a) + b);
        brush.setCenter(x, y);
        brush.drawDisc(10.0f);

        if (movingRight) {
            if (x < 500) {
                x += .1;
            } else {
                movingRight = false;
//                slope *= -1;
                x -=.1;
                a = x;
                b = y;

            }
        }
        if (!movingRight) {
            if (x > 0) {
                x -= .2;
            } else {
                movingRight = true;
                x *= .2 ;
                a = x;
                b = y;
            }
        }
        if (movingUp) {
            if (!(y < 300)) {
//                slope *= -1;
                y += .1 ;
                a = x;
                b = y;
                movingUp = false;
            }
        }
        if (!movingUp) {
            if (!(y > 0)) {
//                y -= .1;
                a = x;
                b = y;
                movingUp = true;
            }
        }

        gl.glBegin(GL.GL_POINTS);
        gl.glVertex2d(x, y);
        gl.glEnd();



    }

    public void collisionExample1(GL gl) {
        Circle circle = new Circle(5.0f , x,y);





















//                y = (slope * (x - a) + b);
//        brush.setCenter(x, y);
//        brush.drawDisc(5.0f);
//
//        if (movingRight) {
//            if (x < 500) {
//                x += .1;
//            } else {
//                movingRight = false;
//                slope *= -1;
//                a = x;
//                b = y;
//
//            }
//        }
//        if (!movingRight) {
//            if (x > 0) {
//                x -= .2;
//            } else {
//                movingRight = true;
//                slope *= -1;
//                a = x;
//                b = y;
//            }
//        }
//        if (movingUp) {
//            if (!(y < 300)) {
//                slope *= -1;
//                a = x;
//                b = y;
//                movingUp = false;
//            }
//        }
//        if (!movingUp) {
//            if (!(y > 0)) {
//                slope *= -1;
//                a = x;
//                b = y;
//                movingUp = true;
//            }
//        }
//
//        gl.glBegin(GL.GL_POINTS);
//        gl.glVertex2d(x, y);
//        gl.glEnd();

    }
}


class Circle {
    private float radius;
    private float[] center;

    public Circle(float radius, float[] center) {
        this.radius = radius;
        this.center = center;
    }

    public Circle(float radius, float x0, float y0) {
        this.radius = radius;
        center = new float[]{x0, y0};
    }

    public Circle() {
        radius = 1.0f;
        center = new float[]{0.0f, 0.0f};
    }

    public static float distance(Circle c1, Circle c2) {
        float x = Math.abs(c1.getCenter()[0] - c2.getCenter()[0]);
        float y = Math.abs(c1.getCenter()[0] - c2.getCenter()[0]);
        return (float) Math.sqrt(x * x + y * y);
    }


    public static boolean isTouching(Circle c1, Circle c2) {
        if (distance(c1, c2) == c1.getRadius() + c2.getRadius()){
            return true;
        }
        return false;
    }

    public float getRadius() {
        return radius;
    }

    public float[] getCenter() {
        return center;
    }

    public void setCenter(float[] center) {
        this.center = center;
    }


}
