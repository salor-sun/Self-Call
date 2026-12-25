package D5;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
public final class y extends B {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f3600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f3601j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ReadableMap readableMap, t tVar) {
        int[] iArr;
        super(null, 1, null);
        p026bb.n.g(readableMap, "config");
        p026bb.n.g(tVar, "nativeAnimatedNodesManager");
        this.f3600i = tVar;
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
        this.f3601j = iArr;
    }

    @Override // D5.B, D5.AbstractC0745b
    public String e() {
        return "SubtractionAnimatedNode[" + this.f3491d + "]: input nodes: " + this.f3601j + " - super: " + super.e();
    }

    @Override // D5.AbstractC0745b
    public void h() {
        int length = this.f3601j.length;
        for (int i10 = 0; i10 < length; i10++) {
            AbstractC0745b abstractC0745bK = this.f3600i.k(this.f3601j[i10]);
            if (abstractC0745bK == null || !(abstractC0745bK instanceof B)) {
                throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.subtract node");
            }
            double dL = ((B) abstractC0745bK).l();
            if (i10 == 0) {
                this.f3482f = dL;
            } else {
                this.f3482f -= dL;
            }
        }
    }
}
