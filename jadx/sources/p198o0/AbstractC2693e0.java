package p198o0;

import androidx.compose.ui.e;
import java.util.Map;
import p170m0.AbstractC2658a;
import p225q.K;

/* JADX INFO: renamed from: o0.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2693e0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(K k10, Map map) {
        if (k10 == null || k10.f() != map.size()) {
            return false;
        }
        Object[] objArr = k10.f41680b;
        int[] iArr = k10.f41681c;
        long[] jArr = k10.f41679a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        loop0: while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        int i14 = iArr[i13];
                        Integer num = (Integer) map.get((AbstractC2658a) obj);
                        if (num == null || num.intValue() != i14) {
                            break loop0;
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e.c d(InterfaceC2702j interfaceC2702j, int i10, int i11) {
        e.c cVarK1 = interfaceC2702j.e0().k1();
        if (cVarK1 == null || (cVarK1.j1() & i10) == 0) {
            return null;
        }
        while (cVarK1 != null) {
            int iO1 = cVarK1.o1();
            if ((iO1 & i11) != 0) {
                return null;
            }
            if ((iO1 & i10) != 0) {
                return cVarK1;
            }
            cVarK1 = cVarK1.k1();
        }
        return null;
    }
}
