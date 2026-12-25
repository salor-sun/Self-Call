package com.swmansion.reanimated;

import com.facebook.react.InterfaceC2144w;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: loaded from: classes2.dex */
public class DevMenuUtils {
    public static void addDevMenuOption(ReactApplicationContext reactApplicationContext, M5.d dVar) {
        if (reactApplicationContext.getApplicationContext() instanceof InterfaceC2144w) {
            M5.e eVarG = reactApplicationContext.isBridgeless() ? ((InterfaceC2144w) reactApplicationContext.getApplicationContext()).b().g() : ((InterfaceC2144w) reactApplicationContext.getApplicationContext()).getReactNativeHost().c().E();
            if (eVarG == null) {
                throw new RuntimeException("[Reanimated] DevSupportManager is not available");
            }
            eVarG.E("Toggle slow animations (Reanimated)", dVar);
        }
    }
}
