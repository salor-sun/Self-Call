package Xc;

import Na.C1192m;
import Wc.AbstractC1580o;
import Wc.C1579n;
import Wc.Q;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final void a(AbstractC1580o abstractC1580o, Q q10, boolean z10) {
        n.g(abstractC1580o, "<this>");
        n.g(q10, "dir");
        C1192m c1192m = new C1192m();
        for (Q qM = q10; qM != null && !abstractC1580o.j(qM); qM = qM.m()) {
            c1192m.addFirst(qM);
        }
        if (z10 && c1192m.isEmpty()) {
            throw new IOException(q10 + " already exists.");
        }
        Iterator<E> it = c1192m.iterator();
        while (it.hasNext()) {
            abstractC1580o.f((Q) it.next());
        }
    }

    public static final boolean b(AbstractC1580o abstractC1580o, Q q10) {
        n.g(abstractC1580o, "<this>");
        n.g(q10, "path");
        return abstractC1580o.m(q10) != null;
    }

    public static final C1579n c(AbstractC1580o abstractC1580o, Q q10) throws FileNotFoundException {
        n.g(abstractC1580o, "<this>");
        n.g(q10, "path");
        C1579n c1579nM = abstractC1580o.m(q10);
        if (c1579nM != null) {
            return c1579nM;
        }
        throw new FileNotFoundException("no such file: " + q10);
    }
}
