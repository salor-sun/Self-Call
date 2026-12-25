package Sa;

import java.lang.reflect.Method;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f16257a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f16258b = new a(null, null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f16259c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f16260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f16261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f16262c;

        public a(Method method, Method method2, Method method3) {
            this.f16260a = method;
            this.f16261b = method2;
            this.f16262c = method3;
        }
    }

    private i() {
    }

    private final a a(Sa.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", null), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            f16259c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f16258b;
            f16259c = aVar3;
            return aVar3;
        }
    }

    public final String b(Sa.a aVar) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        n.g(aVar, "continuation");
        a aVarA = f16259c;
        if (aVarA == null) {
            aVarA = a(aVar);
        }
        if (aVarA != f16258b && (method = aVarA.f16260a) != null && (objInvoke = method.invoke(aVar.getClass(), null)) != null && (method2 = aVarA.f16261b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = aVarA.f16262c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                return (String) objInvoke3;
            }
        }
        return null;
    }
}
