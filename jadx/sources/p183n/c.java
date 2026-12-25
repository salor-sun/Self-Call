package p183n;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f39587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f39588d = new Executor() { // from class: n.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.f().c(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f39589e = new Executor() { // from class: n.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.f().a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f39590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f39591b;

    private c() {
        d dVar = new d();
        this.f39591b = dVar;
        this.f39590a = dVar;
    }

    public static c f() {
        if (f39587c != null) {
            return f39587c;
        }
        synchronized (c.class) {
            try {
                if (f39587c == null) {
                    f39587c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f39587c;
    }

    @Override // p183n.e
    public void a(Runnable runnable) {
        this.f39590a.a(runnable);
    }

    @Override // p183n.e
    public boolean b() {
        return this.f39590a.b();
    }

    @Override // p183n.e
    public void c(Runnable runnable) {
        this.f39590a.c(runnable);
    }
}
