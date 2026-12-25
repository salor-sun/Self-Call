package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class r0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f29016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29017b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f29020e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConcurrentLinkedQueue f29019d = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29018c = 0;

    private class a extends AbstractC2034t {

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.r0$a$a, reason: collision with other inner class name */
        class RunnableC0394a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Pair f29022q;

            RunnableC0394a(Pair pair) {
                this.f29022q = pair;
            }

            @Override // java.lang.Runnable
            public void run() {
                r0 r0Var = r0.this;
                Pair pair = this.f29022q;
                r0Var.g((InterfaceC2029n) pair.first, (e0) pair.second);
            }
        }

        private void q() {
            Pair pair;
            synchronized (r0.this) {
                try {
                    pair = (Pair) r0.this.f29019d.poll();
                    if (pair == null) {
                        r0.this.f29018c--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pair != null) {
                r0.this.f29020e.execute(new RunnableC0394a(pair));
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2034t, com.facebook.imagepipeline.producers.AbstractC2018c
        protected void g() {
            p().b();
            q();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2034t, com.facebook.imagepipeline.producers.AbstractC2018c
        protected void h(Throwable th) {
            p().a(th);
            q();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        protected void i(Object obj, int i10) {
            p().c(obj, i10);
            if (AbstractC2018c.e(i10)) {
                q();
            }
        }

        private a(InterfaceC2029n interfaceC2029n) {
            super(interfaceC2029n);
        }
    }

    public r0(int i10, Executor executor, d0 d0Var) {
        this.f29017b = i10;
        this.f29020e = (Executor) p132j4.k.g(executor);
        this.f29016a = (d0) p132j4.k.g(d0Var);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        boolean z10;
        e0Var.u().d(e0Var, "ThrottlingProducer");
        synchronized (this) {
            try {
                int i10 = this.f29018c;
                z10 = true;
                if (i10 >= this.f29017b) {
                    this.f29019d.add(Pair.create(interfaceC2029n, e0Var));
                } else {
                    this.f29018c = i10 + 1;
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            return;
        }
        g(interfaceC2029n, e0Var);
    }

    void g(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        e0Var.u().j(e0Var, "ThrottlingProducer", null);
        this.f29016a.b(new a(interfaceC2029n), e0Var);
    }
}
