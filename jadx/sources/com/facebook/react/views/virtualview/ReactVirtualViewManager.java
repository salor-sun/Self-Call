package com.facebook.react.views.virtualview;

import android.view.View;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import p026bb.n;
import p302v6.J;
import p302v6.K;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = ReactVirtualViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001%B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR0\u0010\"\u001a\u001e\u0012\f\u0012\n !*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n !*\u0004\u0018\u00010\u00000\u00000 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/virtualview/c;", "Lv6/K;", "<init>", "()V", "Lcom/facebook/react/uimanager/C0;", "getDelegate", "()Lcom/facebook/react/uimanager/C0;", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/m0;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/facebook/react/views/virtualview/c;", "view", "", "value", "LMa/D;", "setInitialHidden", "(Lcom/facebook/react/views/virtualview/c;Z)V", "", "setRenderState", "(Lcom/facebook/react/views/virtualview/c;I)V", "nativeId", "setNativeId", "(Lcom/facebook/react/views/virtualview/c;Ljava/lang/String;)V", "addEventEmitters", "(Lcom/facebook/react/uimanager/m0;Lcom/facebook/react/views/virtualview/c;)V", "prepareToRecycleView", "(Lcom/facebook/react/uimanager/m0;Lcom/facebook/react/views/virtualview/c;)Lcom/facebook/react/views/virtualview/c;", "Lv6/J;", "kotlin.jvm.PlatformType", "_delegate", "Lv6/J;", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class ReactVirtualViewManager extends ViewGroupManager<c> implements K {
    public static final String REACT_CLASS = "VirtualView";
    private final J _delegate;

    public ReactVirtualViewManager() {
        super(null, 1, null);
        this._delegate = new J(this);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected C0 getDelegate() {
        return this._delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC2123s
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(C2113m0 reactContext, c view) {
        n.g(reactContext, "reactContext");
        n.g(view, "view");
        EventDispatcher eventDispatcherC = C2121q0.c(reactContext, view.getId());
        if (eventDispatcherC == null) {
            return;
        }
        view.setModeChangeEmitter$ReactAndroid_release(new e(view.getId(), C2121q0.e(reactContext), eventDispatcherC));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public c createViewInstance(C2113m0 reactContext) {
        n.g(reactContext, "reactContext");
        return new c(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public c prepareToRecycleView(C2113m0 reactContext, c view) {
        n.g(reactContext, "reactContext");
        n.g(view, "view");
        view.x();
        return (c) super.prepareToRecycleView(reactContext, view);
    }

    @Override // p302v6.K
    @p162l6.a(name = "initialHidden")
    public void setInitialHidden(c view, boolean value) {
        n.g(view, "view");
        if (view.getMode$ReactAndroid_release() == null) {
            view.setMode$ReactAndroid_release(value ? f.Hidden : f.Visible);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setNativeId(c view, String nativeId) {
        n.g(view, "view");
        super.setNativeId(view, nativeId);
        if (view.getDebugLogEnabled$ReactAndroid_release()) {
            if (d.f30978a) {
                String strValueOf = String.valueOf(view.getId());
                p146k4.a.b("ReactVirtualView:setNativeId", ((Object) strValueOf) + " [" + view.getId() + "][" + view.getNativeId$ReactAndroid_release() + "]");
                return;
            }
            String strValueOf2 = String.valueOf(view.getId());
            p146k4.a.I("ReactVirtualView:setNativeId", ((Object) strValueOf2) + " [" + view.getId() + "][" + view.getNativeId$ReactAndroid_release() + "]");
        }
    }

    @Override // p302v6.K
    @p162l6.a(name = "renderState")
    public void setRenderState(c view, int value) {
        i iVar;
        n.g(view, "view");
        if (Q5.b.r()) {
            if (value != 1) {
                iVar = value != 2 ? i.Unknown : i.None;
            } else {
                iVar = i.Rendered;
            }
            view.setRenderState$ReactAndroid_release(iVar);
        }
    }
}
