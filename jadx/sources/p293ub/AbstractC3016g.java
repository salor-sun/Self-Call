package p293ub;

import Na.AbstractC1199u;
import Qb.f;
import Yb.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p026bb.E;
import p026bb.x;
import p112hc.i;
import p112hc.n;
import p125ib.k;
import p126ic.AbstractC2530d0;
import p126ic.J0;
import p126ic.M0;
import p126ic.W;
import p126ic.v0;
import p140jc.g;
import p251rb.AbstractC2946u;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2941o;
import p251rb.InterfaceC2942p;
import p251rb.h0;
import p251rb.l0;
import p251rb.m0;
import p265sb.h;

/* JADX INFO: renamed from: ub.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3016g extends AbstractC3023n implements l0 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final /* synthetic */ k[] f43955z = {E.j(new x(AbstractC3016g.class, "constructors", "getConstructors()Ljava/util/Collection;", 0))};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final n f43956u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AbstractC2946u f43957v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final i f43958w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f43959x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final a f43960y;

    /* JADX INFO: renamed from: ub.g$a */
    public static final class a implements v0 {
        a() {
        }

        @Override // p126ic.v0
        public List b() {
            return AbstractC3016g.this.Y0();
        }

        @Override // p126ic.v0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public l0 r() {
            return AbstractC3016g.this;
        }

        @Override // p126ic.v0
        public Collection m() {
            Collection collectionM = r().w0().U0().m();
            p026bb.n.f(collectionM, "getSupertypes(...)");
            return collectionM;
        }

        @Override // p126ic.v0
        public p209ob.i p() {
            return e.m(r());
        }

        @Override // p126ic.v0
        public v0 q(g gVar) {
            p026bb.n.g(gVar, "kotlinTypeRefiner");
            return this;
        }

        @Override // p126ic.v0
        public boolean s() {
            return true;
        }

        public String toString() {
            return "[typealias " + r().getName().f() + ']';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3016g(n nVar, InterfaceC2939m interfaceC2939m, h hVar, f fVar, h0 h0Var, AbstractC2946u abstractC2946u) {
        super(interfaceC2939m, hVar, fVar, h0Var);
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(interfaceC2939m, "containingDeclaration");
        p026bb.n.g(hVar, "annotations");
        p026bb.n.g(fVar, "name");
        p026bb.n.g(h0Var, "sourceElement");
        p026bb.n.g(abstractC2946u, "visibilityImpl");
        this.f43956u = nVar;
        this.f43957v = abstractC2946u;
        this.f43958w = nVar.c(new C3013d(this));
        this.f43960y = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2530d0 U0(AbstractC3016g abstractC3016g, g gVar) {
        InterfaceC2934h interfaceC2934hF = gVar.f(abstractC3016g);
        if (interfaceC2934hF != null) {
            return interfaceC2934hF.r();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection V0(AbstractC3016g abstractC3016g) {
        return abstractC3016g.X0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public static final Boolean a1(AbstractC3016g abstractC3016g, M0 m10) {
        boolean z10;
        p026bb.n.d(m10);
        if (W.a(m10)) {
            z10 = false;
        } else {
            InterfaceC2934h interfaceC2934hR = m10.U0().r();
            if (!(interfaceC2934hR instanceof m0) || p026bb.n.c(((m0) interfaceC2934hR).b(), abstractC3016g)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }

    @Override // p251rb.InterfaceC2935i
    public boolean F() {
        return J0.c(w0(), new C3014e(this));
    }

    protected final n R() {
        return this.f43956u;
    }

    protected final AbstractC2530d0 T0() {
        p027bc.k kVarB0;
        InterfaceC2931e interfaceC2931eY = y();
        if (interfaceC2931eY == null || (kVarB0 = interfaceC2931eY.b0()) == null) {
            kVarB0 = bc.k.b.f27407b;
        }
        AbstractC2530d0 abstractC2530d0V = J0.v(this, kVarB0, new C3015f(this));
        p026bb.n.f(abstractC2530d0V, "makeUnsubstitutedType(...)");
        return abstractC2530d0V;
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        p026bb.n.g(interfaceC2941o, "visitor");
        return interfaceC2941o.e(this, obj);
    }

    @Override // p293ub.AbstractC3023n, p293ub.AbstractC3022m, p251rb.InterfaceC2939m
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public l0 a() {
        InterfaceC2942p interfaceC2942pA = super.a();
        p026bb.n.e(interfaceC2942pA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (l0) interfaceC2942pA;
    }

    public final Collection X0() {
        InterfaceC2931e interfaceC2931eY = y();
        if (interfaceC2931eY == null) {
            return AbstractC1199u.l();
        }
        Collection<InterfaceC2930d> collectionI = interfaceC2931eY.i();
        p026bb.n.f(collectionI, "getConstructors(...)");
        ArrayList arrayList = new ArrayList();
        for (InterfaceC2930d interfaceC2930d : collectionI) {
            T.a aVar = T.f43922Y;
            n nVar = this.f43956u;
            p026bb.n.d(interfaceC2930d);
            Q qB = aVar.b(nVar, this, interfaceC2930d);
            if (qB != null) {
                arrayList.add(qB);
            }
        }
        return arrayList;
    }

    protected abstract List Y0();

    public final void Z0(List list) {
        p026bb.n.g(list, "declaredTypeParameters");
        this.f43959x = list;
    }

    @Override // p251rb.D
    public boolean c0() {
        return false;
    }

    @Override // p251rb.D, p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        return this.f43957v;
    }

    @Override // p251rb.InterfaceC2934h
    public v0 n() {
        return this.f43960y;
    }

    @Override // p251rb.D
    public boolean o0() {
        return false;
    }

    @Override // p293ub.AbstractC3022m
    public String toString() {
        return "typealias " + getName().f();
    }

    @Override // p251rb.InterfaceC2935i
    public List u() {
        List list = this.f43959x;
        if (list != null) {
            return list;
        }
        p026bb.n.t("declaredTypeParametersImpl");
        return null;
    }

    @Override // p251rb.D
    public boolean v() {
        return false;
    }
}
