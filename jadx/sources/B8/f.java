package B8;

import A8.q;
import com.facebook.react.bridge.WritableMap;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2088e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(q qVar) {
        super(qVar);
        n.g(qVar, "handler");
        this.f2088e = qVar.f0();
    }

    @Override // B8.b
    public void a(WritableMap writableMap) {
        n.g(writableMap, "eventData");
        super.a(writableMap);
        writableMap.putBoolean("pointerInside", this.f2088e);
    }
}
