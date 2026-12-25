package p242r2;

import D1.H;
import G1.G;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import p228q2.c;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    private static H c(G g10) {
        g10.r(12);
        int iD = (g10.d() + g10.h(12)) - 4;
        g10.r(44);
        g10.s(g10.h(12));
        g10.r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strL = null;
            if (g10.d() >= iD) {
                break;
            }
            g10.r(48);
            int iH = g10.h(8);
            g10.r(4);
            int iD2 = g10.d() + g10.h(12);
            String strL2 = null;
            while (g10.d() < iD2) {
                int iH2 = g10.h(8);
                int iH3 = g10.h(8);
                int iD3 = g10.d() + iH3;
                if (iH2 == 2) {
                    int iH4 = g10.h(16);
                    g10.r(8);
                    if (iH4 == 3) {
                        while (g10.d() < iD3) {
                            strL = g10.l(g10.h(8), StandardCharsets.US_ASCII);
                            int iH5 = g10.h(8);
                            for (int i10 = 0; i10 < iH5; i10++) {
                                g10.s(g10.h(8));
                            }
                        }
                    }
                } else if (iH2 == 21) {
                    strL2 = g10.l(iH3, StandardCharsets.US_ASCII);
                }
                g10.p(iD3 * 8);
            }
            g10.p(iD2 * 8);
            if (strL != null && strL2 != null) {
                arrayList.add(new a(iH, strL + strL2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new H(arrayList);
    }

    @Override // p228q2.c
    protected H b(p228q2.b bVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return c(new G(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
