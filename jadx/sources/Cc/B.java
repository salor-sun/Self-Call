package Cc;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B {
    public static final A b(Object obj) {
        if (obj == AbstractC0703a.f2617a) {
            throw new IllegalStateException("Does not contain segment");
        }
        p026bb.n.e(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (A) obj;
    }

    public static final boolean c(Object obj) {
        return obj == AbstractC0703a.f2617a;
    }

    public static Object a(Object obj) {
        return obj;
    }
}
