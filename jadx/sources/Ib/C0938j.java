package Ib;

import p126ic.AbstractC2530d0;
import p126ic.InterfaceC2524a0;
import p126ic.J0;
import p126ic.L0;
import p126ic.M0;

/* JADX INFO: renamed from: Ib.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0938j extends p126ic.A implements InterfaceC2524a0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AbstractC2530d0 f7690r;

    public C0938j(AbstractC2530d0 abstractC2530d0) {
        p026bb.n.g(abstractC2530d0, "delegate");
        this.f7690r = abstractC2530d0;
    }

    private final AbstractC2530d0 g1(AbstractC2530d0 abstractC2530d0) {
        AbstractC2530d0 abstractC2530d0Y0 = abstractC2530d0.Y0(false);
        return !p196nc.d.y(abstractC2530d0) ? abstractC2530d0Y0 : new C0938j(abstractC2530d0Y0);
    }

    @Override // p126ic.InterfaceC2559w
    public boolean J0() {
        return true;
    }

    @Override // p126ic.A, p126ic.S
    public boolean V0() {
        return false;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: b1 */
    public AbstractC2530d0 Y0(boolean z10) {
        return z10 ? d1().Y0(true) : this;
    }

    @Override // p126ic.A
    protected AbstractC2530d0 d1() {
        return this.f7690r;
    }

    @Override // p126ic.AbstractC2530d0
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public C0938j a1(p126ic.r0 r0Var) {
        p026bb.n.g(r0Var, "newAttributes");
        return new C0938j(d1().a1(r0Var));
    }

    @Override // p126ic.A
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public C0938j f1(AbstractC2530d0 abstractC2530d0) {
        p026bb.n.g(abstractC2530d0, "delegate");
        return new C0938j(abstractC2530d0);
    }

    @Override // p126ic.InterfaceC2559w
    public p126ic.S x0(p126ic.S s10) {
        p026bb.n.g(s10, "replacement");
        M0 m0X0 = s10.X0();
        if (!p196nc.d.y(m0X0) && !J0.l(m0X0)) {
            return m0X0;
        }
        if (m0X0 instanceof AbstractC2530d0) {
            return g1((AbstractC2530d0) m0X0);
        }
        if (!(m0X0 instanceof p126ic.I)) {
            throw new Ma.n();
        }
        p126ic.I i10 = (p126ic.I) m0X0;
        return L0.d(p126ic.V.e(g1(i10.c1()), g1(i10.d1())), L0.a(m0X0));
    }
}
