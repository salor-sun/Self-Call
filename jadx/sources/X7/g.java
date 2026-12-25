package X7;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: loaded from: classes2.dex */
final class g extends ResultReceiver {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ A7.g f18606q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(h hVar, Handler handler, A7.g gVar) {
        super(handler);
        this.f18606q = gVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.f18606q.d(null);
    }
}
