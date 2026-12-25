package C1;

import androidx.lifecycle.S;
import java.lang.reflect.InvocationTargetException;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f2394a = new b();

    private b() {
    }

    public final S a(Class cls) throws InvocationTargetException {
        n.g(cls, "modelClass");
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            n.d(objNewInstance);
            return (S) objNewInstance;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("Cannot create an instance of " + cls, e12);
        }
    }
}
