package p210oc;

import Na.AbstractC1199u;
import Vb.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.D0;
import p126ic.F0;
import p126ic.G0;
import p126ic.J0;
import p126ic.L;
import p126ic.L0;
import p126ic.M0;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.v0;
import p126ic.w0;
import p196nc.d;
import p209ob.i;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41003a;

        static {
            int[] iArr = new int[N0.values().length];
            try {
                iArr[N0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f41003a = iArr;
        }
    }

    public static final class b extends w0 {
        b() {
        }

        @Override // p126ic.w0
        public B0 k(v0 v0Var) {
            n.g(v0Var, "key");
            Vb.b bVar = v0Var instanceof Vb.b ? (Vb.b) v0Var : null;
            if (bVar == null) {
                return null;
            }
            return bVar.a().a() ? new D0(N0.OUT_VARIANCE, bVar.a().getType()) : bVar.a();
        }
    }

    public static final p210oc.a b(S s10) {
        Object objG;
        n.g(s10, "type");
        if (L.b(s10)) {
            p210oc.a aVarB = b(L.c(s10));
            p210oc.a aVarB2 = b(L.d(s10));
            return new p210oc.a(L0.b(V.e(L.c((S) aVarB.c()), L.d((S) aVarB2.c())), s10), L0.b(V.e(L.c((S) aVarB.d()), L.d((S) aVarB2.d())), s10));
        }
        v0 v0VarU0 = s10.U0();
        if (e.f(s10)) {
            n.e(v0VarU0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            B0 b0A = ((Vb.b) v0VarU0).a();
            S type = b0A.getType();
            n.f(type, "getType(...)");
            S sC = c(type, s10);
            int i10 = a.f41003a[b0A.b().ordinal()];
            if (i10 == 2) {
                return new p210oc.a(sC, d.n(s10).J());
            }
            if (i10 == 3) {
                AbstractC2530d0 abstractC2530d0I = d.n(s10).I();
                n.f(abstractC2530d0I, "getNothingType(...)");
                return new p210oc.a(c(abstractC2530d0I, s10), sC);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + b0A);
        }
        if (s10.S0().isEmpty() || s10.S0().size() != v0VarU0.b().size()) {
            return new p210oc.a(s10, s10);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listS0 = s10.S0();
        List listB = v0VarU0.b();
        n.f(listB, "getParameters(...)");
        for (Pair pair : AbstractC1199u.c1(listS0, listB)) {
            B0 b10 = (B0) pair.getFirst();
            m0 m0Var = (m0) pair.getSecond();
            n.d(m0Var);
            d dVarI = i(b10, m0Var);
            if (b10.a()) {
                arrayList.add(dVarI);
                arrayList2.add(dVarI);
            } else {
                p210oc.a aVarF = f(dVarI);
                d dVar = (d) aVarF.a();
                d dVar2 = (d) aVarF.b();
                arrayList.add(dVar);
                arrayList2.add(dVar2);
            }
        }
        boolean z10 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((d) it.next()).d()) {
                    z10 = true;
                    break;
                }
            }
        }
        if (z10) {
            objG = d.n(s10).I();
            n.f(objG, "getNothingType(...)");
        } else {
            objG = g(s10, arrayList);
        }
        return new p210oc.a(objG, g(s10, arrayList2));
    }

    private static final S c(S s10, S s11) {
        S sQ = J0.q(s10, s11.V0());
        n.f(sQ, "makeNullableIfNeeded(...)");
        return sQ;
    }

    public static final B0 d(B0 b10, boolean z10) {
        if (b10 == null) {
            return null;
        }
        if (!b10.a()) {
            S type = b10.getType();
            n.f(type, "getType(...)");
            if (J0.c(type, p210oc.b.f41002q)) {
                N0 n0B = b10.b();
                n.f(n0B, "getProjectionKind(...)");
                if (n0B == N0.OUT_VARIANCE) {
                    return new D0(n0B, (S) b(type).d());
                }
                return z10 ? new D0(n0B, (S) b(type).c()) : h(b10);
            }
        }
        return b10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean e(M0 m10) {
        n.d(m10);
        return Boolean.valueOf(e.f(m10));
    }

    private static final p210oc.a f(d dVar) {
        p210oc.a aVarB = b(dVar.a());
        S s10 = (S) aVarB.a();
        S s11 = (S) aVarB.b();
        p210oc.a aVarB2 = b(dVar.b());
        return new p210oc.a(new d(dVar.c(), s11, (S) aVarB2.a()), new d(dVar.c(), s10, (S) aVarB2.b()));
    }

    private static final S g(S s10, List list) {
        s10.S0().size();
        list.size();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(j((d) it.next()));
        }
        return F0.e(s10, arrayList, null, null, 6, null);
    }

    private static final B0 h(B0 b10) {
        G0 g0G = G0.g(new b());
        n.f(g0G, "create(...)");
        return g0G.t(b10);
    }

    private static final d i(B0 b10, m0 m0Var) {
        int i10 = a.f41003a[G0.c(m0Var.o(), b10).ordinal()];
        if (i10 == 1) {
            S type = b10.getType();
            n.f(type, "getType(...)");
            S type2 = b10.getType();
            n.f(type2, "getType(...)");
            return new d(m0Var, type, type2);
        }
        if (i10 == 2) {
            S type3 = b10.getType();
            n.f(type3, "getType(...)");
            AbstractC2530d0 abstractC2530d0J = Yb.e.m(m0Var).J();
            n.f(abstractC2530d0J, "getNullableAnyType(...)");
            return new d(m0Var, type3, abstractC2530d0J);
        }
        if (i10 != 3) {
            throw new Ma.n();
        }
        AbstractC2530d0 abstractC2530d0I = Yb.e.m(m0Var).I();
        n.f(abstractC2530d0I, "getNothingType(...)");
        S type4 = b10.getType();
        n.f(type4, "getType(...)");
        return new d(m0Var, abstractC2530d0I, type4);
    }

    private static final B0 j(d dVar) {
        dVar.d();
        if (!n.c(dVar.a(), dVar.b())) {
            N0 n0O = dVar.c().o();
            N0 n10 = N0.IN_VARIANCE;
            if (n0O != n10) {
                if (!i.o0(dVar.a()) || dVar.c().o() == n10) {
                    return i.q0(dVar.b()) ? new D0(k(dVar, n10), dVar.a()) : new D0(k(dVar, N0.OUT_VARIANCE), dVar.b());
                }
                return new D0(k(dVar, N0.OUT_VARIANCE), dVar.b());
            }
        }
        return new D0(dVar.a());
    }

    private static final N0 k(d dVar, N0 n10) {
        return n10 == dVar.c().o() ? N0.INVARIANT : n10;
    }
}
