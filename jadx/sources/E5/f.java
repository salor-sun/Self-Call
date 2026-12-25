package E5;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class f implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f4589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f4590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f4591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SensorManager f4592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f4593g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4594h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f4595i;

    public interface a {
        void a();
    }

    public f(a aVar, int i10) {
        n.g(aVar, "shakeListener");
        this.f4587a = aVar;
        this.f4588b = i10;
    }

    private final boolean a(float f10) {
        return Math.abs(f10) > 13.042845f;
    }

    private final void b(long j10) {
        if (this.f4594h >= this.f4588b * 8) {
            d();
            this.f4587a.a();
        }
        if (j10 - this.f4595i > g.f4597b) {
            d();
        }
    }

    private final void c(long j10) {
        this.f4595i = j10;
        this.f4594h++;
    }

    private final void d() {
        this.f4594h = 0;
        this.f4589c = 0.0f;
        this.f4590d = 0.0f;
        this.f4591e = 0.0f;
    }

    public final void e(SensorManager sensorManager) {
        n.g(sensorManager, "manager");
        Sensor defaultSensor = sensorManager.getDefaultSensor(1);
        if (defaultSensor == null) {
            return;
        }
        this.f4592f = sensorManager;
        this.f4593g = -1L;
        sensorManager.registerListener(this, defaultSensor, 2);
        this.f4595i = 0L;
        d();
    }

    public final void f() {
        SensorManager sensorManager = this.f4592f;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        this.f4592f = null;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
        n.g(sensor, "sensor");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        n.g(sensorEvent, "sensorEvent");
        if (sensorEvent.timestamp - this.f4593g < g.f4596a) {
            return;
        }
        float[] fArr = sensorEvent.values;
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2] - 9.80665f;
        this.f4593g = sensorEvent.timestamp;
        if (a(f10) && this.f4589c * f10 <= 0.0f) {
            c(sensorEvent.timestamp);
            this.f4589c = f10;
        } else if (a(f11) && this.f4590d * f11 <= 0.0f) {
            c(sensorEvent.timestamp);
            this.f4590d = f11;
        } else if (a(f12) && this.f4591e * f12 <= 0.0f) {
            c(sensorEvent.timestamp);
            this.f4591e = f12;
        }
        b(sensorEvent.timestamp);
    }
}
