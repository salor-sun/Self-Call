package expo.modules.kotlin.jni;

import L9.p;
import L9.q;
import L9.x;
import L9.z;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.soloader.SoLoader;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import p011aa.b;
import p011aa.c;
import p011aa.e;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 S2\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001GB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0082 ¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0082 ¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0086 ¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0086 ¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#H\u0086 ¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020#H\u0086 ¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\u000fH\u0086 ¢\u0006\u0004\b'\u0010\u0005J \u0010+\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020#H\u0086 ¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010-\u001a\u00020\u001cH\u0007¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u0002012\u0006\u0010-\u001a\u00020\u001cH\u0007¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\b\u0012\u0004\u0012\u00020\u001c04H\u0007¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u00020\u000f2\u0006\u00108\u001a\u0002072\u0006\u0010*\u001a\u00020#H\u0007¢\u0006\u0004\b9\u0010:J\u0019\u0010;\u001a\u0004\u0018\u00010#2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b=\u0010>J#\u0010@\u001a\u00020\u000f2\n\u00108\u001a\u0006\u0012\u0002\b\u00030?2\u0006\u0010*\u001a\u00020#H\u0007¢\u0006\u0004\b@\u0010AJ\u001d\u0010B\u001a\u0004\u0018\u00010#2\n\u00108\u001a\u0006\u0012\u0002\b\u00030?H\u0007¢\u0006\u0004\bB\u0010CJ\u0011\u0010D\u001a\u0004\u0018\u00010.H\u0007¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u000fH\u0004¢\u0006\u0004\bF\u0010\u0005J\u000f\u0010G\u001a\u00020\u000fH\u0016¢\u0006\u0004\bG\u0010\u0005J\u000f\u0010H\u001a\u00020\u000fH\u0016¢\u0006\u0004\bH\u0010\u0005R(\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00160I8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006T"}, d2 = {"Lexpo/modules/kotlin/jni/JSIContext;", "Lexpo/modules/kotlin/jni/Destructible;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "", "jsRuntimePointer", "Lexpo/modules/kotlin/jni/JNIDeallocator;", "jniDeallocator", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "jsInvokerHolder", "LMa/D;", "installJSI", "(JLexpo/modules/kotlin/jni/JNIDeallocator;Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;)V", "Lcom/facebook/react/bridge/RuntimeExecutor;", "runtimeExecutor", "installJSIForBridgeless", "(JLexpo/modules/kotlin/jni/JNIDeallocator;Lcom/facebook/react/bridge/RuntimeExecutor;)V", "LL9/x;", "runtimeContext", "e", "(LL9/x;JLcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;)V", "j", "(LL9/x;JLcom/facebook/react/bridge/RuntimeExecutor;)V", "", "script", "Lexpo/modules/kotlin/jni/JavaScriptValue;", "evaluateScript", "(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptValue;", "evaluateVoidScript", "(Ljava/lang/String;)V", "Lexpo/modules/kotlin/jni/JavaScriptObject;", "global", "()Lexpo/modules/kotlin/jni/JavaScriptObject;", "createObject", "drainJSEventLoop", "", "id", "js", "setNativeStateForSharedObject", "(ILexpo/modules/kotlin/jni/JavaScriptObject;)V", "name", "Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "getJavaScriptModuleObject", "(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "", "hasModule", "(Ljava/lang/String;)Z", "", "getJavaScriptModulesName", "()[Ljava/lang/String;", "", "native", "registerSharedObject", "(Ljava/lang/Object;Lexpo/modules/kotlin/jni/JavaScriptObject;)V", "getSharedObject", "(I)Lexpo/modules/kotlin/jni/JavaScriptObject;", "deleteSharedObject", "(I)V", "Ljava/lang/Class;", "registerClass", "(Ljava/lang/Class;Lexpo/modules/kotlin/jni/JavaScriptObject;)V", "getJavascriptClass", "(Ljava/lang/Class;)Lexpo/modules/kotlin/jni/JavaScriptObject;", "getCoreModuleObject", "()Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "finalize", "a", "close", "Ljava/lang/ref/WeakReference;", "q", "Ljava/lang/ref/WeakReference;", "b", "()Ljava/lang/ref/WeakReference;", "m", "(Ljava/lang/ref/WeakReference;)V", "runtimeContextHolder", "mHybridData", "Lcom/facebook/jni/HybridData;", "r", "expo-modules-core_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class JSIContext implements Destructible, AutoCloseable {
    private final HybridData mHybridData = initHybrid();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public WeakReference runtimeContextHolder;

    static {
        SoLoader.t("expo-modules-core");
    }

    private final native HybridData initHybrid();

    private final native void installJSI(long jsRuntimePointer, JNIDeallocator jniDeallocator, CallInvokerHolderImpl jsInvokerHolder);

    private final native void installJSIForBridgeless(long jsRuntimePointer, JNIDeallocator jniDeallocator, RuntimeExecutor runtimeExecutor);

    @Override // expo.modules.kotlin.jni.Destructible
    public void a() {
        this.mHybridData.resetNative();
    }

    public final WeakReference b() {
        WeakReference weakReference = this.runtimeContextHolder;
        if (weakReference != null) {
            return weakReference;
        }
        n.t("runtimeContextHolder");
        return null;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        a();
    }

    public final native JavaScriptObject createObject();

    public final void deleteSharedObject(int id) {
        e eVarI;
        x xVar = (x) b().get();
        if (xVar == null || (eVarI = xVar.i()) == null) {
            return;
        }
        eVarI.b(c.b(id));
    }

    public final native void drainJSEventLoop();

    public final void e(x runtimeContext, long jsRuntimePointer, CallInvokerHolderImpl jsInvokerHolder) {
        n.g(runtimeContext, "runtimeContext");
        n.g(jsInvokerHolder, "jsInvokerHolder");
        m(z.a(runtimeContext));
        installJSI(jsRuntimePointer, runtimeContext.e(), jsInvokerHolder);
    }

    public final native JavaScriptValue evaluateScript(String script);

    public final native void evaluateVoidScript(String script);

    protected final void finalize() {
        a();
    }

    public final JavaScriptModuleObject_ getCoreModuleObject() {
        p pVarD;
        x xVar = (x) b().get();
        if (xVar == null || (pVarD = xVar.d()) == null) {
            return null;
        }
        return pVarD.f();
    }

    public final JavaScriptModuleObject_ getJavaScriptModuleObject(String name) {
        q qVarH;
        p pVarS;
        n.g(name, "name");
        x xVar = (x) b().get();
        if (xVar == null || (qVarH = xVar.h()) == null || (pVarS = qVarH.s(name)) == null) {
            return null;
        }
        return pVarS.f();
    }

    public final String[] getJavaScriptModulesName() {
        q qVarH;
        Map mapX;
        Set setKeySet;
        String[] strArr;
        x xVar = (x) b().get();
        return (xVar == null || (qVarH = xVar.h()) == null || (mapX = qVarH.x()) == null || (setKeySet = mapX.keySet()) == null || (strArr = (String[]) setKeySet.toArray(new String[0])) == null) ? new String[0] : strArr;
    }

    public final JavaScriptObject getJavascriptClass(Class<?> cls) {
        b bVarC;
        n.g(cls, "native");
        x xVar = (x) b().get();
        if (xVar == null || (bVarC = xVar.c()) == null) {
            return null;
        }
        return bVarC.e(cls);
    }

    public final JavaScriptObject getSharedObject(int id) {
        x xVar = (x) b().get();
        if (xVar == null) {
            return null;
        }
        return c.e(c.b(id), xVar);
    }

    public final native JavaScriptObject global();

    public final boolean hasModule(String name) {
        q qVarH;
        n.g(name, "name");
        x xVar = (x) b().get();
        if (xVar == null || (qVarH = xVar.h()) == null) {
            return false;
        }
        return qVarH.z(name);
    }

    public final void j(x runtimeContext, long jsRuntimePointer, RuntimeExecutor runtimeExecutor) {
        n.g(runtimeContext, "runtimeContext");
        n.g(runtimeExecutor, "runtimeExecutor");
        m(z.a(runtimeContext));
        installJSIForBridgeless(jsRuntimePointer, runtimeContext.e(), runtimeExecutor);
    }

    public final void m(WeakReference weakReference) {
        n.g(weakReference, "<set-?>");
        this.runtimeContextHolder = weakReference;
    }

    public final void registerClass(Class<?> cls, JavaScriptObject js) {
        b bVarC;
        n.g(cls, "native");
        n.g(js, "js");
        x xVar = (x) b().get();
        if (xVar == null || (bVarC = xVar.c()) == null) {
            return;
        }
        bVarC.b(cls, js);
    }

    public final void registerSharedObject(Object obj, JavaScriptObject js) {
        e eVarI;
        n.g(obj, "native");
        n.g(js, "js");
        x xVar = (x) b().get();
        if (xVar == null || (eVarI = xVar.i()) == null) {
            return;
        }
        c.a(eVarI.a((SharedObject) obj, js));
    }

    public final native void setNativeStateForSharedObject(int id, JavaScriptObject js);
}
