package Assignments.Village;

import Assignments.DrawingUtilities.PrimitiveShapes;

import javax.media.opengl.GL;

public class Human extends PrimitiveShapes {


    public Human(GL gl) {
        super(gl);
    }

    public void drawHuman(float[] center, float width, float length) {
        float x0 = center[0];
        float y0 = center[1];
        setColor(1.0f, 0.0f, 0.0f);
        setCenter(center[0], center[1]);
        drawRectangle( width, length);
        drawShoulder(x0, y0, width, length);
        setColor(0.0f, 0.0f, 0.0f);
        drawHead(x0, y0, width, length);
        drawArms(x0, y0, width, length);
        setColor(0.0f, 0.0f, 0.0f);
        drawLegs(x0, y0, width, length);


    }

    public void drawHuman(float centerX ,float centerY , float width, float length){

//        setColor(1.0f, 0.0f, 0.0f);
        setCenter(centerX, centerY);
        drawRectangle( width, length);
        drawShoulder(centerX, centerY, width, length);
//        setColor(0.0f, 0.0f, 0.0f);
        setHexColor(gl,"#F5BCB9");
        drawHead(centerX, centerY, width, length);
        drawArms(centerX, centerY, width, length);
//        setColor(0.0f, 0.0f, 0.0f);

        drawLegs(centerX, centerY, width, length);
    }

    private void drawShoulder(float x0, float y0, float width, float length) {
        float[] shouldersCenter = new float[]{x0, y0 + (5.0f / 8.0f) * length};
        setCenter(shouldersCenter[0], shouldersCenter[1]);
        float base1, base2, height;
        base1 = width * (6.0f / 8.0f);
        base2 = width;
        height = length / 4.0f;
        drawTrapiezium(base1, base2, height);
    }

    private void drawHead(float x0, float y0, float width, float length) {
        float[] headCenetr = new float[]{x0, y0 + (5.0f / 4.0f) * length};
        setCenter(headCenetr[0], headCenetr[1]);
        float headRadius = length / 2.0f;
        drawDisc(headRadius);
    }

    private void drawArms(float x0, float y0, float width, float length) {
        float shoulderRadius = width / 8.0f;


        //right arm
        float[] rightArmCenter = new float[]{x0 + (5.0f / 8.0f) * width, y0 + length / 2.0f};
        setCenter(rightArmCenter[0], rightArmCenter[1]);
        drawDisc(shoulderRadius);
        drawIsoTriangle(shoulderRadius, -length);

        //left arm
        float[] leftArmCenter = new float[]{x0 - (5.0f / 8.0f) * width, y0 + length / 2.0f};
        setCenter(leftArmCenter[0], leftArmCenter[1]);
        drawDisc(shoulderRadius);
        drawIsoTriangle(shoulderRadius, -length);

        float foreArmRadius = shoulderRadius / 2.0f;
        //right fore arm
        float[] rightForeArmCenter = new float[]{x0 + (5.0f / 8.0f) * width, y0 - length / 2.0f};
        setCenter(rightForeArmCenter[0], rightForeArmCenter[1]);
        drawDisc(foreArmRadius);
        drawIsoTriangle(foreArmRadius, -length);

        //left fore arm
        float[] leftForeArmCenter = new float[]{x0 - (5.0f / 8.0f) * width, y0 - length / 2.0f};
        setCenter(leftForeArmCenter[0], leftForeArmCenter[1]);
        drawDisc(foreArmRadius);
        drawIsoTriangle(foreArmRadius, -length);
    }

    private void drawLegs(float x0, float y0, float width, float length) {


        setHexColor(gl,"#000000");
        float[] hipsCenter = new float[]{x0, y0 - (7.0f / 8.0f) * length};
        setCenter(hipsCenter[0], hipsCenter[1]);
        float hipTop = (6.0f / 8.0f) * width;
        float hipBottom = (4.0f / 8.0f) * width;
        float hipHeight = (3.0f / 4.0f) * length;
        drawTrapiezium(hipTop, hipBottom, hipHeight);


        //Lower Body
        float hipRadius = width / 8.0f;


        setHexColor(gl,"#F5BCB9");
        //right leg
        float[] rightHipCenter = new float[]{x0 + (3.0f / 8.0f) * width, y0 - (5.0f / 4.0f) * length};
        setCenter(rightHipCenter[0], rightHipCenter[1]);
        drawDisc(hipRadius);
        drawIsoTriangle(hipRadius, -2.0f * length);


        //left leg
        float[] leftHipCenter = new float[]{x0 - (3.0f / 8.0f) * width, y0 - (5.0f / 4.0f) * length};
        setCenter(leftHipCenter[0], leftHipCenter[1]);
        drawDisc(hipRadius);
        drawIsoTriangle(hipRadius, -2.0f * length);

    }


}
