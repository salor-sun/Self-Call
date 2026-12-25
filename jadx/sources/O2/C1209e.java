package O2;

import p102h2.AbstractC2459c;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;

/* JADX INFO: renamed from: O2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1209e implements InterfaceC2472p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p102h2.u f11945d = new p102h2.u() { // from class: O2.d
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return C1209e.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1210f f11946a = new C1210f("audio/ac4");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.H f11947b = new G1.H(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11948c;

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new C1209e()};
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f11948c = false;
        this.f11946a.c();
    }

    @Override // p102h2.InterfaceC2472p
    public void d(p102h2.r rVar) {
        this.f11946a.e(rVar, new L.d(0, 1));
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
            interfaceC2473q.o(h10.f(), 0, 7);
            h10.b0(0);
            int iU = h10.U();
            if (iU == 44096 || iU == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iH = AbstractC2459c.h(h10.f(), iU);
                if (iH == -1) {
                    return false;
                }
                interfaceC2473q.k(iH - 7);
            } else {
                interfaceC2473q.d();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC2473q.k(i12);
                i11 = 0;
            }
        }
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, p102h2.I i10) {
        int i11 = interfaceC2473q.read(this.f11947b.f(), 0, 16384);
        if (i11 == -1) {
            return -1;
        }
        this.f11947b.b0(0);
        this.f11947b.a0(i11);
        if (!this.f11948c) {
            this.f11946a.f(0L, 4);
            this.f11948c = true;
        }
        this.f11946a.b(this.f11947b);
        return 0;
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
