package p301v5;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f44607a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f44608b = new C0605b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f44609c;

    public interface a {
    }

    /* JADX INFO: renamed from: v5.b$b, reason: collision with other inner class name */
    private static final class C0605b implements a {
    }

    public interface c {
        void a(String str);

        void b();

        boolean c();
    }

    private b() {
    }

    public static final void a(String str) {
        n.g(str, "name");
        f44607a.c().a(str);
    }

    public static final void b() {
        f44607a.c().b();
    }

    private final c c() {
        p301v5.a aVar;
        c cVar = f44609c;
        if (cVar != null) {
            return cVar;
        }
        synchronized (b.class) {
            aVar = new p301v5.a();
            f44609c = aVar;
        }
        return aVar;
    }

    public static final boolean d() {
        return f44607a.c().c();
    }
}
