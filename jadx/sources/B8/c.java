package B8;

import A8.m;
import A8.z;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f2078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f2079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f2080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f2081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final z f2082i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m mVar) {
        super(mVar);
        n.g(mVar, "handler");
        this.f2078e = mVar.L();
        this.f2079f = mVar.M();
        this.f2080g = mVar.J();
        this.f2081h = mVar.K();
        this.f2082i = mVar.X0();
    }

    @Override // B8.b
    public void a(WritableMap writableMap) {
        n.g(writableMap, "eventData");
        super.a(writableMap);
        writableMap.putDouble("x", J.g(this.f2078e));
        writableMap.putDouble("y", J.g(this.f2079f));
        writableMap.putDouble("absoluteX", J.g(this.f2080g));
        writableMap.putDouble("absoluteY", J.g(this.f2081h));
        if (this.f2082i.a() == -1.0d) {
            return;
        }
        writableMap.putMap("stylusData", this.f2082i.b());
    }
}
