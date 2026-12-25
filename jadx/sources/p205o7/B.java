package p205o7;

import android.util.Log;
import p177m7.C2661a;

/* JADX INFO: loaded from: classes2.dex */
final class B implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C2661a f40535q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ C f40536r;

    B(C c10, C2661a c2661a) {
        this.f40536r = c10;
        this.f40535q = c2661a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C c10 = this.f40536r;
        C2741y c2741y = (C2741y) c10.f40542f.f40622z.get(c10.f40538b);
        if (c2741y == null) {
            return;
        }
        if (!this.f40535q.f()) {
            c2741y.H(this.f40535q, null);
            return;
        }
        this.f40536r.f40541e = true;
        if (this.f40536r.f40537a.i()) {
            this.f40536r.i();
            return;
        }
        try {
            C c11 = this.f40536r;
            c11.f40537a.e(null, c11.f40537a.l());
        } catch (SecurityException e10) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
            this.f40536r.f40537a.a("Failed to get service from broker.");
            c2741y.H(new C2661a(10), null);
        }
    }
}
