package D5;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
public final class h extends B {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f3512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f3513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final double f3514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final double f3515l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private double f3516m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ReadableMap readableMap, t tVar) {
        super(null, 1, null);
        p026bb.n.g(readableMap, "config");
        p026bb.n.g(tVar, "nativeAnimatedNodesManager");
        this.f3512i = tVar;
        this.f3513j = readableMap.getInt("input");
        this.f3514k = readableMap.getDouble("min");
        this.f3515l = readableMap.getDouble("max");
        this.f3482f = this.f3516m;
    }

    private final double o() {
        AbstractC0745b abstractC0745bK = this.f3512i.k(this.f3513j);
        if (abstractC0745bK == null || !(abstractC0745bK instanceof B)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.DiffClamp node");
        }
        return ((B) abstractC0745bK).l();
    }

    @Override // D5.B, D5.AbstractC0745b
    public String e() {
        return "DiffClampAnimatedNode[" + this.f3491d + "]: InputNodeTag: " + this.f3513j + " min: " + this.f3514k + " max: " + this.f3515l + " lastValue: " + this.f3516m + " super: " + super.e();
    }

    @Override // D5.AbstractC0745b
    public void h() {
        double dO = o();
        double d10 = dO - this.f3516m;
        this.f3516m = dO;
        this.f3482f = Math.min(Math.max(this.f3482f + d10, this.f3514k), this.f3515l);
    }
}
