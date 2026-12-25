package p210oc;

import p026bb.n;
import p126ic.S;
import p140jc.e;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m0 f41004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final S f41005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S f41006c;

    public d(m0 m0Var, S s10, S s11) {
        n.g(m0Var, "typeParameter");
        n.g(s10, "inProjection");
        n.g(s11, "outProjection");
        this.f41004a = m0Var;
        this.f41005b = s10;
        this.f41006c = s11;
    }

    public final S a() {
        return this.f41005b;
    }

    public final S b() {
        return this.f41006c;
    }

    public final m0 c() {
        return this.f41004a;
    }

    public final boolean d() {
        return e.f38407a.c(this.f41005b, this.f41006c);
    }
}
