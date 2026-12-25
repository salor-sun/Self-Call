package U0;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Class f17054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Field f17055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Field f17056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Method f17057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Method f17058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Method f17059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Handler f17060g = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ d f17061q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Object f17062r;

        a(d dVar, Object obj) {
            this.f17061q = dVar;
            this.f17062r = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17061q.f17067q = this.f17062r;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Application f17063q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ d f17064r;

        b(Application application, d dVar) {
            this.f17063q = application;
            this.f17064r = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17063q.unregisterActivityLifecycleCallbacks(this.f17064r);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object f17065q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Object f17066r;

        c(Object obj, Object obj2) {
            this.f17065q = obj;
            this.f17066r = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = f.f17057d;
                if (method != null) {
                    method.invoke(this.f17065q, this.f17066r, Boolean.FALSE, "AppCompat recreation");
                } else {
                    f.f17058e.invoke(this.f17065q, this.f17066r, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    static {
        Class clsA = a();
        f17054a = clsA;
        f17055b = b();
        f17056c = f();
        f17057d = d(clsA);
        f17058e = c(clsA);
        f17059f = e(clsA);
    }

    private static Class a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class cls) {
        if (g() && cls != null) {
            try {
                Class cls2 = Integer.TYPE;
                Class cls3 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls2, cls3, Configuration.class, Configuration.class, cls3, cls3);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    protected static boolean h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f17056c.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f17060g.postAtFrontOfQueue(new c(f17055b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f17059f == null) {
            return false;
        }
        if (f17058e == null && f17057d == null) {
            return false;
        }
        try {
            Object obj2 = f17056c.get(activity);
            if (obj2 == null || (obj = f17055b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            d dVar = new d(activity);
            application.registerActivityLifecycleCallbacks(dVar);
            f17060g.post(new a(dVar, obj2));
            try {
                if (g()) {
                    Method method = f17059f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                f17060g.post(new b(application, dVar));
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    private static final class d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f17067q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Activity f17068r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f17069s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f17070t = false;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f17071u = false;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f17072v = false;

        d(Activity activity) {
            this.f17068r = activity;
            this.f17069s = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f17068r == activity) {
                this.f17068r = null;
                this.f17071u = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f17071u || this.f17072v || this.f17070t || !f.h(this.f17067q, this.f17069s, activity)) {
                return;
            }
            this.f17072v = true;
            this.f17067q = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f17068r == activity) {
                this.f17070t = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
