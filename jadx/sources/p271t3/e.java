package p271t3;

import Wc.C1576k;
import Wc.InterfaceC1575j;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final long a(InterfaceC1575j interfaceC1575j, C1576k c1576k, long j10, long j11) {
        if (c1576k.J() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        byte bL = c1576k.l(0);
        long J10 = j11 - ((long) c1576k.J());
        long j12 = j10;
        while (j12 < J10) {
            InterfaceC1575j interfaceC1575j2 = interfaceC1575j;
            long jF = interfaceC1575j2.F(bL, j12, J10);
            if (jF == -1 || interfaceC1575j2.l0(jF, c1576k)) {
                return jF;
            }
            j12 = jF + 1;
            interfaceC1575j = interfaceC1575j2;
        }
        return -1L;
    }
}
