package N8;

import M8.C1101i1;
import M8.T;
import M8.U;
import Na.AbstractC1199u;
import com.android.billingclient.api.AbstractC1991a;
import com.android.billingclient.api.C1995e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import p327x3.A;
import p327x3.B;
import p327x3.D;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {

    static final class a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f11557t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f11558u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f11559v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f11560w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f11561x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        /* synthetic */ Object f11562y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f11563z;

        a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f11562y = obj;
            this.f11563z |= Integer.MIN_VALUE;
            return r.m(null, null, false, this);
        }
    }

    public static final void d(AbstractC1991a abstractC1991a, final String str, List list, final Map map, Function1 function1) {
        final Function1 function2;
        p026bb.n.g(str, "productType");
        p026bb.n.g(list, "skus");
        p026bb.n.g(map, "basePlanIdsBySku");
        p026bb.n.g(function1, "onResult");
        final Set setY0 = AbstractC1199u.Y0(list);
        if (abstractC1991a == null || setY0.isEmpty()) {
            function1.c(AbstractC1199u.l());
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        D dA = D.b().b(str).a();
        p026bb.n.f(dA, "build(...)");
        try {
            function2 = function1;
            try {
                abstractC1991a.i(dA, new B() { // from class: N8.q
                    @Override // p327x3.B
                    public final void a(C1995e c1995e, List list2) {
                        r.e(atomicBoolean, function2, setY0, str, map, c1995e, list2);
                    }
                });
            } catch (Exception unused) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    function2.c(AbstractC1199u.l());
                }
            }
        } catch (Exception unused2) {
            function2 = function1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(AtomicBoolean atomicBoolean, Function1 function1, Set set, String str, Map map, C1995e c1995e, List list) {
        C1101i1 c1101i1H;
        Object next;
        p026bb.n.g(c1995e, "result");
        p026bb.n.g(list, "purchaseList");
        if (atomicBoolean.compareAndSet(false, true)) {
            if (c1995e.c() != 0) {
                function1.c(AbstractC1199u.l());
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                A a10 = (A) it.next();
                List listG = a10.g();
                p026bb.n.f(listG, "getProducts(...)");
                Iterator it2 = listG.iterator();
                do {
                    c1101i1H = null;
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!set.contains((String) next));
                String str2 = (String) next;
                if (str2 != null) {
                    P8.a aVar = P8.a.f12867a;
                    p026bb.n.d(a10);
                    c1101i1H = aVar.h(a10, str, (String) map.get(str2));
                }
                if (c1101i1H != null) {
                    arrayList.add(c1101i1H);
                }
            }
            function1.c(arrayList);
        }
    }

    public static final Object f(AbstractC1991a abstractC1991a, v vVar, h hVar, List list, String str, Qa.e eVar) throws T.o {
        if (abstractC1991a == null) {
            throw T.o.f10020w;
        }
        if (abstractC1991a.e()) {
            return vVar.g(abstractC1991a, list, str, hVar, eVar);
        }
        throw T.o.f10020w;
    }

    public static final Object g(AbstractC1991a abstractC1991a, v vVar, h hVar, List list, String str, Qa.e eVar) throws T.o {
        if (abstractC1991a == null) {
            throw T.o.f10020w;
        }
        if (abstractC1991a.e()) {
            return vVar.h(abstractC1991a, list, str, hVar, eVar);
        }
        throw T.o.f10020w;
    }

    public static final Object h(final AbstractC1991a abstractC1991a, h hVar, final String str, boolean z10, Qa.e eVar) throws T.o {
        if (abstractC1991a == null) {
            throw T.o.f10020w;
        }
        if (!abstractC1991a.e()) {
            throw T.o.f10020w;
        }
        D.a aVarB = D.b().b(str);
        p026bb.n.f(aVarB, "setProductType(...)");
        if (p026bb.n.c(str, "subs") && z10) {
            try {
                Ma.q.a aVar = Ma.q.f10928r;
                Ma.q.b(aVarB.getClass().getMethod("setIncludeSuspended", Boolean.TYPE).invoke(aVarB, Sa.b.a(true)));
            } catch (Throwable th) {
                Ma.q.a aVar2 = Ma.q.f10928r;
                Ma.q.b(Ma.r.a(th));
            }
        }
        final D dA = aVarB.a();
        p026bb.n.f(dA, "build(...)");
        return hVar.f(abstractC1991a, new Function1() { // from class: N8.o
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return r.j(abstractC1991a, dA, str, (f) obj);
            }
        }, eVar);
    }

    public static /* synthetic */ Object i(AbstractC1991a abstractC1991a, h hVar, String str, boolean z10, Qa.e eVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return h(abstractC1991a, hVar, str, z10, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D j(AbstractC1991a abstractC1991a, D d10, final String str, final f fVar) {
        p026bb.n.g(fVar, "operation");
        abstractC1991a.i(d10, new B() { // from class: N8.p
            @Override // p327x3.B
            public final void a(C1995e c1995e, List list) {
                r.k(fVar, str, c1995e, list);
            }
        });
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(f fVar, String str, C1995e c1995e, List list) {
        p026bb.n.g(c1995e, "result");
        p026bb.n.g(list, "purchaseList");
        if (c1995e.c() != 0) {
            f.d(fVar, U.c(c1995e), null, 2, null);
            return;
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A a10 = (A) it.next();
            P8.a aVar = P8.a.f12867a;
            p026bb.n.d(a10);
            arrayList.add(aVar.h(a10, str, null));
        }
        f.g(fVar, arrayList, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    public static final String l(List list, String str) {
        String strA;
        Object next;
        p026bb.n.g(list, "offers");
        if (str != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!p026bb.n.c(((x) next).b(), str));
            x xVar = (x) next;
            if (xVar != null) {
                strA = xVar.a();
            } else {
                strA = null;
            }
        } else {
            strA = null;
        }
        if (strA != null) {
            return strA;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String strA2 = ((x) it2.next()).a();
            if (strA2 == null || p308vc.q.i0(strA2)) {
                strA2 = null;
            }
            if (strA2 != null) {
                arrayList.add(strA2);
            }
        }
        return (String) AbstractC1199u.K0(AbstractC1199u.c0(arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object m(AbstractC1991a abstractC1991a, h hVar, boolean z10, Qa.e eVar) throws T.o {
        a aVar;
        AbstractC1991a abstractC1991a2;
        h hVar2;
        List list;
        Collection collection;
        Collection collection2;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f11563z;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f11563z = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        a aVar2 = aVar;
        Object objH = aVar2.f11562y;
        Object objE = Ra.b.e();
        int i11 = aVar2.f11563z;
        if (i11 != 0) {
            if (i11 == 1) {
                z10 = aVar2.f11561x;
                collection = (Collection) aVar2.f11560w;
                list = (List) aVar2.f11559v;
                h hVar3 = (h) aVar2.f11558u;
                AbstractC1991a abstractC1991a3 = (AbstractC1991a) aVar2.f11557t;
                Ma.r.b(objH);
                hVar2 = hVar3;
                abstractC1991a2 = abstractC1991a3;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                collection2 = (Collection) aVar2.f11560w;
                list = (List) aVar2.f11559v;
                Ma.r.b(objH);
            }
            AbstractC1199u.B(collection2, (Iterable) objH);
            return list;
        }
        Ma.r.b(objH);
        if (abstractC1991a == null || !abstractC1991a.e()) {
            throw T.o.f10020w;
        }
        ArrayList arrayList = new ArrayList();
        aVar2.f11557t = abstractC1991a;
        aVar2.f11558u = hVar;
        aVar2.f11559v = arrayList;
        aVar2.f11560w = arrayList;
        aVar2.f11561x = z10;
        aVar2.f11563z = 1;
        abstractC1991a2 = abstractC1991a;
        hVar2 = hVar;
        Object objI = i(abstractC1991a2, hVar2, "inapp", false, aVar2, 8, null);
        if (objI != objE) {
            list = arrayList;
            objH = objI;
            collection = list;
        }
        return objE;
        AbstractC1199u.B(collection, (Iterable) objH);
        aVar2.f11557t = Sa.l.a(abstractC1991a2);
        aVar2.f11558u = Sa.l.a(hVar2);
        aVar2.f11559v = list;
        aVar2.f11560w = list;
        aVar2.f11561x = z10;
        aVar2.f11563z = 2;
        objH = h(abstractC1991a2, hVar2, "subs", z10, aVar2);
        if (objH != objE) {
            collection2 = list;
            AbstractC1199u.B(collection2, (Iterable) objH);
            return list;
        }
        return objE;
    }

    public static /* synthetic */ Object n(AbstractC1991a abstractC1991a, h hVar, boolean z10, Qa.e eVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return m(abstractC1991a, hVar, z10, eVar);
    }
}
