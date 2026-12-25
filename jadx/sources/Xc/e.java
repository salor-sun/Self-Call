package Xc;

import Wc.X;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final int a(int[] iArr, int i10, int i11, int i12) {
        n.g(iArr, "<this>");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }

    public static final int b(X x10, int i10) {
        n.g(x10, "<this>");
        int iA = a(x10.R(), i10 + 1, 0, x10.S().length);
        return iA >= 0 ? iA : ~iA;
    }
}
