package X2;

import G.H;
import G.W0;
import Ma.InterfaceC1149a;
import Ma.q;
import Ma.r;
import W2.i;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final W0 f18440a;

    static {
        Object objB;
        W0 w10;
        try {
            q.a aVar = q.f10928r;
            ClassLoader classLoader = i.class.getClassLoader();
            n.d(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            n.f(annotations, "getAnnotations(...)");
            int length = annotations.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof W0) {
                        w10 = (W0) objInvoke;
                        break;
                    }
                } else if (!(annotations[i10] instanceof InterfaceC1149a)) {
                    i10++;
                }
                w10 = null;
                break;
            }
            objB = q.b(w10);
        } catch (Throwable th) {
            q.a aVar2 = q.f10928r;
            objB = q.b(r.a(th));
        }
        W0 w0J = (W0) (q.f(objB) ? null : objB);
        if (w0J == null) {
            w0J = H.j(new p012ab.a() { // from class: X2.a
                @Override // p012ab.a
                public final Object invoke() {
                    return b.b();
                }
            });
        }
        f18440a = w0J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i b() {
        throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
    }

    public static final W0 c() {
        return f18440a;
    }
}
