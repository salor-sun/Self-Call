package com.facebook.react.views.view;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f30927a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f30928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f30929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f30930d;

    private a() {
    }

    public static final void a(Canvas canvas, boolean z10) {
        Method method;
        n.g(canvas, "canvas");
        if (Build.VERSION.SDK_INT >= 29) {
            if (z10) {
                canvas.enableZ();
                return;
            } else {
                canvas.disableZ();
                return;
            }
        }
        f30927a.b();
        if (z10) {
            try {
                Method method2 = f30928b;
                if (method2 != null) {
                    if (method2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    method2.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return;
            }
        }
        if (z10 || (method = f30929c) == null) {
            return;
        }
        if (method == null) {
            throw new IllegalStateException("Required value was null.");
        }
        method.invoke(canvas, null);
    }

    private final void b() {
        if (f30930d) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT == 28) {
                Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Object[].class);
                Object objInvoke = declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                n.e(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
                f30928b = (Method) objInvoke;
                Object objInvoke2 = declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                n.e(objInvoke2, "null cannot be cast to non-null type java.lang.reflect.Method");
                f30929c = (Method) objInvoke2;
            } else {
                f30928b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                f30929c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
            }
            Method method = f30928b;
            if (method != null && f30929c != null) {
                if (method != null) {
                    method.setAccessible(true);
                }
                Method method2 = f30929c;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                f30930d = true;
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }
}
