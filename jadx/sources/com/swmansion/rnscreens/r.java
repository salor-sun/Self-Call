package com.swmansion.rnscreens;

import Na.AbstractC1199u;
import com.facebook.react.AbstractC2041a;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.swmansion.rnscreens.gamma.tabs.TabScreenViewManager;
import com.swmansion.rnscreens.gamma.tabs.TabsHostViewManager;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC2041a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f33715b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScreenDummyLayoutHelper f33716a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map f() {
        HashMap map = new HashMap();
        map.put("RNSModule", new ReactModuleInfo("RNSModule", "RNSModule", false, false, true, false, true));
        return map;
    }

    @Override // com.facebook.react.AbstractC2041a, com.facebook.react.P
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactContext");
        this.f33716a = new ScreenDummyLayoutHelper(reactApplicationContext);
        C2313j.f33647q.f(reactApplicationContext);
        return AbstractC1199u.o(new ScreenContainerViewManager(), new ScreenViewManager(), new ModalScreenViewManager(), new ScreenStackViewManager(), new ScreenStackHeaderConfigViewManager(), new ScreenStackHeaderSubviewManager(), new SearchBarManager(), new ScreenFooterManager(), new ScreenContentWrapperManager(), new TabsHostViewManager(), new TabScreenViewManager());
    }

    @Override // com.facebook.react.AbstractC2041a
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(str, "s");
        p026bb.n.g(reactApplicationContext, "reactApplicationContext");
        if (p026bb.n.c(str, "RNSModule")) {
            return new ScreensModule(reactApplicationContext);
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC2041a
    public U5.a getReactModuleInfoProvider() {
        return new U5.a() { // from class: com.swmansion.rnscreens.q
            @Override // U5.a
            public final Map a() {
                return r.f();
            }
        };
    }
}
