package B8;

import A8.x;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f2102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f2103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f2104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final double f2105h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(x xVar) {
        super(xVar);
        n.g(xVar, "handler");
        this.f2102e = xVar.Y0();
        this.f2103f = xVar.W0();
        this.f2104g = xVar.X0();
        this.f2105h = xVar.Z0();
    }

    @Override // B8.b
    public void a(WritableMap writableMap) {
        n.g(writableMap, "eventData");
        super.a(writableMap);
        writableMap.putDouble("rotation", this.f2102e);
        writableMap.putDouble("anchorX", J.g(this.f2103f));
        writableMap.putDouble("anchorY", J.g(this.f2104g));
        writableMap.putDouble("velocity", this.f2105h);
    }
}
