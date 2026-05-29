
package com.droid.sensorreader;

import android.app.Activity;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;
import java.util.List;

public class MainActivity extends Activity implements SensorEventListener {
    private TextView tv; private SensorManager sm;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle("SensorReader");
        tv = new TextView(this);
        tv.setPadding(20,20,20,20); tv.setTextSize(11);
        tv.setBackgroundColor(0xFF0D1117); tv.setTextColor(0xFFE6EDF3);
        tv.setText("正在加载传感器...");
        setContentView(tv);
        sm = (SensorManager) getSystemService(SENSOR_SERVICE);
    }

    @Override protected void onResume() {
        super.onResume();
        List<Sensor> sensors = sm.getSensorList(Sensor.TYPE_ALL);
        StringBuilder sb = new StringBuilder("可用传感器: " + sensors.size() + "\n\n");
        for (Sensor s : sensors) {
            sb.append("• ").append(s.getName()).append("\n");
            sb.append("  类型: ").append(s.getType()).append(" | ");
            sb.append("厂商: ").append(s.getVendor()).append("\n");
            sb.append("  范围: ").append(s.getMaximumRange()).append(" | ");
            sb.append("精度: ").append(s.getResolution()).append("\n\n");
            // Register only common sensors
            if (s.getType() <= Sensor.TYPE_PROXIMITY)
                sm.registerListener(this, s, SensorManager.SENSOR_DELAY_NORMAL);
        }
        tv.setText(sb.toString());
    }

    @Override protected void onPause() {
        super.onPause(); sm.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent e) {
        StringBuilder sb = new StringBuilder("传感器: " + e.sensor.getName() + "\n");
        float[] v = e.values;
        for (int i = 0; i < v.length; i++)
            sb.append("值[").append(i).append("]: ").append(v[i]).append("\n");
        tv.setText(sb.toString());
    }

    @Override
    public void onAccuracyChanged(Sensor s, int accuracy) {}
}
