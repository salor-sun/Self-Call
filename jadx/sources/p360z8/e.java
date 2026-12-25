package p360z8;

import Ma.j;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import com.facebook.react.AbstractC2041a;
import com.facebook.react.b0;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Lazy;
import p012ab.a;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractC2041a implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lazy f46081a = j.b(new a() { // from class: z8.a
        @Override // p012ab.a
        public final Object invoke() {
            return e.l();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map i() {
        Annotation annotation = RNGestureHandlerModule.class.getAnnotation(T5.a.class);
        n.d(annotation);
        T5.a aVar = (T5.a) annotation;
        String strName = aVar.name();
        String name = RNGestureHandlerModule.class.getName();
        n.f(name, "getName(...)");
        return O.m(v.a("RNGestureHandlerModule", new ReactModuleInfo(strName, name, aVar.canOverrideExistingModule(), aVar.needsEagerInit(), aVar.isCxxModule(), true)));
    }

    private final Map k() {
        return (Map) this.f46081a.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map l() {
        ModuleSpec.Companion companion = ModuleSpec.INSTANCE;
        return O.l(v.a(RNGestureHandlerRootViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: z8.c
            @Override // javax.inject.Provider
            public final Object get() {
                return e.m();
            }
        })), v.a(RNGestureHandlerButtonViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: z8.d
            @Override // javax.inject.Provider
            public final Object get() {
                return e.n();
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule m() {
        return new RNGestureHandlerRootViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule n() {
        return new RNGestureHandlerButtonViewManager();
    }

    @Override // com.facebook.react.b0
    public ViewManager c(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        n.g(reactApplicationContext, "reactContext");
        n.g(str, "viewManagerName");
        ModuleSpec moduleSpec = (ModuleSpec) k().get(str);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC2041a, com.facebook.react.P
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        n.g(reactApplicationContext, "reactContext");
        return AbstractC1199u.o(new RNGestureHandlerRootViewManager(), new RNGestureHandlerButtonViewManager());
    }

    @Override // com.facebook.react.AbstractC2041a
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        n.g(str, "name");
        n.g(reactApplicationContext, "reactContext");
        if (n.c(str, "RNGestureHandlerModule")) {
            return new RNGestureHandlerModule(reactApplicationContext);
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC2041a
    public U5.a getReactModuleInfoProvider() throws InvocationTargetException {
        try {
            Object objNewInstance = Class.forName("com.swmansion.gesturehandler.RNGestureHandlerPackage$$ReactModuleInfoProvider").getDeclaredConstructor(null).newInstance(null);
            n.e(objNewInstance, "null cannot be cast to non-null type com.facebook.react.module.model.ReactModuleInfoProvider");
            return (U5.a) objNewInstance;
        } catch (ClassNotFoundException unused) {
            return new U5.a() { // from class: z8.b
                @Override // U5.a
                public final Map a() {
                    return e.i();
                }
            };
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("No ReactModuleInfoProvider for RNGestureHandlerPackage$$ReactModuleInfoProvider", e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("No ReactModuleInfoProvider for RNGestureHandlerPackage$$ReactModuleInfoProvider", e11);
        }
    }

    @Override // com.facebook.react.AbstractC2041a
    protected List getViewManagers(ReactApplicationContext reactApplicationContext) {
        n.g(reactApplicationContext, "reactContext");
        return AbstractC1199u.W0(k().values());
    }

    @Override // com.facebook.react.b0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public List a(ReactApplicationContext reactApplicationContext) {
        n.g(reactApplicationContext, "reactContext");
        return AbstractC1199u.U0(k().keySet());
    }
}
