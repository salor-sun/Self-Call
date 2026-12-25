package com.facebook.react.runtime;

import android.content.res.AssetManager;
import android.view.ViewGroup;
import com.facebook.fbreact.specs.NativeExceptionsManagerSpec;
import com.facebook.jni.HybridData;
import com.facebook.react.C2074g;
import com.facebook.react.P;
import com.facebook.react.V;
import com.facebook.react.b0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSBundleLoaderDelegate;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.RuntimeScheduler;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.bridge.queue.MessageQueueThread;
import com.facebook.react.bridge.queue.MessageQueueThreadSpec;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.bridge.queue.ReactQueueConfiguration;
import com.facebook.react.bridge.queue.ReactQueueConfigurationImpl;
import com.facebook.react.bridge.queue.ReactQueueConfigurationSpec;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.u0;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.FabricUIManagerBinding;
import com.facebook.react.fabric.events.EventBeatManager;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.NativeMethodCallInvokerHolderImpl;
import com.facebook.react.uimanager.C2096e;
import com.facebook.react.uimanager.C2125u;
import com.facebook.react.uimanager.ComponentNameResolver;
import com.facebook.react.uimanager.ComponentNameResolverBinding;
import com.facebook.react.uimanager.K0;
import com.facebook.react.uimanager.L0;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.t0;
import com.facebook.soloader.SoLoader;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p106h6.C2481b;
import p106h6.C2484e;
import p106h6.InterfaceC2485f;
import p106h6.a0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u0092\u00012\u00020\u0001:\u0003unqBA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\\\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0083 ¢\u0006\u0004\b!\u0010\"J \u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0082 ¢\u0006\u0004\b'\u0010(J \u0010,\u001a\u00020&2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020#H\u0082 ¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.H\u0082 ¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201H\u0082 ¢\u0006\u0004\b2\u00103J\u0010\u00105\u001a\u000204H\u0082 ¢\u0006\u0004\b5\u00106J\u0010\u00108\u001a\u000207H\u0082 ¢\u0006\u0004\b8\u00109J \u0010=\u001a\u00020&2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020#H\u0082 ¢\u0006\u0004\b=\u0010>J\u0018\u0010@\u001a\u00020&2\u0006\u0010?\u001a\u00020:H\u0082 ¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020&¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020&2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ%\u0010L\u001a\u00020\f\"\b\b\u0000\u0010I*\u00020H2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000J¢\u0006\u0004\bL\u0010MJ'\u0010N\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010I*\u00020H2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000J¢\u0006\u0004\bN\u0010OJ!\u0010Q\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010I*\u00020H2\u0006\u0010P\u001a\u00020#¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020&2\u0006\u0010T\u001a\u00020SH\u0007¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020&2\u0006\u0010T\u001a\u00020SH\u0007¢\u0006\u0004\bW\u0010VJ\u000f\u0010X\u001a\u00020&H\u0007¢\u0006\u0004\bX\u0010CJ\u0010\u0010Z\u001a\u00020YH\u0086 ¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u000201H\u0086 ¢\u0006\u0004\b\\\u00103J(\u0010a\u001a\u00020&2\u0006\u0010]\u001a\u00020#2\u0006\u0010^\u001a\u00020#2\u0006\u0010`\u001a\u00020_H\u0086 ¢\u0006\u0004\ba\u0010bJ\u0010\u0010c\u001a\u00020&H\u0087 ¢\u0006\u0004\bc\u0010CJ\u0015\u0010e\u001a\u00020&2\u0006\u0010d\u001a\u00020:¢\u0006\u0004\be\u0010AJ\u001d\u0010g\u001a\u00020&2\u0006\u0010;\u001a\u00020:2\u0006\u0010f\u001a\u00020#¢\u0006\u0004\bg\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001a\u0010j\u001a\u00020 8\u0002X\u0083\u0004¢\u0006\f\n\u0004\bj\u0010k\u0012\u0004\bl\u0010CR\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010s\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010w\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0017\u0010}\u001a\u00020x8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u001b\u0010\u0083\u0001\u001a\u00020~8\u0006¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001d\u0010\u0089\u0001\u001a\u00030\u0084\u00018\u0006¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u008a\u00018F¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0015\u0010\u0091\u0001\u001a\u00030\u008e\u00018F¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0093\u0001"}, d2 = {"Lcom/facebook/react/runtime/ReactInstance;", "", "Lh6/b;", "context", "Lh6/f;", "delegate", "Lcom/facebook/react/fabric/ComponentFactory;", "componentFactory", "LM5/e;", "devSupportManager", "Lcom/facebook/react/bridge/queue/QueueThreadExceptionHandler;", "exceptionHandler", "", "useDevSupport", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "reactHostInspectorTarget", "<init>", "(Lh6/b;Lh6/f;Lcom/facebook/react/fabric/ComponentFactory;LM5/e;Lcom/facebook/react/bridge/queue/QueueThreadExceptionHandler;ZLcom/facebook/react/runtime/ReactHostInspectorTarget;)V", "Lcom/facebook/react/runtime/JSRuntimeFactory;", "jsRuntimeFactory", "Lcom/facebook/react/bridge/queue/MessageQueueThread;", "jsMessageQueueThread", "nativeModulesMessageQueueThread", "Lcom/facebook/react/modules/core/JavaTimerManager;", "timerManager", "Lcom/facebook/react/runtime/JSTimerExecutor;", "jsTimerExecutor", "Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;", "jReactExceptionsManager", "Lcom/facebook/react/runtime/BindingsInstaller;", "jBindingsInstaller", "isProfiling", "Lcom/facebook/jni/HybridData;", "initHybrid", "(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;Lcom/facebook/react/runtime/BindingsInstaller;ZLcom/facebook/react/runtime/ReactHostInspectorTarget;)Lcom/facebook/jni/HybridData;", "", "fileName", "sourceURL", "LMa/D;", "loadJSBundleFromFile", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/res/AssetManager;", "assetManager", "assetURL", "loadJSBundleFromAssets", "(Landroid/content/res/AssetManager;Ljava/lang/String;)V", "Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;", "getNativeMethodCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;", "Lcom/facebook/react/bridge/RuntimeExecutor;", "getUnbufferedRuntimeExecutor", "()Lcom/facebook/react/bridge/RuntimeExecutor;", "Lcom/facebook/react/bridge/RuntimeScheduler;", "getRuntimeScheduler", "()Lcom/facebook/react/bridge/RuntimeScheduler;", "", "getJavaScriptContext", "()J", "", "segmentId", "segmentPath", "registerSegmentNative", "(ILjava/lang/String;)V", "pressureLevel", "handleMemoryPressureJs", "(I)V", "x", "()V", "Lcom/facebook/react/bridge/JSBundleLoader;", "bundleLoader", "z", "(Lcom/facebook/react/bridge/JSBundleLoader;)V", "Lcom/facebook/react/bridge/NativeModule;", "T", "Ljava/lang/Class;", "nativeModuleInterface", "w", "(Ljava/lang/Class;)Z", "r", "(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;", "nativeModuleName", "s", "(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeModule;", "Lh6/a0;", "surface", "B", "(Lh6/a0;)V", "C", "n", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "getJSCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "getBufferedRuntimeExecutor", "moduleName", "methodName", "Lcom/facebook/react/bridge/NativeArray;", "args", "callFunctionOnModule", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/NativeArray;)V", "unregisterFromInspector", "level", "v", "path", "A", "a", "Lh6/b;", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "Lcom/facebook/react/internal/turbomodule/core/TurboModuleManager;", "b", "Lcom/facebook/react/internal/turbomodule/core/TurboModuleManager;", "turboModuleManager", "c", "Lcom/facebook/react/modules/core/JavaTimerManager;", "javaTimerManager", "Lcom/facebook/react/runtime/ReactInstance$b;", "d", "Lcom/facebook/react/runtime/ReactInstance$b;", "viewManagerResolver", "Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "e", "Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "u", "()Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "reactQueueConfiguration", "Lcom/facebook/react/fabric/FabricUIManager;", "f", "Lcom/facebook/react/fabric/FabricUIManager;", "p", "()Lcom/facebook/react/fabric/FabricUIManager;", "fabricUIManager", "Lcom/facebook/react/bridge/JavaScriptContextHolder;", "g", "Lcom/facebook/react/bridge/JavaScriptContextHolder;", "q", "()Lcom/facebook/react/bridge/JavaScriptContextHolder;", "javaScriptContextHolder", "", "t", "()Ljava/util/Collection;", "nativeModules", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "o", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "eventDispatcher", "h", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class ReactInstance {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f29879i;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2481b context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TurboModuleManager turboModuleManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final JavaTimerManager javaTimerManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b viewManagerResolver;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ReactQueueConfiguration reactQueueConfiguration;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final FabricUIManager fabricUIManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final JavaScriptContextHolder javaScriptContextHolder;
    private final HybridData mHybridData;

    public static final class a implements ComponentNameResolver {
        a() {
        }

        @Override // com.facebook.react.uimanager.ComponentNameResolver
        public String[] getComponentNames() {
            Collection collectionA = ReactInstance.this.viewManagerResolver.a();
            if (!collectionA.isEmpty()) {
                return (String[]) collectionA.toArray(new String[0]);
            }
            p146k4.a.m(ReactInstance.f29879i, "No ViewManager names found");
            return new String[0];
        }
    }

    private static final class b implements L0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f29888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C2481b f29889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f29890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Map f29891d;

        public b(List list, C2481b c2481b) {
            n.g(list, "reactPackages");
            n.g(c2481b, "context");
            this.f29888a = list;
            this.f29889b = c2481b;
            this.f29890c = new HashMap();
        }

        @Override // com.facebook.react.uimanager.L0
        public Collection a() {
            HashSet hashSet = new HashSet();
            hashSet.addAll(e());
            hashSet.addAll(c().keySet());
            return hashSet;
        }

        @Override // com.facebook.react.uimanager.L0
        public ViewManager b(String str) {
            n.g(str, "viewManagerName");
            ViewManager viewManagerD = d(str);
            return viewManagerD != null ? viewManagerD : (ViewManager) c().get(str);
        }

        public final synchronized Map c() {
            Map map = this.f29891d;
            if (map != null) {
                if (map == null) {
                    n.t("_eagerViewManagerMap");
                    map = null;
                }
                return map;
            }
            HashMap map2 = new HashMap();
            for (P p10 : this.f29888a) {
                if (!(p10 instanceof b0)) {
                    for (ViewManager viewManager : p10.createViewManagers(this.f29889b)) {
                        map2.put(viewManager.getName(), viewManager);
                    }
                }
            }
            this.f29891d = map2;
            return map2;
        }

        public final synchronized ViewManager d(String str) {
            ViewManager viewManagerC;
            n.g(str, "viewManagerName");
            if (this.f29890c.containsKey(str)) {
                return (ViewManager) this.f29890c.get(str);
            }
            for (P p10 : this.f29888a) {
                if ((p10 instanceof b0) && (viewManagerC = ((b0) p10).c(this.f29889b, str)) != null) {
                    this.f29890c.put(str, viewManagerC);
                    return viewManagerC;
                }
            }
            return null;
        }

        public final synchronized Collection e() {
            HashSet hashSet;
            try {
                hashSet = new HashSet();
                for (P p10 : this.f29888a) {
                    if (p10 instanceof b0) {
                        Collection collectionA = ((b0) p10).a(this.f29889b);
                        if (collectionA == null) {
                            p288u6.d.d(this.f29889b, "The ReactPackage called: `" + p10.getClass().getSimpleName() + "` is returning null for getViewManagerNames(). This is violating the signature of the method. That method should be updated to return an empty collection.");
                        } else {
                            hashSet.addAll(collectionA);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
            return hashSet;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactInstance$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JSTimerExecutor createJSTimerExecutor() {
            return ReactInstance.createJSTimerExecutor();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map d(List list, Map map) {
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
            E6.b.a(0L, "CreateUIManagerConstants").b("Lazy", Boolean.FALSE).c();
            try {
                return t0.c(list, null, map);
            } finally {
                E6.a.i(0L);
                ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final NativeMap e(ViewManager viewManager, Map map) {
            E6.b.a aVarA = E6.b.a(0L, "ReactInstance.getConstantsForViewManager");
            String name = viewManager.getName();
            n.f(name, "getName(...)");
            aVarA.b("ViewManager", name).b("Lazy", Boolean.TRUE).c();
            try {
                WritableNativeMap writableNativeMapMakeNativeMap = Arguments.makeNativeMap((Map<String, Object>) t0.d(viewManager, null, null, null, map));
                n.f(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
                return writableNativeMapMakeNativeMap;
            } finally {
                E6.b.b(0L).c();
            }
        }

        private Companion() {
        }
    }

    private final class d implements ReactJsExceptionHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final QueueThreadExceptionHandler f29892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReactInstance f29893b;

        public d(ReactInstance reactInstance, QueueThreadExceptionHandler queueThreadExceptionHandler) {
            n.g(queueThreadExceptionHandler, "queueThreadExceptionHandler");
            this.f29893b = reactInstance;
            this.f29892a = queueThreadExceptionHandler;
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler
        public void reportJsException(ReactJsExceptionHandler.ProcessedError processedError) {
            n.g(processedError, "errorMap");
            JavaOnlyMap javaOnlyMapB = u0.b(processedError);
            try {
                NativeModule nativeModuleS = this.f29893b.s("ExceptionsManager");
                if (nativeModuleS == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                ((NativeExceptionsManagerSpec) nativeModuleS).reportException(javaOnlyMapB);
            } catch (Exception e10) {
                this.f29892a.handleException(e10);
            }
        }
    }

    public static final class e implements JSBundleLoaderDelegate {
        e() {
        }

        @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
        public void loadScriptFromAssets(AssetManager assetManager, String str, boolean z10) {
            n.g(assetManager, "assetManager");
            n.g(str, "assetURL");
            ReactInstance.this.context.d(str);
            ReactInstance.this.loadJSBundleFromAssets(assetManager, str);
        }

        @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
        public void loadScriptFromFile(String str, String str2, boolean z10) {
            n.g(str, "fileName");
            n.g(str2, "sourceURL");
            ReactInstance.this.context.d(str2);
            ReactInstance.this.loadJSBundleFromFile(str, str2);
        }

        @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
        public void loadSplitBundleFromFile(String str, String str2) {
            n.g(str, "fileName");
            n.g(str2, "sourceURL");
            ReactInstance.this.loadJSBundleFromFile(str, str2);
        }

        @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
        public void setSourceURLs(String str, String str2) {
            n.g(str, "deviceURL");
            n.g(str2, "remoteURL");
            ReactInstance.this.context.d(str);
        }
    }

    static {
        String simpleName = ReactInstance.class.getSimpleName();
        n.f(simpleName, "getSimpleName(...)");
        f29879i = simpleName;
        SoLoader.t("rninstance");
    }

    public ReactInstance(C2481b c2481b, InterfaceC2485f interfaceC2485f, ComponentFactory componentFactory, M5.e eVar, QueueThreadExceptionHandler queueThreadExceptionHandler, boolean z10, ReactHostInspectorTarget reactHostInspectorTarget) {
        n.g(c2481b, "context");
        n.g(interfaceC2485f, "delegate");
        n.g(componentFactory, "componentFactory");
        n.g(eVar, "devSupportManager");
        n.g(queueThreadExceptionHandler, "exceptionHandler");
        this.context = c2481b;
        E6.a.c(0L, "ReactInstance.initialize");
        MessageQueueThreadSpec.Companion companion = MessageQueueThreadSpec.INSTANCE;
        ReactQueueConfigurationImpl reactQueueConfigurationImplCreate = ReactQueueConfigurationImpl.INSTANCE.create(new ReactQueueConfigurationSpec(companion.newBackgroundThreadSpec("v_native"), companion.newBackgroundThreadSpec("v_js")), queueThreadExceptionHandler);
        this.reactQueueConfiguration = reactQueueConfigurationImplCreate;
        p146k4.a.b(f29879i, "Calling initializeMessageQueueThreads()");
        c2481b.initializeMessageQueueThreads(reactQueueConfigurationImplCreate);
        MessageQueueThread jSQueueThread = reactQueueConfigurationImplCreate.getJSQueueThread();
        MessageQueueThread nativeModulesQueueThread = reactQueueConfigurationImplCreate.getNativeModulesQueueThread();
        com.facebook.react.modules.core.b.C0404b c0404b = com.facebook.react.modules.core.b.f29661f;
        c0404b.b(P5.a.b());
        eVar.u();
        JSTimerExecutor jSTimerExecutorCreateJSTimerExecutor = INSTANCE.createJSTimerExecutor();
        JavaTimerManager javaTimerManager = new JavaTimerManager(c2481b, jSTimerExecutorCreateJSTimerExecutor, c0404b.a(), eVar);
        this.javaTimerManager = javaTimerManager;
        this.mHybridData = initHybrid(interfaceC2485f.getJsRuntimeFactory(), jSQueueThread, nativeModulesQueueThread, javaTimerManager, jSTimerExecutorCreateJSTimerExecutor, new d(this, queueThreadExceptionHandler), interfaceC2485f.getBindingsInstaller(), E6.a.j(0L) || InspectorFlags.getIsProfilingBuild(), reactHostInspectorTarget);
        this.javaScriptContextHolder = new JavaScriptContextHolder(getJavaScriptContext());
        E6.a.c(0L, "ReactInstance.initialize#initTurboModules");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2484e(c2481b.c(), c2481b.b()));
        if (z10) {
            arrayList.add(new C2074g());
        }
        arrayList.addAll(interfaceC2485f.getReactPackages());
        V vA = interfaceC2485f.getTurboModuleManagerDelegateBuilder().c(arrayList).d(c2481b).a();
        RuntimeExecutor unbufferedRuntimeExecutor = getUnbufferedRuntimeExecutor();
        this.turboModuleManager = new TurboModuleManager(unbufferedRuntimeExecutor, vA, getJSCallInvokerHolder(), getNativeMethodCallInvokerHolder());
        E6.a.i(0L);
        E6.a.c(0L, "ReactInstance.initialize#initFabric");
        b bVar = new b(arrayList, c2481b);
        this.viewManagerResolver = bVar;
        ComponentNameResolverBinding.install(unbufferedRuntimeExecutor, new a());
        if (Q5.b.x()) {
            final HashMap map = new HashMap();
            UIConstantsProviderBinding.install(unbufferedRuntimeExecutor, new UIConstantsProviderBinding.DefaultEventTypesProvider() { // from class: h6.V
                @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.DefaultEventTypesProvider
                public final NativeMap getDefaultEventTypes() {
                    return ReactInstance.e();
                }
            }, new UIConstantsProviderBinding.ConstantsForViewManagerProvider() { // from class: h6.W
                @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.ConstantsForViewManagerProvider
                public final NativeMap getConstantsForViewManager(String str) {
                    return ReactInstance.f(this.f37221a, map, str);
                }
            }, new UIConstantsProviderBinding.ConstantsProvider() { // from class: h6.X
                @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.ConstantsProvider
                public final NativeMap getConstants() {
                    return ReactInstance.g(this.f37223a, map);
                }
            });
        }
        EventBeatManager eventBeatManager = new EventBeatManager();
        FabricUIManager fabricUIManager = new FabricUIManager(c2481b, new K0(bVar), eventBeatManager);
        this.fabricUIManager = fabricUIManager;
        C2096e.g(c2481b);
        new FabricUIManagerBinding().register(getBufferedRuntimeExecutor(), getRuntimeScheduler(), fabricUIManager, eventBeatManager, componentFactory);
        fabricUIManager.initialize();
        E6.a.i(0L);
        E6.a.i(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native JSTimerExecutor createJSTimerExecutor();

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeMap e() {
        WritableNativeMap writableNativeMapMakeNativeMap = Arguments.makeNativeMap((Map<String, Object>) t0.a());
        n.f(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
        return writableNativeMapMakeNativeMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeMap f(ReactInstance reactInstance, Map map, String str) {
        n.g(str, "viewManagerName");
        ViewManager viewManagerB = reactInstance.viewManagerResolver.b(str);
        if (viewManagerB == null) {
            return null;
        }
        return INSTANCE.e(viewManagerB, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeMap g(ReactInstance reactInstance, Map map) {
        Map mapD = INSTANCE.d(new ArrayList(reactInstance.viewManagerResolver.c().values()), map);
        Collection collectionE = reactInstance.viewManagerResolver.e();
        if (!collectionE.isEmpty()) {
            mapD.put("ViewManagerNames", new ArrayList(collectionE));
            mapD.put("LazyViewManagersEnabled", Boolean.TRUE);
        }
        WritableNativeMap writableNativeMapMakeNativeMap = Arguments.makeNativeMap((Map<String, Object>) mapD);
        n.f(writableNativeMapMakeNativeMap, "makeNativeMap(...)");
        return writableNativeMapMakeNativeMap;
    }

    private final native long getJavaScriptContext();

    private final native NativeMethodCallInvokerHolderImpl getNativeMethodCallInvokerHolder();

    private final native RuntimeScheduler getRuntimeScheduler();

    private final native RuntimeExecutor getUnbufferedRuntimeExecutor();

    private final native void handleMemoryPressureJs(int pressureLevel);

    private final native HybridData initHybrid(JSRuntimeFactory jsRuntimeFactory, MessageQueueThread jsMessageQueueThread, MessageQueueThread nativeModulesMessageQueueThread, JavaTimerManager timerManager, JSTimerExecutor jsTimerExecutor, ReactJsExceptionHandler jReactExceptionsManager, BindingsInstaller jBindingsInstaller, boolean isProfiling, ReactHostInspectorTarget reactHostInspectorTarget);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromAssets(AssetManager assetManager, String assetURL);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromFile(String fileName, String sourceURL);

    private final native void registerSegmentNative(int segmentId, String segmentPath);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(ReactInstance reactInstance) {
        E6.a.c(0L, "initializeEagerTurboModules");
        Iterator<String> it = reactInstance.turboModuleManager.getEagerInitModuleNames().iterator();
        while (it.hasNext()) {
            reactInstance.turboModuleManager.getModule(it.next());
        }
        E6.a.i(0L);
    }

    public final void A(int segmentId, String path) {
        n.g(path, "path");
        registerSegmentNative(segmentId, path);
    }

    public final void B(a0 surface) {
        n.g(surface, "surface");
        String str = f29879i;
        p146k4.a.b(str, "startSurface() is called with surface: " + surface.l());
        E6.a.c(0L, "ReactInstance.startSurface");
        ViewGroup viewGroupA = surface.a();
        if (viewGroupA == null) {
            throw new IllegalStateException("Starting surface without a view is not supported, use prerenderSurface instead.");
        }
        if (viewGroupA.getId() != -1) {
            ReactSoftExceptionLogger.logSoftException(str, new C2125u("surfaceView's is NOT equal to View.NO_ID before calling startSurface."));
            viewGroupA.setId(-1);
        }
        if (surface.n()) {
            this.fabricUIManager.attachRootView(surface.k(), viewGroupA);
        } else {
            this.fabricUIManager.startSurface(surface.k(), surface.g(), viewGroupA);
        }
        E6.a.i(0L);
    }

    public final void C(a0 surface) {
        n.g(surface, "surface");
        p146k4.a.b(f29879i, "stopSurface() is called with surface: " + surface.l());
        this.fabricUIManager.stopSurface(surface.k());
    }

    public final native void callFunctionOnModule(String moduleName, String methodName, NativeArray args);

    public final native RuntimeExecutor getBufferedRuntimeExecutor();

    public final native CallInvokerHolderImpl getJSCallInvokerHolder();

    public final void n() {
        p146k4.a.b(f29879i, "ReactInstance.destroy() is called.");
        this.reactQueueConfiguration.destroy();
        this.turboModuleManager.invalidate();
        this.fabricUIManager.invalidate();
        this.javaTimerManager.x();
        this.mHybridData.resetNative();
        this.javaScriptContextHolder.clear();
    }

    public final EventDispatcher o() {
        EventDispatcher eventDispatcher = this.fabricUIManager.getEventDispatcher();
        n.f(eventDispatcher, "<get-eventDispatcher>(...)");
        return eventDispatcher;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final FabricUIManager getFabricUIManager() {
        return this.fabricUIManager;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final JavaScriptContextHolder getJavaScriptContextHolder() {
        return this.javaScriptContextHolder;
    }

    public final NativeModule r(Class nativeModuleInterface) {
        n.g(nativeModuleInterface, "nativeModuleInterface");
        T5.a aVar = (T5.a) nativeModuleInterface.getAnnotation(T5.a.class);
        if (aVar != null) {
            return s(aVar.name());
        }
        return null;
    }

    public final NativeModule s(String nativeModuleName) {
        NativeModule module;
        n.g(nativeModuleName, "nativeModuleName");
        synchronized (this.turboModuleManager) {
            module = this.turboModuleManager.getModule(nativeModuleName);
        }
        return module;
    }

    public final Collection t() {
        return this.turboModuleManager.getModules();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final ReactQueueConfiguration getReactQueueConfiguration() {
        return this.reactQueueConfiguration;
    }

    public final native void unregisterFromInspector();

    public final void v(int level) {
        try {
            handleMemoryPressureJs(level);
        } catch (NullPointerException unused) {
            ReactSoftExceptionLogger.logSoftException(f29879i, new ReactNoCrashSoftException("Native method handleMemoryPressureJs is called earlier than librninstance.so got ready."));
        }
    }

    public final boolean w(Class nativeModuleInterface) {
        n.g(nativeModuleInterface, "nativeModuleInterface");
        T5.a aVar = (T5.a) nativeModuleInterface.getAnnotation(T5.a.class);
        if (aVar != null) {
            return this.turboModuleManager.hasModule(aVar.name());
        }
        return false;
    }

    public final void x() {
        this.reactQueueConfiguration.getNativeModulesQueueThread().runOnQueue(new Runnable() { // from class: h6.U
            @Override // java.lang.Runnable
            public final void run() {
                ReactInstance.y(this.f37220q);
            }
        });
    }

    public final void z(JSBundleLoader bundleLoader) {
        n.g(bundleLoader, "bundleLoader");
        E6.a.c(0L, "ReactInstance.loadJSBundle");
        bundleLoader.loadScript(new e());
        E6.a.i(0L);
    }
}
