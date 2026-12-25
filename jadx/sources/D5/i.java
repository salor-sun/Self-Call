package D5;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends B {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f3517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f3518j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ReadableMap readableMap, t tVar) {
        int[] iArr;
        super(null, 1, null);
        p026bb.n.g(readableMap, "config");
        p026bb.n.g(tVar, "nativeAnimatedNodesManager");
        this.f3517i = tVar;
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
        this.f3518j = iArr;
    }

    @Override // D5.B, D5.AbstractC0745b
    public String e() {
        return "DivisionAnimatedNode[" + this.f3491d + "]: input nodes: " + this.f3518j + " - super: " + super.e();
    }

    @Override // D5.AbstractC0745b
    public void h() {
        int[] iArr = this.f3518j;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = i11 + 1;
            AbstractC0745b abstractC0745bK = this.f3517i.k(iArr[i10]);
            if (abstractC0745bK == null || !(abstractC0745bK instanceof B)) {
                throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.divide node with Animated ID " + this.f3491d);
            }
            double d10 = ((B) abstractC0745bK).f3482f;
            if (i11 == 0) {
                this.f3482f = d10;
            } else {
                if (d10 == 0.0d) {
                    throw new JSApplicationCausedNativeException("Detected a division by zero in Animated.divide node with Animated ID " + this.f3491d);
                }
                this.f3482f /= d10;
            }
            i10++;
            i11 = i12;
        }
    }
}
