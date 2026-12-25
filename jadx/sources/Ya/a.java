package Ya;

import Ma.AbstractC1151c;
import p199o1.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final void a(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                b.a(autoCloseable);
                return;
            }
            try {
                b.a(autoCloseable);
            } catch (Throwable th2) {
                AbstractC1151c.a(th, th2);
            }
        }
    }
}
