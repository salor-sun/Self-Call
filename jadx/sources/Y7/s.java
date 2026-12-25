package Y7;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes2.dex */
final class s implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f19000a;

    /* synthetic */ s(t tVar, r rVar) {
        this.f19000a = tVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f19000a.f19003b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        t tVar = this.f19000a;
        tVar.c().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f19000a.f19003b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        t tVar = this.f19000a;
        tVar.c().post(new q(this));
    }
}
