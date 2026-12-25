package R2;

import G1.AbstractC0879a;
import android.os.Bundle;

/* JADX INFO: renamed from: R2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1317h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f15051g = G1.Y.G0(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f15052h = G1.Y.G0(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f15053i = G1.Y.G0(2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f15054j = G1.Y.G0(3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f15055k = G1.Y.G0(4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f15056l = G1.Y.G0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f15061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15062f;

    public C1317h(String str, int i10, Bundle bundle, int i11) {
        this(1008000300, 7, str, i10, new Bundle(bundle), i11);
    }

    public static C1317h a(Bundle bundle) {
        int i10 = bundle.getInt(f15051g, 0);
        int i11 = bundle.getInt(f15055k, 0);
        String str = (String) AbstractC0879a.e(bundle.getString(f15052h));
        String str2 = f15053i;
        AbstractC0879a.a(bundle.containsKey(str2));
        int i12 = bundle.getInt(str2);
        Bundle bundle2 = bundle.getBundle(f15054j);
        int i13 = bundle.getInt(f15056l, 0);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C1317h(i10, i11, str, i12, bundle2, i13);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f15051g, this.f15057a);
        bundle.putString(f15052h, this.f15059c);
        bundle.putInt(f15053i, this.f15060d);
        bundle.putBundle(f15054j, this.f15061e);
        bundle.putInt(f15055k, this.f15058b);
        bundle.putInt(f15056l, this.f15062f);
        return bundle;
    }

    private C1317h(int i10, int i11, String str, int i12, Bundle bundle, int i13) {
        this.f15057a = i10;
        this.f15058b = i11;
        this.f15059c = str;
        this.f15060d = i12;
        this.f15061e = bundle;
        this.f15062f = i13;
    }
}
