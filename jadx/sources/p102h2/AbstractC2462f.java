package p102h2;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;

/* JADX INFO: renamed from: h2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2462f {
    public static void a(long j10, H h10, O[] oArr) {
        while (true) {
            if (h10.a() <= 1) {
                return;
            }
            int iC = c(h10);
            int iC2 = c(h10);
            int iG = h10.g() + iC2;
            if (iC2 == -1 || iC2 > h10.a()) {
                AbstractC0899v.i("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iG = h10.j();
            } else if (iC == 4 && iC2 >= 8) {
                int iM = h10.M();
                int iU = h10.U();
                int iV = iU == 49 ? h10.v() : 0;
                int iM2 = h10.M();
                if (iU == 47) {
                    h10.c0(1);
                }
                boolean z10 = iM == 181 && (iU == 49 || iU == 47) && iM2 == 3;
                if (iU == 49) {
                    z10 &= iV == 1195456820;
                }
                if (z10) {
                    b(j10, h10, oArr);
                }
            }
            h10.b0(iG);
        }
    }

    public static void b(long j10, H h10, O[] oArr) {
        int iM = h10.M();
        if ((iM & 64) != 0) {
            h10.c0(1);
            int i10 = (iM & 31) * 3;
            int iG = h10.g();
            for (O o10 : oArr) {
                h10.b0(iG);
                o10.c(h10, i10);
                AbstractC0879a.g(j10 != -9223372036854775807L);
                o10.a(j10, 1, i10, 0, null);
            }
        }
    }

    private static int c(H h10) {
        int i10 = 0;
        while (h10.a() != 0) {
            int iM = h10.M();
            i10 += iM;
            if (iM != 255) {
                return i10;
            }
        }
        return -1;
    }
}
