package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BridgeReactContext;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.CatalystInstanceImpl;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutor;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.NativeModuleRegistry;
import com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactCxxErrorHandler;
import com.facebook.react.bridge.ReactInstanceManagerInspectorTarget;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.bridge.queue.ReactQueueConfigurationSpec;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.devsupport.l0;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.C2096e;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.soloader.SoLoader;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class I {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f29067E;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final V.a f29068A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List f29069B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile LifecycleState f29073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f29074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Thread f29075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JavaScriptExecutorFactory f29076e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSBundleLoader f29078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f29079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f29080i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final M5.e f29081j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f29082k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f29083l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f29084m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final NotThreadSafeBridgeIdleDebugListener f29085n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile ReactContext f29087p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f29088q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Z5.a f29089r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Activity f29090s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ReactInstanceManagerInspectorTarget f29091t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ComponentCallbacks2C2075h f29095x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final JSExceptionHandler f29096y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final UIManagerProvider f29097z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f29072a = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Collection f29077f = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f29086o = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Collection f29092u = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile boolean f29093v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile Boolean f29094w = Boolean.FALSE;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f29070C = true;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile boolean f29071D = false;

    class a implements Z5.a {
        a() {
        }

        @Override // Z5.a
        public void b() {
            I.this.M();
        }
    }

    class b implements l0 {
        b() {
        }

        @Override // com.facebook.react.devsupport.l0
        public Activity a() {
            return I.this.f29090s;
        }

        @Override // com.facebook.react.devsupport.l0
        public View b(String str) {
            Activity activityA = a();
            if (activityA == null) {
                return null;
            }
            Z z10 = new Z(activityA);
            z10.setIsFabric(Q5.i.b());
            z10.u(I.this, str, new Bundle());
            return z10;
        }

        @Override // com.facebook.react.devsupport.l0
        public JavaScriptExecutorFactory c() {
            return I.this.F();
        }

        @Override // com.facebook.react.devsupport.l0
        public void d(String str) {
        }

        @Override // com.facebook.react.devsupport.l0
        public void e(View view) {
            if (view instanceof Z) {
                ((Z) view).v();
            }
        }

        @Override // com.facebook.react.devsupport.l0
        public void g() {
            I.this.u0();
        }
    }

    class c implements M5.g {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(boolean z10) {
            if (I.this.f29071D) {
                return;
            }
            if (z10) {
                I.this.f29081j.x();
            } else if (!I.this.f29081j.A() || I.this.f29070C) {
                I.this.m0();
            } else {
                I.this.e0();
            }
        }

        @Override // M5.g
        public void a(final boolean z10) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.J
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29109q.c(z10);
                }
            });
        }
    }

    class d implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f29101q;

        d(View view) {
            this.f29101q = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f29101q.removeOnAttachStateChangeListener(this);
            I.this.f29081j.q(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class e implements ReactInstanceManagerInspectorTarget.TargetDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference f29103a;

        class a implements M5.e.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ I f29104a;

            a(I i10) {
                this.f29104a = i10;
            }

            @Override // M5.e.a
            public void b() {
                UiThreadUtil.assertOnUiThread();
                if (this.f29104a.f29091t != null) {
                    this.f29104a.f29091t.sendDebuggerResumeCommand();
                }
            }
        }

        public e(I i10) {
            this.f29103a = new WeakReference(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            I i10 = (I) this.f29103a.get();
            if (i10 != null) {
                i10.f29081j.x();
            }
        }

        @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
        public Map getMetadata() {
            I i10 = (I) this.f29103a.get();
            return com.facebook.react.modules.systeminfo.a.f(i10 != null ? i10.f29088q : null);
        }

        @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
        public void loadNetworkResource(String str, InspectorNetworkRequestListener inspectorNetworkRequestListener) {
            L5.a.a(str, inspectorNetworkRequestListener);
        }

        @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
        public void onReload() {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.K
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29111q.b();
                }
            });
        }

        @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
        public void onSetPausedInDebuggerMessage(String str) {
            I i10 = (I) this.f29103a.get();
            if (i10 == null) {
                return;
            }
            if (str == null) {
                i10.f29081j.f();
            } else {
                i10.f29081j.h(str, new a(i10));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JavaScriptExecutorFactory f29106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final JSBundleLoader f29107b;

        public f(JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader) {
            this.f29106a = (JavaScriptExecutorFactory) A5.a.c(javaScriptExecutorFactory);
            this.f29107b = (JSBundleLoader) A5.a.c(jSBundleLoader);
        }

        public JSBundleLoader a() {
            return this.f29107b;
        }

        public JavaScriptExecutorFactory b() {
            return this.f29106a;
        }
    }

    static {
        G5.b.a("ReactInstanceManager", G5.a.WARNING);
        f29067E = I.class.getSimpleName();
    }

    I(Context context, Activity activity, Z5.a aVar, JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader, String str, List list, boolean z10, com.facebook.react.devsupport.S s10, boolean z11, boolean z12, NotThreadSafeBridgeIdleDebugListener notThreadSafeBridgeIdleDebugListener, LifecycleState lifecycleState, JSExceptionHandler jSExceptionHandler, M5.i iVar, boolean z13, M5.b bVar, int i10, int i11, UIManagerProvider uIManagerProvider, Map map, V.a aVar2, E5.i iVar2, M5.c cVar, P5.b bVar2, M5.h hVar) {
        p146k4.a.b(f29067E, "ReactInstanceManager.ctor()");
        L(context);
        C2096e.g(context);
        this.f29088q = context;
        this.f29090s = activity;
        this.f29089r = aVar;
        this.f29076e = javaScriptExecutorFactory;
        this.f29078g = jSBundleLoader;
        this.f29079h = str;
        ArrayList arrayList = new ArrayList();
        this.f29080i = arrayList;
        this.f29082k = z10;
        this.f29083l = z11;
        this.f29084m = z12;
        E6.a.c(0L, "ReactInstanceManager.initDevSupportManager");
        M5.e eVarA = s10.a(context, x(), str, z10, iVar, bVar, i10, map, iVar2, cVar, hVar);
        this.f29081j = eVarA;
        E6.a.i(0L);
        this.f29085n = notThreadSafeBridgeIdleDebugListener;
        this.f29073b = lifecycleState;
        this.f29095x = new ComponentCallbacks2C2075h(context);
        this.f29096y = jSExceptionHandler;
        this.f29068A = aVar2;
        synchronized (arrayList) {
            try {
                p300v4.c.a().b(p314w4.a.f44935d, "RNCore: Use Split Packages");
                arrayList.add(new C2045c(this, new a(), z13, i11));
                if (z10) {
                    arrayList.add(new C2074g());
                }
                arrayList.addAll(list);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f29097z = uIManagerProvider;
        com.facebook.react.modules.core.b.i(bVar2 != null ? bVar2 : P5.a.b());
        if (z10) {
            eVarA.u();
        }
        o0();
    }

    private void C(com.facebook.react.uimanager.V v10, ReactContext reactContext) {
        p146k4.a.b("ReactNative", "ReactInstanceManager.detachRootViewFromInstance()");
        UiThreadUtil.assertOnUiThread();
        if (v10.getState().compareAndSet(1, 0)) {
            int uIManagerType = v10.getUIManagerType();
            if (uIManagerType != 2) {
                ((AppRegistry) reactContext.getCatalystInstance().getJSModule(AppRegistry.class)).unmountApplicationComponentAtRootTag(v10.getRootViewTag());
                return;
            }
            int rootViewTag = v10.getRootViewTag();
            if (rootViewTag != -1) {
                UIManager uIManagerG = C2121q0.g(reactContext, uIManagerType);
                if (uIManagerG != null) {
                    uIManagerG.stopSurface(rootViewTag);
                } else {
                    p146k4.a.I("ReactNative", "Failed to stop surface, UIManager has already gone away");
                }
            } else {
                ReactSoftExceptionLogger.logSoftException(f29067E, new RuntimeException("detachRootViewFromInstance called with ReactRootView with invalid id"));
            }
            w(v10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JavaScriptExecutorFactory F() {
        return this.f29076e;
    }

    private ReactInstanceManagerInspectorTarget H() {
        if (this.f29091t == null && InspectorFlags.getFuseboxEnabled()) {
            this.f29091t = new ReactInstanceManagerInspectorTarget(new e(this));
        }
        return this.f29091t;
    }

    static void L(Context context) {
        SoLoader.m(context, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        UiThreadUtil.assertOnUiThread();
        Z5.a aVar = this.f29089r;
        if (aVar != null) {
            aVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N() {
        f fVar = this.f29074c;
        if (fVar != null) {
            q0(fVar);
            this.f29074c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(ReactApplicationContext reactApplicationContext) {
        try {
            r0(reactApplicationContext);
        } catch (Exception e10) {
            this.f29081j.handleException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(f fVar) {
        ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_END);
        synchronized (this.f29094w) {
            while (this.f29094w.booleanValue()) {
                try {
                    this.f29094w.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
        this.f29093v = true;
        try {
            Process.setThreadPriority(-4);
            ReactMarker.logMarker(ReactMarkerConstants.VM_INIT);
            final ReactApplicationContext reactApplicationContextY = y(fVar.b().create(), fVar.a());
            try {
                this.f29075d = null;
                ReactMarker.logMarker(ReactMarkerConstants.PRE_SETUP_REACT_CONTEXT_START);
                Runnable runnable = new Runnable() { // from class: com.facebook.react.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f29061q.N();
                    }
                };
                reactApplicationContextY.runOnNativeModulesQueueThread(new Runnable() { // from class: com.facebook.react.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f29062q.O(reactApplicationContextY);
                    }
                });
                UiThreadUtil.runOnUiThread(runnable);
            } catch (Exception e10) {
                this.f29081j.handleException(e10);
            }
        } catch (Exception e11) {
            this.f29093v = false;
            this.f29075d = null;
            this.f29081j.handleException(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(A[] aArr, ReactApplicationContext reactApplicationContext) {
        R();
        for (A a10 : aArr) {
            if (a10 != null) {
                a10.a(reactApplicationContext);
            }
        }
    }

    private synchronized void R() {
        if (this.f29073b == LifecycleState.RESUMED) {
            U(true);
        }
    }

    private synchronized void S() {
        try {
            ReactContext reactContextD = D();
            if (reactContextD != null) {
                if (this.f29073b == LifecycleState.RESUMED) {
                    reactContextD.onHostPause();
                    this.f29073b = LifecycleState.BEFORE_RESUME;
                }
                if (this.f29073b == LifecycleState.BEFORE_RESUME) {
                    reactContextD.onHostDestroy(this.f29084m);
                }
            }
            this.f29073b = LifecycleState.BEFORE_CREATE;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void T() {
        try {
            ReactContext reactContextD = D();
            if (reactContextD != null) {
                if (this.f29073b == LifecycleState.BEFORE_CREATE) {
                    reactContextD.onHostResume(this.f29090s);
                    reactContextD.onHostPause();
                } else if (this.f29073b == LifecycleState.RESUMED) {
                    reactContextD.onHostPause();
                }
            }
            this.f29073b = LifecycleState.BEFORE_RESUME;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void U(boolean z10) {
        try {
            ReactContext reactContextD = D();
            if (reactContextD != null && (z10 || this.f29073b == LifecycleState.BEFORE_RESUME || this.f29073b == LifecycleState.BEFORE_CREATE)) {
                reactContextD.onHostResume(this.f29090s);
            }
            this.f29073b = LifecycleState.RESUMED;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ void e(int i10, com.facebook.react.uimanager.V v10) {
        E6.a.g(0L, "pre_rootView.onAttachedToReactInstance", i10);
        v10.a(101);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0() {
        p146k4.a.b("ReactNative", "ReactInstanceManager.onJSBundleLoadedFromServer()");
        l0(this.f29076e, JSBundleLoader.createCachedBundleFromNetworkLoader(this.f29081j.s(), this.f29081j.k()));
    }

    public static /* synthetic */ void g() {
        Process.setThreadPriority(0);
        ReactMarker.logMarker(ReactMarkerConstants.CHANGE_THREAD_PRIORITY, "js_default");
    }

    private void i0(P p10, C2076i c2076i) {
        E6.b.a(0L, "processPackage").b("className", p10.getClass().getSimpleName()).c();
        boolean z10 = p10 instanceof S;
        if (z10) {
            ((S) p10).d();
        }
        c2076i.b(p10);
        if (z10) {
            ((S) p10).b();
        }
        E6.b.b(0L).c();
    }

    private NativeModuleRegistry j0(ReactApplicationContext reactApplicationContext, List list) {
        C2076i c2076i = new C2076i(reactApplicationContext);
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_PACKAGES_START);
        synchronized (this.f29080i) {
            try {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        P p10 = (P) it.next();
                        E6.a.c(0L, "createAndProcessCustomReactPackage");
                        try {
                            i0(p10, c2076i);
                            E6.a.i(0L);
                        } catch (Throwable th) {
                            E6.a.i(0L);
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_PACKAGES_END);
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_NATIVE_MODULE_REGISTRY_START);
        E6.a.c(0L, "buildNativeModuleRegistry");
        try {
            return c2076i.a();
        } finally {
            E6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.BUILD_NATIVE_MODULE_REGISTRY_END);
        }
    }

    private void l0(JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader) {
        p146k4.a.b("ReactNative", "ReactInstanceManager.recreateReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        f fVar = new f(javaScriptExecutorFactory, jSBundleLoader);
        if (this.f29075d == null) {
            q0(fVar);
        } else {
            this.f29074c = fVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        p146k4.a.b(f29067E, "ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()");
        p300v4.c.a().b(p314w4.a.f44935d, "RNCore: load from BundleLoader");
        l0(this.f29076e, this.f29078g);
    }

    private void n0() {
        p146k4.a.b(f29067E, "ReactInstanceManager.recreateReactContextInBackgroundInner()");
        p300v4.c.a().b(p314w4.a.f44935d, "RNCore: recreateReactContextInBackground");
        UiThreadUtil.assertOnUiThread();
        if (this.f29082k && this.f29079h != null) {
            this.f29081j.z();
            if (!E6.a.j(0L)) {
                if (this.f29078g == null) {
                    this.f29081j.x();
                    return;
                } else {
                    this.f29081j.y(new c());
                    return;
                }
            }
        }
        m0();
    }

    private void o0() {
        Method method;
        if (I5.a.f7557f) {
            return;
        }
        try {
            method = I.class.getMethod("K", Exception.class);
        } catch (NoSuchMethodException e10) {
            p146k4.a.n("ReactInstanceHolder", "Failed to set cxx error handler function", e10);
            method = null;
        }
        ReactCxxErrorHandler.setHandleErrorFunc(this, method);
    }

    private void q0(final f fVar) {
        p146k4.a.b("ReactNative", "ReactInstanceManager.runCreateReactContextOnNewThread()");
        UiThreadUtil.assertOnUiThread();
        A5.a.b(!this.f29071D, "Cannot create a new React context on an invalidated ReactInstanceManager");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_START);
        synchronized (this.f29072a) {
            synchronized (this.f29086o) {
                try {
                    if (this.f29087p != null) {
                        t0(this.f29087p);
                        this.f29087p = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f29075d = new Thread(null, new Runnable() { // from class: com.facebook.react.C
            @Override // java.lang.Runnable
            public final void run() {
                this.f29059q.P(fVar);
            }
        }, "create_react_context");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_START);
        this.f29075d.start();
    }

    private void r0(final ReactApplicationContext reactApplicationContext) {
        p146k4.a.b("ReactNative", "ReactInstanceManager.setupReactContext()");
        ReactMarker.logMarker(ReactMarkerConstants.PRE_SETUP_REACT_CONTEXT_END);
        ReactMarker.logMarker(ReactMarkerConstants.SETUP_REACT_CONTEXT_START);
        E6.a.c(0L, "setupReactContext");
        synchronized (this.f29072a) {
            try {
                synchronized (this.f29086o) {
                    this.f29087p = (ReactContext) A5.a.c(reactApplicationContext);
                }
                CatalystInstance catalystInstance = (CatalystInstance) A5.a.c(reactApplicationContext.getCatalystInstance());
                catalystInstance.initialize();
                this.f29081j.w(reactApplicationContext);
                this.f29095x.a(catalystInstance);
                ReactMarker.logMarker(ReactMarkerConstants.ATTACH_MEASURED_ROOT_VIEWS_START);
                Iterator it = this.f29072a.iterator();
                while (it.hasNext()) {
                    u((com.facebook.react.uimanager.V) it.next());
                }
                ReactMarker.logMarker(ReactMarkerConstants.ATTACH_MEASURED_ROOT_VIEWS_END);
            } catch (Throwable th) {
                throw th;
            }
        }
        final A[] aArr = (A[]) this.f29092u.toArray(new A[this.f29092u.size()]);
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.F
            @Override // java.lang.Runnable
            public final void run() {
                this.f29064q.Q(aArr, reactApplicationContext);
            }
        });
        reactApplicationContext.runOnJSQueueThread(new Runnable() { // from class: com.facebook.react.G
            @Override // java.lang.Runnable
            public final void run() {
                I.g();
            }
        });
        reactApplicationContext.runOnNativeModulesQueueThread(new Runnable() { // from class: com.facebook.react.H
            @Override // java.lang.Runnable
            public final void run() {
                Process.setThreadPriority(0);
            }
        });
        E6.a.i(0L);
        ReactMarker.logMarker(ReactMarkerConstants.SETUP_REACT_CONTEXT_END);
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_END);
    }

    private void t0(ReactContext reactContext) {
        p146k4.a.b("ReactNative", "ReactInstanceManager.tearDownReactContext()");
        UiThreadUtil.assertOnUiThread();
        if (this.f29073b == LifecycleState.RESUMED) {
            reactContext.onHostPause();
        }
        synchronized (this.f29072a) {
            try {
                Iterator it = this.f29072a.iterator();
                while (it.hasNext()) {
                    C((com.facebook.react.uimanager.V) it.next(), reactContext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f29095x.d(reactContext.getCatalystInstance());
        reactContext.destroy();
        this.f29081j.C(reactContext);
    }

    private void u(final com.facebook.react.uimanager.V v10) {
        final int iAddRootView;
        p146k4.a.b("ReactNative", "ReactInstanceManager.attachRootViewToInstance()");
        if (v10.getState().compareAndSet(0, 1)) {
            E6.a.c(0L, "attachRootViewToInstance");
            UIManager uIManagerG = C2121q0.g(this.f29087p, v10.getUIManagerType());
            if (uIManagerG == null) {
                throw new IllegalStateException("Unable to attach a rootView to ReactInstance when UIManager is not properly initialized.");
            }
            Bundle appProperties = v10.getAppProperties();
            if (v10.getUIManagerType() == 2) {
                iAddRootView = uIManagerG.startSurface(v10.getRootViewGroup(), v10.getJSModuleName(), appProperties == null ? new WritableNativeMap() : Arguments.fromBundle(appProperties), v10.getWidthMeasureSpec(), v10.getHeightMeasureSpec());
                v10.setShouldLogContentAppeared(true);
            } else {
                iAddRootView = uIManagerG.addRootView(v10.getRootViewGroup(), appProperties == null ? new WritableNativeMap() : Arguments.fromBundle(appProperties));
                v10.setRootViewTag(iAddRootView);
                v10.c();
            }
            E6.a.a(0L, "pre_rootView.onAttachedToReactInstance", iAddRootView);
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.B
                @Override // java.lang.Runnable
                public final void run() {
                    I.e(iAddRootView, v10);
                }
            });
            E6.a.i(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        ReactContext reactContextD = D();
        if (reactContextD == null || !reactContextD.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException(f29067E, new ReactNoCrashSoftException("Cannot toggleElementInspector, CatalystInstance not available"));
        } else {
            reactContextD.emitDeviceEvent("toggleElementInspector");
        }
    }

    public static L v() {
        return new L();
    }

    private void w(com.facebook.react.uimanager.V v10) {
        UiThreadUtil.assertOnUiThread();
        v10.getState().compareAndSet(1, 0);
        ViewGroup rootViewGroup = v10.getRootViewGroup();
        rootViewGroup.removeAllViews();
        rootViewGroup.setId(-1);
    }

    private l0 x() {
        return new b();
    }

    private ReactApplicationContext y(JavaScriptExecutor javaScriptExecutor, JSBundleLoader jSBundleLoader) {
        UIManager uIManagerCreateUIManager;
        V.a aVar;
        p146k4.a.b("ReactNative", "ReactInstanceManager.createReactContext()");
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_REACT_CONTEXT_START, javaScriptExecutor.getName());
        BridgeReactContext bridgeReactContext = new BridgeReactContext(this.f29088q);
        JSExceptionHandler jSExceptionHandler = this.f29096y;
        if (jSExceptionHandler == null) {
            jSExceptionHandler = this.f29081j;
        }
        bridgeReactContext.setJSExceptionHandler(jSExceptionHandler);
        CatalystInstanceImpl.Builder inspectorTarget = new CatalystInstanceImpl.Builder().setReactQueueConfigurationSpec(ReactQueueConfigurationSpec.createDefault()).setJSExecutor(javaScriptExecutor).setRegistry(j0(bridgeReactContext, this.f29080i)).setJSBundleLoader(jSBundleLoader).setJSExceptionHandler(jSExceptionHandler).setInspectorTarget(H());
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_START);
        E6.a.c(0L, "createCatalystInstance");
        try {
            CatalystInstanceImpl catalystInstanceImplBuild = inspectorTarget.build();
            E6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_END);
            bridgeReactContext.initializeWithInstance(catalystInstanceImplBuild);
            catalystInstanceImplBuild.getRuntimeScheduler();
            if (Q5.i.e() && (aVar = this.f29068A) != null) {
                TurboModuleManager turboModuleManager = new TurboModuleManager(catalystInstanceImplBuild.getRuntimeExecutor(), aVar.c(this.f29080i).d(bridgeReactContext).a(), catalystInstanceImplBuild.getJSCallInvokerHolder(), catalystInstanceImplBuild.getNativeMethodCallInvokerHolder());
                catalystInstanceImplBuild.setTurboModuleRegistry(turboModuleManager);
                Iterator<String> it = turboModuleManager.getEagerInitModuleNames().iterator();
                while (it.hasNext()) {
                    turboModuleManager.getModule(it.next());
                }
            }
            UIManagerProvider uIManagerProvider = this.f29097z;
            if (uIManagerProvider != null && (uIManagerCreateUIManager = uIManagerProvider.createUIManager(bridgeReactContext)) != null) {
                catalystInstanceImplBuild.setFabricUIManager(uIManagerCreateUIManager);
                uIManagerCreateUIManager.initialize();
                catalystInstanceImplBuild.setFabricUIManager(uIManagerCreateUIManager);
            }
            NotThreadSafeBridgeIdleDebugListener notThreadSafeBridgeIdleDebugListener = this.f29085n;
            if (notThreadSafeBridgeIdleDebugListener != null) {
                catalystInstanceImplBuild.addBridgeIdleDebugListener(notThreadSafeBridgeIdleDebugListener);
            }
            if (E6.a.j(0L)) {
                catalystInstanceImplBuild.setGlobalVariable("__RCTProfileIsProfiling", "true");
            }
            ReactMarker.logMarker(ReactMarkerConstants.PRE_RUN_JS_BUNDLE_START);
            E6.a.c(0L, "runJSBundle");
            catalystInstanceImplBuild.runJSBundle();
            E6.a.i(0L);
            return bridgeReactContext;
        } catch (Throwable th) {
            E6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_END);
            throw th;
        }
    }

    public ViewManager A(String str) {
        ViewManager viewManagerC;
        synchronized (this.f29086o) {
            ReactApplicationContext reactApplicationContext = (ReactApplicationContext) D();
            if (reactApplicationContext != null && reactApplicationContext.hasActiveReactInstance()) {
                synchronized (this.f29080i) {
                    try {
                        for (P p10 : this.f29080i) {
                            if ((p10 instanceof b0) && (viewManagerC = ((b0) p10).c(reactApplicationContext, str)) != null) {
                                return viewManagerC;
                            }
                        }
                        return null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return null;
        }
    }

    public void B(com.facebook.react.uimanager.V v10) {
        ReactContext reactContext;
        UiThreadUtil.assertOnUiThread();
        if (this.f29072a.remove(v10) && (reactContext = this.f29087p) != null && reactContext.hasActiveReactInstance()) {
            C(v10, reactContext);
        }
    }

    public ReactContext D() {
        ReactContext reactContext;
        synchronized (this.f29086o) {
            reactContext = this.f29087p;
        }
        return reactContext;
    }

    public M5.e E() {
        return this.f29081j;
    }

    public LifecycleState G() {
        return this.f29073b;
    }

    public List I(ReactApplicationContext reactApplicationContext) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_START);
        E6.a.c(0L, "createAllViewManagers");
        try {
            if (this.f29069B == null) {
                synchronized (this.f29080i) {
                    try {
                        if (this.f29069B == null) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = this.f29080i.iterator();
                            while (it.hasNext()) {
                                arrayList.addAll(((P) it.next()).createViewManagers(reactApplicationContext));
                            }
                            this.f29069B = arrayList;
                            E6.a.i(0L);
                            ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_END);
                            return arrayList;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            List list = this.f29069B;
            E6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_END);
            return list;
        } catch (Throwable th2) {
            E6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_END);
            throw th2;
        }
    }

    public Collection J() {
        Collection collection;
        E6.a.c(0L, "ReactInstanceManager.getViewManagerNames");
        try {
            Collection collection2 = this.f29077f;
            if (collection2 != null) {
                E6.a.i(0L);
                return collection2;
            }
            synchronized (this.f29086o) {
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) D();
                if (reactApplicationContext != null && reactApplicationContext.hasActiveReactInstance()) {
                    synchronized (this.f29080i) {
                        try {
                            if (this.f29077f == null) {
                                HashSet hashSet = new HashSet();
                                for (P p10 : this.f29080i) {
                                    E6.b.a(0L, "ReactInstanceManager.getViewManagerName").b("Package", p10.getClass().getSimpleName()).c();
                                    if (p10 instanceof b0) {
                                        Collection collectionA = ((b0) p10).a(reactApplicationContext);
                                        if (collectionA != null) {
                                            hashSet.addAll(collectionA);
                                        }
                                    } else {
                                        p146k4.a.K("ReactNative", "Package %s is not a ViewManagerOnDemandReactPackage, view managers will not be loaded", p10.getClass().getSimpleName());
                                    }
                                    E6.a.i(0L);
                                }
                                this.f29077f = hashSet;
                            }
                            collection = this.f29077f;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    E6.a.i(0L);
                    return collection;
                }
                p146k4.a.I("ReactNative", "Calling getViewManagerNames without active context");
                List list = Collections.EMPTY_LIST;
                E6.a.i(0L);
                return list;
            }
        } catch (Throwable th2) {
            E6.a.i(0L);
            throw th2;
        }
    }

    public void K(Exception exc) {
        this.f29081j.handleException(exc);
    }

    public void V(Activity activity, int i10, int i11, Intent intent) {
        ReactContext reactContextD = D();
        if (reactContextD != null) {
            reactContextD.onActivityResult(activity, i10, i11, intent);
        }
    }

    public void W() {
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContext = this.f29087p;
        if (reactContext == null) {
            p146k4.a.I(f29067E, "Instance detached from instance manager");
            M();
        } else {
            DeviceEventManagerModule deviceEventManagerModule = (DeviceEventManagerModule) reactContext.getNativeModule(DeviceEventManagerModule.class);
            if (deviceEventManagerModule != null) {
                deviceEventManagerModule.emitHardwareBackPressed();
            }
        }
    }

    public void X(Context context, Configuration configuration) {
        AppearanceModule appearanceModule;
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextD = D();
        if (reactContextD == null || (appearanceModule = (AppearanceModule) reactContextD.getNativeModule(AppearanceModule.class)) == null) {
            return;
        }
        appearanceModule.onConfigurationChanged(context);
    }

    public void Y() {
        UiThreadUtil.assertOnUiThread();
        if (this.f29082k) {
            this.f29081j.q(false);
        }
        S();
        if (this.f29084m) {
            return;
        }
        this.f29090s = null;
    }

    public void Z(Activity activity) {
        if (activity == this.f29090s) {
            Y();
        }
    }

    public void a0() {
        UiThreadUtil.assertOnUiThread();
        this.f29089r = null;
        if (this.f29082k) {
            this.f29081j.q(false);
        }
        T();
    }

    public void b0(Activity activity) {
        if (this.f29083l) {
            if (this.f29090s == null) {
                p146k4.a.m(f29067E, "ReactInstanceManager.onHostPause called with null activity");
                for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                    p146k4.a.m(f29067E, stackTraceElement.toString());
                }
            }
            A5.a.a(this.f29090s != null);
        }
        Activity activity2 = this.f29090s;
        if (activity2 != null) {
            A5.a.b(activity == activity2, "Pausing an activity that is not the current activity, this is incorrect! Current activity: " + this.f29090s.getClass().getSimpleName() + " Paused activity: " + activity.getClass().getSimpleName());
        }
        a0();
    }

    public void c0(Activity activity) {
        UiThreadUtil.assertOnUiThread();
        this.f29090s = activity;
        if (this.f29082k) {
            if (activity != null) {
                View decorView = activity.getWindow().getDecorView();
                if (AbstractC1735a0.Q(decorView)) {
                    this.f29081j.q(true);
                } else {
                    decorView.addOnAttachStateChangeListener(new d(decorView));
                }
            } else if (!this.f29083l) {
                this.f29081j.q(true);
            }
        }
        U(false);
    }

    public void d0(Activity activity, Z5.a aVar) {
        UiThreadUtil.assertOnUiThread();
        this.f29089r = aVar;
        c0(activity);
    }

    public void f0(Intent intent) {
        DeviceEventManagerModule deviceEventManagerModule;
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextD = D();
        if (reactContextD == null) {
            p146k4.a.I(f29067E, "Instance detached from instance manager");
            return;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && (("android.intent.action.VIEW".equals(action) || "android.nfc.action.NDEF_DISCOVERED".equals(action)) && (deviceEventManagerModule = (DeviceEventManagerModule) reactContextD.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        reactContextD.onNewIntent(this.f29090s, intent);
    }

    public void g0(Activity activity) {
        Activity activity2 = this.f29090s;
        if (activity2 == null || activity != activity2) {
            return;
        }
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextD = D();
        if (reactContextD != null) {
            reactContextD.onUserLeaveHint(activity);
        }
    }

    public void h0(boolean z10) {
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextD = D();
        if (reactContextD != null) {
            reactContextD.onWindowFocusChange(z10);
        }
    }

    public void k0() {
        A5.a.b(this.f29093v, "recreateReactContextInBackground should only be called after the initial createReactContextInBackground call.");
        n0();
    }

    public void p0(A a10) {
        this.f29092u.remove(a10);
    }

    public void s(A a10) {
        this.f29092u.add(a10);
    }

    public void s0() {
        UiThreadUtil.assertOnUiThread();
        this.f29081j.B();
    }

    public void t(com.facebook.react.uimanager.V v10) {
        UiThreadUtil.assertOnUiThread();
        synchronized (this.f29072a) {
            try {
                if (this.f29072a.add(v10)) {
                    w(v10);
                } else {
                    p146k4.a.m("ReactNative", "ReactRoot was attached multiple times");
                }
                ReactContext reactContextD = D();
                if (this.f29075d == null && reactContextD != null) {
                    u(v10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z() {
        p146k4.a.b(f29067E, "ReactInstanceManager.createReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        if (this.f29093v) {
            return;
        }
        this.f29093v = true;
        n0();
    }
}
