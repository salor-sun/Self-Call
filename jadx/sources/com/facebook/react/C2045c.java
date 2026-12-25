package com.facebook.react;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.devsupport.LogBoxModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ExceptionsManagerModule;
import com.facebook.react.modules.core.HeadlessJsTaskSupportModule;
import com.facebook.react.modules.core.TimingModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.debug.SourceCodeModule;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.modules.systeminfo.AndroidInfoModule;
import com.facebook.react.uimanager.L0;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2045c extends AbstractC2041a implements S {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f29277e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f29278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Z5.a f29279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f29280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29281d;

    /* JADX INFO: renamed from: com.facebook.react.c$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.c$b */
    public static final class b implements L0 {
        b() {
        }

        @Override // com.facebook.react.uimanager.L0
        public Collection a() {
            Collection collectionJ = C2045c.this.f29278a.J();
            p026bb.n.f(collectionJ, "getViewManagerNames(...)");
            return collectionJ;
        }

        @Override // com.facebook.react.uimanager.L0
        public ViewManager b(String str) {
            p026bb.n.g(str, "viewManagerName");
            return C2045c.this.f29278a.A(str);
        }
    }

    static {
        G5.b.a("CoreModulesPackage", G5.a.ERROR);
    }

    public C2045c(I i10, Z5.a aVar, boolean z10, int i11) {
        p026bb.n.g(i10, "reactInstanceManager");
        p026bb.n.g(aVar, "hardwareBackBtnHandler");
        this.f29278a = i10;
        this.f29279b = aVar;
        this.f29280c = z10;
        this.f29281d = i11;
    }

    private final UIManagerModule createUIManager(ReactApplicationContext reactApplicationContext) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_START);
        E6.a.c(0L, "createUIManagerModule");
        try {
            return this.f29280c ? new UIManagerModule(reactApplicationContext, new b(), this.f29281d) : new UIManagerModule(reactApplicationContext, (List<ViewManager>) this.f29278a.I(reactApplicationContext), this.f29281d);
        } finally {
            E6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_END);
        }
    }

    private final U5.a g() {
        Class[] clsArr = {AndroidInfoModule.class, DeviceEventManagerModule.class, DeviceInfoModule.class, DevMenuModule.class, DevSettingsModule.class, ExceptionsManagerModule.class, LogBoxModule.class, HeadlessJsTaskSupportModule.class, SourceCodeModule.class, TimingModule.class, UIManagerModule.class};
        final HashMap map = new HashMap();
        for (int i10 = 0; i10 < 11; i10++) {
            Class cls = clsArr[i10];
            T5.a aVar = (T5.a) cls.getAnnotation(T5.a.class);
            if (aVar != null) {
                String strName = aVar.name();
                String strName2 = aVar.name();
                String name = cls.getName();
                p026bb.n.f(name, "getName(...)");
                map.put(strName, new ReactModuleInfo(strName2, name, aVar.canOverrideExistingModule(), aVar.needsEagerInit(), aVar.isCxxModule(), ReactModuleInfo.f29618g.a(cls)));
            }
        }
        return new U5.a() { // from class: com.facebook.react.b
            @Override // U5.a
            public final Map a() {
                return C2045c.h(map);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map h(Map map) {
        return map;
    }

    @Override // com.facebook.react.S
    public void b() {
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_CORE_REACT_PACKAGE_END);
    }

    @Override // com.facebook.react.S
    public void d() {
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_CORE_REACT_PACKAGE_START);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.AbstractC2041a
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(str, "name");
        p026bb.n.g(reactApplicationContext, "reactContext");
        switch (str.hashCode()) {
            case -2013505529:
                if (str.equals("LogBox")) {
                    M5.e eVarE = this.f29278a.E();
                    p026bb.n.f(eVarE, "getDevSupportManager(...)");
                    return new LogBoxModule(reactApplicationContext, eVarE);
                }
                break;
            case -1789797270:
                if (str.equals("Timing")) {
                    M5.e eVarE2 = this.f29278a.E();
                    p026bb.n.f(eVarE2, "getDevSupportManager(...)");
                    return new TimingModule(reactApplicationContext, eVarE2);
                }
                break;
            case -1633589448:
                if (str.equals("DevSettings")) {
                    M5.e eVarE3 = this.f29278a.E();
                    p026bb.n.f(eVarE3, "getDevSupportManager(...)");
                    return new DevSettingsModule(reactApplicationContext, eVarE3);
                }
                break;
            case -1520650172:
                if (str.equals("DeviceInfo")) {
                    return new DeviceInfoModule(reactApplicationContext);
                }
                break;
            case -1071344908:
                if (str.equals("DevMenu")) {
                    M5.e eVarE4 = this.f29278a.E();
                    p026bb.n.f(eVarE4, "getDevSupportManager(...)");
                    return new DevMenuModule(reactApplicationContext, eVarE4);
                }
                break;
            case -1037217463:
                if (str.equals("DeviceEventManager")) {
                    return new DeviceEventManagerModule(reactApplicationContext, this.f29279b);
                }
                break;
            case -790603268:
                if (str.equals("PlatformConstants")) {
                    return new AndroidInfoModule(reactApplicationContext);
                }
                break;
            case 512434409:
                if (str.equals("ExceptionsManager")) {
                    M5.e eVarE5 = this.f29278a.E();
                    p026bb.n.f(eVarE5, "getDevSupportManager(...)");
                    return new ExceptionsManagerModule(eVarE5);
                }
                break;
            case 881516744:
                if (str.equals("SourceCode")) {
                    return new SourceCodeModule(reactApplicationContext);
                }
                break;
            case 1256514152:
                if (str.equals("HeadlessJsTaskSupport")) {
                    return new HeadlessJsTaskSupportModule(reactApplicationContext);
                }
                break;
            case 1861242489:
                if (str.equals(UIManagerModule.NAME)) {
                    return createUIManager(reactApplicationContext);
                }
                break;
        }
        throw new IllegalArgumentException("In CoreModulesPackage, could not find Native module for " + str);
    }

    @Override // com.facebook.react.AbstractC2041a
    public U5.a getReactModuleInfoProvider() throws InvocationTargetException {
        Constructor declaredConstructor;
        if (!E5.a.a()) {
            return g();
        }
        try {
            Class clsB = E5.a.b("com.facebook.react.CoreModulesPackage$$ReactModuleInfoProvider");
            Object objNewInstance = null;
            if (clsB != null && (declaredConstructor = clsB.getDeclaredConstructor(null)) != null) {
                objNewInstance = declaredConstructor.newInstance(null);
            }
            p026bb.n.e(objNewInstance, "null cannot be cast to non-null type com.facebook.react.module.model.ReactModuleInfoProvider");
            return (U5.a) objNewInstance;
        } catch (ClassNotFoundException unused) {
            return g();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("No ReactModuleInfoProvider for CoreModulesPackage$$ReactModuleInfoProvider", e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("No ReactModuleInfoProvider for CoreModulesPackage$$ReactModuleInfoProvider", e11);
        }
    }
}
