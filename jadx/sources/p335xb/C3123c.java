package p335xb;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;

/* JADX INFO: renamed from: xb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3123c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3123c f45230a = new C3123c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f45231b;

    /* JADX INFO: renamed from: xb.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f45232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f45233b;

        public a(Method method, Method method2) {
            this.f45232a = method;
            this.f45233b = method2;
        }

        public final Method a() {
            return this.f45233b;
        }

        public final Method b() {
            return this.f45232a;
        }
    }

    private C3123c() {
    }

    public final a a(Member member) {
        n.g(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new a(cls.getMethod("getParameters", null), AbstractC3126f.j(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }

    public final List b(Member member) throws IllegalAccessException, InvocationTargetException {
        Method methodA;
        n.g(member, "member");
        a aVarA = f45231b;
        if (aVarA == null) {
            synchronized (this) {
                aVarA = f45231b;
                if (aVarA == null) {
                    aVarA = f45230a.a(member);
                    f45231b = aVarA;
                }
            }
        }
        Method methodB = aVarA.b();
        if (methodB == null || (methodA = aVarA.a()) == null) {
            return null;
        }
        Object objInvoke = methodB.invoke(member, null);
        n.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = methodA.invoke(obj, null);
            n.e(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
