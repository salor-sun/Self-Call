package p126ic;

import Ma.j;
import Ma.m;
import kotlin.Lazy;
import p026bb.n;
import p140jc.g;
import p251rb.m0;

/* JADX INFO: renamed from: ic.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2544k0 extends C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m0 f37882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f37883b;

    public C2544k0(m0 m0Var) {
        n.g(m0Var, "typeParameter");
        this.f37882a = m0Var;
        this.f37883b = j.a(m.PUBLICATION, new C2542j0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S c(C2544k0 c2544k0) {
        return AbstractC2546l0.b(c2544k0.f37882a);
    }

    private final S e() {
        return (S) this.f37883b.getValue();
    }

    @Override // p126ic.B0
    public boolean a() {
        return true;
    }

    @Override // p126ic.B0
    public N0 b() {
        return N0.OUT_VARIANCE;
    }

    @Override // p126ic.B0
    public S getType() {
        return e();
    }

    @Override // p126ic.B0
    public B0 q(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        return this;
    }
}
