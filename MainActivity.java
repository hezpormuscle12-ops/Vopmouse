package com.mobile.controller;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.*;
import rikka.shizuku.Shizuku;

public class MainActivity extends Activity {
    private static final int REQ_SHIZUKU = 100;
    private static final int REQ_OVERLAY = 101;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(40, 80, 40, 40);

        TextView title = new TextView(this);
        title.setText("🎮 Mobile Controller");
        title.setTextSize(24);

        Button btnShizuku = new Button(this);
        btnShizuku.setText("1. Cấp quyền Shizuku");
        btnShizuku.setOnClickListener(v -> {
            if (!Shizuku.pingBinder()) {
                Toast.makeText(this, "Cài Shizuku trước!", Toast.LENGTH_LONG).show();
                return;
            }
            ShizukuBridge.requestPermission(REQ_SHIZUKU);
        });

        Button btnOverlay = new Button(this);
        btnOverlay.setText("2. Cấp quyền Overlay");
        btnOverlay.setOnClickListener(v -> {
            Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName()));
            startActivityForResult(i, REQ_OVERLAY);
        });

        Button btnStart = new Button(this);
        btnStart.setText("3. Bắt đầu tối ưu");
        btnStart.setOnClickListener(v -> {
            if (ShizukuBridge.isReady()) {
                ShizukuBridge.optimizeMouse(1000);
                startForegroundService(new Intent(this, OverlayService.class));
                Toast.makeText(this, "Đã tối ưu!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Cấp Shizuku trước!", Toast.LENGTH_SHORT).show();
            }
        });

        root.addView(title);
        root.addView(btnShizuku);
        root.addView(btnOverlay);
        root.addView(btnStart);
        setContentView(root);
    }
}
