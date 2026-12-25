package p342y4;

import B6.c;
import J4.e;
import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import p133j5.C2581t;
import p133j5.C2582u;
import p133j5.y;
import p133j5.z;
import p146k4.a;
import p301v5.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class f45693a = d.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f45694b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f45695c = false;

    public static C2581t a() {
        return b().j();
    }

    public static y b() {
        return y.l();
    }

    public static void c(Context context, C2582u c2582u, b bVar) {
        d(context, c2582u, bVar, true);
    }

    public static void d(Context context, C2582u c2582u, b bVar, boolean z10) {
        if (b.d()) {
            b.a("Fresco#initialize");
        }
        if (f45695c) {
            a.E(f45693a, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
        } else {
            f45695c = true;
        }
        z.b(z10);
        if (!B6.a.c()) {
            if (b.d()) {
                b.a("Fresco.initialize->SoLoader.init");
            }
            try {
                Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", Context.class).invoke(null, context);
            } catch (IllegalAccessException unused) {
                B6.a.b(new c());
            } catch (InvocationTargetException unused2) {
                B6.a.b(new c());
            } catch (ClassNotFoundException unused3) {
                B6.a.b(new c());
            } catch (NoSuchMethodException unused4) {
                B6.a.b(new c());
            } finally {
                if (b.d()) {
                    b.b();
                }
            }
        }
        Context applicationContext = context.getApplicationContext();
        if (c2582u == null) {
            y.s(applicationContext);
        } else {
            y.t(c2582u);
        }
        e(applicationContext, bVar);
        if (b.d()) {
            b.b();
        }
    }

    private static void e(Context context, b bVar) {
        if (b.d()) {
            b.a("Fresco.initializeDrawee");
        }
        g gVar = new g(context, bVar);
        f45694b = gVar;
        e.g(gVar);
        if (b.d()) {
            b.b();
        }
    }

    public static f f() {
        return f45694b.get();
    }
}
