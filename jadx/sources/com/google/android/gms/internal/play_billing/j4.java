package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class j4 extends D0 {
    j4() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void a(y4 y4Var, y4 y4Var2) {
        y4Var.f31840b = y4Var2;
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void b(y4 y4Var, Thread thread) {
        y4Var.f31839a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean c(A4 a10, C2216k2 c2216k2, C2216k2 c2216k3) {
        synchronized (a10) {
            try {
                if (a10.f31320r != c2216k2) {
                    return false;
                }
                a10.f31320r = c2216k3;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean d(A4 a10, Object obj, Object obj2) {
        synchronized (a10) {
            try {
                if (a10.f31319q != obj) {
                    return false;
                }
                a10.f31319q = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean e(A4 a10, y4 y4Var, y4 y4Var2) {
        synchronized (a10) {
            try {
                if (a10.f31321s != y4Var) {
                    return false;
                }
                a10.f31321s = y4Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
