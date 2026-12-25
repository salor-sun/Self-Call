package com.bumptech.glide;

import S3.o;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import com.bumptech.glide.module.AppGlideModule;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static volatile c f28303A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static volatile boolean f28304B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final F3.k f28305q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final G3.d f28306r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final H3.h f28307s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final e f28308t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final G3.b f28309u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final o f28310v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final S3.c f28311w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final a f28313y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List f28312x = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private g f28314z = g.NORMAL;

    public interface a {
        V3.f build();
    }

    c(Context context, F3.k kVar, H3.h hVar, G3.d dVar, G3.b bVar, o oVar, S3.c cVar, int i10, a aVar, Map map, List list, List list2, AppGlideModule appGlideModule, f fVar) {
        this.f28305q = kVar;
        this.f28306r = dVar;
        this.f28309u = bVar;
        this.f28307s = hVar;
        this.f28310v = oVar;
        this.f28311w = cVar;
        this.f28313y = aVar;
        this.f28308t = new e(context, bVar, j.d(this, list2, appGlideModule), new W3.b(), aVar, map, list, kVar, fVar, i10);
    }

    static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f28304B) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f28304B = true;
        try {
            n(context, generatedAppGlideModule);
        } finally {
            f28304B = false;
        }
    }

    public static c d(Context context) {
        if (f28303A == null) {
            GeneratedAppGlideModule generatedAppGlideModuleE = e(context.getApplicationContext());
            synchronized (c.class) {
                try {
                    if (f28303A == null) {
                        a(context, generatedAppGlideModuleE);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f28303A;
    }

    private static GeneratedAppGlideModule e(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e10) {
            r(e10);
            return null;
        } catch (InstantiationException e11) {
            r(e11);
            return null;
        } catch (NoSuchMethodException e12) {
            r(e12);
            return null;
        } catch (InvocationTargetException e13) {
            r(e13);
            return null;
        }
    }

    private static o m(Context context) {
        Z3.k.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return d(context).l();
    }

    private static void n(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        o(context, new d(), generatedAppGlideModule);
    }

    private static void o(Context context, d dVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List listB = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listB = new T3.c(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set setD = generatedAppGlideModule.d();
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                T3.a aVar = (T3.a) it.next();
                if (setD.contains(aVar.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + aVar);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = listB.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + ((T3.a) it2.next()).getClass());
            }
        }
        dVar.c(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator it3 = listB.iterator();
        while (it3.hasNext()) {
            ((T3.a) it3.next()).a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, dVar);
        }
        c cVarA = dVar.a(applicationContext, listB, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(cVarA);
        f28303A = cVarA;
    }

    private static void r(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static l u(Activity activity) {
        return v(activity.getApplicationContext());
    }

    public static l v(Context context) {
        return m(context).d(context);
    }

    public void b() {
        Z3.l.a();
        this.f28305q.e();
    }

    public void c() {
        Z3.l.b();
        this.f28307s.b();
        this.f28306r.b();
        this.f28309u.b();
    }

    public G3.b f() {
        return this.f28309u;
    }

    public G3.d g() {
        return this.f28306r;
    }

    S3.c h() {
        return this.f28311w;
    }

    public Context i() {
        return this.f28308t.getBaseContext();
    }

    e j() {
        return this.f28308t;
    }

    public i k() {
        return this.f28308t.h();
    }

    public o l() {
        return this.f28310v;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        s(i10);
    }

    void p(l lVar) {
        synchronized (this.f28312x) {
            try {
                if (this.f28312x.contains(lVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f28312x.add(lVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean q(W3.d dVar) {
        synchronized (this.f28312x) {
            try {
                Iterator it = this.f28312x.iterator();
                while (it.hasNext()) {
                    if (((l) it.next()).B(dVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s(int i10) {
        Z3.l.b();
        synchronized (this.f28312x) {
            try {
                Iterator it = this.f28312x.iterator();
                while (it.hasNext()) {
                    ((l) it.next()).onTrimMemory(i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f28307s.a(i10);
        this.f28306r.a(i10);
        this.f28309u.a(i10);
    }

    void t(l lVar) {
        synchronized (this.f28312x) {
            try {
                if (!this.f28312x.contains(lVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f28312x.remove(lVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
