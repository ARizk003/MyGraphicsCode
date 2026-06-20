package Assignments.SolarSystem;

import Assignments.Village.House;
import Assignments.Village.Human;
import Assignments.DrawingUtilities.PrimitiveShapes;
import Assignments.Village.Road;

import javax.media.opengl.GL;
import javax.media.opengl.GLAutoDrawable;
import javax.media.opengl.GLEventListener;

public class SolarSystemDisplay implements GLEventListener {


    float angle = 0;
    float angle2 = 0;

    float step = 1.0f;//1 deg

    float zoomInScale = 1.0f;
    float zoomOutScale = 1.0f;

    float zoomCoeff = 1;
    private String whatToDraw = "";
    private String changeStep = "";


    public String getWhatToDraw() {

        return whatToDraw;
    }

    public void setWhatToDraw(String whatToDraw) {

        this.whatToDraw = whatToDraw;
    }

    public String getChangeStep() {

        return changeStep;
    }

    public void setChangeStep(String changeStep) {

        this.changeStep = changeStep;
    }

    public float getStep() {
        return step;
    }

    public void setStep(float step) {
        this.step = step;
    }

    @Override
    public void init(GLAutoDrawable drawable) {
        GL gl = drawable.getGL();

        gl.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        gl.glMatrixMode(GL.GL_PROJECTION);
        gl.glLoadIdentity();

        gl.glOrtho(-400, 400, -225, 225, -1, 1);

    }
//        switch (zoom) {
//            case "zoomIn" ,"":
////                  gl.glClear(GL.GL_COLOR_BUFFER_BIT);
//                zoomCoeff *= 1.1f;
//
//                gl.glPushMatrix();
//                gl.glScaled(zoomCoeff, zoomCoeff, 1);
////                defaultPlanetsConfiguration(brush, gl, angle);
//                gl.glPopMatrix();
//                break;
//            case "zoomOut":
////                gl.glClear(GL.GL_COLOR_BUFFER_BIT);
//                zoomCoeff /= 1.1f;
//                gl.glPushMatrix();
//                gl.glScaled(zoomCoeff, zoomCoeff, 1);
////                defaultPlanetsConfiguration(brush, gl, angle);
//                gl.glPopMatrix();
//                break;
//
//        }


    @Override
    public void display(GLAutoDrawable drawable) {
        ///DRAWING GOES HERE


        float red;
        float green;
        float blue;

        GL gl = drawable.getGL();
        PrimitiveShapes brush = new PrimitiveShapes(gl);
        gl.glClear(GL.GL_COLOR_BUFFER_BIT);

        //space

        setHexColor(gl, "x0A000F");
        brush.setCenter(0.0f, 0.0f);

        brush.drawRectangle(800.0f, 450.0f);


        setHexColor(gl, "xFFFFFF");


        drawStars(gl);


        switch (whatToDraw) {
            case "":
                defaultPlanetsConfiguration(brush, gl, angle);
                break;
            case "rotatePalnets":
                angle2 = angle;
//                angle = angle + step;
                angle = angle + step / ((float) Math.PI);
                gl.glPushMatrix();
                gl.glScaled(zoomCoeff, zoomCoeff, 1);
                glRotationPalnets(brush, gl, angle);
                gl.glPopMatrix();
                break;
            case "antiRotatePlanets":
                angle2 = angle;
//                angle = angle + step;
                angle -= step / ((float) Math.PI);
                gl.glPushMatrix();
                gl.glScaled(zoomCoeff, zoomCoeff, 1);
                glAntiRotationPlanets(brush, gl, -angle);
                gl.glPopMatrix();
                break;

            case "zoomIn":

                zoomCoeff *= 1.1f;
                gl.glPushMatrix();
                gl.glScaled(zoomCoeff, zoomCoeff, 1);
                if (angle - angle2 < 0)
                    glAntiRotationPlanets(brush, gl, angle);
                else glRotationPalnets(brush, gl, angle);
                gl.glPopMatrix();
                break;
            case "zoomOut":

                zoomCoeff /= 1.1f;
                gl.glPushMatrix();
                gl.glScaled(zoomCoeff, zoomCoeff, 1);
                if (angle - angle2 < 0)
                    glAntiRotationPlanets(brush, gl, angle);
                else glRotationPalnets(brush, gl, angle);
                gl.glPopMatrix();

                break;
            default:
                whatToDraw = "x";


        }
    }


    @Override
    public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {


    }

    @Override
    public void displayChanged(GLAutoDrawable glAutoDrawable, boolean modeChanged, boolean deviceChnaged) {

    }

    public void setHexColor(GL gl, String hex) {
        if (hex.length() < 7) {
            System.err.println("Invalid  length < 7");
            return;
        }
        try {
            int r = Integer.parseInt(hex.substring(1, 3), 16);
            int g = Integer.parseInt(hex.substring(3, 5), 16);
            int b = Integer.parseInt(hex.substring(5, 7), 16);
            gl.glColor3f(r / 255f, g / 255f, b / 255f);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }


    public void defaultPlanetsConfiguration(PrimitiveShapes brush, GL gl, float angle) {

        //sun

        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "xFFFF00");
        brush.drawDisc(15.0f);


        //second Orbit

        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "xFF7D00");
        brush.drawCircle(50.0f);
        brush.setCenter(0.0f, 50.0f);
        brush.drawDisc(2.0f);

        //third orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x11FFBB");
        brush.drawCircle(70.0f);
        brush.setCenter(0.0f, 70.0f);
        brush.drawDisc(5.0f);

        //fourth orbit
        brush.setCenter(0.0f, 0.0f);

        setHexColor(gl, "xFF3000");
        brush.drawCircle(100.0f);
        brush.setCenter(0.0f, 100.0f);
        brush.drawDisc(5.0f);

        //fifth orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x0011FF");
        brush.drawCircle(135.0f);
        brush.setCenter(0.0f, 135.0f);
        brush.drawDisc(10.0f);

        //sixth orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x551166");
        brush.drawCircle(170.0f);
        brush.setCenter(0.0f, 170.0f);
        brush.drawDisc(15.0f);

        //seventh orbit
        brush.setCenter(0.0f, 0.0f);

        setHexColor(gl, "x115566");
        brush.drawCircle(200.0f);
        brush.setCenter(0.0f, 200.0f);
        brush.drawDisc(12.0f);


//        float r2 = 50.0f;
//        float r3 = 70.0f;
//        float r4 = 90.0f;
//        float r5 = 110.0f;
//        float r6 = 130.0f;
//        float r7 = 150.0f;
//
//
//        float x2 = (float) Math.cos(15 * angle + 3.14 / 2);
//        float y2 = (float) Math.sin(15 * angle + 3.14 / 2);
//
//        float x3 = (float) Math.cos(8 * angle + 3.14 / 2);
//        float y3 = (float) Math.sin(8 * angle + 3.14 / 2);
//
//        float x4 = (float) Math.cos(5 * angle + 3.14 / 2);
//        float y4 = (float) Math.sin(5 * angle + 3.14 / 2);
//
//        float x5 = (float) Math.cos(4 * angle + 3.14 / 2);
//        float y5 = (float) Math.sin(4 * angle + 3.14 / 2);
//
//        float x6 = (float) Math.cos(angle + 3.14 / 2);
//        float y6 = (float) Math.sin(angle + 3.14 / 2);
//
//        float x7 = (float) Math.cos(angle + 3.14 / 2);
//        float y7 = (float) Math.sin(angle + 3.14 / 2);
//
//
//        //second Orbit
//
//        brush.setCenter(0.0f, 0.0f);
//        setHexColor(gl, "x551166");
//        brush.drawCircle(50.0f);
//        brush.setCenter(r2 * x2, r2 * y2);
//        brush.drawDisc(5.0f);
//
//        //third orbit
//        brush.setCenter(0.0f, 0.0f);
////        brush.setColor(0.0f, 1.0f, 0.0f);
//        setHexColor(gl, "x115566");
//        brush.drawCircle(70.0f);
//        brush.setCenter(r3 * x3, r3 * y3);
//        brush.drawDisc(5.0f);
//
//        //fourth orbit
//        brush.setCenter(0.0f, 0.0f);
////        brush.setColor(1.0f, 0.0f, 0.0f);
//        setHexColor(gl, "x551166");
//        brush.drawCircle(90.0f);
//        brush.setCenter(r4 * x4, r4 * y4);
//        brush.drawDisc(5.0f);
//
//        //fifth orbit
//        brush.setCenter(0.0f, 0.0f);
////        brush.setColor(0.0f, 1.0f, 0.0f);
//        setHexColor(gl, "x115566");
//        brush.drawCircle(110.0f);
//        brush.setCenter(r5 * x5, r5 * y5);
//        brush.drawDisc(5.0f);
//
//        //sixth orbit
//        brush.setCenter(0.0f, 0.0f);
////        brush.setColor(1.0f, 0.0f, 0.0f);
//        setHexColor(gl, "x551166");
//        brush.drawCircle(130.0f);
//        brush.setCenter(r6 * x6, r6 * y6);
//        brush.drawDisc(5.0f);
//
//        //seventh orbit
//        brush.setCenter(0.0f, 0.0f);
////        brush.setColor(0.0f, 1.0f, 0.0f);
//        setHexColor(gl, "x115566");
//        brush.drawCircle(150.0f);
//
//        brush.setCenter(r7 * x7, r7 * y7);
//
//        brush.drawDisc(5.0f);
    }

//    public void rotationConfiguration(PrimitiveShapes brush, GL gl, float angle) {
//
//        float r2 = 50.0f;
//        float r3 = 70.0f;
//        float r4 = 90.0f;
//        float r5 = 110.0f;
//        float r6 = 130.0f;
//        float r7 = 150.0f;
//
//
//        float x2 = (float) Math.cos(15 * angle + 3.14 / 2);
//        float y2 = (float) Math.sin(15 * angle + 3.14 / 2);
//
//        float x3 = (float) Math.cos(8 * angle + 3.14 / 2);
//        float y3 = (float) Math.sin(8 * angle + 3.14 / 2);
//
//        float x4 = (float) Math.cos(5 * angle + 3.14 / 2);
//        float y4 = (float) Math.sin(5 * angle + 3.14 / 2);
//
//        float x5 = (float) Math.cos(4 * angle + 3.14 / 2);
//        float y5 = (float) Math.sin(4 * angle + 3.14 / 2);
//
//        float x6 = (float) Math.cos(angle + 3.14 / 2);
//        float y6 = (float) Math.sin(angle + 3.14 / 2);
//
//        float x7 = (float) Math.cos(angle + 3.14 / 2);
//        float y7 = (float) Math.sin(angle + 3.14 / 2);
//
//
//        //second Orbit
//
//        brush.setCenter(0.0f, 0.0f);
//        setHexColor(gl, "x551166");
//        brush.drawCircle(50.0f);
//        brush.setCenter(r2 * x2, r2 * y2);
//        brush.drawDisc(5.0f);
//
//        //third orbit
//        brush.setCenter(0.0f, 0.0f);
////        brush.setColor(0.0f, 1.0f, 0.0f);
//        setHexColor(gl, "x115566");
//        brush.drawCircle(70.0f);
//        brush.setCenter(r3 * x3, r3 * y3);
//        brush.drawDisc(5.0f);
//
//        //fourth orbit
//        brush.setCenter(0.0f, 0.0f);
////        brush.setColor(1.0f, 0.0f, 0.0f);
//        setHexColor(gl, "x551166");
//        brush.drawCircle(90.0f);
//        brush.setCenter(r4 * x4, r4 * y4);
//        brush.drawDisc(5.0f);
//
//        //fifth orbit
//        brush.setCenter(0.0f, 0.0f);
////        brush.setColor(0.0f, 1.0f, 0.0f);
//        setHexColor(gl, "x115566");
//        brush.drawCircle(110.0f);
//        brush.setCenter(r5 * x5, r5 * y5);
//        brush.drawDisc(5.0f);
//
//        //sixth orbit
//        brush.setCenter(0.0f, 0.0f);
////        brush.setColor(1.0f, 0.0f, 0.0f);
//        setHexColor(gl, "x551166");
//        brush.drawCircle(130.0f);
//        brush.setCenter(r6 * x6, r6 * y6);
//        brush.drawDisc(5.0f);
//
//        //seventh orbit
//        brush.setCenter(0.0f, 0.0f);
////        brush.setColor(0.0f, 1.0f, 0.0f);
//        setHexColor(gl, "x115566");
//        brush.drawCircle(150.0f);
//
//        brush.setCenter(r7 * x7, r7 * y7);
//
//        brush.drawDisc(5.0f);
//
//    }

    public void glRotationPalnets(PrimitiveShapes brush, GL gl, float angle) {

        //sun

        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "xFFFF00");
        brush.drawDisc(15.0f);

        //second orbit
        gl.glPushMatrix();
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "xFF7D00");
        brush.drawCircle(50.0f);
        gl.glRotated(10 * angle, 0, 0, 1);
        brush.setCenter(0.0f, 50.0f);
        brush.drawDisc(2.0f);
        gl.glPopMatrix();


        //third orbit

        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x11FFBB");
        brush.drawCircle(70.0f);
        gl.glPushMatrix();
        gl.glRotated(8 * angle, 0, 0, 1);
        brush.setCenter(0.0f, 70.0f);
        brush.drawDisc(5.0f);
        gl.glPopMatrix();


        //fourth orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "xFF3000");
        brush.drawCircle(100.0f);
        gl.glPushMatrix();
        gl.glRotated(5 * angle, 0, 0, 1);
        brush.setCenter(0.0f, 100.0f);
        brush.drawDisc(5.0f);
        gl.glPopMatrix();


        //fifth orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x0011FF");
        brush.drawCircle(135.0f);
        gl.glPushMatrix();
        gl.glRotated(2 * angle, 0, 0, 1);
        brush.setCenter(0.0f, 135.0f);
        brush.drawDisc(10.0f);
        gl.glPopMatrix();


        //sixth orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x551166");
        brush.drawCircle(170.0f);
        gl.glPushMatrix();
        gl.glRotated(1.5 * angle, 0, 0, 1);
        brush.setCenter(0.0f, 170.0f);
        brush.drawDisc(15.0f);
        gl.glPopMatrix();


        //seventh orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x115566");
        brush.drawCircle(200.0f);
        gl.glPushMatrix();
        gl.glRotated(angle, 0, 0, 1);
        brush.setCenter(0.0f, 200.0f);
        brush.drawDisc(12.0f);
        gl.glPopMatrix();

    }


    public void glAntiRotationPlanets(PrimitiveShapes brush, GL gl, float angle) {

        //sun
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "xFFFF00");
        brush.drawDisc(15.0f);

        //second orbit
        gl.glPushMatrix();
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "xFF7D00");
        brush.drawCircle(50.0f);
        gl.glRotated(10 * angle, 0, 0, -1);
        brush.setCenter(0.0f, 50.0f);
        brush.drawDisc(2.0f);
        gl.glPopMatrix();

        //third orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x11FFBB");
        brush.drawCircle(70.0f);
        gl.glPushMatrix();
        gl.glRotated(8 * angle, 0, 0, -1);
        brush.setCenter(0.0f, 70.0f);
        brush.drawDisc(5.0f);
        gl.glPopMatrix();

        //fourth orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "xFF3000");
        brush.drawCircle(100.0f);
        gl.glPushMatrix();
        gl.glRotated(5 * angle, 0, 0, -1);
        brush.setCenter(0.0f, 100.0f);
        brush.drawDisc(5.0f);
        gl.glPopMatrix();


        //fifth orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x0011FF");
        brush.drawCircle(135.0f);
        gl.glPushMatrix();
        gl.glRotated(2 * angle, 0, 0, -1);
        brush.setCenter(0.0f, 135.0f);
        brush.drawDisc(10.0f);
        gl.glPopMatrix();

        //sixth orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x551166");
        brush.drawCircle(170.0f);
        gl.glPushMatrix();
        gl.glRotated(1.5 * angle, 0, 0, -1);
        brush.setCenter(0.0f, 170.0f);
        brush.drawDisc(15.0f);
        gl.glPopMatrix();

        //seventh orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x115566");
        brush.drawCircle(200.0f);
        gl.glPushMatrix();
        gl.glRotated(angle, 0, 0, -1);
        brush.setCenter(0.0f, 200.0f);
        brush.drawDisc(12.0f);
        gl.glPopMatrix();

    }


//    public void zoomIn(PrimitiveShapes brush, GL gl, float scale) {
////        gl.glClear(GL.GL_COLOR_BUFFER_BIT);
////        setHexColor(gl, "xFFFFFF");
////        drawStars(gl);
////        gl.glPushMatrix();
//
//        gl.glScaled(scale, scale, 1);
//
////        defaultPlanetsConfiguration(brush, gl, angle);
////        gl.glPopMatrix();
//    }


    private void drawStars(GL gl) {
        ///STARS//////
        double x;
        double y;

        for (int i = 0; i < 100; i++) {

            gl.glBegin(GL.GL_POINTS);


            x = Math.random() * 800 - 400;
            y = Math.random() * 450 - 225;
            gl.glVertex2d(x, y);

            gl.glEnd();

        }
    }


    public void defaultPlanetsConfigurationEllipse(PrimitiveShapes brush, GL gl, float angle) {

        //sun

        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "xFFFF00");
        brush.drawDisc(15.0f);


        //second Orbit

        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "xFF7D00");
        brush.drawEllipse(100.0f , 50.0f);
        brush.setCenter(0.0f, 50.0f);
        brush.drawDisc(2.0f);

        //third orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x11FFBB");
        brush.drawEllipse(140.0f , 70.0f);
        brush.setCenter(0.0f, 70.0f);
        brush.drawDisc(5.0f);

        //fourth orbit
        brush.setCenter(0.0f, 0.0f);

        setHexColor(gl, "xFF3000");
        brush.drawEllipse(180.0f , 90.0f);
        brush.setCenter(0.0f, 90.0f);
        brush.drawDisc(5.0f);

        //fifth orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "xx0011FF");
        brush.drawEllipse(220.0f , 110.0f);
        brush.setCenter(0.0f, 110.0f);
        brush.drawDisc(5.0f);

        //sixth orbit
        brush.setCenter(0.0f, 0.0f);
        setHexColor(gl, "x551166");
        brush.drawEllipse(260.0f ,130.0f);
        brush.setCenter(0.0f, 130.0f);
        brush.drawDisc(5.0f);

        //seventh orbit
        brush.setCenter(0.0f, 0.0f);

        setHexColor(gl, "x115566");
        brush.drawEllipse(300.0f , 150.0f);
        brush.setCenter(0.0f, 150.0f);
        brush.drawDisc(5.0f);
    }

}
