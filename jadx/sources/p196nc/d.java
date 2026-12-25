package p196nc;

import Na.AbstractC1199u;
import Na.K;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.C2544k0;
import p126ic.C2561y;
import p126ic.D0;
import p126ic.F0;
import p126ic.I;
import p126ic.J0;
import p126ic.L0;
import p126ic.M0;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.s0;
import p126ic.v0;
import p140jc.e;
import p209ob.i;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2935i;
import p251rb.l0;
import p251rb.m0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final S A(S s10) {
        n.g(s10, "<this>");
        S sN = J0.n(s10);
        n.f(sN, "makeNotNullable(...)");
        return sN;
    }

    public static final S B(S s10) {
        n.g(s10, "<this>");
        S sO = J0.o(s10);
        n.f(sO, "makeNullable(...)");
        return sO;
    }

    public static final S C(S s10, h hVar) {
        n.g(s10, "<this>");
        n.g(hVar, "newAnnotations");
        return (s10.getAnnotations().isEmpty() && hVar.isEmpty()) ? s10 : s10.X0().a1(s0.a(s10.T0(), hVar));
    }

    public static final S D(S s10) {
        M0 m0F;
        n.g(s10, "<this>");
        M0 m0X0 = s10.X0();
        if (m0X0 instanceof I) {
            I i10 = (I) m0X0;
            AbstractC2530d0 abstractC2530d0C1 = i10.c1();
            if (!abstractC2530d0C1.U0().b().isEmpty() && abstractC2530d0C1.U0().r() != null) {
                List listB = abstractC2530d0C1.U0().b();
                n.f(listB, "getParameters(...)");
                ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB, 10));
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C2544k0((m0) it.next()));
                }
                abstractC2530d0C1 = F0.f(abstractC2530d0C1, arrayList, null, 2, null);
            }
            AbstractC2530d0 abstractC2530d0D1 = i10.d1();
            if (!abstractC2530d0D1.U0().b().isEmpty() && abstractC2530d0D1.U0().r() != null) {
                List listB2 = abstractC2530d0D1.U0().b();
                n.f(listB2, "getParameters(...)");
                ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(listB2, 10));
                Iterator it2 = listB2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new C2544k0((m0) it2.next()));
                }
                abstractC2530d0D1 = F0.f(abstractC2530d0D1, arrayList2, null, 2, null);
            }
            m0F = V.e(abstractC2530d0C1, abstractC2530d0D1);
        } else {
            if (!(m0X0 instanceof AbstractC2530d0)) {
                throw new Ma.n();
            }
            AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) m0X0;
            boolean zIsEmpty = abstractC2530d0.U0().b().isEmpty();
            m0F = abstractC2530d0;
            if (!zIsEmpty) {
                InterfaceC2934h interfaceC2934hR = abstractC2530d0.U0().r();
                m0F = abstractC2530d0;
                if (interfaceC2934hR != null) {
                    List listB3 = abstractC2530d0.U0().b();
                    n.f(listB3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(listB3, 10));
                    Iterator it3 = listB3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new C2544k0((m0) it3.next()));
                    }
                    m0F = F0.f(abstractC2530d0, arrayList3, null, 2, null);
                }
            }
        }
        return L0.b(m0F, m0X0);
    }

    public static final boolean E(S s10) {
        n.g(s10, "<this>");
        return e(s10, c.f39919q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(M0 m10) {
        n.g(m10, "it");
        InterfaceC2934h interfaceC2934hR = m10.U0().r();
        if (interfaceC2934hR != null) {
            return (interfaceC2934hR instanceof l0) || (interfaceC2934hR instanceof m0);
        }
        return false;
    }

    public static final B0 d(S s10) {
        n.g(s10, "<this>");
        return new D0(s10);
    }

    public static final boolean e(S s10, Function1 function1) {
        n.g(s10, "<this>");
        n.g(function1, "predicate");
        return J0.c(s10, function1);
    }

    private static final boolean f(S s10, v0 v0Var, Set set) {
        boolean zF;
        if (n.c(s10.U0(), v0Var)) {
            return true;
        }
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        InterfaceC2935i interfaceC2935i = interfaceC2934hR instanceof InterfaceC2935i ? (InterfaceC2935i) interfaceC2934hR : null;
        List listU = interfaceC2935i != null ? interfaceC2935i.u() : null;
        Iterable<K> iterableA1 = AbstractC1199u.a1(s10.S0());
        if ((iterableA1 instanceof Collection) && ((Collection) iterableA1).isEmpty()) {
            return false;
        }
        for (K k10 : iterableA1) {
            int iA = k10.a();
            B0 b10 = (B0) k10.b();
            m0 m0Var = listU != null ? (m0) AbstractC1199u.m0(listU, iA) : null;
            if ((m0Var == null || set == null || !set.contains(m0Var)) && !b10.a()) {
                S type = b10.getType();
                n.f(type, "getType(...)");
                zF = f(type, v0Var, set);
            } else {
                zF = false;
            }
            if (zF) {
                return true;
            }
        }
        return false;
    }

    public static final boolean g(S s10) {
        n.g(s10, "<this>");
        return e(s10, b.f39918q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(M0 m10) {
        n.g(m10, "it");
        InterfaceC2934h interfaceC2934hR = m10.U0().r();
        if (interfaceC2934hR != null) {
            return x(interfaceC2934hR);
        }
        return false;
    }

    public static final boolean i(S s10) {
        n.g(s10, "<this>");
        return J0.c(s10, a.f39917q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean j(M0 m10) {
        return Boolean.valueOf(J0.m(m10));
    }

    public static final B0 k(S s10, N0 n10, m0 m0Var) {
        n.g(s10, "type");
        n.g(n10, "projectionKind");
        if ((m0Var != null ? m0Var.o() : null) == n10) {
            n10 = N0.INVARIANT;
        }
        return new D0(n10, s10);
    }

    public static final Set l(S s10, Set set) {
        n.g(s10, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m(s10, s10, linkedHashSet, set);
        return linkedHashSet;
    }

    private static final void m(S s10, S s11, Set set, Set set2) {
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        if (interfaceC2934hR instanceof m0) {
            if (!n.c(s10.U0(), s11.U0())) {
                set.add(interfaceC2934hR);
                return;
            }
            for (S s12 : ((m0) interfaceC2934hR).getUpperBounds()) {
                n.d(s12);
                m(s12, s11, set, set2);
            }
            return;
        }
        InterfaceC2934h interfaceC2934hR2 = s10.U0().r();
        InterfaceC2935i interfaceC2935i = interfaceC2934hR2 instanceof InterfaceC2935i ? (InterfaceC2935i) interfaceC2934hR2 : null;
        List listU = interfaceC2935i != null ? interfaceC2935i.u() : null;
        int i10 = 0;
        for (B0 b10 : s10.S0()) {
            int i11 = i10 + 1;
            m0 m0Var = listU != null ? (m0) AbstractC1199u.m0(listU, i10) : null;
            if ((m0Var == null || set2 == null || !set2.contains(m0Var)) && !b10.a() && !AbstractC1199u.b0(set, b10.getType().U0().r()) && !n.c(b10.getType().U0(), s11.U0())) {
                S type = b10.getType();
                n.f(type, "getType(...)");
                m(type, s11, set, set2);
            }
            i10 = i11;
        }
    }

    public static final i n(S s10) {
        n.g(s10, "<this>");
        i iVarP = s10.U0().p();
        n.f(iVarP, "getBuiltIns(...)");
        return iVarP;
    }

    public static final S o(m0 m0Var) {
        Object obj;
        n.g(m0Var, "<this>");
        List upperBounds = m0Var.getUpperBounds();
        n.f(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List upperBounds2 = m0Var.getUpperBounds();
        n.f(upperBounds2, "getUpperBounds(...)");
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC2934h interfaceC2934hR = ((S) next).U0().r();
            InterfaceC2931e interfaceC2931e = interfaceC2934hR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hR : null;
            if (interfaceC2931e != null && interfaceC2931e.l() != EnumC2932f.INTERFACE && interfaceC2931e.l() != EnumC2932f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        S s10 = (S) obj;
        if (s10 != null) {
            return s10;
        }
        List upperBounds3 = m0Var.getUpperBounds();
        n.f(upperBounds3, "getUpperBounds(...)");
        Object objJ0 = AbstractC1199u.j0(upperBounds3);
        n.f(objJ0, "first(...)");
        return (S) objJ0;
    }

    public static final boolean p(m0 m0Var) {
        n.g(m0Var, "typeParameter");
        return r(m0Var, null, null, 6, null);
    }

    public static final boolean q(m0 m0Var, v0 v0Var, Set set) {
        n.g(m0Var, "typeParameter");
        List<S> upperBounds = m0Var.getUpperBounds();
        n.f(upperBounds, "getUpperBounds(...)");
        if (upperBounds != null && upperBounds.isEmpty()) {
            return false;
        }
        for (S s10 : upperBounds) {
            n.d(s10);
            if (f(s10, m0Var.r().U0(), set) && (v0Var == null || n.c(s10.U0(), v0Var))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean r(m0 m0Var, v0 v0Var, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            v0Var = null;
        }
        if ((i10 & 4) != 0) {
            set = null;
        }
        return q(m0Var, v0Var, set);
    }

    public static final boolean s(S s10) {
        n.g(s10, "<this>");
        return i.g0(s10);
    }

    public static final boolean t(S s10) {
        n.g(s10, "<this>");
        return i.o0(s10);
    }

    public static final boolean u(S s10) {
        n.g(s10, "<this>");
        if (!(s10 instanceof C2561y)) {
            return false;
        }
        ((C2561y) s10).g1();
        return false;
    }

    public static final boolean v(S s10) {
        n.g(s10, "<this>");
        if (!(s10 instanceof C2561y)) {
            return false;
        }
        ((C2561y) s10).g1();
        return false;
    }

    public static final boolean w(S s10, S s11) {
        n.g(s10, "<this>");
        n.g(s11, "superType");
        return e.f38407a.c(s10, s11);
    }

    public static final boolean x(InterfaceC2934h interfaceC2934h) {
        n.g(interfaceC2934h, "<this>");
        return (interfaceC2934h instanceof m0) && (((m0) interfaceC2934h).b() instanceof l0);
    }

    public static final boolean y(S s10) {
        n.g(s10, "<this>");
        return J0.m(s10);
    }

    public static final boolean z(S s10) {
        n.g(s10, "type");
        return (s10 instanceof p154kc.i) && ((p154kc.i) s10).e1().g();
    }
}
