package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;
import p225q.C2857b;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static c f20234q = new c(new d());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f20235r = -100;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static p016b1.g f20236s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static p016b1.g f20237t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static Boolean f20238u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static boolean f20239v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final C2857b f20240w = new C2857b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Object f20241x = new Object();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Object f20242y = new Object();

    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    static class c implements Executor {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f20243q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final Queue f20244r = new ArrayDeque();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final Executor f20245s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Runnable f20246t;

        c(Executor executor) {
            this.f20245s = executor;
        }

        public static /* synthetic */ void b(c cVar, Runnable runnable) {
            cVar.getClass();
            try {
                runnable.run();
            } finally {
                cVar.c();
            }
        }

        protected void c() {
            synchronized (this.f20243q) {
                try {
                    Runnable runnable = (Runnable) this.f20244r.poll();
                    this.f20246t = runnable;
                    if (runnable != null) {
                        this.f20245s.execute(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f20243q) {
                try {
                    this.f20244r.add(new Runnable() { // from class: androidx.appcompat.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.c.b(this.f20247q, runnable);
                        }
                    });
                    if (this.f20246t == null) {
                        c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static class d implements Executor {
        d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    f() {
    }

    static void F(f fVar) {
        synchronized (f20241x) {
            G(fVar);
        }
    }

    private static void G(f fVar) {
        synchronized (f20241x) {
            try {
                Iterator it = f20240w.iterator();
                while (it.hasNext()) {
                    f fVar2 = (f) ((WeakReference) it.next()).get();
                    if (fVar2 == fVar || fVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void L(int i10) {
        if (i10 != -1 && i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f20235r != i10) {
            f20235r = i10;
            g();
        }
    }

    static void Q(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (m().f()) {
                    String strB = U0.g.b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.b(systemService, a.a(strB));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    static void R(final Context context) {
        if (w(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f20239v) {
                    return;
                }
                f20234q.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.c(context);
                    }
                });
                return;
            }
            synchronized (f20242y) {
                try {
                    p016b1.g gVar = f20236s;
                    if (gVar == null) {
                        if (f20237t == null) {
                            f20237t = p016b1.g.b(U0.g.b(context));
                        }
                        if (f20237t.f()) {
                        } else {
                            f20236s = f20237t;
                        }
                    } else if (!gVar.equals(f20237t)) {
                        p016b1.g gVar2 = f20236s;
                        f20237t = gVar2;
                        U0.g.a(context, gVar2.h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        Q(context);
        f20239v = true;
    }

    static void d(f fVar) {
        synchronized (f20241x) {
            G(fVar);
            f20240w.add(new WeakReference(fVar));
        }
    }

    private static void g() {
        synchronized (f20241x) {
            try {
                Iterator it = f20240w.iterator();
                while (it.hasNext()) {
                    f fVar = (f) ((WeakReference) it.next()).get();
                    if (fVar != null) {
                        fVar.f();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static f j(Activity activity, androidx.appcompat.app.d dVar) {
        return new h(activity, dVar);
    }

    public static f k(Dialog dialog, androidx.appcompat.app.d dVar) {
        return new h(dialog, dVar);
    }

    public static p016b1.g m() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objQ = q();
            if (objQ != null) {
                return p016b1.g.i(b.a(objQ));
            }
        } else {
            p016b1.g gVar = f20236s;
            if (gVar != null) {
                return gVar;
            }
        }
        return p016b1.g.e();
    }

    public static int o() {
        return f20235r;
    }

    static Object q() {
        Context contextN;
        Iterator it = f20240w.iterator();
        while (it.hasNext()) {
            f fVar = (f) ((WeakReference) it.next()).get();
            if (fVar != null && (contextN = fVar.n()) != null) {
                return contextN.getSystemService("locale");
            }
        }
        return null;
    }

    static p016b1.g s() {
        return f20236s;
    }

    static boolean w(Context context) {
        if (f20238u == null) {
            try {
                Bundle bundle = t.a(context).metaData;
                if (bundle != null) {
                    f20238u = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f20238u = Boolean.FALSE;
            }
        }
        return f20238u.booleanValue();
    }

    public abstract void A(Bundle bundle);

    public abstract void B();

    public abstract void C(Bundle bundle);

    public abstract void D();

    public abstract void E();

    public abstract boolean H(int i10);

    public abstract void I(int i10);

    public abstract void J(View view);

    public abstract void K(View view, ViewGroup.LayoutParams layoutParams);

    public void M(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void N(Toolbar toolbar);

    public abstract void O(int i10);

    public abstract void P(CharSequence charSequence);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean f();

    public void h(Context context) {
    }

    public Context i(Context context) {
        h(context);
        return context;
    }

    public abstract View l(int i10);

    public abstract Context n();

    public abstract int p();

    public abstract MenuInflater r();

    public abstract AbstractC1655a t();

    public abstract void u();

    public abstract void v();

    public abstract void x(Configuration configuration);

    public abstract void y(Bundle bundle);

    public abstract void z();
}
