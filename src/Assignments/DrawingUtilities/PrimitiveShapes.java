package Assignments.DrawingUtilities;

import javax.media.opengl.GL;

public class PrimitiveShapes {

    protected GL gl;
    private float[] center = new float[]{0.0f, 0.0f};

    public PrimitiveShapes(GL gl) {
        this.gl = gl;

    }

    public GL getGL() {
        return this.gl;
    }

    public float[] getCenter() {
        return center;
    }

    public void setCenter(float[] center) {
        this.center = center;
    }

    public void setCenter(float x0, float y0) {
        this.center[0] = x0;
        this.center[1] = y0;
    }


    //////////////RECTANGLE///////////////
    public void drawRectangle(float width, float height) {

        gl.glBegin(GL.GL_POLYGON);
        gl.glVertex2f(center[0] + width / 2.0f, center[1] - height / 2.0f);
        gl.glVertex2f(center[0] + width / 2.0f, center[1] + height / 2.0f);
        gl.glVertex2f(center[0] - width / 2.0f, center[1] + height / 2.0f);
        gl.glVertex2f(center[0] - width / 2.0f, center[1] - height / 2.0f);
        gl.glEnd();
    }


    //////CIRCLES//////////////////////
    public void drawCircle(float radius) {

        gl.glBegin(GL.GL_POINTS);
        float theta = 0;
        float x;
        float y;
        for (theta = 0; theta < 2 * Math.PI; theta = theta + (float) Math.PI / 360.0f) {
            x = radius * (float) Math.cos(theta) + center[0];
            y = radius * (float) Math.sin(theta) + center[1];
            gl.glVertex2f(x, y);
        }
        gl.glEnd();
    }


    public void drawEllipse(float r1, float r2) {
        gl.glBegin(GL.GL_POINTS);
        float theta = 0;
        float x;
        float y;
        for (theta = 0; theta < 2 * Math.PI; theta = theta + (float) Math.PI / 360.0f) {
            x = r1 * (float) Math.cos(theta) + center[0];
            y = r2 * (float) Math.sin(theta) + center[1];
            gl.glVertex2f(x, y);
        }
        gl.glEnd();
    }


    public void drawDisc(float radius) {

        gl.glBegin(GL.GL_POLYGON);
        float theta = 0;
        float x;
        float y;
        for (theta = 0; theta < 2 * Math.PI; theta = theta + (float) Math.PI / 360.0f) {
            x = radius * (float) Math.cos(theta) + center[0];
            y = radius * (float) Math.sin(theta) + center[1];
            gl.glVertex2f(x, y);
        }
        gl.glEnd();

    }

    public void drawOval(float r1, float r2) {
        gl.glBegin(GL.GL_POLYGON);
        float theta = 0;
        float x;
        float y;
        for (theta = 0; theta < 2 * Math.PI; theta = theta + (float) Math.PI / 360.0f) {
            x = r1 * (float) Math.cos(theta) + center[0];
            y = r2 * (float) Math.sin(theta) + center[1];
            gl.glVertex2f(x, y);
        }
        gl.glEnd();

    }


//    public void drawDiscSection(float radius, float angle){
//        gl.glBegin(GL.GL_POLYGON);
//        float theta = 0;
//        float x;
//        float y;
//        for (theta = 0; theta < angle; theta = theta + (float) Math.PI / 360.0f) {
//            x = radius * (float) Math.cos(theta) + center[0];
//            y = radius * (float) Math.sin(theta) + center[1];
//            gl.glVertex2f(x, y);
//        }
//        gl.glEnd();
//
//    }

    public void drawClosedCurve(double radius1) {
        gl.glBegin(GL.GL_POLYGON);
        double theta = 0;
        double x;
        double y;
        for (theta = 0; theta < 2 * Math.PI; theta = theta + Math.PI / 360.0) {
            x = radius1 * (2.0 + 2.0 * Math.sin(6 * theta) + 1.5 * Math.sin(4 * theta) + Math.sin(2 * theta + 2.2)) * Math.cos(theta) + center[0];
            y = radius1 * (2.0 + 2.0 * Math.sin(6 * theta) + 1.5 * Math.sin(4 * theta) + Math.sin(2 * theta)) * Math.sin(theta) + center[1];
            gl.glVertex2d(x, y);
        }
        gl.glEnd();

    }

    /////////////////////////////////////////////////////////////////

    /////////////////////////TRIANGLES
    public void drawEquiTriangle(float length) {

        float x0 = center[0];
        float y0 = center[1];
        float h = (float) (Math.sqrt(3) / 2) * length;

        gl.glBegin(GL.GL_POLYGON);
        gl.glVertex2f(x0 + length / 2, y0 - h / 2);
        gl.glVertex2f(x0, y0 + h / 2);
        gl.glVertex2f(x0 - length / 2, y0 - h / 2);
        gl.glEnd();
    }

    public void drawIsoTriangle(float base, float height) {
        float x0 = center[0];

        float y0 = center[1];


        gl.glBegin(GL.GL_POLYGON);
        gl.glVertex2f(x0 + base / 2, y0 - height / 3);
        gl.glVertex2f(x0, y0 + 2 * height / 3);
        gl.glVertex2f(x0 - base / 2, y0 - height / 3);
        gl.glEnd();
    }

    public void rightAngledTriangle(float base, float height) {
        float x0 = center[0];
        float y0 = center[1];

        gl.glBegin(GL.GL_POLYGON);
        gl.glVertex2f(x0, y0);
        gl.glVertex2f(x0 + base, y0);
        gl.glVertex2f(x0, y0 + height);
        gl.glEnd();
    }

    public void leftAngledTriangle(float base, float height) {
        float x0 = center[0];
        float y0 = center[1];

        gl.glBegin(GL.GL_POLYGON);
        gl.glVertex2f(x0, y0);
        gl.glVertex2f(x0, y0 + height);
        gl.glVertex2f(x0 - base, y0);
        gl.glEnd();

    }


    //////////////////REGULAR TRAPIZIUM
    public void drawTrapiezium(float base1, float base2, float height) {
        float x0 = center[0];
        float y0 = center[1];
        float d = Math.abs(base1 - base2);

        if (base1 <= base2) {
            gl.glBegin(GL.GL_POLYGON);
            gl.glVertex2f(x0 + (base1 + d) / 2, y0 - height / 2);
            gl.glVertex2f(x0 + base1 / 2, y0 + height / 2);
            gl.glVertex2f(x0 - base1 / 2, y0 + height / 2);
            gl.glVertex2f(x0 - (base1 + d) / 2, y0 - height / 2);
            gl.glEnd();
        } else {
            gl.glBegin(GL.GL_POLYGON);
            gl.glVertex2f(x0 + base2 / 2, y0 - height / 2);
            gl.glVertex2f(x0 + (base2 + d) / 2, y0 + height / 2);
            gl.glVertex2f(x0 - (base2 + d) / 2, y0 + height / 2);
            gl.glVertex2f(x0 - base2 / 2, y0 - height / 2);

            gl.glEnd();
        }

    }


    /////////////////////REGULAR PLOYGON
    public void drawNRegularPolygon(int numberOfSides, float radius) {
        double x0 = center[0];
        double y0 = center[1];

        gl.glBegin(GL.GL_POLYGON);
        for (int k = 0; k < numberOfSides; k++) {
            gl.glVertex2d(
                    x0 + radius * Math.cos((2 * Math.PI / numberOfSides) * k),
                    y0 + radius * Math.sin((2 * Math.PI / numberOfSides) * k)
            );
        }
        gl.glEnd();
    }


    ///////COLORS////////////////////////
    public void setColor(float red, float green, float blue) {
        gl.glColor3f(red, green, blue);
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


    /////////////GRID/////////////////////

    public void drawGrid(GL gl, int width, int height) {


        //////horizontal lines
        gl.glColor3f(0.2f, 0.2f, 0.2f);
        gl.glBegin(GL.GL_LINES);
        for (int x = -width / 2; x < width / 2; x += 10) {
            gl.glVertex2d(x, height / 2);
            gl.glVertex2d(x, -height / 2);
        }
        gl.glEnd();
        /////vertical lines
        gl.glColor3f(0.2f, 0.2f, 0.2f);
        gl.glBegin(GL.GL_LINES);
        for (int y = -height / 2; y < height / 2; y += 10) {
            gl.glVertex2d(width / 2, y);
            gl.glVertex2d(-width / 2, y);
        }
        gl.glEnd();

        //////x_Axis//////\
        gl.glColor3f(0.0f, 0.5f, 0.0f);

        gl.glBegin(GL.GL_LINES);
        gl.glVertex2d(-width / 2 + 10, 0);
        gl.glVertex2d(width / 2 - 10, 0);
        gl.glEnd();
        //////y-axis///////

        gl.glBegin(GL.GL_LINES);
        gl.glVertex2d(0.0f, height / 2 - 10);
        gl.glVertex2d(0.0f, -height / 2 + 10);
        gl.glEnd();


        gl.glBegin(GL.GL_TRIANGLES);
        gl.glVertex2d(width / 2, 0);
        gl.glVertex2d(width / 2 - 10, -5.0);
        gl.glVertex2d(width / 2 - 10, 5.0);

        gl.glVertex2d(-width / 2, 0);
        gl.glVertex2d(-width / 2 + 10, -5.0);
        gl.glVertex2d(-width / 2 + 10, 5.0);

        gl.glVertex2d(0, height / 2);
        gl.glVertex2d(5.0, height / 2 - 10);
        gl.glVertex2d(-5.0, height / 2 - 10);

        gl.glVertex2d(0, -height / 2);
        gl.glVertex2d(5.0, -height / 2 + 10);
        gl.glVertex2d(-5.0, -height / 2 + 10);


        gl.glEnd();

    }


}
