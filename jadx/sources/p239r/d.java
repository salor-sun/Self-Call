package p239r;

import java.util.NoSuchElementException;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final void a(String str) {
        n.g(str, "message");
        throw new IllegalArgumentException(str);
    }

    public static final void b(String str) {
        n.g(str, "message");
        throw new IllegalStateException(str);
    }

    public static final void c(String str) {
        n.g(str, "message");
        throw new IndexOutOfBoundsException(str);
    }

    public static final void d(String str) {
        n.g(str, "message");
        throw new NoSuchElementException(str);
    }
}
