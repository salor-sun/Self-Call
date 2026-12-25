package O2;

import p102h2.AbstractC2458b;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;

/* JADX INFO: renamed from: O2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1206b implements InterfaceC2472p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p102h2.u f11927d = new p102h2.u() { // from class: O2.a
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return C1206b.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1207c f11928a = new C1207c("audio/ac3");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.H f11929b = new G1.H(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11930c;

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new C1206b()};
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f11930c = false;
        this.f11928a.c();
    }

    @Override // p102h2.InterfaceC2472p
    public void d(p102h2.r rVar) {
        this.f11928a.e(rVar, new L.d(0, 1));
        rVar.r();
        rVar.g(new h2.J.b(-9223372036854775807L));
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        G1.H h10 = new G1.H(10);
        int i10 = 0;
        while (true) {
            interfaceC2473q.o(h10.f(), 0, 10);
            h10.b0(0);
            if (h10.P() != 4801587) {
                break;
            }
            h10.c0(3);
            int iL = h10.L();
            i10 += iL + 10;
            interfaceC2473q.k(iL);
        }
        interfaceC2473q.d();
        interfaceC2473q.k(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            interfaceC2473q.o(h10.f(), 0, 6);
            h10.b0(0);
            if (h10.U() != 2935) {
                interfaceC2473q.d();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC2473q.k(i12);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iG = AbstractC2458b.g(h10.f());
                if (iG == -1) {
                    return false;
                }
                interfaceC2473q.k(iG - 6);
            }
        }
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, p102h2.I i10) {
        int i11 = interfaceC2473q.read(this.f11929b.f(), 0, 2786);
        if (i11 == -1) {
            return -1;
        }
        this.f11929b.b0(0);
        this.f11929b.a0(i11);
        if (!this.f11930c) {
            this.f11928a.f(0L, 4);
            this.f11930c = true;
        }
        this.f11928a.b(this.f11929b);
        return 0;
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
