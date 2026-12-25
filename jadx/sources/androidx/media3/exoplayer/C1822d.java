package androidx.media3.exoplayer;

import G1.InterfaceC0887i;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;

/* JADX INFO: renamed from: androidx.media3.exoplayer.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1822d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f24589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G1.r f24590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24591d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$a */
    final class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f24592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final G1.r f24593b;

        public a(G1.r rVar, b bVar) {
            this.f24593b = rVar;
            this.f24592a = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (C1822d.this.f24591d) {
                this.f24592a.p();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f24593b.i(new Runnable() { // from class: androidx.media3.exoplayer.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24584q.b();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$b */
    public interface b {
        void p();
    }

    public C1822d(Context context, Looper looper, Looper looper2, b bVar, InterfaceC0887i interfaceC0887i) {
        this.f24588a = context.getApplicationContext();
        this.f24590c = interfaceC0887i.d(looper, null);
        this.f24589b = new a(interfaceC0887i.d(looper2, null), bVar);
    }

    public void d(boolean z10) {
        if (z10 == this.f24591d) {
            return;
        }
        if (z10) {
            this.f24590c.i(new Runnable() { // from class: androidx.media3.exoplayer.a
                @Override // java.lang.Runnable
                public final void run() {
                    C1822d c1822d = this.f24576q;
                    c1822d.f24588a.registerReceiver(c1822d.f24589b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                }
            });
            this.f24591d = true;
        } else {
            this.f24590c.i(new Runnable() { // from class: androidx.media3.exoplayer.b
                @Override // java.lang.Runnable
                public final void run() {
                    C1822d c1822d = this.f24579q;
                    c1822d.f24588a.unregisterReceiver(c1822d.f24589b);
                }
            });
            this.f24591d = false;
        }
    }
}
