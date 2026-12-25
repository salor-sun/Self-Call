package D8;

import Ma.D;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.C2321s;
import com.swmansion.rnscreens.C2328z;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2321s f3705a;

    public i(C2321s c2321s) {
        p026bb.n.g(c2321s, "screen");
        this.f3705a = c2321s;
    }

    public final D a() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.d(new f(g(), this.f3705a.getId()));
        return D.f10906a;
    }

    public final D b() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.d(new g(g(), this.f3705a.getId()));
        return D.f10906a;
    }

    public final D c() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.d(new k(g(), this.f3705a.getId()));
        return D.f10906a;
    }

    public final D d() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.d(new l(g(), this.f3705a.getId()));
        return D.f10906a;
    }

    public final void e(float f10, boolean z10, boolean z11) {
        float fL = p111hb.g.l(f10, 0.0f, 1.0f);
        short sA = C2328z.INSTANCE.a(fL);
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF != null) {
            eventDispatcherF.d(new j(g(), this.f3705a.getId(), fL, z10, z11, sA));
        }
    }

    public final EventDispatcher f() {
        return this.f3705a.getReactEventDispatcher();
    }

    public final int g() {
        return C2121q0.f(this.f3705a);
    }
}
