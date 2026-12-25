package p293ub;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;
import p026bb.x;
import p041cc.f;
import p041cc.g;
import p112hc.j;
import p112hc.n;
import p125ib.k;
import p126ic.AbstractC2530d0;
import p126ic.AbstractC2538h0;
import p126ic.G0;
import p126ic.L;
import p126ic.N0;
import p126ic.S;
import p251rb.AbstractC2946u;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.c0;
import p251rb.h0;
import p251rb.l0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public final class T extends AbstractC3027s implements Q {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final n f43924U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final l0 f43925V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final j f43926W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private InterfaceC2930d f43927X;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    static final /* synthetic */ k[] f43923Z = {E.j(new x(T.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0))};

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final a f43922Y = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final G0 c(l0 l0Var) {
            if (l0Var.y() == null) {
                return null;
            }
            return G0.f(l0Var.M());
        }

        public final Q b(n nVar, l0 l0Var, InterfaceC2930d interfaceC2930d) {
            InterfaceC2930d interfaceC2930dC;
            List listL;
            p026bb.n.g(nVar, "storageManager");
            p026bb.n.g(l0Var, "typeAliasDescriptor");
            p026bb.n.g(interfaceC2930d, "constructor");
            G0 g0C = c(l0Var);
            if (g0C == null || (interfaceC2930dC = interfaceC2930d.c(g0C)) == null) {
                return null;
            }
            h annotations = interfaceC2930d.getAnnotations();
            InterfaceC2928b.a aVarL = interfaceC2930d.l();
            p026bb.n.f(aVarL, "getKind(...)");
            h0 h0VarM = l0Var.m();
            p026bb.n.f(h0VarM, "getSource(...)");
            T t10 = new T(nVar, l0Var, interfaceC2930dC, null, annotations, aVarL, h0VarM, null);
            List listV0 = AbstractC3027s.V0(t10, interfaceC2930d.k(), g0C);
            if (listV0 == null) {
                return null;
            }
            AbstractC2530d0 abstractC2530d0C = L.c(interfaceC2930dC.e().X0());
            AbstractC2530d0 abstractC2530d0R = l0Var.r();
            p026bb.n.f(abstractC2530d0R, "getDefaultType(...)");
            AbstractC2530d0 abstractC2530d0J = AbstractC2538h0.j(abstractC2530d0C, abstractC2530d0R);
            c0 c0VarQ = interfaceC2930d.Q();
            c0 c0VarI = c0VarQ != null ? Ub.h.i(t10, g0C.n(c0VarQ.getType(), N0.INVARIANT), h.f43060m.b()) : null;
            InterfaceC2931e interfaceC2931eY = l0Var.y();
            if (interfaceC2931eY != null) {
                List listB0 = interfaceC2930d.B0();
                p026bb.n.f(listB0, "getContextReceiverParameters(...)");
                listL = new ArrayList(AbstractC1199u.w(listB0, 10));
                int i10 = 0;
                for (Object obj : listB0) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        AbstractC1199u.v();
                    }
                    c0 c0Var = (c0) obj;
                    S sN = g0C.n(c0Var.getType(), N0.INVARIANT);
                    g value = c0Var.getValue();
                    p026bb.n.e(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                    listL.add(Ub.h.c(interfaceC2931eY, sN, ((f) value).a(), h.f43060m.b(), i10));
                    i10 = i11;
                }
            } else {
                listL = AbstractC1199u.l();
            }
            t10.Y0(c0VarI, null, listL, l0Var.u(), listV0, abstractC2530d0J, p251rb.E.FINAL, l0Var.g());
            return t10;
        }

        private a() {
        }
    }

    public /* synthetic */ T(n nVar, l0 l0Var, InterfaceC2930d interfaceC2930d, Q q10, h hVar, InterfaceC2928b.a aVar, h0 h0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, l0Var, interfaceC2930d, q10, hVar, aVar, h0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final T y1(T t10, InterfaceC2930d interfaceC2930d) {
        n nVar = t10.f43924U;
        l0 l0VarW1 = t10.w1();
        h annotations = interfaceC2930d.getAnnotations();
        InterfaceC2928b.a aVarL = interfaceC2930d.l();
        p026bb.n.f(aVarL, "getKind(...)");
        h0 h0VarM = t10.w1().m();
        p026bb.n.f(h0VarM, "getSource(...)");
        T t11 = new T(nVar, l0VarW1, interfaceC2930d, t10, annotations, aVarL, h0VarM);
        G0 g0C = f43922Y.c(t10.w1());
        if (g0C == null) {
            return null;
        }
        c0 c0VarQ = interfaceC2930d.Q();
        c0 c0VarC = c0VarQ != null ? c0VarQ.c(g0C) : null;
        List listB0 = interfaceC2930d.B0();
        p026bb.n.f(listB0, "getContextReceiverParameters(...)");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(((c0) it.next()).c(g0C));
        }
        t11.Y0(null, c0VarC, arrayList, t10.w1().u(), t10.k(), t10.e(), p251rb.E.FINAL, t10.w1().g());
        return t11;
    }

    @Override // p293ub.Q
    public InterfaceC2930d X() {
        return this.f43927X;
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2927a
    public S e() {
        S sE = super.e();
        p026bb.n.d(sE);
        return sE;
    }

    @Override // p251rb.InterfaceC2938l
    public boolean h0() {
        return X().h0();
    }

    @Override // p251rb.InterfaceC2938l
    public InterfaceC2931e i0() {
        InterfaceC2931e interfaceC2931eI0 = X().i0();
        p026bb.n.f(interfaceC2931eI0, "getConstructedClass(...)");
        return interfaceC2931eI0;
    }

    @Override // p251rb.InterfaceC2928b
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public Q O(InterfaceC2939m interfaceC2939m, p251rb.E e10, AbstractC2946u abstractC2946u, InterfaceC2928b.a aVar, boolean z10) {
        p026bb.n.g(interfaceC2939m, "newOwner");
        p026bb.n.g(e10, "modality");
        p026bb.n.g(abstractC2946u, "visibility");
        p026bb.n.g(aVar, "kind");
        InterfaceC2951z interfaceC2951zBuild = A().j(interfaceC2939m).d(e10).s(abstractC2946u).h(aVar).m(z10).build();
        p026bb.n.e(interfaceC2951zBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (Q) interfaceC2951zBuild;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p293ub.AbstractC3027s
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public T S0(InterfaceC2939m interfaceC2939m, InterfaceC2951z interfaceC2951z, InterfaceC2928b.a aVar, Qb.f fVar, h hVar, h0 h0Var) {
        p026bb.n.g(interfaceC2939m, "newOwner");
        p026bb.n.g(aVar, "kind");
        p026bb.n.g(hVar, "annotations");
        p026bb.n.g(h0Var, "source");
        InterfaceC2928b.a aVar2 = InterfaceC2928b.a.DECLARATION;
        if (aVar != aVar2) {
            InterfaceC2928b.a aVar3 = InterfaceC2928b.a.SYNTHESIZED;
        }
        return new T(this.f43924U, w1(), X(), this, hVar, aVar2, h0Var);
    }

    @Override // p293ub.AbstractC3023n, p251rb.InterfaceC2939m
    /* JADX INFO: renamed from: u1, reason: merged with bridge method [inline-methods] */
    public l0 b() {
        return w1();
    }

    @Override // p293ub.AbstractC3027s, p293ub.AbstractC3023n, p293ub.AbstractC3022m, p251rb.InterfaceC2939m
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public Q a() {
        InterfaceC2951z interfaceC2951zA = super.a();
        p026bb.n.e(interfaceC2951zA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (Q) interfaceC2951zA;
    }

    public l0 w1() {
        return this.f43925V;
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2951z, p251rb.j0
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    public Q c(G0 g10) {
        p026bb.n.g(g10, "substitutor");
        InterfaceC2951z interfaceC2951zC = super.c(g10);
        p026bb.n.e(interfaceC2951zC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        T t10 = (T) interfaceC2951zC;
        G0 g0F = G0.f(t10.e());
        p026bb.n.f(g0F, "create(...)");
        InterfaceC2930d interfaceC2930dC = X().a().c(g0F);
        if (interfaceC2930dC == null) {
            return null;
        }
        t10.f43927X = interfaceC2930dC;
        return t10;
    }

    private T(n nVar, l0 l0Var, InterfaceC2930d interfaceC2930d, Q q10, h hVar, InterfaceC2928b.a aVar, h0 h0Var) {
        super(l0Var, q10, hVar, Qb.h.f13852j, aVar, h0Var);
        this.f43924U = nVar;
        this.f43925V = l0Var;
        c1(w1().c0());
        this.f43926W = nVar.h(new S(this, interfaceC2930d));
        this.f43927X = interfaceC2930d;
    }
}
