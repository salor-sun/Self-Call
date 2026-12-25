package p291u9;

import L9.s;
import M8.C1062e;
import M8.C1075i0;
import M8.C1120p;
import M8.EnumC1052a1;
import M8.InterfaceC1073h1;
import M8.L1;
import M8.M1;
import M8.O1;
import M8.T;
import Ma.D;
import Ma.q;
import Ma.r;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import Qa.e;
import Sa.m;
import com.facebook.react.bridge.BaseJavaModule;
import dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener;
import dev.hyo.openiap.listener.OpenIapPurchaseErrorListener;
import dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener;
import dev.hyo.openiap.listener.OpenIapSubscriptionBillingIssueListener;
import dev.hyo.openiap.listener.OpenIapUserChoiceBillingListener;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;
import p026bb.n;
import p336xc.AbstractC3149k;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f43604a = new f();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OpenIapPurchaseUpdateListener f43605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final OpenIapPurchaseErrorListener f43606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final OpenIapUserChoiceBillingListener f43607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final OpenIapDeveloperProvidedBillingListener f43608d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final OpenIapSubscriptionBillingIssueListener f43609e;

        public a(OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener, OpenIapPurchaseErrorListener openIapPurchaseErrorListener, OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener, OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener, OpenIapSubscriptionBillingIssueListener openIapSubscriptionBillingIssueListener) {
            n.g(openIapPurchaseUpdateListener, "purchaseUpdate");
            n.g(openIapPurchaseErrorListener, "purchaseError");
            n.g(openIapUserChoiceBillingListener, "userChoiceBilling");
            n.g(openIapDeveloperProvidedBillingListener, "developerProvidedBilling");
            n.g(openIapSubscriptionBillingIssueListener, "subscriptionBillingIssue");
            this.f43605a = openIapPurchaseUpdateListener;
            this.f43606b = openIapPurchaseErrorListener;
            this.f43607c = openIapUserChoiceBillingListener;
            this.f43608d = openIapDeveloperProvidedBillingListener;
            this.f43609e = openIapSubscriptionBillingIssueListener;
        }

        public final OpenIapDeveloperProvidedBillingListener a() {
            return this.f43608d;
        }

        public final OpenIapPurchaseErrorListener b() {
            return this.f43606b;
        }

        public final OpenIapPurchaseUpdateListener c() {
            return this.f43605a;
        }

        public final OpenIapSubscriptionBillingIssueListener d() {
            return this.f43609e;
        }

        public final OpenIapUserChoiceBillingListener e() {
            return this.f43607c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return n.c(this.f43605a, aVar.f43605a) && n.c(this.f43606b, aVar.f43606b) && n.c(this.f43607c, aVar.f43607c) && n.c(this.f43608d, aVar.f43608d) && n.c(this.f43609e, aVar.f43609e);
        }

        public int hashCode() {
            return (((((((this.f43605a.hashCode() * 31) + this.f43606b.hashCode()) * 31) + this.f43607c.hashCode()) * 31) + this.f43608d.hashCode()) * 31) + this.f43609e.hashCode();
        }

        public String toString() {
            return "ListenerHandles(purchaseUpdate=" + this.f43605a + ", purchaseError=" + this.f43606b + ", userChoiceBilling=" + this.f43607c + ", developerProvidedBilling=" + this.f43608d + ", subscriptionBillingIssue=" + this.f43609e + ")";
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f43610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f43611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f43612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f43613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f43614e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f43615f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final List f43616g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final List f43617h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final C1120p f43618i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f43619j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f43620k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Number f43621l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final L1 f43622m;

        public b(String str, List list, String str2, String str3, boolean z10, String str4, List list2, List list3, C1120p c1120p, String str5, String str6, Number number, L1 l10) {
            n.g(list, "skus");
            n.g(list2, "offerTokenArr");
            n.g(list3, "explicitSubscriptionOffers");
            this.f43610a = str;
            this.f43611b = list;
            this.f43612c = str2;
            this.f43613d = str3;
            this.f43614e = z10;
            this.f43615f = str4;
            this.f43616g = list2;
            this.f43617h = list3;
            this.f43618i = c1120p;
            this.f43619j = str5;
            this.f43620k = str6;
            this.f43621l = number;
            this.f43622m = l10;
        }

        public final C1120p a() {
            return this.f43618i;
        }

        public final List b() {
            return this.f43617h;
        }

        public final String c() {
            return this.f43612c;
        }

        public final String d() {
            return this.f43613d;
        }

        public final String e() {
            return this.f43615f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return n.c(this.f43610a, bVar.f43610a) && n.c(this.f43611b, bVar.f43611b) && n.c(this.f43612c, bVar.f43612c) && n.c(this.f43613d, bVar.f43613d) && this.f43614e == bVar.f43614e && n.c(this.f43615f, bVar.f43615f) && n.c(this.f43616g, bVar.f43616g) && n.c(this.f43617h, bVar.f43617h) && n.c(this.f43618i, bVar.f43618i) && n.c(this.f43619j, bVar.f43619j) && n.c(this.f43620k, bVar.f43620k) && n.c(this.f43621l, bVar.f43621l) && n.c(this.f43622m, bVar.f43622m);
        }

        public final List f() {
            return this.f43616g;
        }

        public final String g() {
            return this.f43619j;
        }

        public final String h() {
            return this.f43620k;
        }

        public int hashCode() {
            String str = this.f43610a;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.f43611b.hashCode()) * 31;
            String str2 = this.f43612c;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f43613d;
            int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.f43614e)) * 31;
            String str4 = this.f43615f;
            int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f43616g.hashCode()) * 31) + this.f43617h.hashCode()) * 31;
            C1120p c1120p = this.f43618i;
            int iHashCode5 = (iHashCode4 + (c1120p == null ? 0 : c1120p.hashCode())) * 31;
            String str5 = this.f43619j;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f43620k;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Number number = this.f43621l;
            int iHashCode8 = (iHashCode7 + (number == null ? 0 : number.hashCode())) * 31;
            L1 l10 = this.f43622m;
            return iHashCode8 + (l10 != null ? l10.hashCode() : 0);
        }

        public final Number i() {
            return this.f43621l;
        }

        public final List j() {
            return this.f43611b;
        }

        public final L1 k() {
            return this.f43622m;
        }

        public final String l() {
            return this.f43610a;
        }

        public final boolean m() {
            return this.f43614e;
        }

        public String toString() {
            return "RequestPurchaseParams(type=" + this.f43610a + ", skus=" + this.f43611b + ", obfuscatedAccountId=" + this.f43612c + ", obfuscatedProfileId=" + this.f43613d + ", isOfferPersonalized=" + this.f43614e + ", offerToken=" + this.f43615f + ", offerTokenArr=" + this.f43616g + ", explicitSubscriptionOffers=" + this.f43617h + ", developerBillingOption=" + this.f43618i + ", originalExternalTransactionId=" + this.f43619j + ", purchaseToken=" + this.f43620k + ", replacementMode=" + this.f43621l + ", subscriptionProductReplacementParams=" + this.f43622m + ")";
        }
    }

    static final class c extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f43623u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ W9.c f43624v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f43625w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Map f43626x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(W9.c cVar, String str, Map map, e eVar) {
            super(2, eVar);
            this.f43624v = cVar;
            this.f43625w = str;
            this.f43626x = map;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return new c(this.f43624v, this.f43625w, this.f43626x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f43623u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            this.f43624v.j(this.f43625w, this.f43626x);
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((c) m(n10, eVar)).t(D.f10906a);
        }
    }

    private f() {
    }

    private final void n(W9.c cVar, N n10, AtomicBoolean atomicBoolean, ConcurrentLinkedQueue concurrentLinkedQueue, String str, Map map, String str2, String str3, String str4, String str5) {
        Object objB;
        Object objB2;
        try {
            q.a aVar = q.f10928r;
            h(cVar, n10, atomicBoolean, concurrentLinkedQueue, str, map);
            objB = q.b(D.f10906a);
        } catch (Throwable th) {
            q.a aVar2 = q.f10928r;
            objB = q.b(r.a(th));
        }
        Throwable thD = q.d(objB);
        if (thD != null) {
            g.f43627a.b("buffer/send " + str5, thD);
            try {
                f43604a.h(cVar, n10, atomicBoolean, concurrentLinkedQueue, str2, O.l(v.a("code", str3), v.a("message", str4 + ": " + thD.getMessage())));
                objB2 = q.b(D.f10906a);
            } catch (Throwable th2) {
                q.a aVar3 = q.f10928r;
                objB2 = q.b(r.a(th2));
            }
            Throwable thD2 = q.d(objB2);
            if (thD2 != null) {
                g.f43627a.b("send error event", thD2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(W9.c cVar, N n10, AtomicBoolean atomicBoolean, ConcurrentLinkedQueue concurrentLinkedQueue, String str, String str2, InterfaceC1073h1 interfaceC1073h1) {
        ConcurrentLinkedQueue concurrentLinkedQueue2;
        AtomicBoolean atomicBoolean2;
        N n11;
        W9.c cVar2;
        Object objB;
        Object objB2;
        n.g(interfaceC1073h1, "p");
        f fVar = f43604a;
        try {
            q.a aVar = q.f10928r;
            try {
                fVar.h(cVar, n10, atomicBoolean, concurrentLinkedQueue, str, interfaceC1073h1.a());
                cVar2 = cVar;
                n11 = n10;
                atomicBoolean2 = atomicBoolean;
                concurrentLinkedQueue2 = concurrentLinkedQueue;
                try {
                    objB = q.b(D.f10906a);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    q.a aVar2 = q.f10928r;
                    objB = q.b(r.a(th2));
                }
            } catch (Throwable th3) {
                th = th3;
                cVar2 = cVar;
                n11 = n10;
                atomicBoolean2 = atomicBoolean;
                concurrentLinkedQueue2 = concurrentLinkedQueue;
            }
        } catch (Throwable th4) {
            th = th4;
            concurrentLinkedQueue2 = concurrentLinkedQueue;
            atomicBoolean2 = atomicBoolean;
            n11 = n10;
            cVar2 = cVar;
        }
        Throwable thD = q.d(objB);
        if (thD != null) {
            g.f43627a.b("buffer/send PURCHASE_UPDATED", thD);
            try {
                f43604a.h(cVar2, n11, atomicBoolean2, concurrentLinkedQueue2, str2, O.l(v.a("code", T.t.f10044z.a()), v.a("message", "Failed to process purchase update: " + thD.getMessage())));
                objB2 = q.b(D.f10906a);
            } catch (Throwable th5) {
                q.a aVar3 = q.f10928r;
                objB2 = q.b(r.a(th5));
            }
            Throwable thD2 = q.d(objB2);
            if (thD2 != null) {
                g.f43627a.b("send error event", thD2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(W9.c cVar, N n10, AtomicBoolean atomicBoolean, ConcurrentLinkedQueue concurrentLinkedQueue, String str, T t10) {
        Object objB;
        Object objB2;
        n.g(t10, "e");
        f fVar = f43604a;
        Map mapP = fVar.p(t10);
        try {
            q.a aVar = q.f10928r;
            fVar.h(cVar, n10, atomicBoolean, concurrentLinkedQueue, str, mapP);
            objB = q.b(D.f10906a);
        } catch (Throwable th) {
            q.a aVar2 = q.f10928r;
            objB = q.b(r.a(th));
        }
        Throwable thD = q.d(objB);
        if (thD != null) {
            g.f43627a.b("buffer/send PURCHASE_ERROR", thD);
            try {
                f43604a.h(cVar, n10, atomicBoolean, concurrentLinkedQueue, str, O.l(v.a("code", T.C.f9936z.a()), v.a("message", "Failed to emit purchase error: " + thD.getMessage())));
                objB2 = q.b(D.f10906a);
            } catch (Throwable th2) {
                q.a aVar3 = q.f10928r;
                objB2 = q.b(r.a(th2));
            }
            Throwable thD2 = q.d(objB2);
            if (thD2 != null) {
                g.f43627a.b("send fallback error event", thD2);
            }
        }
        Object obj = mapP.get("code");
        String strA = obj instanceof String ? (String) obj : null;
        if (strA == null) {
            strA = T.t.f10044z.a();
        }
        f fVar2 = f43604a;
        fVar2.l(strA, fVar2.o(mapP), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(W9.c cVar, N n10, AtomicBoolean atomicBoolean, ConcurrentLinkedQueue concurrentLinkedQueue, String str, String str2, O1 o10) {
        n.g(o10, "details");
        f43604a.n(cVar, n10, atomicBoolean, concurrentLinkedQueue, str, o10.a(), str2, "alternative-billing-not-available", "Failed to process user choice billing", "USER_CHOICE_BILLING");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(W9.c cVar, N n10, AtomicBoolean atomicBoolean, ConcurrentLinkedQueue concurrentLinkedQueue, String str, String str2, M8.r rVar) {
        n.g(rVar, "details");
        f43604a.n(cVar, n10, atomicBoolean, concurrentLinkedQueue, str, rVar.a(), str2, "developer-billing-error", "Failed to process developer provided billing", "DEVELOPER_PROVIDED_BILLING");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(W9.c cVar, N n10, AtomicBoolean atomicBoolean, ConcurrentLinkedQueue concurrentLinkedQueue, String str, String str2, InterfaceC1073h1 interfaceC1073h1) {
        n.g(interfaceC1073h1, "purchase");
        f43604a.n(cVar, n10, atomicBoolean, concurrentLinkedQueue, str, interfaceC1073h1.a(), str2, "subscription-billing-issue-error", "Failed to process subscription billing issue", "SUBSCRIPTION_BILLING_ISSUE");
    }

    public final void f(s sVar) {
        n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        n.f43798a.c("PROMISE_BUY_ITEM", sVar);
    }

    public final void g(C1075i0 c1075i0, a aVar) {
        n.g(c1075i0, "openIap");
        if (aVar == null) {
            return;
        }
        c1075i0.h(aVar.c());
        c1075i0.a(aVar.b());
        c1075i0.G1(aVar.e());
        c1075i0.E1(aVar.a());
        c1075i0.F1(aVar.d());
    }

    public final void h(W9.c cVar, N n10, AtomicBoolean atomicBoolean, ConcurrentLinkedQueue concurrentLinkedQueue, String str, Map map) {
        n.g(cVar, "module");
        n.g(n10, "scope");
        n.g(atomicBoolean, "connectionReady");
        n.g(concurrentLinkedQueue, "pendingEvents");
        n.g(str, "name");
        n.g(map, "payload");
        if (atomicBoolean.get()) {
            AbstractC3149k.d(n10, null, null, new c(cVar, str, map, null), 3, null);
            return;
        }
        if (concurrentLinkedQueue.size() >= 200) {
            concurrentLinkedQueue.poll();
            g.f43627a.j("pendingEvents overflow; dropping oldest");
        }
        concurrentLinkedQueue.add(v.a(str, map));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0037  */
    public final EnumC1052a1 i(String str) {
        String strH;
        String string;
        String strH2;
        if (str == null || (string = p308vc.q.f1(str).toString()) == null) {
            strH = null;
        } else {
            Locale locale = Locale.US;
            n.f(locale, "US");
            String lowerCase = string.toLowerCase(locale);
            n.f(lowerCase, "toLowerCase(...)");
            if (lowerCase == null || (strH2 = p308vc.q.H(lowerCase, "-", "", false, 4, null)) == null) {
                strH = null;
            } else {
                strH = p308vc.q.H(strH2, "_", "", false, 4, null);
            }
        }
        if (n.c(strH, "subs")) {
            return EnumC1052a1.Subs;
        }
        return n.c(strH, "all") ? EnumC1052a1.All : EnumC1052a1.InApp;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018d  */
    /* JADX WARN: Code duplicated, block: B:176:0x029c  */
    public final b j(Map map) {
        List listL;
        List listL2;
        List listL3;
        C1120p c1120pA;
        L1 l10;
        C1062e c1062e;
        Map map2 = map;
        n.g(map2, "params");
        Object obj = map2.get("request");
        Map map3 = obj instanceof Map ? (Map) obj : null;
        if (map3 != null) {
            Object obj2 = map3.get("google");
            Map map4 = obj2 instanceof Map ? (Map) obj2 : null;
            if (map4 == null) {
                Object obj3 = map3.get("android");
                map4 = obj3 instanceof Map ? (Map) obj3 : null;
            }
            if (map4 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map2.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (!n.c(str, "request")) {
                        linkedHashMap.put(str, value);
                    }
                }
                for (Map.Entry entry2 : map4.entrySet()) {
                    Object key = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (key instanceof String) {
                        linkedHashMap.put(key, value2);
                    }
                }
                map2 = linkedHashMap;
            }
        }
        Object obj4 = map2.get("type");
        String str2 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = map2.get("skus");
        List list = obj5 instanceof List ? (List) obj5 : null;
        if (list != null) {
            listL = new ArrayList();
            for (Object obj6 : list) {
                if (obj6 instanceof String) {
                    listL.add(obj6);
                }
            }
        } else {
            Object obj7 = map2.get("skuArr");
            List list2 = obj7 instanceof List ? (List) obj7 : null;
            if (list2 != null) {
                listL = new ArrayList();
                for (Object obj8 : list2) {
                    if (obj8 instanceof String) {
                        listL.add(obj8);
                    }
                }
            } else {
                listL = AbstractC1199u.l();
            }
        }
        List list3 = listL;
        Object obj9 = map2.get("obfuscatedAccountId");
        String str3 = obj9 instanceof String ? (String) obj9 : null;
        Object obj10 = map2.get("obfuscatedProfileId");
        String str4 = obj10 instanceof String ? (String) obj10 : null;
        Object obj11 = map2.get("isOfferPersonalized");
        Boolean bool = obj11 instanceof Boolean ? (Boolean) obj11 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Object obj12 = map2.get("offerTokenArr");
        List list4 = obj12 instanceof List ? (List) obj12 : null;
        if (list4 != null) {
            listL2 = new ArrayList();
            for (Object obj13 : list4) {
                if (obj13 instanceof String) {
                    listL2.add(obj13);
                }
            }
        } else {
            listL2 = AbstractC1199u.l();
        }
        List list5 = listL2;
        Object obj14 = map2.get("subscriptionOffers");
        List list6 = obj14 instanceof List ? (List) obj14 : null;
        if (list6 != null) {
            listL3 = new ArrayList();
            for (Object obj15 : list6) {
                Map map5 = obj15 instanceof Map ? (Map) obj15 : null;
                if (map5 == null) {
                    c1062e = null;
                } else {
                    Object obj16 = map5.get("sku");
                    String str5 = obj16 instanceof String ? (String) obj16 : null;
                    Object obj17 = map5.get("offerToken");
                    String str6 = obj17 instanceof String ? (String) obj17 : null;
                    if (str5 == null || str5.length() == 0 || str6 == null || str6.length() == 0) {
                        c1062e = null;
                    } else {
                        c1062e = new C1062e(str6, str5);
                    }
                }
                if (c1062e != null) {
                    listL3.add(c1062e);
                }
            }
        } else {
            listL3 = AbstractC1199u.l();
        }
        List list7 = listL3;
        Object obj18 = map2.get("purchaseToken");
        String str7 = obj18 instanceof String ? (String) obj18 : null;
        Object obj19 = map2.get("originalExternalTransactionId");
        String str8 = obj19 instanceof String ? (String) obj19 : null;
        Object obj20 = map2.get("replacementMode");
        Number number = obj20 instanceof Number ? (Number) obj20 : null;
        Object obj21 = map2.get("developerBillingOption");
        Map map6 = obj21 instanceof Map ? (Map) obj21 : null;
        if (map6 != null) {
            Set<Map.Entry> setEntrySet = map6.entrySet();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry3 : setEntrySet) {
                Object key2 = entry3.getKey();
                Object value3 = entry3.getValue();
                String str9 = key2 instanceof String ? (String) key2 : null;
                Pair pairA = str9 != null ? v.a(str9, value3) : null;
                if (pairA != null) {
                    arrayList.add(pairA);
                }
            }
            c1120pA = C1120p.f10711e.a(O.r(arrayList));
        } else {
            c1120pA = null;
        }
        Object obj22 = map2.get("subscriptionProductReplacementParams");
        Map map7 = obj22 instanceof Map ? (Map) obj22 : null;
        if (map7 != null) {
            Object obj23 = map7.get("oldProductId");
            String str10 = obj23 instanceof String ? (String) obj23 : null;
            Object obj24 = map7.get("replacementMode");
            String str11 = obj24 instanceof String ? (String) obj24 : null;
            if (str10 == null || str10.length() == 0 || str11 == null || str11.length() == 0) {
                l10 = null;
            } else {
                l10 = new L1(str10, f43604a.k(str11));
            }
        } else {
            l10 = null;
        }
        Object obj25 = map2.get("offerToken");
        return new b(str2, list3, str3, str4, zBooleanValue, obj25 instanceof String ? (String) obj25 : null, list5, list7, c1120pA, str8, str7, number, l10);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final M1 k(String str) {
        n.g(str, "mode");
        switch (str.hashCode()) {
            case -1392871445:
                if (str.equals("without-proration")) {
                    return M1.WithoutProration;
                }
                break;
            case -373837101:
                if (str.equals("keep-existing")) {
                    return M1.KeepExisting;
                }
                break;
            case 283606316:
                if (str.equals("charge-prorated-price")) {
                    return M1.ChargeProratedPrice;
                }
                break;
            case 647890911:
                if (str.equals("deferred")) {
                    return M1.Deferred;
                }
                break;
            case 804872087:
                if (str.equals("with-time-proration")) {
                    return M1.WithTimeProration;
                }
                break;
            case 833540420:
                if (str.equals("charge-full-price")) {
                    return M1.ChargeFullPrice;
                }
                break;
        }
        return M1.UnknownReplacementMode;
    }

    public final void l(String str, String str2, Exception exc) {
        n.g(str, "code");
        n.f43798a.g("PROMISE_BUY_ITEM", str, str2, exc);
    }

    public final void m(List list) {
        n.g(list, "purchases");
        n.f43798a.h("PROMISE_BUY_ITEM", list);
    }

    public final String o(Map map) {
        n.g(map, "payload");
        return "OPENIAP_ERROR_JSON:" + new JSONObject(map);
    }

    public final Map p(T t10) {
        n.g(t10, "error");
        return O.o(t10.h(), t10 instanceof T.A ? O.f(v.a("productId", ((T.A) t10).l())) : O.i());
    }

    public final a q(C1075i0 c1075i0, final W9.c cVar, final N n10, final AtomicBoolean atomicBoolean, final ConcurrentLinkedQueue concurrentLinkedQueue, final String str, final String str2, final String str3, final String str4, final String str5) {
        n.g(c1075i0, "openIap");
        n.g(cVar, "module");
        n.g(n10, "scope");
        n.g(atomicBoolean, "connectionReady");
        n.g(concurrentLinkedQueue, "pendingEvents");
        n.g(str, "eventPurchaseUpdated");
        n.g(str2, "eventPurchaseError");
        n.g(str3, "eventUserChoiceBilling");
        n.g(str4, "eventDeveloperProvidedBilling");
        n.g(str5, "eventSubscriptionBillingIssue");
        OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener = new OpenIapPurchaseUpdateListener() { // from class: u9.a
            @Override // dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener
            public final void onPurchaseUpdated(InterfaceC1073h1 interfaceC1073h1) {
                f.r(cVar, n10, atomicBoolean, concurrentLinkedQueue, str, str2, interfaceC1073h1);
            }
        };
        c1075i0.e(openIapPurchaseUpdateListener);
        OpenIapPurchaseErrorListener openIapPurchaseErrorListener = new OpenIapPurchaseErrorListener() { // from class: u9.b
            @Override // dev.hyo.openiap.listener.OpenIapPurchaseErrorListener
            public final void onPurchaseError(T t10) {
                f.s(cVar, n10, atomicBoolean, concurrentLinkedQueue, str2, t10);
            }
        };
        c1075i0.c(openIapPurchaseErrorListener);
        OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener = new OpenIapUserChoiceBillingListener() { // from class: u9.c
            @Override // dev.hyo.openiap.listener.OpenIapUserChoiceBillingListener
            public final void onUserChoiceBilling(O1 o10) {
                f.t(cVar, n10, atomicBoolean, concurrentLinkedQueue, str3, str2, o10);
            }
        };
        c1075i0.y0(openIapUserChoiceBillingListener);
        OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener = new OpenIapDeveloperProvidedBillingListener() { // from class: u9.d
            @Override // dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener
            public final void onDeveloperProvidedBilling(M8.r rVar) {
                f.u(cVar, n10, atomicBoolean, concurrentLinkedQueue, str4, str2, rVar);
            }
        };
        c1075i0.w0(openIapDeveloperProvidedBillingListener);
        OpenIapSubscriptionBillingIssueListener openIapSubscriptionBillingIssueListener = new OpenIapSubscriptionBillingIssueListener() { // from class: u9.e
            @Override // dev.hyo.openiap.listener.OpenIapSubscriptionBillingIssueListener
            public final void onSubscriptionBillingIssue(InterfaceC1073h1 interfaceC1073h1) {
                f.v(cVar, n10, atomicBoolean, concurrentLinkedQueue, str5, str2, interfaceC1073h1);
            }
        };
        c1075i0.x0(openIapSubscriptionBillingIssueListener);
        return new a(openIapPurchaseUpdateListener, openIapPurchaseErrorListener, openIapUserChoiceBillingListener, openIapDeveloperProvidedBillingListener, openIapSubscriptionBillingIssueListener);
    }
}
