package androidx.lifecycle;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p026bb.AbstractC1945c;

/* JADX INFO: loaded from: classes.dex */
public abstract class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f24211a = AbstractC1199u.o(Application.class, H.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f24212b = AbstractC1199u.e(H.class);

    public static final Constructor c(Class cls, List list) {
        p026bb.n.g(cls, "modelClass");
        p026bb.n.g(list, "signature");
        Iterator itA = AbstractC1945c.a(cls.getConstructors());
        while (itA.hasNext()) {
            Constructor constructor = (Constructor) itA.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            p026bb.n.f(parameterTypes, "getParameterTypes(...)");
            List listI0 = AbstractC1193n.I0(parameterTypes);
            if (p026bb.n.c(list, listI0)) {
                p026bb.n.e(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactory_androidKt.findMatchingConstructor>");
                return constructor;
            }
            if (list.size() == listI0.size() && listI0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final S d(Class cls, Constructor constructor, Object... objArr) {
        p026bb.n.g(cls, "modelClass");
        p026bb.n.g(constructor, "constructor");
        p026bb.n.g(objArr, "params");
        try {
            return (S) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Failed to access " + cls, e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e12.getCause());
        }
    }
}
