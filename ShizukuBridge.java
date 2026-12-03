package com.mobile.controller;

import android.content.pm.PackageManager;
import rikka.shizuku.Shizuku;
import rikka.shizuku.Shell;

public class ShizukuBridge {

    public static boolean isReady() {
        return Shizuku.pingBinder()
            && Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED;
    }

    public static void requestPermission(int code) {
        if (!Shizuku.isPreV11() && !Shizuku.isPreV13() && !Shizuku.shouldShowRequestPermissionRationale()) {
            Shizuku.requestPermission(code);
        }
    }

    /** Chạy lệnh shell với quyền uid 2000 (shell) hoặc 0 nếu root */
    public static String exec(String cmd) {
        if (!isReady()) return "";
        try {
            return Shell.cmd(cmd).exec().out.toString();
        } catch (Exception e) {
            return "ERR: " + e.getMessage();
        }
    }

    /** Tối ưu chuột: tăng pointer speed, bật chế độ tuyến tính */
    public static void optimizeMouse(int speed) {
        exec("settings put system pointer_speed " + speed);
        exec("settings put secure long_press_timeout 300");
        exec("settings put secure tap_duration_threshold 0.0");
        // Giảm jitter bằng cách tăng sample rate USB HID
        exec("setprop persist.sys.hid.sample_rate 1000");
        // Tắt acceleration (nếu ROM hỗ trợ)
        exec("settings put system mouse_acceleration 0");
    }

    /** Bẻ tâm: dùng input swipe điểm nhỏ tại tâm để hút con trỏ */
    public static void aimSnap(int cx, int cy) {
        exec("input motionevent DOWN " + cx + " " + cy);
        exec("input motionevent UP " + cx + " " + cy);
    }
}
