package p047d3;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f34230a = new f();

    public f a() {
        return this.f34230a;
    }

    public void b() {
        if (!e()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public void c(Exception exc) {
        if (!f(exc)) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    public void d(Object obj) {
        if (!g(obj)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    public boolean e() {
        return this.f34230a.p();
    }

    public boolean f(Exception exc) {
        return this.f34230a.q(exc);
    }

    public boolean g(Object obj) {
        return this.f34230a.r(obj);
    }
}
