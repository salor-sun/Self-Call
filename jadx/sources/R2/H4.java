package R2;

import D1.C0720b;
import D1.C0733o;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import R2.H4.a;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
class H4 extends S2.n.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f14256z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C1309g f14257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final D3 f14258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final S2.q f14259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g f14260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final e f14261j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final S2.n f14262k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final h f14263l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ComponentName f14264m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private S2.x f14265n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f14266o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile long f14267p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.google.common.util.concurrent.h f14268q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f14269r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Bundle f14270s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private AbstractC1937u f14271t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AbstractC1937u f14272u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private P6 f14273v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private D1.N.b f14274w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private D1.L f14275x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private D1.N.b f14276y;

    class c extends S2.x {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Handler f14283f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ I6 f14284g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f14285h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i10, int i11, int i12, String str, Handler handler, I6 i13, int i14) {
            super(i10, i11, i12, str);
            this.f14283f = handler;
            this.f14284g = i13;
            this.f14285h = i14;
        }

        public static /* synthetic */ void e(I6 i10, int i11, int i12) {
            if (i10.M0(26) || i10.M0(34)) {
                if (i11 == -100) {
                    if (i10.M0(34)) {
                        i10.r(true, i12);
                        return;
                    } else {
                        i10.Q(true);
                        return;
                    }
                }
                if (i11 == -1) {
                    if (i10.M0(34)) {
                        i10.K(i12);
                        return;
                    } else {
                        i10.y();
                        return;
                    }
                }
                if (i11 == 1) {
                    if (i10.M0(34)) {
                        i10.A(i12);
                        return;
                    } else {
                        i10.T();
                        return;
                    }
                }
                if (i11 == 100) {
                    if (i10.M0(34)) {
                        i10.r(false, i12);
                        return;
                    } else {
                        i10.Q(false);
                        return;
                    }
                }
                if (i11 != 101) {
                    AbstractC0899v.i("VolumeProviderCompat", "onAdjustVolume: Ignoring unknown direction: " + i11);
                    return;
                }
                if (i10.M0(34)) {
                    i10.r(!i10.g1(), i12);
                } else {
                    i10.Q(!i10.g1());
                }
            }
        }

        public static /* synthetic */ void f(I6 i10, int i11, int i12) {
            if (i10.M0(25) || i10.M0(33)) {
                if (i10.M0(33)) {
                    i10.j0(i11, i12);
                } else {
                    i10.D0(i11);
                }
            }
        }

        @Override // S2.x
        public void b(final int i10) {
            Handler handler = this.f14283f;
            final I6 i11 = this.f14284g;
            final int i12 = this.f14285h;
            G1.Y.f1(handler, new Runnable() { // from class: R2.K4
                @Override // java.lang.Runnable
                public final void run() {
                    H4.c.e(i11, i10, i12);
                }
            });
        }

        @Override // S2.x
        public void c(final int i10) {
            Handler handler = this.f14283f;
            final I6 i11 = this.f14284g;
            final int i12 = this.f14285h;
            G1.Y.f1(handler, new Runnable() { // from class: R2.J4
                @Override // java.lang.Runnable
                public final void run() {
                    H4.c.f(i11, i10, i12);
                }
            });
        }
    }

    private static final class d {
        public static void a(S2.n nVar, ComponentName componentName) {
            try {
                ((MediaSession) AbstractC0879a.e(nVar.d())).setMediaButtonBroadcastReceiver(componentName);
            } catch (IllegalArgumentException e10) {
                if (!Build.MANUFACTURER.equals("motorola")) {
                    throw e10;
                }
                AbstractC0899v.e("MediaSessionLegacyStub", "caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details.", e10);
            }
        }
    }

    private static class e extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1309g f14286a;

        public e(Looper looper, C1309g c1309g) {
            super(looper);
            this.f14286a = c1309g;
        }

        public void a(C1281c3.g gVar, long j10) {
            removeMessages(1001, gVar);
            sendMessageDelayed(obtainMessage(1001, gVar), j10);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C1281c3.g gVar = (C1281c3.g) message.obj;
            if (this.f14286a.p(gVar)) {
                ((C1281c3.f) AbstractC0879a.i(gVar.c())).f(0);
                this.f14286a.t(gVar);
            }
        }
    }

    private static final class f implements C1281c3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final S2.q.b f14287a;

        public f(S2.q.b bVar) {
            this.f14287a = bVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != f.class) {
                return false;
            }
            return Objects.equals(this.f14287a, ((f) obj).f14287a);
        }

        public int hashCode() {
            return p073f1.c.b(this.f14287a);
        }
    }

    private final class h extends BroadcastReceiver {
        private h() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            KeyEvent keyEvent;
            if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null) {
                H4.this.f14262k.b().c(keyEvent);
            }
        }

        /* synthetic */ h(H4 h10, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface i {
        void a(C1281c3.g gVar);
    }

    static {
        f14256z = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    public H4(D3 d10, Uri uri, Handler handler, Bundle bundle, boolean z10, AbstractC1937u abstractC1937u, AbstractC1937u abstractC1937u2, P6 p10, D1.N.b bVar, Bundle bundle2) {
        ComponentName componentNameF0;
        boolean z11;
        PendingIntent foregroundService;
        this.f14258g = d10;
        this.f14266o = z10;
        this.f14271t = abstractC1937u;
        this.f14272u = abstractC1937u2;
        this.f14273v = p10;
        this.f14274w = bVar;
        this.f14270s = new Bundle(bundle2);
        Context contextA0 = d10.a0();
        this.f14259h = S2.q.a(contextA0);
        this.f14260i = new g();
        C1309g c1309g = new C1309g(d10);
        this.f14257f = c1309g;
        this.f14267p = 300000L;
        this.f14261j = new e(d10.X().getLooper(), c1309g);
        if (!abstractC1937u2.isEmpty()) {
            Z0();
        }
        ComponentName componentNameN0 = N0(contextA0);
        this.f14264m = componentNameN0;
        if (componentNameN0 == null || Build.VERSION.SDK_INT < 31) {
            componentNameF0 = F0(contextA0, "androidx.media3.session.MediaLibraryService");
            componentNameF0 = componentNameF0 == null ? F0(contextA0, "androidx.media3.session.MediaSessionService") : componentNameF0;
            z11 = (componentNameF0 == null || componentNameF0.equals(componentNameN0)) ? false : true;
        } else {
            z11 = false;
            componentNameF0 = componentNameN0;
        }
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        a aVar = null;
        if (componentNameF0 == null) {
            h hVar = new h(this, aVar);
            this.f14263l = hVar;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            intentFilter.addDataScheme((String) G1.Y.l(uri.getScheme()));
            G1.Y.i1(contextA0, hVar, intentFilter);
            intent.setPackage(contextA0.getPackageName());
            foregroundService = PendingIntent.getBroadcast(contextA0, 0, intent, f14256z);
            componentNameF0 = new ComponentName(contextA0, contextA0.getClass());
        } else {
            intent.setComponent(componentNameF0);
            foregroundService = z11 ? Build.VERSION.SDK_INT >= 26 ? PendingIntent.getForegroundService(contextA0, 0, intent, f14256z) : PendingIntent.getService(contextA0, 0, intent, f14256z) : PendingIntent.getBroadcast(contextA0, 0, intent, f14256z);
            this.f14263l = null;
        }
        String strJoin = TextUtils.join(".", new String[]{"androidx.media3.session.id", d10.c0()});
        int i10 = Build.VERSION.SDK_INT;
        S2.n nVar = new S2.n(contextA0, strJoin, i10 >= 31 ? null : componentNameF0, i10 < 31 ? foregroundService : null, bundle);
        this.f14262k = nVar;
        if (i10 >= 31 && componentNameN0 != null) {
            d.a(nVar, componentNameN0);
        }
        PendingIntent pendingIntentK0 = d10.k0();
        if (pendingIntentK0 != null) {
            nVar.w(pendingIntentK0);
        }
        nVar.k(this, handler);
    }

    private void A0(final O6 o10, final int i10, final i iVar, final S2.q.b bVar) {
        if (bVar != null) {
            G1.Y.f1(this.f14258g.X(), new Runnable() { // from class: R2.w4
                @Override // java.lang.Runnable
                public final void run() {
                    H4.a0(this.f15344q, o10, i10, bVar, iVar);
                }
            });
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("RemoteUserInfo is null, ignoring command=");
        Object objValueOf = o10;
        if (o10 == null) {
            objValueOf = Integer.valueOf(i10);
        }
        sb2.append(objValueOf);
        AbstractC0899v.b("MediaSessionLegacyStub", sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String B0(Throwable th) {
        return "Failed to load bitmap: " + th.getMessage();
    }

    public static /* synthetic */ void F(H4 h10, I6 i10) {
        h10.f14262k.p(h10.v0(i10));
        h10.f14260i.M(i10.Z().c(17) ? i10.S() : D1.V.f2983a);
    }

    private static ComponentName F0(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    public static /* synthetic */ void G(i iVar, C1281c3.g gVar) {
        try {
            iVar.a(gVar);
        } catch (RemoteException e10) {
            AbstractC0899v.j("MediaSessionLegacyStub", "Exception in " + gVar, e10);
        }
    }

    public static /* synthetic */ void I(H4 h10, S2.l lVar, C1281c3.g gVar) {
        h10.getClass();
        String strG = lVar.g();
        if (TextUtils.isEmpty(strG)) {
            AbstractC0899v.i("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
            return;
        }
        I6 i6J0 = h10.f14258g.j0();
        if (!i6J0.M0(17)) {
            AbstractC0899v.i("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
            return;
        }
        D1.V vS = i6J0.S();
        D1.V.d dVar = new D1.V.d();
        for (int i10 = 0; i10 < vS.t(); i10++) {
            if (TextUtils.equals(vS.r(i10, dVar).f3021c.f2668a, strG)) {
                i6J0.C(i10);
                return;
            }
        }
    }

    private void I0(final D1.A a10, final boolean z10) {
        x0(31, new i() { // from class: R2.u4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                H4 h10 = this.f15274a;
                com.google.common.util.concurrent.i.a(h10.f14258g.H0(gVar, AbstractC1937u.G(a10), -1, -9223372036854775807L), h10.new a(gVar, z10), com.google.common.util.concurrent.r.a());
            }
        }, this.f14262k.c(), false);
    }

    private void J0(final S2.l lVar, final int i10) {
        if (lVar != null) {
            if (i10 == -1 || i10 >= 0) {
                x0(20, new i() { // from class: R2.l4
                    @Override // R2.H4.i
                    public final void a(C1281c3.g gVar) {
                        H4.P(this.f15132a, lVar, i10, gVar);
                    }
                }, this.f14262k.c(), false);
            }
        }
    }

    public static /* synthetic */ void L(H4 h10, O6 o10, Bundle bundle, C1281c3.g gVar) {
        D3 d10 = h10.f14258g;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        K0(d10.y0(gVar, o10, bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean L0() {
        return this.f14274w.c(17) && this.f14258g.j0().Z().c(17);
    }

    private static ComponentName N0(Context context) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
            return new ComponentName(activityInfo.packageName, activityInfo.name);
        }
        if (listQueryBroadcastReceivers.isEmpty()) {
            return null;
        }
        throw new IllegalStateException("Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + listQueryBroadcastReceivers.size());
    }

    public static /* synthetic */ void O(H4 h10, O6 o10, Bundle bundle, ResultReceiver resultReceiver, C1281c3.g gVar) {
        D3 d10 = h10.f14258g;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        com.google.common.util.concurrent.o oVarY0 = d10.y0(gVar, o10, bundle);
        if (resultReceiver != null) {
            P0(resultReceiver, oVarY0);
        } else {
            K0(oVarY0);
        }
    }

    public static /* synthetic */ void P(H4 h10, S2.l lVar, int i10, C1281c3.g gVar) {
        h10.getClass();
        if (TextUtils.isEmpty(lVar.g())) {
            AbstractC0899v.i("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
        } else {
            com.google.common.util.concurrent.i.a(h10.f14258g.w0(gVar, AbstractC1937u.G(AbstractC1412t.u(lVar))), h10.new b(gVar, i10), com.google.common.util.concurrent.r.a());
        }
    }

    private static void P0(final ResultReceiver resultReceiver, final com.google.common.util.concurrent.o oVar) {
        oVar.l(new Runnable() { // from class: R2.x4
            @Override // java.lang.Runnable
            public final void run() {
                H4.e0(oVar, resultReceiver);
            }
        }, com.google.common.util.concurrent.r.a());
    }

    private static void R0(S2.n nVar, PendingIntent pendingIntent) {
        nVar.n(pendingIntent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void S0(S2.n nVar, S2.m mVar) {
        nVar.o(mVar);
    }

    public static /* synthetic */ void U(H4 h10, D1.O o10, C1281c3.g gVar) {
        D1.A aX0 = h10.f14258g.j0().X0();
        if (aX0 == null) {
            return;
        }
        K0(h10.f14258g.J0(gVar, aX0.f2668a, o10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V0(S2.n nVar, List list) {
        nVar.s(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W0(S2.n nVar, CharSequence charSequence) {
        if (!L0()) {
            charSequence = null;
        }
        nVar.t(charSequence);
    }

    private C1281c3.g Y0(S2.q.b bVar) {
        C1281c3.g gVarK = this.f14257f.k(bVar);
        if (gVarK == null) {
            f fVar = new f(bVar);
            C1281c3.g gVar = new C1281c3.g(bVar, 0, 0, this.f14259h.b(bVar), fVar, Bundle.EMPTY, 0);
            C1281c3.e eVarX0 = this.f14258g.x0(gVar);
            if (!eVarX0.f14956a) {
                fVar.f(0);
                return null;
            }
            this.f14257f.e(gVar.g(), gVar, eVarX0.f14957b, eVarX0.f14958c);
            this.f14258g.G0(gVar);
            gVarK = gVar;
        }
        this.f14261j.a(gVarK, this.f14267p);
        return gVarK;
    }

    private void Z0() {
        AbstractC1937u abstractC1937u = this.f14272u;
        P6 p10 = this.f14273v;
        D1.N.b bVar = this.f14276y;
        if (bVar == null) {
            bVar = this.f14274w;
        }
        AbstractC1937u abstractC1937uF = C1269b.f(C1269b.d(abstractC1937u, p10, bVar), true, true);
        this.f14271t = abstractC1937uF;
        this.f14270s.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !C1269b.a(abstractC1937uF, 2));
        this.f14270s.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true ^ C1269b.a(this.f14271t, 3));
    }

    public static /* synthetic */ void a0(H4 h10, O6 o10, int i10, S2.q.b bVar, i iVar) {
        if (h10.f14258g.t0()) {
            return;
        }
        if (!h10.f14262k.g()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Ignore incoming session command before initialization. command=");
            sb2.append(o10 == null ? Integer.valueOf(i10) : o10.f14647b);
            sb2.append(", pid=");
            sb2.append(bVar.b());
            AbstractC0899v.i("MediaSessionLegacyStub", sb2.toString());
            return;
        }
        C1281c3.g gVarY0 = h10.Y0(bVar);
        if (gVarY0 == null) {
            return;
        }
        if (o10 != null) {
            if (!h10.f14257f.s(gVarY0, o10)) {
                return;
            }
        } else if (!h10.f14257f.r(gVarY0, i10)) {
            return;
        }
        try {
            iVar.a(gVarY0);
        } catch (RemoteException e10) {
            AbstractC0899v.j("MediaSessionLegacyStub", "Exception in " + gVarY0, e10);
        }
    }

    public static /* synthetic */ void e0(com.google.common.util.concurrent.o oVar, ResultReceiver resultReceiver) {
        S6 s10;
        try {
            s10 = (S6) AbstractC0879a.f((S6) oVar.get(), "SessionResult must not be null");
        } catch (InterruptedException e10) {
            e = e10;
            AbstractC0899v.j("MediaSessionLegacyStub", "Custom command failed", e);
            s10 = new S6(-1);
        } catch (CancellationException e11) {
            AbstractC0899v.j("MediaSessionLegacyStub", "Custom command cancelled", e11);
            s10 = new S6(1);
        } catch (ExecutionException e12) {
            e = e12;
            AbstractC0899v.j("MediaSessionLegacyStub", "Custom command failed", e);
            s10 = new S6(-1);
        }
        resultReceiver.send(s10.f14738a, s10.f14739b);
    }

    public static /* synthetic */ void f0(H4 h10, int i10, S2.q.b bVar, final i iVar, boolean z10) {
        if (h10.f14258g.t0()) {
            return;
        }
        if (!h10.f14262k.g()) {
            AbstractC0899v.i("MediaSessionLegacyStub", "Ignore incoming player command before initialization. command=" + i10 + ", pid=" + bVar.b());
            return;
        }
        final C1281c3.g gVarY0 = h10.Y0(bVar);
        if (gVarY0 == null) {
            return;
        }
        if (!h10.f14257f.q(gVarY0, i10)) {
            if (i10 != 1 || h10.f14258g.j0().a0()) {
                return;
            }
            AbstractC0899v.i("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
            return;
        }
        if (h10.f14258g.E0(gVarY0, i10) != 0) {
            return;
        }
        h10.f14258g.L(gVarY0, new Runnable() { // from class: R2.v4
            @Override // java.lang.Runnable
            public final void run() {
                H4.G(iVar, gVarY0);
            }
        }).run();
        if (z10) {
            h10.f14258g.F0(gVarY0, new D1.N.b.a().a(i10).f());
        }
    }

    private static long t0(int i10, boolean z10) {
        if (i10 == 1) {
            return z10 ? 516L : 514L;
        }
        if (i10 == 2) {
            return 16384L;
        }
        if (i10 == 3) {
            return 1L;
        }
        if (i10 == 31) {
            return 240640L;
        }
        switch (i10) {
            case 5:
                return 256L;
            case 6:
            case 7:
                return 16L;
            case 8:
            case 9:
                return 32L;
            case 10:
                return 4096L;
            case 11:
                return 8L;
            case 12:
                return 64L;
            case 13:
                return 4194304L;
            case 14:
                return 2621440L;
            case 15:
                return 262144L;
            default:
                return 0L;
        }
    }

    private static D1.A u0(String str, Uri uri, String str2, Bundle bundle) {
        D1.A.c cVar = new D1.A.c();
        if (str == null) {
            str = "";
        }
        return cVar.c(str).e(new D1.A.i.a().f(uri).g(str2).e(bundle).d()).a();
    }

    private S2.v v0(I6 i10) {
        D1.L lG = this.f14275x;
        if (lG == null) {
            lG = i10.G();
        }
        boolean z10 = i10.M0(16) && !i10.Q0();
        boolean z11 = lG != null || G1.Y.s1(i10, this.f14266o);
        int iN = lG != null ? 7 : AbstractC1412t.N(i10, z11);
        D1.N.b bVarZ = i10.Z();
        D1.N.b bVar = this.f14276y;
        D1.N.b bVarF = bVar != null ? G6.f(bVar, bVarZ) : G6.f(this.f14274w, bVarZ);
        long jT0 = 128;
        for (int i11 = 0; i11 < bVarF.g(); i11++) {
            jT0 |= t0(bVarF.f(i11), z11);
        }
        if (!this.f14272u.isEmpty() && !this.f14270s.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS")) {
            jT0 &= -17;
        }
        if (!this.f14272u.isEmpty() && !this.f14270s.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
            jT0 &= -33;
        }
        if (!z10) {
            jT0 &= -257;
        }
        long jQ = i10.M0(17) ? AbstractC1412t.Q(i10.w0()) : -1L;
        float f10 = i10.e().f2942a;
        float f11 = (i10.v0() && z10) ? f10 : 0.0f;
        Bundle bundle = lG != null ? new Bundle(lG.f2938s) : new Bundle();
        bundle.putAll(this.f14270s);
        bundle.putFloat("EXO_SPEED", f10);
        D1.A aX0 = i10.X0();
        if (aX0 != null && !"".equals(aX0.f2668a)) {
            bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", aX0.f2668a);
        }
        long jH0 = z10 ? i10.H0() : -1L;
        long jT1 = z10 ? i10.t0() : -1L;
        D1.L l10 = lG;
        S2.v.c cVarG = new S2.v.c().h(iN, jH0, f11, SystemClock.elapsedRealtime()).c(jT0).d(jQ).e(jT1).g(bundle);
        for (int i12 = 0; i12 < this.f14271t.size(); i12++) {
            C1269b c1269b = (C1269b) this.f14271t.get(i12);
            O6 o10 = c1269b.f14879a;
            if (o10 != null && c1269b.f14887i && o10.f14646a == 0 && C1269b.j(c1269b, this.f14273v, bVarF)) {
                boolean z12 = c1269b.f14881c != 0;
                boolean z13 = c1269b.f14883e != null;
                Bundle bundle2 = (z12 || z13) ? new Bundle(o10.f14648c) : o10.f14648c;
                if (z12) {
                    bundle2.putInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", c1269b.f14881c);
                }
                if (z13) {
                    bundle2.putString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT", ((Uri) AbstractC0879a.e(c1269b.f14883e)).toString());
                }
                cVarG.a(new S2.v.d.b(o10.f14647b, c1269b.f14884f, c1269b.f14882d).b(bundle2).a());
            }
        }
        if (l10 != null) {
            cVarG.f(AbstractC1412t.r(l10), l10.getMessage());
        }
        return cVarG.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static S2.x w0(I6 i10) {
        int i11;
        if (i10.i0().f3268a == 0) {
            return null;
        }
        D1.N.b bVarZ = i10.Z();
        if (bVarZ.d(26, 34)) {
            i11 = bVarZ.d(25, 33) ? 2 : 1;
        } else {
            i11 = 0;
        }
        int i12 = i11;
        Handler handler = new Handler(i10.O0());
        int iA1 = i10.a1();
        C0733o c0733oI0 = i10.i0();
        return new c(i12, c0733oI0.f3270c, iA1, c0733oI0.f3271d, handler, i10, 1);
    }

    private void x0(final int i10, final i iVar, final S2.q.b bVar, final boolean z10) {
        if (this.f14258g.t0()) {
            return;
        }
        if (bVar != null) {
            G1.Y.f1(this.f14258g.X(), new Runnable() { // from class: R2.e4
                @Override // java.lang.Runnable
                public final void run() {
                    H4.f0(this.f15007q, i10, bVar, iVar, z10);
                }
            });
            return;
        }
        AbstractC0899v.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i10);
    }

    private void y0(int i10, i iVar) {
        A0(null, i10, iVar, this.f14262k.c());
    }

    private void z0(O6 o10, i iVar) {
        A0(o10, 0, iVar, this.f14262k.c());
    }

    @Override // S2.n.b
    public void A() {
        if (this.f14258g.j0().M0(7)) {
            x0(7, new i() { // from class: R2.m4
                @Override // R2.H4.i
                public final void a(C1281c3.g gVar) {
                    this.f15174a.f14258g.j0().F();
                }
            }, this.f14262k.c(), true);
        } else {
            x0(6, new i() { // from class: R2.n4
                @Override // R2.H4.i
                public final void a(C1281c3.g gVar) {
                    this.f15185a.f14258g.j0().u();
                }
            }, this.f14262k.c(), true);
        }
    }

    @Override // S2.n.b
    public void B(final long j10) {
        if (j10 < 0) {
            return;
        }
        x0(10, new i() { // from class: R2.i4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                this.f15079a.f14258g.j0().n0((int) j10);
            }
        }, this.f14262k.c(), true);
    }

    @Override // S2.n.b
    public void C() {
        x0(3, new i() { // from class: R2.t4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                this.f15265a.f14258g.j0().stop();
            }
        }, this.f14262k.c(), true);
    }

    public C1309g C0() {
        return this.f14257f;
    }

    public C1281c3.f D0() {
        return this.f14260i;
    }

    public C1281c3.e E0(C1281c3 c1281c3) {
        return new C1281c3.e.a(c1281c3).c(this.f14273v).b(this.f14274w).d(this.f14271t).e(this.f14272u).a();
    }

    public S2.n G0() {
        return this.f14262k;
    }

    void H0(S2.q.b bVar) {
        x0(1, new i() { // from class: R2.h4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                H4 h10 = this.f15069a;
                G1.Y.B0(h10.f14258g.j0(), h10.f14258g.S0());
            }
        }, bVar, true);
    }

    void M0(I6 i10) {
        int i11 = i10.M0(20) ? 4 : 0;
        if (this.f14269r != i11) {
            this.f14269r = i11;
            this.f14262k.m(i11);
        }
    }

    public void O0() {
        if (Build.VERSION.SDK_INT < 31) {
            if (this.f14264m == null) {
                R0(this.f14262k, null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", this.f14258g.n0());
                intent.setComponent(this.f14264m);
                R0(this.f14262k, PendingIntent.getBroadcast(this.f14258g.a0(), 0, intent, f14256z));
            }
        }
        if (this.f14263l != null) {
            this.f14258g.a0().unregisterReceiver(this.f14263l);
        }
        this.f14262k.h();
    }

    public void Q0(P6 p10, D1.N.b bVar) {
        if (this.f14275x != null) {
            return;
        }
        boolean z10 = this.f14274w.c(17) != bVar.c(17);
        this.f14273v = p10;
        this.f14274w = bVar;
        if (!this.f14272u.isEmpty()) {
            boolean z11 = this.f14270s.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
            boolean z12 = this.f14270s.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
            Z0();
            if (this.f14270s.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) != z11 || this.f14270s.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) != z12) {
                G0().l(this.f14270s);
            }
        }
        if (z10) {
            b1(this.f14258g.j0());
        } else {
            a1(this.f14258g.j0());
        }
    }

    public void T0(AbstractC1937u abstractC1937u) {
        this.f14271t = abstractC1937u;
    }

    public void U0(AbstractC1937u abstractC1937u) {
        this.f14272u = abstractC1937u;
        boolean z10 = this.f14270s.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z11 = this.f14270s.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        Z0();
        if (this.f14270s.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) == z10 && this.f14270s.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) == z11) {
            return;
        }
        G0().l(this.f14270s);
    }

    public void X0() {
        this.f14262k.j(true);
    }

    public void a1(final I6 i10) {
        G1.Y.f1(this.f14258g.X(), new Runnable() { // from class: R2.o4
            @Override // java.lang.Runnable
            public final void run() {
                H4 h10 = this.f15206q;
                h10.f14262k.p(h10.v0(i10));
            }
        });
    }

    @Override // S2.n.b
    public void b(S2.l lVar) {
        J0(lVar, -1);
    }

    public void b1(final I6 i10) {
        G1.Y.f1(this.f14258g.X(), new Runnable() { // from class: R2.A4
            @Override // java.lang.Runnable
            public final void run() {
                H4.F(this.f14102q, i10);
            }
        });
    }

    @Override // S2.n.b
    public void c(S2.l lVar, int i10) {
        J0(lVar, i10);
    }

    @Override // S2.n.b
    public void d(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        AbstractC0879a.i(str);
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            resultReceiver.send(0, this.f14258g.m0().k());
        } else {
            final O6 o10 = new O6(str, Bundle.EMPTY);
            z0(o10, new i() { // from class: R2.r4
                @Override // R2.H4.i
                public final void a(C1281c3.g gVar) {
                    H4.O(this.f15237a, o10, bundle, resultReceiver, gVar);
                }
            });
        }
    }

    @Override // S2.n.b
    public void e(String str, final Bundle bundle) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        final O6 o10 = new O6(str, Bundle.EMPTY);
        z0(o10, new i() { // from class: R2.j4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                H4.L(this.f15096a, o10, bundle, gVar);
            }
        });
    }

    @Override // S2.n.b
    public void f() {
        x0(12, new i() { // from class: R2.B4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                this.f14115a.f14258g.j0().E0();
            }
        }, this.f14262k.c(), true);
    }

    @Override // S2.n.b
    public boolean g(Intent intent) {
        return this.f14258g.B0(new C1281c3.g((S2.q.b) AbstractC0879a.e(this.f14262k.c()), 0, 0, false, null, Bundle.EMPTY, 0), intent);
    }

    @Override // S2.n.b
    public void h() {
        x0(1, new i() { // from class: R2.f4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                G1.Y.z0(this.f15024a.f14258g.j0());
            }
        }, this.f14262k.c(), true);
    }

    @Override // S2.n.b
    public void i() {
        x0(1, new i() { // from class: R2.E4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                this.f14214a.f14258g.p0(gVar, true);
            }
        }, this.f14262k.c(), false);
    }

    @Override // S2.n.b
    public void j(String str, Bundle bundle) {
        I0(u0(str, null, null, bundle), true);
    }

    @Override // S2.n.b
    public void k(String str, Bundle bundle) {
        I0(u0(null, null, str, bundle), true);
    }

    @Override // S2.n.b
    public void l(Uri uri, Bundle bundle) {
        I0(u0(null, uri, null, bundle), true);
    }

    @Override // S2.n.b
    public void m() {
        x0(2, new i() { // from class: R2.s4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                this.f15253a.f14258g.j0().g();
            }
        }, this.f14262k.c(), true);
    }

    @Override // S2.n.b
    public void n(String str, Bundle bundle) {
        I0(u0(str, null, null, bundle), false);
    }

    @Override // S2.n.b
    public void o(String str, Bundle bundle) {
        I0(u0(null, null, str, bundle), false);
    }

    @Override // S2.n.b
    public void p(Uri uri, Bundle bundle) {
        I0(u0(null, uri, null, bundle), false);
    }

    @Override // S2.n.b
    public void q(final S2.l lVar) {
        if (lVar == null) {
            return;
        }
        x0(20, new i() { // from class: R2.C4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                H4.I(this.f14131a, lVar, gVar);
            }
        }, this.f14262k.c(), true);
    }

    @Override // S2.n.b
    public void r() {
        x0(11, new i() { // from class: R2.q4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                this.f15226a.f14258g.j0().F0();
            }
        }, this.f14262k.c(), true);
    }

    @Override // S2.n.b
    public void s(final long j10) {
        x0(5, new i() { // from class: R2.D4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                this.f14190a.f14258g.j0().l(j10);
            }
        }, this.f14262k.c(), true);
    }

    @Override // S2.n.b
    public void u(final float f10) {
        if (f10 <= 0.0f) {
            return;
        }
        x0(13, new i() { // from class: R2.g4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                this.f15047a.f14258g.j0().h(f10);
            }
        }, this.f14262k.c(), true);
    }

    @Override // S2.n.b
    public void v(S2.w wVar) {
        w(wVar, null);
    }

    @Override // S2.n.b
    public void w(S2.w wVar, Bundle bundle) {
        final D1.O oR = AbstractC1412t.R(wVar);
        if (oR != null) {
            y0(40010, new i() { // from class: R2.k4
                @Override // R2.H4.i
                public final void a(C1281c3.g gVar) {
                    H4.U(this.f15115a, oR, gVar);
                }
            });
            return;
        }
        AbstractC0899v.i("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + wVar);
    }

    @Override // S2.n.b
    public void x(final int i10) {
        x0(15, new i() { // from class: R2.p4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                this.f15213a.f14258g.j0().j(AbstractC1412t.T(i10));
            }
        }, this.f14262k.c(), true);
    }

    @Override // S2.n.b
    public void y(final int i10) {
        x0(14, new i() { // from class: R2.F4
            @Override // R2.H4.i
            public final void a(C1281c3.g gVar) {
                this.f14226a.f14258g.j0().b0(AbstractC1412t.Y(i10));
            }
        }, this.f14262k.c(), true);
    }

    @Override // S2.n.b
    public void z() {
        if (this.f14258g.j0().M0(9)) {
            x0(9, new i() { // from class: R2.y4
                @Override // R2.H4.i
                public final void a(C1281c3.g gVar) {
                    this.f15375a.f14258g.j0().V();
                }
            }, this.f14262k.c(), true);
        } else {
            x0(8, new i() { // from class: R2.z4
                @Override // R2.H4.i
                public final void a(C1281c3.g gVar) {
                    this.f15391a.f14258g.j0().I();
                }
            }, this.f14262k.c(), true);
        }
    }

    class a implements com.google.common.util.concurrent.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1281c3.g f14277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f14278b;

        a(C1281c3.g gVar, boolean z10) {
            this.f14277a = gVar;
            this.f14278b = z10;
        }

        public static /* synthetic */ void c(a aVar, C1281c3.i iVar, boolean z10, C1281c3.g gVar) {
            I6 i6J0 = H4.this.f14258g.j0();
            G6.i(i6J0, iVar);
            int iC = i6J0.c();
            if (iC == 1) {
                i6J0.i1();
            } else if (iC == 4) {
                i6J0.j1();
            }
            if (z10) {
                i6J0.h1();
            }
            H4.this.f14258g.F0(gVar, new D1.N.b.a().c(31, 2).e(1, z10).f());
        }

        @Override // com.google.common.util.concurrent.h
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(final C1281c3.i iVar) {
            Handler handlerX = H4.this.f14258g.X();
            D3 d10 = H4.this.f14258g;
            final C1281c3.g gVar = this.f14277a;
            final boolean z10 = this.f14278b;
            G1.Y.f1(handlerX, d10.L(gVar, new Runnable() { // from class: R2.G4
                @Override // java.lang.Runnable
                public final void run() {
                    H4.a.c(this.f14240q, iVar, z10, gVar);
                }
            }));
        }

        @Override // com.google.common.util.concurrent.h
        public void a(Throwable th) {
        }
    }

    class b implements com.google.common.util.concurrent.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1281c3.g f14280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f14281b;

        b(C1281c3.g gVar, int i10) {
            this.f14280a = gVar;
            this.f14281b = i10;
        }

        public static /* synthetic */ void c(b bVar, int i10, List list, C1281c3.g gVar) {
            if (i10 == -1) {
                H4.this.f14258g.j0().z0(list);
            } else {
                H4.this.f14258g.j0().r0(i10, list);
            }
            H4.this.f14258g.F0(gVar, new D1.N.b.a().a(20).f());
        }

        @Override // com.google.common.util.concurrent.h
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(final List list) {
            Handler handlerX = H4.this.f14258g.X();
            D3 d10 = H4.this.f14258g;
            final C1281c3.g gVar = this.f14280a;
            final int i10 = this.f14281b;
            G1.Y.f1(handlerX, d10.L(gVar, new Runnable() { // from class: R2.I4
                @Override // java.lang.Runnable
                public final void run() {
                    H4.b.c(this.f14412q, i10, list, gVar);
                }
            }));
        }

        @Override // com.google.common.util.concurrent.h
        public void a(Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class g implements C1281c3.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Uri f14290c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private D1.G f14288a = D1.G.f2813K;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f14289b = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f14291d = -9223372036854775807L;

        class a implements com.google.common.util.concurrent.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ D1.G f14293a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f14294b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Uri f14295c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f14296d;

            a(D1.G g10, String str, Uri uri, long j10) {
                this.f14293a = g10;
                this.f14294b = str;
                this.f14295c = uri;
                this.f14296d = j10;
            }

            @Override // com.google.common.util.concurrent.h
            public void a(Throwable th) {
                if (this != H4.this.f14268q) {
                    return;
                }
                AbstractC0899v.i("MediaSessionLegacyStub", H4.B0(th));
            }

            @Override // com.google.common.util.concurrent.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(Bitmap bitmap) {
                if (this != H4.this.f14268q) {
                    return;
                }
                H4.S0(H4.this.f14262k, AbstractC1412t.E(this.f14293a, this.f14294b, this.f14295c, this.f14296d, bitmap));
                H4.this.f14258g.C0();
            }
        }

        public g() {
        }

        public static /* synthetic */ void H(g gVar, AtomicInteger atomicInteger, List list, List list2) {
            gVar.getClass();
            if (atomicInteger.incrementAndGet() == list.size()) {
                gVar.J(list2, list);
            }
        }

        private void J(List list, List list2) {
            Bitmap bitmap;
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                com.google.common.util.concurrent.o oVar = (com.google.common.util.concurrent.o) list.get(i10);
                if (oVar != null) {
                    try {
                        bitmap = (Bitmap) com.google.common.util.concurrent.i.b(oVar);
                    } catch (CancellationException | ExecutionException e10) {
                        AbstractC0899v.c("MediaSessionLegacyStub", "Failed to get bitmap", e10);
                        bitmap = null;
                    }
                } else {
                    bitmap = null;
                }
                arrayList.add(AbstractC1412t.P((D1.A) list2.get(i10), i10, bitmap));
            }
            H4.V0(H4.this.f14262k, arrayList);
        }

        private void L() {
            D1.G g10;
            Uri uri;
            g gVar;
            Bitmap bitmap;
            Uri uri2;
            I6 i6J0 = H4.this.f14258g.j0();
            D1.A aX0 = i6J0.X0();
            D1.G gC1 = i6J0.c1();
            long jB1 = i6J0.f1() ? -9223372036854775807L : i6J0.b1();
            String str = aX0 != null ? aX0.f2668a : "";
            Uri uri3 = (aX0 == null || (uri2 = aX0.f2675h.f2784a) == null) ? null : uri2;
            if (Objects.equals(this.f14288a, gC1) && Objects.equals(this.f14289b, str) && Objects.equals(this.f14290c, uri3) && this.f14291d == jB1) {
                return;
            }
            this.f14289b = str;
            this.f14290c = uri3;
            this.f14288a = gC1;
            this.f14291d = jB1;
            com.google.common.util.concurrent.o oVarA = H4.this.f14258g.Y().a(gC1);
            if (oVarA != null) {
                H4.this.f14268q = null;
                if (oVarA.isDone()) {
                    try {
                        Uri uri4 = uri3;
                        g10 = gC1;
                        uri = uri4;
                        gVar = this;
                        bitmap = (Bitmap) com.google.common.util.concurrent.i.b(oVarA);
                    } catch (CancellationException | ExecutionException e10) {
                        AbstractC0899v.i("MediaSessionLegacyStub", H4.B0(e10));
                        Uri uri5 = uri3;
                        g10 = gC1;
                        uri = uri5;
                        gVar = this;
                        bitmap = null;
                    }
                } else {
                    H4 h10 = H4.this;
                    Uri uri6 = uri3;
                    g10 = gC1;
                    a aVar = new a(g10, str, uri6, jB1);
                    gVar = this;
                    str = str;
                    uri = uri6;
                    jB1 = jB1;
                    h10.f14268q = aVar;
                    com.google.common.util.concurrent.h hVar = H4.this.f14268q;
                    Handler handlerX = H4.this.f14258g.X();
                    Objects.requireNonNull(handlerX);
                    com.google.common.util.concurrent.i.a(oVarA, hVar, new N1.V(handlerX));
                    bitmap = null;
                }
            } else {
                Uri uri7 = uri3;
                g10 = gC1;
                uri = uri7;
                gVar = this;
                bitmap = null;
            }
            H4.S0(H4.this.f14262k, AbstractC1412t.E(g10, str, uri, jB1, bitmap));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void M(D1.V v10) {
            if (!H4.this.L0() || v10.u()) {
                H4.V0(H4.this.f14262k, null);
                return;
            }
            final List listZ = AbstractC1412t.z(v10);
            final ArrayList arrayList = new ArrayList();
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            Runnable runnable = new Runnable() { // from class: R2.M4
                @Override // java.lang.Runnable
                public final void run() {
                    H4.g.H(this.f14566q, atomicInteger, listZ, arrayList);
                }
            };
            for (int i10 = 0; i10 < listZ.size(); i10++) {
                D1.G g10 = ((D1.A) listZ.get(i10)).f2672e;
                if (g10.f2869k == null) {
                    arrayList.add(null);
                    runnable.run();
                } else {
                    com.google.common.util.concurrent.o oVarC = H4.this.f14258g.Y().c(g10.f2869k);
                    arrayList.add(oVarC);
                    Handler handlerX = H4.this.f14258g.X();
                    Objects.requireNonNull(handlerX);
                    oVarC.l(runnable, new N1.V(handlerX));
                }
            }
        }

        @Override // R2.C1281c3.f
        public void A(int i10, C0720b c0720b) {
            if (H4.this.f14258g.j0().i0().f3268a == 0) {
                H4.this.f14262k.q(AbstractC1412t.g0(c0720b));
            }
        }

        @Override // R2.C1281c3.f
        public void D(int i10, int i11) {
            if (K()) {
                return;
            }
            H4 h10 = H4.this;
            h10.a1(h10.f14258g.j0());
        }

        @Override // R2.C1281c3.f
        public void E(int i10, D1.N.e eVar, D1.N.e eVar2, int i11) {
            if (K()) {
                return;
            }
            H4 h10 = H4.this;
            h10.a1(h10.f14258g.j0());
        }

        public boolean K() {
            return H4.this.f14275x != null;
        }

        @Override // R2.C1281c3.f
        public void a(int i10, D1.L l10) {
            if (K()) {
                return;
            }
            H4 h10 = H4.this;
            h10.a1(h10.f14258g.j0());
        }

        @Override // R2.C1281c3.f
        public void b(int i10, D1.G g10) {
            if (K()) {
                return;
            }
            L();
        }

        @Override // R2.C1281c3.f
        public void d(int i10, O6 o10, Bundle bundle) {
            H4.this.f14262k.i(o10.f14647b, bundle);
        }

        @Override // R2.C1281c3.f
        public void e(int i10, int i11) {
            H4.this.f14262k.v(AbstractC1412t.L(i11));
        }

        @Override // R2.C1281c3.f
        public void j(int i10, D1.A a10, int i11) {
            if (K()) {
                return;
            }
            L();
            if (a10 == null) {
                H4.this.f14262k.u(0);
            } else {
                H4.this.f14262k.u(AbstractC1412t.h0(a10.f2672e.f2867i));
            }
            H4 h10 = H4.this;
            h10.a1(h10.f14258g.j0());
        }

        @Override // R2.C1281c3.f
        public void k(int i10, List list) {
            H4 h10 = H4.this;
            h10.a1(h10.f14258g.j0());
        }

        @Override // R2.C1281c3.f
        public void l(int i10, D1.V v10, int i11) {
            if (K()) {
                return;
            }
            M(v10);
            L();
        }

        @Override // R2.C1281c3.f
        public void m(int i10, C0733o c0733o) {
            I6 i6J0 = H4.this.f14258g.j0();
            H4.this.f14265n = H4.w0(i6J0);
            if (H4.this.f14265n != null) {
                H4.this.f14262k.r(H4.this.f14265n);
            } else {
                H4.this.f14262k.q(AbstractC1412t.g0(i6J0.V0()));
            }
        }

        @Override // R2.C1281c3.f
        public void n(int i10, boolean z10, int i11) {
            if (K()) {
                return;
            }
            H4 h10 = H4.this;
            h10.a1(h10.f14258g.j0());
        }

        @Override // R2.C1281c3.f
        public void o(int i10, int i11, D1.L l10) {
            if (K()) {
                return;
            }
            H4 h10 = H4.this;
            h10.a1(h10.f14258g.j0());
        }

        @Override // R2.C1281c3.f
        public void p(int i10, int i11, boolean z10) {
            if (H4.this.f14265n != null) {
                S2.x xVar = H4.this.f14265n;
                if (z10) {
                    i11 = 0;
                }
                xVar.d(i11);
            }
        }

        @Override // R2.C1281c3.f
        public void r(int i10, D1.N.b bVar) {
            if (K()) {
                return;
            }
            I6 i6J0 = H4.this.f14258g.j0();
            H4.this.M0(i6J0);
            H4.this.a1(i6J0);
        }

        @Override // R2.C1281c3.f
        public void s(int i10, boolean z10) {
            H4.this.f14262k.x(AbstractC1412t.M(z10));
        }

        @Override // R2.C1281c3.f
        public void t(int i10, D1.M m10) {
            if (K()) {
                return;
            }
            H4 h10 = H4.this;
            h10.a1(h10.f14258g.j0());
        }

        @Override // R2.C1281c3.f
        public void v(int i10, R6 r10, boolean z10, boolean z11, int i11) {
            if (K()) {
                return;
            }
            H4 h10 = H4.this;
            h10.a1(h10.f14258g.j0());
        }

        @Override // R2.C1281c3.f
        public void w(int i10, boolean z10) {
            if (K()) {
                return;
            }
            H4 h10 = H4.this;
            h10.a1(h10.f14258g.j0());
        }

        @Override // R2.C1281c3.f
        public void y(int i10, I6 i11, I6 i12) {
            D1.V vY0 = i12.Y0();
            if (i11 == null || !Objects.equals(i11.Y0(), vY0)) {
                l(i10, vY0, 0);
            }
            D1.G gD1 = i12.d1();
            if (i11 == null || !Objects.equals(i11.d1(), gD1)) {
                z(i10, gD1);
            }
            D1.G gC1 = i12.c1();
            if (i11 == null || !Objects.equals(i11.c1(), gC1)) {
                b(i10, gC1);
            }
            if (i11 == null || i11.B0() != i12.B0()) {
                s(i10, i12.B0());
            }
            if (i11 == null || i11.k() != i12.k()) {
                e(i10, i12.k());
            }
            m(i10, i12.i0());
            H4.this.M0(i12);
            D1.A aX0 = i12.X0();
            if (i11 == null || !Objects.equals(i11.X0(), aX0)) {
                j(i10, aX0, 3);
            } else {
                if (K()) {
                    return;
                }
                H4.this.a1(i12);
            }
        }

        @Override // R2.C1281c3.f
        public void z(int i10, D1.G g10) {
            if (K()) {
                return;
            }
            CharSequence charSequenceL = H4.this.f14262k.b().l();
            CharSequence charSequence = g10.f2859a;
            if (TextUtils.equals(charSequenceL, charSequence)) {
                return;
            }
            H4 h10 = H4.this;
            h10.W0(h10.f14262k, charSequence);
        }

        @Override // R2.C1281c3.f
        public void f(int i10) {
        }
    }

    private static void K0(Future future) {
    }

    @Override // S2.n.b
    public void t(boolean z10) {
    }
}
