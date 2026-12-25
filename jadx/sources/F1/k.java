package F1;

import G1.Y;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class k implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5062d = Y.G0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5063e = Y.G0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f5064f = Y.G0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5067c;

    public k(int i10, int i11, int i12) {
        this.f5065a = i10;
        this.f5066b = i11;
        this.f5067c = i12;
    }

    public static k a(Bundle bundle) {
        return new k(bundle.getInt(f5062d), bundle.getInt(f5063e), bundle.getInt(f5064f));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f5062d, this.f5065a);
        bundle.putInt(f5063e, this.f5066b);
        bundle.putInt(f5064f, this.f5067c);
        return bundle;
    }
}
