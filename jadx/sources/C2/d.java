package C2;

import D1.J;
import G1.AbstractC0879a;
import G1.H;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.O;
import p102h2.r;
import p102h2.u;

/* JADX INFO: loaded from: classes.dex */
public class d implements InterfaceC2472p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f2419d = new u() { // from class: C2.c
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return d.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f2420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f2421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2422c;

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new d()};
    }

    private static H e(H h10) {
        h10.b0(0);
        return h10;
    }

    private boolean f(InterfaceC2473q interfaceC2473q) {
        f fVar = new f();
        if (fVar.a(interfaceC2473q, true) && (fVar.f2429b & 2) == 2) {
            int iMin = Math.min(fVar.f2436i, 8);
            H h10 = new H(iMin);
            interfaceC2473q.o(h10.f(), 0, iMin);
            if (b.p(e(h10))) {
                this.f2421b = new b();
            } else if (j.r(e(h10))) {
                this.f2421b = new j();
            } else if (h.o(e(h10))) {
                this.f2421b = new h();
            }
            return true;
        }
        return false;
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        i iVar = this.f2421b;
        if (iVar != null) {
            iVar.m(j10, j11);
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void d(r rVar) {
        this.f2420a = rVar;
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        try {
            return f(interfaceC2473q);
        } catch (J unused) {
            return false;
        }
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) throws J {
        AbstractC0879a.i(this.f2420a);
        if (this.f2421b == null) {
            if (!f(interfaceC2473q)) {
                throw J.a("Failed to determine bitstream type", null);
            }
            interfaceC2473q.d();
        }
        if (!this.f2422c) {
            O oF = this.f2420a.f(0, 1);
            this.f2420a.r();
            this.f2421b.d(this.f2420a, oF);
            this.f2422c = true;
        }
        return this.f2421b.g(interfaceC2473q, i10);
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
