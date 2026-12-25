package p140jc;

import Na.AbstractC1199u;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p027bc.k;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.M0;
import p126ic.r0;
import p154kc.h;
import p154kc.l;
import p182mc.b;
import p182mc.d;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends AbstractC2530d0 implements d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b f38411r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final n f38412s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final M0 f38413t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final r0 f38414u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f38415v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f38416w;

    public /* synthetic */ i(b bVar, n nVar, M0 m10, r0 r0Var, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, nVar, m10, (i10 & 8) != 0 ? r0.f37907r.k() : r0Var, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? false : z11);
    }

    @Override // p126ic.S
    public List S0() {
        return AbstractC1199u.l();
    }

    @Override // p126ic.S
    public r0 T0() {
        return this.f38414u;
    }

    @Override // p126ic.S
    public boolean V0() {
        return this.f38415v;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: c1 */
    public AbstractC2530d0 a1(r0 r0Var) {
        n.g(r0Var, "newAttributes");
        return new i(this.f38411r, U0(), this.f38413t, r0Var, V0(), this.f38416w);
    }

    public final b d1() {
        return this.f38411r;
    }

    @Override // p126ic.S
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public n U0() {
        return this.f38412s;
    }

    public final M0 f1() {
        return this.f38413t;
    }

    public final boolean g1() {
        return this.f38416w;
    }

    @Override // p126ic.AbstractC2530d0
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public i Y0(boolean z10) {
        return new i(this.f38411r, U0(), this.f38413t, T0(), z10, false, 32, null);
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public i e1(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        b bVar = this.f38411r;
        n nVarQ = U0().q(gVar);
        M0 m10 = this.f38413t;
        return new i(bVar, nVarQ, m10 != null ? gVar.a(m10).X0() : null, T0(), V0(), false, 32, null);
    }

    @Override // p126ic.S
    public k q() {
        return l.a(h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public i(b bVar, n nVar, M0 m10, r0 r0Var, boolean z10, boolean z11) {
        n.g(bVar, "captureStatus");
        n.g(nVar, "constructor");
        n.g(r0Var, "attributes");
        this.f38411r = bVar;
        this.f38412s = nVar;
        this.f38413t = m10;
        this.f38414u = r0Var;
        this.f38415v = z10;
        this.f38416w = z11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(b bVar, M0 m10, B0 b10, m0 m0Var) {
        this(bVar, new n(b10, null, null, m0Var, 6, null), m10, null, false, false, 56, null);
        n.g(bVar, "captureStatus");
        n.g(b10, "projection");
        n.g(m0Var, "typeParameter");
    }
}
