package Assignments.Village;

import Assignments.DrawingUtilities.PrimitiveShapes;

import javax.media.opengl.GL;

public class House extends PrimitiveShapes {
    public House(GL gl) {
        super(gl);
    }

//    public void drawHouse1(float[] center, float width, float length) {
//        setCenter(center);
//        float x0 = getCenter()[0];
//        float y0 = getCenter()[1];
//        float[] temp = center;
//
//        setCenter(x0, y0);
//        drawRectangle(width, length);
//        y0 = y0 + (8.0f / 12.0f) * length;
//        setHexColor(gl ,"");
//        setCenter(x0, y0);
//        drawTrapiezium(width, width / 2.0f, -length / 3.0f);
//        x0 = x0 - (width / 4.0f);
//        y0 = y0 + 15.0f;
//        setCenter(x0, y0);
//        setHexColor(gl ,"#662E15");
//        drawRectangle(width / 8.0f, length);
//    }

    public void drawHouse1(float centerX, float centerY, float width, float length) {
        setCenter(centerX, centerY);
        float x0 = centerX;
        float y0 = centerY;


        drawRectangle(width, length);
        y0 = y0 + (8.0f / 12.0f) * length;
        setHexColor(gl ,"#7D602D");
        setCenter(x0, y0);
        drawTrapiezium(width, width / 2.0f, -length / 3.0f);
//        x0 = x0 - (width / 4.0f);
//        y0 = y0 + 15.0f;
//        setCenter(x0, y0);
//        setHexColor(gl ,"#662E15");
//        drawRectangle(width / 8.0f, length);
        setHexColor(gl ,"#0CB7CF");

        setCenter(centerX - width /4.5f , centerY + length /4.0f);
        drawRectangle(width/6.0f , width/6.0f);

        setCenter(centerX + width /4.5f , centerY + length /4.0f);
        drawRectangle(width/6.0f , width/6.0f);

        setHexColor(gl,"#595244");
        setCenter(centerX  , centerY - length /4.0f);
        drawRectangle(width/8.0f , length/2.0f);
    }


    public void drawHouse2(float centerX, float centerY, float width, float length) {
        setCenter(centerX, centerY);
        float x0 = getCenter()[0];
        float y0 = getCenter()[1];


        drawRectangle(width, length);




        setHexColor(gl ,"#7D602D");
        setCenter(centerX, centerY + length/2 + width * ((float)Math.sqrt(3.0))/4.0f );
        drawEquiTriangle(width);

        setHexColor(gl ,"#0CB7CF");

        setCenter(centerX - width /4.5f , centerY + length /4.0f);
        drawRectangle(width/6.0f , width/6.0f);

        setCenter(centerX + width /4.5f , centerY + length /4.0f);
        drawRectangle(width/6.0f , width/6.0f);

        setHexColor(gl,"#595244");
        setCenter(centerX  , centerY - length /4.0f);
        drawRectangle(width/8.0f , length/2.0f);




    }

    public void drawHouse3(float centerX, float centerY, float width, float length) {
        setCenter(centerX, centerY);
        float x0 = getCenter()[0];
        float y0 = getCenter()[1];


        drawRectangle(width, length);




        setHexColor(gl ,"#7D602D");
        setCenter(centerX, centerY + length/2 +length/2 );
        drawIsoTriangle(width , length * 3/2);

        setHexColor(gl ,"#0CB7CF");

        setCenter(centerX - width /4.5f , centerY + length /4.0f);
        drawRectangle(width/6.0f , width/6.0f);

        setCenter(centerX + width /4.5f , centerY + length /4.0f);
        drawRectangle(width/6.0f , width/6.0f);

        setHexColor(gl,"#595244");
        setCenter(centerX  , centerY - length /4.0f);
        drawRectangle(width/8.0f , length/2.0f);

    }

}
