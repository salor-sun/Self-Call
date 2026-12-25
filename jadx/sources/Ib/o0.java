package Ib;

import Ab.C0631d;
import Ab.EnumC0630c;
import Eb.C0780j;
import Na.AbstractC1199u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p126ic.J0;
import p126ic.L0;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
final class o0 extends AbstractC0932d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p265sb.a f7713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Db.k f7715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final EnumC0630c f7716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7717e;

    public /* synthetic */ o0(p265sb.a aVar, boolean z10, Db.k kVar, EnumC0630c enumC0630c, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, z10, kVar, enumC0630c, (i10 & 16) != 0 ? false : z11);
    }

    @Override // Ib.AbstractC0932d
    public boolean B(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        return p209ob.i.e0((p126ic.S) iVar);
    }

    @Override // Ib.AbstractC0932d
    public boolean C() {
        return this.f7714b;
    }

    @Override // Ib.AbstractC0932d
    public boolean D(p182mc.i iVar, p182mc.i iVar2) {
        p026bb.n.g(iVar, "<this>");
        p026bb.n.g(iVar2, "other");
        return this.f7715c.a().k().b((p126ic.S) iVar, (p126ic.S) iVar2);
    }

    @Override // Ib.AbstractC0932d
    public boolean E(p182mc.q qVar) {
        p026bb.n.g(qVar, "<this>");
        return qVar instanceof Eb.c0;
    }

    @Override // Ib.AbstractC0932d
    public boolean F(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        return ((p126ic.S) iVar).X0() instanceof C0938j;
    }

    @Override // Ib.AbstractC0932d
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public boolean l(p265sb.c cVar, p182mc.i iVar) {
        p026bb.n.g(cVar, "<this>");
        if ((cVar instanceof Cb.g) && ((Cb.g) cVar).c()) {
            return true;
        }
        if ((cVar instanceof C0780j) && !u() && (((C0780j) cVar).l() || q() == EnumC0630c.TYPE_PARAMETER_BOUNDS)) {
            return true;
        }
        return iVar != null && p209ob.i.r0((p126ic.S) iVar) && m().p(cVar) && !this.f7715c.a().q().d();
    }

    @Override // Ib.AbstractC0932d
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public C0631d m() {
        return this.f7715c.a().a();
    }

    @Override // Ib.AbstractC0932d
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public p126ic.S v(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        return L0.a((p126ic.S) iVar);
    }

    @Override // Ib.AbstractC0932d
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public p182mc.t A() {
        return p140jc.s.f38434a;
    }

    @Override // Ib.AbstractC0932d
    public Iterable n(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        return ((p126ic.S) iVar).getAnnotations();
    }

    @Override // Ib.AbstractC0932d
    public Iterable p() {
        p265sb.h annotations;
        p265sb.a aVar = this.f7713a;
        return (aVar == null || (annotations = aVar.getAnnotations()) == null) ? AbstractC1199u.l() : annotations;
    }

    @Override // Ib.AbstractC0932d
    public EnumC0630c q() {
        return this.f7716d;
    }

    @Override // Ib.AbstractC0932d
    public Ab.E r() {
        return this.f7715c.b();
    }

    @Override // Ib.AbstractC0932d
    public boolean s() {
        p265sb.a aVar = this.f7713a;
        return (aVar instanceof p251rb.t0) && ((p251rb.t0) aVar).y0() != null;
    }

    @Override // Ib.AbstractC0932d
    protected C0940l t(C0940l c0940l, Ab.w wVar) {
        C0940l c0940lB;
        if (c0940l != null && (c0940lB = C0940l.b(c0940l, EnumC0939k.NOT_NULL, false, 2, null)) != null) {
            return c0940lB;
        }
        if (wVar != null) {
            return wVar.d();
        }
        return null;
    }

    @Override // Ib.AbstractC0932d
    public boolean u() {
        return this.f7715c.a().q().c();
    }

    @Override // Ib.AbstractC0932d
    public Qb.d x(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        InterfaceC2931e interfaceC2931eF = J0.f((p126ic.S) iVar);
        if (interfaceC2931eF != null) {
            return Ub.i.m(interfaceC2931eF);
        }
        return null;
    }

    @Override // Ib.AbstractC0932d
    public boolean z() {
        return this.f7717e;
    }

    public o0(p265sb.a aVar, boolean z10, Db.k kVar, EnumC0630c enumC0630c, boolean z11) {
        p026bb.n.g(kVar, "containerContext");
        p026bb.n.g(enumC0630c, "containerApplicabilityType");
        this.f7713a = aVar;
        this.f7714b = z10;
        this.f7715c = kVar;
        this.f7716d = enumC0630c;
        this.f7717e = z11;
    }
}
