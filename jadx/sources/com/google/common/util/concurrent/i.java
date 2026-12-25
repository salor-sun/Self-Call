package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i extends k {

    private static final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Future f33179q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final h f33180r;

        a(Future future, h hVar) {
            this.f33179q = future;
            this.f33180r = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Object obj = this.f33179q;
            if ((obj instanceof p080f8.a) && (thA = p080f8.b.a((p080f8.a) obj)) != null) {
                this.f33180r.a(thA);
                return;
            }
            try {
                this.f33180r.b(i.b(this.f33179q));
            } catch (ExecutionException e10) {
                this.f33180r.a(e10.getCause());
            } catch (Throwable th) {
                this.f33180r.a(th);
            }
        }

        public String toString() {
            return p009a8.g.b(this).c(this.f33180r).toString();
        }
    }

    public static void a(o oVar, h hVar, Executor executor) {
        p009a8.l.j(hVar);
        oVar.l(new a(oVar, hVar), executor);
    }

    public static Object b(Future future) {
        p009a8.l.q(future.isDone(), "Future was expected to be done: %s", future);
        return x.a(future);
    }

    public static o c(Throwable th) {
        p009a8.l.j(th);
        return new l.a(th);
    }

    public static o d(Object obj) {
        return obj == null ? l.f33181r : new l(obj);
    }

    public static o e() {
        return l.f33181r;
    }
}
