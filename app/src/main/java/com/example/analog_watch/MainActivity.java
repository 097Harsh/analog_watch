package com.example.analog_watch;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Fullscreen (Jarvis style)
        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN
        );

        // Set custom view directly (NO XML)
        setContentView(new DemoAnalogClock(this));
    }

    //  INNER CLASS: Analog Clock View
    class DemoAnalogClock extends View {

        private Paint circlePaint, hourPaint, minutePaint, secondPaint, centerPaint;
        private int radius;
        private Handler handler = new Handler();

        public DemoAnalogClock(Context context) {
            super(context);
            init();
            startClock();
        }

        private void init() {

            // Outer HUD circle
            circlePaint = new Paint();
            circlePaint.setColor(Color.CYAN);
            circlePaint.setStyle(Paint.Style.STROKE);
            circlePaint.setStrokeWidth(8);
            circlePaint.setAntiAlias(true);
            circlePaint.setShadowLayer(20, 0, 0, Color.CYAN);

            // Hour hand
            hourPaint = new Paint();
            hourPaint.setColor(Color.WHITE);
            hourPaint.setStrokeWidth(12);
            hourPaint.setAntiAlias(true);

            // Minute hand
            minutePaint = new Paint();
            minutePaint.setColor(Color.CYAN);
            minutePaint.setStrokeWidth(8);
            minutePaint.setAntiAlias(true);

            // Second hand
            secondPaint = new Paint();
            secondPaint.setColor(Color.RED);
            secondPaint.setStrokeWidth(4);
            secondPaint.setAntiAlias(true);

            // Center dot
            centerPaint = new Paint();
            centerPaint.setColor(Color.CYAN);
            centerPaint.setStyle(Paint.Style.FILL);
            centerPaint.setAntiAlias(true);

            // Enable glow
            setLayerType(LAYER_TYPE_SOFTWARE, null);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            canvas.drawColor(Color.parseColor("#050B14")); // background

            int cx = getWidth() / 2;
            int cy = getHeight() / 2;
            radius = Math.min(cx, cy) - 40;

            // Draw outer circle
            canvas.drawCircle(cx, cy, radius, circlePaint);

            Calendar calendar = Calendar.getInstance();

            float hour = calendar.get(Calendar.HOUR);
            float minute = calendar.get(Calendar.MINUTE);
            float second = calendar.get(Calendar.SECOND);

            // Angles
            float hourAngle = (hour + minute / 60f) * 30f;
            float minuteAngle = minute * 6f;
            float secondAngle = second * 6f;

            // Draw hands
            drawHand(canvas, hourAngle, radius * 0.5f, hourPaint);
            drawHand(canvas, minuteAngle, radius * 0.7f, minutePaint);
            drawHand(canvas, secondAngle, radius * 0.9f, secondPaint);

            // Center circle
            canvas.drawCircle(cx, cy, 12, centerPaint);
        }

        private void drawHand(Canvas canvas, float angle, float length, Paint paint) {
            int cx = getWidth() / 2;
            int cy = getHeight() / 2;

            double rad = Math.toRadians(angle - 90);
            float x = (float) (cx + length * Math.cos(rad));
            float y = (float) (cy + length * Math.sin(rad));

            canvas.drawLine(cx, cy, x, y, paint);
        }

        private void startClock() {
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    invalidate(); // redraw every second
                    handler.postDelayed(this, 1000);
                }
            }, 1000);
        }
    }
}