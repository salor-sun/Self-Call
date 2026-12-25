package p350yc;

import Qa.a;
import Qa.i;
import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p336xc.K;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a implements K {
    private volatile Object _preHandler;

    public b() {
        super(K.f45304n);
        this._preHandler = this;
    }

    private final Method V0() {
        Object obj = this._preHandler;
        if (obj != this) {
            return (Method) obj;
        }
        Method method = null;
        try {
            Method declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
            if (Modifier.isPublic(declaredMethod.getModifiers()) && Modifier.isStatic(declaredMethod.getModifiers())) {
                method = declaredMethod;
            }
        } catch (Throwable unused) {
        }
        this._preHandler = method;
        return method;
    }

    @Override // p336xc.K
    public void a0(i iVar, Throwable th) {
        int i10 = Build.VERSION.SDK_INT;
        if (26 > i10 || i10 >= 28) {
            return;
        }
        Method methodV0 = V0();
        Object objInvoke = methodV0 != null ? methodV0.invoke(null, null) : null;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
    }
}
