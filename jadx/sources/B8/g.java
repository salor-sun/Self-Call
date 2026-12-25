package B8;

import A8.t;
import A8.z;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f2089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f2090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f2091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f2092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f2093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f2094j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f2095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f2096l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z f2097m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(t tVar) {
        super(tVar);
        n.g(tVar, "handler");
        this.f2089e = tVar.L();
        this.f2090f = tVar.M();
        this.f2091g = tVar.J();
        this.f2092h = tVar.K();
        this.f2093i = tVar.n1();
        this.f2094j = tVar.o1();
        this.f2095k = tVar.p1();
        this.f2096l = tVar.q1();
        this.f2097m = tVar.m1();
    }

    @Override // B8.b
    public void a(WritableMap writableMap) {
        n.g(writableMap, "eventData");
        super.a(writableMap);
        writableMap.putDouble("x", J.g(this.f2089e));
        writableMap.putDouble("y", J.g(this.f2090f));
        writableMap.putDouble("absoluteX", J.g(this.f2091g));
        writableMap.putDouble("absoluteY", J.g(this.f2092h));
        writableMap.putDouble("translationX", J.g(this.f2093i));
        writableMap.putDouble("translationY", J.g(this.f2094j));
        writableMap.putDouble("velocityX", J.g(this.f2095k));
        writableMap.putDouble("velocityY", J.g(this.f2096l));
        if (this.f2097m.a() == -1.0d) {
            return;
        }
        writableMap.putMap("stylusData", this.f2097m.b());
    }
}
