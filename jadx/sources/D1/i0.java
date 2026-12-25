package D1;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i0 f3228e = new i0(0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f3229f = G1.Y.G0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f3230g = G1.Y.G0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f3231h = G1.Y.G0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3235d;

    public i0(int i10, int i11) {
        this(i10, i11, 1.0f);
    }

    public static i0 a(Bundle bundle) {
        return new i0(bundle.getInt(f3229f, 0), bundle.getInt(f3230g, 0), bundle.getFloat(f3231h, 1.0f));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        int i10 = this.f3232a;
        if (i10 != 0) {
            bundle.putInt(f3229f, i10);
        }
        int i11 = this.f3233b;
        if (i11 != 0) {
            bundle.putInt(f3230g, i11);
        }
        float f10 = this.f3235d;
        if (f10 != 1.0f) {
            bundle.putFloat(f3231h, f10);
        }
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i0) {
            i0 i0Var = (i0) obj;
            if (this.f3232a == i0Var.f3232a && this.f3233b == i0Var.f3233b && this.f3235d == i0Var.f3235d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((217 + this.f3232a) * 31) + this.f3233b) * 31) + Float.floatToRawIntBits(this.f3235d);
    }

    public i0(int i10, int i11, float f10) {
        this.f3232a = i10;
        this.f3233b = i11;
        this.f3234c = 0;
        this.f3235d = f10;
    }
}
