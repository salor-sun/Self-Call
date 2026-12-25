package C8;

import com.facebook.react.uimanager.K;
import com.facebook.react.uimanager.U;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements U {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private f f2561q;

    public g(f fVar) {
        this.f2561q = fVar;
    }

    public final void a(f fVar) {
        this.f2561q = fVar;
    }

    @Override // com.facebook.react.uimanager.U
    public K getPointerEvents() {
        K pointerEvents;
        f fVar = this.f2561q;
        return (fVar == null || (pointerEvents = fVar.getPointerEvents()) == null) ? K.NONE : pointerEvents;
    }
}
