package R2;

import G1.AbstractC0879a;
import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class S6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f14734e = G1.Y.G0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f14735f = G1.Y.G0(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f14736g = G1.Y.G0(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f14737h = G1.Y.G0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f14739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f14740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q6 f14741d;

    public S6(int i10) {
        this(i10, Bundle.EMPTY);
    }

    public static S6 a(Bundle bundle) {
        Q6 q10;
        int i10 = bundle.getInt(f14734e, -1);
        Bundle bundle2 = bundle.getBundle(f14735f);
        long j10 = bundle.getLong(f14736g, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(f14737h);
        if (bundle3 != null) {
            q10 = Q6.a(bundle3);
        } else {
            q10 = i10 != 0 ? new Q6(i10, "no error message provided") : null;
        }
        Q6 q11 = q10;
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new S6(i10, bundle2, j10, q11);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f14734e, this.f14738a);
        bundle.putBundle(f14735f, this.f14739b);
        bundle.putLong(f14736g, this.f14740c);
        Q6 q10 = this.f14741d;
        if (q10 != null) {
            bundle.putBundle(f14737h, q10.b());
        }
        return bundle;
    }

    public S6(int i10, Bundle bundle) {
        this(i10, bundle, SystemClock.elapsedRealtime(), null);
    }

    private S6(int i10, Bundle bundle, long j10, Q6 q10) {
        AbstractC0879a.a(q10 == null || i10 < 0);
        this.f14738a = i10;
        this.f14739b = new Bundle(bundle);
        this.f14740c = j10;
        if (q10 == null && i10 < 0) {
            q10 = new Q6(i10, "no error message provided");
        }
        this.f14741d = q10;
    }
}
