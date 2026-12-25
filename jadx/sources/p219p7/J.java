package p219p7;

import android.app.PendingIntent;
import android.os.Bundle;
import java.util.Objects;
import p177m7.C2661a;

/* JADX INFO: loaded from: classes2.dex */
abstract class J extends Q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f41199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f41200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ AbstractC2796c f41201f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected J(AbstractC2796c abstractC2796c, int i10, Bundle bundle) {
        super(abstractC2796c, Boolean.TRUE);
        Objects.requireNonNull(abstractC2796c);
        this.f41201f = abstractC2796c;
        this.f41199d = i10;
        this.f41200e = bundle;
    }

    @Override // p219p7.Q
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        int i10 = this.f41199d;
        if (i10 != 0) {
            this.f41201f.T(1, null);
            Bundle bundle = this.f41200e;
            f(new C2661a(i10, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (e()) {
                return;
            }
            this.f41201f.T(1, null);
            f(new C2661a(8, null));
        }
    }

    protected abstract boolean e();

    protected abstract void f(C2661a c2661a);
}
