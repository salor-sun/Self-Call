package Va;

import Na.AbstractC1193n;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends Ua.a {

    /* JADX INFO: renamed from: Va.a$a, reason: collision with other inner class name */
    private static final class C0259a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0259a f18021a = new C0259a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f18022b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f18022b = num2;
        }

        private C0259a() {
        }
    }

    private final boolean d(int i10) {
        Integer num = C0259a.f18022b;
        return num == null || num.intValue() >= i10;
    }

    @Override // Ua.a
    public void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        n.g(th, "cause");
        n.g(th2, "exception");
        if (d(19)) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }

    @Override // Ua.a
    public List c(Throwable th) {
        n.g(th, "exception");
        if (!d(19)) {
            return super.c(th);
        }
        Throwable[] suppressed = th.getSuppressed();
        n.f(suppressed, "getSuppressed(...)");
        return AbstractC1193n.e(suppressed);
    }
}
