package Tb;

import Na.AbstractC1199u;
import Wb.C1561a;
import Wb.C1562b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import p126ic.AbstractC2530d0;
import p126ic.AbstractC2538h0;
import p126ic.B0;
import p126ic.C2523a;
import p126ic.C2561y;
import p126ic.I;
import p126ic.J0;
import p126ic.M0;
import p126ic.N0;
import p126ic.O0;
import p126ic.Q;
import p126ic.S;
import p126ic.W;
import p126ic.v0;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.EnumC2932f;
import p251rb.H;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2935i;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2941o;
import p251rb.InterfaceC2942p;
import p251rb.InterfaceC2948w;
import p251rb.InterfaceC2951z;
import p251rb.M;
import p251rb.N;
import p251rb.V;
import p251rb.X;
import p251rb.Y;
import p251rb.Z;
import p251rb.a0;
import p251rb.b0;
import p251rb.c0;
import p251rb.l0;
import p251rb.m0;
import p251rb.q0;
import p251rb.t0;
import p251rb.u0;
import p308vc.AbstractC3083a;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends n implements w {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z f16899m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Lazy f16900n;

    private final class a implements InterfaceC2941o {

        /* JADX INFO: renamed from: Tb.u$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0245a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f16902a;

            static {
                int[] iArr = new int[E.values().length];
                try {
                    iArr[E.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[E.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[E.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f16902a = iArr;
            }
        }

        public a() {
        }

        private final void t(Y y10, StringBuilder sb2, String str) throws IOException {
            int i10 = C0245a.f16902a[u.this.P0().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    p(y10, sb2);
                    return;
                } else {
                    if (i10 != 3) {
                        throw new Ma.n();
                    }
                    return;
                }
            }
            u.this.w1(y10, sb2);
            sb2.append(str + " for ");
            u uVar = u.this;
            Z zA0 = y10.a0();
            p026bb.n.f(zA0, "getCorrespondingProperty(...)");
            uVar.h2(zA0, sb2);
        }

        public void A(t0 t0Var, StringBuilder sb2) {
            p026bb.n.g(t0Var, "descriptor");
            p026bb.n.g(sb2, "builder");
            u.this.B2(t0Var, true, sb2, true);
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object a(H h10, Object obj) {
            q(h10, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object b(a0 a0Var, Object obj) throws IOException {
            v(a0Var, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object c(V v10, Object obj) {
            s(v10, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object d(N n10, Object obj) {
            r(n10, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object e(l0 l0Var, Object obj) {
            y(l0Var, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object f(Z z10, Object obj) throws IOException {
            u(z10, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object g(c0 c0Var, Object obj) {
            x(c0Var, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object h(InterfaceC2931e interfaceC2931e, Object obj) throws IOException {
            n(interfaceC2931e, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object i(InterfaceC2951z interfaceC2951z, Object obj) throws IOException {
            p(interfaceC2951z, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object j(m0 m0Var, Object obj) {
            z(m0Var, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object k(InterfaceC2938l interfaceC2938l, Object obj) throws IOException {
            o(interfaceC2938l, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object l(b0 b0Var, Object obj) throws IOException {
            w(b0Var, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        @Override // p251rb.InterfaceC2941o
        public /* bridge */ /* synthetic */ Object m(t0 t0Var, Object obj) {
            A(t0Var, (StringBuilder) obj);
            return Ma.D.f10906a;
        }

        public void n(InterfaceC2931e interfaceC2931e, StringBuilder sb2) throws IOException {
            p026bb.n.g(interfaceC2931e, "descriptor");
            p026bb.n.g(sb2, "builder");
            u.this.C1(interfaceC2931e, sb2);
        }

        public void o(InterfaceC2938l interfaceC2938l, StringBuilder sb2) throws IOException {
            p026bb.n.g(interfaceC2938l, "constructorDescriptor");
            p026bb.n.g(sb2, "builder");
            u.this.H1(interfaceC2938l, sb2);
        }

        public void p(InterfaceC2951z interfaceC2951z, StringBuilder sb2) throws IOException {
            p026bb.n.g(interfaceC2951z, "descriptor");
            p026bb.n.g(sb2, "builder");
            u.this.P1(interfaceC2951z, sb2);
        }

        public void q(H h10, StringBuilder sb2) {
            p026bb.n.g(h10, "descriptor");
            p026bb.n.g(sb2, "builder");
            u.this.Z1(h10, sb2, true);
        }

        public void r(N n10, StringBuilder sb2) {
            p026bb.n.g(n10, "descriptor");
            p026bb.n.g(sb2, "builder");
            u.this.d2(n10, sb2);
        }

        public void s(V v10, StringBuilder sb2) {
            p026bb.n.g(v10, "descriptor");
            p026bb.n.g(sb2, "builder");
            u.this.f2(v10, sb2);
        }

        public void u(Z z10, StringBuilder sb2) throws IOException {
            p026bb.n.g(z10, "descriptor");
            p026bb.n.g(sb2, "builder");
            u.this.h2(z10, sb2);
        }

        public void v(a0 a0Var, StringBuilder sb2) throws IOException {
            p026bb.n.g(a0Var, "descriptor");
            p026bb.n.g(sb2, "builder");
            t(a0Var, sb2, "getter");
        }

        public void w(b0 b0Var, StringBuilder sb2) throws IOException {
            p026bb.n.g(b0Var, "descriptor");
            p026bb.n.g(sb2, "builder");
            t(b0Var, sb2, "setter");
        }

        public void x(c0 c0Var, StringBuilder sb2) {
            p026bb.n.g(c0Var, "descriptor");
            p026bb.n.g(sb2, "builder");
            sb2.append(c0Var.getName());
        }

        public void y(l0 l0Var, StringBuilder sb2) {
            p026bb.n.g(l0Var, "descriptor");
            p026bb.n.g(sb2, "builder");
            u.this.q2(l0Var, sb2);
        }

        public void z(m0 m0Var, StringBuilder sb2) {
            p026bb.n.g(m0Var, "descriptor");
            p026bb.n.g(sb2, "builder");
            u.this.w2(m0Var, sb2, true);
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f16904b;

        static {
            int[] iArr = new int[F.values().length];
            try {
                iArr[F.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[F.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16903a = iArr;
            int[] iArr2 = new int[D.values().length];
            try {
                iArr2[D.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[D.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[D.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f16904b = iArr2;
        }
    }

    public u(z zVar) {
        p026bb.n.g(zVar, "options");
        this.f16899m = zVar;
        zVar.p0();
        this.f16900n = Ma.j.b(new o(this));
    }

    static /* synthetic */ void A1(u uVar, StringBuilder sb2, p265sb.a aVar, p265sb.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            eVar = null;
        }
        uVar.z1(sb2, aVar, eVar);
    }

    static /* synthetic */ void A2(u uVar, u0 u0Var, StringBuilder sb2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        uVar.z2(u0Var, sb2, z10);
    }

    private final void B1(InterfaceC2935i interfaceC2935i, StringBuilder sb2) {
        List listU = interfaceC2935i.u();
        p026bb.n.f(listU, "getDeclaredTypeParameters(...)");
        List listB = interfaceC2935i.n().b();
        p026bb.n.f(listB, "getParameters(...)");
        if (j1() && interfaceC2935i.F() && listB.size() > listU.size()) {
            sb2.append(" /*captured type parameters: ");
            x2(sb2, listB.subList(listU.size(), listB.size()));
            sb2.append("*/");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    public final void B2(t0 t0Var, boolean z10, StringBuilder sb2, boolean z11) {
        boolean z12;
        if (z11) {
            sb2.append(S1("value-parameter"));
            sb2.append(" ");
        }
        if (j1()) {
            sb2.append("/*");
            sb2.append(t0Var.getIndex());
            sb2.append("*/ ");
        }
        A1(this, sb2, t0Var, null, 2, null);
        Y1(sb2, t0Var.u0(), "crossinline");
        Y1(sb2, t0Var.t0(), "noinline");
        boolean z13 = false;
        if (Y0()) {
            InterfaceC2927a interfaceC2927aB = t0Var.b();
            InterfaceC2930d interfaceC2930d = interfaceC2927aB instanceof InterfaceC2930d ? (InterfaceC2930d) interfaceC2927aB : null;
            if (interfaceC2930d == null || !interfaceC2930d.h0()) {
                z12 = false;
            } else {
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12) {
            Y1(sb2, t0(), "actual");
        }
        D2(t0Var, z10, sb2, z11, z12);
        if (z0() != null) {
            if (g() ? t0Var.F0() : Yb.e.f(t0Var)) {
                z13 = true;
            }
        }
        if (z13) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(" = ");
            Function1 function1Z0 = z0();
            p026bb.n.d(function1Z0);
            sb3.append((String) function1Z0.c(t0Var));
            sb2.append(sb3.toString());
        }
    }

    private final u C0() {
        return (u) this.f16900n.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C1(InterfaceC2931e interfaceC2931e, StringBuilder sb2) throws IOException {
        InterfaceC2930d interfaceC2930dJ;
        boolean z10 = interfaceC2931e.l() == EnumC2932f.ENUM_ENTRY;
        if (!d1()) {
            List listD0 = interfaceC2931e.d0();
            p026bb.n.f(listD0, "getContextReceivers(...)");
            J1(listD0, sb2);
            A1(this, sb2, interfaceC2931e, null, 2, null);
            if (!z10) {
                AbstractC2946u abstractC2946uG = interfaceC2931e.g();
                p026bb.n.f(abstractC2946uG, "getVisibility(...)");
                E2(abstractC2946uG, sb2);
            }
            if ((interfaceC2931e.l() != EnumC2932f.INTERFACE || interfaceC2931e.w() != p251rb.E.ABSTRACT) && (!interfaceC2931e.l().f() || interfaceC2931e.w() != p251rb.E.FINAL)) {
                p251rb.E eW = interfaceC2931e.w();
                p026bb.n.f(eW, "getModality(...)");
                W1(eW, sb2, r1(interfaceC2931e));
            }
            U1(interfaceC2931e, sb2);
            Y1(sb2, I0().contains(v.INNER) && interfaceC2931e.F(), "inner");
            Y1(sb2, I0().contains(v.DATA) && interfaceC2931e.P0(), "data");
            Y1(sb2, I0().contains(v.INLINE) && interfaceC2931e.z(), "inline");
            Y1(sb2, I0().contains(v.VALUE) && interfaceC2931e.x(), "value");
            Y1(sb2, I0().contains(v.FUN) && interfaceC2931e.j0(), "fun");
            D1(interfaceC2931e, sb2);
        }
        if (Ub.i.x(interfaceC2931e)) {
            F1(interfaceC2931e, sb2);
        } else {
            if (!d1()) {
                m2(sb2);
            }
            Z1(interfaceC2931e, sb2, true);
        }
        if (z10) {
            return;
        }
        List listU = interfaceC2931e.u();
        p026bb.n.f(listU, "getDeclaredTypeParameters(...)");
        y2(listU, sb2, false);
        B1(interfaceC2931e, sb2);
        if (!interfaceC2931e.l().f() && x0() && (interfaceC2930dJ = interfaceC2931e.J()) != null) {
            sb2.append(" ");
            A1(this, sb2, interfaceC2930dJ, null, 2, null);
            AbstractC2946u abstractC2946uG2 = interfaceC2930dJ.g();
            p026bb.n.f(abstractC2946uG2, "getVisibility(...)");
            E2(abstractC2946uG2, sb2);
            sb2.append(S1("constructor"));
            List listK = interfaceC2930dJ.k();
            p026bb.n.f(listK, "getValueParameters(...)");
            C2(listK, interfaceC2930dJ.l0(), sb2);
        }
        n2(interfaceC2931e, sb2);
        F2(listU, sb2);
    }

    private final void C2(Collection collection, boolean z10, StringBuilder sb2) {
        boolean zH2 = H2(z10);
        int size = collection.size();
        i1().b(size, sb2);
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            t0 t0Var = (t0) it.next();
            i1().a(t0Var, i10, size, sb2);
            B2(t0Var, zH2, sb2, false);
            i1().c(t0Var, i10, size, sb2);
            i10++;
        }
        i1().d(size, sb2);
    }

    private final void D1(InterfaceC2931e interfaceC2931e, StringBuilder sb2) {
        sb2.append(S1(n.f16879a.a(interfaceC2931e)));
    }

    private final void D2(u0 u0Var, boolean z10, StringBuilder sb2, boolean z11, boolean z12) {
        S type = u0Var.getType();
        p026bb.n.f(type, "getType(...)");
        t0 t0Var = u0Var instanceof t0 ? (t0) u0Var : null;
        S sY0 = t0Var != null ? t0Var.y0() : null;
        S s10 = sY0 == null ? type : sY0;
        Y1(sb2, sY0 != null, "vararg");
        if (z12 || (z11 && !d1())) {
            z2(u0Var, sb2, z12);
        }
        if (z10) {
            Z1(u0Var, sb2, z11);
            sb2.append(": ");
        }
        sb2.append(S(s10));
        R1(u0Var, sb2);
        if (!j1() || sY0 == null) {
            return;
        }
        sb2.append(" /*");
        sb2.append(S(type));
        sb2.append("*/");
    }

    private final boolean E2(AbstractC2946u abstractC2946u, StringBuilder sb2) {
        if (!I0().contains(v.VISIBILITY)) {
            return false;
        }
        if (J0()) {
            abstractC2946u = abstractC2946u.f();
        }
        if (!X0() && p026bb.n.c(abstractC2946u, AbstractC2945t.f42559l)) {
            return false;
        }
        sb2.append(S1(abstractC2946u.c()));
        sb2.append(" ");
        return true;
    }

    private final void F1(InterfaceC2939m interfaceC2939m, StringBuilder sb2) {
        if (S0()) {
            if (d1()) {
                sb2.append("companion object");
            }
            m2(sb2);
            InterfaceC2939m interfaceC2939mB = interfaceC2939m.b();
            if (interfaceC2939mB != null) {
                sb2.append("of ");
                Qb.f name = interfaceC2939mB.getName();
                p026bb.n.f(name, "getName(...)");
                sb2.append(R(name, false));
            }
        }
        if (j1() || !p026bb.n.c(interfaceC2939m.getName(), Qb.h.f13846d)) {
            if (!d1()) {
                m2(sb2);
            }
            Qb.f name2 = interfaceC2939m.getName();
            p026bb.n.f(name2, "getName(...)");
            sb2.append(R(name2, true));
        }
    }

    private final void F2(List list, StringBuilder sb2) throws IOException {
        if (o1()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m0 m0Var = (m0) it.next();
            List upperBounds = m0Var.getUpperBounds();
            p026bb.n.f(upperBounds, "getUpperBounds(...)");
            for (S s10 : AbstractC1199u.d0(upperBounds, 1)) {
                StringBuilder sb3 = new StringBuilder();
                Qb.f name = m0Var.getName();
                p026bb.n.f(name, "getName(...)");
                sb3.append(R(name, false));
                sb3.append(" : ");
                p026bb.n.d(s10);
                sb3.append(S(s10));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(S1("where"));
        sb2.append(" ");
        Na.F.q0(arrayList, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
    }

    private final String G1(Wb.g gVar) {
        Function1 function1P = this.f16899m.P();
        if (function1P != null) {
            return (String) function1P.c(gVar);
        }
        if (gVar instanceof C1562b) {
            Iterable iterable = (Iterable) ((C1562b) gVar).b();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strG1 = G1((Wb.g) it.next());
                if (strG1 != null) {
                    arrayList.add(strG1);
                }
            }
            return AbstractC1199u.t0(arrayList, ", ", "{", "}", 0, null, null, 56, null);
        }
        if (gVar instanceof C1561a) {
            return p308vc.q.z0(n.O(this, (p265sb.c) ((C1561a) gVar).b(), null, 2, null), "@");
        }
        if (!(gVar instanceof Wb.s)) {
            return gVar.toString();
        }
        Wb.s.b bVar = (Wb.s.b) ((Wb.s) gVar).b();
        if (bVar instanceof Wb.s.b.a) {
            return ((Wb.s.b.a) bVar).a() + "::class";
        }
        if (!(bVar instanceof Wb.s.b.C0267b)) {
            throw new Ma.n();
        }
        Wb.s.b.C0267b c0267b = (Wb.s.b.C0267b) bVar;
        String strA = c0267b.b().a().a();
        for (int i10 = 0; i10 < c0267b.a(); i10++) {
            strA = "kotlin.Array<" + strA + '>';
        }
        return strA + "::class";
    }

    private final boolean G2(S s10) {
        if (!p209ob.h.p(s10)) {
            return false;
        }
        List listS0 = s10.S0();
        if (listS0 != null && listS0.isEmpty()) {
            return true;
        }
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            if (((B0) it.next()).a()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    public final void H1(InterfaceC2938l interfaceC2938l, StringBuilder sb2) throws IOException {
        boolean z10;
        InterfaceC2930d interfaceC2930dJ;
        A1(this, sb2, interfaceC2938l, null, 2, null);
        if (this.f16899m.X() || interfaceC2938l.i0().w() != p251rb.E.SEALED) {
            AbstractC2946u abstractC2946uG = interfaceC2938l.g();
            p026bb.n.f(abstractC2946uG, "getVisibility(...)");
            if (E2(abstractC2946uG, sb2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        T1(interfaceC2938l, sb2);
        boolean z11 = U0() || !interfaceC2938l.h0() || z10;
        if (z11) {
            sb2.append(S1("constructor"));
        }
        InterfaceC2935i interfaceC2935iB = interfaceC2938l.b();
        p026bb.n.f(interfaceC2935iB, "getContainingDeclaration(...)");
        if (b1()) {
            if (z11) {
                sb2.append(" ");
            }
            Z1(interfaceC2935iB, sb2, true);
            List typeParameters = interfaceC2938l.getTypeParameters();
            p026bb.n.f(typeParameters, "getTypeParameters(...)");
            y2(typeParameters, sb2, false);
        }
        List listK = interfaceC2938l.k();
        p026bb.n.f(listK, "getValueParameters(...)");
        C2(listK, interfaceC2938l.l0(), sb2);
        if (T0() && !interfaceC2938l.h0() && (interfaceC2935iB instanceof InterfaceC2931e) && (interfaceC2930dJ = ((InterfaceC2931e) interfaceC2935iB).J()) != null) {
            List listK2 = interfaceC2930dJ.k();
            p026bb.n.f(listK2, "getValueParameters(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listK2) {
                t0 t0Var = (t0) obj;
                if (!t0Var.F0() && t0Var.y0() == null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                sb2.append(" : ");
                sb2.append(S1("this"));
                sb2.append(AbstractC1199u.t0(arrayList, ", ", "(", ")", 0, null, r.f16896q, 24, null));
            }
        }
        if (b1()) {
            List typeParameters2 = interfaceC2938l.getTypeParameters();
            p026bb.n.f(typeParameters2, "getTypeParameters(...)");
            F2(typeParameters2, sb2);
        }
    }

    private final boolean H2(boolean z10) {
        int i10 = b.f16904b[M0().ordinal()];
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return !z10;
        }
        if (i10 == 3) {
            return false;
        }
        throw new Ma.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence I1(t0 t0Var) {
        return "";
    }

    private final void J1(List list, StringBuilder sb2) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            c0 c0Var = (c0) it.next();
            z1(sb2, c0Var, p265sb.e.RECEIVER);
            S type = c0Var.getType();
            p026bb.n.f(type, "getType(...)");
            sb2.append(N1(type));
            if (i10 == AbstractC1199u.n(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i10 = i11;
        }
    }

    private final void K1(StringBuilder sb2, S s10) {
        A1(this, sb2, s10, null, 2, null);
        C2561y c2561y = s10 instanceof C2561y ? (C2561y) s10 : null;
        if (c2561y != null) {
            c2561y.g1();
        }
        if (!W.a(s10)) {
            v2(this, sb2, s10, null, 2, null);
            Ma.D d10 = Ma.D.f10906a;
        } else if (p196nc.d.z(s10) && O0()) {
            sb2.append(L1(p154kc.l.f38704a.p(s10)));
        } else {
            if (!(s10 instanceof p154kc.i) || H0()) {
                sb2.append(s10.U0().toString());
            } else {
                sb2.append(((p154kc.i) s10).d1());
            }
            sb2.append(r2(s10.S0()));
        }
        if (s10.V0()) {
            sb2.append("?");
        }
        if (AbstractC2538h0.c(s10)) {
            sb2.append(" & Any");
        }
    }

    private final String L1(String str) {
        int i10 = b.f16903a[e1().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 != 2) {
            throw new Ma.n();
        }
        return "<font color=red><b>" + str + "</b></font>";
    }

    private final void M1(StringBuilder sb2, C2523a c2523a) {
        F fE1 = e1();
        F f10 = F.HTML;
        if (fE1 == f10) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* ");
        sb2.append("= ");
        b2(sb2, c2523a.M());
        sb2.append(" */");
        if (e1() == f10) {
            sb2.append("</i></font>");
        }
    }

    private final String N1(S s10) {
        String strS = S(s10);
        if ((!G2(s10) || J0.l(s10)) && !(s10 instanceof C2561y)) {
            return strS;
        }
        return '(' + strS + ')';
    }

    private final String O1(List list) {
        return q0(G.c(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P1(InterfaceC2951z interfaceC2951z, StringBuilder sb2) throws IOException {
        InterfaceC2951z interfaceC2951z2;
        StringBuilder sb3;
        if (d1()) {
            interfaceC2951z2 = interfaceC2951z;
            sb3 = sb2;
        } else {
            if (c1()) {
                interfaceC2951z2 = interfaceC2951z;
                sb3 = sb2;
            } else {
                List listB0 = interfaceC2951z.B0();
                p026bb.n.f(listB0, "getContextReceiverParameters(...)");
                J1(listB0, sb2);
                interfaceC2951z2 = interfaceC2951z;
                sb3 = sb2;
                A1(this, sb3, interfaceC2951z2, null, 2, null);
                AbstractC2946u abstractC2946uG = interfaceC2951z2.g();
                p026bb.n.f(abstractC2946uG, "getVisibility(...)");
                E2(abstractC2946uG, sb3);
                X1(interfaceC2951z2, sb3);
                if (D0()) {
                    U1(interfaceC2951z2, sb3);
                }
                c2(interfaceC2951z2, sb3);
                if (D0()) {
                    x1(interfaceC2951z2, sb3);
                } else {
                    p2(interfaceC2951z2, sb3);
                }
                T1(interfaceC2951z2, sb3);
                if (j1()) {
                    if (interfaceC2951z2.H0()) {
                        sb3.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (interfaceC2951z2.K0()) {
                        sb3.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb3.append(S1("fun"));
            sb3.append(" ");
            List typeParameters = interfaceC2951z2.getTypeParameters();
            p026bb.n.f(typeParameters, "getTypeParameters(...)");
            y2(typeParameters, sb3, true);
            j2(interfaceC2951z2, sb3);
        }
        Z1(interfaceC2951z2, sb3, true);
        List listK = interfaceC2951z2.k();
        p026bb.n.f(listK, "getValueParameters(...)");
        C2(listK, interfaceC2951z2.l0(), sb3);
        k2(interfaceC2951z2, sb3);
        S sE = interfaceC2951z2.e();
        if (!m1() && (h1() || sE == null || !p209ob.i.D0(sE))) {
            sb3.append(": ");
            sb3.append(sE == null ? "[NULL]" : S(sE));
        }
        List typeParameters2 = interfaceC2951z2.getTypeParameters();
        p026bb.n.f(typeParameters2, "getTypeParameters(...)");
        F2(typeParameters2, sb3);
    }

    private final void Q1(StringBuilder sb2, S s10) {
        Qb.f fVarD;
        int length = sb2.length();
        A1(C0(), sb2, s10, null, 2, null);
        boolean z10 = sb2.length() != length;
        S sK = p209ob.h.k(s10);
        List listE = p209ob.h.e(s10);
        boolean zR = p209ob.h.r(s10);
        boolean zV0 = s10.V0();
        boolean z11 = zV0 || (z10 && sK != null);
        if (z11) {
            if (zR) {
                sb2.insert(length, '(');
            } else {
                if (z10) {
                    AbstractC3083a.c(p308vc.q.l1(sb2));
                    if (sb2.charAt(p308vc.q.a0(sb2) - 1) != ')') {
                        sb2.insert(p308vc.q.a0(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        if (!listE.isEmpty()) {
            sb2.append("context(");
            Iterator it = listE.subList(0, AbstractC1199u.n(listE)).iterator();
            while (it.hasNext()) {
                a2(sb2, (S) it.next());
                sb2.append(", ");
            }
            a2(sb2, (S) AbstractC1199u.v0(listE));
            sb2.append(") ");
        }
        Y1(sb2, zR, "suspend");
        if (sK != null) {
            boolean z12 = (G2(sK) && !sK.V0()) || q1(sK) || (sK instanceof C2561y);
            if (z12) {
                sb2.append("(");
            }
            a2(sb2, sK);
            if (z12) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        if (!p209ob.h.n(s10) || s10.S0().size() > 1) {
            int i10 = 0;
            for (B0 b10 : p209ob.h.m(s10)) {
                int i11 = i10 + 1;
                if (i10 > 0) {
                    sb2.append(", ");
                }
                if (N0()) {
                    S type = b10.getType();
                    p026bb.n.f(type, "getType(...)");
                    fVarD = p209ob.h.d(type);
                } else {
                    fVarD = null;
                }
                if (fVarD != null) {
                    sb2.append(R(fVarD, false));
                    sb2.append(": ");
                }
                sb2.append(T(b10));
                i10 = i11;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        sb2.append(p0());
        sb2.append(" ");
        a2(sb2, p209ob.h.l(s10));
        if (z11) {
            sb2.append(")");
        }
        if (zV0) {
            sb2.append("?");
        }
    }

    private final void R1(u0 u0Var, StringBuilder sb2) {
        Wb.g gVarS0;
        String strG1;
        if (!G0() || (gVarS0 = u0Var.s0()) == null || (strG1 = G1(gVarS0)) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(q0(strG1));
    }

    private final String S1(String str) {
        int i10 = b.f16903a[e1().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new Ma.n();
            }
            if (!w0()) {
                return "<b>" + str + "</b>";
            }
        }
        return str;
    }

    private final void T1(InterfaceC2928b interfaceC2928b, StringBuilder sb2) {
        if (I0().contains(v.MEMBER_KIND) && j1() && interfaceC2928b.l() != InterfaceC2928b.a.DECLARATION) {
            sb2.append("/*");
            sb2.append(p238qc.a.f(interfaceC2928b.l().name()));
            sb2.append("*/ ");
        }
    }

    private final void U1(p251rb.D d10, StringBuilder sb2) {
        Y1(sb2, d10.v(), "external");
        boolean z10 = false;
        Y1(sb2, I0().contains(v.EXPECT) && d10.o0(), "expect");
        if (I0().contains(v.ACTUAL) && d10.c0()) {
            z10 = true;
        }
        Y1(sb2, z10, "actual");
    }

    private final void W1(p251rb.E e10, StringBuilder sb2, p251rb.E e11) {
        if (W0() || e10 != e11) {
            Y1(sb2, I0().contains(v.MODALITY), p238qc.a.f(e10.name()));
        }
    }

    private final void X1(InterfaceC2928b interfaceC2928b, StringBuilder sb2) {
        if (Ub.i.J(interfaceC2928b) && interfaceC2928b.w() == p251rb.E.FINAL) {
            return;
        }
        if (L0() == C.RENDER_OVERRIDE && interfaceC2928b.w() == p251rb.E.OPEN && u1(interfaceC2928b)) {
            return;
        }
        p251rb.E eW = interfaceC2928b.w();
        p026bb.n.f(eW, "getModality(...)");
        W1(eW, sb2, r1(interfaceC2928b));
    }

    private final void Y1(StringBuilder sb2, boolean z10, String str) {
        if (z10) {
            sb2.append(S1(str));
            sb2.append(" ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z1(InterfaceC2939m interfaceC2939m, StringBuilder sb2, boolean z10) {
        Qb.f name = interfaceC2939m.getName();
        p026bb.n.f(name, "getName(...)");
        sb2.append(R(name, z10));
    }

    private final void a2(StringBuilder sb2, S s10) {
        M0 m0X0 = s10.X0();
        C2523a c2523a = m0X0 instanceof C2523a ? (C2523a) m0X0 : null;
        if (c2523a == null) {
            b2(sb2, s10);
            return;
        }
        if (Z0()) {
            b2(sb2, c2523a.M());
            if (R0()) {
                v1(sb2, c2523a);
                return;
            }
            return;
        }
        b2(sb2, c2523a.g1());
        if (a1()) {
            M1(sb2, c2523a);
        }
    }

    private final void b2(StringBuilder sb2, S s10) {
        if ((s10 instanceof O0) && g() && !((O0) s10).Z0()) {
            sb2.append("<Not computed yet>");
            return;
        }
        M0 m0X0 = s10.X0();
        if (m0X0 instanceof I) {
            sb2.append(((I) m0X0).e1(this, this));
        } else {
            if (!(m0X0 instanceof AbstractC2530d0)) {
                throw new Ma.n();
            }
            l2(sb2, (AbstractC2530d0) m0X0);
        }
    }

    private final void c2(InterfaceC2928b interfaceC2928b, StringBuilder sb2) {
        if (I0().contains(v.OVERRIDE) && u1(interfaceC2928b) && L0() != C.RENDER_OPEN) {
            Y1(sb2, true, "override");
            if (j1()) {
                sb2.append("/*");
                sb2.append(interfaceC2928b.d().size());
                sb2.append("*/ ");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d2(N n10, StringBuilder sb2) {
        e2(n10.f(), "package-fragment", sb2);
        if (g()) {
            sb2.append(" in ");
            Z1(n10.b(), sb2, false);
        }
    }

    private final void e2(Qb.c cVar, String str, StringBuilder sb2) {
        sb2.append(S1(str));
        String strQ = Q(cVar.i());
        if (strQ.length() > 0) {
            sb2.append(" ");
            sb2.append(strQ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f2(V v10, StringBuilder sb2) {
        e2(v10.f(), "package", sb2);
        if (g()) {
            sb2.append(" in context of ");
            Z1(v10.G0(), sb2, false);
        }
    }

    private final void g2(StringBuilder sb2, X x10) {
        X xC = x10.c();
        if (xC != null) {
            g2(sb2, xC);
            sb2.append('.');
            Qb.f name = x10.b().getName();
            p026bb.n.f(name, "getName(...)");
            sb2.append(R(name, false));
        } else {
            v0 v0VarN = x10.b().n();
            p026bb.n.f(v0VarN, "getTypeConstructor(...)");
            sb2.append(s2(v0VarN));
        }
        sb2.append(r2(x10.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h2(Z z10, StringBuilder sb2) throws IOException {
        Z z11;
        StringBuilder sb3;
        if (d1()) {
            z11 = z10;
            sb3 = sb2;
        } else {
            if (!c1()) {
                List listB0 = z10.B0();
                p026bb.n.f(listB0, "getContextReceiverParameters(...)");
                J1(listB0, sb2);
                i2(z10, sb2);
                AbstractC2946u abstractC2946uG = z10.g();
                p026bb.n.f(abstractC2946uG, "getVisibility(...)");
                E2(abstractC2946uG, sb2);
                boolean z12 = false;
                Y1(sb2, I0().contains(v.CONST) && z10.g0(), "const");
                U1(z10, sb2);
                X1(z10, sb2);
                c2(z10, sb2);
                if (I0().contains(v.LATEINIT) && z10.C0()) {
                    z12 = true;
                }
                Y1(sb2, z12, "lateinit");
                T1(z10, sb2);
            }
            z11 = z10;
            sb3 = sb2;
            A2(this, z11, sb3, false, 4, null);
            List typeParameters = z11.getTypeParameters();
            p026bb.n.f(typeParameters, "getTypeParameters(...)");
            y2(typeParameters, sb3, true);
            j2(z11, sb3);
        }
        Z1(z11, sb3, true);
        sb3.append(": ");
        S type = z11.getType();
        p026bb.n.f(type, "getType(...)");
        sb3.append(S(type));
        k2(z11, sb3);
        R1(z11, sb3);
        List typeParameters2 = z11.getTypeParameters();
        p026bb.n.f(typeParameters2, "getTypeParameters(...)");
        F2(typeParameters2, sb3);
    }

    private final void i2(Z z10, StringBuilder sb2) {
        if (I0().contains(v.ANNOTATIONS)) {
            A1(this, sb2, z10, null, 2, null);
            InterfaceC2948w interfaceC2948wA0 = z10.A0();
            if (interfaceC2948wA0 != null) {
                z1(sb2, interfaceC2948wA0, p265sb.e.FIELD);
            }
            InterfaceC2948w interfaceC2948wV = z10.V();
            if (interfaceC2948wV != null) {
                z1(sb2, interfaceC2948wV, p265sb.e.PROPERTY_DELEGATE_FIELD);
            }
            if (P0() == E.NONE) {
                a0 a0VarH = z10.h();
                if (a0VarH != null) {
                    z1(sb2, a0VarH, p265sb.e.PROPERTY_GETTER);
                }
                b0 b0VarJ = z10.j();
                if (b0VarJ != null) {
                    z1(sb2, b0VarJ, p265sb.e.PROPERTY_SETTER);
                    List listK = b0VarJ.k();
                    p026bb.n.f(listK, "getValueParameters(...)");
                    t0 t0Var = (t0) AbstractC1199u.I0(listK);
                    p026bb.n.d(t0Var);
                    z1(sb2, t0Var, p265sb.e.SETTER_PARAMETER);
                }
            }
        }
    }

    private final void j2(InterfaceC2927a interfaceC2927a, StringBuilder sb2) {
        c0 c0VarT = interfaceC2927a.T();
        if (c0VarT != null) {
            z1(sb2, c0VarT, p265sb.e.RECEIVER);
            S type = c0VarT.getType();
            p026bb.n.f(type, "getType(...)");
            sb2.append(N1(type));
            sb2.append(".");
        }
    }

    private final void k2(InterfaceC2927a interfaceC2927a, StringBuilder sb2) {
        c0 c0VarT;
        if (Q0() && (c0VarT = interfaceC2927a.T()) != null) {
            sb2.append(" on ");
            S type = c0VarT.getType();
            p026bb.n.f(type, "getType(...)");
            sb2.append(S(type));
        }
    }

    private final void l2(StringBuilder sb2, AbstractC2530d0 abstractC2530d0) {
        if (p026bb.n.c(abstractC2530d0, J0.f37807b) || J0.k(abstractC2530d0)) {
            sb2.append("???");
            return;
        }
        if (p154kc.l.o(abstractC2530d0)) {
            if (!g1()) {
                sb2.append("???");
                return;
            }
            v0 v0VarU0 = abstractC2530d0.U0();
            p026bb.n.e(v0VarU0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb2.append(L1(((p154kc.j) v0VarU0).d(0)));
            return;
        }
        if (W.a(abstractC2530d0)) {
            K1(sb2, abstractC2530d0);
        } else if (G2(abstractC2530d0)) {
            Q1(sb2, abstractC2530d0);
        } else {
            K1(sb2, abstractC2530d0);
        }
    }

    private final void m0(StringBuilder sb2, InterfaceC2939m interfaceC2939m) {
        InterfaceC2939m interfaceC2939mB;
        String name;
        if ((interfaceC2939m instanceof N) || (interfaceC2939m instanceof V) || (interfaceC2939mB = interfaceC2939m.b()) == null || (interfaceC2939mB instanceof H)) {
            return;
        }
        sb2.append(" ");
        sb2.append(V1("defined in"));
        sb2.append(" ");
        Qb.d dVarM = Ub.i.m(interfaceC2939mB);
        p026bb.n.f(dVarM, "getFqName(...)");
        sb2.append(dVarM.e() ? "root package" : Q(dVarM));
        if (l1() && (interfaceC2939mB instanceof N) && (interfaceC2939m instanceof InterfaceC2942p) && (name = ((InterfaceC2942p) interfaceC2939m).m().b().getName()) != null) {
            sb2.append(" ");
            sb2.append(V1("in file"));
            sb2.append(" ");
            sb2.append(name);
        }
    }

    private final void m2(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    private final void n0(StringBuilder sb2, List list) throws IOException {
        Na.F.q0(list, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new q(this));
    }

    private final void n2(InterfaceC2931e interfaceC2931e, StringBuilder sb2) throws IOException {
        if (n1() || p209ob.i.o0(interfaceC2931e.r())) {
            return;
        }
        Collection collectionM = interfaceC2931e.n().m();
        p026bb.n.f(collectionM, "getSupertypes(...)");
        if (collectionM.isEmpty()) {
            return;
        }
        if (collectionM.size() == 1 && p209ob.i.c0((S) collectionM.iterator().next())) {
            return;
        }
        m2(sb2);
        sb2.append(": ");
        Na.F.q0(collectionM, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new s(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence o0(u uVar, B0 b10) {
        p026bb.n.g(b10, "it");
        if (b10.a()) {
            return "*";
        }
        S type = b10.getType();
        p026bb.n.f(type, "getType(...)");
        String strS = uVar.S(type);
        if (b10.b() == N0.INVARIANT) {
            return strS;
        }
        return b10.b() + ' ' + strS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence o2(u uVar, S s10) {
        p026bb.n.d(s10);
        return uVar.S(s10);
    }

    private final String p0() {
        int i10 = b.f16903a[e1().ordinal()];
        if (i10 == 1) {
            return q0("->");
        }
        if (i10 == 2) {
            return "&rarr;";
        }
        throw new Ma.n();
    }

    private final String p1() {
        return q0(">");
    }

    private final void p2(InterfaceC2951z interfaceC2951z, StringBuilder sb2) {
        Y1(sb2, interfaceC2951z.s(), "suspend");
    }

    private final String q0(String str) {
        return e1().f(str);
    }

    private final boolean q1(S s10) {
        return p209ob.h.r(s10) || !s10.getAnnotations().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q2(l0 l0Var, StringBuilder sb2) {
        A1(this, sb2, l0Var, null, 2, null);
        AbstractC2946u abstractC2946uG = l0Var.g();
        p026bb.n.f(abstractC2946uG, "getVisibility(...)");
        E2(abstractC2946uG, sb2);
        U1(l0Var, sb2);
        sb2.append(S1("typealias"));
        sb2.append(" ");
        Z1(l0Var, sb2, true);
        List listU = l0Var.u();
        p026bb.n.f(listU, "getDeclaredTypeParameters(...)");
        y2(listU, sb2, false);
        B1(l0Var, sb2);
        sb2.append(" = ");
        sb2.append(S(l0Var.w0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u r0(u uVar) {
        n nVarU = uVar.U(t.f16898q);
        p026bb.n.e(nVarU, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        return (u) nVarU;
    }

    private final p251rb.E r1(p251rb.D d10) {
        if (d10 instanceof InterfaceC2931e) {
            return ((InterfaceC2931e) d10).l() == EnumC2932f.INTERFACE ? p251rb.E.ABSTRACT : p251rb.E.FINAL;
        }
        InterfaceC2939m interfaceC2939mB = d10.b();
        InterfaceC2931e interfaceC2931e = interfaceC2939mB instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939mB : null;
        if (interfaceC2931e == null) {
            return p251rb.E.FINAL;
        }
        if (!(d10 instanceof InterfaceC2928b)) {
            return p251rb.E.FINAL;
        }
        InterfaceC2928b interfaceC2928b = (InterfaceC2928b) d10;
        Collection collectionD = interfaceC2928b.d();
        p026bb.n.f(collectionD, "getOverriddenDescriptors(...)");
        if (!collectionD.isEmpty() && interfaceC2931e.w() != p251rb.E.FINAL) {
            return p251rb.E.OPEN;
        }
        if (interfaceC2931e.l() != EnumC2932f.INTERFACE || p026bb.n.c(interfaceC2928b.g(), AbstractC2945t.f42548a)) {
            return p251rb.E.FINAL;
        }
        p251rb.E eW = interfaceC2928b.w();
        p251rb.E e10 = p251rb.E.ABSTRACT;
        return eW == e10 ? e10 : p251rb.E.OPEN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D s0(w wVar) {
        p026bb.n.g(wVar, "$this$withOptions");
        wVar.i(Na.X.j(wVar.f(), AbstractC1199u.o(ob.o.a.f40879C, ob.o.a.f40881D)));
        return Ma.D.f10906a;
    }

    private final boolean s1(p265sb.c cVar) {
        return p026bb.n.c(cVar.f(), ob.o.a.f40883E);
    }

    private final String t1() {
        return q0("<");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object t2(S s10) {
        p026bb.n.g(s10, "it");
        return s10;
    }

    private final boolean u1(InterfaceC2928b interfaceC2928b) {
        return !interfaceC2928b.d().isEmpty();
    }

    private final void u2(StringBuilder sb2, S s10, v0 v0Var) {
        X xD = q0.d(s10);
        if (xD != null) {
            g2(sb2, xD);
        } else {
            sb2.append(s2(v0Var));
            sb2.append(r2(s10.S0()));
        }
    }

    private final void v1(StringBuilder sb2, C2523a c2523a) {
        F fE1 = e1();
        F f10 = F.HTML;
        if (fE1 == f10) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* ");
        sb2.append("from: ");
        b2(sb2, c2523a.g1());
        sb2.append(" */");
        if (e1() == f10) {
            sb2.append("</i></font>");
        }
    }

    static /* synthetic */ void v2(u uVar, StringBuilder sb2, S s10, v0 v0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            v0Var = s10.U0();
        }
        uVar.u2(sb2, s10, v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w1(Y y10, StringBuilder sb2) {
        U1(y10, sb2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w2(m0 m0Var, StringBuilder sb2, boolean z10) {
        if (z10) {
            sb2.append(t1());
        }
        if (j1()) {
            sb2.append("/*");
            sb2.append(m0Var.getIndex());
            sb2.append("*/ ");
        }
        Y1(sb2, m0Var.C(), "reified");
        String strG = m0Var.o().g();
        boolean z11 = true;
        Y1(sb2, strG.length() > 0, strG);
        A1(this, sb2, m0Var, null, 2, null);
        Z1(m0Var, sb2, z10);
        int size = m0Var.getUpperBounds().size();
        if ((size > 1 && !z10) || size == 1) {
            S s10 = (S) m0Var.getUpperBounds().iterator().next();
            if (!p209ob.i.k0(s10)) {
                sb2.append(" : ");
                p026bb.n.d(s10);
                sb2.append(S(s10));
            }
        } else if (z10) {
            for (S s11 : m0Var.getUpperBounds()) {
                if (!p209ob.i.k0(s11)) {
                    if (z11) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    p026bb.n.d(s11);
                    sb2.append(S(s11));
                    z11 = false;
                }
            }
        }
        if (z10) {
            sb2.append(p1());
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    private final void x1(InterfaceC2951z interfaceC2951z, StringBuilder sb2) {
        boolean z10;
        boolean z11 = false;
        if (interfaceC2951z.p0()) {
            Collection collectionD = interfaceC2951z.d();
            p026bb.n.f(collectionD, "getOverriddenDescriptors(...)");
            Collection collection = collectionD;
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((InterfaceC2951z) it.next()).p0()) {
                            if (!u0()) {
                                z10 = false;
                            }
                        }
                    }
                }
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (interfaceC2951z.N0()) {
            Collection collectionD2 = interfaceC2951z.d();
            p026bb.n.f(collectionD2, "getOverriddenDescriptors(...)");
            Collection collection2 = collectionD2;
            if (collection2.isEmpty()) {
                z11 = true;
            } else {
                Iterator it2 = collection2.iterator();
                while (it2.hasNext()) {
                    if (((InterfaceC2951z) it2.next()).N0()) {
                        if (u0()) {
                            break;
                        }
                    }
                }
                z11 = true;
            }
        }
        Y1(sb2, interfaceC2951z.I(), "tailrec");
        p2(interfaceC2951z, sb2);
        Y1(sb2, interfaceC2951z.z(), "inline");
        Y1(sb2, z11, "infix");
        Y1(sb2, z10, "operator");
    }

    private final void x2(StringBuilder sb2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w2((m0) it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    private final List y1(p265sb.c cVar) {
        InterfaceC2930d interfaceC2930dJ;
        List listK;
        Map mapA = cVar.a();
        List listL = null;
        InterfaceC2931e interfaceC2931eL = V0() ? Yb.e.l(cVar) : null;
        if (interfaceC2931eL != null && (interfaceC2930dJ = interfaceC2931eL.J()) != null && (listK = interfaceC2930dJ.k()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listK) {
                if (((t0) obj).F0()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((t0) it.next()).getName());
            }
            listL = arrayList2;
        }
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listL) {
            if (!mapA.containsKey((Qb.f) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC1199u.w(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Qb.f) it2.next()).f() + " = ...");
        }
        Set<Map.Entry> setEntrySet = mapA.entrySet();
        ArrayList arrayList5 = new ArrayList(AbstractC1199u.w(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            Qb.f fVar = (Qb.f) entry.getKey();
            Wb.g gVar = (Wb.g) entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(fVar.f());
            sb2.append(" = ");
            sb2.append(!listL.contains(fVar) ? G1(gVar) : "...");
            arrayList5.add(sb2.toString());
        }
        return AbstractC1199u.M0(AbstractC1199u.F0(arrayList4, arrayList5));
    }

    private final void y2(List list, StringBuilder sb2, boolean z10) {
        if (o1() || list.isEmpty()) {
            return;
        }
        sb2.append(t1());
        x2(sb2, list);
        sb2.append(p1());
        if (z10) {
            sb2.append(" ");
        }
    }

    private final void z1(StringBuilder sb2, p265sb.a aVar, p265sb.e eVar) {
        if (I0().contains(v.ANNOTATIONS)) {
            Set setF = aVar instanceof S ? f() : B0();
            Function1 function1V0 = v0();
            for (p265sb.c cVar : aVar.getAnnotations()) {
                if (!AbstractC1199u.b0(setF, cVar.f()) && !s1(cVar) && (function1V0 == null || ((Boolean) function1V0.c(cVar)).booleanValue())) {
                    sb2.append(N(cVar, eVar));
                    if (A0()) {
                        sb2.append('\n');
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }

    private final void z2(u0 u0Var, StringBuilder sb2, boolean z10) {
        if (z10 || !(u0Var instanceof t0)) {
            sb2.append(S1(u0Var.S() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    public boolean A0() {
        return this.f16899m.B();
    }

    public Set B0() {
        return this.f16899m.C();
    }

    public boolean D0() {
        return this.f16899m.D();
    }

    public boolean E0() {
        return this.f16899m.E();
    }

    public String E1(InterfaceC2934h interfaceC2934h) {
        p026bb.n.g(interfaceC2934h, "klass");
        return p154kc.l.m(interfaceC2934h) ? interfaceC2934h.n().toString() : y0().a(interfaceC2934h, this);
    }

    public boolean F0() {
        return this.f16899m.F();
    }

    public boolean G0() {
        return this.f16899m.G();
    }

    public boolean H0() {
        return this.f16899m.H();
    }

    public Set I0() {
        return this.f16899m.I();
    }

    public boolean J0() {
        return this.f16899m.J();
    }

    public final z K0() {
        return this.f16899m;
    }

    public C L0() {
        return this.f16899m.K();
    }

    @Override // Tb.n
    public String M(InterfaceC2939m interfaceC2939m) {
        p026bb.n.g(interfaceC2939m, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        interfaceC2939m.U(new a(), sb2);
        if (k1()) {
            m0(sb2, interfaceC2939m);
        }
        return sb2.toString();
    }

    public D M0() {
        return this.f16899m.L();
    }

    @Override // Tb.n
    public String N(p265sb.c cVar, p265sb.e eVar) throws IOException {
        p026bb.n.g(cVar, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (eVar != null) {
            sb2.append(eVar.f() + ':');
        }
        S type = cVar.getType();
        sb2.append(S(type));
        if (E0()) {
            List listY1 = y1(cVar);
            if (F0() || !listY1.isEmpty()) {
                Na.F.q0(listY1, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
            }
        }
        if (j1() && (W.a(type) || (type.U0().r() instanceof M.b))) {
            sb2.append(" /* annotation class not found */");
        }
        return sb2.toString();
    }

    public boolean N0() {
        return this.f16899m.M();
    }

    public boolean O0() {
        return this.f16899m.N();
    }

    @Override // Tb.n
    public String P(String str, String str2, p209ob.i iVar) {
        p026bb.n.g(str, "lowerRendered");
        p026bb.n.g(str2, "upperRendered");
        p026bb.n.g(iVar, "builtIns");
        if (G.f(str, str2)) {
            if (!p308vc.q.N(str2, "(", false, 2, null)) {
                return str + '!';
            }
            return '(' + str + ")!";
        }
        InterfaceC1466b interfaceC1466bY0 = y0();
        InterfaceC2931e interfaceC2931eX = iVar.x();
        p026bb.n.f(interfaceC2931eX, "getCollection(...)");
        String strA1 = p308vc.q.a1(interfaceC1466bY0.a(interfaceC2931eX, this), "Collection", null, 2, null);
        String strD = G.d(str, strA1 + "Mutable", str2, strA1, strA1 + "(Mutable)");
        if (strD != null) {
            return strD;
        }
        String strD2 = G.d(str, strA1 + "MutableMap.MutableEntry", str2, strA1 + "Map.Entry", strA1 + "(Mutable)Map.(Mutable)Entry");
        if (strD2 != null) {
            return strD2;
        }
        InterfaceC1466b interfaceC1466bY1 = y0();
        InterfaceC2931e interfaceC2931eJ = iVar.j();
        p026bb.n.f(interfaceC2931eJ, "getArray(...)");
        String strA2 = p308vc.q.a1(interfaceC1466bY1.a(interfaceC2931eJ, this), "Array", null, 2, null);
        String strD3 = G.d(str, strA2 + q0("Array<"), str2, strA2 + q0("Array<out "), strA2 + q0("Array<(out) "));
        if (strD3 != null) {
            return strD3;
        }
        return '(' + str + ".." + str2 + ')';
    }

    public E P0() {
        return this.f16899m.O();
    }

    @Override // Tb.n
    public String Q(Qb.d dVar) {
        p026bb.n.g(dVar, "fqName");
        return O1(dVar.h());
    }

    public boolean Q0() {
        return this.f16899m.Q();
    }

    @Override // Tb.n
    public String R(Qb.f fVar, boolean z10) {
        p026bb.n.g(fVar, "name");
        String strQ0 = q0(G.b(fVar));
        if (!w0() || e1() != F.HTML || !z10) {
            return strQ0;
        }
        return "<b>" + strQ0 + "</b>";
    }

    public boolean R0() {
        return this.f16899m.R();
    }

    @Override // Tb.n
    public String S(S s10) {
        p026bb.n.g(s10, "type");
        StringBuilder sb2 = new StringBuilder();
        a2(sb2, (S) f1().c(s10));
        return sb2.toString();
    }

    public boolean S0() {
        return this.f16899m.S();
    }

    @Override // Tb.n
    public String T(B0 b10) throws IOException {
        p026bb.n.g(b10, "typeProjection");
        StringBuilder sb2 = new StringBuilder();
        n0(sb2, AbstractC1199u.e(b10));
        return sb2.toString();
    }

    public boolean T0() {
        return this.f16899m.T();
    }

    public boolean U0() {
        return this.f16899m.U();
    }

    public boolean V0() {
        return this.f16899m.V();
    }

    public String V1(String str) {
        p026bb.n.g(str, "message");
        int i10 = b.f16903a[e1().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 != 2) {
            throw new Ma.n();
        }
        return "<i>" + str + "</i>";
    }

    public boolean W0() {
        return this.f16899m.W();
    }

    public boolean X0() {
        return this.f16899m.X();
    }

    public boolean Y0() {
        return this.f16899m.Y();
    }

    public boolean Z0() {
        return this.f16899m.Z();
    }

    @Override // Tb.w
    public void a(boolean z10) {
        this.f16899m.a(z10);
    }

    public boolean a1() {
        return this.f16899m.a0();
    }

    @Override // Tb.w
    public void b(boolean z10) {
        this.f16899m.b(z10);
    }

    public boolean b1() {
        return this.f16899m.b0();
    }

    @Override // Tb.w
    public boolean c() {
        return this.f16899m.c();
    }

    public boolean c1() {
        return this.f16899m.c0();
    }

    @Override // Tb.w
    public void d(boolean z10) {
        this.f16899m.d(z10);
    }

    public boolean d1() {
        return this.f16899m.d0();
    }

    @Override // Tb.w
    public void e(boolean z10) {
        this.f16899m.e(z10);
    }

    public F e1() {
        return this.f16899m.e0();
    }

    @Override // Tb.w
    public Set f() {
        return this.f16899m.f();
    }

    public Function1 f1() {
        return this.f16899m.f0();
    }

    @Override // Tb.w
    public boolean g() {
        return this.f16899m.g();
    }

    public boolean g1() {
        return this.f16899m.g0();
    }

    @Override // Tb.w
    public EnumC1465a h() {
        return this.f16899m.h();
    }

    public boolean h1() {
        return this.f16899m.h0();
    }

    @Override // Tb.w
    public void i(Set set) {
        p026bb.n.g(set, "<set-?>");
        this.f16899m.i(set);
    }

    public n.b i1() {
        return this.f16899m.i0();
    }

    @Override // Tb.w
    public void j(F f10) {
        p026bb.n.g(f10, "<set-?>");
        this.f16899m.j(f10);
    }

    public boolean j1() {
        return this.f16899m.j0();
    }

    @Override // Tb.w
    public void k(Set set) {
        p026bb.n.g(set, "<set-?>");
        this.f16899m.k(set);
    }

    public boolean k1() {
        return this.f16899m.k0();
    }

    @Override // Tb.w
    public void l(InterfaceC1466b interfaceC1466b) {
        p026bb.n.g(interfaceC1466b, "<set-?>");
        this.f16899m.l(interfaceC1466b);
    }

    public boolean l1() {
        return this.f16899m.l0();
    }

    @Override // Tb.w
    public void m(boolean z10) {
        this.f16899m.m(z10);
    }

    public boolean m1() {
        return this.f16899m.m0();
    }

    @Override // Tb.w
    public void n(boolean z10) {
        this.f16899m.n(z10);
    }

    public boolean n1() {
        return this.f16899m.n0();
    }

    @Override // Tb.w
    public void o(D d10) {
        p026bb.n.g(d10, "<set-?>");
        this.f16899m.o(d10);
    }

    public boolean o1() {
        return this.f16899m.o0();
    }

    @Override // Tb.w
    public void p(boolean z10) {
        this.f16899m.p(z10);
    }

    public String r2(List list) throws IOException {
        p026bb.n.g(list, "typeArguments");
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(t1());
        n0(sb2, list);
        sb2.append(p1());
        return sb2.toString();
    }

    public String s2(v0 v0Var) {
        p026bb.n.g(v0Var, "typeConstructor");
        InterfaceC2934h interfaceC2934hR = v0Var.r();
        if ((interfaceC2934hR instanceof m0) || (interfaceC2934hR instanceof InterfaceC2931e) || (interfaceC2934hR instanceof l0)) {
            return E1(interfaceC2934hR);
        }
        if (interfaceC2934hR == null) {
            return v0Var instanceof Q ? ((Q) v0Var).j(p.f16894q) : v0Var.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + interfaceC2934hR.getClass()).toString());
    }

    public boolean t0() {
        return this.f16899m.u();
    }

    public boolean u0() {
        return this.f16899m.v();
    }

    public Function1 v0() {
        return this.f16899m.w();
    }

    public boolean w0() {
        return this.f16899m.x();
    }

    public boolean x0() {
        return this.f16899m.y();
    }

    public InterfaceC1466b y0() {
        return this.f16899m.z();
    }

    public Function1 z0() {
        return this.f16899m.A();
    }
}
