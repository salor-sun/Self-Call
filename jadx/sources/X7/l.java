package X7;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class l extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final String f18615e;

    l(m mVar, A7.g gVar, String str) {
        super(mVar, new Y7.i("OnRequestInstallCallback"), gVar);
        this.f18615e = str;
    }

    @Override // X7.k, Y7.h
    public final void V1(Bundle bundle) {
        super.V1(bundle);
        this.f18613c.d(new e((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
