package p336xc;

/* JADX INFO: renamed from: xc.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3168u extends B0 implements InterfaceC3166t {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final InterfaceC3170v f45390u;

    public C3168u(InterfaceC3170v interfaceC3170v) {
        this.f45390u = interfaceC3170v;
    }

    @Override // p336xc.InterfaceC3166t
    public boolean f(Throwable th) {
        return v().C(th);
    }

    @Override // p336xc.InterfaceC3166t
    public InterfaceC3173w0 getParent() {
        return v();
    }

    @Override // p336xc.B0
    public boolean w() {
        return true;
    }

    @Override // p336xc.B0
    public void x(Throwable th) {
        this.f45390u.x0(v());
    }
}
