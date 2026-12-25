package p106h6;

import M5.e;
import Q5.i;
import android.content.Context;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.JavaScriptModuleRegistry;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.interop.InteropModuleRegistry;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;
import p026bb.n;
import p218p6.j;

/* JADX INFO: renamed from: h6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2481b extends ReactApplicationContext implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ReactHostImpl f37236q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicReference f37237r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f37238s;

    /* JADX INFO: renamed from: h6.b$a */
    private static final class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReactHostImpl f37239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f37240b;

        public a(ReactHostImpl reactHostImpl, Class cls) {
            n.g(reactHostImpl, "reactHost");
            n.g(cls, "jsModuleInterface");
            this.f37239a = reactHostImpl;
            this.f37240b = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            WritableNativeArray writableNativeArray;
            n.g(obj, "proxy");
            n.g(method, "method");
            if (objArr != null) {
                writableNativeArray = Arguments.fromJavaArgs(objArr);
                n.f(writableNativeArray, "fromJavaArgs(...)");
            } else {
                writableNativeArray = new WritableNativeArray();
            }
            ReactHostImpl reactHostImpl = this.f37239a;
            String jSModuleName = JavaScriptModuleRegistry.INSTANCE.getJSModuleName(this.f37240b);
            String name = method.getName();
            n.f(name, "getName(...)");
            reactHostImpl.h0(jSModuleName, name, writableNativeArray);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2481b(Context context, ReactHostImpl reactHostImpl) {
        super(context);
        n.g(context, "context");
        n.g(reactHostImpl, "reactHost");
        this.f37236q = reactHostImpl;
        this.f37237r = new AtomicReference();
        String simpleName = C2481b.class.getSimpleName();
        n.f(simpleName, "getSimpleName(...)");
        this.f37238s = simpleName;
        if (i.c()) {
            initializeInteropModules();
        }
    }

    public final Z5.a b() {
        return this.f37236q.w0();
    }

    public final e c() {
        return this.f37236q.getDevSupportManager();
    }

    public final void d(String str) {
        this.f37237r.set(str);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void emitDeviceEvent(String str, Object obj) {
        n.g(str, "eventName");
        ReactHostImpl reactHostImpl = this.f37236q;
        WritableNativeArray writableNativeArrayFromJavaArgs = Arguments.fromJavaArgs(new Object[]{str, obj});
        n.f(writableNativeArrayFromJavaArgs, "fromJavaArgs(...)");
        reactHostImpl.h0("RCTDeviceEventEmitter", "emit", writableNativeArrayFromJavaArgs);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public CatalystInstance getCatalystInstance() {
        if (I5.a.f7557f) {
            throw new UnsupportedOperationException("CatalystInstance is not supported when Bridgeless mode is enabled.");
        }
        Log.w(this.f37238s, "[WARNING] Bridgeless doesn't support CatalystInstance. Accessing an API that's not part of the new architecture is not encouraged usage.");
        return new C2480a(this.f37236q);
    }

    @Override // p218p6.j
    public EventDispatcher getEventDispatcher() {
        return this.f37236q.x0();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public UIManager getFabricUIManager() {
        return this.f37236q.h1();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public CallInvokerHolder getJSCallInvokerHolder() {
        return this.f37236q.A0();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public JavaScriptModule getJSModule(Class cls) {
        JavaScriptModule interopModule;
        n.g(cls, "jsInterface");
        InteropModuleRegistry interopModuleRegistry = this.mInteropModuleRegistry;
        if (interopModuleRegistry != null && (interopModule = interopModuleRegistry.getInteropModule(cls)) != null) {
            return interopModule;
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(this.f37236q, cls));
        n.e(objNewProxyInstance, "null cannot be cast to non-null type com.facebook.react.bridge.JavaScriptModule");
        JavaScriptModule javaScriptModule = (JavaScriptModule) objNewProxyInstance;
        if (javaScriptModule != null) {
            return javaScriptModule;
        }
        return null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public JavaScriptContextHolder getJavaScriptContextHolder() {
        return this.f37236q.y0();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public NativeModule getNativeModule(Class cls) {
        n.g(cls, "nativeModuleInterface");
        return this.f37236q.D0(cls);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public Collection getNativeModules() {
        return this.f37236q.F0();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public String getSourceURL() {
        return (String) this.f37237r.get();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void handleException(Exception exc) {
        n.g(exc, "e");
        this.f37236q.i1(exc);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasActiveCatalystInstance() {
        return hasActiveReactInstance();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasActiveReactInstance() {
        return this.f37236q.k1();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasCatalystInstance() {
        return false;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasNativeModule(Class cls) {
        n.g(cls, "nativeModuleInterface");
        return this.f37236q.j1(cls);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasReactInstance() {
        return this.f37236q.k1();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean isBridgeless() {
        return true;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void registerSegment(int i10, String str, Callback callback) {
        n.g(str, "path");
        n.g(callback, "callback");
        this.f37236q.v1(i10, str, callback);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public NativeModule getNativeModule(String str) {
        n.g(str, "name");
        return this.f37236q.E0(str);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void destroy() {
    }
}
