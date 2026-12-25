package D1;

import G1.AbstractC0879a;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class P extends O {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2969d = G1.Y.G0(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2970e = G1.Y.G0(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f2972c;

    public P(int i10) {
        AbstractC0879a.b(i10 > 0, "maxStars must be a positive integer");
        this.f2971b = i10;
        this.f2972c = -1.0f;
    }

    public static P d(Bundle bundle) {
        AbstractC0879a.a(bundle.getInt(O.f2968a, -1) == 2);
        int i10 = bundle.getInt(f2969d, 5);
        float f10 = bundle.getFloat(f2970e, -1.0f);
        return f10 == -1.0f ? new P(i10) : new P(i10, f10);
    }

    @Override // D1.O
    public boolean b() {
        return this.f2972c != -1.0f;
    }

    @Override // D1.O
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(O.f2968a, 2);
        bundle.putInt(f2969d, this.f2971b);
        bundle.putFloat(f2970e, this.f2972c);
        return bundle;
    }

    public int e() {
        return this.f2971b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof P)) {
            return false;
        }
        P p10 = (P) obj;
        return this.f2971b == p10.f2971b && this.f2972c == p10.f2972c;
    }

    public float f() {
        return this.f2972c;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f2971b), Float.valueOf(this.f2972c));
    }

    public P(int i10, float f10) {
        boolean z10 = false;
        AbstractC0879a.b(i10 > 0, "maxStars must be a positive integer");
        if (f10 >= 0.0f && f10 <= i10) {
            z10 = true;
        }
        AbstractC0879a.b(z10, "starRating is out of range [0, maxStars]");
        this.f2971b = i10;
        this.f2972c = f10;
    }
}
