package O2;

import G1.AbstractC0879a;
import java.io.EOFException;
import p102h2.C2465i;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;

/* JADX INFO: renamed from: O2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1212h implements InterfaceC2472p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p102h2.u f11964m = new p102h2.u() { // from class: O2.g
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return C1212h.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1213i f11966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G1.H f11967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final G1.H f11968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final G1.G f11969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p102h2.r f11970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11974j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11975k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f11976l;

    public C1212h() {
        this(0);
    }

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new C1212h()};
    }

    private void e(InterfaceC2473q interfaceC2473q) throws D1.J {
        if (this.f11974j) {
            return;
        }
        this.f11973i = -1;
        interfaceC2473q.d();
        long j10 = 0;
        if (interfaceC2473q.getPosition() == 0) {
            l(interfaceC2473q);
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                if (interfaceC2473q.c(this.f11968d.f(), 0, 2, true)) {
                    this.f11968d.b0(0);
                    if (!C1213i.m(this.f11968d.U())) {
                        break;
                    }
                    if (interfaceC2473q.c(this.f11968d.f(), 0, 4, true)) {
                        this.f11969e.p(14);
                        int iH = this.f11969e.h(13);
                        if (iH <= 6) {
                            this.f11974j = true;
                            throw D1.J.a("Malformed ADTS stream", null);
                        }
                        j10 += (long) iH;
                        i11++;
                        if (i11 != 1000 && interfaceC2473q.n(iH - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i10 = i11;
            break;
        }
        interfaceC2473q.d();
        if (i10 > 0) {
            this.f11973i = (int) (j10 / ((long) i10));
        } else {
            this.f11973i = -1;
        }
        this.f11974j = true;
    }

    private static int f(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private p102h2.J i(long j10, boolean z10) {
        return new C2465i(j10, this.f11972h, f(this.f11973i, this.f11966b.k()), this.f11973i, z10);
    }

    private void j(long j10, boolean z10) {
        if (this.f11976l) {
            return;
        }
        boolean z11 = (this.f11965a & 1) != 0 && this.f11973i > 0;
        if (z11 && this.f11966b.k() == -9223372036854775807L && !z10) {
            return;
        }
        if (!z11 || this.f11966b.k() == -9223372036854775807L) {
            this.f11970f.g(new h2.J.b(-9223372036854775807L));
        } else {
            this.f11970f.g(i(j10, (this.f11965a & 2) != 0));
        }
        this.f11976l = true;
    }

    private int l(InterfaceC2473q interfaceC2473q) {
        int i10 = 0;
        while (true) {
            interfaceC2473q.o(this.f11968d.f(), 0, 10);
            this.f11968d.b0(0);
            if (this.f11968d.P() != 4801587) {
                break;
            }
            this.f11968d.c0(3);
            int iL = this.f11968d.L();
            i10 += iL + 10;
            interfaceC2473q.k(iL);
        }
        interfaceC2473q.d();
        interfaceC2473q.k(i10);
        if (this.f11972h == -1) {
            this.f11972h = i10;
        }
        return i10;
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f11975k = false;
        this.f11966b.c();
        this.f11971g = j11;
    }

    @Override // p102h2.InterfaceC2472p
    public void d(p102h2.r rVar) {
        this.f11970f = rVar;
        this.f11966b.e(rVar, new L.d(0, 1));
        rVar.r();
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        int iL = l(interfaceC2473q);
        int i10 = iL;
        int i11 = 0;
        int i12 = 0;
        do {
            interfaceC2473q.o(this.f11968d.f(), 0, 2);
            this.f11968d.b0(0);
            if (C1213i.m(this.f11968d.U())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                interfaceC2473q.o(this.f11968d.f(), 0, 4);
                this.f11969e.p(14);
                int iH = this.f11969e.h(13);
                if (iH <= 6) {
                    i10++;
                    interfaceC2473q.d();
                    interfaceC2473q.k(i10);
                } else {
                    interfaceC2473q.k(iH - 6);
                    i12 += iH;
                }
            } else {
                i10++;
                interfaceC2473q.d();
                interfaceC2473q.k(i10);
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - iL < 8192);
        return false;
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, p102h2.I i10) throws D1.J {
        AbstractC0879a.i(this.f11970f);
        long length = interfaceC2473q.getLength();
        int i11 = this.f11965a;
        if ((i11 & 2) != 0 || ((i11 & 1) != 0 && length != -1)) {
            e(interfaceC2473q);
        }
        int i12 = interfaceC2473q.read(this.f11967c.f(), 0, 2048);
        boolean z10 = i12 == -1;
        j(length, z10);
        if (z10) {
            return -1;
        }
        this.f11967c.b0(0);
        this.f11967c.a0(i12);
        if (!this.f11975k) {
            this.f11966b.f(this.f11971g, 4);
            this.f11975k = true;
        }
        this.f11966b.b(this.f11967c);
        return 0;
    }

    public C1212h(int i10) {
        this.f11965a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f11966b = new C1213i(true, "audio/mp4a-latm");
        this.f11967c = new G1.H(2048);
        this.f11973i = -1;
        this.f11972h = -1L;
        G1.H h10 = new G1.H(10);
        this.f11968d = h10;
        this.f11969e = new G1.G(h10.f());
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
