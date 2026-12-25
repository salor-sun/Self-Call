package Cc;

import kotlin.jvm.functions.Function2;
import p336xc.R0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f2607a = new D("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function2 f2608b = new Function2() { // from class: Cc.H
        @Override // kotlin.jvm.functions.Function2
        public final Object w(Object obj, Object obj2) {
            return K.d(obj, (Qa.i.b) obj2);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Function2 f2609c = new Function2() { // from class: Cc.I
        @Override // kotlin.jvm.functions.Function2
        public final Object w(Object obj, Object obj2) {
            return K.e((R0) obj, (Qa.i.b) obj2);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Function2 f2610d = new Function2() { // from class: Cc.J
        @Override // kotlin.jvm.functions.Function2
        public final Object w(Object obj, Object obj2) {
            return K.h((O) obj, (Qa.i.b) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj, Qa.i.b bVar) {
        if (!(bVar instanceof R0)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final R0 e(R0 r10, Qa.i.b bVar) {
        if (r10 != null) {
            return r10;
        }
        if (bVar instanceof R0) {
            return (R0) bVar;
        }
        return null;
    }

    public static final void f(Qa.i iVar, Object obj) {
        if (obj == f2607a) {
            return;
        }
        if (obj instanceof O) {
            ((O) obj).b(iVar);
            return;
        }
        Object objM0 = iVar.M0(null, f2609c);
        p026bb.n.e(objM0, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((R0) objM0).G0(iVar, obj);
    }

    public static final Object g(Qa.i iVar) {
        Object objM0 = iVar.M0(0, f2608b);
        p026bb.n.d(objM0);
        return objM0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final O h(O o10, Qa.i.b bVar) {
        if (bVar instanceof R0) {
            R0 r10 = (R0) bVar;
            o10.a(r10, r10.B(o10.f2613a));
        }
        return o10;
    }

    public static final Object i(Qa.i iVar, Object obj) {
        if (obj == null) {
            obj = g(iVar);
        }
        if (obj == 0) {
            return f2607a;
        }
        if (obj instanceof Integer) {
            return iVar.M0(new O(iVar, ((Number) obj).intValue()), f2610d);
        }
        p026bb.n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((R0) obj).B(iVar);
    }
}
