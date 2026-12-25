package p360z8;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.uimanager.C2121q0;
import p026bb.n;
import p218p6.d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static final void a(ReactContext reactContext, d dVar) {
        n.g(reactContext, "<this>");
        n.g(dVar, "event");
        UIManager uIManagerG = C2121q0.g(reactContext, 2);
        n.e(uIManagerG, "null cannot be cast to non-null type com.facebook.react.fabric.FabricUIManager");
        ((FabricUIManager) uIManagerG).getEventDispatcher().d(dVar);
    }
}
