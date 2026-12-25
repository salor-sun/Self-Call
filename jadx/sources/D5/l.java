package D5;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
public final class l extends B {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f3543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f3544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final double f3545k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ReadableMap readableMap, t tVar) {
        super(null, 1, null);
        p026bb.n.g(readableMap, "config");
        p026bb.n.g(tVar, "nativeAnimatedNodesManager");
        this.f3543i = tVar;
        this.f3544j = readableMap.getInt("input");
        this.f3545k = readableMap.getDouble("modulus");
    }

    @Override // D5.B, D5.AbstractC0745b
    public String e() {
        return "NativeAnimatedNodesManager[" + this.f3491d + "] inputNode: " + this.f3544j + " modulus: " + this.f3545k + " super: " + super.e();
    }

    @Override // D5.AbstractC0745b
    public void h() {
        AbstractC0745b abstractC0745bK = this.f3543i.k(this.f3544j);
        if (!(abstractC0745bK instanceof B)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.modulus node");
        }
        double dL = ((B) abstractC0745bK).l();
        double d10 = this.f3545k;
        this.f3482f = ((dL % d10) + d10) % d10;
    }
}
