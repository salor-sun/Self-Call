package p336xc;

import Cc.D;
import Cc.L;

/* JADX INFO: loaded from: classes2.dex */
public final class S0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S0 f45317a = new S0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f45318b = L.a(new D("ThreadLocalEventLoop"));

    private S0() {
    }

    public final AbstractC3144h0 a() {
        return (AbstractC3144h0) f45318b.get();
    }

    public final AbstractC3144h0 b() {
        ThreadLocal threadLocal = f45318b;
        AbstractC3144h0 abstractC3144h0 = (AbstractC3144h0) threadLocal.get();
        if (abstractC3144h0 != null) {
            return abstractC3144h0;
        }
        AbstractC3144h0 abstractC3144h0A = AbstractC3150k0.a();
        threadLocal.set(abstractC3144h0A);
        return abstractC3144h0A;
    }

    public final void c() {
        f45318b.set(null);
    }

    public final void d(AbstractC3144h0 abstractC3144h0) {
        f45318b.set(abstractC3144h0);
    }
}
