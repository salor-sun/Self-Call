package p001a0;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U f19731a = new U();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f19732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f19733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f19734d;

    private U() {
    }

    public final void a(Canvas canvas, boolean z10) {
        Method method;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            X.f19735a.a(canvas, z10);
            return;
        }
        if (!f19734d) {
            try {
                if (i10 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f19732b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f19733c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f19732b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f19733c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f19732b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f19733c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f19734d = true;
        }
        if (z10) {
            try {
                Method method4 = f19732b;
                if (method4 != null) {
                    n.d(method4);
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z10 || (method = f19733c) == null) {
            return;
        }
        n.d(method);
        method.invoke(canvas, null);
    }
}
