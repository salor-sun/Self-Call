package p338y0;

import I0.e;
import I0.r;
import Na.AbstractC1199u;
import P.i;
import P.l;
import P.m;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i f45519a = l.e(new Function2() { // from class: y0.A0
        @Override // kotlin.jvm.functions.Function2
        public final Object w(Object obj, Object obj2) {
            return G0.i((m) obj, (D) obj2);
        }
    }, new Function1() { // from class: y0.B0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return G0.j(obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i f45520b = l.e(new Function2() { // from class: y0.C0
        @Override // kotlin.jvm.functions.Function2
        public final Object w(Object obj, Object obj2) {
            return G0.g((m) obj, (e) obj2);
        }
    }, new Function1() { // from class: y0.D0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return G0.h(obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i f45521c = l.e(new Function2() { // from class: y0.E0
        @Override // kotlin.jvm.functions.Function2
        public final Object w(Object obj, Object obj2) {
            return G0.k((m) obj, (r) obj2);
        }
    }, new Function1() { // from class: y0.F0
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return G0.l(obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(m mVar, e eVar) {
        return Integer.valueOf(eVar.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e h(Object obj) {
        n.e(obj, "null cannot be cast to non-null type kotlin.Int");
        return e.c(e.d(((Integer) obj).intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(m mVar, D d10) {
        return AbstractC1199u.g(z0.Z0(Boolean.valueOf(d10.b())), z0.Z0(C3214h.d(d10.a())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D j(Object obj) {
        n.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
        n.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        Object obj3 = list.get(1);
        C3214h c3214h = obj3 != null ? (C3214h) obj3 : null;
        n.d(c3214h);
        return new D(c3214h.j(), zBooleanValue, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(m mVar, r rVar) {
        return AbstractC1199u.g(z0.Z0(r.b.d(rVar.b())), z0.Z0(Boolean.valueOf(rVar.c())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r l(Object obj) {
        n.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        r.b bVar = obj2 != null ? (r.b) obj2 : null;
        n.d(bVar);
        int iJ = bVar.j();
        Object obj3 = list.get(1);
        Boolean bool = obj3 != null ? (Boolean) obj3 : null;
        n.d(bool);
        return new r(iJ, bool.booleanValue(), null);
    }

    public static final i m(e.a aVar) {
        return f45520b;
    }

    public static final i n(r.a aVar) {
        return f45521c;
    }

    public static final i o(D.a aVar) {
        return f45519a;
    }
}
