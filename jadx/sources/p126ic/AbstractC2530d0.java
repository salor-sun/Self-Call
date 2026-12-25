package p126ic;

import Na.F;
import Tb.n;
import java.io.IOException;
import java.util.Iterator;
import p182mc.k;
import p182mc.l;
import p265sb.c;
import p308vc.q;

/* JADX INFO: renamed from: ic.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2530d0 extends M0 implements k, l {
    public AbstractC2530d0() {
        super(null);
    }

    public abstract AbstractC2530d0 b1(boolean z10);

    public abstract AbstractC2530d0 c1(r0 r0Var);

    public String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            q.m(sb2, "[", n.O(n.f16889k, (c) it.next(), null, 2, null), "] ");
        }
        sb2.append(U0());
        if (!S0().isEmpty()) {
            F.q0(S0(), sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "<", (124 & 8) == 0 ? ">" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        }
        if (V0()) {
            sb2.append("?");
        }
        return sb2.toString();
    }
}
