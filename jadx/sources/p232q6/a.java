package p232q6;

import Na.AbstractC1193n;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.yoga.o;
import p026bb.n;
import p288u6.d;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f42029a = new a();

    private a() {
    }

    public static final void a(ReactApplicationContext reactApplicationContext, Class cls, String str) {
        n.g(reactApplicationContext, "reactContext");
        n.g(cls, "shadowNodeClass");
        n.g(str, "viewManagerName");
        Class<?>[] interfaces = cls.getInterfaces();
        n.f(interfaces, "getInterfaces(...)");
        boolean zM = AbstractC1193n.M(interfaces, o.class);
        boolean zIsAnnotationPresent = cls.isAnnotationPresent(F5.a.class);
        if (!zM || zIsAnnotationPresent) {
            return;
        }
        String strJ = q.j("\n              [Legacy Architecture] The ViewManager `" + str + "` is unlikely to work with the New Architecture.\n              That's because the shadow node `" + cls.getSimpleName() + "` implements the `YogaMeasureFunction.measure()` method.\n              This is not supported in the New Architecture as shadow nodes with custom measurements should be implemented in C++.\n              ");
        if (I5.a.f7553b) {
            d.d(reactApplicationContext, strJ);
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SOFT_ASSERTIONS, new ReactNoCrashSoftException(strJ));
        }
    }
}
