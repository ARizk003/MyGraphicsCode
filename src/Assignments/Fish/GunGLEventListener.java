package Assignments.Fish;

import Assignments.DrawingUtilities.PrimitiveShapes;

import java.awt.event.KeyEvent;
import javax.media.opengl.GL;
import javax.media.opengl.GLAutoDrawable;
import javax.media.opengl.GLEventListener;
import javax.swing.JOptionPane;

public class GunGLEventListener implements GLEventListener {

    private static final int MIN_X = 0;
    private static final int MAX_X = 1700;
    private static final int MIN_Y = 0;
    private static final int MAX_Y = 900;
    private static final int DI = 50;
    private static final int DJ = 50;
    private static final int BULLET_MARGIN = 2;
    private static final int GUN_MARGIN = 6;
    private static final int MAX_ENEMIES = 2;
    private final int NUMBER_OF_DIRECTIONS = 8;
    private final int MAX_BALLS = 10;

    public static int count = 10;
    private final double ONE_DEGREE = (Math.PI / 180);
    private final double THREE_SIXTY = 2 * Math.PI;
    private final int[] OPP_UP = {3, 4, 5};
    private final int[] OPP_DOWN = {0, 1, 2};
    private final int[] OPP_RIGHT = {2, 5, 7};
    private final int[] OPP_LEFT = {1, 4, 6};
    private final int[] OPP_UP_RIGHT = {2, 5, 7};
    private final int[] OPP_UP_LEFT = {1, 4, 6};
    private final int[] OPP_DOWN_RIGHT = {2, 5, 7};
    private final int[] OPP_DOWN_LEFT = {1, 4, 6};
    // 0=empty & 1=gun & 2= enemy
    private int[][] entity = new int[DI+1][DJ+1];
    // 0= empty & 1=bullet
    private int[][] bullet = new int[DI][DJ];
    private int gunX;
    private int gunY;
    private int[] direction = new int[MAX_BALLS];
    private PrimitiveShapes brush;
    private double ballRadius;
    private int ballXPosition[] = new int[MAX_BALLS];
    private int ballYPosition[] = new int[MAX_BALLS];

    @Override
    public void init(GLAutoDrawable glAutoDrawable) {
        GL gl = glAutoDrawable.getGL();
        brush = new PrimitiveShapes(gl);
        gl.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);

        gl.glMatrixMode(GL.GL_PROJECTION);
        gl.glLoadIdentity();

        gl.glOrtho(MIN_X, MAX_X, MIN_Y, MAX_Y, -1.0, 1.0);

        gunX = 2;
        gunY = DJ / 2;
        generateEnemies();
    }

    @Override
    public void display(GLAutoDrawable glAutoDrawable) {
        GL gl = glAutoDrawable.getGL();
        brush = new PrimitiveShapes(gl);
        gl.glClear(GL.GL_COLOR_BUFFER_BIT);


        moveBullets();

        resolveCollision();

        drawGun(gl);
        for (int i = 0; i < MAX_BALLS; i++) {
//            moveEnemies(i);
            drawEnemies(gl);
        }
        drawBullets(gl);

    }

    private void drawBullets(GL gl) {
        for (int i = 0; i < DI; i++) {
            for (int j = 0; j < DJ; j++) {
                if (bullet[i][j] == 1) {
                    drawBullet(gl, i, j);
                }
            }
        }
    }

    private void drawBullet(GL gl, int x, int y) {
        gl.glPointSize(5.0f);
        gl.glColor3f(1.0f, 0.0f, 0.0f);
        gl.glBegin(GL.GL_POINTS);
        gl.glVertex2i(convertX(x), convertY(y));
        gl.glEnd();
    }

    private void drawEnemies(GL gl) {
        for (int i = 0; i < DI; i++) {
            for (int j = 0; j < DJ; j++) {
                if (entity[i][j] == 2) {
                    drawEnemy(gl, brush, i, j);
                }
            }
        }
    }

    private void drawEnemy(GL gl, PrimitiveShapes brush, int x, int y) {
        gl.glPointSize(20.0f);
        gl.glColor3f(1.0f, 1.0f, 0.0f);
//    gl.glBegin(GL.GL_POLYGON);
//    gl.glVertex2i(convertX(x), convertY(y));
//    gl.glEnd();
        brush.setCenter(convertX(x), convertY(y));
        brush.drawDisc(20.f);
    }

    private void drawGun(GL gl) {
        gl.glPointSize(20.0f);
        gl.glColor3f(0.0f, 0.0f, 1.0f);
        gl.glBegin(GL.GL_POINTS);
        gl.glVertex2i(convertX(gunX), convertY(gunY));
        gl.glEnd();
    }

    private void resolveCollision() {
        resolveBulletCollision();
        resolveGunCollision();
    }

    private void resolveBulletCollision() {
        for (int i = 0; i < DI; i++) {
            for (int j = 0; j < DJ; j++) {
                for (int k = Math.max(0, j - BULLET_MARGIN); k < Math.min(DJ, j + BULLET_MARGIN + 1); k++) {
                    if (bullet[i][k] == 1 && entity[i][k] == 2) {
                        bullet[i][k] = 0;
                        entity[i][k] = 0;
                        break;
                    }
                }
            }
        }
    }

    private void resolveGunCollision() {

        for (int i = 0; i < DI; i++) {
            for (int j = 0; j < DJ; j++) {
                for (int k = Math.max(0, j - GUN_MARGIN); k < Math.min(DJ, j + GUN_MARGIN + 1); k++) {
                    if (entity[i][k] == 2 && i == gunX && k == gunY) {

                        entity[i][k] = 0;
                        count--;
                    }
                }
            }
        }
        if(count == 0){
            System.out.println("GameOver");
            JOptionPane.showMessageDialog(null, "GameOver.", "GameOver",
                JOptionPane.WARNING_MESSAGE);
            System.exit(0);
        }
    }

    private void generateEnemies() {
//    int cnt = MAX_ENEMIES;
//        for (int i = 0; i < 2; i++) {
//            int x = (int) (Math.random() * DI);
//            int y = (int) (Math.random() * DJ);
//            entity[x][y] = 2;
//        }
        for (int i = 0; i < MAX_BALLS; i++) {
            ballXPosition[i] = randNum(MIN_X, MAX_X);
            ballYPosition[i] = randNum(MIN_Y, MAX_Y);
            direction[i] = (int) (Math.random() * NUMBER_OF_DIRECTIONS);

            entity[antiConvertX((int) ballXPosition[i])][antiConvertY((int) ballYPosition[i])] = 2;
        }
    }

    private void moveBullets() {
        for (int i = DI - 2; i >= 0; i--) {
            for (int j = 0; j < DJ; j++) {
                if (bullet[i][j] == 1) {
                    bullet[i][j] = 0;
                    bullet[i + 1][j] = 1;
                }
            }
        }

        for (int j = 0; j < DJ; j++) {
            if (bullet[DI - 1][j] == 1) {
                bullet[DI - 1][j] = 0;
            }
        }
    }

    private void moveEnemies(int idx) {
//        for (int i = 1; i < DI; i++) {
//            for (int j = 0; j < DJ; j++) {
//                if (entity[i][j] == 2) {
//                    entity[i][j] = 0;
//                    entity[i - 1][j] = 2;
//                } else if (i > DI / 2 && j > DI / 2 && entity[i][j] == 2) {
//                    entity[DI - i][j] = 0;
//                    entity[DI - i][j] = 2;
//                }
//            }
//        }
//
//        for (int j = 0; j < DJ; j++) {
//            if (entity[0][j] == 2) {
//                entity[0][j] = 0;
//            }
//        }

        if (direction[idx] == 0) {
           entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 0;
            ballYPosition[idx]++;
            entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 2;
        } else if (direction[idx] == 1) {
            entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 0;
            ballXPosition[idx]++;
            ballYPosition[idx]++;
            entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 2;
        } else if (direction[idx] == 2) {
           entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 0;
            ballXPosition[idx]--;
            ballYPosition[idx]++;
            entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 2;
        } else if (direction[idx] == 3) {
           entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 0;
            ballYPosition[idx]--;
            entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 2;
        } else if (direction[idx] == 4) {
           entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 0;
            ballXPosition[idx]++;
            ballYPosition[idx]--;
            entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 2;
        } else if (direction[idx] == 5) {
           entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 0;
            ballXPosition[idx]--;
            ballYPosition[idx]--;
            entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 2;
        } else if (direction[idx] == 6) {
           entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 0;
            ballXPosition[idx]++;
            entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 2;
        } else {
           entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 0;
            ballXPosition[idx]--;
            entity[antiConvertX((int) ballXPosition[idx] )][antiConvertY((int) ballYPosition[idx] )] = 2;
        }



        if(direction[idx] == 0) {
            if(ballYPosition[idx] > MAX_Y) {
                direction[idx] = OPP_UP[randNum(0, 3)];
            }
        }

        if(direction[idx] == 1) {
            if(ballXPosition[idx] > MAX_X) {
                direction[idx] = OPP_UP_RIGHT[randNum(0, 3)];
            }
        }

        if(direction[idx] == 2) {
            if(ballXPosition[idx] < MIN_X || ballYPosition[idx] > MAX_Y) {
                direction[idx] = OPP_UP_LEFT[randNum(0, 3)];
            }
        }

        if(direction[idx] == 3) {
            if(ballYPosition[idx] < MIN_Y) {
                direction[idx] = OPP_DOWN[randNum(0, 3)];
            }
        }

        if(direction[idx] == 4) {
            if(ballYPosition[idx] < MIN_Y || ballXPosition[idx] > MAX_X) {
                direction[idx] = OPP_DOWN_RIGHT[randNum(0, 3)];
            }
        }


        if(direction[idx] == 5 || ballXPosition[idx] < MAX_X) {
            if(ballYPosition[idx] < MIN_Y || ballXPosition[idx] < MIN_X) {
                direction[idx] = OPP_DOWN_LEFT[randNum(0, 3)];
            }
        }

        if(direction[idx] == 6) {
            if(ballXPosition[idx] > MAX_X) {
                direction[idx] = OPP_RIGHT[randNum(0, 3)];
            }
        }

        if(direction[idx] == 7) {
            if(ballXPosition[idx] < MIN_X) {
                direction[idx] = OPP_LEFT[randNum(0, 3)];
            }
        }
    }

    private int convertX(int x) {
        return x * MAX_X / DI;
    }

    private int antiConvertX(int x) {
        return x * DI / MAX_X;
    }

    private int convertY(int y) {
        return y * MAX_Y / DJ ;
    }

    private int antiConvertY(int y) {
        return y * DJ / MAX_Y ;
    }

    @Override
    public void reshape(GLAutoDrawable glAutoDrawable, int i, int i1, int i2, int i3) {
    }

    @Override
    public void displayChanged(GLAutoDrawable glAutoDrawable, boolean b, boolean b1) {
    }

    public void updateGunPosition(int code) {

        entity[gunX][gunY] = 0;

        if (code == KeyEvent.VK_UP) {
            gunY++;
        } else if (code == KeyEvent.VK_DOWN) {
            gunY--;
        } else if (code == KeyEvent.VK_RIGHT) {
            gunX++;
        } else if (code == KeyEvent.VK_LEFT) {
            gunX--;
        }

        if (gunX < 0) {
            gunX++;
        }

        if (gunX == DI) {
            gunX--;
        }

        if (gunY < 0) {
            gunY++;
        }

        if (gunY == DJ) {
            gunY--;
        }

        entity[gunX][gunY] = 1;

    }

    public void fireBullet() {
        if (gunY + 1 != DJ) {
            bullet[gunX][gunY + 1] = 1;
        }
    }

    private void drawBall(GL gl, double xBall, double yBall) {
        System.out.println("----" + xBall + " " + yBall);
//    gl.glClear(GL.GL_COLOR_BUFFER_BIT);
        gl.glColor3f(0.5f, 0.0f, 0.5f);
        gl.glBegin(GL.GL_POLYGON);
        for (double a = 0; a < THREE_SIXTY; a += ONE_DEGREE) {
            double x = xBall + ballRadius * (Math.cos(a));
            double y = yBall + ballRadius * (Math.sin(a));
            gl.glVertex2d(x, y);
        }
        gl.glEnd();
    }


    private void updateBallPosition(int idx) {
//
//    if (direction == 1) { // up
//      ballYPosition++;
//    } else if (direction == 2) { // down
//      ballYPosition--;
//    } else if (direction == 3) { // right
//      ballXPosition++;
//    } else { // left
//      ballXPosition--;
//    }


        if (direction[idx] == 0) {
            ballYPosition[idx]++;
        } else if (direction[idx] == 1) {
            ballXPosition[idx]++;
            ballYPosition[idx]++;
        } else if (direction[idx] == 2) {
            ballXPosition[idx]--;
            ballYPosition[idx]++;
        } else if (direction[idx] == 3) {
            ballYPosition[idx]--;
        } else if (direction[idx] == 4) {
            ballXPosition[idx]++;
            ballYPosition[idx]--;
        } else if (direction[idx] == 5) {
            ballXPosition[idx]--;
            ballYPosition[idx]--;
        } else if (direction[idx] == 6) {
            ballXPosition[idx]++;
        } else {
            ballXPosition[idx]--;
        }

        // up -> 3, 4, 5
        // up-right -> 3, 4, 5
        // up-left -> 3, 4, 5

        // down -> 0, 1, 2
        // down-right -> 0, 1, 2
        // down-left -> 0, 1, 2

        // right -> 7, 2, 5

        // left -> 6, 1, 4

        // 0=up, 1=up-right, 2=up-left, 3=down, 4=down-right, 5=down-left, 6=right, 7=left

        if (direction[idx] == 0) {
            if (ballYPosition[idx] > MAX_Y) {
                direction[idx] = OPP_UP[randNum(0, 3)];
            }
        }

        if (direction[idx] == 1) {
            if (ballXPosition[idx] > MAX_X) {
                direction[idx] = OPP_UP_RIGHT[randNum(0, 3)];
            }
        }

        if (direction[idx] == 2) {
            if (ballXPosition[idx] < MIN_X || ballYPosition[idx] > MAX_Y) {
                direction[idx] = OPP_UP_LEFT[randNum(0, 3)];
            }
        }

        if (direction[idx] == 3) {
            if (ballYPosition[idx] < MIN_Y) {
                direction[idx] = OPP_DOWN[randNum(0, 3)];
            }
        }

        if (direction[idx] == 4) {
            if (ballYPosition[idx] < MIN_Y || ballXPosition[idx] > MAX_X) {
                direction[idx] = OPP_DOWN_RIGHT[randNum(0, 3)];
            }
        }


        if (direction[idx] == 5 || ballXPosition[idx] < MAX_X) {
            if (ballYPosition[idx] < MIN_Y || ballXPosition[idx] < MIN_X) {
                direction[idx] = OPP_DOWN_LEFT[randNum(0, 3)];
            }
        }

        if (direction[idx] == 6) {
            if (ballXPosition[idx] > MAX_X) {
                direction[idx] = OPP_RIGHT[randNum(0, 3)];
            }
        }

        if (direction[idx] == 7) {
            if (ballXPosition[idx] < MIN_X) {
                direction[idx] = OPP_LEFT[randNum(0, 3)];
            }
        }

//    if (ballXPosition <MIN_X) {
//      ballXPosition = MAX_X;
//    }
//
//    if (ballXPosition > MAX_X) {
//      ballXPosition =MIN_X;
//    }
//
//    if (ballYPosition < MIN_Y) {
//      ballYPosition = MAX_Y;
//    }
//
//    if (ballYPosition > MAX_Y) {
//      ballYPosition = MIN_Y;
//    }
    }

    private int randNum(double a, double b) {
        return (int) (a + (int) (Math.random() * (b - a)));
    }


}
