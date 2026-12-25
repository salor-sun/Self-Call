package p205o7;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.gms.common.util.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: o7.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ComponentCallbacks2C2720c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ComponentCallbacks2C2720c f40597u = new ComponentCallbacks2C2720c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicBoolean f40598q = new AtomicBoolean();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicBoolean f40599r = new AtomicBoolean();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ArrayList f40600s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f40601t = false;

    /* JADX INFO: renamed from: o7.c$a */
    public interface a {
        void a(boolean z10);
    }

    private ComponentCallbacks2C2720c() {
    }

    public static ComponentCallbacks2C2720c b() {
        return f40597u;
    }

    public static void c(Application application) {
        ComponentCallbacks2C2720c componentCallbacks2C2720c = f40597u;
        synchronized (componentCallbacks2C2720c) {
            try {
                if (!componentCallbacks2C2720c.f40601t) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C2720c);
                    application.registerComponentCallbacks(componentCallbacks2C2720c);
                    componentCallbacks2C2720c.f40601t = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void f(boolean z10) {
        synchronized (f40597u) {
            try {
                Iterator it = this.f40600s.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a(z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(a aVar) {
        synchronized (f40597u) {
            this.f40600s.add(aVar);
        }
    }

    public boolean d() {
        return this.f40598q.get();
    }

    public boolean e(boolean z10) {
        AtomicBoolean atomicBoolean = this.f40599r;
        if (!atomicBoolean.get()) {
            if (h.a()) {
                return z10;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f40598q.set(true);
            }
        }
        return d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f40599r;
        boolean zCompareAndSet = this.f40598q.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f40599r;
        boolean zCompareAndSet = this.f40598q.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 == 20 && this.f40598q.compareAndSet(false, true)) {
            this.f40599r.set(true);
            f(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
