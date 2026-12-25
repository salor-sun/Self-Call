package p205o7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f40544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E f40545b;

    public F(E e10) {
        this.f40545b = e10;
    }

    public final void a(Context context) {
        this.f40544a = context;
    }

    public final synchronized void b() {
        try {
            Context context = this.f40544a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f40544a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f40545b.a();
            b();
        }
    }
}
