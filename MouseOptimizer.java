package com.mobile.controller;

import android.hardware.input.InputManager;
import android.view.InputDevice;
import android.view.MotionEvent;

public class MouseOptimizer {

    private float smoothedX, smoothedY;
    private final float alpha = 0.35f; // Hệ số EMA: 0.2 = rất mượt, 0.6 = phản hồi cao

    /** EMA filter giảm rung (jitter) khi kéo chuột */
    public float[] smooth(float rawX, float rawY) {
        smoothedX = alpha * rawX + (1 - alpha) * smoothedX;
        smoothedY = alpha * rawY + (1 - alpha) * smoothedY;
        return new float[]{smoothedX, smoothedY};
    }

    /** Bẻ tâm Free Fire: nếu delta nhỏ thì hút về tâm màn hình */
    public float[] snapToCenter(float x, float y, int centerX, int centerY, float deadZone) {
        float dx = x - centerX, dy = y - centerY;
        float dist = (float) Math.hypot(dx, dy);
        if (dist < deadZone) {
            // hút nhẹ về tâm
            x -= dx * 0.15f;
            y -= dy * 0.15f;
        }
        return new float[]{x, y};
    }

    /** Ổn định khi bắn: khóa trục Y trong 120ms để tâm không lố đầu */
    private long lastFireTime = 0;
    public float[] stabilizeFire(float y) {
        long now = System.currentTimeMillis();
        if (now - lastFireTime < 120) {
            return new float[]{lastFireY}; // giữ nguyên Y cũ
        }
        lastFireTime = now;
        return new float[]{y};
    }
    private float lastFireY = 0;
}
