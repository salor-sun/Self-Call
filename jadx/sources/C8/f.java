package C8;

import com.facebook.react.uimanager.K;
import com.facebook.react.uimanager.U;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements U {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b f2560q;

    public f(b bVar) {
        n.g(bVar, "dimmingView");
        this.f2560q = bVar;
    }

    @Override // com.facebook.react.uimanager.U
    public K getPointerEvents() {
        return this.f2560q.getBlockGestures$react_native_screens_release() ? K.AUTO : K.NONE;
    }
}
