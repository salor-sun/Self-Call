package p205o7;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;
import p177m7.C2661a;
import p219p7.AbstractC2807n;

/* JADX INFO: loaded from: classes2.dex */
final class X implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final V f40579q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ Y f40580r;

    X(Y y10, V v10) {
        this.f40580r = y10;
        this.f40579q = v10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f40580r.f40581r) {
            C2661a c2661aB = this.f40579q.b();
            if (c2661aB.e()) {
                Y y10 = this.f40580r;
                y10.f40624q.startActivityForResult(GoogleApiActivity.a(y10.b(), (PendingIntent) AbstractC2807n.f(c2661aB.d()), this.f40579q.a(), false), 1);
                return;
            }
            Y y11 = this.f40580r;
            if (y11.f40584u.a(y11.b(), c2661aB.b(), null) != null) {
                Y y12 = this.f40580r;
                y12.f40584u.t(y12.b(), y12.f40624q, c2661aB.b(), 2, this.f40580r);
                return;
            }
            if (c2661aB.b() != 18) {
                this.f40580r.l(c2661aB, this.f40579q.a());
                return;
            }
            Y y13 = this.f40580r;
            Dialog dialogO = y13.f40584u.o(y13.b(), y13);
            Y y14 = this.f40580r;
            y14.f40584u.p(y14.b().getApplicationContext(), new W(this, dialogO));
        }
    }
}
