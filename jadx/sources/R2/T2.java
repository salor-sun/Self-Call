package R2;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class T2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f14745e = G1.Y.G0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f14746f = G1.Y.G0(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f14747g = G1.Y.G0(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f14748h = G1.Y.G0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f14749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f14752d;

    private T2(Bundle bundle, boolean z10, boolean z11, boolean z12) {
        this.f14749a = new Bundle(bundle);
        this.f14750b = z10;
        this.f14751c = z11;
        this.f14752d = z12;
    }

    public static T2 a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f14745e);
        boolean z10 = bundle.getBoolean(f14746f, false);
        boolean z11 = bundle.getBoolean(f14747g, false);
        boolean z12 = bundle.getBoolean(f14748h, false);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new T2(bundle2, z10, z11, z12);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f14745e, this.f14749a);
        bundle.putBoolean(f14746f, this.f14750b);
        bundle.putBoolean(f14747g, this.f14751c);
        bundle.putBoolean(f14748h, this.f14752d);
        return bundle;
    }
}
