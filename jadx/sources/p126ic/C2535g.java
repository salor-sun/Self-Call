package p126ic;

import Ma.D;
import Na.AbstractC1199u;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p026bb.n;
import p182mc.b;
import p182mc.d;
import p182mc.g;
import p182mc.h;
import p182mc.i;
import p182mc.j;
import p182mc.l;
import p182mc.m;
import p182mc.p;
import p182mc.q;
import p182mc.r;
import p182mc.t;
import p182mc.v;

/* JADX INFO: renamed from: ic.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2535g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2535g f37870a = new C2535g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f37871b;

    /* JADX INFO: renamed from: ic.g$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f37873b;

        static {
            int[] iArr = new int[v.values().length];
            try {
                iArr[v.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[v.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37872a = iArr;
            int[] iArr2 = new int[u0.b.values().length];
            try {
                iArr2[u0.b.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[u0.b.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[u0.b.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f37873b = iArr2;
        }
    }

    private C2535g() {
    }

    private final List A(u0 u0Var, List list) {
        r rVarJ = u0Var.j();
        if (list.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                l lVarK = rVarJ.K((j) obj);
                int iM = rVarJ.m(lVarK);
                int i10 = 0;
                while (true) {
                    if (i10 >= iM) {
                        arrayList.add(obj);
                        break;
                    }
                    i iVarM0 = rVarJ.m0(rVarJ.y0(lVarK, i10));
                    if ((iVarM0 != null ? rVarJ.g0(iVarM0) : null) != null) {
                        break;
                    }
                    i10++;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return list;
    }

    private final Boolean c(u0 u0Var, j jVar, j jVar2) {
        r rVarJ = u0Var.j();
        if (!rVarJ.J0(jVar) && !rVarJ.J0(jVar2)) {
            return null;
        }
        if (f(rVarJ, jVar) && f(rVarJ, jVar2)) {
            return Boolean.TRUE;
        }
        if (rVarJ.J0(jVar)) {
            if (g(rVarJ, u0Var, jVar, jVar2, false)) {
                return Boolean.TRUE;
            }
        } else if (rVarJ.J0(jVar2) && (e(rVarJ, jVar) || g(rVarJ, u0Var, jVar2, jVar, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    private static final boolean d(r rVar, j jVar) {
        i iVarM0;
        j jVarY;
        return (jVar instanceof d) && (iVarM0 = rVar.m0(rVar.A(rVar.v((d) jVar)))) != null && (jVarY = rVar.Y(iVarM0)) != null && rVar.J0(jVarY);
    }

    private static final boolean e(r rVar, j jVar) {
        p pVarA = rVar.a(jVar);
        if (!(pVarA instanceof h)) {
            return false;
        }
        Collection collectionB = rVar.B(pVarA);
        if ((collectionB instanceof Collection) && collectionB.isEmpty()) {
            return false;
        }
        Iterator it = collectionB.iterator();
        while (it.hasNext()) {
            j jVarE = rVar.e((i) it.next());
            if (jVarE != null && rVar.J0(jVarE)) {
                return true;
            }
        }
        return false;
    }

    private static final boolean f(r rVar, j jVar) {
        return rVar.J0(jVar) || d(rVar, jVar);
    }

    private static final boolean g(r rVar, u0 u0Var, j jVar, j jVar2, boolean z10) {
        u0 u0Var2;
        j jVar3;
        Collection<i> collectionS = rVar.S(jVar);
        if ((collectionS instanceof Collection) && collectionS.isEmpty()) {
            return false;
        }
        for (i iVar : collectionS) {
            if (n.c(rVar.t(iVar), rVar.a(jVar2))) {
                return true;
            }
            if (z10) {
                u0Var2 = u0Var;
                jVar3 = jVar2;
                if (v(f37870a, u0Var2, jVar3, iVar, false, 8, null)) {
                    return true;
                }
            } else {
                u0Var2 = u0Var;
                jVar3 = jVar2;
            }
            u0Var = u0Var2;
            jVar2 = jVar3;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0124  */
    /* JADX WARN: Code duplicated, block: B:82:0x0130  */
    private final Boolean h(u0 u0Var, j jVar, j jVar2) {
        q qVarO;
        r rVarJ = u0Var.j();
        boolean z10 = false;
        if (rVarJ.n(jVar) || rVarJ.n(jVar2)) {
            if (u0Var.n()) {
                return Boolean.TRUE;
            }
            return (!rVarJ.E0(jVar) || rVarJ.E0(jVar2)) ? Boolean.valueOf(C2529d.f37855a.b(rVarJ, rVarJ.d(jVar, false), rVarJ.d(jVar2, false))) : Boolean.FALSE;
        }
        if (rVarJ.v0(jVar) && rVarJ.v0(jVar2)) {
            return Boolean.valueOf(f37870a.r(rVarJ, jVar, jVar2) || u0Var.o());
        }
        if (rVarJ.C0(jVar) || rVarJ.C0(jVar2)) {
            return Boolean.valueOf(u0Var.o());
        }
        d dVarD = rVarJ.D(jVar2);
        i iVarT = dVarD != null ? rVarJ.T(dVarD) : null;
        if (dVarD != null && iVarT != null) {
            if (rVarJ.E0(jVar2)) {
                iVarT = rVarJ.q(iVarT, true);
            } else if (rVarJ.F(jVar2)) {
                iVarT = rVarJ.X(iVarT);
            }
            i iVar = iVarT;
            int i10 = a.f37873b[u0Var.g(jVar, dVarD).ordinal()];
            if (i10 == 1) {
                return Boolean.valueOf(v(f37870a, u0Var, jVar, iVar, false, 8, null));
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new Ma.n();
                }
            } else if (v(f37870a, u0Var, jVar, iVar, false, 8, null)) {
                return Boolean.TRUE;
            }
        }
        p pVarA = rVarJ.a(jVar2);
        if (rVarJ.e0(pVarA)) {
            rVarJ.E0(jVar2);
            Collection collectionB = rVarJ.B(pVarA);
            if ((collectionB instanceof Collection) && collectionB.isEmpty()) {
                z10 = true;
            } else {
                Iterator it = collectionB.iterator();
                while (it.hasNext()) {
                    if (!v(f37870a, u0Var, jVar, (i) it.next(), false, 8, null)) {
                    }
                }
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
        p pVarA2 = rVarJ.a(jVar);
        if (jVar instanceof d) {
            qVarO = f37870a.o(u0Var.j(), jVar2, jVar);
            if (qVarO != null && rVarJ.o(qVarO, rVarJ.a(jVar2))) {
                return Boolean.TRUE;
            }
        } else if (rVarJ.e0(pVarA2)) {
            Collection collectionB2 = rVarJ.B(pVarA2);
            if ((collectionB2 instanceof Collection) && collectionB2.isEmpty()) {
                qVarO = f37870a.o(u0Var.j(), jVar2, jVar);
                if (qVarO != null) {
                    return Boolean.TRUE;
                }
            } else {
                Iterator it2 = collectionB2.iterator();
                while (it2.hasNext()) {
                    if (!(((i) it2.next()) instanceof d)) {
                    }
                }
                qVarO = f37870a.o(u0Var.j(), jVar2, jVar);
                if (qVarO != null) {
                    return Boolean.TRUE;
                }
            }
        }
        return null;
    }

    private final List i(u0 u0Var, j jVar, p pVar) {
        u0.c cVarB0;
        r rVarJ = u0Var.j();
        List listR0 = rVarJ.r0(jVar, pVar);
        if (listR0 != null) {
            return listR0;
        }
        if (!rVarJ.R(pVar) && rVarJ.z0(jVar)) {
            return AbstractC1199u.l();
        }
        if (rVarJ.P(pVar)) {
            if (!rVarJ.p0(rVarJ.a(jVar), pVar)) {
                return AbstractC1199u.l();
            }
            j jVarU = rVarJ.u(jVar, b.FOR_SUBTYPING);
            if (jVarU != null) {
                jVar = jVarU;
            }
            return AbstractC1199u.e(jVar);
        }
        p266sc.j jVar2 = new p266sc.j();
        u0Var.k();
        ArrayDeque arrayDequeH = u0Var.h();
        n.d(arrayDequeH);
        Set setI = u0Var.i();
        n.d(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            j jVar3 = (j) arrayDequeH.pop();
            n.d(jVar3);
            if (setI.add(jVar3)) {
                j jVarU2 = rVarJ.u(jVar3, b.FOR_SUBTYPING);
                if (jVarU2 == null) {
                    jVarU2 = jVar3;
                }
                if (rVarJ.p0(rVarJ.a(jVarU2), pVar)) {
                    jVar2.add(jVarU2);
                    cVarB0 = u0.c.C0491c.f37933a;
                } else {
                    cVarB0 = rVarJ.G(jVarU2) == 0 ? u0.c.b.f37932a : u0Var.j().B0(jVarU2);
                }
                if (n.c(cVarB0, u0.c.C0491c.f37933a)) {
                    cVarB0 = null;
                }
                if (cVarB0 != null) {
                    r rVarJ2 = u0Var.j();
                    Iterator it = rVarJ2.B(rVarJ2.a(jVar3)).iterator();
                    while (it.hasNext()) {
                        arrayDequeH.add(cVarB0.a(u0Var, (i) it.next()));
                    }
                }
            }
        }
        u0Var.e();
        return jVar2;
    }

    private final List j(u0 u0Var, j jVar, p pVar) {
        return A(u0Var, i(u0Var, jVar, pVar));
    }

    private final boolean k(u0 u0Var, i iVar, i iVar2, boolean z10) {
        r rVarJ = u0Var.j();
        i iVarP = u0Var.p(u0Var.q(iVar));
        i iVarP2 = u0Var.p(u0Var.q(iVar2));
        if (u0Var.m() && rVarJ.W(iVarP) && rVarJ.d0(iVarP2)) {
            C2535g c2535g = f37870a;
            g gVarG0 = rVarJ.g0(iVarP);
            n.d(gVarG0);
            j jVarH = rVarJ.h(gVarG0);
            j jVarE = rVarJ.e(iVarP2);
            n.d(jVarE);
            return c2535g.k(u0Var, jVarH, rVarJ.x(jVarE), z10);
        }
        C2535g c2535g2 = f37870a;
        Boolean boolH = c2535g2.h(u0Var, rVarJ.c0(iVarP), rVarJ.Y(iVarP2));
        if (boolH == null) {
            Boolean boolC = u0Var.c(iVarP, iVarP2, z10);
            return boolC != null ? boolC.booleanValue() : c2535g2.w(u0Var, rVarJ.c0(iVarP), rVarJ.Y(iVarP2));
        }
        boolean zBooleanValue = boolH.booleanValue();
        u0Var.c(iVarP, iVarP2, z10);
        return zBooleanValue;
    }

    private final q o(r rVar, i iVar, i iVar2) {
        i iVarM0;
        int iG = rVar.G(iVar);
        int i10 = 0;
        while (true) {
            if (i10 >= iG) {
                return null;
            }
            m mVarA0 = rVar.A0(iVar, i10);
            m mVar = rVar.b(mVarA0) ? null : mVarA0;
            if (mVar != null && (iVarM0 = rVar.m0(mVar)) != null) {
                boolean z10 = rVar.i0(rVar.c0(iVarM0)) && rVar.i0(rVar.c0(iVar2));
                if (n.c(iVarM0, iVar2) || (z10 && n.c(rVar.t(iVarM0), rVar.t(iVar2)))) {
                    return rVar.F0(rVar.t(iVar), i10);
                }
                q qVarO = o(rVar, iVarM0, iVar2);
                if (qVarO != null) {
                    return qVarO;
                }
            }
            i10++;
        }
    }

    private final boolean p(u0 u0Var, j jVar) {
        r rVarJ = u0Var.j();
        p pVarA = rVarJ.a(jVar);
        if (rVarJ.R(pVarA)) {
            return rVarJ.O(pVarA);
        }
        if (rVarJ.O(rVarJ.a(jVar))) {
            return true;
        }
        u0Var.k();
        ArrayDeque arrayDequeH = u0Var.h();
        n.d(arrayDequeH);
        Set setI = u0Var.i();
        n.d(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            j jVar2 = (j) arrayDequeH.pop();
            n.d(jVar2);
            if (setI.add(jVar2)) {
                u0.c cVar = rVarJ.z0(jVar2) ? u0.c.C0491c.f37933a : u0.c.b.f37932a;
                if (n.c(cVar, u0.c.C0491c.f37933a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    r rVarJ2 = u0Var.j();
                    Iterator it = rVarJ2.B(rVarJ2.a(jVar2)).iterator();
                    while (it.hasNext()) {
                        j jVarA = cVar.a(u0Var, (i) it.next());
                        if (rVarJ.O(rVarJ.a(jVarA))) {
                            u0Var.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        u0Var.e();
        return false;
    }

    private final boolean q(r rVar, i iVar) {
        return (!rVar.y(rVar.t(iVar)) || rVar.N(iVar) || rVar.d0(iVar) || rVar.j0(iVar) || rVar.w0(iVar)) ? false : true;
    }

    private final boolean r(r rVar, j jVar, j jVar2) {
        if (rVar.a(jVar) != rVar.a(jVar2)) {
            return false;
        }
        if (rVar.F(jVar) || !rVar.F(jVar2)) {
            return !rVar.E0(jVar) || rVar.E0(jVar2);
        }
        return false;
    }

    public static /* synthetic */ boolean v(C2535g c2535g, u0 u0Var, i iVar, i iVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return c2535g.u(u0Var, iVar, iVar2, z10);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    private final boolean w(u0 u0Var, j jVar, j jVar2) {
        Collection<j> arrayList;
        j jVarE;
        boolean z10;
        i iVarM0;
        r rVarJ = u0Var.j();
        if (f37871b) {
            if (!rVarJ.c(jVar) && !rVarJ.e0(rVarJ.a(jVar))) {
                u0Var.l(jVar);
            }
            if (!rVarJ.c(jVar2)) {
                u0Var.l(jVar2);
            }
        }
        boolean z11 = false;
        if (!C2527c.f37854a.d(u0Var, jVar, jVar2)) {
            return false;
        }
        C2535g c2535g = f37870a;
        Boolean boolC = c2535g.c(u0Var, jVar, jVar2);
        if (boolC != null) {
            boolean zBooleanValue = boolC.booleanValue();
            u0.d(u0Var, jVar, jVar2, false, 4, null);
            return zBooleanValue;
        }
        p pVarA = rVarJ.a(jVar2);
        boolean z12 = true;
        if ((rVarJ.p0(rVarJ.a(jVar), pVarA) && rVarJ.M(pVarA) == 0) || rVarJ.I0(rVarJ.a(jVar2))) {
            return true;
        }
        List<j> listN = c2535g.n(u0Var, jVar, pVarA);
        int i10 = 10;
        if (listN.size() > 1) {
            r rVarJ2 = u0Var.j();
            t tVar = rVarJ2 instanceof t ? (t) rVarJ2 : null;
            if (tVar == null || !tVar.L()) {
                arrayList = new ArrayList(AbstractC1199u.w(listN, 10));
                for (j jVar3 : listN) {
                    jVarE = rVarJ.e(u0Var.p(jVar3));
                    if (jVarE == null) {
                        jVar3 = jVarE;
                    }
                    arrayList.add(jVar3);
                }
            } else {
                arrayList = new LinkedHashSet();
                for (j jVar4 : listN) {
                    j jVarE2 = rVarJ.e(u0Var.p(jVar4));
                    if (jVarE2 != null) {
                        jVar4 = jVarE2;
                    }
                    arrayList.add(jVar4);
                }
            }
        } else {
            arrayList = new ArrayList(AbstractC1199u.w(listN, 10));
            while (r4.hasNext()) {
                jVarE = rVarJ.e(u0Var.p(jVar3));
                if (jVarE == null) {
                    jVar3 = jVarE;
                }
                arrayList.add(jVar3);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return f37870a.p(u0Var, jVar);
        }
        if (size == 1) {
            return f37870a.s(u0Var, rVarJ.K((j) AbstractC1199u.i0(arrayList)), jVar2);
        }
        p182mc.a aVar = new p182mc.a(rVarJ.M(pVarA));
        int iM = rVarJ.M(pVarA);
        int i11 = 0;
        boolean z13 = false;
        while (i11 < iM) {
            z13 = (z13 || rVarJ.q0(rVarJ.F0(pVarA, i11)) != v.OUT) ? z12 : z11;
            if (z13) {
                z10 = z12;
            } else {
                ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, i10));
                for (j jVar5 : arrayList) {
                    boolean z14 = z12;
                    m mVarU0 = rVarJ.u0(jVar5, i11);
                    if (mVarU0 != null) {
                        if (rVarJ.w(mVarU0) != v.INV) {
                            mVarU0 = null;
                        }
                        if (mVarU0 != null && (iVarM0 = rVarJ.m0(mVarU0)) != null) {
                            arrayList2.add(iVarM0);
                            z12 = z14;
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + jVar5 + ", subType: " + jVar + ", superType: " + jVar2).toString());
                }
                z10 = z12;
                aVar.add(rVarJ.r(rVarJ.H(arrayList2)));
            }
            i11++;
            z12 = z10;
            z11 = false;
            i10 = 10;
        }
        return (z13 || !f37870a.s(u0Var, aVar, jVar2)) ? u0Var.r(new C2531e(arrayList, u0Var, rVarJ, jVar2)) : z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D x(Collection collection, u0 u0Var, r rVar, j jVar, u0.a aVar) {
        n.g(aVar, "$this$runForkingPoint");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            aVar.a(new C2533f(u0Var, rVar, (j) it.next(), jVar));
        }
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(u0 u0Var, r rVar, j jVar, j jVar2) {
        return f37870a.s(u0Var, rVar.K(jVar), jVar2);
    }

    private final boolean z(r rVar, i iVar, i iVar2, p pVar) {
        j jVarE = rVar.e(iVar);
        if (jVarE instanceof d) {
            d dVar = (d) jVarE;
            if (rVar.n0(dVar) || !rVar.b(rVar.A(rVar.v(dVar))) || rVar.I(dVar) != b.FOR_SUBTYPING) {
                return false;
            }
            rVar.t(iVar2);
        }
        return false;
    }

    public final v l(v vVar, v vVar2) {
        n.g(vVar, "declared");
        n.g(vVar2, "useSite");
        v vVar3 = v.INV;
        if (vVar == vVar3) {
            return vVar2;
        }
        if (vVar2 == vVar3 || vVar == vVar2) {
            return vVar;
        }
        return null;
    }

    public final boolean m(u0 u0Var, i iVar, i iVar2) {
        n.g(u0Var, "state");
        n.g(iVar, "a");
        n.g(iVar2, "b");
        r rVarJ = u0Var.j();
        if (iVar == iVar2) {
            return true;
        }
        C2535g c2535g = f37870a;
        if (c2535g.q(rVarJ, iVar) && c2535g.q(rVarJ, iVar2)) {
            i iVarP = u0Var.p(u0Var.q(iVar));
            i iVarP2 = u0Var.p(u0Var.q(iVar2));
            j jVarC0 = rVarJ.c0(iVarP);
            if (!rVarJ.p0(rVarJ.t(iVarP), rVarJ.t(iVarP2))) {
                return false;
            }
            if (rVarJ.G(jVarC0) == 0) {
                return rVarJ.f0(iVarP) || rVarJ.f0(iVarP2) || rVarJ.E0(jVarC0) == rVarJ.E0(rVarJ.c0(iVarP2));
            }
        }
        return v(c2535g, u0Var, iVar, iVar2, false, 8, null) && v(c2535g, u0Var, iVar2, iVar, false, 8, null);
    }

    public final List n(u0 u0Var, j jVar, p pVar) {
        u0.c cVar;
        n.g(u0Var, "state");
        n.g(jVar, "subType");
        n.g(pVar, "superConstructor");
        r rVarJ = u0Var.j();
        if (rVarJ.z0(jVar)) {
            return f37870a.j(u0Var, jVar, pVar);
        }
        if (!rVarJ.R(pVar) && !rVarJ.x0(pVar)) {
            return f37870a.i(u0Var, jVar, pVar);
        }
        p266sc.j<j> jVar2 = new p266sc.j();
        u0Var.k();
        ArrayDeque arrayDequeH = u0Var.h();
        n.d(arrayDequeH);
        Set setI = u0Var.i();
        n.d(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            j jVar3 = (j) arrayDequeH.pop();
            n.d(jVar3);
            if (setI.add(jVar3)) {
                if (rVarJ.z0(jVar3)) {
                    jVar2.add(jVar3);
                    cVar = u0.c.C0491c.f37933a;
                } else {
                    cVar = u0.c.b.f37932a;
                }
                if (n.c(cVar, u0.c.C0491c.f37933a)) {
                    cVar = null;
                }
                if (cVar != null) {
                    r rVarJ2 = u0Var.j();
                    Iterator it = rVarJ2.B(rVarJ2.a(jVar3)).iterator();
                    while (it.hasNext()) {
                        arrayDequeH.add(cVar.a(u0Var, (i) it.next()));
                    }
                }
            }
        }
        u0Var.e();
        ArrayList arrayList = new ArrayList();
        for (j jVar4 : jVar2) {
            C2535g c2535g = f37870a;
            n.d(jVar4);
            AbstractC1199u.B(arrayList, c2535g.j(u0Var, jVar4, pVar));
        }
        return arrayList;
    }

    public final boolean s(u0 u0Var, l lVar, j jVar) {
        boolean zM;
        u0 u0Var2 = u0Var;
        n.g(u0Var2, "<this>");
        n.g(lVar, "capturedSubArguments");
        n.g(jVar, "superType");
        r rVarJ = u0Var2.j();
        p pVarA = rVarJ.a(jVar);
        int iM = rVarJ.m(lVar);
        int iM2 = rVarJ.M(pVarA);
        if (iM != iM2 || iM != rVarJ.G(jVar)) {
            return false;
        }
        for (int i10 = 0; i10 < iM2; i10++) {
            m mVarA0 = rVarJ.A0(jVar, i10);
            i iVarM0 = rVarJ.m0(mVarA0);
            if (iVarM0 != null) {
                m mVarY0 = rVarJ.y0(lVar, i10);
                rVarJ.w(mVarY0);
                v vVar = v.INV;
                i iVarM1 = rVarJ.m0(mVarY0);
                n.d(iVarM1);
                C2535g c2535g = f37870a;
                v vVarL = c2535g.l(rVarJ.q0(rVarJ.F0(pVarA, i10)), rVarJ.w(mVarA0));
                if (vVarL == null) {
                    return u0Var2.n();
                }
                if (vVarL != vVar || (!c2535g.z(rVarJ, iVarM1, iVarM0, pVarA) && !c2535g.z(rVarJ, iVarM0, iVarM1, pVarA))) {
                    if (u0Var2.f37922h > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + iVarM1).toString());
                    }
                    u0Var2.f37922h++;
                    int i11 = a.f37872a[vVarL.ordinal()];
                    if (i11 == 1) {
                        zM = c2535g.m(u0Var2, iVarM1, iVarM0);
                    } else if (i11 == 2) {
                        u0Var2 = u0Var;
                        zM = v(c2535g, u0Var2, iVarM1, iVarM0, false, 8, null);
                    } else {
                        if (i11 != 3) {
                            throw new Ma.n();
                        }
                        zM = v(c2535g, u0Var2, iVarM0, iVarM1, false, 8, null);
                        u0Var2 = u0Var;
                    }
                    u0Var2.f37922h--;
                    if (!zM) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean t(u0 u0Var, i iVar, i iVar2) {
        n.g(u0Var, "state");
        n.g(iVar, "subType");
        n.g(iVar2, "superType");
        return v(this, u0Var, iVar, iVar2, false, 8, null);
    }

    public final boolean u(u0 u0Var, i iVar, i iVar2, boolean z10) {
        n.g(u0Var, "state");
        n.g(iVar, "subType");
        n.g(iVar2, "superType");
        if (iVar == iVar2) {
            return true;
        }
        if (u0Var.f(iVar, iVar2)) {
            return k(u0Var, iVar, iVar2, z10);
        }
        return false;
    }
}
