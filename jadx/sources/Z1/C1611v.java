package Z1;

import G1.AbstractC0879a;
import java.util.Objects;

/* JADX INFO: renamed from: Z1.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1611v extends AbstractC1591a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f19478x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private D1.A f19479y;

    @Override // Z1.AbstractC1591a
    protected void E(I1.B b10) {
        F(new f0(this.f19478x, true, false, false, null, f()));
    }

    @Override // Z1.D
    public synchronized void b(D1.A a10) {
        this.f19479y = a10;
    }

    @Override // Z1.D
    public boolean c(D1.A a10) {
        D1.A.h hVar = a10.f2669b;
        D1.A.h hVar2 = (D1.A.h) AbstractC0879a.e(f().f2669b);
        if (hVar == null || !hVar.f2770a.equals(hVar2.f2770a) || !Objects.equals(hVar.f2771b, hVar2.f2771b)) {
            return false;
        }
        long j10 = hVar.f2779j;
        return j10 == -9223372036854775807L || G1.Y.U0(j10) == this.f19478x;
    }

    @Override // Z1.D
    public synchronized D1.A f() {
        return this.f19479y;
    }

    @Override // Z1.D
    public void g(C c10) {
        ((C1610u) c10).o();
    }

    @Override // Z1.D
    public C u(D.b bVar, p046d2.b bVar2, long j10) {
        D1.A aF = f();
        AbstractC0879a.e(aF.f2669b);
        AbstractC0879a.f(aF.f2669b.f2771b, "Externally loaded mediaItems require a MIME type.");
        D1.A.h hVar = aF.f2669b;
        return new C1610u(hVar.f2770a, hVar.f2771b, null);
    }

    private C1611v(D1.A a10, long j10, InterfaceC1609t interfaceC1609t) {
        this.f19479y = a10;
        this.f19478x = j10;
    }

    @Override // Z1.AbstractC1591a
    protected void G() {
    }

    @Override // Z1.D
    public void k() {
    }

    /* JADX INFO: renamed from: Z1.v$b */
    public static final class b implements D.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f19480c;

        public b(long j10, InterfaceC1609t interfaceC1609t) {
            this.f19480c = j10;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C1611v f(D1.A a10) {
            return new C1611v(a10, this.f19480c, null);
        }

        @Override // Z1.D.a
        public D.a d(Q1.w wVar) {
            return this;
        }

        @Override // Z1.D.a
        public D.a e(p046d2.k kVar) {
            return this;
        }
    }
}
