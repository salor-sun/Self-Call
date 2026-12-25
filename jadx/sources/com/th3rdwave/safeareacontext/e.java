package com.th3rdwave.safeareacontext;

import Na.AbstractC1199u;
import com.facebook.react.AbstractC2041a;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractC2041a {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Map f(Map map) {
        return map;
    }

    @Override // com.facebook.react.AbstractC2041a, com.facebook.react.P
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactContext");
        return AbstractC1199u.o(new SafeAreaProviderManager(), new SafeAreaViewManager());
    }

    @Override // com.facebook.react.AbstractC2041a
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(str, "name");
        p026bb.n.g(reactApplicationContext, "reactContext");
        if (p026bb.n.c(str, "RNCSafeAreaContext")) {
            return new SafeAreaContextModule(reactApplicationContext);
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC2041a
    public U5.a getReactModuleInfoProvider() {
        final HashMap map = new HashMap();
        Class cls = new Class[]{SafeAreaContextModule.class}[0];
        T5.a aVar = (T5.a) cls.getAnnotation(T5.a.class);
        if (aVar != null) {
            String strName = aVar.name();
            String strName2 = aVar.name();
            String name = cls.getName();
            p026bb.n.f(name, "getName(...)");
            map.put(strName, new ReactModuleInfo(strName2, name, true, aVar.needsEagerInit(), aVar.isCxxModule(), true));
        }
        return new U5.a() { // from class: com.th3rdwave.safeareacontext.d
            @Override // U5.a
            public final Map a() {
                return e.f(map);
            }
        };
    }
}
