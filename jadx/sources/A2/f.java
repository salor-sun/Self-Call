package A2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;
import G1.Y;
import java.io.EOFException;
import java.math.RoundingMode;
import p102h2.B;
import p102h2.C2470n;
import p102h2.D;
import p102h2.F;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.O;
import p102h2.r;
import p102h2.u;
import p298v2.l;
import p298v2.n;

/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC2472p {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final u f60v = new u() { // from class: A2.d
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return f.c();
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final v2.h.a f61w = new v2.h.a() { // from class: A2.e
        @Override // v2.h.a
        public final boolean a(int i10, int i11, int i12, int i13, int i14) {
            return f.e(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f63b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f64c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F.a f65d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B f66e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final D f67f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final O f68g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f69h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O f70i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O f71j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f72k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private D1.H f73l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f74m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f75n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f76o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f77p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f78q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private g f79r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f80s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f81t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f82u;

    public f() {
        this(0);
    }

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new f()};
    }

    public static /* synthetic */ boolean e(int i10, int i11, int i12, int i13, int i14) {
        if (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) {
            return true;
        }
        if (i11 == 77 && i12 == 76 && i13 == 76) {
            return i14 == 84 || i10 == 2;
        }
        return false;
    }

    private void f() {
        AbstractC0879a.i(this.f70i);
        Y.l(this.f69h);
    }

    private g i(InterfaceC2473q interfaceC2473q) {
        long jP;
        long j10;
        long jI;
        g gVarT = t(interfaceC2473q);
        c cVarS = s(this.f73l, interfaceC2473q.getPosition());
        if (this.f80s) {
            return new g.a();
        }
        if ((this.f62a & 4) != 0) {
            if (cVarS != null) {
                jP = cVarS.m();
                jI = cVarS.i();
            } else {
                if (gVarT != null) {
                    jP = gVarT.m();
                    jI = gVarT.i();
                } else {
                    jP = p(this.f73l);
                    j10 = -1;
                }
                gVarT = new b(jP, interfaceC2473q.getPosition(), j10);
            }
            j10 = jI;
            gVarT = new b(jP, interfaceC2473q.getPosition(), j10);
        } else if (cVarS != null) {
            gVarT = cVarS;
        } else if (gVarT == null) {
            gVarT = null;
        }
        if (gVarT != null && y(gVarT) && gVarT.m() != -9223372036854775807L && (gVarT.i() != -1 || interfaceC2473q.getLength() != -1)) {
            long jE = gVarT.e() != -1 ? gVarT.e() : 0L;
            long jI2 = gVarT.i() != -1 ? gVarT.i() : interfaceC2473q.getLength();
            gVarT = new a(jI2, jE, p066e8.f.n(Y.o1(jI2 - jE, 8000000L, gVarT.m(), RoundingMode.HALF_UP)), -1, false);
        } else if (gVarT == null || y(gVarT)) {
            gVarT = o(interfaceC2473q, (this.f62a & 2) != 0);
        }
        this.f70i.f(gVarT.m());
        return gVarT;
    }

    private long j(long j10) {
        return this.f74m + ((j10 * 1000000) / ((long) this.f65d.f36860d));
    }

    private g m(long j10, i iVar, long j11) {
        long j12;
        long j13;
        long jA = iVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j14 = iVar.f91c;
        if (j14 != -1) {
            long j15 = j10 + j14;
            j12 = j14 - ((long) iVar.f89a.f36859c);
            j13 = j15;
        } else {
            if (j11 == -1) {
                return null;
            }
            j12 = (j11 - j10) - ((long) iVar.f89a.f36859c);
            j13 = j11;
        }
        long j16 = j12;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new a(j13, j10 + ((long) iVar.f89a.f36859c), p066e8.f.e(Y.o1(j16, 8000000L, jA, roundingMode)), p066e8.f.e(p052d8.e.b(j16, iVar.f90b, roundingMode)), false);
    }

    private g o(InterfaceC2473q interfaceC2473q, boolean z10) {
        interfaceC2473q.o(this.f64c.f(), 0, 4);
        this.f64c.b0(0);
        this.f65d.a(this.f64c.v());
        return new a(interfaceC2473q.getLength(), interfaceC2473q.getPosition(), this.f65d, z10);
    }

    private static long p(D1.H h10) {
        if (h10 == null) {
            return -9223372036854775807L;
        }
        int iE = h10.e();
        for (int i10 = 0; i10 < iE; i10++) {
            D1.H.a aVarD = h10.d(i10);
            if (aVarD instanceof n) {
                n nVar = (n) aVarD;
                if (nVar.f44584a.equals("TLEN")) {
                    return Y.U0(Long.parseLong((String) nVar.f44598d.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    private static int q(H h10, int i10) {
        if (h10.j() >= i10 + 4) {
            h10.b0(i10);
            int iV = h10.v();
            if (iV == 1483304551 || iV == 1231971951) {
                return iV;
            }
        }
        if (h10.j() < 40) {
            return 0;
        }
        h10.b0(36);
        return h10.v() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean r(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    private static c s(D1.H h10, long j10) {
        if (h10 == null) {
            return null;
        }
        int iE = h10.e();
        for (int i10 = 0; i10 < iE; i10++) {
            D1.H.a aVarD = h10.d(i10);
            if (aVarD instanceof l) {
                return c.a(j10, (l) aVarD, p(h10));
            }
        }
        return null;
    }

    private g t(InterfaceC2473q interfaceC2473q) {
        int i10;
        int i11;
        H h10 = new H(this.f65d.f36859c);
        interfaceC2473q.o(h10.f(), 0, this.f65d.f36859c);
        F.a aVar = this.f65d;
        int i12 = 21;
        if ((aVar.f36857a & 1) != 0) {
            if (aVar.f36861e != 1) {
                i12 = 36;
            }
        } else if (aVar.f36861e == 1) {
            i12 = 13;
        }
        int iQ = q(h10, i12);
        if (iQ != 1231971951) {
            if (iQ == 1447187017) {
                h hVarA = h.a(interfaceC2473q.getLength(), interfaceC2473q.getPosition(), this.f65d, h10);
                interfaceC2473q.m(this.f65d.f36859c);
                return hVarA;
            }
            if (iQ != 1483304551) {
                interfaceC2473q.d();
                return null;
            }
        }
        i iVarB = i.b(this.f65d, h10);
        if (!this.f66e.a() && (i10 = iVarB.f92d) != -1 && (i11 = iVarB.f93e) != -1) {
            B b10 = this.f66e;
            b10.f36827a = i10;
            b10.f36828b = i11;
        }
        long position = interfaceC2473q.getPosition();
        if (interfaceC2473q.getLength() != -1 && iVarB.f91c != -1 && interfaceC2473q.getLength() != iVarB.f91c + position) {
            AbstractC0899v.g("Mp3Extractor", "Data size mismatch between stream (" + interfaceC2473q.getLength() + ") and Xing frame (" + (iVarB.f91c + position) + "), using Xing value.");
        }
        interfaceC2473q.m(this.f65d.f36859c);
        return iQ == 1483304551 ? j.a(iVarB, position) : m(position, iVarB, interfaceC2473q.getLength());
    }

    private void u() {
        g gVar = this.f79r;
        if ((gVar instanceof a) && gVar.j()) {
            long j10 = this.f77p;
            if (j10 == -1 || j10 == this.f79r.i()) {
                return;
            }
            this.f79r = ((a) this.f79r).g(this.f77p);
            ((r) AbstractC0879a.e(this.f69h)).g(this.f79r);
            ((O) AbstractC0879a.e(this.f70i)).f(this.f79r.m());
        }
    }

    private boolean v(InterfaceC2473q interfaceC2473q) {
        g gVar = this.f79r;
        if (gVar != null) {
            long jI = gVar.i();
            if (jI != -1 && interfaceC2473q.j() > jI - 4) {
                return true;
            }
        }
        try {
            return !interfaceC2473q.c(this.f64c.f(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private int w(InterfaceC2473q interfaceC2473q) throws Throwable {
        if (this.f72k == 0) {
            try {
                z(interfaceC2473q, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f79r == null) {
            g gVarI = i(interfaceC2473q);
            this.f79r = gVarI;
            this.f69h.g(gVarI);
            C0739v.b bVarR0 = new C0739v.b().W("audio/mpeg").y0(this.f65d.f36858b).o0(4096).T(this.f65d.f36861e).z0(this.f65d.f36860d).d0(this.f66e.f36827a).e0(this.f66e.f36828b).r0((this.f62a & 8) != 0 ? null : this.f73l);
            if (this.f79r.l() != -2147483647) {
                bVarR0.S(this.f79r.l());
            }
            this.f71j.e(bVarR0.P());
            this.f76o = interfaceC2473q.getPosition();
        } else if (this.f76o != 0) {
            long position = interfaceC2473q.getPosition();
            long j10 = this.f76o;
            if (position < j10) {
                interfaceC2473q.m((int) (j10 - position));
            }
        }
        return x(interfaceC2473q);
    }

    private int x(InterfaceC2473q interfaceC2473q) {
        if (this.f78q == 0) {
            interfaceC2473q.d();
            if (v(interfaceC2473q)) {
                return -1;
            }
            this.f64c.b0(0);
            int iV = this.f64c.v();
            if (!r(iV, this.f72k) || F.j(iV) == -1) {
                interfaceC2473q.m(1);
                this.f72k = 0;
                return 0;
            }
            this.f65d.a(iV);
            if (this.f74m == -9223372036854775807L) {
                this.f74m = this.f79r.c(interfaceC2473q.getPosition());
                if (this.f63b != -9223372036854775807L) {
                    this.f74m += this.f63b - this.f79r.c(0L);
                }
            }
            this.f78q = this.f65d.f36859c;
            long position = interfaceC2473q.getPosition();
            F.a aVar = this.f65d;
            this.f77p = position + ((long) aVar.f36859c);
            g gVar = this.f79r;
            if (gVar instanceof b) {
                b bVar = (b) gVar;
                bVar.b(j(this.f75n + ((long) aVar.f36863g)), this.f77p);
                if (this.f81t && bVar.a(this.f82u)) {
                    this.f81t = false;
                    this.f71j = this.f70i;
                }
            }
        }
        int iB = this.f71j.b(interfaceC2473q, this.f78q, true);
        if (iB == -1) {
            return -1;
        }
        int i10 = this.f78q - iB;
        this.f78q = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f71j.a(j(this.f75n), 1, this.f65d.f36859c, 0, null);
        this.f75n += (long) this.f65d.f36863g;
        this.f78q = 0;
        return 0;
    }

    private boolean y(g gVar) {
        return (gVar.j() || (this.f62a & 1) == 0) ? false : true;
    }

    private boolean z(InterfaceC2473q interfaceC2473q, boolean z10) throws Throwable {
        int iJ;
        int i10;
        int iJ2;
        int i11 = z10 ? 32768 : 131072;
        interfaceC2473q.d();
        if (interfaceC2473q.getPosition() == 0) {
            D1.H hA = this.f67f.a(interfaceC2473q, (this.f62a & 8) == 0 ? null : f61w);
            this.f73l = hA;
            if (hA != null) {
                this.f66e.c(hA);
            }
            iJ = (int) interfaceC2473q.j();
            if (!z10) {
                interfaceC2473q.m(iJ);
            }
            i10 = 0;
        } else {
            iJ = 0;
            i10 = 0;
        }
        int i12 = i10;
        int i13 = i12;
        while (true) {
            if (v(interfaceC2473q)) {
                if (i12 > 0) {
                    break;
                }
                u();
                throw new EOFException();
            }
            this.f64c.b0(0);
            int iV = this.f64c.v();
            if ((i10 == 0 || r(iV, i10)) && (iJ2 = F.j(iV)) != -1) {
                i12++;
                if (i12 != 1) {
                    if (i12 == 4) {
                        break;
                    }
                } else {
                    this.f65d.a(iV);
                    i10 = iV;
                }
                interfaceC2473q.k(iJ2 - 4);
            } else {
                int i14 = i13 + 1;
                if (i13 == i11) {
                    if (z10) {
                        return false;
                    }
                    u();
                    throw new EOFException();
                }
                if (z10) {
                    interfaceC2473q.d();
                    interfaceC2473q.k(iJ + i14);
                } else {
                    interfaceC2473q.m(1);
                }
                i12 = 0;
                i13 = i14;
                i10 = 0;
            }
        }
        if (z10) {
            interfaceC2473q.m(iJ + i13);
        } else {
            interfaceC2473q.d();
        }
        this.f72k = i10;
        return true;
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f72k = 0;
        this.f74m = -9223372036854775807L;
        this.f75n = 0L;
        this.f78q = 0;
        this.f82u = j11;
        g gVar = this.f79r;
        if (!(gVar instanceof b) || ((b) gVar).a(j11)) {
            return;
        }
        this.f81t = true;
        this.f71j = this.f68g;
    }

    @Override // p102h2.InterfaceC2472p
    public void d(r rVar) {
        this.f69h = rVar;
        O oF = rVar.f(0, 1);
        this.f70i = oF;
        this.f71j = oF;
        this.f69h.r();
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        return z(interfaceC2473q, true);
    }

    public void l() {
        this.f80s = true;
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) throws Throwable {
        f();
        int iW = w(interfaceC2473q);
        if (iW == -1 && (this.f79r instanceof b)) {
            long j10 = j(this.f75n);
            if (this.f79r.m() != j10) {
                ((b) this.f79r).d(j10);
                this.f69h.g(this.f79r);
                this.f70i.f(this.f79r.m());
            }
        }
        return iW;
    }

    public f(int i10) {
        this(i10, -9223372036854775807L);
    }

    public f(int i10, long j10) {
        this.f62a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f63b = j10;
        this.f64c = new H(10);
        this.f65d = new F.a();
        this.f66e = new B();
        this.f74m = -9223372036854775807L;
        this.f67f = new D();
        C2470n c2470n = new C2470n();
        this.f68g = c2470n;
        this.f71j = c2470n;
        this.f77p = -1L;
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
