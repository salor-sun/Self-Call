package p063e5;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0455a f34583a = new C0455a(null);

    /* JADX INFO: renamed from: e5.a$a, reason: collision with other inner class name */
    public static final class C0455a {
        public /* synthetic */ C0455a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0455a() {
        }
    }

    public final void a(int[] iArr) {
        n.g(iArr, "frameDurationMs");
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (iArr[i10] < 11) {
                iArr[i10] = 100;
            }
        }
    }

    public final int[] b(int[] iArr) {
        n.g(iArr, "frameDurationsMs");
        int[] iArr2 = new int[iArr.length];
        int length = iArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            iArr2[i11] = i10;
            i10 += iArr[i11];
        }
        return iArr2;
    }

    public final int c(int[] iArr) {
        n.g(iArr, "frameDurationMs");
        int i10 = 0;
        for (int i11 : iArr) {
            i10 += i11;
        }
        return i10;
    }
}
