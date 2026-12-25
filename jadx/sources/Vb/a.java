package Vb;

import Na.AbstractC1199u;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p027bc.k;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.r0;
import p140jc.g;
import p154kc.h;
import p154kc.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC2530d0 implements p182mc.d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final B0 f18023r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b f18024s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f18025t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final r0 f18026u;

    public /* synthetic */ a(B0 b10, b bVar, boolean z10, r0 r0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(b10, (i10 & 2) != 0 ? new c(b10) : bVar, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? r0.f37907r.k() : r0Var);
    }

    @Override // p126ic.S
    public List S0() {
        return AbstractC1199u.l();
    }

    @Override // p126ic.S
    public r0 T0() {
        return this.f18026u;
    }

    @Override // p126ic.S
    public boolean V0() {
        return this.f18025t;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: c1 */
    public AbstractC2530d0 a1(r0 r0Var) {
        n.g(r0Var, "newAttributes");
        return new a(this.f18023r, U0(), V0(), r0Var);
    }

    @Override // p126ic.S
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public b U0() {
        return this.f18024s;
    }

    @Override // p126ic.AbstractC2530d0
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public a Y0(boolean z10) {
        return z10 == V0() ? this : new a(this.f18023r, U0(), z10, T0());
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public a e1(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        B0 b0Q = this.f18023r.q(gVar);
        n.f(b0Q, "refine(...)");
        return new a(b0Q, U0(), V0(), T0());
    }

    @Override // p126ic.S
    public k q() {
        return l.a(h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // p126ic.AbstractC2530d0
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Captured(");
        sb2.append(this.f18023r);
        sb2.append(')');
        sb2.append(V0() ? "?" : "");
        return sb2.toString();
    }

    public a(B0 b10, b bVar, boolean z10, r0 r0Var) {
        n.g(b10, "typeProjection");
        n.g(bVar, "constructor");
        n.g(r0Var, "attributes");
        this.f18023r = b10;
        this.f18024s = bVar;
        this.f18025t = z10;
        this.f18026u = r0Var;
    }
}
