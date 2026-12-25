package p167lb;

import Ma.v;
import Na.AbstractC1199u;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import p125ib.f;
import p125ib.n;
import p139jb.d;

/* JADX INFO: renamed from: lb.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2621h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC2607a f39059a = AbstractC2609b.a(C2611c.f39029q);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC2607a f39060b = AbstractC2609b.a(C2613d.f39032q);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC2607a f39061c = AbstractC2609b.a(C2615e.f39046q);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC2607a f39062d = AbstractC2609b.a(C2617f.f39051q);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AbstractC2607a f39063e = AbstractC2609b.a(C2619g.f39056q);

    /* JADX INFO: Access modifiers changed from: private */
    public static final n a(Class cls) {
        p026bb.n.g(cls, "it");
        return d.b(m(cls), AbstractC1199u.l(), false, AbstractC1199u.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap b(Class cls) {
        p026bb.n.g(cls, "it");
        return new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n c(Class cls) {
        p026bb.n.g(cls, "it");
        return d.b(m(cls), AbstractC1199u.l(), true, AbstractC1199u.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final X d(Class cls) {
        p026bb.n.g(cls, "it");
        return new X(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2649v0 e(Class cls) {
        p026bb.n.g(cls, "it");
        return new C2649v0(cls);
    }

    public static final n k(Class cls, List list, boolean z10) {
        p026bb.n.g(cls, "jClass");
        p026bb.n.g(list, "arguments");
        if (list.isEmpty()) {
            return z10 ? (n) f39062d.a(cls) : (n) f39061c.a(cls);
        }
        return l(cls, list, z10);
    }

    private static final n l(Class cls, List list, boolean z10) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f39063e.a(cls);
        Pair pairA = v.a(list, Boolean.valueOf(z10));
        Object obj = concurrentHashMap.get(pairA);
        if (obj == null) {
            n nVarB = d.b(m(cls), list, z10, AbstractC1199u.l());
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(pairA, nVarB);
            obj = objPutIfAbsent == null ? nVarB : objPutIfAbsent;
        }
        p026bb.n.f(obj, "getOrPut(...)");
        return (n) obj;
    }

    public static final X m(Class cls) {
        p026bb.n.g(cls, "jClass");
        Object objA = f39059a.a(cls);
        p026bb.n.e(objA, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (X) objA;
    }

    public static final f n(Class cls) {
        p026bb.n.g(cls, "jClass");
        return (f) f39060b.a(cls);
    }
}
