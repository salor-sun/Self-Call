package p214p2;

import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.L;
import p102h2.r;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC2472p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2472p f41027a;

    public a(int i10) {
        if ((i10 & 1) != 0) {
            this.f41027a = new L(65496, 2, "image/jpeg");
        } else {
            this.f41027a = new b();
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
        this.f41027a.a();
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f41027a.b(j10, j11);
    }

    @Override // p102h2.InterfaceC2472p
    public void d(r rVar) {
        this.f41027a.d(rVar);
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        return this.f41027a.g(interfaceC2473q);
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) {
        return this.f41027a.n(interfaceC2473q, i10);
    }
}
