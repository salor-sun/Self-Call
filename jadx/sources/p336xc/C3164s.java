package p336xc;

/* JADX INFO: renamed from: xc.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3164s extends B0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C3157o f45385u;

    public C3164s(C3157o c3157o) {
        this.f45385u = c3157o;
    }

    @Override // p336xc.B0
    public boolean w() {
        return true;
    }

    @Override // p336xc.B0
    public void x(Throwable th) {
        C3157o c3157o = this.f45385u;
        c3157o.P(c3157o.u(v()));
    }
}
