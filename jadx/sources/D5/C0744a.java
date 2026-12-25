package D5;

import Na.AbstractC1193n;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: renamed from: D5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0744a extends B {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f3485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f3486j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0744a(ReadableMap readableMap, t tVar) {
        int[] iArr;
        super(null, 1, null);
        p026bb.n.g(readableMap, "config");
        p026bb.n.g(tVar, "nativeAnimatedNodesManager");
        this.f3485i = tVar;
        ReadableArray array = readableMap.getArray("input");
        if (array == null) {
            iArr = new int[0];
        } else {
            int size = array.size();
            int[] iArr2 = new int[size];
            for (int i10 = 0; i10 < size; i10++) {
                iArr2[i10] = array.getInt(i10);
            }
            iArr = iArr2;
        }
        this.f3486j = iArr;
    }

    @Override // D5.B, D5.AbstractC0745b
    public String e() {
        return "AdditionAnimatedNode[" + this.f3491d + "]: input nodes: " + AbstractC1193n.m0(this.f3486j, null, null, null, 0, null, null, 63, null) + " - super: " + super.e();
    }

    @Override // D5.AbstractC0745b
    public void h() {
        this.f3482f = 0.0d;
        double dL = 0.0d;
        for (int i10 : this.f3486j) {
            AbstractC0745b abstractC0745bK = this.f3485i.k(i10);
            if (!(abstractC0745bK instanceof B)) {
                throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.Add node");
            }
            dL += ((B) abstractC0745bK).l();
        }
        this.f3482f = 0.0d + dL;
    }
}
