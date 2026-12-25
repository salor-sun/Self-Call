package E;

import G.InterfaceC0838m;
import G.Q1;
import G.c2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: E.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0757l implements InterfaceC0746a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4303d;

    public /* synthetic */ C0757l(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    @Override // E.InterfaceC0746a
    public c2 a(boolean z10, InterfaceC0838m interfaceC0838m, int i10) {
        interfaceC0838m.B(1464782856);
        c2 c2VarI = Q1.i(p001a0.Z.g(z10 ? this.f4301b : this.f4303d), interfaceC0838m, 0);
        interfaceC0838m.V();
        return c2VarI;
    }

    @Override // E.InterfaceC0746a
    public c2 b(boolean z10, InterfaceC0838m interfaceC0838m, int i10) {
        interfaceC0838m.B(1290125638);
        c2 c2VarI = Q1.i(p001a0.Z.g(z10 ? this.f4300a : this.f4302c), interfaceC0838m, 0);
        interfaceC0838m.V();
        return c2VarI;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !p026bb.n.c(p026bb.E.b(C0757l.class), p026bb.E.b(obj.getClass()))) {
            return false;
        }
        C0757l c0757l = (C0757l) obj;
        return p001a0.Z.m(this.f4300a, c0757l.f4300a) && p001a0.Z.m(this.f4301b, c0757l.f4301b) && p001a0.Z.m(this.f4302c, c0757l.f4302c) && p001a0.Z.m(this.f4303d, c0757l.f4303d);
    }

    public int hashCode() {
        return (((((p001a0.Z.s(this.f4300a) * 31) + p001a0.Z.s(this.f4301b)) * 31) + p001a0.Z.s(this.f4302c)) * 31) + p001a0.Z.s(this.f4303d);
    }

    private C0757l(long j10, long j11, long j12, long j13) {
        this.f4300a = j10;
        this.f4301b = j11;
        this.f4302c = j12;
        this.f4303d = j13;
    }
}
