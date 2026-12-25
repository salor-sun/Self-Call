package Yb;

import Na.AbstractC1199u;
import Qb.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1954l;
import p026bb.D;
import p026bb.n;
import p126ic.S;
import p140jc.g;
import p140jc.h;
import p251rb.A;
import p251rb.H;
import p251rb.I;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2935i;
import p251rb.InterfaceC2939m;
import p251rb.N;
import p251rb.Y;
import p251rb.Z;
import p251rb.r0;
import p251rb.t0;
import p294uc.i;
import p294uc.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f19033a;

    /* synthetic */ class a extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f19034z = new a();

        a() {
            super(1, t0.class, "declaresDefaultValue", "declaresDefaultValue()Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Boolean c(t0 t0Var) {
            n.g(t0Var, "p0");
            return Boolean.valueOf(t0Var.F0());
        }
    }

    public static final class b extends p266sc.b.AbstractC0580b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ D f19035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f19036b;

        b(D d10, Function1 function1) {
            this.f19035a = d10;
            this.f19036b = function1;
        }

        @Override // p266sc.b.AbstractC0580b, sc.b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(InterfaceC2928b interfaceC2928b) {
            n.g(interfaceC2928b, "current");
            if (this.f19035a.f27317q == null && ((Boolean) this.f19036b.c(interfaceC2928b)).booleanValue()) {
                this.f19035a.f27317q = interfaceC2928b;
            }
        }

        @Override // sc.b.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean c(InterfaceC2928b interfaceC2928b) {
            n.g(interfaceC2928b, "current");
            return this.f19035a.f27317q == null;
        }

        @Override // sc.b.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public InterfaceC2928b a() {
            return (InterfaceC2928b) this.f19035a.f27317q;
        }
    }

    static {
        f fVarL = f.l("value");
        n.f(fVarL, "identifier(...)");
        f19033a = fVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i A(boolean z10, InterfaceC2928b interfaceC2928b) {
        n.d(interfaceC2928b);
        return z(interfaceC2928b, z10);
    }

    public static final InterfaceC2931e B(H h10, Qb.c cVar, p363zb.b bVar) {
        n.g(h10, "<this>");
        n.g(cVar, "topLevelClassFqName");
        n.g(bVar, "location");
        cVar.c();
        InterfaceC2934h interfaceC2934hF = h10.G(cVar.d()).q().f(cVar.f(), bVar);
        if (interfaceC2934hF instanceof InterfaceC2931e) {
            return (InterfaceC2931e) interfaceC2934hF;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2939m a(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "it");
        return interfaceC2939m.b();
    }

    public static final boolean f(t0 t0Var) {
        n.g(t0Var, "<this>");
        Boolean boolE = p266sc.b.e(AbstractC1199u.e(t0Var), Yb.a.f19029a, a.f19034z);
        n.f(boolE, "ifAny(...)");
        return boolE.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable g(t0 t0Var) {
        Collection collectionD = t0Var.d();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collectionD, 10));
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            arrayList.add(((t0) it.next()).a());
        }
        return arrayList;
    }

    public static final InterfaceC2928b h(InterfaceC2928b interfaceC2928b, boolean z10, Function1 function1) {
        n.g(interfaceC2928b, "<this>");
        n.g(function1, "predicate");
        return (InterfaceC2928b) p266sc.b.b(AbstractC1199u.e(interfaceC2928b), new c(z10), new b(new D(), function1));
    }

    public static /* synthetic */ InterfaceC2928b i(InterfaceC2928b interfaceC2928b, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return h(interfaceC2928b, z10, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable j(boolean z10, InterfaceC2928b interfaceC2928b) {
        Collection collectionD;
        if (z10) {
            interfaceC2928b = interfaceC2928b != null ? interfaceC2928b.a() : null;
        }
        return (interfaceC2928b == null || (collectionD = interfaceC2928b.d()) == null) ? AbstractC1199u.l() : collectionD;
    }

    public static final Qb.c k(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        Qb.d dVarP = p(interfaceC2939m);
        if (!dVarP.f()) {
            dVarP = null;
        }
        if (dVarP != null) {
            return dVarP.m();
        }
        return null;
    }

    public static final InterfaceC2931e l(p265sb.c cVar) {
        n.g(cVar, "<this>");
        InterfaceC2934h interfaceC2934hR = cVar.getType().U0().r();
        if (interfaceC2934hR instanceof InterfaceC2931e) {
            return (InterfaceC2931e) interfaceC2934hR;
        }
        return null;
    }

    public static final p209ob.i m(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        return s(interfaceC2939m).p();
    }

    public static final Qb.b n(InterfaceC2934h interfaceC2934h) {
        InterfaceC2939m interfaceC2939mB;
        Qb.b bVarN;
        if (interfaceC2934h != null && (interfaceC2939mB = interfaceC2934h.b()) != null) {
            if (interfaceC2939mB instanceof N) {
                Qb.c cVarF = ((N) interfaceC2939mB).f();
                f name = interfaceC2934h.getName();
                n.f(name, "getName(...)");
                return new Qb.b(cVarF, name);
            }
            if ((interfaceC2939mB instanceof InterfaceC2935i) && (bVarN = n((InterfaceC2934h) interfaceC2939mB)) != null) {
                f name2 = interfaceC2934h.getName();
                n.f(name2, "getName(...)");
                return bVarN.d(name2);
            }
        }
        return null;
    }

    public static final Qb.c o(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        Qb.c cVarN = Ub.i.n(interfaceC2939m);
        n.f(cVarN, "getFqNameSafe(...)");
        return cVarN;
    }

    public static final Qb.d p(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        Qb.d dVarM = Ub.i.m(interfaceC2939m);
        n.f(dVarM, "getFqName(...)");
        return dVarM;
    }

    public static final A q(InterfaceC2931e interfaceC2931e) {
        r0 r0VarZ = interfaceC2931e != null ? interfaceC2931e.Z() : null;
        if (r0VarZ instanceof A) {
            return (A) r0VarZ;
        }
        return null;
    }

    public static final g r(H h10) {
        n.g(h10, "<this>");
        android.support.v4.media.session.b.a(h10.D(h.a()));
        return g.a.f38409a;
    }

    public static final H s(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        H hG = Ub.i.g(interfaceC2939m);
        n.f(hG, "getContainingModule(...)");
        return hG;
    }

    public static final I t(InterfaceC2931e interfaceC2931e) {
        r0 r0VarZ = interfaceC2931e != null ? interfaceC2931e.Z() : null;
        if (r0VarZ instanceof I) {
            return (I) r0VarZ;
        }
        return null;
    }

    public static final i u(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        return l.w(v(interfaceC2939m), 1);
    }

    public static final i v(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        return l.o(interfaceC2939m, Yb.b.f19030q);
    }

    public static final InterfaceC2928b w(InterfaceC2928b interfaceC2928b) {
        n.g(interfaceC2928b, "<this>");
        if (!(interfaceC2928b instanceof Y)) {
            return interfaceC2928b;
        }
        Z zA0 = ((Y) interfaceC2928b).a0();
        n.f(zA0, "getCorrespondingProperty(...)");
        return zA0;
    }

    public static final InterfaceC2931e x(InterfaceC2931e interfaceC2931e) {
        n.g(interfaceC2931e, "<this>");
        for (S s10 : interfaceC2931e.r().U0().m()) {
            if (!p209ob.i.c0(s10)) {
                InterfaceC2934h interfaceC2934hR = s10.U0().r();
                if (Ub.i.w(interfaceC2934hR)) {
                    n.e(interfaceC2934hR, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (InterfaceC2931e) interfaceC2934hR;
                }
            }
        }
        return null;
    }

    public static final boolean y(H h10) {
        n.g(h10, "<this>");
        android.support.v4.media.session.b.a(h10.D(h.a()));
        return false;
    }

    public static final i z(InterfaceC2928b interfaceC2928b, boolean z10) {
        n.g(interfaceC2928b, "<this>");
        if (z10) {
            interfaceC2928b = interfaceC2928b.a();
        }
        i iVarS = l.s(interfaceC2928b);
        Collection collectionD = interfaceC2928b.d();
        n.f(collectionD, "getOverriddenDescriptors(...)");
        return l.N(iVarS, l.D(AbstractC1199u.Z(collectionD), new d(z10)));
    }
}
