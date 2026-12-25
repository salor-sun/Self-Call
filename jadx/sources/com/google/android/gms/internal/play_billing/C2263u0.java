package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2263u0 extends AbstractC2253s0 {
    /* synthetic */ C2263u0(C0 c10) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final C2239p0 a(AbstractC2278x0 abstractC2278x0, C2239p0 c2239p0) {
        C2239p0 c2239p1;
        synchronized (abstractC2278x0) {
            try {
                c2239p1 = abstractC2278x0.f31832r;
                if (c2239p1 != c2239p0) {
                    abstractC2278x0.f31832r = c2239p0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2239p1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final C2273w0 b(AbstractC2278x0 abstractC2278x0, C2273w0 c2273w0) {
        C2273w0 c2273w1;
        synchronized (abstractC2278x0) {
            try {
                c2273w1 = abstractC2278x0.f31833s;
                if (c2273w1 != c2273w0) {
                    abstractC2278x0.f31833s = c2273w0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2273w1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final void c(C2273w0 c2273w0, C2273w0 c2273w1) {
        c2273w0.f31823b = c2273w1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    public final void d(C2273w0 c2273w0, Thread thread) {
        c2273w0.f31822a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final boolean e(AbstractC2278x0 abstractC2278x0, C2239p0 c2239p0, C2239p0 c2239p1) {
        synchronized (abstractC2278x0) {
            try {
                if (abstractC2278x0.f31832r != c2239p0) {
                    return false;
                }
                abstractC2278x0.f31832r = c2239p1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final boolean f(AbstractC2278x0 abstractC2278x0, Object obj, Object obj2) {
        synchronized (abstractC2278x0) {
            try {
                if (abstractC2278x0.f31831q != obj) {
                    return false;
                }
                abstractC2278x0.f31831q = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final boolean g(AbstractC2278x0 abstractC2278x0, C2273w0 c2273w0, C2273w0 c2273w1) {
        synchronized (abstractC2278x0) {
            try {
                if (abstractC2278x0.f31833s != c2273w0) {
                    return false;
                }
                abstractC2278x0.f31833s = c2273w1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
