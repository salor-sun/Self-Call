package D5;

import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
public final class z extends AbstractC0745b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f3602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JavaOnlyMap f3603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f3604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f3605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f3606j;

    public z(ReadableMap readableMap, t tVar) {
        p026bb.n.g(readableMap, "config");
        p026bb.n.g(tVar, "nativeAnimatedNodesManager");
        this.f3602f = tVar;
        this.f3603g = JavaOnlyMap.INSTANCE.deepClone(readableMap.getMap("animationConfig"));
        this.f3604h = readableMap.getInt("animationId");
        this.f3605i = readableMap.getInt("toValue");
        this.f3606j = readableMap.getInt("value");
    }

    @Override // D5.AbstractC0745b
    public String e() {
        return "TrackingAnimatedNode[" + this.f3491d + "]: animationID: " + this.f3604h + " toValueNode: " + this.f3605i + " valueNode: " + this.f3606j + " animationConfig: " + this.f3603g;
    }

    @Override // D5.AbstractC0745b
    public void h() {
        AbstractC0745b abstractC0745bK = this.f3602f.k(this.f3605i);
        B b10 = abstractC0745bK instanceof B ? (B) abstractC0745bK : null;
        if (b10 != null) {
            this.f3603g.putDouble("toValue", b10.l());
        } else {
            this.f3603g.putNull("toValue");
        }
        this.f3602f.x(this.f3604h, this.f3606j, this.f3603g, null);
    }
}
