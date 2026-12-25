package B8;

import A8.B;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f2106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f2107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f2108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f2109h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(B b10) {
        super(b10);
        n.g(b10, "handler");
        this.f2106e = b10.L();
        this.f2107f = b10.M();
        this.f2108g = b10.J();
        this.f2109h = b10.K();
    }

    @Override // B8.b
    public void a(WritableMap writableMap) {
        n.g(writableMap, "eventData");
        super.a(writableMap);
        writableMap.putDouble("x", J.g(this.f2106e));
        writableMap.putDouble("y", J.g(this.f2107f));
        writableMap.putDouble("absoluteX", J.g(this.f2108g));
        writableMap.putDouble("absoluteY", J.g(this.f2109h));
    }
}
