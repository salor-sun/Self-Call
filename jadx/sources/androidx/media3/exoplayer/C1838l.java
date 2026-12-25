package androidx.media3.exoplayer;

import G1.AbstractC0879a;
import G1.C0884f;
import G1.InterfaceC0887i;
import L1.AbstractC0968e;
import L1.AbstractC0975l;
import L1.AbstractC0977n;
import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: androidx.media3.exoplayer.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1838l implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g1 f25056a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.l$b */
    static final class b implements g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AudioManager f25057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AudioDeviceCallback f25058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0884f f25059c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.l$b$a */
        class a extends AudioDeviceCallback {
            a() {
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.f25059c.g(Boolean.valueOf(b.this.h()));
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.f25059c.g(Boolean.valueOf(b.this.h()));
            }
        }

        private b() {
        }

        public static /* synthetic */ void d(b bVar, Context context) {
            AudioManager audioManager;
            AbstractC0879a.e(bVar.f25059c);
            if (G1.Y.P0(context) && (audioManager = (AudioManager) context.getSystemService("audio")) != null) {
                bVar.f25057a = audioManager;
                a aVar = bVar.new a();
                bVar.f25058b = aVar;
                audioManager.registerAudioDeviceCallback(aVar, new Handler((Looper) AbstractC0879a.e(Looper.myLooper())));
                bVar.f25059c.g(Boolean.valueOf(bVar.h()));
            }
        }

        public static /* synthetic */ void e(b bVar) {
            AudioManager audioManager = bVar.f25057a;
            if (audioManager != null) {
                audioManager.unregisterAudioDeviceCallback((AudioDeviceCallback) AbstractC0879a.e(bVar.f25058b));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h() {
            for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) AbstractC0879a.i(this.f25057a)).getDevices(2)) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i10 >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i10 >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i10 >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.g1
        public void a(final g1.a aVar, final Context context, Looper looper, Looper looper2, InterfaceC0887i interfaceC0887i) {
            C0884f c0884f = new C0884f(Boolean.TRUE, looper2, looper, interfaceC0887i, new C0884f.a() { // from class: androidx.media3.exoplayer.n
                @Override // G1.C0884f.a
                public final void a(Object obj, Object obj2) {
                    aVar.a(((Boolean) obj2).booleanValue());
                }
            });
            this.f25059c = c0884f;
            c0884f.e(new Runnable() { // from class: androidx.media3.exoplayer.o
                @Override // java.lang.Runnable
                public final void run() {
                    C1838l.b.d(this.f25083q, context);
                }
            });
        }

        @Override // androidx.media3.exoplayer.g1
        public boolean b() {
            C0884f c0884f = this.f25059c;
            if (c0884f == null) {
                return true;
            }
            return ((Boolean) c0884f.d()).booleanValue();
        }

        @Override // androidx.media3.exoplayer.g1
        public void disable() {
            ((C0884f) AbstractC0879a.e(this.f25059c)).e(new Runnable() { // from class: androidx.media3.exoplayer.m
                @Override // java.lang.Runnable
                public final void run() {
                    C1838l.b.e(this.f25072q);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.l$c */
    static final class c implements g1 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final RouteDiscoveryPreference f25061e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MediaRouter2 f25062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MediaRouter2$RouteCallback f25063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private MediaRouter2$ControllerCallback f25064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C0884f f25065d;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.l$c$a */
        class a extends MediaRouter2$RouteCallback {
            a() {
            }
        }

        /* JADX INFO: renamed from: androidx.media3.exoplayer.l$c$b */
        class b extends MediaRouter2$ControllerCallback {
            b() {
            }

            public void onControllerUpdated(MediaRouter2.RoutingController routingController) {
                c.this.f25065d.g(Boolean.valueOf(c.j(c.this.f25062a)));
            }
        }

        static {
            AbstractC0977n.a();
            f25061e = AbstractC0968e.a(AbstractC1937u.F(), false).build();
        }

        private c() {
        }

        public static /* synthetic */ void c(c cVar) {
            L1.s.a(AbstractC0879a.e(cVar.f25062a)).unregisterControllerCallback(L1.t.a(AbstractC0879a.e(cVar.f25064c)));
            cVar.f25064c = null;
            cVar.f25062a.unregisterRouteCallback(L1.v.a(AbstractC0879a.e(cVar.f25063b)));
        }

        public static /* synthetic */ void e(c cVar, Context context) {
            AbstractC0879a.e(cVar.f25065d);
            cVar.f25062a = MediaRouter2.getInstance(context);
            cVar.f25063b = cVar.new a();
            final C0884f c0884f = cVar.f25065d;
            Objects.requireNonNull(c0884f);
            Executor executor = new Executor() { // from class: L1.w
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    c0884f.e(runnable);
                }
            };
            cVar.f25062a.registerRouteCallback(executor, cVar.f25063b, f25061e);
            b bVar = cVar.new b();
            cVar.f25064c = bVar;
            cVar.f25062a.registerControllerCallback(executor, bVar);
            cVar.f25065d.g(Boolean.valueOf(j(cVar.f25062a)));
        }

        private static boolean i(MediaRoute2Info mediaRoute2Info, int i10, boolean z10) {
            int suitabilityStatus = mediaRoute2Info.getSuitabilityStatus();
            if (suitabilityStatus == 1) {
                return (i10 == 1 || i10 == 2) && z10;
            }
            return suitabilityStatus == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean j(MediaRouter2 mediaRouter2) {
            int transferReason = L1.s.a(AbstractC0879a.e(mediaRouter2)).getSystemController().getRoutingSessionInfo().getTransferReason();
            boolean zWasTransferInitiatedBySelf = mediaRouter2.getSystemController().wasTransferInitiatedBySelf();
            Iterator it = mediaRouter2.getSystemController().getSelectedRoutes().iterator();
            while (it.hasNext()) {
                if (i(AbstractC0975l.a(it.next()), transferReason, zWasTransferInitiatedBySelf)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.g1
        public void a(final g1.a aVar, final Context context, Looper looper, Looper looper2, InterfaceC0887i interfaceC0887i) {
            C0884f c0884f = new C0884f(Boolean.TRUE, looper2, looper, interfaceC0887i, new C0884f.a() { // from class: androidx.media3.exoplayer.q
                @Override // G1.C0884f.a
                public final void a(Object obj, Object obj2) {
                    aVar.a(((Boolean) obj2).booleanValue());
                }
            });
            this.f25065d = c0884f;
            c0884f.e(new Runnable() { // from class: androidx.media3.exoplayer.r
                @Override // java.lang.Runnable
                public final void run() {
                    C1838l.c.e(this.f25192q, context);
                }
            });
        }

        @Override // androidx.media3.exoplayer.g1
        public boolean b() {
            C0884f c0884f = this.f25065d;
            if (c0884f == null) {
                return true;
            }
            return ((Boolean) c0884f.d()).booleanValue();
        }

        @Override // androidx.media3.exoplayer.g1
        public void disable() {
            ((C0884f) AbstractC0879a.i(this.f25065d)).e(new Runnable() { // from class: androidx.media3.exoplayer.p
                @Override // java.lang.Runnable
                public final void run() {
                    C1838l.c.c(this.f25174q);
                }
            });
        }
    }

    public C1838l() {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f25056a = new c();
        } else {
            this.f25056a = new b();
        }
    }

    @Override // androidx.media3.exoplayer.g1
    public void a(g1.a aVar, Context context, Looper looper, Looper looper2, InterfaceC0887i interfaceC0887i) {
        g1 g1Var = this.f25056a;
        if (g1Var != null) {
            g1Var.a(aVar, context, looper, looper2, interfaceC0887i);
        }
    }

    @Override // androidx.media3.exoplayer.g1
    public boolean b() {
        g1 g1Var = this.f25056a;
        return g1Var == null || g1Var.b();
    }

    @Override // androidx.media3.exoplayer.g1
    public void disable() {
        g1 g1Var = this.f25056a;
        if (g1Var != null) {
            g1Var.disable();
        }
    }
}
