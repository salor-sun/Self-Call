package N8;

import M8.C1107k1;
import M8.C1130s1;
import M8.C1136u1;
import M8.EnumC1059d;
import M8.EnumC1074i;
import M8.EnumC1143x;
import M8.InterfaceC1073h1;
import M8.O1;
import M8.T;
import M8.y1;
import Na.AbstractC1199u;
import Na.X;
import dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener;
import dev.hyo.openiap.listener.OpenIapPurchaseErrorListener;
import dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener;
import dev.hyo.openiap.listener.OpenIapSubscriptionBillingIssueListener;
import dev.hyo.openiap.listener.OpenIapUserChoiceBillingListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.D;
import p336xc.C3157o;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    static final class a implements OpenIapDeveloperProvidedBillingListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f11521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ D f11522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ D f11523c;

        a(Function1 function1, D d10, D d11) {
            this.f11521a = function1;
            this.f11522b = d10;
            this.f11523c = d11;
        }

        @Override // dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener
        public final void onDeveloperProvidedBilling(M8.r rVar) {
            OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener;
            p026bb.n.g(rVar, "details");
            Function1 function1 = this.f11521a;
            Object obj = this.f11522b.f27317q;
            m mVar = null;
            if (obj == null) {
                p026bb.n.t("listener");
                openIapDeveloperProvidedBillingListener = null;
            } else {
                openIapDeveloperProvidedBillingListener = (OpenIapDeveloperProvidedBillingListener) obj;
            }
            function1.c(openIapDeveloperProvidedBillingListener);
            Object obj2 = this.f11523c.f27317q;
            if (obj2 == null) {
                p026bb.n.t("resumer");
            } else {
                mVar = (m) obj2;
            }
            mVar.d(rVar);
        }
    }

    static final class b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1 f11524q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ D f11525r;

        b(Function1 function1, D d10) {
            this.f11524q = function1;
            this.f11525r = d10;
        }

        public final void a() {
            OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener;
            Function1 function1 = this.f11524q;
            Object obj = this.f11525r.f27317q;
            if (obj == null) {
                p026bb.n.t("listener");
                openIapDeveloperProvidedBillingListener = null;
            } else {
                openIapDeveloperProvidedBillingListener = (OpenIapDeveloperProvidedBillingListener) obj;
            }
            function1.c(openIapDeveloperProvidedBillingListener);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    static final class c implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1 f11526q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ d f11527r;

        c(Function1 function1, d dVar) {
            this.f11526q = function1;
            this.f11527r = dVar;
        }

        public final void a() {
            this.f11526q.c(this.f11527r);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    public static final class d implements OpenIapPurchaseErrorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f11528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ D f11529b;

        d(Function1 function1, D d10) {
            this.f11528a = function1;
            this.f11529b = d10;
        }

        @Override // dev.hyo.openiap.listener.OpenIapPurchaseErrorListener
        public void onPurchaseError(T t10) {
            m mVar;
            p026bb.n.g(t10, "error");
            this.f11528a.c(this);
            Object obj = this.f11529b.f27317q;
            if (obj == null) {
                p026bb.n.t("resumer");
                mVar = null;
            } else {
                mVar = (m) obj;
            }
            mVar.d(j.q(t10));
        }
    }

    static final class e implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1 f11530q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ f f11531r;

        e(Function1 function1, f fVar) {
            this.f11530q = function1;
            this.f11531r = fVar;
        }

        public final void a() {
            this.f11530q.c(this.f11531r);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    public static final class f implements OpenIapPurchaseUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f11532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ D f11533b;

        f(Function1 function1, D d10) {
            this.f11532a = function1;
            this.f11533b = d10;
        }

        @Override // dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener
        public void onPurchaseUpdated(InterfaceC1073h1 interfaceC1073h1) {
            m mVar;
            p026bb.n.g(interfaceC1073h1, "purchase");
            this.f11532a.c(this);
            Object obj = this.f11533b.f27317q;
            if (obj == null) {
                p026bb.n.t("resumer");
                mVar = null;
            } else {
                mVar = (m) obj;
            }
            mVar.d(interfaceC1073h1);
        }
    }

    static final class g implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1 f11534q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ h f11535r;

        g(Function1 function1, h hVar) {
            this.f11534q = function1;
            this.f11535r = hVar;
        }

        public final void a() {
            this.f11534q.c(this.f11535r);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    public static final class h implements OpenIapSubscriptionBillingIssueListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f11536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ D f11537b;

        h(Function1 function1, D d10) {
            this.f11536a = function1;
            this.f11537b = d10;
        }

        @Override // dev.hyo.openiap.listener.OpenIapSubscriptionBillingIssueListener
        public void onSubscriptionBillingIssue(InterfaceC1073h1 interfaceC1073h1) {
            m mVar;
            p026bb.n.g(interfaceC1073h1, "purchase");
            this.f11536a.c(this);
            Object obj = this.f11537b.f27317q;
            if (obj == null) {
                p026bb.n.t("resumer");
                mVar = null;
            } else {
                mVar = (m) obj;
            }
            mVar.d(interfaceC1073h1);
        }
    }

    static final class i implements OpenIapUserChoiceBillingListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f11538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ D f11539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ D f11540c;

        i(Function1 function1, D d10, D d11) {
            this.f11538a = function1;
            this.f11539b = d10;
            this.f11540c = d11;
        }

        @Override // dev.hyo.openiap.listener.OpenIapUserChoiceBillingListener
        public final void onUserChoiceBilling(O1 o10) {
            OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener;
            p026bb.n.g(o10, "details");
            Function1 function1 = this.f11538a;
            Object obj = this.f11539b.f27317q;
            m mVar = null;
            if (obj == null) {
                p026bb.n.t("listener");
                openIapUserChoiceBillingListener = null;
            } else {
                openIapUserChoiceBillingListener = (OpenIapUserChoiceBillingListener) obj;
            }
            function1.c(openIapUserChoiceBillingListener);
            Object obj2 = this.f11540c.f27317q;
            if (obj2 == null) {
                p026bb.n.t("resumer");
            } else {
                mVar = (m) obj2;
            }
            mVar.d(o10);
        }
    }

    /* JADX INFO: renamed from: N8.j$j, reason: collision with other inner class name */
    static final class C0165j implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1 f11541q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ D f11542r;

        C0165j(Function1 function1, D d10) {
            this.f11541q = function1;
            this.f11542r = d10;
        }

        public final void a() {
            OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener;
            Function1 function1 = this.f11541q;
            Object obj = this.f11542r.f27317q;
            if (obj == null) {
                p026bb.n.t("listener");
                openIapUserChoiceBillingListener = null;
            } else {
                openIapUserChoiceBillingListener = (OpenIapUserChoiceBillingListener) obj;
            }
            function1.c(openIapUserChoiceBillingListener);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    public static final Object a(boolean z10, boolean z11, Object obj, Object obj2, boolean z12) {
        if (z10 && !z11) {
            return obj2 == null ? obj : obj2;
        }
        if (z10 || !z12) {
            return null;
        }
        return obj2;
    }

    public static final Void b(T t10, Function1 function1) throws T {
        p026bb.n.g(t10, "error");
        p026bb.n.g(function1, "emitError");
        function1.c(t10);
        throw t10;
    }

    public static final boolean c(EnumC1059d enumC1059d, Set set) {
        p026bb.n.g(set, "billingPrograms");
        if (enumC1059d == null) {
            enumC1059d = EnumC1059d.None;
        }
        if (enumC1059d == EnumC1059d.None) {
            return false;
        }
        Set<EnumC1074i> set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return false;
        }
        for (EnumC1074i enumC1074i : set2) {
            if (enumC1059d != EnumC1059d.UserChoice || enumC1074i != EnumC1074i.UserChoiceBilling) {
                return true;
            }
        }
        return false;
    }

    public static final boolean d(long j10, long j11, boolean z10, boolean z11) {
        return j10 == j11 && z10 && z11;
    }

    public static final boolean e(double d10, Collection collection, Set set, double d11) {
        p026bb.n.g(collection, "productIds");
        p026bb.n.g(set, "requestedSkus");
        if (d10 < d11) {
            return false;
        }
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return false;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (set.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(int i10, boolean z10) {
        return !z10 || i10 == 1;
    }

    public static final Object g(Function1 function1, Function1 function2, Qa.e eVar) {
        OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener;
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        D d10 = new D();
        D d11 = new D();
        d11.f27317q = new a(function2, d11, d10);
        d10.f27317q = n.a(c3157o, new b(function2, d11));
        Object obj = d11.f27317q;
        OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener2 = null;
        if (obj == null) {
            p026bb.n.t("listener");
            openIapDeveloperProvidedBillingListener = null;
        } else {
            openIapDeveloperProvidedBillingListener = (OpenIapDeveloperProvidedBillingListener) obj;
        }
        function1.c(openIapDeveloperProvidedBillingListener);
        if (!c3157o.b()) {
            Object obj2 = d11.f27317q;
            if (obj2 == null) {
                p026bb.n.t("listener");
            } else {
                openIapDeveloperProvidedBillingListener2 = (OpenIapDeveloperProvidedBillingListener) obj2;
            }
            function2.c(openIapDeveloperProvidedBillingListener2);
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW;
    }

    public static final Object h(Function1 function1, Function1 function2, Qa.e eVar) {
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        D d10 = new D();
        d dVar = new d(function2, d10);
        d10.f27317q = n.a(c3157o, new c(function2, dVar));
        function1.c(dVar);
        if (!c3157o.b()) {
            function2.c(dVar);
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW;
    }

    public static final Object i(Function1 function1, Function1 function2, Qa.e eVar) {
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        D d10 = new D();
        f fVar = new f(function2, d10);
        d10.f27317q = n.a(c3157o, new e(function2, fVar));
        function1.c(fVar);
        if (!c3157o.b()) {
            function2.c(fVar);
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW;
    }

    public static final Object j(Function1 function1, Function1 function2, Qa.e eVar) {
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        D d10 = new D();
        h hVar = new h(function2, d10);
        d10.f27317q = n.a(c3157o, new g(function2, hVar));
        function1.c(hVar);
        if (!c3157o.b()) {
            function2.c(hVar);
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW;
    }

    public static final Object k(Function1 function1, Function1 function2, Qa.e eVar) {
        OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener;
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        D d10 = new D();
        D d11 = new D();
        d11.f27317q = new i(function2, d11, d10);
        d10.f27317q = n.a(c3157o, new C0165j(function2, d11));
        Object obj = d11.f27317q;
        OpenIapUserChoiceBillingListener openIapUserChoiceBillingListener2 = null;
        if (obj == null) {
            p026bb.n.t("listener");
            openIapUserChoiceBillingListener = null;
        } else {
            openIapUserChoiceBillingListener = (OpenIapUserChoiceBillingListener) obj;
        }
        function1.c(openIapUserChoiceBillingListener);
        if (!c3157o.b()) {
            Object obj2 = d11.f27317q;
            if (obj2 == null) {
                p026bb.n.t("listener");
            } else {
                openIapUserChoiceBillingListener2 = (OpenIapUserChoiceBillingListener) obj2;
            }
            function2.c(openIapUserChoiceBillingListener2);
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW;
    }

    public static final String l(String str) throws T.C {
        String string;
        if (str != null && (string = p308vc.q.f1(str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        throw new T.C("Store returned no authoritative storefront country code");
    }

    public static final Set m(Set set, EnumC1074i enumC1074i) {
        p026bb.n.g(set, "pendingPrograms");
        Set setB = X.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (((EnumC1074i) obj) != EnumC1074i.Unspecified) {
                arrayList.add(obj);
            }
        }
        setB.addAll(arrayList);
        if (enumC1074i != null) {
            if (enumC1074i == EnumC1074i.Unspecified) {
                enumC1074i = null;
            }
            if (enumC1074i != null) {
                setB.add(enumC1074i);
            }
        }
        return X.a(setB);
    }

    public static final Integer n(String str, String str2, Integer num, boolean z10) {
        if (z10) {
            return null;
        }
        if (num == null) {
            return (str == null || p308vc.q.i0(str) || !(str2 == null || p308vc.q.i0(str2))) ? null : 5;
        }
        return num;
    }

    public static final int o(String str, String str2) {
        List<String> listO = AbstractC1199u.o(str, str2);
        if (listO != null && listO.isEmpty()) {
            return 0;
        }
        int i10 = 0;
        for (String str3 : listO) {
            if (!(str3 == null || p308vc.q.i0(str3)) && (i10 = i10 + 1) < 0) {
                AbstractC1199u.u();
            }
        }
        return i10;
    }

    public static final N8.i p(C1136u1 c1136u1) {
        p026bb.n.g(c1136u1, "<this>");
        C1136u1.b bVarA = c1136u1.a();
        if (bVarA instanceof C1136u1.b.a) {
            C1136u1.b.a aVar = (C1136u1.b.a) bVarA;
            C1130s1 c1130s1B = aVar.a().b();
            if (c1130s1B == null && (c1130s1B = aVar.a().a()) == null) {
                throw new IllegalArgumentException("Google purchase parameters are required (use 'google' field)");
            }
            return new N8.i(c1130s1B.e(), c1130s1B.f(), c1130s1B.b(), c1130s1B.c(), c1130s1B.d(), null, null, null, null, null, c1130s1B.a(), c1136u1.b(), c1136u1.c());
        }
        if (!(bVarA instanceof C1136u1.b.C0158b)) {
            throw new Ma.n();
        }
        C1136u1.b.C0158b c0158b = (C1136u1.b.C0158b) bVarA;
        y1 y1VarB = c0158b.a().b();
        if (y1VarB == null && (y1VarB = c0158b.a().a()) == null) {
            throw new IllegalArgumentException("Google subscription parameters are required (use 'google' field)");
        }
        return new N8.i(y1VarB.g(), y1VarB.j(), y1VarB.b(), y1VarB.c(), null, y1VarB.e(), y1VarB.d(), y1VarB.f(), y1VarB.h(), y1VarB.i(), y1VarB.a(), c1136u1.b(), c1136u1.c());
    }

    public static final C1107k1 q(T t10) {
        Object objB;
        p026bb.n.g(t10, "<this>");
        try {
            Ma.q.a aVar = Ma.q.f10928r;
            objB = Ma.q.b(EnumC1143x.f10854r.a(t10.d()));
        } catch (Throwable th) {
            Ma.q.a aVar2 = Ma.q.f10928r;
            objB = Ma.q.b(Ma.r.a(th));
        }
        if (Ma.q.d(objB) != null) {
            objB = EnumC1143x.Unknown;
        }
        EnumC1143x enumC1143x = (EnumC1143x) objB;
        T.v vVar = t10 instanceof T.v ? (T.v) t10 : null;
        String strL = t10 instanceof T.A ? ((T.A) t10).l() : t10.f();
        String strE = t10.e();
        String message = t10.getMessage();
        Integer numN = vVar != null ? vVar.n() : null;
        return new C1107k1(enumC1143x, strE, vVar != null ? vVar.o() : null, message, strL, vVar != null ? vVar.l() : null, vVar != null ? vVar.m() : null, numN, t10.g());
    }
}
