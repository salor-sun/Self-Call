package T;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static AtomicReference a() {
        return b(new AtomicReference(null));
    }

    public static final Object c(AtomicReference atomicReference) {
        android.support.v4.media.session.b.a(atomicReference.get());
        return null;
    }

    private static AtomicReference b(AtomicReference atomicReference) {
        return atomicReference;
    }
}
