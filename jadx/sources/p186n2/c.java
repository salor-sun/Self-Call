package p186n2;

import G1.AbstractC0879a;
import G1.H;
import p102h2.E;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.J;
import p102h2.r;
import p102h2.u;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC2472p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final u f39651q = new u() { // from class: n2.b
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return c.c();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f39657f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f39659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f39660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f39661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f39662k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f39663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f39664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f39665n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f39666o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private f f39667p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f39652a = new H(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f39653b = new H(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f39654c = new H(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final H f39655d = new H();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f39656e = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f39658g = 1;

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new c()};
    }

    private void e() {
        if (this.f39665n) {
            return;
        }
        this.f39657f.g(new J.b(-9223372036854775807L));
        this.f39665n = true;
    }

    private long f() {
        if (this.f39659h) {
            return this.f39660i + this.f39664m;
        }
        if (this.f39656e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f39664m;
    }

    private H i(InterfaceC2473q interfaceC2473q) {
        if (this.f39663l > this.f39655d.b()) {
            H h10 = this.f39655d;
            h10.Z(new byte[Math.max(h10.b() * 2, this.f39663l)], 0);
        } else {
            this.f39655d.b0(0);
        }
        this.f39655d.a0(this.f39663l);
        interfaceC2473q.readFully(this.f39655d.f(), 0, this.f39663l);
        return this.f39655d;
    }

    private boolean j(InterfaceC2473q interfaceC2473q) {
        if (!interfaceC2473q.e(this.f39653b.f(), 0, 9, true)) {
            return false;
        }
        this.f39653b.b0(0);
        this.f39653b.c0(4);
        int iM = this.f39653b.M();
        boolean z10 = (iM & 4) != 0;
        boolean z11 = (iM & 1) != 0;
        if (z10 && this.f39666o == null) {
            this.f39666o = new a(this.f39657f.f(8, 1));
        }
        if (z11 && this.f39667p == null) {
            this.f39667p = new f(this.f39657f.f(9, 2));
        }
        this.f39657f.r();
        this.f39661j = this.f39653b.v() - 5;
        this.f39658g = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    private boolean l(InterfaceC2473q interfaceC2473q) {
        boolean zA;
        boolean z10;
        long j10;
        long jF = f();
        int i10 = this.f39662k;
        if (i10 == 8 && this.f39666o != null) {
            e();
            zA = this.f39666o.a(i(interfaceC2473q), jF);
        } else {
            if (i10 != 9 || this.f39667p == null) {
                if (i10 != 18 || this.f39665n) {
                    interfaceC2473q.m(this.f39663l);
                    zA = false;
                    z10 = false;
                } else {
                    zA = this.f39656e.a(i(interfaceC2473q), jF);
                    long jD = this.f39656e.d();
                    if (jD != -9223372036854775807L) {
                        this.f39657f.g(new E(this.f39656e.e(), this.f39656e.f(), jD));
                        this.f39665n = true;
                    }
                }
                if (!this.f39659h && zA) {
                    this.f39659h = true;
                    if (this.f39656e.d() == -9223372036854775807L) {
                        j10 = -this.f39664m;
                    } else {
                        j10 = 0;
                    }
                    this.f39660i = j10;
                }
                this.f39661j = 4;
                this.f39658g = 2;
                return z10;
            }
            e();
            zA = this.f39667p.a(i(interfaceC2473q), jF);
        }
        z10 = true;
        if (!this.f39659h) {
            this.f39659h = true;
            if (this.f39656e.d() == -9223372036854775807L) {
                j10 = -this.f39664m;
            } else {
                j10 = 0;
            }
            this.f39660i = j10;
        }
        this.f39661j = 4;
        this.f39658g = 2;
        return z10;
    }

    private boolean m(InterfaceC2473q interfaceC2473q) {
        if (!interfaceC2473q.e(this.f39654c.f(), 0, 11, true)) {
            return false;
        }
        this.f39654c.b0(0);
        this.f39662k = this.f39654c.M();
        this.f39663l = this.f39654c.P();
        this.f39664m = this.f39654c.P();
        this.f39664m = (((long) (this.f39654c.M() << 24)) | this.f39664m) * 1000;
        this.f39654c.c0(3);
        this.f39658g = 4;
        return true;
    }

    private void o(InterfaceC2473q interfaceC2473q) {
        interfaceC2473q.m(this.f39661j);
        this.f39661j = 0;
        this.f39658g = 3;
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        if (j10 == 0) {
            this.f39658g = 1;
            this.f39659h = false;
        } else {
            this.f39658g = 3;
        }
        this.f39661j = 0;
    }

    @Override // p102h2.InterfaceC2472p
    public void d(r rVar) {
        this.f39657f = rVar;
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        interfaceC2473q.o(this.f39652a.f(), 0, 3);
        this.f39652a.b0(0);
        if (this.f39652a.P() != 4607062) {
            return false;
        }
        interfaceC2473q.o(this.f39652a.f(), 0, 2);
        this.f39652a.b0(0);
        if ((this.f39652a.U() & 250) != 0) {
            return false;
        }
        interfaceC2473q.o(this.f39652a.f(), 0, 4);
        this.f39652a.b0(0);
        int iV = this.f39652a.v();
        interfaceC2473q.d();
        interfaceC2473q.k(iV);
        interfaceC2473q.o(this.f39652a.f(), 0, 4);
        this.f39652a.b0(0);
        return this.f39652a.v() == 0;
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) {
        AbstractC0879a.i(this.f39657f);
        while (true) {
            int i11 = this.f39658g;
            if (i11 != 1) {
                if (i11 == 2) {
                    o(interfaceC2473q);
                } else if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException();
                    }
                    if (l(interfaceC2473q)) {
                        return 0;
                    }
                } else if (!m(interfaceC2473q)) {
                    return -1;
                }
            } else if (!j(interfaceC2473q)) {
                return -1;
            }
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
