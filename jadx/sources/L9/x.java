package L9;

import Ma.D;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JSIContext;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f8644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f8645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f8646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSIContext f8647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p f8648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final JNIDeallocator f8649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p011aa.e f8650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p011aa.b f8651h;

    public x(c cVar, WeakReference weakReference) {
        p026bb.n.g(cVar, "appContext");
        p026bb.n.g(weakReference, "reactContextHolder");
        this.f8644a = weakReference;
        this.f8645b = z.a(cVar);
        this.f8646c = new q(z.a(this));
        Q9.b bVar = new Q9.b();
        bVar.m(this);
        this.f8648e = new p(bVar);
        this.f8649f = new JNIDeallocator(false, 1, null);
        this.f8650g = new p011aa.e(this);
        this.f8651h = new p011aa.b();
    }

    private final boolean k() {
        return this.f8647d != null;
    }

    public final void a() {
        ((Q9.b) this.f8648e.g()).m(null);
        this.f8649f.b();
    }

    public final c b() {
        return (c) this.f8645b.get();
    }

    public final p011aa.b c() {
        return this.f8651h;
    }

    public final p d() {
        return this.f8648e;
    }

    public final JNIDeallocator e() {
        return this.f8649f;
    }

    public final JSIContext f() {
        JSIContext jSIContext = this.f8647d;
        if (jSIContext != null) {
            return jSIContext;
        }
        p026bb.n.t("jsiContext");
        return null;
    }

    public final WeakReference g() {
        return this.f8644a;
    }

    public final q h() {
        return this.f8646c;
    }

    public final p011aa.e i() {
        return this.f8650g;
    }

    public final void j() {
        JavaScriptContextHolder javaScriptContextHolder;
        synchronized (this) {
            if (k()) {
                p095g9.d.g(e.a(), "⚠️ JSI interop was already installed", null, 2, null);
                return;
            }
            p018b3.a.c("[ExpoModulesCore] " + (this + ".installJSIContext"));
            try {
                try {
                    l(new JSIContext());
                    ReactApplicationContext reactApplicationContext = (ReactApplicationContext) g().get();
                    if (reactApplicationContext != null && (javaScriptContextHolder = reactApplicationContext.getJavaScriptContextHolder()) != null) {
                        Long lValueOf = Long.valueOf(javaScriptContextHolder.getContext());
                        if (lValueOf.longValue() == 0) {
                            lValueOf = null;
                        }
                        if (lValueOf == null) {
                            p095g9.d.b(e.a(), "❌ Cannot install JSI interop - JS runtime pointer is null", null, 2, null);
                        } else {
                            long jLongValue = lValueOf.longValue();
                            if (reactApplicationContext.isBridgeless()) {
                                JSIContext jSIContextF = f();
                                RuntimeExecutor runtimeExecutor = reactApplicationContext.getCatalystInstance().getRuntimeExecutor();
                                p026bb.n.d(runtimeExecutor);
                                jSIContextF.j(this, jLongValue, runtimeExecutor);
                            } else {
                                JSIContext jSIContextF2 = f();
                                CallInvokerHolder jSCallInvokerHolder = reactApplicationContext.getCatalystInstance().getJSCallInvokerHolder();
                                p026bb.n.e(jSCallInvokerHolder, "null cannot be cast to non-null type com.facebook.react.turbomodule.core.CallInvokerHolderImpl");
                                jSIContextF2.e(this, jLongValue, (CallInvokerHolderImpl) jSCallInvokerHolder);
                            }
                            e.a().c("✅ JSI interop was installed");
                        }
                    }
                } catch (Throwable th) {
                    e.a().a("❌ Cannot install JSI interop: " + th, th);
                }
                D d10 = D.f10906a;
                p018b3.a.f();
            } catch (Throwable th2) {
                p018b3.a.f();
                throw th2;
            }
        }
    }

    public final void l(JSIContext jSIContext) {
        p026bb.n.g(jSIContext, "<set-?>");
        this.f8647d = jSIContext;
    }
}
