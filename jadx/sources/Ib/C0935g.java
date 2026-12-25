package Ib;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p126ic.AbstractC2530d0;
import p126ic.AbstractC2538h0;
import p126ic.B0;
import p126ic.InterfaceC2528c0;
import p126ic.J0;
import p126ic.L0;
import p126ic.M0;
import p126ic.N0;
import p126ic.v0;
import p251rb.InterfaceC2934h;

/* JADX INFO: renamed from: Ib.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0935g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Db.e f7668a;

    /* JADX INFO: renamed from: Ib.g$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p126ic.S f7669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7670b;

        public a(p126ic.S s10, int i10) {
            this.f7669a = s10;
            this.f7670b = i10;
        }

        public final int a() {
            return this.f7670b;
        }

        public final p126ic.S b() {
            return this.f7669a;
        }
    }

    /* JADX INFO: renamed from: Ib.g$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC2530d0 f7671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f7673c;

        public b(AbstractC2530d0 abstractC2530d0, int i10, boolean z10) {
            this.f7671a = abstractC2530d0;
            this.f7672b = i10;
            this.f7673c = z10;
        }

        public final boolean a() {
            return this.f7673c;
        }

        public final int b() {
            return this.f7672b;
        }

        public final AbstractC2530d0 c() {
            return this.f7671a;
        }
    }

    public C0935g(Db.e eVar) {
        p026bb.n.g(eVar, "javaResolverSettings");
        this.f7668a = eVar;
    }

    private final b b(AbstractC2530d0 abstractC2530d0, Function1 function1, int i10, p0 p0Var, boolean z10, boolean z11) {
        v0 v0VarU0;
        Boolean bool;
        a aVar;
        B0 b0S;
        Function1 function2 = function1;
        boolean zA = q0.a(p0Var);
        boolean z12 = (z11 && z10) ? false : true;
        p126ic.S s10 = null;
        if (!zA && abstractC2530d0.S0().isEmpty()) {
            return new b(null, 1, false);
        }
        InterfaceC2934h interfaceC2934hR = abstractC2530d0.U0().r();
        if (interfaceC2934hR == null) {
            return new b(null, 1, false);
        }
        C0936h c0936h = (C0936h) function2.c(Integer.valueOf(i10));
        InterfaceC2934h interfaceC2934hF = s0.f(interfaceC2934hR, c0936h, p0Var);
        Boolean boolH = s0.h(c0936h, p0Var);
        if (interfaceC2934hF == null || (v0VarU0 = interfaceC2934hF.n()) == null) {
            v0VarU0 = abstractC2530d0.U0();
        }
        v0 v0Var = v0VarU0;
        int iA = i10 + 1;
        List listS0 = abstractC2530d0.S0();
        List listB = v0Var.b();
        p026bb.n.f(listB, "getParameters(...)");
        Iterator it = listS0.iterator();
        Iterator it2 = listB.iterator();
        ArrayList arrayList = new ArrayList(Math.min(AbstractC1199u.w(listS0, 10), AbstractC1199u.w(listB, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            p251rb.m0 m0Var = (p251rb.m0) it2.next();
            B0 b10 = (B0) next;
            if (z12) {
                bool = boolH;
                if (!b10.a()) {
                    aVar = d(b10.getType().X0(), function2, iA, z11);
                } else if (((C0936h) function2.c(Integer.valueOf(iA))).f() == EnumC0939k.FORCE_FLEXIBILITY) {
                    M0 m0X0 = b10.getType().X0();
                    aVar = new a(p126ic.V.e(p126ic.L.c(m0X0).Y0(false), p126ic.L.d(m0X0).Y0(true)), 1);
                } else {
                    aVar = new a(null, 1);
                }
            } else {
                bool = boolH;
                aVar = new a(s10, 0);
            }
            iA += aVar.a();
            if (aVar.b() != null) {
                p126ic.S sB = aVar.b();
                N0 n0B = b10.b();
                p026bb.n.f(n0B, "getProjectionKind(...)");
                b0S = p196nc.d.k(sB, n0B, m0Var);
            } else if (interfaceC2934hF == null || b10.a()) {
                b0S = interfaceC2934hF != null ? J0.s(m0Var) : null;
            } else {
                p126ic.S type = b10.getType();
                p026bb.n.f(type, "getType(...)");
                N0 n0B2 = b10.b();
                p026bb.n.f(n0B2, "getProjectionKind(...)");
                b0S = p196nc.d.k(type, n0B2, m0Var);
            }
            arrayList.add(b0S);
            function2 = function1;
            boolH = bool;
            s10 = null;
        }
        Boolean bool2 = boolH;
        int i11 = iA - i10;
        if (interfaceC2934hF == null && bool2 == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((B0) it3.next()) == null);
            }
            return new b(null, i11, false);
        }
        p265sb.h annotations = abstractC2530d0.getAnnotations();
        C0934f c0934f = s0.f7729b;
        if (interfaceC2934hF == null) {
            c0934f = null;
        }
        p126ic.r0 r0VarB = p126ic.s0.b(s0.e(AbstractC1199u.q(annotations, c0934f, bool2 != null ? s0.g() : null)));
        List listS1 = abstractC2530d0.S0();
        Iterator it4 = arrayList.iterator();
        Iterator it5 = listS1.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(AbstractC1199u.w(arrayList, 10), AbstractC1199u.w(listS1, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            B0 b11 = (B0) it5.next();
            B0 b12 = (B0) next2;
            if (b12 != null) {
                b11 = b12;
            }
            arrayList2.add(b11);
        }
        AbstractC2530d0 abstractC2530d0K = p126ic.V.k(r0VarB, v0Var, arrayList2, bool2 != null ? bool2.booleanValue() : abstractC2530d0.V0(), null, 16, null);
        if (c0936h.d()) {
            abstractC2530d0K = e(abstractC2530d0K);
        }
        return new b(abstractC2530d0K, i11, bool2 != null && c0936h.g());
    }

    static /* synthetic */ b c(C0935g c0935g, AbstractC2530d0 abstractC2530d0, Function1 function1, int i10, p0 p0Var, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        return c0935g.b(abstractC2530d0, function1, i10, p0Var, z10, z11);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    private final a d(M0 m10, Function1 function1, int i10, boolean z10) {
        p126ic.S sC;
        p126ic.S sD = null;
        if (p126ic.W.a(m10)) {
            return new a(null, 1);
        }
        if (!(m10 instanceof p126ic.I)) {
            if (!(m10 instanceof AbstractC2530d0)) {
                throw new Ma.n();
            }
            b bVarC = c(this, (AbstractC2530d0) m10, function1, i10, p0.INFLEXIBLE, false, z10, 8, null);
            return new a(bVarC.a() ? L0.d(m10, bVarC.c()) : bVarC.c(), bVarC.b());
        }
        boolean z11 = m10 instanceof InterfaceC2528c0;
        p126ic.I i11 = (p126ic.I) m10;
        b bVarB = b(i11.c1(), function1, i10, p0.FLEXIBLE_LOWER, z11, z10);
        b bVarB2 = b(i11.d1(), function1, i10, p0.FLEXIBLE_UPPER, z11, z10);
        bVarB.b();
        bVarB2.b();
        if (bVarB.c() != null || bVarB2.c() != null) {
            if (bVarB.a() || bVarB2.a()) {
                AbstractC2530d0 abstractC2530d0C = bVarB2.c();
                if (abstractC2530d0C == null) {
                    sC = bVarB.c();
                    p026bb.n.d(sC);
                } else {
                    AbstractC2530d0 abstractC2530d0C2 = bVarB.c();
                    if (abstractC2530d0C2 == null) {
                        abstractC2530d0C2 = abstractC2530d0C;
                    }
                    sC = p126ic.V.e(abstractC2530d0C2, abstractC2530d0C);
                    if (sC == null) {
                        sC = bVarB.c();
                        p026bb.n.d(sC);
                    }
                }
                sD = L0.d(m10, sC);
            } else if (z11) {
                AbstractC2530d0 abstractC2530d0C3 = bVarB.c();
                if (abstractC2530d0C3 == null) {
                    abstractC2530d0C3 = i11.c1();
                }
                AbstractC2530d0 abstractC2530d0C4 = bVarB2.c();
                if (abstractC2530d0C4 == null) {
                    abstractC2530d0C4 = i11.d1();
                }
                sD = new Fb.k(abstractC2530d0C3, abstractC2530d0C4);
            } else {
                AbstractC2530d0 abstractC2530d0C5 = bVarB.c();
                if (abstractC2530d0C5 == null) {
                    abstractC2530d0C5 = i11.c1();
                }
                AbstractC2530d0 abstractC2530d0C6 = bVarB2.c();
                if (abstractC2530d0C6 == null) {
                    abstractC2530d0C6 = i11.d1();
                }
                sD = p126ic.V.e(abstractC2530d0C5, abstractC2530d0C6);
            }
        }
        return new a(sD, bVarB.b());
    }

    private final AbstractC2530d0 e(AbstractC2530d0 abstractC2530d0) {
        return this.f7668a.a() ? AbstractC2538h0.h(abstractC2530d0, true) : new C0938j(abstractC2530d0);
    }

    public final p126ic.S a(p126ic.S s10, Function1 function1, boolean z10) {
        p026bb.n.g(s10, "<this>");
        p026bb.n.g(function1, "qualifiers");
        return d(s10.X0(), function1, 0, z10).b();
    }
}
