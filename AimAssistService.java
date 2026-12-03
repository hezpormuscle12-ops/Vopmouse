package com.mobile.controller;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.view.accessibility.AccessibilityEvent;

public class AimAssistService extends AccessibilityService {

    public static AimAssistService instance;
    private static final int CX = 540, CY = 960; // tâm màn hình (cập nhật theo độ phân giải)

    @Override public void onServiceConnected() { instance = this; }

    /** Hút tâm nhẹ: dispatch gesture 1px về phía tâm */
    public void microPull(float fromX, float fromY) {
        float dx = (CX - fromX) * 0.02f;
        float dy = (CY - fromY) * 0.02f;
        Path p = new Path();
        p.moveTo(fromX, fromY);
        p.lineTo(fromX + dx, fromY + dy);
        GestureDescription g = new GestureDescription.Builder()
            .addStroke(new GestureDescription.StrokeDescription(p, 0, 8))
            .build();
        dispatchGesture(g, null, null);
    }

    /** Bắn ổn định: giữ tâm 100ms */
    public void holdAim() {
        Path p = new Path();
        p.moveTo(CX, CY);
        p.lineTo(CX, CY); // giữ nguyên
        GestureDescription g = new GestureDescription.Builder()
            .addStroke(new GestureDescription.StrokeDescription(p, 0, 100))
            .build();
        dispatchGesture(g, null, null);
    }

    @Override public void onAccessibilityEvent(AccessibilityEvent e) {}
    @Override public void onInterrupt() {}
}
