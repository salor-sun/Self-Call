package androidx.media3.exoplayer;

import G1.AbstractC0899v;
import G1.InterfaceC0887i;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f25074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.r f25075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25077d;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f25078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WifiManager.WifiLock f25079b;

        public a(Context context) {
            this.f25078a = context;
        }

        public void a(boolean z10, boolean z11) {
            if (z10 && this.f25079b == null) {
                WifiManager wifiManager = (WifiManager) this.f25078a.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    AbstractC0899v.i("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                    return;
                } else {
                    WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                    this.f25079b = wifiLockCreateWifiLock;
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                }
            }
            WifiManager.WifiLock wifiLock = this.f25079b;
            if (wifiLock == null) {
                return;
            }
            if (z10 && z11) {
                wifiLock.acquire();
            } else {
                wifiLock.release();
            }
        }
    }

    public m1(Context context, Looper looper, InterfaceC0887i interfaceC0887i) {
        this.f25074a = new a(context.getApplicationContext());
        this.f25075b = interfaceC0887i.d(looper, null);
    }

    public void c(final boolean z10) {
        if (this.f25076c == z10) {
            return;
        }
        this.f25076c = z10;
        final boolean z11 = this.f25077d;
        this.f25075b.i(new Runnable() { // from class: androidx.media3.exoplayer.k1
            @Override // java.lang.Runnable
            public final void run() {
                this.f25053q.f25074a.a(z10, z11);
            }
        });
    }

    public void d(final boolean z10) {
        if (this.f25077d == z10) {
            return;
        }
        this.f25077d = z10;
        if (this.f25076c) {
            this.f25075b.i(new Runnable() { // from class: androidx.media3.exoplayer.l1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25070q.f25074a.a(true, z10);
                }
            });
        }
    }
}
