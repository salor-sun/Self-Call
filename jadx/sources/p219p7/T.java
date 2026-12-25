package p219p7;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class T implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f41215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC2796c f41216b;

    public T(AbstractC2796c abstractC2796c, int i10) {
        Objects.requireNonNull(abstractC2796c);
        this.f41216b = abstractC2796c;
        this.f41215a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC2796c abstractC2796c = this.f41216b;
        if (iBinder == null) {
            abstractC2796c.V(16);
            return;
        }
        synchronized (abstractC2796c.X()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC2796c.Y((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2804k)) ? new K(iBinder) : (InterfaceC2804k) iInterfaceQueryLocalInterface);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f41216b.R(0, null, this.f41215a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC2796c abstractC2796c = this.f41216b;
        synchronized (abstractC2796c.X()) {
            abstractC2796c.Y(null);
        }
        AbstractC2796c abstractC2796c2 = this.f41216b;
        int i10 = this.f41215a;
        Handler handler = abstractC2796c2.f41252l;
        handler.sendMessage(handler.obtainMessage(6, i10, 1));
    }
}
