package com.facebook.react.views.modal;

import Ma.v;
import Na.O;
import android.content.DialogInterface;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.InterfaceC2111l0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.Z;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import p026bb.n;
import p302v6.C3052k;
import p302v6.l;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = ReactModalHostManager.REACT_CLASS)
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001>B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001b\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001d\u0010\u0017J\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001f\u0010\u0017J!\u0010!\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b!\u0010\u0013J\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0014H\u0017¢\u0006\u0004\b\"\u0010\u0017J!\u0010$\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010 \u001a\u00020&H\u0017¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0014H\u0017¢\u0006\u0004\b)\u0010\u0017J!\u0010*\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b*\u0010\u0013J\u001f\u0010+\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b+\u0010,J\u001b\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020.0-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b1\u0010\u0010J)\u00106\u001a\u0004\u0018\u00010.2\u0006\u0010\r\u001a\u00020\u00022\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\u000208H\u0014¢\u0006\u0004\b9\u0010:R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/facebook/react/views/modal/ReactModalHostManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/modal/ReactModalHostView;", "Lv6/l;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/m0;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/facebook/react/views/modal/ReactModalHostView;", "view", "LMa/D;", "onDropViewInstance", "(Lcom/facebook/react/views/modal/ReactModalHostView;)V", "animationType", "setAnimationType", "(Lcom/facebook/react/views/modal/ReactModalHostView;Ljava/lang/String;)V", "", "transparent", "setTransparent", "(Lcom/facebook/react/views/modal/ReactModalHostView;Z)V", "statusBarTranslucent", "setStatusBarTranslucent", "navigationBarTranslucent", "setNavigationBarTranslucent", "hardwareAccelerated", "setHardwareAccelerated", "visible", "setVisible", "value", "setPresentationStyle", "setAnimated", "Lcom/facebook/react/bridge/ReadableArray;", "setSupportedOrientations", "(Lcom/facebook/react/views/modal/ReactModalHostView;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setIdentifier", "(Lcom/facebook/react/views/modal/ReactModalHostView;I)V", "setAllowSwipeDismissal", "setTestId", "addEventEmitters", "(Lcom/facebook/react/uimanager/m0;Lcom/facebook/react/views/modal/ReactModalHostView;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "Lcom/facebook/react/uimanager/Z;", "props", "Lcom/facebook/react/uimanager/l0;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/modal/ReactModalHostView;Lcom/facebook/react/uimanager/Z;Lcom/facebook/react/uimanager/l0;)Ljava/lang/Object;", "Lcom/facebook/react/uimanager/C0;", "getDelegate", "()Lcom/facebook/react/uimanager/C0;", "delegate", "Lcom/facebook/react/uimanager/C0;", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class ReactModalHostManager extends ViewGroupManager<ReactModalHostView> implements l {
    public static final String REACT_CLASS = "RCTModalHostView";
    private final C0 delegate;

    public ReactModalHostManager() {
        super(null, 1, null);
        this.delegate = new C3052k(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$0(EventDispatcher eventDispatcher, C2113m0 c2113m0, ReactModalHostView reactModalHostView, DialogInterface dialogInterface) {
        eventDispatcher.d(new d(C2121q0.e(c2113m0), reactModalHostView.getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$1(EventDispatcher eventDispatcher, C2113m0 c2113m0, ReactModalHostView reactModalHostView, DialogInterface dialogInterface) {
        eventDispatcher.d(new e(C2121q0.e(c2113m0), reactModalHostView.getId()));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected C0 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topRequestClose", O.f(v.a("registrationName", "onRequestClose")));
        exportedCustomDirectEventTypeConstants.put("topShow", O.f(v.a("registrationName", "onShow")));
        exportedCustomDirectEventTypeConstants.put("topDismiss", O.f(v.a("registrationName", "onDismiss")));
        exportedCustomDirectEventTypeConstants.put("topOrientationChange", O.f(v.a("registrationName", "onOrientationChange")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC2123s
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // p302v6.l
    @p162l6.a(name = "allowSwipeDismissal")
    public void setAllowSwipeDismissal(ReactModalHostView view, boolean value) {
        n.g(view, "view");
    }

    @Override // p302v6.l
    @p162l6.a(name = "animated")
    public void setAnimated(ReactModalHostView view, boolean value) {
        n.g(view, "view");
    }

    @Override // p302v6.l
    @p162l6.a(name = "identifier")
    public void setIdentifier(ReactModalHostView view, int value) {
        n.g(view, "view");
    }

    @Override // p302v6.l
    @p162l6.a(name = "presentationStyle")
    public void setPresentationStyle(ReactModalHostView view, String value) {
        n.g(view, "view");
    }

    @Override // p302v6.l
    @p162l6.a(name = "supportedOrientations")
    public void setSupportedOrientations(ReactModalHostView view, ReadableArray value) {
        n.g(view, "view");
    }

    @Override // p302v6.l
    @p162l6.a(name = "visible")
    public void setVisible(ReactModalHostView view, boolean visible) {
        n.g(view, "view");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final C2113m0 reactContext, final ReactModalHostView view) {
        n.g(reactContext, "reactContext");
        n.g(view, "view");
        final EventDispatcher eventDispatcherC = C2121q0.c(reactContext, view.getId());
        if (eventDispatcherC != null) {
            view.setOnRequestCloseListener(new ReactModalHostView.c() { // from class: com.facebook.react.views.modal.a
                @Override // com.facebook.react.views.modal.ReactModalHostView.c
                public final void a(DialogInterface dialogInterface) {
                    ReactModalHostManager.addEventEmitters$lambda$0(eventDispatcherC, reactContext, view, dialogInterface);
                }
            });
            view.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.facebook.react.views.modal.b
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    ReactModalHostManager.addEventEmitters$lambda$1(eventDispatcherC, reactContext, view, dialogInterface);
                }
            });
            view.setEventDispatcher(eventDispatcherC);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public ReactModalHostView createViewInstance(C2113m0 reactContext) {
        n.g(reactContext, "reactContext");
        return new ReactModalHostView(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ReactModalHostView view) {
        n.g(view, "view");
        super.onAfterUpdateTransaction(view);
        view.g();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(ReactModalHostView view) {
        n.g(view, "view");
        super.onDropViewInstance(view);
        view.f();
    }

    @Override // p302v6.l
    @p162l6.a(name = "animationType")
    public void setAnimationType(ReactModalHostView view, String animationType) {
        n.g(view, "view");
        if (animationType != null) {
            view.setAnimationType(animationType);
        }
    }

    @Override // p302v6.l
    @p162l6.a(name = "hardwareAccelerated")
    public void setHardwareAccelerated(ReactModalHostView view, boolean hardwareAccelerated) {
        n.g(view, "view");
        view.setHardwareAccelerated(hardwareAccelerated);
    }

    @Override // p302v6.l
    @p162l6.a(name = "navigationBarTranslucent")
    public void setNavigationBarTranslucent(ReactModalHostView view, boolean navigationBarTranslucent) {
        n.g(view, "view");
        view.setNavigationBarTranslucent(navigationBarTranslucent);
    }

    @Override // p302v6.l
    @p162l6.a(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(ReactModalHostView view, boolean statusBarTranslucent) {
        n.g(view, "view");
        view.setStatusBarTranslucent(statusBarTranslucent);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTestId(ReactModalHostView view, String value) {
        n.g(view, "view");
        super.setTestId(view, value);
        view.setDialogRootViewGroupTestId(value);
    }

    @Override // p302v6.l
    @p162l6.a(name = "transparent")
    public void setTransparent(ReactModalHostView view, boolean transparent) {
        n.g(view, "view");
        view.setTransparent(transparent);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ReactModalHostView view, Z props, InterfaceC2111l0 stateWrapper) {
        n.g(view, "view");
        n.g(props, "props");
        n.g(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        return null;
    }
}
