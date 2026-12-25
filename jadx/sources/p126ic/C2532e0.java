package p126ic;

import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p027bc.k;
import p154kc.g;
import p154kc.m;

/* JADX INFO: renamed from: ic.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2532e0 extends AbstractC2530d0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final v0 f37860r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f37861s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f37862t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final k f37863u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Function1 f37864v;

    public C2532e0(v0 v0Var, List list, boolean z10, k kVar, Function1 function1) {
        n.g(v0Var, "constructor");
        n.g(list, "arguments");
        n.g(kVar, "memberScope");
        n.g(function1, "refinedTypeFactory");
        this.f37860r = v0Var;
        this.f37861s = list;
        this.f37862t = z10;
        this.f37863u = kVar;
        this.f37864v = function1;
        if (!(q() instanceof g) || (q() instanceof m)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + q() + '\n' + U0());
    }

    @Override // p126ic.S
    public List S0() {
        return this.f37861s;
    }

    @Override // p126ic.S
    public r0 T0() {
        return r0.f37907r.k();
    }

    @Override // p126ic.S
    public v0 U0() {
        return this.f37860r;
    }

    @Override // p126ic.S
    public boolean V0() {
        return this.f37862t;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: b1 */
    public AbstractC2530d0 Y0(boolean z10) {
        if (z10 == V0()) {
            return this;
        }
        return z10 ? new C2526b0(this) : new Z(this);
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: c1 */
    public AbstractC2530d0 a1(r0 r0Var) {
        n.g(r0Var, "newAttributes");
        return r0Var.isEmpty() ? this : new C2534f0(this, r0Var);
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 e1(p140jc.g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) this.f37864v.c(gVar);
        return abstractC2530d0 == null ? this : abstractC2530d0;
    }

    @Override // p126ic.S
    public k q() {
        return this.f37863u;
    }
}
