package androidx.media3.exoplayer;

import G1.AbstractC0899v;
import G1.InterfaceC0887i;
import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes.dex */
final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f25038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G1.r f25039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25041d;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f25042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PowerManager.WakeLock f25043b;

        public a(Context context) {
            this.f25042a = context;
        }

        public void a(boolean z10, boolean z11) {
            if (z10 && this.f25043b == null) {
                PowerManager powerManager = (PowerManager) this.f25042a.getSystemService("power");
                if (powerManager == null) {
                    AbstractC0899v.i("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.f25043b = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
            PowerManager.WakeLock wakeLock = this.f25043b;
            if (wakeLock == null) {
                return;
            }
            if (z10 && z11) {
                wakeLock.acquire();
            } else {
                wakeLock.release();
            }
        }
    }

    public j1(Context context, Looper looper, InterfaceC0887i interfaceC0887i) {
        this.f25038a = new a(context.getApplicationContext());
        this.f25039b = interfaceC0887i.d(looper, null);
    }

    public void c(final boolean z10) {
        if (this.f25040c == z10) {
            return;
        }
        this.f25040c = z10;
        final boolean z11 = this.f25041d;
        this.f25039b.i(new Runnable() { // from class: androidx.media3.exoplayer.i1
            @Override // java.lang.Runnable
            public final void run() {
                this.f25020q.f25038a.a(z10, z11);
            }
        });
    }

    public void d(final boolean z10) {
        if (this.f25041d == z10) {
            return;
        }
        this.f25041d = z10;
        if (this.f25040c) {
            this.f25039b.i(new Runnable() { // from class: androidx.media3.exoplayer.h1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24793q.f25038a.a(true, z10);
                }
            });
        }
    }
}
