package p277t9;

import java.util.Arrays;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f43257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f43258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f43259c;

    public g(long[] jArr, int[] iArr, long[] jArr2) {
        n.g(jArr, "timings");
        n.g(iArr, "amplitudes");
        n.g(jArr2, "oldSDKPattern");
        this.f43257a = jArr;
        this.f43258b = iArr;
        this.f43259c = jArr2;
    }

    public final int[] a() {
        return this.f43258b;
    }

    public final long[] b() {
        return this.f43259c;
    }

    public final long[] c() {
        return this.f43257a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!n.c(g.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        n.e(obj, "null cannot be cast to non-null type expo.modules.haptics.arguments.HapticsVibrationType");
        g gVar = (g) obj;
        return Arrays.equals(this.f43257a, gVar.f43257a) && Arrays.equals(this.f43258b, gVar.f43258b) && Arrays.equals(this.f43259c, gVar.f43259c);
    }

    public int hashCode() {
        return (((Arrays.hashCode(this.f43257a) * 31) + Arrays.hashCode(this.f43258b)) * 31) + Arrays.hashCode(this.f43259c);
    }

    public String toString() {
        return "HapticsVibrationType(timings=" + Arrays.toString(this.f43257a) + ", amplitudes=" + Arrays.toString(this.f43258b) + ", oldSDKPattern=" + Arrays.toString(this.f43259c) + ")";
    }
}
