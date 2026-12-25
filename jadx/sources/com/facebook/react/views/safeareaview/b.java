package com.facebook.react.views.safeareaview;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.D0;
import androidx.core.view.H;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.InterfaceC2111l0;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.UIManagerModule;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends ViewGroup {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2113m0 f30463q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private InterfaceC2111l0 f30464r;

    public static final class a extends GuardedRunnable {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ X0.b f30466r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(X0.b bVar, C2113m0 c2113m0) {
            super(c2113m0);
            this.f30466r = bVar;
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            UIManagerModule uIManagerModule = (UIManagerModule) b.this.getReactContext().b().getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                int id = b.this.getId();
                X0.b bVar = this.f30466r;
                uIManagerModule.updateInsetsPadding(id, bVar.f18410b, bVar.f18409a, bVar.f18412d, bVar.f18411c);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(C2113m0 c2113m0) {
        super(c2113m0);
        n.g(c2113m0, "reactContext");
        this.f30463q = c2113m0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D0 b(b bVar, View view, D0 d10) {
        n.g(view, "<unused var>");
        n.g(d10, "windowInsets");
        X0.b bVarF = d10.f(D0.n.h() | D0.n.b());
        n.f(bVarF, "getInsets(...)");
        bVar.c(bVarF);
        return D0.f23353b;
    }

    private final void c(X0.b bVar) {
        InterfaceC2111l0 interfaceC2111l0 = this.f30464r;
        if (interfaceC2111l0 == null) {
            if (I5.a.f7557f) {
                return;
            }
            C2113m0 c2113m0 = this.f30463q;
            c2113m0.runOnNativeModulesQueueThread(new a(bVar, c2113m0));
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        J j10 = J.f29976a;
        writableNativeMap.putDouble("left", j10.e(bVar.f18409a));
        writableNativeMap.putDouble("top", j10.e(bVar.f18410b));
        writableNativeMap.putDouble("bottom", j10.e(bVar.f18412d));
        writableNativeMap.putDouble("right", j10.e(bVar.f18411c));
        interfaceC2111l0.updateState(writableNativeMap);
    }

    public final C2113m0 getReactContext() {
        return this.f30463q;
    }

    public final InterfaceC2111l0 getStateWrapper$ReactAndroid_release() {
        return this.f30464r;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC1735a0.A0(this, new H() { // from class: com.facebook.react.views.safeareaview.a
            @Override // androidx.core.view.H
            public final D0 a(View view, D0 d10) {
                return b.b(this.f30462q, view, d10);
            }
        });
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    public final void setStateWrapper$ReactAndroid_release(InterfaceC2111l0 interfaceC2111l0) {
        this.f30464r = interfaceC2111l0;
    }
}
