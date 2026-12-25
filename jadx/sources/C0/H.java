package C0;

import p338y0.C3206d;
import p338y0.P0;

/* JADX INFO: loaded from: classes.dex */
public abstract class H {
    public static final C3206d a(G g10) {
        return g10.e().q(g10.g());
    }

    public static final C3206d b(G g10, int i10) {
        return g10.e().subSequence(P0.i(g10.g()), Math.min(P0.i(g10.g()) + i10, g10.h().length()));
    }

    public static final C3206d c(G g10, int i10) {
        return g10.e().subSequence(Math.max(0, P0.j(g10.g()) - i10), P0.j(g10.g()));
    }
}
