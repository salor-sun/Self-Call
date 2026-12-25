package p140jc;

import Ub.o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p126ic.C2535g;
import p126ic.M0;
import p126ic.S;
import p126ic.u0;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f38430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f38431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o f38432e;

    public q(g gVar, f fVar) {
        n.g(gVar, "kotlinTypeRefiner");
        n.g(fVar, "kotlinTypePreparator");
        this.f38430c = gVar;
        this.f38431d = fVar;
        o oVarM = o.m(d());
        n.f(oVarM, "createWithTypeRefiner(...)");
        this.f38432e = oVarM;
    }

    @Override // p140jc.p
    public o a() {
        return this.f38432e;
    }

    @Override // p140jc.e
    public boolean b(S s10, S s11) {
        n.g(s10, "a");
        n.g(s11, "b");
        return e(AbstractC2585a.b(false, false, null, f(), d(), 6, null), s10.X0(), s11.X0());
    }

    @Override // p140jc.e
    public boolean c(S s10, S s11) {
        n.g(s10, "subtype");
        n.g(s11, "supertype");
        return g(AbstractC2585a.b(true, false, null, f(), d(), 6, null), s10.X0(), s11.X0());
    }

    @Override // p140jc.p
    public g d() {
        return this.f38430c;
    }

    public final boolean e(u0 u0Var, M0 m10, M0 m11) {
        n.g(u0Var, "<this>");
        n.g(m10, "a");
        n.g(m11, "b");
        return C2535g.f37870a.m(u0Var, m10, m11);
    }

    public f f() {
        return this.f38431d;
    }

    public final boolean g(u0 u0Var, M0 m10, M0 m11) {
        n.g(u0Var, "<this>");
        n.g(m10, "subType");
        n.g(m11, "superType");
        return C2535g.v(C2535g.f37870a, u0Var, m10, m11, false, 8, null);
    }

    public /* synthetic */ q(g gVar, f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, (i10 & 2) != 0 ? f.a.f38408a : fVar);
    }
}
