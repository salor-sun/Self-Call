package p088g2;

import G1.AbstractC0895q;
import G1.L;
import android.opengl.Matrix;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f35667a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f35668b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L f35669c = new L();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35670d;

    public static void a(float[] fArr, float[] fArr2) {
        AbstractC0895q.o(fArr);
        float f10 = fArr2[10];
        float f11 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        float f12 = fArr2[10];
        fArr[0] = f12 / fSqrt;
        float f13 = fArr2[8];
        fArr[2] = f13 / fSqrt;
        fArr[8] = (-f13) / fSqrt;
        fArr[10] = f12 / fSqrt;
    }

    private static void b(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = -fArr2[1];
        float f12 = -fArr2[2];
        float length = Matrix.length(f10, f11, f12);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
        } else {
            AbstractC0895q.o(fArr);
        }
    }

    public boolean c(float[] fArr, long j10) {
        float[] fArr2 = (float[]) this.f35669c.j(j10);
        if (fArr2 == null) {
            return false;
        }
        b(this.f35668b, fArr2);
        if (!this.f35670d) {
            a(this.f35667a, this.f35668b);
            this.f35670d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f35667a, 0, this.f35668b, 0);
        return true;
    }

    public void d() {
        this.f35669c.c();
        this.f35670d = false;
    }

    public void e(long j10, float[] fArr) {
        this.f35669c.a(j10, fArr);
    }
}
