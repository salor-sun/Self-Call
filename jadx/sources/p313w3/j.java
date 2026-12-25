package p313w3;

import Wc.AbstractC1580o;
import Wc.Q;
import java.io.FileNotFoundException;
import java.io.IOException;
import p308vc.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final void a(AbstractC1580o abstractC1580o, Q q10, boolean z10) {
        if (z10) {
            E.h(abstractC1580o.p(q10, true));
        } else {
            if (abstractC1580o.j(q10)) {
                return;
            }
            E.h(abstractC1580o.o(q10));
        }
    }

    public static /* synthetic */ void b(AbstractC1580o abstractC1580o, Q q10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        a(abstractC1580o, q10, z10);
    }

    public static final void c(AbstractC1580o abstractC1580o, Q q10) throws IOException {
        try {
            IOException iOException = null;
            for (Q q11 : abstractC1580o.k(q10)) {
                try {
                    if (abstractC1580o.l(q11).f()) {
                        c(abstractC1580o, q11);
                    }
                    abstractC1580o.h(q11);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final String d(Q q10) {
        return q.T0(q10.j(), '.', "");
    }
}
