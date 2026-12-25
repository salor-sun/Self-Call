package D1;

import G1.AbstractC0879a;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class K extends O {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2928c = G1.Y.G0(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f2929b;

    public K() {
        this.f2929b = -1.0f;
    }

    public static K d(Bundle bundle) {
        AbstractC0879a.a(bundle.getInt(O.f2968a, -1) == 1);
        float f10 = bundle.getFloat(f2928c, -1.0f);
        return f10 == -1.0f ? new K() : new K(f10);
    }

    @Override // D1.O
    public boolean b() {
        return this.f2929b != -1.0f;
    }

    @Override // D1.O
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(O.f2968a, 1);
        bundle.putFloat(f2928c, this.f2929b);
        return bundle;
    }

    public float e() {
        return this.f2929b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof K) && this.f2929b == ((K) obj).f2929b;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.f2929b));
    }

    public K(float f10) {
        AbstractC0879a.b(f10 >= 0.0f && f10 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f2929b = f10;
    }
}
