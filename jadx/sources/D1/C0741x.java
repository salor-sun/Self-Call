package D1;

import G1.AbstractC0879a;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: D1.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0741x extends O {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3413d = G1.Y.G0(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f3414e = G1.Y.G0(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3416c;

    public C0741x() {
        this.f3415b = false;
        this.f3416c = false;
    }

    public static C0741x d(Bundle bundle) {
        AbstractC0879a.a(bundle.getInt(O.f2968a, -1) == 0);
        return bundle.getBoolean(f3413d, false) ? new C0741x(bundle.getBoolean(f3414e, false)) : new C0741x();
    }

    @Override // D1.O
    public boolean b() {
        return this.f3415b;
    }

    @Override // D1.O
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(O.f2968a, 0);
        bundle.putBoolean(f3413d, this.f3415b);
        bundle.putBoolean(f3414e, this.f3416c);
        return bundle;
    }

    public boolean e() {
        return this.f3416c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0741x)) {
            return false;
        }
        C0741x c0741x = (C0741x) obj;
        return this.f3416c == c0741x.f3416c && this.f3415b == c0741x.f3415b;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f3415b), Boolean.valueOf(this.f3416c));
    }

    public C0741x(boolean z10) {
        this.f3415b = true;
        this.f3416c = z10;
    }
}
