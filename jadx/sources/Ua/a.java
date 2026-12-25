package Ua;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: Ua.a$a, reason: collision with other inner class name */
    private static final class C0249a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0249a f17476a = new C0249a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f17477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f17478c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            n.d(methods);
            int length = methods.length;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i10];
                if (n.c(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    n.f(parameterTypes, "getParameterTypes(...)");
                    if (n.c(AbstractC1193n.w0(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i10++;
            }
            f17477b = method2;
            for (Method method3 : methods) {
                if (n.c(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f17478c = method;
        }

        private C0249a() {
        }
    }

    public void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        n.g(th, "cause");
        n.g(th2, "exception");
        Method method = C0249a.f17477b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public p083fb.c b() {
        return new p083fb.b();
    }

    public List c(Throwable th) {
        Object objInvoke;
        List listE;
        n.g(th, "exception");
        Method method = C0249a.f17478c;
        return (method == null || (objInvoke = method.invoke(th, null)) == null || (listE = AbstractC1193n.e((Throwable[]) objInvoke)) == null) ? AbstractC1199u.l() : listE;
    }
}
