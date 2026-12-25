package p253s;

import p001a0.N;

/* JADX INFO: renamed from: s.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2972v implements InterfaceC2973w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f42757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f42758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f42759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f42760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f42761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f42762f;

    public C2972v(float f10, float f11, float f12, float f13) {
        this.f42757a = f10;
        this.f42758b = f11;
        this.f42759c = f12;
        this.f42760d = f13;
        if (!((Float.isNaN(f10) || Float.isNaN(f11) || Float.isNaN(f12) || Float.isNaN(f13)) ? false : true)) {
            I.a("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f10 + ", " + f11 + ", " + f12 + ", " + f13 + '.');
        }
        long jB = N.b(0.0f, f11, f13, 1.0f, new float[5], 0);
        this.f42761e = Float.intBitsToFloat((int) (jB >> 32));
        this.f42762f = Float.intBitsToFloat((int) (jB & 4294967295L));
    }

    private final void b(float f10) {
        throw new IllegalArgumentException("The cubic curve with parameters (" + this.f42757a + ", " + this.f42758b + ", " + this.f42759c + ", " + this.f42760d + ") has no solution at " + f10);
    }

    @Override // p253s.InterfaceC2973w
    public float a(float f10) {
        if (f10 > 0.0f && f10 < 1.0f) {
            float fMax = Math.max(f10, 1.1920929E-7f);
            float fE = N.e(0.0f - fMax, this.f42757a - fMax, this.f42759c - fMax, 1.0f - fMax);
            if (Float.isNaN(fE)) {
                b(f10);
            }
            f10 = N.c(this.f42758b, this.f42760d, fE);
            float f11 = this.f42761e;
            float f12 = this.f42762f;
            if (f10 < f11) {
                f10 = f11;
            }
            if (f10 > f12) {
                return f12;
            }
        }
        return f10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2972v)) {
            return false;
        }
        C2972v c2972v = (C2972v) obj;
        return this.f42757a == c2972v.f42757a && this.f42758b == c2972v.f42758b && this.f42759c == c2972v.f42759c && this.f42760d == c2972v.f42760d;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f42757a) * 31) + Float.hashCode(this.f42758b)) * 31) + Float.hashCode(this.f42759c)) * 31) + Float.hashCode(this.f42760d);
    }

    public String toString() {
        return "CubicBezierEasing(a=" + this.f42757a + ", b=" + this.f42758b + ", c=" + this.f42759c + ", d=" + this.f42760d + ')';
    }
}
