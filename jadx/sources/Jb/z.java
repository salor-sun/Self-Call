package Jb;

import p070ec.C2382y;
import p098gc.InterfaceC2455s;
import p251rb.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements InterfaceC2455s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f8030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2382y f8031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p098gc.r f8033e;

    public z(x xVar, C2382y c2382y, boolean z10, p098gc.r rVar) {
        p026bb.n.g(xVar, "binaryClass");
        p026bb.n.g(rVar, "abiStability");
        this.f8030b = xVar;
        this.f8031c = c2382y;
        this.f8032d = z10;
        this.f8033e = rVar;
    }

    @Override // p098gc.InterfaceC2455s
    public String a() {
        return "Class '" + this.f8030b.o().a().a() + '\'';
    }

    @Override // p251rb.h0
    public i0 b() {
        i0 i0Var = i0.f42541a;
        p026bb.n.f(i0Var, "NO_SOURCE_FILE");
        return i0Var;
    }

    public final x d() {
        return this.f8030b;
    }

    public String toString() {
        return z.class.getSimpleName() + ": " + this.f8030b;
    }
}
