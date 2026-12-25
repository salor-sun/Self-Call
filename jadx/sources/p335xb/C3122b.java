package p335xb;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p026bb.n;

/* JADX INFO: renamed from: xb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3122b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3122b f45224a = new C3122b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f45225b;

    /* JADX INFO: renamed from: xb.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f45226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f45227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f45228c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Method f45229d;

        public a(Method method, Method method2, Method method3, Method method4) {
            this.f45226a = method;
            this.f45227b = method2;
            this.f45228c = method3;
            this.f45229d = method4;
        }

        public final Method a() {
            return this.f45227b;
        }

        public final Method b() {
            return this.f45229d;
        }

        public final Method c() {
            return this.f45228c;
        }

        public final Method d() {
            return this.f45226a;
        }
    }

    private C3122b() {
    }

    private final a a() {
        try {
            return new a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null, null, null);
        }
    }

    private final a b() {
        a aVar = f45225b;
        if (aVar != null) {
            return aVar;
        }
        a aVarA = a();
        f45225b = aVarA;
        return aVarA;
    }

    public final Class[] c(Class cls) throws IllegalAccessException, InvocationTargetException {
        n.g(cls, "clazz");
        Method methodA = b().a();
        if (methodA == null) {
            return null;
        }
        Object objInvoke = methodA.invoke(cls, null);
        n.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) objInvoke;
    }

    public final Object[] d(Class cls) {
        n.g(cls, "clazz");
        Method methodB = b().b();
        if (methodB == null) {
            return null;
        }
        return (Object[]) methodB.invoke(cls, null);
    }

    public final Boolean e(Class cls) throws IllegalAccessException, InvocationTargetException {
        n.g(cls, "clazz");
        Method methodC = b().c();
        if (methodC == null) {
            return null;
        }
        Object objInvoke = methodC.invoke(cls, null);
        n.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }

    public final Boolean f(Class cls) throws IllegalAccessException, InvocationTargetException {
        n.g(cls, "clazz");
        Method methodD = b().d();
        if (methodD == null) {
            return null;
        }
        Object objInvoke = methodD.invoke(cls, null);
        n.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }
}
