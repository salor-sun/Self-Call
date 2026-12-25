package p030c1;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h.c f27567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f27568b;

    /* JADX INFO: renamed from: c1.a$a, reason: collision with other inner class name */
    class RunnableC0376a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h.c f27569q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Typeface f27570r;

        RunnableC0376a(h.c cVar, Typeface typeface) {
            this.f27569q = cVar;
            this.f27570r = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27569q.b(this.f27570r);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h.c f27572q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f27573r;

        b(h.c cVar, int i10) {
            this.f27572q = cVar;
            this.f27573r = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27572q.a(this.f27573r);
        }
    }

    a(h.c cVar, Executor executor) {
        this.f27567a = cVar;
        this.f27568b = executor;
    }

    private void a(int i10) {
        this.f27568b.execute(new b(this.f27567a, i10));
    }

    private void c(Typeface typeface) {
        this.f27568b.execute(new RunnableC0376a(this.f27567a, typeface));
    }

    void b(g.e eVar) {
        if (eVar.a()) {
            c(eVar.f27601a);
        } else {
            a(eVar.f27602b);
        }
    }
}
