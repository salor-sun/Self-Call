package p098gc;

import Lb.s;
import Nb.d;
import Nb.h;
import Nb.i;
import Qb.f;
import java.util.List;
import p112hc.n;
import p126ic.AbstractC2530d0;
import p126ic.F0;
import p126ic.G0;
import p126ic.N0;
import p126ic.S;
import p126ic.W;
import p251rb.AbstractC2946u;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.h0;
import p251rb.l0;
import p251rb.q0;
import p293ub.AbstractC3016g;

/* JADX INFO: loaded from: classes2.dex */
public final class P extends AbstractC3016g implements InterfaceC2456t {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final s f35984A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final d f35985B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final h f35986C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final i f35987D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final InterfaceC2455s f35988E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private AbstractC2530d0 f35989F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private AbstractC2530d0 f35990G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private List f35991H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private AbstractC2530d0 f35992I;

    /* JADX WARN: Illegal instructions before constructor call */
    public P(n nVar, InterfaceC2939m interfaceC2939m, p265sb.h hVar, f fVar, AbstractC2946u abstractC2946u, s sVar, d dVar, h hVar2, i iVar, InterfaceC2455s interfaceC2455s) {
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(interfaceC2939m, "containingDeclaration");
        p026bb.n.g(hVar, "annotations");
        p026bb.n.g(fVar, "name");
        p026bb.n.g(abstractC2946u, "visibility");
        p026bb.n.g(sVar, "proto");
        p026bb.n.g(dVar, "nameResolver");
        p026bb.n.g(hVar2, "typeTable");
        p026bb.n.g(iVar, "versionRequirementTable");
        h0 h0Var = h0.f42540a;
        p026bb.n.f(h0Var, "NO_SOURCE");
        super(nVar, interfaceC2939m, hVar, fVar, h0Var, abstractC2946u);
        this.f35984A = sVar;
        this.f35985B = dVar;
        this.f35986C = hVar2;
        this.f35987D = iVar;
        this.f35988E = interfaceC2455s;
    }

    @Override // p098gc.InterfaceC2456t
    public h K() {
        return this.f35986C;
    }

    @Override // p251rb.l0
    public AbstractC2530d0 M() {
        AbstractC2530d0 abstractC2530d0 = this.f35990G;
        if (abstractC2530d0 != null) {
            return abstractC2530d0;
        }
        p026bb.n.t("expandedType");
        return null;
    }

    @Override // p098gc.InterfaceC2456t
    public d N() {
        return this.f35985B;
    }

    @Override // p098gc.InterfaceC2456t
    public InterfaceC2455s P() {
        return this.f35988E;
    }

    @Override // p293ub.AbstractC3016g
    protected List Y0() {
        List list = this.f35991H;
        if (list != null) {
            return list;
        }
        p026bb.n.t("typeConstructorParameters");
        return null;
    }

    @Override // p098gc.InterfaceC2456t
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public s k0() {
        return this.f35984A;
    }

    public i c1() {
        return this.f35987D;
    }

    public final void d1(List list, AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1) {
        p026bb.n.g(list, "declaredTypeParameters");
        p026bb.n.g(abstractC2530d0, "underlyingType");
        p026bb.n.g(abstractC2530d1, "expandedType");
        Z0(list);
        this.f35989F = abstractC2530d0;
        this.f35990G = abstractC2530d1;
        this.f35991H = q0.g(this);
        this.f35992I = T0();
    }

    @Override // p251rb.j0
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public l0 c(G0 g10) {
        p026bb.n.g(g10, "substitutor");
        if (g10.k()) {
            return this;
        }
        n nVarR = R();
        InterfaceC2939m interfaceC2939mB = b();
        p026bb.n.f(interfaceC2939mB, "getContainingDeclaration(...)");
        p265sb.h annotations = getAnnotations();
        p026bb.n.f(annotations, "<get-annotations>(...)");
        f name = getName();
        p026bb.n.f(name, "getName(...)");
        P p10 = new P(nVarR, interfaceC2939mB, annotations, name, g(), k0(), N(), K(), c1(), P());
        List listU = u();
        AbstractC2530d0 abstractC2530d0W0 = w0();
        N0 n10 = N0.INVARIANT;
        S sN = g10.n(abstractC2530d0W0, n10);
        p026bb.n.f(sN, "safeSubstitute(...)");
        AbstractC2530d0 abstractC2530d0A = F0.a(sN);
        S sN2 = g10.n(M(), n10);
        p026bb.n.f(sN2, "safeSubstitute(...)");
        p10.d1(listU, abstractC2530d0A, F0.a(sN2));
        return p10;
    }

    @Override // p251rb.InterfaceC2934h
    public AbstractC2530d0 r() {
        AbstractC2530d0 abstractC2530d0 = this.f35992I;
        if (abstractC2530d0 != null) {
            return abstractC2530d0;
        }
        p026bb.n.t("defaultTypeImpl");
        return null;
    }

    @Override // p251rb.l0
    public AbstractC2530d0 w0() {
        AbstractC2530d0 abstractC2530d0 = this.f35989F;
        if (abstractC2530d0 != null) {
            return abstractC2530d0;
        }
        p026bb.n.t("underlyingType");
        return null;
    }

    @Override // p251rb.l0
    public InterfaceC2931e y() {
        if (W.a(M())) {
            return null;
        }
        InterfaceC2934h interfaceC2934hR = M().U0().r();
        if (interfaceC2934hR instanceof InterfaceC2931e) {
            return (InterfaceC2931e) interfaceC2934hR;
        }
        return null;
    }
}
