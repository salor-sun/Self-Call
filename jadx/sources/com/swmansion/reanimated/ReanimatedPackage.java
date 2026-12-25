package com.swmansion.reanimated;

import com.facebook.react.AbstractC2041a;
import com.facebook.react.I;
import com.facebook.react.InterfaceC2144w;
import com.facebook.react.P;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ReanimatedUIManager;
import com.facebook.react.uimanager.UIManagerModule;
import com.swmansion.worklets.WorkletsModule;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ReanimatedPackage extends AbstractC2041a implements P {
    private UIManagerModule createUIManager(ReactApplicationContext reactApplicationContext) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_START);
        p018b3.a.c("createUIManagerModule");
        try {
            return ReanimatedUIManagerFactory.create(reactApplicationContext, getReactInstanceManager(reactApplicationContext).I(reactApplicationContext), -1);
        } finally {
            p018b3.a.f();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_END);
        }
    }

    public static /* synthetic */ Map e(Map map) {
        return map;
    }

    @Override // com.facebook.react.AbstractC2041a
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        str.getClass();
        switch (str) {
            case "WorkletsModule":
                return new WorkletsModule(reactApplicationContext);
            case "ReanimatedModule":
                return new ReanimatedModule(reactApplicationContext);
            case "UIManager":
                return createUIManager(reactApplicationContext);
            default:
                return null;
        }
    }

    public I getReactInstanceManager(ReactApplicationContext reactApplicationContext) {
        return ((InterfaceC2144w) reactApplicationContext.getApplicationContext()).getReactNativeHost().c();
    }

    @Override // com.facebook.react.AbstractC2041a
    public U5.a getReactModuleInfoProvider() {
        Class[] clsArr = {WorkletsModule.class, ReanimatedModule.class, ReanimatedUIManager.class};
        final HashMap map = new HashMap();
        for (int i10 = 0; i10 < 3; i10++) {
            Class cls = clsArr[i10];
            T5.a aVar = (T5.a) cls.getAnnotation(T5.a.class);
            Objects.requireNonNull(aVar);
            T5.a aVar2 = aVar;
            map.put(aVar2.name(), new ReactModuleInfo(aVar2.name(), cls.getName(), true, aVar2.needsEagerInit(), aVar2.isCxxModule(), true));
        }
        return new U5.a() { // from class: com.swmansion.reanimated.i
            @Override // U5.a
            public final Map a() {
                return ReanimatedPackage.e(map);
            }
        };
    }
}
