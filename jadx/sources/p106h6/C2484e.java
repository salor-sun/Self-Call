package p106h6;

import M5.e;
import Z5.a;
import com.facebook.react.AbstractC2041a;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.devsupport.LogBoxModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ExceptionsManagerModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.debug.SourceCodeModule;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.modules.systeminfo.AndroidInfoModule;
import java.util.HashMap;
import java.util.Map;
import p026bb.n;

/* JADX INFO: renamed from: h6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2484e extends AbstractC2041a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f37252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f37253b;

    public C2484e(e eVar, a aVar) {
        n.g(eVar, "devSupportManager");
        n.g(aVar, "hardwareBackBtnHandler");
        this.f37252a = eVar;
        this.f37253b = aVar;
    }

    private final U5.a f() {
        Class[] clsArr = {AndroidInfoModule.class, DeviceInfoModule.class, SourceCodeModule.class, DevMenuModule.class, DevSettingsModule.class, DeviceEventManagerModule.class, LogBoxModule.class, ExceptionsManagerModule.class};
        final HashMap map = new HashMap();
        for (int i10 = 0; i10 < 8; i10++) {
            Class cls = clsArr[i10];
            T5.a aVar = (T5.a) cls.getAnnotation(T5.a.class);
            if (aVar != null) {
                String strName = aVar.name();
                String strName2 = aVar.name();
                String name = cls.getName();
                n.f(name, "getName(...)");
                map.put(strName, new ReactModuleInfo(strName2, name, aVar.canOverrideExistingModule(), aVar.needsEagerInit(), aVar.isCxxModule(), ReactModuleInfo.f29618g.a(cls)));
            }
        }
        return new U5.a() { // from class: h6.d
            @Override // U5.a
            public final Map a() {
                return C2484e.g(map);
            }
        };
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.AbstractC2041a
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        n.g(str, "name");
        n.g(reactApplicationContext, "reactContext");
        switch (str.hashCode()) {
            case -2013505529:
                if (str.equals("LogBox")) {
                    return new LogBoxModule(reactApplicationContext, this.f37252a);
                }
                return null;
            case -1633589448:
                if (str.equals("DevSettings")) {
                    return new DevSettingsModule(reactApplicationContext, this.f37252a);
                }
                return null;
            case -1520650172:
                if (str.equals("DeviceInfo")) {
                    return new DeviceInfoModule(reactApplicationContext);
                }
                return null;
            case -1071344908:
                if (str.equals("DevMenu")) {
                    return new DevMenuModule(reactApplicationContext, this.f37252a);
                }
                return null;
            case -1037217463:
                if (str.equals("DeviceEventManager")) {
                    return new DeviceEventManagerModule(reactApplicationContext, this.f37253b);
                }
                return null;
            case -790603268:
                if (str.equals("PlatformConstants")) {
                    return new AndroidInfoModule(reactApplicationContext);
                }
                return null;
            case 512434409:
                if (str.equals("ExceptionsManager")) {
                    return new ExceptionsManagerModule(this.f37252a);
                }
                return null;
            case 881516744:
                if (str.equals("SourceCode")) {
                    return new SourceCodeModule(reactApplicationContext);
                }
                return null;
            default:
                return null;
        }
    }

    @Override // com.facebook.react.AbstractC2041a
    public U5.a getReactModuleInfoProvider() throws Exception {
        if (!E5.a.a()) {
            return f();
        }
        try {
            Class clsB = E5.a.b(C2484e.class.getName() + "$$ReactModuleInfoProvider");
            Object objNewInstance = clsB != null ? clsB.newInstance() : null;
            U5.a aVar = objNewInstance instanceof U5.a ? (U5.a) objNewInstance : null;
            return aVar == null ? f() : aVar;
        } catch (Exception e10) {
            if (e10 instanceof ClassNotFoundException) {
                return f();
            }
            if (!(e10 instanceof InstantiationException) && !(e10 instanceof IllegalAccessException)) {
                throw e10;
            }
            throw new RuntimeException("No ReactModuleInfoProvider for " + C2484e.class.getName() + "$$ReactModuleInfoProvider", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map g(Map map) {
        return map;
    }
}
