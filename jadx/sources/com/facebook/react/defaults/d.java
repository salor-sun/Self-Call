package com.facebook.react.defaults;

import android.app.Application;
import com.facebook.react.O;
import com.facebook.react.V;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManagerProviderImpl;
import com.facebook.react.uimanager.K0;
import com.facebook.react.uimanager.L0;
import com.facebook.react.uimanager.ViewManager;
import java.util.Collection;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends O {

    public static final class a implements L0 {
        a() {
        }

        @Override // com.facebook.react.uimanager.L0
        public Collection a() {
            return d.this.c().J();
        }

        @Override // com.facebook.react.uimanager.L0
        public ViewManager b(String str) {
            n.g(str, "viewManagerName");
            return d.this.c().A(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected d(Application application) {
        super(application);
        n.g(application, "application");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UIManager i(d dVar, ReactApplicationContext reactApplicationContext) {
        K0 k10;
        n.g(reactApplicationContext, "reactApplicationContext");
        ComponentFactory componentFactory = new ComponentFactory();
        DefaultComponentsRegistry.register(componentFactory);
        if (dVar.b()) {
            k10 = new K0(dVar.new a());
        } else {
            List listI = dVar.c().I(reactApplicationContext);
            n.f(listI, "getOrCreateViewManagers(...)");
            k10 = new K0(listI);
        }
        return new FabricUIManagerProviderImpl(componentFactory, k10).createUIManager(reactApplicationContext);
    }

    @Override // com.facebook.react.O
    protected V.a getReactPackageTurboModuleManagerDelegateBuilder() {
        if (j()) {
            return new DefaultTurboModuleManagerDelegate.a();
        }
        return null;
    }

    @Override // com.facebook.react.O
    protected UIManagerProvider getUIManagerProvider() {
        if (j()) {
            return new UIManagerProvider() { // from class: com.facebook.react.defaults.c
                @Override // com.facebook.react.bridge.UIManagerProvider
                public final UIManager createUIManager(ReactApplicationContext reactApplicationContext) {
                    return d.i(this.f29338a, reactApplicationContext);
                }
            };
        }
        return null;
    }

    protected boolean j() {
        return false;
    }
}
