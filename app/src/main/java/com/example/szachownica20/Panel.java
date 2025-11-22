package com.example.szachownica20;

import static java.lang.Math.min;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

public class Panel extends View {
    private final Paint paint1 = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint paint2 = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final int rows = 8;
    private final int cols = 8;
    private float leftOffset;
    private float topOffset;
    private float squareSize;

    public Panel(Context context) {
        super(context);
        paint1.setStyle(Paint.Style.FILL);
        paint2.setStyle(Paint.Style.FILL);
        paint1.setColor(0xFF000000);
        paint2.setColor(0xFFFFFFFF);
    }

    public void setSquareColors(int colorA, int colorB) {
        paint1.setColor(colorA);
        paint2.setColor(colorB);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        float boardSize = min(w, h);
        squareSize = boardSize / cols;
        leftOffset = (w - boardSize) / 2f;
        topOffset = (h - boardSize) / 2f;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        canvas.drawColor(0xFF888888);
        RectF r = new RectF();
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                float left = leftOffset + col * squareSize;
                float top = topOffset + row * squareSize;
                r.set(left, top, left + squareSize, top + squareSize);
                if ((row + col) % 2 == 0) {
                    canvas.drawRect(r, paint1);
                } else {
                    canvas.drawRect(r, paint2);
                }
            }
        }
    }
}
