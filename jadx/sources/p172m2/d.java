package p172m2;

import G1.AbstractC0879a;
import G1.H;
import G1.Y;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.J;
import p102h2.O;
import p102h2.r;
import p102h2.u;
import p102h2.v;
import p102h2.w;
import p102h2.x;
import p102h2.y;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC2472p {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final u f39221o = new u() { // from class: m2.c
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return d.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f39222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f39223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f39224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v.a f39225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f39226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f39227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f39228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private D1.H f39229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y f39230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f39231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f39232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f39233l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f39234m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f39235n;

    public d() {
        this(0);
    }

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new d()};
    }

    private long e(H h10, boolean z10) {
        boolean zD;
        AbstractC0879a.e(this.f39230i);
        int iG = h10.g();
        while (iG <= h10.j() - 16) {
            h10.b0(iG);
            if (v.d(h10, this.f39230i, this.f39232k, this.f39225d)) {
                h10.b0(iG);
                return this.f39225d.f37041a;
            }
            iG++;
        }
        if (!z10) {
            h10.b0(iG);
            return -1L;
        }
        while (iG <= h10.j() - this.f39231j) {
            h10.b0(iG);
            try {
                zD = v.d(h10, this.f39230i, this.f39232k, this.f39225d);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (h10.g() <= h10.j() ? zD : false) {
                h10.b0(iG);
                return this.f39225d.f37041a;
            }
            iG++;
        }
        h10.b0(h10.j());
        return -1L;
    }

    private void f(InterfaceC2473q interfaceC2473q) {
        this.f39232k = w.b(interfaceC2473q);
        ((r) Y.l(this.f39226e)).g(i(interfaceC2473q.getPosition(), interfaceC2473q.getLength()));
        this.f39228g = 5;
    }

    private J i(long j10, long j11) {
        AbstractC0879a.e(this.f39230i);
        y yVar = this.f39230i;
        y.a aVar = yVar.f37055k;
        if (aVar != null && aVar.f37057a.length > 0) {
            return new x(yVar, j10);
        }
        if (j11 == -1 || yVar.f37054j <= 0) {
            return new J.b(yVar.f());
        }
        b bVar = new b(yVar, this.f39232k, j10, j11);
        this.f39233l = bVar;
        return bVar.b();
    }

    private void j(InterfaceC2473q interfaceC2473q) {
        byte[] bArr = this.f39222a;
        interfaceC2473q.o(bArr, 0, bArr.length);
        interfaceC2473q.d();
        this.f39228g = 2;
    }

    private void l() {
        ((O) Y.l(this.f39227f)).a((this.f39235n * 1000000) / ((long) ((y) Y.l(this.f39230i)).f37049e), 1, this.f39234m, 0, null);
    }

    private int m(InterfaceC2473q interfaceC2473q, I i10) {
        boolean z10;
        AbstractC0879a.e(this.f39227f);
        AbstractC0879a.e(this.f39230i);
        b bVar = this.f39233l;
        if (bVar != null && bVar.d()) {
            return this.f39233l.c(interfaceC2473q, i10);
        }
        if (this.f39235n == -1) {
            this.f39235n = v.i(interfaceC2473q, this.f39230i);
            return 0;
        }
        int iJ = this.f39223b.j();
        if (iJ < 32768) {
            int i11 = interfaceC2473q.read(this.f39223b.f(), iJ, 32768 - iJ);
            z10 = i11 == -1;
            if (!z10) {
                this.f39223b.a0(iJ + i11);
            } else if (this.f39223b.a() == 0) {
                l();
                return -1;
            }
        } else {
            z10 = false;
        }
        int iG = this.f39223b.g();
        int i12 = this.f39234m;
        int i13 = this.f39231j;
        if (i12 < i13) {
            H h10 = this.f39223b;
            h10.c0(Math.min(i13 - i12, h10.a()));
        }
        long jE = e(this.f39223b, z10);
        int iG2 = this.f39223b.g() - iG;
        this.f39223b.b0(iG);
        this.f39227f.c(this.f39223b, iG2);
        this.f39234m += iG2;
        if (jE != -1) {
            l();
            this.f39234m = 0;
            this.f39235n = jE;
        }
        int length = this.f39223b.f().length - this.f39223b.j();
        if (this.f39223b.a() < 16 && length < 16) {
            int iA = this.f39223b.a();
            System.arraycopy(this.f39223b.f(), this.f39223b.g(), this.f39223b.f(), 0, iA);
            this.f39223b.b0(0);
            this.f39223b.a0(iA);
        }
        return 0;
    }

    private void o(InterfaceC2473q interfaceC2473q) {
        this.f39229h = w.d(interfaceC2473q, !this.f39224c);
        this.f39228g = 1;
    }

    private void p(InterfaceC2473q interfaceC2473q) {
        w.a aVar = new w.a(this.f39230i);
        boolean zE = false;
        while (!zE) {
            zE = w.e(interfaceC2473q, aVar);
            this.f39230i = (y) Y.l(aVar.f37042a);
        }
        AbstractC0879a.e(this.f39230i);
        this.f39231j = Math.max(this.f39230i.f37047c, 6);
        ((O) Y.l(this.f39227f)).e(this.f39230i.g(this.f39222a, this.f39229h).b().W("audio/flac").P());
        ((O) Y.l(this.f39227f)).f(this.f39230i.f());
        this.f39228g = 4;
    }

    private void q(InterfaceC2473q interfaceC2473q) throws D1.J {
        w.i(interfaceC2473q);
        this.f39228g = 3;
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        if (j10 == 0) {
            this.f39228g = 0;
        } else {
            b bVar = this.f39233l;
            if (bVar != null) {
                bVar.h(j11);
            }
        }
        this.f39235n = j11 != 0 ? -1L : 0L;
        this.f39234m = 0;
        this.f39223b.X(0);
    }

    @Override // p102h2.InterfaceC2472p
    public void d(r rVar) {
        this.f39226e = rVar;
        this.f39227f = rVar.f(0, 1);
        rVar.r();
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) throws Throwable {
        w.c(interfaceC2473q, false);
        return w.a(interfaceC2473q);
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) throws D1.J {
        int i11 = this.f39228g;
        if (i11 == 0) {
            o(interfaceC2473q);
            return 0;
        }
        if (i11 == 1) {
            j(interfaceC2473q);
            return 0;
        }
        if (i11 == 2) {
            q(interfaceC2473q);
            return 0;
        }
        if (i11 == 3) {
            p(interfaceC2473q);
            return 0;
        }
        if (i11 == 4) {
            f(interfaceC2473q);
            return 0;
        }
        if (i11 == 5) {
            return m(interfaceC2473q, i10);
        }
        throw new IllegalStateException();
    }

    public d(int i10) {
        this.f39222a = new byte[42];
        this.f39223b = new H(new byte[32768], 0);
        this.f39224c = (i10 & 1) != 0;
        this.f39225d = new v.a();
        this.f39228g = 0;
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
