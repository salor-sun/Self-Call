package B8;

import A8.u;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f2098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f2099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f2100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final double f2101h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(u uVar) {
        super(uVar);
        n.g(uVar, "handler");
        this.f2098e = uVar.b1();
        this.f2099f = uVar.Z0();
        this.f2100g = uVar.a1();
        this.f2101h = uVar.c1();
    }

    @Override // B8.b
    public void a(WritableMap writableMap) {
        n.g(writableMap, "eventData");
        super.a(writableMap);
        writableMap.putDouble("scale", this.f2098e);
        writableMap.putDouble("focalX", J.g(this.f2099f));
        writableMap.putDouble("focalY", J.g(this.f2100g));
        writableMap.putDouble("velocity", this.f2101h);
    }
}
