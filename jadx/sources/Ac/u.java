package Ac;

import p336xc.InterfaceC3173w0;

/* JADX INFO: loaded from: classes2.dex */
final class u implements G, InterfaceC0651c, Bc.m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final /* synthetic */ G f795q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC3173w0 f796r;

    public u(G g10, InterfaceC3173w0 interfaceC3173w0) {
        this.f795q = g10;
        this.f796r = interfaceC3173w0;
    }

    @Override // Ac.w, Ac.InterfaceC0651c
    public Object a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
        return this.f795q.a(interfaceC0652d, eVar);
    }

    @Override // Bc.m
    public InterfaceC0651c b(Qa.i iVar, int i10, p364zc.a aVar) {
        return I.d(this, iVar, i10, aVar);
    }

    @Override // Ac.G
    public Object getValue() {
        return this.f795q.getValue();
    }
}
