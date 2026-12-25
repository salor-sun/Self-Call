package com.facebook.react.uimanager;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.EditText;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: renamed from: com.facebook.react.uimanager.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2121q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2121q0 f30219a = new C2121q0();

    private C2121q0() {
    }

    public static final float[] a(Context context) {
        EditText editText = new EditText(context);
        return new float[]{J.g(AbstractC1735a0.E(editText)), J.g(AbstractC1735a0.D(editText)), J.g(editText.getPaddingTop()), J.g(editText.getPaddingBottom())};
    }

    public static final EventDispatcher b(ReactContext reactContext, int i10) {
        p026bb.n.g(reactContext, "context");
        if (reactContext.isBridgeless()) {
            boolean z10 = reactContext instanceof C2113m0;
            Object objB = reactContext;
            if (z10) {
                objB = ((C2113m0) reactContext).b();
            }
            p026bb.n.e(objB, "null cannot be cast to non-null type com.facebook.react.uimanager.events.EventDispatcherProvider");
            return ((p218p6.j) objB).getEventDispatcher();
        }
        UIManager uIManagerH = h(reactContext, i10, false);
        if (uIManagerH == null) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Unable to find UIManager for UIManagerType " + i10));
            return null;
        }
        EventDispatcher eventDispatcher = uIManagerH.getEventDispatcher();
        if (eventDispatcher == null) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException("Cannot get EventDispatcher for UIManagerType " + i10));
        }
        return eventDispatcher;
    }

    public static final EventDispatcher c(ReactContext reactContext, int i10) {
        p026bb.n.g(reactContext, "context");
        EventDispatcher eventDispatcherB = b(reactContext, p176m6.a.a(i10));
        if (eventDispatcherB == null) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException("Cannot get EventDispatcher for reactTag " + i10));
        }
        return eventDispatcherB;
    }

    public static final ReactContext d(View view) {
        p026bb.n.g(view, "view");
        Context context = view.getContext();
        if (!(context instanceof ReactContext) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        return (ReactContext) context;
    }

    public static final int e(Context context) {
        if (context instanceof C2113m0) {
            return ((C2113m0) context).c();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int f(View view) {
        p026bb.n.g(view, "view");
        if (view instanceof V) {
            V v10 = (V) view;
            if (v10.getUIManagerType() == 2) {
                return v10.getRootViewTag();
            }
            return -1;
        }
        int id = view.getId();
        if (p176m6.a.a(id) == 1) {
            return -1;
        }
        Context context = view.getContext();
        if (!(context instanceof C2113m0) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        int iE = e(context);
        if (iE == -1) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException("Fabric View [" + id + "] does not have SurfaceId associated with it"));
        }
        return iE;
    }

    public static final UIManager g(ReactContext reactContext, int i10) {
        p026bb.n.g(reactContext, "context");
        return h(reactContext, i10, true);
    }

    private static final UIManager h(ReactContext reactContext, int i10, boolean z10) {
        if (I5.a.f7557f || reactContext.isBridgeless()) {
            UIManager fabricUIManager = reactContext.getFabricUIManager();
            if (fabricUIManager != null) {
                return fabricUIManager;
            }
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the instance hasn't been initialized yet."));
            return null;
        }
        G5.b.a("UIManagerHelper.getUIManager(context, uiManagerType)", G5.a.ERROR);
        if (!reactContext.hasCatalystInstance()) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain a CatalystInstance."));
            return null;
        }
        if (!reactContext.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain an active CatalystInstance."));
            if (z10) {
                return null;
            }
        }
        CatalystInstance catalystInstance = reactContext.getCatalystInstance();
        p026bb.n.f(catalystInstance, "getCatalystInstance(...)");
        try {
            return i10 == 2 ? reactContext.getFabricUIManager() : (UIManager) catalystInstance.getNativeModule(UIManagerModule.class);
        } catch (IllegalArgumentException unused) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager for UIManagerType: " + i10));
            return (UIManager) catalystInstance.getNativeModule(UIManagerModule.class);
        }
    }

    public static final UIManager i(ReactContext reactContext, int i10) {
        p026bb.n.g(reactContext, "context");
        return g(reactContext, p176m6.a.a(i10));
    }
}
