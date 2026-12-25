package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2129y;
import com.facebook.react.uimanager.InterfaceC2117o0;
import com.facebook.react.uimanager.UIManagerModule;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends C2129y {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ReactContext f33555A;

    public g0(ReactContext reactContext) {
        p026bb.n.g(reactContext, "context");
        this.f33555A = reactContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x1(g0 g0Var, com.facebook.react.uimanager.F f10) {
        if (f10 == null) {
            return;
        }
        View viewResolveView = f10.resolveView(g0Var.N());
        if (viewResolveView instanceof C2323u) {
            ((C2323u) viewResolveView).u();
        }
    }

    @Override // com.facebook.react.uimanager.Y, com.facebook.react.uimanager.X
    public void a0(com.facebook.react.uimanager.G g10) {
        p026bb.n.g(g10, "nativeViewHierarchyOptimizer");
        super.a0(g10);
        UIManagerModule uIManagerModule = (UIManagerModule) this.f33555A.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.addUIBlock(new InterfaceC2117o0() { // from class: com.swmansion.rnscreens.f0
                @Override // com.facebook.react.uimanager.InterfaceC2117o0
                public final void a(com.facebook.react.uimanager.F f10) {
                    g0.x1(this.f33550a, f10);
                }
            });
        }
    }
}
