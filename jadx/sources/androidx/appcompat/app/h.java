package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C1666k;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.I;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.h0;
import androidx.appcompat.widget.r0;
import androidx.appcompat.widget.s0;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1759m0;
import androidx.core.view.AbstractC1771t;
import androidx.core.view.AbstractC1773u;
import androidx.core.view.C1755k0;
import androidx.core.view.D0;
import androidx.core.view.H;
import androidx.lifecycle.AbstractC1803k;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import p225q.f0;

/* JADX INFO: loaded from: classes.dex */
class h extends androidx.appcompat.app.f implements androidx.appcompat.view.menu.e.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final Context f20253A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    Window f20254B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private m f20255C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final androidx.appcompat.app.d f20256D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    AbstractC1655a f20257E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    MenuInflater f20258F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private CharSequence f20259G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private I f20260H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private g f20261I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private s f20262J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    androidx.appcompat.view.b f20263K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    ActionBarContextView f20264L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    PopupWindow f20265M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    Runnable f20266N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    C1755k0 f20267O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f20268P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f20269Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    ViewGroup f20270R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private TextView f20271S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private View f20272T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f20273U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f20274V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    boolean f20275W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    boolean f20276X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    boolean f20277Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    boolean f20278Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    boolean f20279a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f20280b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private r[] f20281c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private r f20282d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f20283e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f20284f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f20285g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    boolean f20286h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Configuration f20287i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f20288j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f20289k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f20290l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f20291m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private o f20292n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private o f20293o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    boolean f20294p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    int f20295q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final Runnable f20296r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f20297s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private Rect f20298t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Rect f20299u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private androidx.appcompat.app.s f20300v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private u f20301w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private OnBackInvokedDispatcher f20302x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private OnBackInvokedCallback f20303y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final Object f20304z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final f0 f20252z0 = new f0();

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private static final boolean f20249A0 = false;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private static final int[] f20250B0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private static final boolean f20251C0 = !"robolectric".equals(Build.FINGERPRINT);

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            if ((hVar.f20295q0 & 1) != 0) {
                hVar.i0(0);
            }
            h hVar2 = h.this;
            if ((hVar2.f20295q0 & 4096) != 0) {
                hVar2.i0(108);
            }
            h hVar3 = h.this;
            hVar3.f20294p0 = false;
            hVar3.f20295q0 = 0;
        }
    }

    class b implements H {
        b() {
        }

        @Override // androidx.core.view.H
        public D0 a(View view, D0 d10) {
            int iM = d10.m();
            int iF1 = h.this.f1(d10, null);
            if (iM != iF1) {
                d10 = d10.r(d10.k(), iF1, d10.l(), d10.j());
            }
            return AbstractC1735a0.Y(view, d10);
        }
    }

    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            h.this.g0();
        }
    }

    class d implements Runnable {

        class a extends AbstractC1759m0 {
            a() {
            }

            @Override // androidx.core.view.InterfaceC1757l0
            public void b(View view) {
                h.this.f20264L.setAlpha(1.0f);
                h.this.f20267O.g(null);
                h.this.f20267O = null;
            }

            @Override // androidx.core.view.AbstractC1759m0, androidx.core.view.InterfaceC1757l0
            public void c(View view) {
                h.this.f20264L.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.f20265M.showAtLocation(hVar.f20264L, 55, 0, 0);
            h.this.j0();
            if (!h.this.U0()) {
                h.this.f20264L.setAlpha(1.0f);
                h.this.f20264L.setVisibility(0);
            } else {
                h.this.f20264L.setAlpha(0.0f);
                h hVar2 = h.this;
                hVar2.f20267O = AbstractC1735a0.e(hVar2.f20264L).b(1.0f);
                h.this.f20267O.g(new a());
            }
        }
    }

    class e extends AbstractC1759m0 {
        e() {
        }

        @Override // androidx.core.view.InterfaceC1757l0
        public void b(View view) {
            h.this.f20264L.setAlpha(1.0f);
            h.this.f20267O.g(null);
            h.this.f20267O = null;
        }

        @Override // androidx.core.view.AbstractC1759m0, androidx.core.view.InterfaceC1757l0
        public void c(View view) {
            h.this.f20264L.setVisibility(0);
            if (h.this.f20264L.getParent() instanceof View) {
                AbstractC1735a0.j0((View) h.this.f20264L.getParent());
            }
        }
    }

    interface f {
        boolean a(int i10);

        View onCreatePanelView(int i10);
    }

    private final class g implements androidx.appcompat.view.menu.j.a {
        g() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
            h.this.Z(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean d(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackV0 = h.this.v0();
            if (callbackV0 == null) {
                return true;
            }
            callbackV0.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.h$h, reason: collision with other inner class name */
    class C0293h implements androidx.appcompat.view.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.appcompat.view.b.a f20312a;

        /* JADX INFO: renamed from: androidx.appcompat.app.h$h$a */
        class a extends AbstractC1759m0 {
            a() {
            }

            @Override // androidx.core.view.InterfaceC1757l0
            public void b(View view) {
                h.this.f20264L.setVisibility(8);
                h hVar = h.this;
                PopupWindow popupWindow = hVar.f20265M;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (hVar.f20264L.getParent() instanceof View) {
                    AbstractC1735a0.j0((View) h.this.f20264L.getParent());
                }
                h.this.f20264L.k();
                h.this.f20267O.g(null);
                h hVar2 = h.this;
                hVar2.f20267O = null;
                AbstractC1735a0.j0(hVar2.f20270R);
            }
        }

        public C0293h(androidx.appcompat.view.b.a aVar) {
            this.f20312a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f20312a.a(bVar);
            h hVar = h.this;
            if (hVar.f20265M != null) {
                hVar.f20254B.getDecorView().removeCallbacks(h.this.f20266N);
            }
            h hVar2 = h.this;
            if (hVar2.f20264L != null) {
                hVar2.j0();
                h hVar3 = h.this;
                hVar3.f20267O = AbstractC1735a0.e(hVar3.f20264L).b(0.0f);
                h.this.f20267O.g(new a());
            }
            h hVar4 = h.this;
            androidx.appcompat.app.d dVar = hVar4.f20256D;
            if (dVar != null) {
                dVar.q(hVar4.f20263K);
            }
            h hVar5 = h.this;
            hVar5.f20263K = null;
            AbstractC1735a0.j0(hVar5.f20270R);
            h.this.d1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f20312a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f20312a.c(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, Menu menu) {
            AbstractC1735a0.j0(h.this.f20270R);
            return this.f20312a.d(bVar, menu);
        }
    }

    static class i {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    static class j {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static p016b1.g b(Configuration configuration) {
            return p016b1.g.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(p016b1.g gVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(gVar.h()));
        }

        static void d(Configuration configuration, p016b1.g gVar) {
            configuration.setLocales(LocaleList.forLanguageTags(gVar.h()));
        }
    }

    static class k {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    static class l {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, final h hVar) {
            Objects.requireNonNull(hVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.p
                public final void onBackInvoked() {
                    hVar.D0();
                }
            };
            androidx.appcompat.app.l.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.l.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.k.a(obj2));
        }
    }

    class m extends androidx.appcompat.view.i {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private f f20315r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f20316s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f20317t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f20318u;

        m(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f20317t = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f20317t = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f20316s = true;
                callback.onContentChanged();
            } finally {
                this.f20316s = false;
            }
        }

        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f20318u = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f20318u = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f20317t) {
                return a().dispatchKeyEvent(keyEvent);
            }
            return h.this.h0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || h.this.G0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(f fVar) {
            this.f20315r = fVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            androidx.appcompat.view.f.a aVar = new androidx.appcompat.view.f.a(h.this.f20253A, callback);
            androidx.appcompat.view.b bVarX0 = h.this.X0(aVar);
            if (bVarX0 != null) {
                return aVar.e(bVarX0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f20316s) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            View viewOnCreatePanelView;
            f fVar = this.f20315r;
            return (fVar == null || (viewOnCreatePanelView = fVar.onCreatePanelView(i10)) == null) ? super.onCreatePanelView(i10) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            h.this.J0(i10);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f20318u) {
                a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                h.this.K0(i10);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i10 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.f0(true);
            }
            f fVar = this.f20315r;
            boolean zOnPreparePanel = fVar != null && fVar.a(i10);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            }
            if (eVar != null) {
                eVar.f0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i10) {
            androidx.appcompat.view.menu.e eVar;
            r rVarT0 = h.this.t0(0, true);
            if (rVarT0 == null || (eVar = rVarT0.f20337j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i10);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (h.this.B0() && i10 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i10);
        }
    }

    private class n extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f20320c;

        n(Context context) {
            super();
            this.f20320c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.h.o
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.h.o
        public int c() {
            return i.a(this.f20320c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.h.o
        public void d() {
            h.this.f();
        }
    }

    abstract class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f20322a;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                o.this.d();
            }
        }

        o() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f20322a;
            if (broadcastReceiver != null) {
                try {
                    h.this.f20253A.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f20322a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f20322a == null) {
                this.f20322a = new a();
            }
            h.this.f20253A.registerReceiver(this.f20322a, intentFilterB);
        }
    }

    private class p extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z f20325c;

        p(z zVar) {
            super();
            this.f20325c = zVar;
        }

        @Override // androidx.appcompat.app.h.o
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.h.o
        public int c() {
            return this.f20325c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.h.o
        public void d() {
            h.this.f();
        }
    }

    private class q extends ContentFrameLayout {
        public q(Context context) {
            super(context);
        }

        private boolean b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return h.this.h0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            h.this.b0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(p113i.a.b(getContext(), i10));
        }
    }

    protected static final class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20330c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f20331d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f20332e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f20333f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f20334g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f20335h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f20336i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.e f20337j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.c f20338k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f20339l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f20340m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f20341n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f20342o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f20343p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f20344q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f20345r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f20346s;

        r(int i10) {
            this.f20328a = i10;
        }

        androidx.appcompat.view.menu.k a(androidx.appcompat.view.menu.j.a aVar) {
            if (this.f20337j == null) {
                return null;
            }
            if (this.f20338k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f20339l, p099h.g.f36251j);
                this.f20338k = cVar;
                cVar.e(aVar);
                this.f20337j.b(this.f20338k);
            }
            return this.f20338k.b(this.f20334g);
        }

        public boolean b() {
            if (this.f20335h == null) {
                return false;
            }
            return this.f20336i != null || this.f20338k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f20337j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.R(this.f20338k);
            }
            this.f20337j = eVar;
            if (eVar == null || (cVar = this.f20338k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(p099h.a.f36106a, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                themeNewTheme.applyStyle(i10, true);
            }
            themeNewTheme.resolveAttribute(p099h.a.f36096D, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            } else {
                themeNewTheme.applyStyle(p099h.i.f36277b, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f20339l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(p099h.j.f36523y0);
            this.f20329b = typedArrayObtainStyledAttributes.getResourceId(p099h.j.f36286B0, 0);
            this.f20333f = typedArrayObtainStyledAttributes.getResourceId(p099h.j.f36281A0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final class s implements androidx.appcompat.view.menu.j.a {
        s() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
            androidx.appcompat.view.menu.e eVarF = eVar.F();
            boolean z11 = eVarF != eVar;
            h hVar = h.this;
            if (z11) {
                eVar = eVarF;
            }
            r rVarM0 = hVar.m0(eVar);
            if (rVarM0 != null) {
                if (!z11) {
                    h.this.c0(rVarM0, z10);
                } else {
                    h.this.Y(rVarM0.f20328a, rVarM0, eVarF);
                    h.this.c0(rVarM0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean d(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackV0;
            if (eVar != eVar.F()) {
                return true;
            }
            h hVar = h.this;
            if (!hVar.f20275W || (callbackV0 = hVar.v0()) == null || h.this.f20286h0) {
                return true;
            }
            callbackV0.onMenuOpened(108, eVar);
            return true;
        }
    }

    h(Activity activity, androidx.appcompat.app.d dVar) {
        this(activity, null, dVar, activity);
    }

    private void A0(int i10) {
        this.f20295q0 = (1 << i10) | this.f20295q0;
        if (this.f20294p0) {
            return;
        }
        AbstractC1735a0.e0(this.f20254B.getDecorView(), this.f20296r0);
        this.f20294p0 = true;
    }

    private boolean F0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        r rVarT0 = t0(i10, true);
        if (rVarT0.f20342o) {
            return false;
        }
        return P0(rVarT0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean I0(int i10, KeyEvent keyEvent) {
        boolean zP0;
        I i11;
        if (this.f20263K != null) {
            return false;
        }
        boolean zC = true;
        r rVarT0 = t0(i10, true);
        if (i10 != 0 || (i11 = this.f20260H) == null || !i11.b() || ViewConfiguration.get(this.f20253A).hasPermanentMenuKey()) {
            boolean z10 = rVarT0.f20342o;
            if (z10 || rVarT0.f20341n) {
                c0(rVarT0, true);
                zC = z10;
            } else if (rVarT0.f20340m) {
                if (rVarT0.f20345r) {
                    rVarT0.f20340m = false;
                    zP0 = P0(rVarT0, keyEvent);
                } else {
                    zP0 = true;
                }
                if (zP0) {
                    M0(rVarT0, keyEvent);
                } else {
                    zC = false;
                }
            } else {
                zC = false;
            }
        } else if (this.f20260H.f()) {
            zC = this.f20260H.c();
        } else if (this.f20286h0 || !P0(rVarT0, keyEvent)) {
            zC = false;
        } else {
            zC = this.f20260H.d();
        }
        if (zC) {
            AudioManager audioManager = (AudioManager) this.f20253A.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return zC;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return zC;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    private void M0(r rVar, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (rVar.f20342o || this.f20286h0) {
            return;
        }
        if (rVar.f20328a == 0 && (this.f20253A.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackV0 = v0();
        if (callbackV0 != null && !callbackV0.onMenuOpened(rVar.f20328a, rVar.f20337j)) {
            c0(rVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f20253A.getSystemService("window");
        if (windowManager != null && P0(rVar, keyEvent)) {
            ViewGroup viewGroup = rVar.f20334g;
            if (viewGroup != null && !rVar.f20344q) {
                View view = rVar.f20336i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                }
                rVar.f20341n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, rVar.f20331d, rVar.f20332e, 1002, 8519680, -3);
                layoutParams2.gravity = rVar.f20330c;
                layoutParams2.windowAnimations = rVar.f20333f;
                windowManager.addView(rVar.f20334g, layoutParams2);
                rVar.f20342o = true;
                if (rVar.f20328a == 0) {
                    d1();
                }
            }
            if (viewGroup == null) {
                if (!y0(rVar) || rVar.f20334g == null) {
                    return;
                }
            } else if (rVar.f20344q && viewGroup.getChildCount() > 0) {
                rVar.f20334g.removeAllViews();
            }
            if (!x0(rVar) || !rVar.b()) {
                rVar.f20344q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = rVar.f20335h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            rVar.f20334g.setBackgroundResource(rVar.f20329b);
            ViewParent parent = rVar.f20335h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(rVar.f20335h);
            }
            rVar.f20334g.addView(rVar.f20335h, layoutParams3);
            if (!rVar.f20335h.hasFocus()) {
                rVar.f20335h.requestFocus();
            }
            i10 = -2;
            rVar.f20341n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, rVar.f20331d, rVar.f20332e, 1002, 8519680, -3);
            layoutParams4.gravity = rVar.f20330c;
            layoutParams4.windowAnimations = rVar.f20333f;
            windowManager.addView(rVar.f20334g, layoutParams4);
            rVar.f20342o = true;
            if (rVar.f20328a == 0) {
                d1();
            }
        }
    }

    private boolean O0(r rVar, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((rVar.f20340m || P0(rVar, keyEvent)) && (eVar = rVar.f20337j) != null) {
            zPerformShortcut = eVar.performShortcut(i10, keyEvent, i11);
        }
        if (zPerformShortcut && (i11 & 1) == 0 && this.f20260H == null) {
            c0(rVar, true);
        }
        return zPerformShortcut;
    }

    private boolean P0(r rVar, KeyEvent keyEvent) {
        I i10;
        I i11;
        I i12;
        if (this.f20286h0) {
            return false;
        }
        if (rVar.f20340m) {
            return true;
        }
        r rVar2 = this.f20282d0;
        if (rVar2 != null && rVar2 != rVar) {
            c0(rVar2, false);
        }
        Window.Callback callbackV0 = v0();
        if (callbackV0 != null) {
            rVar.f20336i = callbackV0.onCreatePanelView(rVar.f20328a);
        }
        int i13 = rVar.f20328a;
        boolean z10 = i13 == 0 || i13 == 108;
        if (z10 && (i12 = this.f20260H) != null) {
            i12.g();
        }
        if (rVar.f20336i == null && (!z10 || !(N0() instanceof x))) {
            androidx.appcompat.view.menu.e eVar = rVar.f20337j;
            if (eVar == null || rVar.f20345r) {
                if (eVar == null && (!z0(rVar) || rVar.f20337j == null)) {
                    return false;
                }
                if (z10 && this.f20260H != null) {
                    if (this.f20261I == null) {
                        this.f20261I = new g();
                    }
                    this.f20260H.e(rVar.f20337j, this.f20261I);
                }
                rVar.f20337j.i0();
                if (!callbackV0.onCreatePanelMenu(rVar.f20328a, rVar.f20337j)) {
                    rVar.c(null);
                    if (z10 && (i10 = this.f20260H) != null) {
                        i10.e(null, this.f20261I);
                    }
                    return false;
                }
                rVar.f20345r = false;
            }
            rVar.f20337j.i0();
            Bundle bundle = rVar.f20346s;
            if (bundle != null) {
                rVar.f20337j.S(bundle);
                rVar.f20346s = null;
            }
            if (!callbackV0.onPreparePanel(0, rVar.f20336i, rVar.f20337j)) {
                if (z10 && (i11 = this.f20260H) != null) {
                    i11.e(null, this.f20261I);
                }
                rVar.f20337j.h0();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            rVar.f20343p = z11;
            rVar.f20337j.setQwertyMode(z11);
            rVar.f20337j.h0();
        }
        rVar.f20340m = true;
        rVar.f20341n = false;
        this.f20282d0 = rVar;
        return true;
    }

    private void Q0(boolean z10) {
        I i10 = this.f20260H;
        if (i10 == null || !i10.b() || (ViewConfiguration.get(this.f20253A).hasPermanentMenuKey() && !this.f20260H.h())) {
            r rVarT0 = t0(0, true);
            rVarT0.f20344q = true;
            c0(rVarT0, false);
            M0(rVarT0, null);
            return;
        }
        Window.Callback callbackV0 = v0();
        if (this.f20260H.f() && z10) {
            this.f20260H.c();
            if (this.f20286h0) {
                return;
            }
            callbackV0.onPanelClosed(108, t0(0, true).f20337j);
            return;
        }
        if (callbackV0 == null || this.f20286h0) {
            return;
        }
        if (this.f20294p0 && (this.f20295q0 & 1) != 0) {
            this.f20254B.getDecorView().removeCallbacks(this.f20296r0);
            this.f20296r0.run();
        }
        r rVarT1 = t0(0, true);
        androidx.appcompat.view.menu.e eVar = rVarT1.f20337j;
        if (eVar == null || rVarT1.f20345r || !callbackV0.onPreparePanel(0, rVarT1.f20336i, eVar)) {
            return;
        }
        callbackV0.onMenuOpened(108, rVarT1.f20337j);
        this.f20260H.d();
    }

    private int R0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i10 != 9) {
            return i10;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean S(boolean z10) {
        return T(z10, true);
    }

    private boolean T(boolean z10, boolean z11) {
        if (this.f20286h0) {
            return false;
        }
        int iX = X();
        int iC0 = C0(this.f20253A, iX);
        p016b1.g gVarW = Build.VERSION.SDK_INT < 33 ? W(this.f20253A) : null;
        if (!z11 && gVarW != null) {
            gVarW = s0(this.f20253A.getResources().getConfiguration());
        }
        boolean zC1 = c1(iC0, gVarW, z10);
        if (iX == 0) {
            r0(this.f20253A).e();
        } else {
            o oVar = this.f20292n0;
            if (oVar != null) {
                oVar.a();
            }
        }
        if (iX == 3) {
            q0(this.f20253A).e();
            return zC1;
        }
        o oVar2 = this.f20293o0;
        if (oVar2 != null) {
            oVar2.a();
        }
        return zC1;
    }

    private void U() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f20270R.findViewById(R.id.content);
        View decorView = this.f20254B.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f20253A.obtainStyledAttributes(p099h.j.f36523y0);
        typedArrayObtainStyledAttributes.getValue(p099h.j.f36331K0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(p099h.j.f36336L0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(p099h.j.f36321I0)) {
            typedArrayObtainStyledAttributes.getValue(p099h.j.f36321I0, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(p099h.j.f36326J0)) {
            typedArrayObtainStyledAttributes.getValue(p099h.j.f36326J0, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(p099h.j.f36311G0)) {
            typedArrayObtainStyledAttributes.getValue(p099h.j.f36311G0, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(p099h.j.f36316H0)) {
            typedArrayObtainStyledAttributes.getValue(p099h.j.f36316H0, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void V(Window window) {
        if (this.f20254B != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof m) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        m mVar = new m(callback);
        this.f20255C = mVar;
        window.setCallback(mVar);
        h0 h0VarU = h0.u(this.f20253A, null, f20250B0);
        Drawable drawableH = h0VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        h0VarU.x();
        this.f20254B = window;
        if (Build.VERSION.SDK_INT < 33 || this.f20302x0 != null) {
            return;
        }
        M(null);
    }

    private boolean V0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f20254B.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int X() {
        int i10 = this.f20288j0;
        return i10 != -100 ? i10 : androidx.appcompat.app.f.o();
    }

    private void Z0() {
        if (this.f20269Q) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void a0() {
        o oVar = this.f20292n0;
        if (oVar != null) {
            oVar.a();
        }
        o oVar2 = this.f20293o0;
        if (oVar2 != null) {
            oVar2.a();
        }
    }

    private androidx.appcompat.app.c a1() {
        for (Context baseContext = this.f20253A; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.c) {
                return (androidx.appcompat.app.c) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b1(Configuration configuration) {
        Activity activity = (Activity) this.f20304z;
        if (activity instanceof androidx.lifecycle.r) {
            if (((androidx.lifecycle.r) activity).y().b().f(AbstractC1803k.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f20285g0 || this.f20286h0) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    private boolean c1(int i10, p016b1.g gVar, boolean z10) {
        boolean z11;
        Configuration configurationD0 = d0(this.f20253A, i10, gVar, null, false);
        int iP0 = p0(this.f20253A);
        Configuration configuration = this.f20287i0;
        if (configuration == null) {
            configuration = this.f20253A.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationD0.uiMode & 48;
        p016b1.g gVarS0 = s0(configuration);
        p016b1.g gVarS1 = gVar == null ? null : s0(configurationD0);
        int i13 = i11 != i12 ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING : 0;
        if (gVarS1 != null && !gVarS0.equals(gVarS1)) {
            i13 |= 8196;
        }
        boolean z12 = true;
        if (((~iP0) & i13) != 0 && z10 && this.f20284f0 && (f20251C0 || this.f20285g0)) {
            Object obj = this.f20304z;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z11 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i13 & 8192) != 0) {
                    ((Activity) this.f20304z).getWindow().getDecorView().setLayoutDirection(configurationD0.getLayoutDirection());
                }
                U0.b.p((Activity) this.f20304z);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z12 = z11;
        } else {
            e1(i12, gVarS1, (i13 & iP0) == i13, null);
        }
        if (z12) {
            Object obj2 = this.f20304z;
            if (obj2 instanceof androidx.appcompat.app.c) {
                if ((i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0) {
                    ((androidx.appcompat.app.c) obj2).s0(i10);
                }
                if ((i13 & 4) != 0) {
                    ((androidx.appcompat.app.c) this.f20304z).r0(gVar);
                }
            }
        }
        if (gVarS1 != null) {
            T0(s0(this.f20253A.getResources().getConfiguration()));
        }
        return z12;
    }

    private Configuration d0(Context context, int i10, p016b1.g gVar, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (gVar != null) {
            S0(configuration2, gVar);
        }
        return configuration2;
    }

    private ViewGroup e0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f20253A.obtainStyledAttributes(p099h.j.f36523y0);
        if (!typedArrayObtainStyledAttributes.hasValue(p099h.j.f36296D0)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(p099h.j.f36341M0, false)) {
            H(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(p099h.j.f36296D0, false)) {
            H(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(p099h.j.f36301E0, false)) {
            H(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(p099h.j.f36306F0, false)) {
            H(10);
        }
        this.f20278Z = typedArrayObtainStyledAttributes.getBoolean(p099h.j.f36528z0, false);
        typedArrayObtainStyledAttributes.recycle();
        l0();
        this.f20254B.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f20253A);
        if (this.f20279a0) {
            viewGroup = this.f20277Y ? (ViewGroup) layoutInflaterFrom.inflate(p099h.g.f36256o, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(p099h.g.f36255n, (ViewGroup) null);
        } else if (this.f20278Z) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(p099h.g.f36247f, (ViewGroup) null);
            this.f20276X = false;
            this.f20275W = false;
        } else if (this.f20275W) {
            TypedValue typedValue = new TypedValue();
            this.f20253A.getTheme().resolveAttribute(p099h.a.f36109d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f20253A, typedValue.resourceId) : this.f20253A).inflate(p099h.g.f36257p, (ViewGroup) null);
            I i10 = (I) viewGroup.findViewById(p099h.f.f36232q);
            this.f20260H = i10;
            i10.setWindowCallback(v0());
            if (this.f20276X) {
                this.f20260H.i(109);
            }
            if (this.f20273U) {
                this.f20260H.i(2);
            }
            if (this.f20274V) {
                this.f20260H.i(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f20275W + ", windowActionBarOverlay: " + this.f20276X + ", android:windowIsFloating: " + this.f20278Z + ", windowActionModeOverlay: " + this.f20277Y + ", windowNoTitle: " + this.f20279a0 + " }");
        }
        AbstractC1735a0.A0(viewGroup, new b());
        if (this.f20260H == null) {
            this.f20271S = (TextView) viewGroup.findViewById(p099h.f.f36212N);
        }
        s0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(p099h.f.f36217b);
        ViewGroup viewGroup2 = (ViewGroup) this.f20254B.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f20254B.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void e1(int i10, p016b1.g gVar, boolean z10, Configuration configuration) {
        Resources resources = this.f20253A.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (gVar != null) {
            S0(configuration2, gVar);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            w.a(resources);
        }
        int i11 = this.f20289k0;
        if (i11 != 0) {
            this.f20253A.setTheme(i11);
            this.f20253A.getTheme().applyStyle(this.f20289k0, true);
        }
        if (z10 && (this.f20304z instanceof Activity)) {
            b1(configuration2);
        }
    }

    private void g1(View view) {
        view.setBackgroundColor((AbstractC1735a0.K(view) & 8192) != 0 ? V0.b.b(this.f20253A, p099h.c.f36134b) : V0.b.b(this.f20253A, p099h.c.f36133a));
    }

    private void k0() {
        if (this.f20269Q) {
            return;
        }
        this.f20270R = e0();
        CharSequence charSequenceU0 = u0();
        if (!TextUtils.isEmpty(charSequenceU0)) {
            I i10 = this.f20260H;
            if (i10 != null) {
                i10.setWindowTitle(charSequenceU0);
            } else if (N0() != null) {
                N0().v(charSequenceU0);
            } else {
                TextView textView = this.f20271S;
                if (textView != null) {
                    textView.setText(charSequenceU0);
                }
            }
        }
        U();
        L0(this.f20270R);
        this.f20269Q = true;
        r rVarT0 = t0(0, false);
        if (this.f20286h0) {
            return;
        }
        if (rVarT0 == null || rVarT0.f20337j == null) {
            A0(108);
        }
    }

    private void l0() {
        if (this.f20254B == null) {
            Object obj = this.f20304z;
            if (obj instanceof Activity) {
                V(((Activity) obj).getWindow());
            }
        }
        if (this.f20254B == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration n0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            int i14 = Build.VERSION.SDK_INT;
            j.a(configuration, configuration2, configuration3);
            int i15 = configuration.touchscreen;
            int i16 = configuration2.touchscreen;
            if (i15 != i16) {
                configuration3.touchscreen = i16;
            }
            int i17 = configuration.keyboard;
            int i18 = configuration2.keyboard;
            if (i17 != i18) {
                configuration3.keyboard = i18;
            }
            int i19 = configuration.keyboardHidden;
            int i20 = configuration2.keyboardHidden;
            if (i19 != i20) {
                configuration3.keyboardHidden = i20;
            }
            int i21 = configuration.navigation;
            int i22 = configuration2.navigation;
            if (i21 != i22) {
                configuration3.navigation = i22;
            }
            int i23 = configuration.navigationHidden;
            int i24 = configuration2.navigationHidden;
            if (i23 != i24) {
                configuration3.navigationHidden = i24;
            }
            int i25 = configuration.orientation;
            int i26 = configuration2.orientation;
            if (i25 != i26) {
                configuration3.orientation = i26;
            }
            int i27 = configuration.screenLayout & 15;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 15)) {
                configuration3.screenLayout |= i28 & 15;
            }
            int i29 = configuration.screenLayout & 192;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 192)) {
                configuration3.screenLayout |= i30 & 192;
            }
            int i31 = configuration.screenLayout & 48;
            int i32 = configuration2.screenLayout;
            if (i31 != (i32 & 48)) {
                configuration3.screenLayout |= i32 & 48;
            }
            int i33 = configuration.screenLayout & 768;
            int i34 = configuration2.screenLayout;
            if (i33 != (i34 & 768)) {
                configuration3.screenLayout |= i34 & 768;
            }
            if (i14 >= 26) {
                k.a(configuration, configuration2, configuration3);
            }
            int i35 = configuration.uiMode & 15;
            int i36 = configuration2.uiMode;
            if (i35 != (i36 & 15)) {
                configuration3.uiMode |= i36 & 15;
            }
            int i37 = configuration.uiMode & 48;
            int i38 = configuration2.uiMode;
            if (i37 != (i38 & 48)) {
                configuration3.uiMode |= i38 & 48;
            }
            int i39 = configuration.screenWidthDp;
            int i40 = configuration2.screenWidthDp;
            if (i39 != i40) {
                configuration3.screenWidthDp = i40;
            }
            int i41 = configuration.screenHeightDp;
            int i42 = configuration2.screenHeightDp;
            if (i41 != i42) {
                configuration3.screenHeightDp = i42;
            }
            int i43 = configuration.smallestScreenWidthDp;
            int i44 = configuration2.smallestScreenWidthDp;
            if (i43 != i44) {
                configuration3.smallestScreenWidthDp = i44;
            }
            int i45 = configuration.densityDpi;
            int i46 = configuration2.densityDpi;
            if (i45 != i46) {
                configuration3.densityDpi = i46;
            }
        }
        return configuration3;
    }

    private int p0(Context context) {
        if (!this.f20291m0 && (this.f20304z instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f20304z.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.f20290l0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.f20290l0 = 0;
            }
        }
        this.f20291m0 = true;
        return this.f20290l0;
    }

    private o q0(Context context) {
        if (this.f20293o0 == null) {
            this.f20293o0 = new n(context);
        }
        return this.f20293o0;
    }

    private o r0(Context context) {
        if (this.f20292n0 == null) {
            this.f20292n0 = new p(z.a(context));
        }
        return this.f20292n0;
    }

    private void w0() {
        k0();
        if (this.f20275W && this.f20257E == null) {
            Object obj = this.f20304z;
            if (obj instanceof Activity) {
                this.f20257E = new A((Activity) this.f20304z, this.f20276X);
            } else if (obj instanceof Dialog) {
                this.f20257E = new A((Dialog) this.f20304z);
            }
            AbstractC1655a abstractC1655a = this.f20257E;
            if (abstractC1655a != null) {
                abstractC1655a.q(this.f20297s0);
            }
        }
    }

    private boolean x0(r rVar) {
        View view = rVar.f20336i;
        if (view != null) {
            rVar.f20335h = view;
            return true;
        }
        if (rVar.f20337j == null) {
            return false;
        }
        if (this.f20262J == null) {
            this.f20262J = new s();
        }
        View view2 = (View) rVar.a(this.f20262J);
        rVar.f20335h = view2;
        return view2 != null;
    }

    private boolean y0(r rVar) {
        rVar.d(o0());
        rVar.f20334g = new q(rVar.f20339l);
        rVar.f20330c = 81;
        return true;
    }

    private boolean z0(r rVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f20253A;
        int i10 = rVar.f20328a;
        if ((i10 == 0 || i10 == 108) && this.f20260H != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(p099h.a.f36109d, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(p099h.a.f36110e, typedValue, true);
            } else {
                theme.resolveAttribute(p099h.a.f36110e, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.W(this);
        rVar.c(eVar);
        return true;
    }

    @Override // androidx.appcompat.app.f
    public void A(Bundle bundle) {
        k0();
    }

    @Override // androidx.appcompat.app.f
    public void B() {
        AbstractC1655a abstractC1655aT = t();
        if (abstractC1655aT != null) {
            abstractC1655aT.t(true);
        }
    }

    public boolean B0() {
        return this.f20268P;
    }

    @Override // androidx.appcompat.app.f
    public void C(Bundle bundle) {
    }

    int C0(Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return r0(context).c();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return q0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i10;
    }

    @Override // androidx.appcompat.app.f
    public void D() {
        T(true, false);
    }

    boolean D0() {
        boolean z10 = this.f20283e0;
        this.f20283e0 = false;
        r rVarT0 = t0(0, false);
        if (rVarT0 != null && rVarT0.f20342o) {
            if (!z10) {
                c0(rVarT0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f20263K;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        AbstractC1655a abstractC1655aT = t();
        return abstractC1655aT != null && abstractC1655aT.g();
    }

    @Override // androidx.appcompat.app.f
    public void E() {
        AbstractC1655a abstractC1655aT = t();
        if (abstractC1655aT != null) {
            abstractC1655aT.t(false);
        }
    }

    boolean E0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.f20283e0 = (keyEvent.getFlags() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
        } else if (i10 == 82) {
            F0(0, keyEvent);
            return true;
        }
        return false;
    }

    boolean G0(int i10, KeyEvent keyEvent) {
        AbstractC1655a abstractC1655aT = t();
        if (abstractC1655aT != null && abstractC1655aT.n(i10, keyEvent)) {
            return true;
        }
        r rVar = this.f20282d0;
        if (rVar != null && O0(rVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            r rVar2 = this.f20282d0;
            if (rVar2 != null) {
                rVar2.f20341n = true;
            }
            return true;
        }
        if (this.f20282d0 == null) {
            r rVarT0 = t0(0, true);
            P0(rVarT0, keyEvent);
            boolean zO0 = O0(rVarT0, keyEvent.getKeyCode(), keyEvent, 1);
            rVarT0.f20340m = false;
            if (zO0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public boolean H(int i10) {
        int iR0 = R0(i10);
        if (this.f20279a0 && iR0 == 108) {
            return false;
        }
        if (this.f20275W && iR0 == 1) {
            this.f20275W = false;
        }
        if (iR0 == 1) {
            Z0();
            this.f20279a0 = true;
            return true;
        }
        if (iR0 == 2) {
            Z0();
            this.f20273U = true;
            return true;
        }
        if (iR0 == 5) {
            Z0();
            this.f20274V = true;
            return true;
        }
        if (iR0 == 10) {
            Z0();
            this.f20277Y = true;
            return true;
        }
        if (iR0 == 108) {
            Z0();
            this.f20275W = true;
            return true;
        }
        if (iR0 != 109) {
            return this.f20254B.requestFeature(iR0);
        }
        Z0();
        this.f20276X = true;
        return true;
    }

    boolean H0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                I0(0, keyEvent);
                return true;
            }
        } else if (D0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public void I(int i10) {
        k0();
        ViewGroup viewGroup = (ViewGroup) this.f20270R.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f20253A).inflate(i10, viewGroup);
        this.f20255C.c(this.f20254B.getCallback());
    }

    @Override // androidx.appcompat.app.f
    public void J(View view) {
        k0();
        ViewGroup viewGroup = (ViewGroup) this.f20270R.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f20255C.c(this.f20254B.getCallback());
    }

    void J0(int i10) {
        AbstractC1655a abstractC1655aT;
        if (i10 != 108 || (abstractC1655aT = t()) == null) {
            return;
        }
        abstractC1655aT.h(true);
    }

    @Override // androidx.appcompat.app.f
    public void K(View view, ViewGroup.LayoutParams layoutParams) {
        k0();
        ViewGroup viewGroup = (ViewGroup) this.f20270R.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f20255C.c(this.f20254B.getCallback());
    }

    void K0(int i10) {
        if (i10 == 108) {
            AbstractC1655a abstractC1655aT = t();
            if (abstractC1655aT != null) {
                abstractC1655aT.h(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            r rVarT0 = t0(i10, true);
            if (rVarT0.f20342o) {
                c0(rVarT0, false);
            }
        }
    }

    void L0(ViewGroup viewGroup) {
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.f
    public void M(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.M(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f20302x0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f20303y0) != null) {
            l.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f20303y0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f20304z;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f20302x0 = onBackInvokedDispatcher;
            } else {
                this.f20302x0 = l.a((Activity) this.f20304z);
            }
        } else {
            this.f20302x0 = onBackInvokedDispatcher;
        }
        d1();
    }

    @Override // androidx.appcompat.app.f
    public void N(Toolbar toolbar) {
        if (this.f20304z instanceof Activity) {
            AbstractC1655a abstractC1655aT = t();
            if (abstractC1655aT instanceof A) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f20258F = null;
            if (abstractC1655aT != null) {
                abstractC1655aT.m();
            }
            this.f20257E = null;
            if (toolbar != null) {
                x xVar = new x(toolbar, u0(), this.f20255C);
                this.f20257E = xVar;
                this.f20255C.e(xVar.f20375c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f20255C.e(null);
            }
            v();
        }
    }

    final AbstractC1655a N0() {
        return this.f20257E;
    }

    @Override // androidx.appcompat.app.f
    public void O(int i10) {
        this.f20289k0 = i10;
    }

    @Override // androidx.appcompat.app.f
    public final void P(CharSequence charSequence) {
        this.f20259G = charSequence;
        I i10 = this.f20260H;
        if (i10 != null) {
            i10.setWindowTitle(charSequence);
            return;
        }
        if (N0() != null) {
            N0().v(charSequence);
            return;
        }
        TextView textView = this.f20271S;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    void S0(Configuration configuration, p016b1.g gVar) {
        j.d(configuration, gVar);
    }

    void T0(p016b1.g gVar) {
        j.c(gVar);
    }

    final boolean U0() {
        ViewGroup viewGroup;
        return this.f20269Q && (viewGroup = this.f20270R) != null && viewGroup.isLaidOut();
    }

    p016b1.g W(Context context) {
        p016b1.g gVarS;
        if (Build.VERSION.SDK_INT >= 33 || (gVarS = androidx.appcompat.app.f.s()) == null) {
            return null;
        }
        p016b1.g gVarS0 = s0(context.getApplicationContext().getResources().getConfiguration());
        p016b1.g gVarB = v.b(gVarS, gVarS0);
        return gVarB.f() ? gVarS0 : gVarB;
    }

    boolean W0() {
        if (this.f20302x0 == null) {
            return false;
        }
        r rVarT0 = t0(0, false);
        return (rVarT0 != null && rVarT0.f20342o) || this.f20263K != null;
    }

    public androidx.appcompat.view.b X0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.app.d dVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f20263K;
        if (bVar != null) {
            bVar.c();
        }
        C0293h c0293h = new C0293h(aVar);
        AbstractC1655a abstractC1655aT = t();
        if (abstractC1655aT != null) {
            androidx.appcompat.view.b bVarW = abstractC1655aT.w(c0293h);
            this.f20263K = bVarW;
            if (bVarW != null && (dVar = this.f20256D) != null) {
                dVar.p(bVarW);
            }
        }
        if (this.f20263K == null) {
            this.f20263K = Y0(c0293h);
        }
        d1();
        return this.f20263K;
    }

    void Y(int i10, r rVar, Menu menu) {
        if (menu == null) {
            if (rVar == null && i10 >= 0) {
                r[] rVarArr = this.f20281c0;
                if (i10 < rVarArr.length) {
                    rVar = rVarArr[i10];
                }
            }
            if (rVar != null) {
                menu = rVar.f20337j;
            }
        }
        if ((rVar == null || rVar.f20342o) && !this.f20286h0) {
            this.f20255C.d(this.f20254B.getCallback(), i10, menu);
        }
    }

    androidx.appcompat.view.b Y0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.view.b bVarV;
        Context dVar;
        androidx.appcompat.app.d dVar2;
        j0();
        androidx.appcompat.view.b bVar = this.f20263K;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof C0293h)) {
            aVar = new C0293h(aVar);
        }
        androidx.appcompat.app.d dVar3 = this.f20256D;
        if (dVar3 == null || this.f20286h0) {
            bVarV = null;
        } else {
            try {
                bVarV = dVar3.v(aVar);
            } catch (AbstractMethodError unused) {
                bVarV = null;
            }
        }
        if (bVarV != null) {
            this.f20263K = bVarV;
        } else {
            if (this.f20264L == null) {
                if (this.f20278Z) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f20253A.getTheme();
                    theme.resolveAttribute(p099h.a.f36109d, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f20253A.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f20253A, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f20253A;
                    }
                    this.f20264L = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, p099h.a.f36111f);
                    this.f20265M = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.f20265M.setContentView(this.f20264L);
                    this.f20265M.setWidth(-1);
                    dVar.getTheme().resolveAttribute(p099h.a.f36107b, typedValue, true);
                    this.f20264L.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f20265M.setHeight(-2);
                    this.f20266N = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f20270R.findViewById(p099h.f.f36224i);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(o0()));
                        this.f20264L = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f20264L != null) {
                j0();
                this.f20264L.k();
                androidx.appcompat.view.e eVar = new androidx.appcompat.view.e(this.f20264L.getContext(), this.f20264L, aVar, this.f20265M == null);
                if (aVar.b(eVar, eVar.e())) {
                    eVar.k();
                    this.f20264L.h(eVar);
                    this.f20263K = eVar;
                    if (U0()) {
                        this.f20264L.setAlpha(0.0f);
                        C1755k0 c1755k0B = AbstractC1735a0.e(this.f20264L).b(1.0f);
                        this.f20267O = c1755k0B;
                        c1755k0B.g(new e());
                    } else {
                        this.f20264L.setAlpha(1.0f);
                        this.f20264L.setVisibility(0);
                        if (this.f20264L.getParent() instanceof View) {
                            AbstractC1735a0.j0((View) this.f20264L.getParent());
                        }
                    }
                    if (this.f20265M != null) {
                        this.f20254B.getDecorView().post(this.f20266N);
                    }
                } else {
                    this.f20263K = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.f20263K;
        if (bVar2 != null && (dVar2 = this.f20256D) != null) {
            dVar2.p(bVar2);
        }
        d1();
        return this.f20263K;
    }

    void Z(androidx.appcompat.view.menu.e eVar) {
        if (this.f20280b0) {
            return;
        }
        this.f20280b0 = true;
        this.f20260H.l();
        Window.Callback callbackV0 = v0();
        if (callbackV0 != null && !this.f20286h0) {
            callbackV0.onPanelClosed(108, eVar);
        }
        this.f20280b0 = false;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        r rVarM0;
        Window.Callback callbackV0 = v0();
        if (callbackV0 == null || this.f20286h0 || (rVarM0 = m0(eVar.F())) == null) {
            return false;
        }
        return callbackV0.onMenuItemSelected(rVarM0.f20328a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        Q0(true);
    }

    void b0(int i10) {
        c0(t0(i10, true), true);
    }

    void c0(r rVar, boolean z10) {
        ViewGroup viewGroup;
        I i10;
        if (z10 && rVar.f20328a == 0 && (i10 = this.f20260H) != null && i10.f()) {
            Z(rVar.f20337j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f20253A.getSystemService("window");
        if (windowManager != null && rVar.f20342o && (viewGroup = rVar.f20334g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                Y(rVar.f20328a, rVar, null);
            }
        }
        rVar.f20340m = false;
        rVar.f20341n = false;
        rVar.f20342o = false;
        rVar.f20335h = null;
        rVar.f20344q = true;
        if (this.f20282d0 == rVar) {
            this.f20282d0 = null;
        }
        if (rVar.f20328a == 0) {
            d1();
        }
    }

    void d1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zW0 = W0();
            if (zW0 && this.f20303y0 == null) {
                this.f20303y0 = l.b(this.f20302x0, this);
            } else {
                if (zW0 || (onBackInvokedCallback = this.f20303y0) == null) {
                    return;
                }
                l.c(this.f20302x0, onBackInvokedCallback);
                this.f20303y0 = null;
            }
        }
    }

    @Override // androidx.appcompat.app.f
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        k0();
        ((ViewGroup) this.f20270R.findViewById(R.id.content)).addView(view, layoutParams);
        this.f20255C.c(this.f20254B.getCallback());
    }

    @Override // androidx.appcompat.app.f
    public boolean f() {
        return S(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View f0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z10;
        if (this.f20300v0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f20253A.obtainStyledAttributes(p099h.j.f36523y0);
            String string = typedArrayObtainStyledAttributes.getString(p099h.j.f36291C0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f20300v0 = new androidx.appcompat.app.s();
            } else {
                try {
                    this.f20300v0 = (androidx.appcompat.app.s) this.f20253A.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f20300v0 = new androidx.appcompat.app.s();
                }
            }
        }
        boolean z11 = f20249A0;
        boolean zV0 = false;
        if (z11) {
            if (this.f20301w0 == null) {
                this.f20301w0 = new u();
            }
            if (this.f20301w0.a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zV0 = V0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zV0 = true;
                }
                z10 = zV0;
            }
        } else {
            z10 = zV0;
        }
        return this.f20300v0.r(view, str, context, attributeSet, z10, z11, true, r0.c());
    }

    final int f1(D0 d10, Rect rect) {
        int iM;
        boolean z10;
        boolean z11;
        if (d10 != null) {
            iM = d10.m();
        } else {
            iM = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f20264L;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f20264L.getLayoutParams();
            boolean z12 = true;
            if (this.f20264L.isShown()) {
                if (this.f20298t0 == null) {
                    this.f20298t0 = new Rect();
                    this.f20299u0 = new Rect();
                }
                Rect rect2 = this.f20298t0;
                Rect rect3 = this.f20299u0;
                if (d10 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(d10.k(), d10.m(), d10.l(), d10.j());
                }
                s0.a(this.f20270R, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                D0 d0G = AbstractC1735a0.G(this.f20270R);
                int iK = d0G == null ? 0 : d0G.k();
                int iL = d0G == null ? 0 : d0G.l();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.f20272T != null) {
                    View view = this.f20272T;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iK || marginLayoutParams2.rightMargin != iL) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iK;
                            marginLayoutParams2.rightMargin = iL;
                            this.f20272T.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f20253A);
                    this.f20272T = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iK;
                    layoutParams.rightMargin = iL;
                    this.f20270R.addView(this.f20272T, -1, layoutParams);
                }
                View view3 = this.f20272T;
                z12 = view3 != null;
                if (z12 && view3.getVisibility() != 0) {
                    g1(this.f20272T);
                }
                if (!this.f20277Y && z12) {
                    iM = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.f20264L.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f20272T;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return iM;
    }

    void g0() {
        androidx.appcompat.view.menu.e eVar;
        I i10 = this.f20260H;
        if (i10 != null) {
            i10.l();
        }
        if (this.f20265M != null) {
            this.f20254B.getDecorView().removeCallbacks(this.f20266N);
            if (this.f20265M.isShowing()) {
                try {
                    this.f20265M.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f20265M = null;
        }
        j0();
        r rVarT0 = t0(0, false);
        if (rVarT0 == null || (eVar = rVarT0.f20337j) == null) {
            return;
        }
        eVar.close();
    }

    boolean h0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f20304z;
        if (((obj instanceof AbstractC1771t.a) || (obj instanceof androidx.appcompat.app.r)) && (decorView = this.f20254B.getDecorView()) != null && AbstractC1771t.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f20255C.b(this.f20254B.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? E0(keyCode, keyEvent) : H0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.f
    public Context i(Context context) {
        Context context2;
        this.f20284f0 = true;
        int iC0 = C0(context, X());
        if (androidx.appcompat.app.f.w(context)) {
            androidx.appcompat.app.f.R(context);
        }
        p016b1.g gVarW = W(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(d0(context2, iC0, gVarW, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context2).a(d0(context2, iC0, gVarW, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f20251C0) {
            return super.i(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationD0 = d0(context2, iC0, gVarW, !configuration2.equals(configuration3) ? n0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context2, p099h.i.f36278c);
        dVar.a(configurationD0);
        try {
            if (context2.getTheme() != null) {
                W0.h.f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.i(dVar);
    }

    void i0(int i10) {
        r rVarT0;
        r rVarT1 = t0(i10, true);
        if (rVarT1.f20337j != null) {
            Bundle bundle = new Bundle();
            rVarT1.f20337j.U(bundle);
            if (bundle.size() > 0) {
                rVarT1.f20346s = bundle;
            }
            rVarT1.f20337j.i0();
            rVarT1.f20337j.clear();
        }
        rVarT1.f20345r = true;
        rVarT1.f20344q = true;
        if ((i10 != 108 && i10 != 0) || this.f20260H == null || (rVarT0 = t0(0, false)) == null) {
            return;
        }
        rVarT0.f20340m = false;
        P0(rVarT0, null);
    }

    void j0() {
        C1755k0 c1755k0 = this.f20267O;
        if (c1755k0 != null) {
            c1755k0.c();
        }
    }

    @Override // androidx.appcompat.app.f
    public View l(int i10) {
        k0();
        return this.f20254B.findViewById(i10);
    }

    r m0(Menu menu) {
        r[] rVarArr = this.f20281c0;
        int length = rVarArr != null ? rVarArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            r rVar = rVarArr[i10];
            if (rVar != null && rVar.f20337j == menu) {
                return rVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.f
    public Context n() {
        return this.f20253A;
    }

    final Context o0() {
        AbstractC1655a abstractC1655aT = t();
        Context contextJ = abstractC1655aT != null ? abstractC1655aT.j() : null;
        return contextJ == null ? this.f20253A : contextJ;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return f0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.f
    public int p() {
        return this.f20288j0;
    }

    @Override // androidx.appcompat.app.f
    public MenuInflater r() {
        if (this.f20258F == null) {
            w0();
            AbstractC1655a abstractC1655a = this.f20257E;
            this.f20258F = new androidx.appcompat.view.g(abstractC1655a != null ? abstractC1655a.j() : this.f20253A);
        }
        return this.f20258F;
    }

    p016b1.g s0(Configuration configuration) {
        return j.b(configuration);
    }

    @Override // androidx.appcompat.app.f
    public AbstractC1655a t() {
        w0();
        return this.f20257E;
    }

    protected r t0(int i10, boolean z10) {
        r[] rVarArr = this.f20281c0;
        if (rVarArr == null || rVarArr.length <= i10) {
            r[] rVarArr2 = new r[i10 + 1];
            if (rVarArr != null) {
                System.arraycopy(rVarArr, 0, rVarArr2, 0, rVarArr.length);
            }
            this.f20281c0 = rVarArr2;
            rVarArr = rVarArr2;
        }
        r rVar = rVarArr[i10];
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(i10);
        rVarArr[i10] = rVar2;
        return rVar2;
    }

    @Override // androidx.appcompat.app.f
    public void u() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f20253A);
        if (layoutInflaterFrom.getFactory() == null) {
            AbstractC1773u.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof h) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    final CharSequence u0() {
        Object obj = this.f20304z;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f20259G;
    }

    @Override // androidx.appcompat.app.f
    public void v() {
        if (N0() == null || t().k()) {
            return;
        }
        A0(0);
    }

    final Window.Callback v0() {
        return this.f20254B.getCallback();
    }

    @Override // androidx.appcompat.app.f
    public void x(Configuration configuration) {
        AbstractC1655a abstractC1655aT;
        if (this.f20275W && this.f20269Q && (abstractC1655aT = t()) != null) {
            abstractC1655aT.l(configuration);
        }
        C1666k.b().g(this.f20253A);
        this.f20287i0 = new Configuration(this.f20253A.getResources().getConfiguration());
        T(false, false);
    }

    @Override // androidx.appcompat.app.f
    public void y(Bundle bundle) {
        String strC;
        this.f20284f0 = true;
        S(false);
        l0();
        Object obj = this.f20304z;
        if (obj instanceof Activity) {
            try {
                strC = U0.l.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                AbstractC1655a abstractC1655aN0 = N0();
                if (abstractC1655aN0 == null) {
                    this.f20297s0 = true;
                } else {
                    abstractC1655aN0.q(true);
                }
            }
            androidx.appcompat.app.f.d(this);
        }
        this.f20287i0 = new Configuration(this.f20253A.getResources().getConfiguration());
        this.f20285g0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.f
    public void z() {
        if (this.f20304z instanceof Activity) {
            androidx.appcompat.app.f.F(this);
        }
        if (this.f20294p0) {
            this.f20254B.getDecorView().removeCallbacks(this.f20296r0);
        }
        this.f20286h0 = true;
        if (this.f20288j0 != -100) {
            Object obj = this.f20304z;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f20252z0.put(this.f20304z.getClass().getName(), Integer.valueOf(this.f20288j0));
            } else {
                f20252z0.remove(this.f20304z.getClass().getName());
            }
        } else {
            f20252z0.remove(this.f20304z.getClass().getName());
        }
        AbstractC1655a abstractC1655a = this.f20257E;
        if (abstractC1655a != null) {
            abstractC1655a.m();
        }
        a0();
    }

    h(Dialog dialog, androidx.appcompat.app.d dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private h(Context context, Window window, androidx.appcompat.app.d dVar, Object obj) {
        androidx.appcompat.app.c cVarA1;
        this.f20267O = null;
        this.f20268P = true;
        this.f20288j0 = -100;
        this.f20296r0 = new a();
        this.f20253A = context;
        this.f20256D = dVar;
        this.f20304z = obj;
        if (this.f20288j0 == -100 && (obj instanceof Dialog) && (cVarA1 = a1()) != null) {
            this.f20288j0 = cVarA1.n0().p();
        }
        if (this.f20288j0 == -100) {
            f0 f0Var = f20252z0;
            Integer num = (Integer) f0Var.get(obj.getClass().getName());
            if (num != null) {
                this.f20288j0 = num.intValue();
                f0Var.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            V(window);
        }
        C1666k.h();
    }
}
