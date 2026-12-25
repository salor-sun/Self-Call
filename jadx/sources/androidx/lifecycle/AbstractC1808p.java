package androidx.lifecycle;

import p336xc.C3134c0;
import p336xc.Q0;

/* JADX INFO: renamed from: androidx.lifecycle.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1808p {
    public static final AbstractC1804l a(AbstractC1803k abstractC1803k) {
        C1805m c1805m;
        p026bb.n.g(abstractC1803k, "<this>");
        do {
            C1805m c1805m2 = (C1805m) abstractC1803k.c().b();
            if (c1805m2 != null) {
                return c1805m2;
            }
            c1805m = new C1805m(abstractC1803k, Q0.b(null, 1, null).R0(C3134c0.c().Z0()));
        } while (!abstractC1803k.c().a(null, c1805m));
        c1805m.b();
        return c1805m;
    }
}
