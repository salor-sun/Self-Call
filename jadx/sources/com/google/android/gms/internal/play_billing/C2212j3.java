package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2212j3 extends D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f31700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f31701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f31702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f31703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f31704e;

    C2212j3(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.f31700a = atomicReferenceFieldUpdater;
        this.f31701b = atomicReferenceFieldUpdater2;
        this.f31702c = atomicReferenceFieldUpdater3;
        this.f31703d = atomicReferenceFieldUpdater4;
        this.f31704e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void a(y4 y4Var, y4 y4Var2) {
        this.f31701b.lazySet(y4Var, y4Var2);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void b(y4 y4Var, Thread thread) {
        this.f31700a.lazySet(y4Var, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean c(A4 a10, C2216k2 c2216k2, C2216k2 c2216k3) {
        return J2.a(this.f31703d, a10, c2216k2, c2216k3);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean d(A4 a10, Object obj, Object obj2) {
        return J2.a(this.f31704e, a10, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean e(A4 a10, y4 y4Var, y4 y4Var2) {
        return J2.a(this.f31702c, a10, y4Var, y4Var2);
    }
}
