package p339y1;

import G.H;
import G.W0;
import Ma.InterfaceC1149a;
import Ma.q;
import androidx.lifecycle.r;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import p012ab.a;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final W0 f45683a;

    static {
        Object objB;
        W0 w10;
        try {
            q.a aVar = q.f10928r;
            ClassLoader classLoader = r.class.getClassLoader();
            n.d(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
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
            objB = q.b(Ma.r.a(th));
        }
        W0 w0J = (W0) (q.f(objB) ? null : objB);
        if (w0J == null) {
            w0J = H.j(new a() { // from class: y1.a
                @Override // p012ab.a
                public final Object invoke() {
                    return b.b();
                }
            });
        }
        f45683a = w0J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r b() {
        throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
    }

    public static final W0 c() {
        return f45683a;
    }
}
