package B2;

import G1.H;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f1216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1221f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1227l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u f1229n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1231p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f1232q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1233r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f1222g = new long[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f1223h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f1224i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f1225j = new long[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f1226k = new boolean[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean[] f1228m = new boolean[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final H f1230o = new H();

    public void a(H h10) {
        h10.q(this.f1230o.f(), 0, this.f1230o.j());
        this.f1230o.b0(0);
        this.f1231p = false;
    }

    public void b(InterfaceC2473q interfaceC2473q) {
        interfaceC2473q.readFully(this.f1230o.f(), 0, this.f1230o.j());
        this.f1230o.b0(0);
        this.f1231p = false;
    }

    public long c(int i10) {
        return this.f1225j[i10];
    }

    public void d(int i10) {
        this.f1230o.X(i10);
        this.f1227l = true;
        this.f1231p = true;
    }

    public void e(int i10, int i11) {
        this.f1220e = i10;
        this.f1221f = i11;
        if (this.f1223h.length < i10) {
            this.f1222g = new long[i10];
            this.f1223h = new int[i10];
        }
        if (this.f1224i.length < i11) {
            int i12 = (i11 * 125) / 100;
            this.f1224i = new int[i12];
            this.f1225j = new long[i12];
            this.f1226k = new boolean[i12];
            this.f1228m = new boolean[i12];
        }
    }

    public void f() {
        this.f1220e = 0;
        this.f1232q = 0L;
        this.f1233r = false;
        this.f1227l = false;
        this.f1231p = false;
        this.f1229n = null;
    }

    public boolean g(int i10) {
        return this.f1227l && this.f1228m[i10];
    }
}
