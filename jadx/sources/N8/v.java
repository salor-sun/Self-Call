package N8;

import M8.T;
import Ma.D;
import Na.AbstractC1199u;
import Na.O;
import com.android.billingclient.api.AbstractC1991a;
import com.android.billingclient.api.C1995e;
import com.android.billingclient.api.C1999i;
import com.android.billingclient.api.C2000j;
import com.android.billingclient.api.C2001k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import p327x3.InterfaceC3120z;

/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f11579a = new ConcurrentHashMap();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f11581b;

        public a(String str, String str2) {
            p026bb.n.g(str, "productId");
            p026bb.n.g(str2, "productType");
            this.f11580a = str;
            this.f11581b = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return p026bb.n.c(this.f11580a, aVar.f11580a) && p026bb.n.c(this.f11581b, aVar.f11581b);
        }

        public int hashCode() {
            return (this.f11580a.hashCode() * 31) + this.f11581b.hashCode();
        }

        public String toString() {
            return "CacheKey(productId=" + this.f11580a + ", productType=" + this.f11581b + ")";
        }
    }

    static final class b extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f11582t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f11583u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f11584v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f11585w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f11586x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f11588z;

        b(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f11586x = obj;
            this.f11588z |= Integer.MIN_VALUE;
            return v.this.g(null, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D i(AbstractC1991a abstractC1991a, C2000j c2000j, final List list, final String str, final List list2, final v vVar, final f fVar) {
        p026bb.n.g(fVar, "operation");
        abstractC1991a.h(c2000j, new InterfaceC3120z() { // from class: N8.t
            @Override // p327x3.InterfaceC3120z
            public final void a(C1995e c1995e, C2001k c2001k) {
                v.j(fVar, list, str, list2, vVar, c1995e, c2001k);
            }
        });
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(f fVar, final List list, final String str, List list2, final v vVar, C1995e c1995e, C2001k c2001k) {
        p026bb.n.g(c1995e, "billingResult");
        p026bb.n.g(c2001k, "result");
        if (c1995e.c() != 0) {
            T.v.a aVar = T.v.f10054D;
            Integer numValueOf = Integer.valueOf(c1995e.c());
            String strA = c1995e.a();
            List listA = c2001k.a();
            f.d(fVar, aVar.q(numValueOf, strA, list, str, Boolean.valueOf(listA == null || listA.isEmpty())), null, 2, null);
            return;
        }
        final List listA2 = c2001k.a();
        if (listA2 == null) {
            listA2 = AbstractC1199u.l();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(O.e(AbstractC1199u.w(listA2, 10)), 16));
        for (Object obj : listA2) {
            linkedHashMap.put(((C1999i) obj).e(), obj);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C1999i c1999i = (C1999i) linkedHashMap.get((String) it.next());
            if (c1999i != null) {
                arrayList.add(c1999i);
            }
        }
        List listB = c2001k.b();
        if (listB == null) {
            listB = AbstractC1199u.l();
        }
        fVar.f(new w(arrayList, listB), new p012ab.a() { // from class: N8.u
            @Override // p012ab.a
            public final Object invoke() {
                return v.k(list, vVar, listA2, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D k(List list, v vVar, List list2, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vVar.f11579a.remove(new a((String) it.next(), str));
        }
        vVar.l(list2);
        return D.f10906a;
    }

    public final void d() {
        this.f11579a.clear();
    }

    public final C1999i e(String str) {
        p026bb.n.g(str, "productId");
        C1999i c1999iF = f(str, "subs");
        return c1999iF == null ? f(str, "inapp") : c1999iF;
    }

    public final C1999i f(String str, String str2) {
        p026bb.n.g(str, "productId");
        p026bb.n.g(str2, "productType");
        return (C1999i) this.f11579a.get(new a(str, str2));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object g(AbstractC1991a abstractC1991a, List list, String str, h hVar, Qa.e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f11588z;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f11588z = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        b bVar2 = bVar;
        Object objH = bVar2.f11586x;
        Object objE = Ra.b.e();
        int i11 = bVar2.f11588z;
        if (i11 == 0) {
            Ma.r.b(objH);
            bVar2.f11582t = Sa.l.a(abstractC1991a);
            bVar2.f11583u = Sa.l.a(list);
            bVar2.f11584v = Sa.l.a(str);
            bVar2.f11585w = Sa.l.a(hVar);
            bVar2.f11588z = 1;
            objH = h(abstractC1991a, list, str, hVar, bVar2);
            if (objH == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(objH);
        }
        return ((w) objH).a();
    }

    public final Object h(final AbstractC1991a abstractC1991a, final List list, final String str, h hVar, Qa.e eVar) {
        if (list.isEmpty()) {
            return new w(AbstractC1199u.l(), AbstractC1199u.l());
        }
        final List listC0 = AbstractC1199u.c0(list);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listC0, 10));
        Iterator it = listC0.iterator();
        while (it.hasNext()) {
            arrayList.add(C2000j.b.b().b((String) it.next()).c(str).a());
        }
        final C2000j c2000jA = C2000j.a().b(arrayList).a();
        p026bb.n.f(c2000jA, "build(...)");
        return hVar.f(abstractC1991a, new Function1() { // from class: N8.s
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return v.i(abstractC1991a, c2000jA, listC0, str, list, this, (f) obj);
            }
        }, eVar);
    }

    public final void l(Collection collection) {
        p026bb.n.g(collection, "details");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C1999i c1999i = (C1999i) it.next();
            ConcurrentHashMap concurrentHashMap = this.f11579a;
            String strE = c1999i.e();
            p026bb.n.f(strE, "getProductId(...)");
            String strF = c1999i.f();
            p026bb.n.f(strF, "getProductType(...)");
            concurrentHashMap.put(new a(strE, strF), c1999i);
        }
    }
}
