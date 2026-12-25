package androidx.media3.exoplayer;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.C0884f;
import G1.InterfaceC0887i;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f24749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0884f f24750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioManager f24751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f24752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24753f;

    public interface b {
        void F(int i10, boolean z10);

        void a(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f24756c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f24757d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f24758e;

        public c(int i10, int i11, boolean z10, int i12, int i13) {
            this.f24754a = i10;
            this.f24755b = i11;
            this.f24756c = z10;
            this.f24757d = i12;
            this.f24758e = i13;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d extends BroadcastReceiver {
        private d() {
        }

        public static /* synthetic */ void a(d dVar) {
            if (e1.this.f24752e == null) {
                return;
            }
            e1.this.f24750c.g(e1.this.s(((c) e1.this.f24750c.d()).f24754a));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            e1.this.f24750c.e(new Runnable() { // from class: androidx.media3.exoplayer.f1
                @Override // java.lang.Runnable
                public final void run() {
                    e1.d.a(this.f24762q);
                }
            });
        }
    }

    public e1(Context context, b bVar, final int i10, Looper looper, Looper looper2, InterfaceC0887i interfaceC0887i) {
        this.f24748a = context.getApplicationContext();
        this.f24749b = bVar;
        C0884f c0884f = new C0884f(new c(i10, 0, false, 0, 0), looper, looper2, interfaceC0887i, new C0884f.a() { // from class: androidx.media3.exoplayer.Q0
            @Override // G1.C0884f.a
            public final void a(Object obj, Object obj2) {
                this.f24467a.y((e1.c) obj, (e1.c) obj2);
            }
        });
        this.f24750c = c0884f;
        c0884f.e(new Runnable() { // from class: androidx.media3.exoplayer.V0
            @Override // java.lang.Runnable
            public final void run() {
                e1.m(this.f24480q, i10);
            }
        });
    }

    public static /* synthetic */ c a(e1 e1Var, boolean z10, c cVar) {
        int i10;
        e1Var.getClass();
        int i11 = cVar.f24754a;
        if (cVar.f24756c == z10) {
            i10 = cVar.f24755b;
        } else {
            i10 = z10 ? 0 : e1Var.f24753f;
        }
        return new c(i11, i10, z10, cVar.f24757d, cVar.f24758e);
    }

    public static /* synthetic */ c b(int i10, c cVar) {
        return new c(i10, cVar.f24755b, cVar.f24756c, cVar.f24757d, cVar.f24758e);
    }

    public static /* synthetic */ c c(c cVar) {
        return cVar;
    }

    public static /* synthetic */ c d(int i10, c cVar) {
        int i11 = cVar.f24754a;
        int i12 = cVar.f24757d;
        return new c(i11, (i10 < i12 || i10 > cVar.f24758e) ? cVar.f24755b : i10, i10 == 0, i12, cVar.f24758e);
    }

    public static /* synthetic */ c e(c cVar) {
        int i10 = cVar.f24754a;
        int i11 = cVar.f24755b;
        int i12 = cVar.f24757d;
        return new c(i10, i11 > i12 ? i11 - 1 : i12, i11 <= 1, i12, cVar.f24758e);
    }

    public static /* synthetic */ c f(e1 e1Var, int i10, c cVar) {
        e1Var.getClass();
        if (cVar.f24755b <= cVar.f24757d) {
            return cVar;
        }
        ((AudioManager) AbstractC0879a.e(e1Var.f24751d)).adjustStreamVolume(cVar.f24754a, -1, i10);
        return e1Var.s(cVar.f24754a);
    }

    public static /* synthetic */ c g(e1 e1Var, int i10, int i11, c cVar) {
        e1Var.getClass();
        if (i10 == cVar.f24755b || i10 < cVar.f24757d || i10 > cVar.f24758e) {
            return cVar;
        }
        ((AudioManager) AbstractC0879a.e(e1Var.f24751d)).setStreamVolume(cVar.f24754a, i10, i11);
        return e1Var.s(cVar.f24754a);
    }

    public static /* synthetic */ c h(e1 e1Var, int i10, c cVar) {
        e1Var.getClass();
        return cVar.f24754a == i10 ? cVar : e1Var.s(i10);
    }

    public static /* synthetic */ c i(e1 e1Var, c cVar) {
        d dVar = e1Var.f24752e;
        if (dVar != null) {
            try {
                e1Var.f24748a.unregisterReceiver(dVar);
            } catch (RuntimeException e10) {
                AbstractC0899v.j("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
            }
            e1Var.f24752e = null;
        }
        return cVar;
    }

    public static /* synthetic */ c j(e1 e1Var, boolean z10, int i10, c cVar) {
        e1Var.getClass();
        if (cVar.f24756c == z10) {
            return cVar;
        }
        AbstractC0879a.e(e1Var.f24751d);
        e1Var.f24751d.adjustStreamVolume(cVar.f24754a, z10 ? -100 : 100, i10);
        return e1Var.s(cVar.f24754a);
    }

    public static /* synthetic */ c k(e1 e1Var, int i10, c cVar) {
        e1Var.getClass();
        if (cVar.f24755b >= cVar.f24758e) {
            return cVar;
        }
        ((AudioManager) AbstractC0879a.e(e1Var.f24751d)).adjustStreamVolume(cVar.f24754a, 1, i10);
        return e1Var.s(cVar.f24754a);
    }

    public static /* synthetic */ void m(e1 e1Var, int i10) {
        e1Var.f24751d = (AudioManager) AbstractC0879a.i((AudioManager) e1Var.f24748a.getSystemService("audio"));
        d dVar = new d();
        try {
            e1Var.f24748a.registerReceiver(dVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            e1Var.f24752e = dVar;
        } catch (RuntimeException e10) {
            AbstractC0899v.j("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
        e1Var.f24750c.g(e1Var.s(i10));
    }

    public static /* synthetic */ c n(c cVar) {
        int i10 = cVar.f24754a;
        int i11 = cVar.f24755b;
        int i12 = cVar.f24758e;
        return new c(i10, i11 < i12 ? i11 + 1 : i12, false, cVar.f24757d, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c s(int i10) {
        AbstractC0879a.e(this.f24751d);
        return new c(i10, E1.m.f(this.f24751d, i10), E1.m.g(this.f24751d, i10), E1.m.e(this.f24751d, i10), E1.m.d(this.f24751d, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(c cVar, c cVar2) {
        boolean z10 = cVar.f24756c;
        if (!z10 && cVar2.f24756c) {
            this.f24753f = cVar.f24755b;
        }
        int i10 = cVar.f24755b;
        int i11 = cVar2.f24755b;
        if (i10 != i11 || z10 != cVar2.f24756c) {
            this.f24749b.F(i11, cVar2.f24756c);
        }
        int i12 = cVar.f24754a;
        int i13 = cVar2.f24754a;
        if (i12 == i13 && cVar.f24757d == cVar2.f24757d && cVar.f24758e == cVar2.f24758e) {
            return;
        }
        this.f24749b.a(i13);
    }

    public void A(final boolean z10, final int i10) {
        this.f24750c.h(new p009a8.e() { // from class: androidx.media3.exoplayer.c1
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.a(this.f24586q, z10, (e1.c) obj);
            }
        }, new p009a8.e() { // from class: androidx.media3.exoplayer.d1
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.j(this.f24596q, z10, i10, (e1.c) obj);
            }
        });
    }

    public void B(final int i10) {
        this.f24750c.h(new p009a8.e() { // from class: androidx.media3.exoplayer.T0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.b(i10, (e1.c) obj);
            }
        }, new p009a8.e() { // from class: androidx.media3.exoplayer.U0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.h(this.f24477q, i10, (e1.c) obj);
            }
        });
    }

    public void C(final int i10, final int i11) {
        this.f24750c.h(new p009a8.e() { // from class: androidx.media3.exoplayer.a1
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.d(i10, (e1.c) obj);
            }
        }, new p009a8.e() { // from class: androidx.media3.exoplayer.b1
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.g(this.f24581q, i10, i11, (e1.c) obj);
            }
        });
    }

    public void r(final int i10) {
        this.f24750c.h(new p009a8.e() { // from class: androidx.media3.exoplayer.Y0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.e((e1.c) obj);
            }
        }, new p009a8.e() { // from class: androidx.media3.exoplayer.Z0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.f(this.f24574q, i10, (e1.c) obj);
            }
        });
    }

    public int t() {
        return ((c) this.f24750c.d()).f24758e;
    }

    public int u() {
        return ((c) this.f24750c.d()).f24757d;
    }

    public int v() {
        return ((c) this.f24750c.d()).f24755b;
    }

    public void w(final int i10) {
        this.f24750c.h(new p009a8.e() { // from class: androidx.media3.exoplayer.R0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.n((e1.c) obj);
            }
        }, new p009a8.e() { // from class: androidx.media3.exoplayer.S0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.k(this.f24469q, i10, (e1.c) obj);
            }
        });
    }

    public boolean x() {
        return ((c) this.f24750c.d()).f24756c;
    }

    public void z() {
        this.f24750c.h(new p009a8.e() { // from class: androidx.media3.exoplayer.W0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.c((e1.c) obj);
            }
        }, new p009a8.e() { // from class: androidx.media3.exoplayer.X0
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return e1.i(this.f24484q, (e1.c) obj);
            }
        });
    }
}
