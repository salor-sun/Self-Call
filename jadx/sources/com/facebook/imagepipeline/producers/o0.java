package com.facebook.imagepipeline.producers;

import android.os.Looper;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f28971c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f28972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0 f28973b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(e0 e0Var) {
            if (!p217p5.a.b()) {
                return null;
            }
            return "ThreadHandoffProducer_produceResults_" + e0Var.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(e0 e0Var) {
            return e0Var.e().H().k() && Looper.getMainLooper().getThread() != Thread.currentThread();
        }

        private a() {
        }
    }

    public static final class b extends AbstractC2021f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f28974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f28975b;

        b(m0 m0Var, o0 o0Var) {
            this.f28974a = m0Var;
            this.f28975b = o0Var;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f28974a.a();
            this.f28975b.d().a(this.f28974a);
        }
    }

    public static final class c extends m0 {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ InterfaceC2029n f28976v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ g0 f28977w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ e0 f28978x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ o0 f28979y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC2029n interfaceC2029n, g0 g0Var, e0 e0Var, o0 o0Var) {
            super(interfaceC2029n, g0Var, e0Var, "BackgroundThreadHandoffProducer");
            this.f28976v = interfaceC2029n;
            this.f28977w = g0Var;
            this.f28978x = e0Var;
            this.f28979y = o0Var;
        }

        @Override // p104h4.h
        protected void b(Object obj) {
        }

        @Override // p104h4.h
        protected Object c() {
            return null;
        }

        @Override // com.facebook.imagepipeline.producers.m0, p104h4.h
        protected void f(Object obj) {
            this.f28977w.j(this.f28978x, "BackgroundThreadHandoffProducer", null);
            this.f28979y.c().b(this.f28976v, this.f28978x);
        }
    }

    public o0(d0 d0Var, p0 p0Var) {
        p026bb.n.g(d0Var, "inputProducer");
        p026bb.n.g(p0Var, "threadHandoffProducerQueue");
        this.f28972a = d0Var;
        this.f28973b = p0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        p026bb.n.g(interfaceC2029n, "consumer");
        p026bb.n.g(e0Var, "context");
        if (!p301v5.b.d()) {
            g0 g0VarU = e0Var.u();
            a aVar = f28971c;
            if (aVar.d(e0Var)) {
                g0VarU.d(e0Var, "BackgroundThreadHandoffProducer");
                g0VarU.j(e0Var, "BackgroundThreadHandoffProducer", null);
                this.f28972a.b(interfaceC2029n, e0Var);
                return;
            } else {
                c cVar = new c(interfaceC2029n, g0VarU, e0Var, this);
                e0Var.b(new b(cVar, this));
                this.f28973b.b(p217p5.a.a(cVar, aVar.c(e0Var)));
                return;
            }
        }
        p301v5.b.a("ThreadHandoffProducer#produceResults");
        try {
            g0 g0VarU2 = e0Var.u();
            a aVar2 = f28971c;
            if (aVar2.d(e0Var)) {
                g0VarU2.d(e0Var, "BackgroundThreadHandoffProducer");
                g0VarU2.j(e0Var, "BackgroundThreadHandoffProducer", null);
                this.f28972a.b(interfaceC2029n, e0Var);
            } else {
                c cVar2 = new c(interfaceC2029n, g0VarU2, e0Var, this);
                e0Var.b(new b(cVar2, this));
                this.f28973b.b(p217p5.a.a(cVar2, aVar2.c(e0Var)));
                Ma.D d10 = Ma.D.f10906a;
            }
        } finally {
            p301v5.b.b();
        }
    }

    public final d0 c() {
        return this.f28972a;
    }

    public final p0 d() {
        return this.f28973b;
    }
}
