package p088g2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* JADX INFO: loaded from: classes.dex */
final class d implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f35671a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f35672b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f35673c = new float[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f35674d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Display f35675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a[] f35676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f35677g;

    public interface a {
        void a(float[] fArr, float f10);
    }

    public d(Display display, a... aVarArr) {
        this.f35675e = display;
        this.f35676f = aVarArr;
    }

    private float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f35672b);
        SensorManager.getOrientation(this.f35672b, this.f35674d);
        return this.f35674d[2];
    }

    private void b(float[] fArr, float f10) {
        for (a aVar : this.f35676f) {
            aVar.a(fArr, f10);
        }
    }

    private void c(float[] fArr) {
        if (!this.f35677g) {
            c.a(this.f35673c, fArr);
            this.f35677g = true;
        }
        float[] fArr2 = this.f35672b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f35672b, 0, this.f35673c, 0);
    }

    private void d(float[] fArr, int i10) {
        if (i10 != 0) {
            int i11 = 129;
            int i12 = 1;
            if (i10 == 1) {
                i12 = 129;
                i11 = 2;
            } else if (i10 == 2) {
                i12 = 130;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException();
                }
                i11 = 130;
            }
            float[] fArr2 = this.f35672b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f35672b, i11, i12, fArr);
        }
    }

    private static void e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f35671a, sensorEvent.values);
        d(this.f35671a, this.f35675e.getRotation());
        float fA = a(this.f35671a);
        e(this.f35671a);
        c(this.f35671a);
        b(this.f35671a, fA);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
