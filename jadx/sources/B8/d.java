package B8;

import A8.o;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f2083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f2084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f2085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f2086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f2087i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(o oVar) {
        super(oVar);
        n.g(oVar, "handler");
        this.f2083e = oVar.L();
        this.f2084f = oVar.M();
        this.f2085g = oVar.J();
        this.f2086h = oVar.K();
        this.f2087i = oVar.Y0();
    }

    @Override // B8.b
    public void a(WritableMap writableMap) {
        n.g(writableMap, "eventData");
        super.a(writableMap);
        writableMap.putDouble("x", J.g(this.f2083e));
        writableMap.putDouble("y", J.g(this.f2084f));
        writableMap.putDouble("absoluteX", J.g(this.f2085g));
        writableMap.putDouble("absoluteY", J.g(this.f2086h));
        writableMap.putInt("duration", this.f2087i);
    }
}
