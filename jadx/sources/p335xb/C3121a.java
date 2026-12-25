package p335xb;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p026bb.n;

/* JADX INFO: renamed from: xb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3121a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3121a f45220a = new C3121a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C0614a f45221b;

    /* JADX INFO: renamed from: xb.a$a, reason: collision with other inner class name */
    public static final class C0614a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f45222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f45223b;

        public C0614a(Method method, Method method2) {
            this.f45222a = method;
            this.f45223b = method2;
        }

        public final Method a() {
            return this.f45223b;
        }

        public final Method b() {
            return this.f45222a;
        }
    }

    private C3121a() {
    }

    private final C0614a a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new C0614a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
        } catch (NoSuchMethodException unused) {
            return new C0614a(null, null);
        }
    }

    private final C0614a b(Object obj) {
        C0614a c0614a = f45221b;
        if (c0614a != null) {
            return c0614a;
        }
        C0614a c0614aA = a(obj);
        f45221b = c0614aA;
        return c0614aA;
    }

    public final Method c(Object obj) throws IllegalAccessException, InvocationTargetException {
        n.g(obj, "recordComponent");
        Method methodA = b(obj).a();
        if (methodA == null) {
            return null;
        }
        Object objInvoke = methodA.invoke(obj, null);
        n.e(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    public final Class d(Object obj) throws IllegalAccessException, InvocationTargetException {
        n.g(obj, "recordComponent");
        Method methodB = b(obj).b();
        if (methodB == null) {
            return null;
        }
        Object objInvoke = methodB.invoke(obj, null);
        n.e(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }
}
