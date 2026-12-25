package R2;

import G1.AbstractC0879a;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class Q6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f14681d = G1.Y.G0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f14682e = G1.Y.G0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f14683f = G1.Y.G0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f14686c;

    public Q6(int i10, String str) {
        this(i10, str, Bundle.EMPTY);
    }

    public static Q6 a(Bundle bundle) {
        int i10 = bundle.getInt(f14681d, 1000);
        String string = bundle.getString(f14682e, "");
        Bundle bundle2 = bundle.getBundle(f14683f);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new Q6(i10, string, bundle2);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f14681d, this.f14684a);
        bundle.putString(f14682e, this.f14685b);
        if (!this.f14686c.isEmpty()) {
            bundle.putBundle(f14683f, this.f14686c);
        }
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q6)) {
            return false;
        }
        Q6 q10 = (Q6) obj;
        return this.f14684a == q10.f14684a && Objects.equals(this.f14685b, q10.f14685b);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f14684a), this.f14685b);
    }

    public Q6(int i10, String str, Bundle bundle) {
        boolean z10 = true;
        if (i10 >= 0 && i10 != 1) {
            z10 = false;
        }
        AbstractC0879a.a(z10);
        this.f14684a = i10;
        this.f14685b = str;
        this.f14686c = bundle;
    }
}
