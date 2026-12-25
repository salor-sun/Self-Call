package Vb;

import Na.AbstractC1199u;
import java.util.Collection;
import java.util.List;
import p126ic.B0;
import p126ic.N0;
import p126ic.S;
import p140jc.g;
import p140jc.n;
import p209ob.i;
import p251rb.InterfaceC2934h;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B0 f18027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f18028b;

    public c(B0 b10) {
        p026bb.n.g(b10, "projection");
        this.f18027a = b10;
        a().b();
        N0 n10 = N0.INVARIANT;
    }

    @Override // Vb.b
    public B0 a() {
        return this.f18027a;
    }

    @Override // p126ic.v0
    public List b() {
        return AbstractC1199u.l();
    }

    public Void c() {
        return null;
    }

    public final n d() {
        return this.f18028b;
    }

    @Override // p126ic.v0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public c q(g gVar) {
        p026bb.n.g(gVar, "kotlinTypeRefiner");
        B0 b0Q = a().q(gVar);
        p026bb.n.f(b0Q, "refine(...)");
        return new c(b0Q);
    }

    public final void f(n nVar) {
        this.f18028b = nVar;
    }

    @Override // p126ic.v0
    public Collection m() {
        S type = a().b() == N0.OUT_VARIANCE ? a().getType() : p().J();
        p026bb.n.d(type);
        return AbstractC1199u.e(type);
    }

    @Override // p126ic.v0
    public i p() {
        i iVarP = a().getType().U0().p();
        p026bb.n.f(iVarP, "getBuiltIns(...)");
        return iVarP;
    }

    @Override // p126ic.v0
    public /* bridge */ /* synthetic */ InterfaceC2934h r() {
        return (InterfaceC2934h) c();
    }

    @Override // p126ic.v0
    public boolean s() {
        return false;
    }

    public String toString() {
        return "CapturedTypeConstructor(" + a() + ')';
    }
}
