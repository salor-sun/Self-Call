package com.facebook.react.modules.debug;

import android.view.Choreographer;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.UIManagerModule;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final a f29687B = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f29688A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ReactContext f29689q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Choreographer f29690r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d f29691s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f29692t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f29693u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f29694v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f29695w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f29696x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f29697y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private double f29698z;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public h(ReactContext reactContext) {
        n.g(reactContext, "reactContext");
        this.f29689q = reactContext;
        this.f29691s = new d();
        this.f29692t = -1L;
        this.f29693u = -1L;
        this.f29698z = 60.0d;
        this.f29688A = true;
    }

    private final int h() {
        return this.f29697y - 1;
    }

    private final int i() {
        return (int) ((this.f29693u - this.f29692t) / 1000000.0d);
    }

    public static /* synthetic */ void m(h hVar, double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = hVar.f29698z;
        }
        hVar.l(d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(h hVar) {
        Choreographer choreographer = Choreographer.getInstance();
        hVar.f29690r = choreographer;
        if (choreographer != null) {
            choreographer.postFrameCallback(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(h hVar) {
        Choreographer choreographer = Choreographer.getInstance();
        hVar.f29690r = choreographer;
        if (choreographer != null) {
            choreographer.removeFrameCallback(hVar);
        }
    }

    public final int c() {
        return this.f29696x;
    }

    public final int d() {
        return (int) (((this.f29698z * ((double) i())) / ((double) 1000)) + ((double) 1));
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        if (this.f29692t == -1) {
            this.f29692t = j10;
        }
        long j11 = this.f29693u;
        this.f29693u = j10;
        if (this.f29691s.d(j11, j10)) {
            this.f29697y++;
        }
        this.f29694v++;
        int iD = d();
        if ((iD - this.f29695w) - 1 >= 4) {
            this.f29696x++;
        }
        this.f29695w = iD;
        Choreographer choreographer = this.f29690r;
        if (choreographer != null) {
            choreographer.postFrameCallback(this);
        }
    }

    public final double e() {
        if (this.f29693u == this.f29692t) {
            return 0.0d;
        }
        return (((double) g()) * 1.0E9d) / (this.f29693u - this.f29692t);
    }

    public final double f() {
        if (this.f29693u == this.f29692t) {
            return 0.0d;
        }
        return (((double) h()) * 1.0E9d) / (this.f29693u - this.f29692t);
    }

    public final int g() {
        return this.f29694v - 1;
    }

    public final boolean j() {
        return this.f29688A;
    }

    public final void k() {
        this.f29692t = -1L;
        this.f29693u = -1L;
        this.f29694v = 0;
        this.f29696x = 0;
        this.f29697y = 0;
    }

    public final void l(double d10) {
        if (!I5.a.f7557f) {
            UIManagerModule uIManagerModule = (UIManagerModule) this.f29689q.getNativeModule(UIManagerModule.class);
            if (this.f29689q.isBridgeless()) {
                this.f29688A = true;
            } else {
                this.f29689q.getCatalystInstance().addBridgeIdleDebugListener(this.f29691s);
                this.f29688A = false;
            }
            if (uIManagerModule != null) {
                uIManagerModule.setViewHierarchyUpdateDebugListener(this.f29691s);
            }
        }
        this.f29698z = d10;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.debug.f
            @Override // java.lang.Runnable
            public final void run() {
                h.n(this.f29685q);
            }
        });
    }

    public final void o() {
        if (!I5.a.f7557f) {
            UIManagerModule uIManagerModule = (UIManagerModule) this.f29689q.getNativeModule(UIManagerModule.class);
            if (!this.f29689q.isBridgeless()) {
                this.f29689q.getCatalystInstance().removeBridgeIdleDebugListener(this.f29691s);
            }
            if (uIManagerModule != null) {
                uIManagerModule.setViewHierarchyUpdateDebugListener(null);
            }
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.debug.g
            @Override // java.lang.Runnable
            public final void run() {
                h.p(this.f29686q);
            }
        });
    }
}
