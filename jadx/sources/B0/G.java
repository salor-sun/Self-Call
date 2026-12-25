package B0;

import G.c2;
import kotlin.jvm.functions.Function1;
import p225q.C2880z;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F0.s f944a = new F0.s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2880z f945b = new C2880z(16);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D c(G g10, E e10, H h10) {
        synchronized (g10.f944a) {
            try {
                if (h10.e()) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Ma.D.f10906a;
    }

    public final c2 b(final E e10, Function1 function1) {
        synchronized (this.f944a) {
            H h10 = (H) this.f945b.c(e10);
            if (h10 != null) {
                if (h10.e()) {
                    return h10;
                }
            }
            try {
                H h11 = (H) function1.c(new Function1() { // from class: B0.F
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj) {
                        return G.c(this.f942q, e10, (H) obj);
                    }
                });
                synchronized (this.f944a) {
                    try {
                        if (this.f945b.c(e10) == null && h11.e()) {
                            this.f945b.d(e10, h11);
                        }
                        Ma.D d10 = Ma.D.f10906a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return h11;
            } catch (Exception e11) {
                throw new IllegalStateException("Could not load font", e11);
            }
        }
    }
}
