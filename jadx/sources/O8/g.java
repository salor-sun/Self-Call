package O8;

import Ac.AbstractC0653e;
import Ac.G;
import Ac.I;
import Ac.t;
import M8.A;
import M8.B;
import M8.C;
import M8.C1055b1;
import M8.C1064e1;
import M8.C1105k;
import M8.C1110l1;
import M8.C1130s1;
import M8.C1136u1;
import M8.E;
import M8.EnumC1074i;
import M8.EnumC1123q;
import M8.InterfaceC1061d1;
import M8.InterfaceC1073h1;
import M8.InterfaceC1142w1;
import M8.J;
import M8.M;
import M8.P0;
import M8.T;
import M8.V;
import M8.V0;
import M8.W0;
import M8.Z0;
import M8.y1;
import Ma.D;
import Ma.r;
import Na.AbstractC1199u;
import android.app.Activity;
import dev.hyo.openiap.listener.OpenIapPurchaseErrorListener;
import dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p308vc.q;
import p336xc.AbstractC3149k;
import p336xc.C3134c0;
import p336xc.N;
import p336xc.O;
import p336xc.Q0;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P0 f12288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N f12289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f12290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final G f12291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f12292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final G f12293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t f12294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final G f12295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f12296i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final G f12297j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final t f12298k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final G f12299l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final t f12300m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final G f12301n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f12302o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f12303p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final OpenIapPurchaseUpdateListener f12304q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final OpenIapPurchaseErrorListener f12305r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Function2 f12306s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Function1 f12307t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Function2 f12308u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Function2 f12309v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Function2 f12310w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p012ab.o f12311x;

    static final class a extends Sa.m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12312u;

        a(Qa.e eVar) {
            super(1, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(Qa.e eVar) {
            return ((a) z(eVar)).t(D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws Exception {
            Object objE = Ra.b.e();
            int i10 = this.f12312u;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    g gVar = g.this;
                    gVar.z(gVar.f12304q);
                    g gVar2 = g.this;
                    gVar2.y(gVar2.f12305r);
                    Function1 function1P = g.this.f12288a.p();
                    this.f12312u = 1;
                    obj = function1P.c(this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                g.this.f12290c.setValue(Sa.b.a(false));
                g.this.q();
                return Sa.b.a(zBooleanValue);
            } catch (Exception e10) {
                g.this.B(e10.getMessage());
                throw e10;
            }
        }

        public final Qa.e z(Qa.e eVar) {
            return g.this.new a(eVar);
        }
    }

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12314u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f12315v;

        b(Qa.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D D(O8.d dVar) {
            dVar.d(true);
            return D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D E(O8.d dVar) {
            dVar.d(false);
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(C1055b1 c1055b1, Qa.e eVar) {
            return ((b) m(c1055b1, eVar)).t(D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            b bVar = g.this.new b(eVar);
            bVar.f12315v = obj;
            return bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            InterfaceC1061d1 interfaceC1061d1B;
            V0 v0B;
            C1055b1 c1055b1 = (C1055b1) this.f12315v;
            Object objE = Ra.b.e();
            int i10 = this.f12314u;
            try {
                try {
                    if (i10 == 0) {
                        r.b(obj);
                        V v10 = V.f10099a;
                        v10.g("fetchProducts called with SKUs: " + c1055b1.a() + ", type: " + c1055b1.b(), "OpenIapStore");
                        g.this.C(new Function1() { // from class: O8.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj2) {
                                return g.b.D((d) obj2);
                            }
                        });
                        v10.g("Calling module.fetchProducts", "OpenIapStore");
                        Function2 function2F = g.this.f12288a.f();
                        this.f12315v = Sa.l.a(c1055b1);
                        this.f12314u = 1;
                        obj = function2F.w(c1055b1, this);
                        if (obj == objE) {
                            return objE;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj);
                    }
                    A a10 = (A) obj;
                    V.f10099a.g("module.fetchProducts returned: " + a10, "OpenIapStore");
                    if (a10 instanceof C) {
                        List listA = ((C) a10).a();
                        if (listA == null) {
                            listA = AbstractC1199u.l();
                        }
                        Iterable iterable = (Iterable) g.this.f12292e.getValue();
                        ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterable, 10));
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((V0) it.next()).getId());
                        }
                        Set setY0 = AbstractC1199u.Y0(arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : listA) {
                            if (!setY0.contains(((V0) obj2).getId())) {
                                arrayList2.add(obj2);
                            }
                        }
                        g.this.f12292e.setValue(AbstractC1199u.F0((Collection) g.this.f12292e.getValue(), arrayList2));
                    } else if (a10 instanceof M8.D) {
                        List listA2 = ((M8.D) a10).a();
                        if (listA2 == null) {
                            listA2 = AbstractC1199u.l();
                        }
                        Iterable iterable2 = (Iterable) g.this.f12294g.getValue();
                        ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(iterable2, 10));
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(((InterfaceC1061d1) it2.next()).getId());
                        }
                        Set setY1 = AbstractC1199u.Y0(arrayList3);
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj3 : listA2) {
                            if (!setY1.contains(((InterfaceC1061d1) obj3).getId())) {
                                arrayList4.add(obj3);
                            }
                        }
                        g.this.f12294g.setValue(AbstractC1199u.F0((Collection) g.this.f12294g.getValue(), arrayList4));
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj4 : listA2) {
                            if (obj4 instanceof C1064e1) {
                                arrayList5.add(obj4);
                            }
                        }
                        ArrayList arrayList6 = new ArrayList(AbstractC1199u.w(arrayList5, 10));
                        Iterator it3 = arrayList5.iterator();
                        while (it3.hasNext()) {
                            arrayList6.add(P8.d.a((C1064e1) it3.next()));
                        }
                        Iterable iterable3 = (Iterable) g.this.f12292e.getValue();
                        ArrayList arrayList7 = new ArrayList(AbstractC1199u.w(iterable3, 10));
                        Iterator it4 = iterable3.iterator();
                        while (it4.hasNext()) {
                            arrayList7.add(((V0) it4.next()).getId());
                        }
                        Set setY2 = AbstractC1199u.Y0(arrayList7);
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj5 : arrayList6) {
                            if (!setY2.contains(((V0) obj5).getId())) {
                                arrayList8.add(obj5);
                            }
                        }
                        g.this.f12292e.setValue(AbstractC1199u.F0((Collection) g.this.f12292e.getValue(), arrayList8));
                    } else {
                        if (!(a10 instanceof B)) {
                            throw new Ma.n();
                        }
                        List<Z0> listA3 = ((B) a10).a();
                        if (listA3 == null) {
                            listA3 = AbstractC1199u.l();
                        }
                        ArrayList arrayList9 = new ArrayList();
                        Iterator it5 = listA3.iterator();
                        while (true) {
                            W0 w10 = null;
                            if (!it5.hasNext()) {
                                break;
                            }
                            Z0 z10 = (Z0) it5.next();
                            Z0.a aVar = z10 instanceof Z0.a ? (Z0.a) z10 : null;
                            if (aVar != null && (v0B = aVar.b()) != null && (v0B instanceof W0)) {
                                w10 = (W0) v0B;
                            }
                            if (w10 != null) {
                                arrayList9.add(w10);
                            }
                        }
                        ArrayList arrayList10 = new ArrayList();
                        for (Z0 z11 : listA3) {
                            Z0.b bVar = z11 instanceof Z0.b ? (Z0.b) z11 : null;
                            C1064e1 c1064e1 = (bVar == null || (interfaceC1061d1B = bVar.b()) == null || !(interfaceC1061d1B instanceof C1064e1)) ? null : (C1064e1) interfaceC1061d1B;
                            if (c1064e1 != null) {
                                arrayList10.add(c1064e1);
                            }
                        }
                        Iterable iterable4 = (Iterable) g.this.f12292e.getValue();
                        ArrayList arrayList11 = new ArrayList(AbstractC1199u.w(iterable4, 10));
                        Iterator it6 = iterable4.iterator();
                        while (it6.hasNext()) {
                            arrayList11.add(((V0) it6.next()).getId());
                        }
                        Set setY3 = AbstractC1199u.Y0(arrayList11);
                        ArrayList arrayList12 = new ArrayList();
                        for (Object obj6 : arrayList9) {
                            if (!setY3.contains(((W0) obj6).getId())) {
                                arrayList12.add(obj6);
                            }
                        }
                        g.this.f12292e.setValue(AbstractC1199u.F0((Collection) g.this.f12292e.getValue(), arrayList12));
                        Iterable iterable5 = (Iterable) g.this.f12294g.getValue();
                        ArrayList arrayList13 = new ArrayList(AbstractC1199u.w(iterable5, 10));
                        Iterator it7 = iterable5.iterator();
                        while (it7.hasNext()) {
                            arrayList13.add(((InterfaceC1061d1) it7.next()).getId());
                        }
                        Set setY4 = AbstractC1199u.Y0(arrayList13);
                        ArrayList arrayList14 = new ArrayList();
                        for (Object obj7 : arrayList10) {
                            if (!setY4.contains(((C1064e1) obj7).getId())) {
                                arrayList14.add(obj7);
                            }
                        }
                        g.this.f12294g.setValue(AbstractC1199u.F0((Collection) g.this.f12294g.getValue(), arrayList14));
                        ArrayList arrayList15 = new ArrayList();
                        for (Object obj8 : arrayList10) {
                            if (obj8 instanceof C1064e1) {
                                arrayList15.add(obj8);
                            }
                        }
                        ArrayList arrayList16 = new ArrayList(AbstractC1199u.w(arrayList15, 10));
                        Iterator it8 = arrayList15.iterator();
                        while (it8.hasNext()) {
                            arrayList16.add(P8.d.a((C1064e1) it8.next()));
                        }
                        Iterable iterable6 = (Iterable) g.this.f12292e.getValue();
                        ArrayList arrayList17 = new ArrayList(AbstractC1199u.w(iterable6, 10));
                        Iterator it9 = iterable6.iterator();
                        while (it9.hasNext()) {
                            arrayList17.add(((V0) it9.next()).getId());
                        }
                        Set setY5 = AbstractC1199u.Y0(arrayList17);
                        ArrayList arrayList18 = new ArrayList();
                        for (Object obj9 : arrayList16) {
                            if (!setY5.contains(((V0) obj9).getId())) {
                                arrayList18.add(obj9);
                            }
                        }
                        g.this.f12292e.setValue(AbstractC1199u.F0((Collection) g.this.f12292e.getValue(), arrayList18));
                    }
                    g.this.C(new Function1() { // from class: O8.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object c(Object obj10) {
                            return g.b.E((d) obj10);
                        }
                    });
                    return a10;
                } catch (Exception e10) {
                    g.this.B(e10.getMessage());
                    throw e10;
                }
            } catch (Throwable th) {
                g.this.C(new Function1() { // from class: O8.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj10) {
                        return g.b.E((d) obj10);
                    }
                });
                throw th;
            }
        }
    }

    static final class c extends Sa.m implements p012ab.o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f12317u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f12318v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f12319w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f12320x;

        c(Qa.e eVar) {
            super(3, eVar);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0065 A[Catch: Exception -> 0x001b, TRY_LEAVE, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:24:0x0065, B:16:0x003a, B:18:0x004a), top: B:29:0x000f }] */
        @Override // Sa.a
        public final Object t(Object obj) throws Exception {
            String strC;
            String str;
            InterfaceC1073h1 interfaceC1073h1 = (InterfaceC1073h1) this.f12319w;
            Boolean bool = (Boolean) this.f12320x;
            Object objE = Ra.b.e();
            int i10 = this.f12318v;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    strC = interfaceC1073h1.c();
                    if (strC == null || !g.this.f12302o.contains(strC)) {
                        p012ab.o oVarA = g.this.f12288a.m().a();
                        if (oVarA != null) {
                            this.f12319w = Sa.l.a(interfaceC1073h1);
                            this.f12320x = Sa.l.a(bool);
                            this.f12317u = strC;
                            this.f12318v = 1;
                            if (oVarA.r(interfaceC1073h1, bool, this) == objE) {
                                return objE;
                            }
                            str = strC;
                        } else if (strC != null) {
                            g.this.f12302o.add(strC);
                        }
                    }
                    return D.f10906a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.f12317u;
                r.b(obj);
                strC = str;
                if (strC != null) {
                    g.this.f12302o.add(strC);
                }
                return D.f10906a;
            } catch (Exception e10) {
                g.this.B(e10.getMessage());
                throw e10;
            }
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(InterfaceC1073h1 interfaceC1073h1, Boolean bool, Qa.e eVar) {
            c cVar = g.this.new c(eVar);
            cVar.f12319w = interfaceC1073h1;
            cVar.f12320x = bool;
            return cVar.t(D.f10906a);
        }
    }

    static final class d extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12322u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f12323v;

        d(Qa.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D D(O8.d dVar) {
            dVar.f(true);
            return D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D E(O8.d dVar) {
            dVar.f(false);
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(C1110l1 c1110l1, Qa.e eVar) {
            return ((d) m(c1110l1, eVar)).t(D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            d dVar = g.this.new d(eVar);
            dVar.f12323v = obj;
            return dVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            C1110l1 c1110l1 = (C1110l1) this.f12323v;
            Object objE = Ra.b.e();
            int i10 = this.f12322u;
            try {
                try {
                    if (i10 == 0) {
                        r.b(obj);
                        V v10 = V.f10099a;
                        v10.g("getAvailablePurchases called, module type: " + g.this.f12288a.getClass().getSimpleName(), "OpenIapStore");
                        g.this.C(new Function1() { // from class: O8.j
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj2) {
                                return g.d.D((d) obj2);
                            }
                        });
                        v10.g("Calling module.getAvailablePurchases(options)", "OpenIapStore");
                        Function2 function2D = g.this.f12288a.d();
                        this.f12323v = Sa.l.a(c1110l1);
                        this.f12322u = 1;
                        obj = function2D.w(c1110l1, this);
                        if (obj == objE) {
                            return objE;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj);
                    }
                    List list = (List) obj;
                    V.f10099a.g("module.getAvailablePurchases returned " + list.size() + " purchases", "OpenIapStore");
                    g.this.f12296i.setValue(list);
                    g.this.C(new Function1() { // from class: O8.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object c(Object obj2) {
                            return g.d.E((d) obj2);
                        }
                    });
                    return list;
                } catch (Exception e10) {
                    V.f10099a.d("getAvailablePurchases exception: " + e10.getMessage(), e10, "OpenIapStore");
                    g.this.B(e10.getMessage());
                    throw e10;
                }
            } catch (Throwable th) {
                g.this.C(new Function1() { // from class: O8.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj2) {
                        return g.d.E((d) obj2);
                    }
                });
                throw th;
            }
        }
    }

    static final class e extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12325u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f12326v;

        e(Qa.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D D(O8.d dVar) {
            dVar.e(true);
            return D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D E(O8.d dVar) {
            dVar.e(false);
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object w(M m10, Qa.e eVar) {
            return ((e) m(m10, eVar)).t(D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            e eVar2 = g.this.new e(eVar);
            eVar2.f12326v = obj;
            return eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            M m10 = (M) this.f12326v;
            Object objE = Ra.b.e();
            int i10 = this.f12325u;
            try {
                try {
                    if (i10 == 0) {
                        r.b(obj);
                        g.this.C(new Function1() { // from class: O8.l
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj2) {
                                return g.e.D((d) obj2);
                            }
                        });
                        V.f10099a.g("OpenIapStore.initConnection: Calling module.initConnection...", "OpenIapStore");
                        Function2 function2B = g.this.f12288a.b();
                        this.f12326v = Sa.l.a(m10);
                        this.f12325u = 1;
                        obj = function2B.w(m10, this);
                        if (obj == objE) {
                            return objE;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj);
                    }
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    V.f10099a.g("OpenIapStore.initConnection: module.initConnection returned: " + zBooleanValue, "OpenIapStore");
                    g.this.f12290c.setValue(Sa.b.a(zBooleanValue));
                    g.this.C(new Function1() { // from class: O8.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object c(Object obj2) {
                            return g.e.E((d) obj2);
                        }
                    });
                    return Sa.b.a(zBooleanValue);
                } catch (Exception e10) {
                    V.f10099a.d("OpenIapStore.initConnection: Exception", e10, "OpenIapStore");
                    g.this.B(e10.getMessage());
                    throw e10;
                }
            } catch (Throwable th) {
                g.this.C(new Function1() { // from class: O8.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj2) {
                        return g.e.E((d) obj2);
                    }
                });
                throw th;
            }
        }
    }

    static final class f extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12328u;

        f(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return g.this.new f(eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
        
            if (r10 == r1) goto L24;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 253
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: O8.g.f.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((f) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX INFO: renamed from: O8.g$g, reason: collision with other inner class name */
    static final class C0171g extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f12330u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f12331v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f12332w;

        C0171g(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            C0171g c0171g = g.this.new C0171g(eVar);
            c0171g.f12332w = obj;
            return c0171g;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0048  */
        /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
        @Override // Sa.a
        public final Object t(Object obj) throws Throwable {
            List listG;
            String str;
            String str2;
            Throwable th;
            List listE;
            C1136u1 c1136u1 = (C1136u1) this.f12332w;
            Object objE = Ra.b.e();
            int i10 = this.f12331v;
            if (i10 == 0) {
                r.b(obj);
                C1136u1.b bVarA = c1136u1.a();
                if (bVarA instanceof C1136u1.b.a) {
                    C1130s1 c1130s1A = ((C1136u1.b.a) bVarA).a().a();
                    if (c1130s1A == null || (listE = c1130s1A.e()) == null) {
                        str = null;
                    } else {
                        str = (String) AbstractC1199u.l0(listE);
                    }
                } else {
                    if (!(bVarA instanceof C1136u1.b.C0158b)) {
                        throw new Ma.n();
                    }
                    y1 y1VarA = ((C1136u1.b.C0158b) bVarA).a().a();
                    if (y1VarA == null || (listG = y1VarA.g()) == null) {
                        str = null;
                    } else {
                        str = (String) AbstractC1199u.l0(listG);
                    }
                }
                if (str != null) {
                    g.this.p(str);
                    g.this.f12303p = str;
                }
                try {
                    Function2 function2B = g.this.f12288a.m().b();
                    if (function2B != null) {
                        this.f12332w = Sa.l.a(c1136u1);
                        this.f12330u = str;
                        this.f12331v = 1;
                        Object objW = function2B.w(c1136u1, this);
                        if (objW == objE) {
                            return objE;
                        }
                        str2 = str;
                        obj = objW;
                    } else {
                        str2 = str;
                    }
                    throw new T.f(null, 1, null);
                } catch (Throwable th2) {
                    str2 = str;
                    th = th2;
                    if (str2 != null) {
                        g.this.A(str2);
                    }
                    throw th;
                }
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) this.f12330u;
            try {
                r.b(obj);
            } catch (Throwable th3) {
                th = th3;
                if (str2 != null) {
                    g.this.A(str2);
                }
                throw th;
            }
            InterfaceC1142w1 interfaceC1142w1 = (InterfaceC1142w1) obj;
            if (interfaceC1142w1 != null) {
                if (str2 != null) {
                    g.this.A(str2);
                }
                return interfaceC1142w1;
            }
            throw new T.f(null, 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(C1136u1 c1136u1, Qa.e eVar) {
            return ((C0171g) m(c1136u1, eVar)).t(D.f10906a);
        }
    }

    public g(P0 p10) {
        p026bb.n.g(p10, "module");
        this.f12288a = p10;
        V.f10099a.g("Initialized with module: " + p10.getClass().getSimpleName(), "OpenIapStore");
        this.f12289b = O.a(C3134c0.c().R0(Q0.b(null, 1, null)));
        t tVarA = I.a(Boolean.FALSE);
        this.f12290c = tVarA;
        this.f12291d = AbstractC0653e.a(tVarA);
        t tVarA2 = I.a(AbstractC1199u.l());
        this.f12292e = tVarA2;
        this.f12293f = AbstractC0653e.a(tVarA2);
        t tVarA3 = I.a(AbstractC1199u.l());
        this.f12294g = tVarA3;
        this.f12295h = AbstractC0653e.a(tVarA3);
        t tVarA4 = I.a(AbstractC1199u.l());
        this.f12296i = tVarA4;
        this.f12297j = AbstractC0653e.a(tVarA4);
        t tVarA5 = I.a(null);
        this.f12298k = tVarA5;
        this.f12299l = AbstractC0653e.a(tVarA5);
        t tVarA6 = I.a(new O8.c(null, null, null, null, null, 31, null));
        this.f12300m = tVarA6;
        this.f12301n = AbstractC0653e.a(tVarA6);
        this.f12302o = new LinkedHashSet();
        OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener = new OpenIapPurchaseUpdateListener() { // from class: O8.e
            @Override // dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener
            public final void onPurchaseUpdated(InterfaceC1073h1 interfaceC1073h1) {
                g.x(this.f12286a, interfaceC1073h1);
            }
        };
        this.f12304q = openIapPurchaseUpdateListener;
        OpenIapPurchaseErrorListener openIapPurchaseErrorListener = new OpenIapPurchaseErrorListener() { // from class: O8.f
            @Override // dev.hyo.openiap.listener.OpenIapPurchaseErrorListener
            public final void onPurchaseError(T t10) {
                g.w(this.f12287a, t10);
            }
        };
        this.f12305r = openIapPurchaseErrorListener;
        p10.e(openIapPurchaseUpdateListener);
        p10.c(openIapPurchaseErrorListener);
        this.f12306s = new e(null);
        this.f12307t = new a(null);
        this.f12308u = new b(null);
        this.f12309v = new d(null);
        this.f12310w = new C0171g(null);
        this.f12311x = new c(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(String str) {
        O8.c cVar = (O8.c) this.f12300m.getValue();
        Set setX0 = AbstractC1199u.X0(cVar.c().c());
        setX0.remove(str);
        this.f12300m.setValue(O8.c.b(cVar, O8.d.b(cVar.c(), false, false, false, setX0, 7, null), null, null, null, null, 30, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(String str) {
        E(this, str == null ? "Operation failed" : str, o.Error, null, null, null, 28, null);
        t tVar = this.f12300m;
        tVar.setValue(O8.c.b((O8.c) tVar.getValue(), null, null, str != null ? new O8.a("ERROR", str, null, 0L, 12, null) : null, null, null, 27, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(Function1 function1) {
        O8.c cVar = (O8.c) this.f12300m.getValue();
        O8.d dVarB = O8.d.b(cVar.c(), false, false, false, null, 15, null);
        function1.c(dVarB);
        this.f12300m.setValue(O8.c.b(cVar, dVarB, null, null, null, null, 30, null));
    }

    private final void D(String str, o oVar, String str2, String str3, String str4) {
        t tVar = this.f12300m;
        tVar.setValue(O8.c.b((O8.c) tVar.getValue(), null, new n(str2, str3, str, oVar, str4, 0L, 32, null), null, null, null, 29, null));
    }

    static /* synthetic */ void E(g gVar, String str, o oVar, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        gVar.D(str, oVar, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(String str) {
        O8.c cVar = (O8.c) this.f12300m.getValue();
        Set setX0 = AbstractC1199u.X0(cVar.c().c());
        setX0.add(str);
        this.f12300m.setValue(O8.c.b(cVar, O8.d.b(cVar.c(), false, false, false, setX0, 7, null), null, null, null, null, 30, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    public static final void w(g gVar, T t10) {
        p026bb.n.g(t10, "error");
        if ((t10 instanceof T.D) || (t10 instanceof T.r)) {
            T.C1047c c1047c = T.f9919t;
            String strD = c1047c.d(t10);
            E(gVar, c1047c.a(strD), o.Info, gVar.f12303p, null, strD, 8, null);
            t tVar = gVar.f12300m;
            tVar.setValue(O8.c.b((O8.c) tVar.getValue(), null, null, null, null, null, 27, null));
            gVar.f12303p = null;
            return;
        }
        T.C1047c c1047c2 = T.f9919t;
        String strD2 = c1047c2.d(t10);
        String message = t10.getMessage();
        if (message == null) {
            message = c1047c2.a(strD2);
        } else {
            if (q.i0(message)) {
                message = null;
            }
            if (message == null) {
                message = c1047c2.a(strD2);
            }
        }
        E(gVar, message, o.Error, gVar.f12303p, null, strD2, 8, null);
        t tVar2 = gVar.f12300m;
        tVar2.setValue(O8.c.b((O8.c) tVar2.getValue(), null, null, new O8.a(strD2, message, null, 0L, 12, null), null, null, 27, null));
        gVar.f12303p = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(g gVar, InterfaceC1073h1 interfaceC1073h1) {
        p026bb.n.g(interfaceC1073h1, "purchase");
        gVar.f12298k.setValue(interfaceC1073h1);
        E(gVar, "Purchase successful", o.Success, interfaceC1073h1.b(), interfaceC1073h1.getId(), null, 16, null);
        t tVar = gVar.f12300m;
        tVar.setValue(O8.c.b((O8.c) tVar.getValue(), null, null, null, null, null, 27, null));
        gVar.f12303p = null;
        AbstractC3149k.d(gVar.f12289b, null, null, gVar.new f(null), 3, null);
    }

    public final Object F(Activity activity, C1105k c1105k, Qa.e eVar) {
        return this.f12288a.i(activity, c1105k, eVar);
    }

    public final Object G(Activity activity, J j10, Qa.e eVar) {
        return this.f12288a.k(activity, j10, eVar);
    }

    public final void q() {
        this.f12288a.h(this.f12304q);
        this.f12288a.a(this.f12305r);
        this.f12302o.clear();
        this.f12303p = null;
        O.d(this.f12289b, null, 1, null);
    }

    public final Object r(EnumC1074i enumC1074i, EnumC1123q enumC1123q, Qa.e eVar) {
        return this.f12288a.l(enumC1074i, enumC1123q, eVar);
    }

    public final Object s(E e10, Qa.e eVar) {
        return this.f12288a.j(e10, eVar);
    }

    public final Object t(EnumC1074i enumC1074i, Qa.e eVar) {
        return this.f12288a.o(enumC1074i, eVar);
    }

    public final G u() {
        return this.f12291d;
    }

    public final Object v(Activity activity, M8.O o10, Qa.e eVar) {
        return this.f12288a.g(activity, o10, eVar);
    }

    public final void y(OpenIapPurchaseErrorListener openIapPurchaseErrorListener) {
        p026bb.n.g(openIapPurchaseErrorListener, "listener");
        this.f12288a.a(openIapPurchaseErrorListener);
    }

    public final void z(OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener) {
        p026bb.n.g(openIapPurchaseUpdateListener, "listener");
        this.f12288a.h(openIapPurchaseUpdateListener);
    }
}
