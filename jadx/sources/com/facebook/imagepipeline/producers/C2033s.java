package com.facebook.imagepipeline.producers;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2033s implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f29024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f29025b;

    public C2033s(d0 d0Var, ScheduledExecutorService scheduledExecutorService) {
        p026bb.n.g(d0Var, "inputProducer");
        this.f29024a = d0Var;
        this.f29025b = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(C2033s c2033s, InterfaceC2029n interfaceC2029n, e0 e0Var) {
        p026bb.n.g(c2033s, "this$0");
        p026bb.n.g(interfaceC2029n, "$consumer");
        p026bb.n.g(e0Var, "$context");
        c2033s.f29024a.b(interfaceC2029n, e0Var);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(final InterfaceC2029n interfaceC2029n, final e0 e0Var) {
        p026bb.n.g(interfaceC2029n, "consumer");
        p026bb.n.g(e0Var, "context");
        p287u5.b bVarE = e0Var.E();
        ScheduledExecutorService scheduledExecutorService = this.f29025b;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.schedule(new Runnable() { // from class: com.facebook.imagepipeline.producers.r
                @Override // java.lang.Runnable
                public final void run() {
                    C2033s.d(this.f29013q, interfaceC2029n, e0Var);
                }
            }, bVarE.e(), TimeUnit.MILLISECONDS);
        } else {
            this.f29024a.b(interfaceC2029n, e0Var);
        }
    }
}
