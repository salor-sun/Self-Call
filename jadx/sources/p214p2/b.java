package p214p2;

import B2.n;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.H;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.J;
import p102h2.r;
import p312w2.a;

/* JADX INFO: loaded from: classes.dex */
final class b implements InterfaceC2472p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r f41029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f41032e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f41034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC2473q f41035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f41036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private n f41037j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f41028a = new H(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f41033f = -1;

    private void c(InterfaceC2473q interfaceC2473q) {
        this.f41028a.X(2);
        interfaceC2473q.o(this.f41028a.f(), 0, 2);
        interfaceC2473q.k(this.f41028a.U() - 2);
    }

    private void e() {
        ((r) AbstractC0879a.e(this.f41029b)).r();
        this.f41029b.g(new J.b(-9223372036854775807L));
        this.f41030c = 6;
    }

    private static a f(String str, long j10) {
        c cVarA;
        if (j10 == -1 || (cVarA = f.a(str)) == null) {
            return null;
        }
        return cVarA.a(j10);
    }

    private void i(a aVar) {
        ((r) AbstractC0879a.e(this.f41029b)).f(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, 4).e(new C0739v.b().W("image/jpeg").r0(new D1.H(aVar)).P());
    }

    private int j(InterfaceC2473q interfaceC2473q) {
        this.f41028a.X(2);
        interfaceC2473q.o(this.f41028a.f(), 0, 2);
        return this.f41028a.U();
    }

    private void l(InterfaceC2473q interfaceC2473q) {
        this.f41028a.X(2);
        interfaceC2473q.readFully(this.f41028a.f(), 0, 2);
        int iU = this.f41028a.U();
        this.f41031d = iU;
        if (iU == 65498) {
            if (this.f41033f != -1) {
                this.f41030c = 4;
                return;
            } else {
                e();
                return;
            }
        }
        if ((iU < 65488 || iU > 65497) && iU != 65281) {
            this.f41030c = 1;
        }
    }

    private void m(InterfaceC2473q interfaceC2473q) {
        String strG;
        if (this.f41031d == 65505) {
            H h10 = new H(this.f41032e);
            interfaceC2473q.readFully(h10.f(), 0, this.f41032e);
            if (this.f41034g == null && "http://ns.adobe.com/xap/1.0/".equals(h10.G()) && (strG = h10.G()) != null) {
                a aVarF = f(strG, interfaceC2473q.getLength());
                this.f41034g = aVarF;
                if (aVarF != null) {
                    this.f41033f = aVarF.f44883d;
                }
            }
        } else {
            interfaceC2473q.m(this.f41032e);
        }
        this.f41030c = 0;
    }

    private void o(InterfaceC2473q interfaceC2473q) {
        this.f41028a.X(2);
        interfaceC2473q.readFully(this.f41028a.f(), 0, 2);
        this.f41032e = this.f41028a.U() - 2;
        this.f41030c = 2;
    }

    private void p(InterfaceC2473q interfaceC2473q) {
        if (!interfaceC2473q.c(this.f41028a.f(), 0, 1, true)) {
            e();
            return;
        }
        interfaceC2473q.d();
        if (this.f41037j == null) {
            this.f41037j = new n(E2.r.a.f4536a, 8);
        }
        d dVar = new d(interfaceC2473q, this.f41033f);
        this.f41036i = dVar;
        if (!this.f41037j.g(dVar)) {
            e();
        } else {
            this.f41037j.d(new e(this.f41033f, (r) AbstractC0879a.e(this.f41029b)));
            q();
        }
    }

    private void q() {
        i((a) AbstractC0879a.e(this.f41034g));
        this.f41030c = 5;
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
        n nVar = this.f41037j;
        if (nVar != null) {
            nVar.a();
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        if (j10 == 0) {
            this.f41030c = 0;
            this.f41037j = null;
        } else if (this.f41030c == 5) {
            ((n) AbstractC0879a.e(this.f41037j)).b(j10, j11);
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void d(r rVar) {
        this.f41029b = rVar;
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        if (j(interfaceC2473q) != 65496) {
            return false;
        }
        int iJ = j(interfaceC2473q);
        this.f41031d = iJ;
        if (iJ == 65504) {
            c(interfaceC2473q);
            this.f41031d = j(interfaceC2473q);
        }
        return this.f41031d == 65505;
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) {
        int i11 = this.f41030c;
        if (i11 == 0) {
            l(interfaceC2473q);
            return 0;
        }
        if (i11 == 1) {
            o(interfaceC2473q);
            return 0;
        }
        if (i11 == 2) {
            m(interfaceC2473q);
            return 0;
        }
        if (i11 == 4) {
            long position = interfaceC2473q.getPosition();
            long j10 = this.f41033f;
            if (position != j10) {
                i10.f36864a = j10;
                return 1;
            }
            p(interfaceC2473q);
            return 0;
        }
        if (i11 != 5) {
            if (i11 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f41036i == null || interfaceC2473q != this.f41035h) {
            this.f41035h = interfaceC2473q;
            this.f41036i = new d(interfaceC2473q, this.f41033f);
        }
        int iN = ((n) AbstractC0879a.e(this.f41037j)).n(this.f41036i, i10);
        if (iN == 1) {
            i10.f36864a += this.f41033f;
        }
        return iN;
    }
}
