package p291u9;

import L9.s;
import M8.T;
import Na.AbstractC1199u;
import com.facebook.react.bridge.BaseJavaModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f43798a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f43799b = new ConcurrentHashMap();

    private n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CopyOnWriteArrayList d(String str) {
        p026bb.n.g(str, "it");
        return new CopyOnWriteArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CopyOnWriteArrayList e(Function1 function1, Object obj) {
        return (CopyOnWriteArrayList) function1.c(obj);
    }

    public final void c(String str, s sVar) {
        p026bb.n.g(str, "key");
        p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        ConcurrentHashMap concurrentHashMap = f43799b;
        final Function1 function1 = new Function1() { // from class: u9.l
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return n.d((String) obj);
            }
        };
        ((CopyOnWriteArrayList) concurrentHashMap.computeIfAbsent(str, new Function() { // from class: u9.m
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return n.e(function1, obj);
            }
        })).add(sVar);
    }

    public final void f() {
        Collection<CopyOnWriteArrayList> collectionValues = f43799b.values();
        p026bb.n.f(collectionValues, "<get-values>(...)");
        ArrayList<s> arrayList = new ArrayList();
        for (CopyOnWriteArrayList copyOnWriteArrayList : collectionValues) {
            p026bb.n.d(copyOnWriteArrayList);
            AbstractC1199u.B(arrayList, AbstractC1199u.U0(copyOnWriteArrayList));
        }
        for (s sVar : arrayList) {
            p026bb.n.d(sVar);
            o.a(sVar, T.x.f10071z.a(), "Connection has been closed", null);
        }
        f43799b.clear();
    }

    public final void g(String str, String str2, String str3, Exception exc) {
        p026bb.n.g(str, "key");
        p026bb.n.g(str2, "code");
        CopyOnWriteArrayList<s> copyOnWriteArrayList = (CopyOnWriteArrayList) f43799b.get(str);
        if (copyOnWriteArrayList != null) {
            for (s sVar : copyOnWriteArrayList) {
                p026bb.n.d(sVar);
                o.a(sVar, str2, str3, exc);
            }
        }
        f43799b.remove(str);
    }

    public final void h(String str, Object obj) {
        p026bb.n.g(str, "key");
        CopyOnWriteArrayList<s> copyOnWriteArrayList = (CopyOnWriteArrayList) f43799b.get(str);
        if (copyOnWriteArrayList != null) {
            for (s sVar : copyOnWriteArrayList) {
                p026bb.n.d(sVar);
                o.b(sVar, obj);
            }
        }
        f43799b.remove(str);
    }
}
