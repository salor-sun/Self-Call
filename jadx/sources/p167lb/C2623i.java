package p167lb;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: renamed from: lb.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2623i extends AbstractC2607a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f39065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap f39066b;

    public C2623i(Function1 function1) {
        n.g(function1, "compute");
        this.f39065a = function1;
        this.f39066b = new ConcurrentHashMap();
    }

    @Override // p167lb.AbstractC2607a
    public Object a(Class cls) {
        n.g(cls, "key");
        ConcurrentHashMap concurrentHashMap = this.f39066b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return obj;
        }
        Object objC = this.f39065a.c(cls);
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, objC);
        return objPutIfAbsent == null ? objC : objPutIfAbsent;
    }
}
