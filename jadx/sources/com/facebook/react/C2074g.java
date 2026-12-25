package com.facebook.react;

import Na.AbstractC1199u;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.views.debuggingoverlay.DebuggingOverlayManager;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Lazy;

/* JADX INFO: renamed from: com.facebook.react.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2074g extends AbstractC2041a implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lazy f29573a = Ma.j.a(Ma.m.NONE, new p012ab.a() { // from class: com.facebook.react.d
        @Override // p012ab.a
        public final Object invoke() {
            return C2074g.j();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map h() {
        return Na.O.i();
    }

    private final Map i() {
        return (Map) this.f29573a.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map j() {
        return Na.O.f(Ma.v.a(DebuggingOverlayManager.REACT_CLASS, ModuleSpec.INSTANCE.viewManagerSpec(new Provider() { // from class: com.facebook.react.f
            @Override // javax.inject.Provider
            public final Object get() {
                return C2074g.k();
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule k() {
        return new DebuggingOverlayManager();
    }

    @Override // com.facebook.react.b0
    public Collection a(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactContext");
        return i().keySet();
    }

    @Override // com.facebook.react.b0
    public ViewManager c(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        p026bb.n.g(reactApplicationContext, "reactContext");
        p026bb.n.g(str, "viewManagerName");
        ModuleSpec moduleSpec = (ModuleSpec) i().getOrDefault(str, null);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC2041a
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(str, "name");
        p026bb.n.g(reactApplicationContext, "reactContext");
        return null;
    }

    @Override // com.facebook.react.AbstractC2041a
    public U5.a getReactModuleInfoProvider() {
        return new U5.a() { // from class: com.facebook.react.e
            @Override // U5.a
            public final Map a() {
                return C2074g.h();
            }
        };
    }

    @Override // com.facebook.react.AbstractC2041a
    public List getViewManagers(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactContext");
        return AbstractC1199u.U0(i().values());
    }
}
