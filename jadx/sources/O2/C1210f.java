package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import p102h2.AbstractC2459c;

/* JADX INFO: renamed from: O2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1210f implements InterfaceC1217m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G1.G f11949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.H f11950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f11953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f11954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p102h2.O f11955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f11960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C0739v f11961m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11962n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f11963o;

    public C1210f(String str) {
        this(null, 0, str);
    }

    private boolean a(G1.H h10, byte[] bArr, int i10) {
        int iMin = Math.min(h10.a(), i10 - this.f11957i);
        h10.q(bArr, this.f11957i, iMin);
        int i11 = this.f11957i + iMin;
        this.f11957i = i11;
        return i11 == i10;
    }

    private void g() {
        this.f11949a.p(0);
        AbstractC2459c.C0480c c0480cG = AbstractC2459c.g(this.f11949a);
        C0739v c0739v = this.f11961m;
        if (c0739v == null || c0480cG.f36941c != c0739v.f3332G || c0480cG.f36940b != c0739v.f3333H || !"audio/ac4".equals(c0739v.f3357o)) {
            C0739v c0739vP = new C0739v.b().j0(this.f11954f).W(this.f11953e).y0("audio/ac4").T(c0480cG.f36941c).z0(c0480cG.f36940b).n0(this.f11951c).w0(this.f11952d).P();
            this.f11961m = c0739vP;
            this.f11955g.e(c0739vP);
        }
        this.f11962n = c0480cG.f36942d;
        this.f11960l = (((long) c0480cG.f36943e) * 1000000) / ((long) this.f11961m.f3333H);
    }

    private boolean h(G1.H h10) {
        while (true) {
            if (h10.a() <= 0) {
                return false;
            }
            if (this.f11958j) {
                int iM = h10.M();
                this.f11958j = iM == 172;
                if (iM == 64 || iM == 65) {
                    this.f11959k = iM == 65;
                    return true;
                }
            } else {
                this.f11958j = h10.M() == 172;
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) {
        AbstractC0879a.i(this.f11955g);
        while (h10.a() > 0) {
            int i10 = this.f11956h;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(h10.a(), this.f11962n - this.f11957i);
                        this.f11955g.c(h10, iMin);
                        int i11 = this.f11957i + iMin;
                        this.f11957i = i11;
                        if (i11 == this.f11962n) {
                            AbstractC0879a.g(this.f11963o != -9223372036854775807L);
                            this.f11955g.a(this.f11963o, 1, this.f11962n, 0, null);
                            this.f11963o += this.f11960l;
                            this.f11956h = 0;
                        }
                    }
                } else if (a(h10, this.f11950b.f(), 16)) {
                    g();
                    this.f11950b.b0(0);
                    this.f11955g.c(this.f11950b, 16);
                    this.f11956h = 2;
                }
            } else if (h(h10)) {
                this.f11956h = 1;
                this.f11950b.f()[0] = -84;
                this.f11950b.f()[1] = (byte) (this.f11959k ? 65 : 64);
                this.f11957i = 2;
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        this.f11956h = 0;
        this.f11957i = 0;
        this.f11958j = false;
        this.f11959k = false;
        this.f11963o = -9223372036854775807L;
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        this.f11954f = dVar.b();
        this.f11955g = rVar.f(dVar.c(), 1);
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        this.f11963o = j10;
    }

    public C1210f(String str, int i10, String str2) {
        G1.G g10 = new G1.G(new byte[16]);
        this.f11949a = g10;
        this.f11950b = new G1.H(g10.f6104a);
        this.f11956h = 0;
        this.f11957i = 0;
        this.f11958j = false;
        this.f11959k = false;
        this.f11963o = -9223372036854775807L;
        this.f11951c = str;
        this.f11952d = i10;
        this.f11953e = str2;
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
    }
}
