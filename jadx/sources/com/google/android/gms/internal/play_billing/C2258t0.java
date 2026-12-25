package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2258t0 extends AbstractC2253s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f31791a = AtomicReferenceFieldUpdater.newUpdater(C2273w0.class, Thread.class, "a");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f31792b = AtomicReferenceFieldUpdater.newUpdater(C2273w0.class, C2273w0.class, "b");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f31793c = AtomicReferenceFieldUpdater.newUpdater(AbstractC2278x0.class, C2273w0.class, "s");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f31794d = AtomicReferenceFieldUpdater.newUpdater(AbstractC2278x0.class, C2239p0.class, "r");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f31795e = AtomicReferenceFieldUpdater.newUpdater(AbstractC2278x0.class, Object.class, "q");

    /* synthetic */ C2258t0(C0 c10) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final C2239p0 a(AbstractC2278x0 abstractC2278x0, C2239p0 c2239p0) {
        return (C2239p0) f31794d.getAndSet(abstractC2278x0, c2239p0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final C2273w0 b(AbstractC2278x0 abstractC2278x0, C2273w0 c2273w0) {
        return (C2273w0) f31793c.getAndSet(abstractC2278x0, c2273w0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final void c(C2273w0 c2273w0, C2273w0 c2273w1) {
        f31792b.lazySet(c2273w0, c2273w1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    public final void d(C2273w0 c2273w0, Thread thread) {
        f31791a.lazySet(c2273w0, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final boolean e(AbstractC2278x0 abstractC2278x0, C2239p0 c2239p0, C2239p0 c2239p1) {
        return AbstractC2283y0.a(f31794d, abstractC2278x0, c2239p0, c2239p1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final boolean f(AbstractC2278x0 abstractC2278x0, Object obj, Object obj2) {
        return AbstractC2283y0.a(f31795e, abstractC2278x0, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final boolean g(AbstractC2278x0 abstractC2278x0, C2273w0 c2273w0, C2273w0 c2273w1) {
        return AbstractC2283y0.a(f31793c, abstractC2278x0, c2273w0, c2273w1);
    }
}
