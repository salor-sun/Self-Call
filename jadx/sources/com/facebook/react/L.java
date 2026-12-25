package com.facebook.react;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.facebook.hermes.reactexecutor.HermesExecutor;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.common.LifecycleState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final a f29112A = new a(null);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f29113B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f29115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSBundleLoader f29116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f29117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NotThreadSafeBridgeIdleDebugListener f29118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Application f29119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f29120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.facebook.react.devsupport.S f29121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f29122i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f29123j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LifecycleState f29124k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private JSExceptionHandler f29125l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Activity f29126m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Z5.a f29127n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f29128o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private M5.b f29129p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private JavaScriptExecutorFactory f29130q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private UIManagerProvider f29133t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Map f29134u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private V.a f29135v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private E5.i f29136w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private M5.c f29137x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private P5.b f29138y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private M5.h f29139z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f29114a = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f29131r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f29132s = -1;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        G5.b.a("ReactInstanceManagerBuilder", G5.a.ERROR);
        String simpleName = L.class.getSimpleName();
        p026bb.n.f(simpleName, "getSimpleName(...)");
        f29113B = simpleName;
    }

    private final JavaScriptExecutorFactory c(String str, String str2, Context context) {
        I.L(context);
        try {
            HermesExecutor.INSTANCE.b();
            return new Z4.a();
        } catch (UnsatisfiedLinkError unused) {
            p146k4.a.m(f29113B, "Unable to load Hermes. Your application is not built correctly and will fail to execute");
            return null;
        }
    }

    public final L a(P p10) {
        p026bb.n.g(p10, "reactPackage");
        this.f29114a.add(p10);
        return this;
    }

    public final I b() {
        Application application = this.f29119f;
        if (application == null) {
            throw new IllegalStateException("Application property has not been set with this builder");
        }
        if (this.f29124k == LifecycleState.RESUMED && this.f29126m == null) {
            throw new IllegalStateException("Activity needs to be set if initial lifecycle state is resumed");
        }
        if (!this.f29120g && this.f29115b == null && this.f29116c == null) {
            throw new IllegalStateException("JS Bundle File or Asset URL has to be provided when dev support is disabled");
        }
        if (this.f29117d == null && this.f29115b == null && this.f29116c == null) {
            throw new IllegalStateException("Either MainModulePath or JS Bundle File needs to be provided");
        }
        String packageName = application.getPackageName();
        String strE = com.facebook.react.modules.systeminfo.a.e();
        String str = this.f29115b;
        Activity activity = this.f29126m;
        Z5.a aVar = this.f29127n;
        JavaScriptExecutorFactory javaScriptExecutorFactoryC = this.f29130q;
        if (javaScriptExecutorFactoryC == null) {
            p026bb.n.d(packageName);
            Context applicationContext = application.getApplicationContext();
            p026bb.n.f(applicationContext, "getApplicationContext(...)");
            javaScriptExecutorFactoryC = c(packageName, strE, applicationContext);
        }
        JSBundleLoader jSBundleLoaderCreateAssetLoader = this.f29116c;
        if (jSBundleLoaderCreateAssetLoader == null && str != null) {
            jSBundleLoaderCreateAssetLoader = JSBundleLoader.INSTANCE.createAssetLoader(application, str, false);
        }
        JavaScriptExecutorFactory javaScriptExecutorFactory = javaScriptExecutorFactoryC;
        String str2 = this.f29117d;
        List list = this.f29114a;
        boolean z10 = this.f29120g;
        com.facebook.react.devsupport.S rVar = this.f29121h;
        if (rVar == null) {
            rVar = new com.facebook.react.devsupport.r();
        }
        com.facebook.react.devsupport.S s10 = rVar;
        boolean z11 = this.f29122i;
        boolean z12 = this.f29123j;
        NotThreadSafeBridgeIdleDebugListener notThreadSafeBridgeIdleDebugListener = this.f29118e;
        LifecycleState lifecycleState = this.f29124k;
        if (lifecycleState == null) {
            throw new IllegalStateException("Initial lifecycle state was not set");
        }
        return new I(application, activity, aVar, javaScriptExecutorFactory, jSBundleLoaderCreateAssetLoader, str2, list, z10, s10, z11, z12, notThreadSafeBridgeIdleDebugListener, lifecycleState, this.f29125l, null, this.f29128o, this.f29129p, this.f29131r, this.f29132s, this.f29133t, this.f29134u, this.f29135v, this.f29136w, this.f29137x, this.f29138y, this.f29139z);
    }

    public final L d(Application application) {
        p026bb.n.g(application, "application");
        this.f29119f = application;
        return this;
    }

    public final L e(String str) {
        String str2;
        if (str == null) {
            str2 = null;
        } else {
            str2 = "assets://" + str;
        }
        this.f29115b = str2;
        this.f29116c = null;
        return this;
    }

    public final L f(P5.b bVar) {
        this.f29138y = bVar;
        return this;
    }

    public final L g(M5.c cVar) {
        this.f29137x = cVar;
        return this;
    }

    public final L h(com.facebook.react.devsupport.S s10) {
        this.f29121h = s10;
        return this;
    }

    public final L i(LifecycleState lifecycleState) {
        p026bb.n.g(lifecycleState, "initialLifecycleState");
        this.f29124k = lifecycleState;
        return this;
    }

    public final L j(String str) {
        p026bb.n.g(str, "jsBundleFile");
        if (!p308vc.q.N(str, "assets://", false, 2, null)) {
            return k(JSBundleLoader.INSTANCE.createFileLoader(str));
        }
        this.f29115b = str;
        this.f29116c = null;
        return this;
    }

    public final L k(JSBundleLoader jSBundleLoader) {
        p026bb.n.g(jSBundleLoader, "jsBundleLoader");
        this.f29116c = jSBundleLoader;
        this.f29115b = null;
        return this;
    }

    public final L l(JSExceptionHandler jSExceptionHandler) {
        this.f29125l = jSExceptionHandler;
        return this;
    }

    public final L m(String str) {
        p026bb.n.g(str, "jsMainModulePath");
        this.f29117d = str;
        return this;
    }

    public final L n(JavaScriptExecutorFactory javaScriptExecutorFactory) {
        this.f29130q = javaScriptExecutorFactory;
        return this;
    }

    public final L o(boolean z10) {
        this.f29128o = z10;
        return this;
    }

    public final L p(M5.h hVar) {
        this.f29139z = hVar;
        return this;
    }

    public final L q(V.a aVar) {
        this.f29135v = aVar;
        return this;
    }

    public final L s(boolean z10) {
        this.f29122i = z10;
        return this;
    }

    public final L t(E5.i iVar) {
        this.f29136w = iVar;
        return this;
    }

    public final L u(UIManagerProvider uIManagerProvider) {
        this.f29133t = uIManagerProvider;
        return this;
    }

    public final L v(boolean z10) {
        this.f29120g = z10;
        return this;
    }

    public final L r(M5.i iVar) {
        return this;
    }
}
