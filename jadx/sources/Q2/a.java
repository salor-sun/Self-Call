package Q2;

import G1.H;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.L;
import p102h2.r;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC2472p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f13623a = new H(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L f13624b = new L(-1, -1, "image/webp");

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f13624b.b(j10, j11);
    }

    @Override // p102h2.InterfaceC2472p
    public void d(r rVar) {
        this.f13624b.d(rVar);
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        this.f13623a.X(4);
        interfaceC2473q.o(this.f13623a.f(), 0, 4);
        if (this.f13623a.O() != 1380533830) {
            return false;
        }
        interfaceC2473q.k(4);
        this.f13623a.X(4);
        interfaceC2473q.o(this.f13623a.f(), 0, 4);
        return this.f13623a.O() == 1464156752;
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) {
        return this.f13624b.n(interfaceC2473q, i10);
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
