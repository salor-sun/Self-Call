package p200o2;

import G1.H;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.L;
import p102h2.r;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC2472p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f40371a = new H(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L f40372b = new L(-1, -1, "image/heif");

    private boolean c(InterfaceC2473q interfaceC2473q, int i10) {
        this.f40371a.X(4);
        interfaceC2473q.o(this.f40371a.f(), 0, 4);
        return this.f40371a.O() == ((long) i10);
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f40372b.b(j10, j11);
    }

    @Override // p102h2.InterfaceC2472p
    public void d(r rVar) {
        this.f40372b.d(rVar);
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        interfaceC2473q.k(4);
        return c(interfaceC2473q, 1718909296) && c(interfaceC2473q, 1751476579);
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) {
        return this.f40372b.n(interfaceC2473q, i10);
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
