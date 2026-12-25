package D1;

import G1.AbstractC0879a;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class S extends O {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2979d = G1.Y.G0(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2980e = G1.Y.G0(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2982c;

    public S() {
        this.f2981b = false;
        this.f2982c = false;
    }

    public static S d(Bundle bundle) {
        AbstractC0879a.a(bundle.getInt(O.f2968a, -1) == 3);
        return bundle.getBoolean(f2979d, false) ? new S(bundle.getBoolean(f2980e, false)) : new S();
    }

    @Override // D1.O
    public boolean b() {
        return this.f2981b;
    }

    @Override // D1.O
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(O.f2968a, 3);
        bundle.putBoolean(f2979d, this.f2981b);
        bundle.putBoolean(f2980e, this.f2982c);
        return bundle;
    }

    public boolean e() {
        return this.f2982c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof S)) {
            return false;
        }
        S s10 = (S) obj;
        return this.f2982c == s10.f2982c && this.f2981b == s10.f2981b;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f2981b), Boolean.valueOf(this.f2982c));
    }

    public S(boolean z10) {
        this.f2981b = true;
        this.f2982c = z10;
    }
}
