package Ib;

import Ab.AbstractC0629b;
import Ab.EnumC0630c;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Ib.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0932d {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ib.d$a */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p182mc.i f7657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Ab.E f7658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p182mc.q f7659c;

        public a(p182mc.i iVar, Ab.E e10, p182mc.q qVar) {
            this.f7657a = iVar;
            this.f7658b = e10;
            this.f7659c = qVar;
        }

        public final Ab.E a() {
            return this.f7658b;
        }

        public final p182mc.i b() {
            return this.f7657a;
        }

        public final p182mc.q c() {
            return this.f7659c;
        }
    }

    private final C0940l G(C0940l c0940l, C0940l c0940l2) {
        if (c0940l == null) {
            return c0940l2;
        }
        return (c0940l2 != null && ((c0940l.d() && !c0940l2.d()) || ((c0940l.d() || !c0940l2.d()) && (c0940l.c().compareTo(c0940l2.c()) < 0 || c0940l.c().compareTo(c0940l2.c()) <= 0)))) ? c0940l2 : c0940l;
    }

    private final List H(p182mc.i iVar) {
        return j(new a(iVar, f(iVar, r()), null), new C0931c(this, A()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable I(AbstractC0932d abstractC0932d, p182mc.r rVar, a aVar) {
        p182mc.i iVarB;
        p182mc.p pVarT;
        List listI;
        p182mc.i iVarB2;
        p026bb.n.g(aVar, "it");
        if ((abstractC0932d.z() && (iVarB2 = aVar.b()) != null && rVar.l0(iVarB2)) || (iVarB = aVar.b()) == null || (pVarT = rVar.t(iVarB)) == null || (listI = rVar.i(pVarT)) == null) {
            return null;
        }
        List listL = rVar.l(aVar.b());
        Iterator it = listI.iterator();
        Iterator it2 = listL.iterator();
        ArrayList arrayList = new ArrayList(Math.min(AbstractC1199u.w(listI, 10), AbstractC1199u.w(listL, 10)));
        while (it.hasNext() && it2.hasNext()) {
            p182mc.q qVar = (p182mc.q) it.next();
            p182mc.i iVarM0 = rVar.m0((p182mc.m) it2.next());
            arrayList.add(iVarM0 == null ? new a(null, aVar.a(), qVar) : new a(iVarM0, abstractC0932d.f(iVarM0, aVar.a()), qVar));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0936h e(r0 r0Var, C0936h[] c0936hArr, int i10) {
        Map mapB;
        C0936h c0936h;
        if (r0Var == null || (mapB = r0Var.b()) == null || (c0936h = (C0936h) mapB.get(Integer.valueOf(i10))) == null) {
            return (i10 < 0 || i10 >= c0936hArr.length) ? C0936h.f7678e.a() : c0936hArr[i10];
        }
        return c0936h;
    }

    private final Ab.E f(p182mc.i iVar, Ab.E e10) {
        return m().d(e10, n(iVar));
    }

    private final C0936h g(p182mc.i iVar) {
        EnumC0939k enumC0939kY;
        EnumC0939k enumC0939kY2 = y(iVar);
        EnumC0937i enumC0937i = null;
        if (enumC0939kY2 == null) {
            p182mc.i iVarV = v(iVar);
            enumC0939kY = iVarV != null ? y(iVarV) : null;
        } else {
            enumC0939kY = enumC0939kY2;
        }
        p182mc.r rVarA = A();
        p237qb.c cVar = p237qb.c.f42196a;
        if (cVar.l(x(rVarA.c0(iVar)))) {
            enumC0937i = EnumC0937i.READ_ONLY;
        } else if (cVar.k(x(rVarA.Y(iVar)))) {
            enumC0937i = EnumC0937i.MUTABLE;
        }
        return new C0936h(enumC0939kY, enumC0937i, A().d0(iVar) || F(iVar), enumC0939kY != enumC0939kY2);
    }

    private final C0936h h(a aVar) {
        Iterable iterableL;
        C0940l c0940lO;
        p182mc.i iVarB;
        p182mc.p pVarT;
        if (aVar.b() == null) {
            p182mc.r rVarA = A();
            p182mc.q qVarC = aVar.c();
            if ((qVarC != null ? rVarA.q0(qVarC) : null) == p182mc.v.IN) {
                return C0936h.f7678e.a();
            }
        }
        boolean z10 = false;
        boolean z11 = aVar.c() == null;
        p182mc.i iVarB2 = aVar.b();
        if (iVarB2 == null || (iterableL = n(iVarB2)) == null) {
            iterableL = AbstractC1199u.l();
        }
        p182mc.r rVarA2 = A();
        p182mc.i iVarB3 = aVar.b();
        p182mc.q qVarH0 = (iVarB3 == null || (pVarT = rVarA2.t(iVarB3)) == null) ? null : rVarA2.h0(pVarT);
        boolean z12 = q() == EnumC0630c.TYPE_PARAMETER_BOUNDS;
        if (z11) {
            if (z12 || !u() || (iVarB = aVar.b()) == null || !B(iVarB)) {
                iterableL = AbstractC1199u.D0(p(), iterableL);
            } else {
                Iterable iterableP = p();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterableP) {
                    if (!m().p(obj)) {
                        arrayList.add(obj);
                    }
                }
                iterableL = AbstractC1199u.F0(arrayList, iterableL);
            }
        }
        EnumC0937i enumC0937iG = m().g(iterableL);
        C0940l c0940lH = m().h(iterableL, new C0929a(this, aVar));
        if (c0940lH != null) {
            EnumC0939k enumC0939kC = c0940lH.c();
            if (c0940lH.c() == EnumC0939k.NOT_NULL && qVarH0 != null) {
                z10 = true;
            }
            return new C0936h(enumC0939kC, enumC0937iG, z10, c0940lH.d());
        }
        EnumC0630c enumC0630cQ = (z11 || z12) ? q() : EnumC0630c.TYPE_USE;
        Ab.E eA = aVar.a();
        Ab.w wVarA = eA != null ? eA.a(enumC0630cQ) : null;
        C0940l c0940lO2 = qVarH0 != null ? o(qVarH0) : null;
        C0940l c0940lT = t(c0940lO2, wVarA);
        boolean z13 = (c0940lO2 != null ? c0940lO2.c() : null) == EnumC0939k.NOT_NULL || !(qVarH0 == null || wVarA == null || !wVarA.c());
        p182mc.q qVarC2 = aVar.c();
        if (qVarC2 == null || (c0940lO = o(qVarC2)) == null) {
            c0940lO = null;
        } else if (c0940lO.c() == EnumC0939k.NULLABLE) {
            c0940lO = C0940l.b(c0940lO, EnumC0939k.FORCE_FLEXIBILITY, false, 2, null);
        }
        C0940l c0940lG = G(c0940lO, c0940lT);
        EnumC0939k enumC0939kC2 = c0940lG != null ? c0940lG.c() : null;
        if (c0940lG != null && c0940lG.d()) {
            z10 = true;
        }
        return new C0936h(enumC0939kC2, enumC0937iG, z13, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(AbstractC0932d abstractC0932d, a aVar, Object obj) {
        p026bb.n.g(obj, "$this$extractNullability");
        return abstractC0932d.l(obj, aVar.b());
    }

    private final List j(Object obj, Function1 function1) {
        ArrayList arrayList = new ArrayList(1);
        k(obj, arrayList, function1);
        return arrayList;
    }

    private final void k(Object obj, List list, Function1 function1) {
        list.add(obj);
        Iterable iterable = (Iterable) function1.c(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                k(it.next(), list, function1);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:60:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:1: B:30:0x005e->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[LOOP:3: B:45:0x009c->B:70:?, LOOP_END, SYNTHETIC] */
    private final C0940l o(p182mc.q qVar) {
        List arrayList;
        Iterator it;
        EnumC0939k enumC0939k;
        boolean z10;
        Iterator it2;
        Iterator it3;
        p182mc.i iVarV;
        p182mc.r rVarA = A();
        C0940l c0940l = null;
        if (!E(qVar)) {
            return null;
        }
        List listQ = rVarA.Q(qVar);
        if (listQ == null || !listQ.isEmpty()) {
            Iterator it4 = listQ.iterator();
            while (it4.hasNext()) {
                if (!rVarA.n((p182mc.i) it4.next())) {
                    if (listQ != null && listQ.isEmpty()) {
                        if (listQ != null) {
                            it2 = listQ.iterator();
                            while (it2.hasNext()) {
                                if (v((p182mc.i) it2.next()) != null) {
                                    arrayList = new ArrayList();
                                    it3 = listQ.iterator();
                                    while (it3.hasNext()) {
                                        iVarV = v((p182mc.i) it3.next());
                                        if (iVarV != null) {
                                            arrayList.add(iVarV);
                                        }
                                    }
                                    if (arrayList != null) {
                                        it = arrayList.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                enumC0939k = EnumC0939k.NULLABLE;
                                                break;
                                            }
                                            if (!rVarA.U((p182mc.i) it.next())) {
                                                enumC0939k = EnumC0939k.NOT_NULL;
                                                break;
                                            }
                                        }
                                    } else {
                                        it = arrayList.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                enumC0939k = EnumC0939k.NULLABLE;
                                                break;
                                            }
                                            if (!rVarA.U((p182mc.i) it.next())) {
                                                enumC0939k = EnumC0939k.NOT_NULL;
                                                break;
                                            }
                                        }
                                    }
                                    if (arrayList != listQ) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    c0940l = new C0940l(enumC0939k, z10);
                                    break;
                                }
                            }
                            break;
                            break;
                        }
                        it2 = listQ.iterator();
                        while (it2.hasNext()) {
                            if (v((p182mc.i) it2.next()) != null) {
                                arrayList = new ArrayList();
                                it3 = listQ.iterator();
                                while (it3.hasNext()) {
                                    iVarV = v((p182mc.i) it3.next());
                                    if (iVarV != null) {
                                        arrayList.add(iVarV);
                                    }
                                }
                                if (arrayList != null) {
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            enumC0939k = EnumC0939k.NULLABLE;
                                            break;
                                        }
                                        if (!rVarA.U((p182mc.i) it.next())) {
                                            enumC0939k = EnumC0939k.NOT_NULL;
                                            break;
                                        }
                                    }
                                } else {
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            enumC0939k = EnumC0939k.NULLABLE;
                                            break;
                                        }
                                        if (!rVarA.U((p182mc.i) it.next())) {
                                            enumC0939k = EnumC0939k.NOT_NULL;
                                            break;
                                        }
                                    }
                                }
                                if (arrayList != listQ) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                c0940l = new C0940l(enumC0939k, z10);
                                break;
                            }
                        }
                        break;
                        break;
                    }
                    Iterator it5 = listQ.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            if (listQ != null && listQ.isEmpty()) {
                                break;
                            }
                            it2 = listQ.iterator();
                            while (it2.hasNext()) {
                                if (v((p182mc.i) it2.next()) != null) {
                                    arrayList = new ArrayList();
                                    it3 = listQ.iterator();
                                    while (it3.hasNext()) {
                                        iVarV = v((p182mc.i) it3.next());
                                        if (iVarV != null) {
                                            arrayList.add(iVarV);
                                        }
                                    }
                                }
                            }
                            break;
                        }
                        if (y((p182mc.i) it5.next()) != null) {
                            arrayList = listQ;
                        }
                        if (arrayList != null || !arrayList.isEmpty()) {
                            it = arrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    enumC0939k = EnumC0939k.NULLABLE;
                                    break;
                                }
                                if (!rVarA.U((p182mc.i) it.next())) {
                                    enumC0939k = EnumC0939k.NOT_NULL;
                                    break;
                                }
                            }
                        } else {
                            enumC0939k = EnumC0939k.NULLABLE;
                            break;
                        }
                        if (arrayList != listQ) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        c0940l = new C0940l(enumC0939k, z10);
                        break;
                    }
                }
            }
        }
        return c0940l;
    }

    private final EnumC0939k y(p182mc.i iVar) {
        p182mc.r rVarA = A();
        if (rVarA.E0(rVarA.c0(iVar))) {
            return EnumC0939k.NULLABLE;
        }
        if (rVarA.E0(rVarA.Y(iVar))) {
            return null;
        }
        return EnumC0939k.NOT_NULL;
    }

    public abstract p182mc.r A();

    public abstract boolean B(p182mc.i iVar);

    public abstract boolean C();

    public abstract boolean D(p182mc.i iVar, p182mc.i iVar2);

    public abstract boolean E(p182mc.q qVar);

    public abstract boolean F(p182mc.i iVar);

    public final Function1 d(p182mc.i iVar, Iterable iterable, r0 r0Var, boolean z10) {
        int size;
        p182mc.i iVarB;
        p026bb.n.g(iVar, "<this>");
        p026bb.n.g(iterable, "overrides");
        List listH = H(iVar);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(H((p182mc.i) it.next()));
        }
        if (w()) {
            size = 1;
        } else {
            if (C() && (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty())) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!D(iVar, (p182mc.i) it2.next())) {
                            size = 1;
                        }
                    }
                }
            }
            size = listH.size();
        }
        C0936h[] c0936hArr = new C0936h[size];
        int i10 = 0;
        while (i10 < size) {
            C0936h c0936hH = h((a) listH.get(i10));
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                a aVar = (a) AbstractC1199u.m0((List) it3.next(), i10);
                C0936h c0936hG = (aVar == null || (iVarB = aVar.b()) == null) ? null : g(iVarB);
                if (c0936hG != null) {
                    arrayList2.add(c0936hG);
                }
            }
            c0936hArr[i10] = t0.a(c0936hH, arrayList2, i10 == 0 && C(), i10 == 0 && s(), z10);
            i10++;
        }
        return new C0930b(r0Var, c0936hArr);
    }

    public abstract boolean l(Object obj, p182mc.i iVar);

    public abstract AbstractC0629b m();

    public abstract Iterable n(p182mc.i iVar);

    public abstract Iterable p();

    public abstract EnumC0630c q();

    public abstract Ab.E r();

    public abstract boolean s();

    protected abstract C0940l t(C0940l c0940l, Ab.w wVar);

    public abstract boolean u();

    public abstract p182mc.i v(p182mc.i iVar);

    public boolean w() {
        return false;
    }

    public abstract Qb.d x(p182mc.i iVar);

    public abstract boolean z();
}
