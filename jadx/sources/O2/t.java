package O2;

import D1.C0739v;
import G1.AbstractC0879a;

/* JADX INFO: loaded from: classes.dex */
public final class t implements InterfaceC1217m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G1.H f12186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h2.F.a f12187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f12190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p102h2.O f12191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f12192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f12195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f12197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f12198m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f12199n;

    public t(String str) {
        this(null, 0, str);
    }

    private void a(G1.H h10) {
        byte[] bArrF = h10.f();
        int iJ = h10.j();
        for (int iG = h10.g(); iG < iJ; iG++) {
            byte b10 = bArrF[iG];
            boolean z10 = (b10 & 255) == 255;
            boolean z11 = this.f12196k && (b10 & 224) == 224;
            this.f12196k = z10;
            if (z11) {
                h10.b0(iG + 1);
                this.f12196k = false;
                this.f12186a.f()[1] = bArrF[iG];
                this.f12194i = 2;
                this.f12193h = 1;
                return;
            }
        }
        h10.b0(iJ);
    }

    private void g(G1.H h10) {
        int iMin = Math.min(h10.a(), this.f12198m - this.f12194i);
        this.f12191f.c(h10, iMin);
        int i10 = this.f12194i + iMin;
        this.f12194i = i10;
        if (i10 < this.f12198m) {
            return;
        }
        AbstractC0879a.g(this.f12199n != -9223372036854775807L);
        this.f12191f.a(this.f12199n, 1, this.f12198m, 0, null);
        this.f12199n += this.f12197l;
        this.f12194i = 0;
        this.f12193h = 0;
    }

    private void h(G1.H h10) {
        int iMin = Math.min(h10.a(), 4 - this.f12194i);
        h10.q(this.f12186a.f(), this.f12194i, iMin);
        int i10 = this.f12194i + iMin;
        this.f12194i = i10;
        if (i10 < 4) {
            return;
        }
        this.f12186a.b0(0);
        if (!this.f12187b.a(this.f12186a.v())) {
            this.f12194i = 0;
            this.f12193h = 1;
            return;
        }
        h2.F.a aVar = this.f12187b;
        this.f12198m = aVar.f36859c;
        if (!this.f12195j) {
            this.f12197l = (((long) aVar.f36863g) * 1000000) / ((long) aVar.f36860d);
            this.f12191f.e(new C0739v.b().j0(this.f12192g).W(this.f12190e).y0(this.f12187b.f36858b).o0(4096).T(this.f12187b.f36861e).z0(this.f12187b.f36860d).n0(this.f12188c).w0(this.f12189d).P());
            this.f12195j = true;
        }
        this.f12186a.b0(0);
        this.f12191f.c(this.f12186a, 4);
        this.f12193h = 2;
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) {
        AbstractC0879a.i(this.f12191f);
        while (h10.a() > 0) {
            int i10 = this.f12193h;
            if (i10 == 0) {
                a(h10);
            } else if (i10 == 1) {
                h(h10);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                g(h10);
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        this.f12193h = 0;
        this.f12194i = 0;
        this.f12196k = false;
        this.f12199n = -9223372036854775807L;
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        this.f12192g = dVar.b();
        this.f12191f = rVar.f(dVar.c(), 1);
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        this.f12199n = j10;
    }

    public t(String str, int i10, String str2) {
        this.f12193h = 0;
        G1.H h10 = new G1.H(4);
        this.f12186a = h10;
        h10.f()[0] = -1;
        this.f12187b = new h2.F.a();
        this.f12199n = -9223372036854775807L;
        this.f12188c = str;
        this.f12189d = i10;
        this.f12190e = str2;
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
    }
}
