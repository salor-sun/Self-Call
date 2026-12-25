package D1;

import G1.AbstractC0879a;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final M f2939d = new M(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2940e = G1.Y.G0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2941f = G1.Y.G0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2944c;

    public M(float f10) {
        this(f10, 1.0f);
    }

    public static M a(Bundle bundle) {
        return new M(bundle.getFloat(f2940e, 1.0f), bundle.getFloat(f2941f, 1.0f));
    }

    public long b(long j10) {
        return j10 * ((long) this.f2944c);
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putFloat(f2940e, this.f2942a);
        bundle.putFloat(f2941f, this.f2943b);
        return bundle;
    }

    public M d(float f10) {
        return new M(f10, this.f2943b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && M.class == obj.getClass()) {
            M m10 = (M) obj;
            if (this.f2942a == m10.f2942a && this.f2943b == m10.f2943b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f2942a)) * 31) + Float.floatToRawIntBits(this.f2943b);
    }

    public String toString() {
        return G1.Y.J("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f2942a), Float.valueOf(this.f2943b));
    }

    public M(float f10, float f11) {
        AbstractC0879a.a(f10 > 0.0f);
        AbstractC0879a.a(f11 > 0.0f);
        this.f2942a = f10;
        this.f2943b = f11;
        this.f2944c = Math.round(f10 * 1000.0f);
    }
}
