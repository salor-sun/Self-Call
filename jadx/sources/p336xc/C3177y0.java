package p336xc;

/* JADX INFO: renamed from: xc.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3177y0 extends C0 implements InterfaceC3178z {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f45397s;

    public C3177y0(InterfaceC3173w0 interfaceC3173w0) {
        super(true);
        m0(interfaceC3173w0);
        this.f45397s = X0();
    }

    private final boolean X0() {
        C0 c0V;
        InterfaceC3166t interfaceC3166tG0 = g0();
        C3168u c3168u = interfaceC3166tG0 instanceof C3168u ? (C3168u) interfaceC3166tG0 : null;
        if (c3168u != null && (c0V = c3168u.v()) != null) {
            while (!c0V.c0()) {
                InterfaceC3166t interfaceC3166tG1 = c0V.g0();
                C3168u c3168u2 = interfaceC3166tG1 instanceof C3168u ? (C3168u) interfaceC3166tG1 : null;
                if (c3168u2 == null || (c0V = c3168u2.v()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p336xc.InterfaceC3178z
    public boolean W(Throwable th) {
        return t0(new B(th, false, 2, null));
    }

    @Override // p336xc.C0
    public boolean c0() {
        return this.f45397s;
    }

    @Override // p336xc.C0
    public boolean d0() {
        return true;
    }
}
