package Ma;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {
    public static final Object a(Throwable th) {
        p026bb.n.g(th, "exception");
        return new q.b(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof q.b) {
            throw ((q.b) obj).f10930q;
        }
    }
}
