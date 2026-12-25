package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collections;
import p102h2.AbstractC2457a;

/* JADX INFO: loaded from: classes.dex */
public final class s implements InterfaceC1217m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final G1.H f12166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final G1.G f12167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p102h2.O f12168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f12169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C0739v f12170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f12173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f12174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f12175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f12176n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12177o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12178p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f12179q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f12180r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f12181s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f12182t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f12183u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12184v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f12185w;

    public s(String str, int i10, String str2) {
        this.f12163a = str;
        this.f12164b = i10;
        this.f12165c = str2;
        G1.H h10 = new G1.H(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        this.f12166d = h10;
        this.f12167e = new G1.G(h10.f());
        this.f12175m = -9223372036854775807L;
    }

    private static long a(G1.G g10) {
        return g10.h((g10.h(2) + 1) * 8);
    }

    private void g(G1.G g10) throws D1.J {
        if (!g10.g()) {
            this.f12176n = true;
            l(g10);
        } else if (!this.f12176n) {
            return;
        }
        if (this.f12177o != 0) {
            throw D1.J.a(null, null);
        }
        if (this.f12178p != 0) {
            throw D1.J.a(null, null);
        }
        k(g10, j(g10));
        if (this.f12180r) {
            g10.r((int) this.f12181s);
        }
    }

    private int h(G1.G g10) throws D1.J {
        int iB = g10.b();
        AbstractC2457a.b bVarE = AbstractC2457a.e(g10, true);
        this.f12185w = bVarE.f36917c;
        this.f12182t = bVarE.f36915a;
        this.f12184v = bVarE.f36916b;
        return iB - g10.b();
    }

    private void i(G1.G g10) {
        int iH = g10.h(3);
        this.f12179q = iH;
        if (iH == 0) {
            g10.r(8);
            return;
        }
        if (iH == 1) {
            g10.r(9);
            return;
        }
        if (iH == 3 || iH == 4 || iH == 5) {
            g10.r(6);
        } else {
            if (iH != 6 && iH != 7) {
                throw new IllegalStateException();
            }
            g10.r(1);
        }
    }

    private int j(G1.G g10) throws D1.J {
        int iH;
        if (this.f12179q != 0) {
            throw D1.J.a(null, null);
        }
        int i10 = 0;
        do {
            iH = g10.h(8);
            i10 += iH;
        } while (iH == 255);
        return i10;
    }

    private void k(G1.G g10, int i10) {
        int iE = g10.e();
        if ((iE & 7) == 0) {
            this.f12166d.b0(iE >> 3);
        } else {
            g10.i(this.f12166d.f(), 0, i10 * 8);
            this.f12166d.b0(0);
        }
        this.f12168f.c(this.f12166d, i10);
        AbstractC0879a.g(this.f12175m != -9223372036854775807L);
        this.f12168f.a(this.f12175m, 1, i10, 0, null);
        this.f12175m += this.f12183u;
    }

    private void l(G1.G g10) throws D1.J {
        boolean zG;
        int iH = g10.h(1);
        int iH2 = iH == 1 ? g10.h(1) : 0;
        this.f12177o = iH2;
        if (iH2 != 0) {
            throw D1.J.a(null, null);
        }
        if (iH == 1) {
            a(g10);
        }
        if (!g10.g()) {
            throw D1.J.a(null, null);
        }
        this.f12178p = g10.h(6);
        int iH3 = g10.h(4);
        int iH4 = g10.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw D1.J.a(null, null);
        }
        if (iH == 0) {
            int iE = g10.e();
            int iH5 = h(g10);
            g10.p(iE);
            byte[] bArr = new byte[(iH5 + 7) / 8];
            g10.i(bArr, 0, iH5);
            C0739v c0739vP = new C0739v.b().j0(this.f12169g).W(this.f12165c).y0("audio/mp4a-latm").U(this.f12185w).T(this.f12184v).z0(this.f12182t).k0(Collections.singletonList(bArr)).n0(this.f12163a).w0(this.f12164b).P();
            if (!c0739vP.equals(this.f12170h)) {
                this.f12170h = c0739vP;
                this.f12183u = 1024000000 / ((long) c0739vP.f3333H);
                this.f12168f.e(c0739vP);
            }
        } else {
            g10.r(((int) a(g10)) - h(g10));
        }
        i(g10);
        boolean zG2 = g10.g();
        this.f12180r = zG2;
        this.f12181s = 0L;
        if (zG2) {
            if (iH == 1) {
                this.f12181s = a(g10);
            } else {
                do {
                    zG = g10.g();
                    this.f12181s = (this.f12181s << 8) + ((long) g10.h(8));
                } while (zG);
            }
        }
        if (g10.g()) {
            g10.r(8);
        }
    }

    private void m(int i10) {
        this.f12166d.X(i10);
        this.f12167e.n(this.f12166d.f());
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) throws D1.J {
        AbstractC0879a.i(this.f12168f);
        while (h10.a() > 0) {
            int i10 = this.f12171i;
            if (i10 != 0) {
                if (i10 == 1) {
                    int iM = h10.M();
                    if ((iM & 224) == 224) {
                        this.f12174l = iM;
                        this.f12171i = 2;
                    } else if (iM != 86) {
                        this.f12171i = 0;
                    }
                } else if (i10 == 2) {
                    int iM2 = ((this.f12174l & (-225)) << 8) | h10.M();
                    this.f12173k = iM2;
                    if (iM2 > this.f12166d.f().length) {
                        m(this.f12173k);
                    }
                    this.f12172j = 0;
                    this.f12171i = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(h10.a(), this.f12173k - this.f12172j);
                    h10.q(this.f12167e.f6104a, this.f12172j, iMin);
                    int i11 = this.f12172j + iMin;
                    this.f12172j = i11;
                    if (i11 == this.f12173k) {
                        this.f12167e.p(0);
                        g(this.f12167e);
                        this.f12171i = 0;
                    }
                }
            } else if (h10.M() == 86) {
                this.f12171i = 1;
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        this.f12171i = 0;
        this.f12175m = -9223372036854775807L;
        this.f12176n = false;
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        this.f12168f = rVar.f(dVar.c(), 1);
        this.f12169g = dVar.b();
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        this.f12175m = j10;
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
    }
}
