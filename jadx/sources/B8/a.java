package B8;

import A8.C0625b;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f2070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f2071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f2072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f2073h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(C0625b c0625b) {
        super(c0625b);
        n.g(c0625b, "handler");
        this.f2070e = c0625b.L();
        this.f2071f = c0625b.M();
        this.f2072g = c0625b.J();
        this.f2073h = c0625b.K();
    }

    @Override // B8.b
    public void a(WritableMap writableMap) {
        n.g(writableMap, "eventData");
        super.a(writableMap);
        writableMap.putDouble("x", J.g(this.f2070e));
        writableMap.putDouble("y", J.g(this.f2071f));
        writableMap.putDouble("absoluteX", J.g(this.f2072g));
        writableMap.putDouble("absoluteY", J.g(this.f2073h));
    }
}
