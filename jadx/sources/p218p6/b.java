package p218p6;

import com.facebook.react.uimanager.events.EventDispatcher;
import p026bb.n;
import p146k4.a;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements EventDispatcher {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f41071q = new b();

    private b() {
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void a(i iVar) {
        n.g(iVar, "listener");
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void c(i iVar) {
        n.g(iVar, "listener");
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void d(d dVar) {
        n.g(dVar, "event");
        a.b("BlackHoleEventDispatcher", "Trying to emit event to JS, but the React instance isn't ready. Event: " + dVar.b());
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void b() {
    }
}
