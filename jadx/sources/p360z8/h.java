package p360z8;

import com.facebook.react.bridge.ReactContext;
import com.swmansion.reanimated.NodesManager;
import com.swmansion.reanimated.ReanimatedModule;
import p026bb.n;
import p218p6.d;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ReanimatedModule f46083a;

    public final void a(d dVar, ReactContext reactContext) {
        NodesManager nodesManager;
        n.g(dVar, "event");
        n.g(reactContext, "reactApplicationContext");
        if (this.f46083a == null) {
            this.f46083a = (ReanimatedModule) reactContext.getNativeModule(ReanimatedModule.class);
        }
        ReanimatedModule reanimatedModule = this.f46083a;
        if (reanimatedModule == null || (nodesManager = reanimatedModule.getNodesManager()) == null) {
            return;
        }
        nodesManager.onEventDispatch(dVar);
    }
}
