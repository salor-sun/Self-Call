package B2;

import G1.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    private static int a(int i10, H h10, int i11) {
        if (i10 == 12) {
            return 240;
        }
        if (i10 == 13) {
            return 120;
        }
        if (i10 == 21 && h10.a() >= 8 && h10.g() + 8 <= i11) {
            int iV = h10.v();
            int iV2 = h10.v();
            if (iV >= 12 && iV2 == 1936877170) {
                return h10.N();
            }
        }
        return -2147483647;
    }

    public static D1.H b(H h10, int i10) {
        h10.c0(12);
        while (h10.g() < i10) {
            int iG = h10.g();
            int iV = h10.v();
            if (h10.v() == 1935766900) {
                if (iV < 16) {
                    return null;
                }
                h10.c0(4);
                int i11 = -1;
                int i12 = 0;
                for (int i13 = 0; i13 < 2; i13++) {
                    int iM = h10.M();
                    int iM2 = h10.M();
                    if (iM == 0) {
                        i11 = iM2;
                    } else if (iM == 1) {
                        i12 = iM2;
                    }
                }
                int iA = a(i11, h10, i10);
                if (iA == -2147483647) {
                    return null;
                }
                return new D1.H(new p312w2.d(iA, i12));
            }
            h10.b0(iG + iV);
        }
        return null;
    }
}
