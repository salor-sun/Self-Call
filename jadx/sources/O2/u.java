package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.Y;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class u implements InterfaceC1217m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12200a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f12205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p102h2.O f12206g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f12209j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f12211l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f12212m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12214o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12215p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f12219t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12221v;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12204e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.H f12201b = new G1.H(new byte[15], 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G1.G f12202c = new G1.G();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final G1.H f12203d = new G1.H();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private v.b f12216q = new v.b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f12217r = -2147483647;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f12218s = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f12220u = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12210k = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f12213n = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f12207h = -9.223372036854776E18d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f12208i = -9.223372036854776E18d;

    public u(String str) {
        this.f12200a = str;
    }

    private void a(G1.H h10, G1.H h11, boolean z10) {
        int iG = h10.g();
        int iMin = Math.min(h10.a(), h11.a());
        h10.q(h11.f(), h11.g(), iMin);
        h11.c0(iMin);
        if (z10) {
            h10.b0(iG);
        }
    }

    private void g() {
        int i10;
        if (this.f12221v) {
            this.f12210k = false;
            i10 = 1;
        } else {
            i10 = 0;
        }
        double d10 = (((double) (this.f12218s - this.f12219t)) * 1000000.0d) / ((double) this.f12217r);
        long jRound = Math.round(this.f12207h);
        if (this.f12209j) {
            this.f12209j = false;
            this.f12207h = this.f12208i;
        } else {
            this.f12207h += d10;
        }
        this.f12206g.a(jRound, i10, this.f12215p, 0, null);
        this.f12221v = false;
        this.f12219t = 0;
        this.f12215p = 0;
    }

    private void h(G1.G g10) throws D1.J {
        v.c cVarH = v.h(g10);
        this.f12217r = cVarH.f12226b;
        this.f12218s = cVarH.f12227c;
        long j10 = this.f12220u;
        long j11 = this.f12216q.f12223b;
        if (j10 != j11) {
            this.f12220u = j11;
            String str = "mhm1";
            if (cVarH.f12225a != -1) {
                str = "mhm1" + String.format(".%02X", Integer.valueOf(cVarH.f12225a));
            }
            byte[] bArr = cVarH.f12228d;
            this.f12206g.e(new C0739v.b().j0(this.f12205f).W(this.f12200a).y0("audio/mhm1").z0(this.f12217r).U(str).k0((bArr == null || bArr.length <= 0) ? null : AbstractC1937u.H(Y.f6145f, bArr)).P());
        }
        this.f12221v = true;
    }

    private boolean i() throws D1.J {
        int iJ = this.f12201b.j();
        this.f12202c.o(this.f12201b.f(), iJ);
        boolean zG = v.g(this.f12202c, this.f12216q);
        if (zG) {
            this.f12214o = 0;
            this.f12215p += this.f12216q.f12224c + iJ;
        }
        return zG;
    }

    private boolean j(int i10) {
        return i10 == 1 || i10 == 17;
    }

    private boolean k(G1.H h10) {
        int i10 = this.f12211l;
        if ((i10 & 2) == 0) {
            h10.b0(h10.j());
            return false;
        }
        if ((i10 & 4) != 0) {
            return true;
        }
        while (h10.a() > 0) {
            int i11 = this.f12212m << 8;
            this.f12212m = i11;
            int iM = i11 | h10.M();
            this.f12212m = iM;
            if (v.e(iM)) {
                h10.b0(h10.g() - 3);
                this.f12212m = 0;
                return true;
            }
        }
        return false;
    }

    private void l(G1.H h10) {
        int iMin = Math.min(h10.a(), this.f12216q.f12224c - this.f12214o);
        this.f12206g.c(h10, iMin);
        this.f12214o += iMin;
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) throws D1.J {
        AbstractC0879a.i(this.f12206g);
        while (h10.a() > 0) {
            int i10 = this.f12204e;
            if (i10 != 0) {
                if (i10 == 1) {
                    a(h10, this.f12201b, false);
                    if (this.f12201b.a() != 0) {
                        this.f12213n = false;
                    } else if (i()) {
                        this.f12201b.b0(0);
                        p102h2.O o10 = this.f12206g;
                        G1.H h11 = this.f12201b;
                        o10.c(h11, h11.j());
                        this.f12201b.X(2);
                        this.f12203d.X(this.f12216q.f12224c);
                        this.f12213n = true;
                        this.f12204e = 2;
                    } else if (this.f12201b.j() < 15) {
                        G1.H h12 = this.f12201b;
                        h12.a0(h12.j() + 1);
                        this.f12213n = false;
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException();
                    }
                    if (j(this.f12216q.f12222a)) {
                        a(h10, this.f12203d, true);
                    }
                    l(h10);
                    int i11 = this.f12214o;
                    v.b bVar = this.f12216q;
                    if (i11 == bVar.f12224c) {
                        int i12 = bVar.f12222a;
                        if (i12 == 1) {
                            h(new G1.G(this.f12203d.f()));
                        } else if (i12 == 17) {
                            this.f12219t = v.f(new G1.G(this.f12203d.f()));
                        } else if (i12 == 2) {
                            g();
                        }
                        this.f12204e = 1;
                    }
                }
            } else if (k(h10)) {
                this.f12204e = 1;
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        this.f12204e = 0;
        this.f12212m = 0;
        this.f12201b.X(2);
        this.f12214o = 0;
        this.f12215p = 0;
        this.f12217r = -2147483647;
        this.f12218s = -1;
        this.f12219t = 0;
        this.f12220u = -1L;
        this.f12221v = false;
        this.f12209j = false;
        this.f12213n = true;
        this.f12210k = true;
        this.f12207h = -9.223372036854776E18d;
        this.f12208i = -9.223372036854776E18d;
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        this.f12205f = dVar.b();
        this.f12206g = rVar.f(dVar.c(), 1);
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        this.f12211l = i10;
        if (!this.f12210k && (this.f12215p != 0 || !this.f12213n)) {
            this.f12209j = true;
        }
        if (j10 != -9223372036854775807L) {
            if (this.f12209j) {
                this.f12208i = j10;
            } else {
                this.f12207h = j10;
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
    }
}
