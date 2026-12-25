package com.facebook.react.views.scroll;

import android.os.SystemClock;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends p218p6.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f30600s = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f30601t = p.class.getSimpleName();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final p073f1.f f30602u = new p073f1.f(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f30603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f30604j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f30605k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f30606l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f30607m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f30608n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f30609o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f30610p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private q f30611q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f30612r;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p a(int i10, int i11, q qVar, float f10, float f11, float f12, float f13, int i12, int i13, int i14, int i15) {
            p pVar = (p) p.f30602u.b();
            if (pVar == null) {
                pVar = new p(null);
            }
            p pVar2 = pVar;
            pVar2.A(i10, i11, qVar, f10, f11, f12, f13, i12, i13, i14, i15);
            return pVar2;
        }

        private a() {
        }
    }

    public /* synthetic */ p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(int i10, int i11, q qVar, float f10, float f11, float f12, float f13, int i12, int i13, int i14, int i15) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.r(i10, i11, jUptimeMillis);
        this.f30611q = qVar;
        this.f30603i = f10;
        this.f30604j = f11;
        this.f30605k = f12;
        this.f30606l = f13;
        this.f30607m = i12;
        this.f30608n = i13;
        this.f30609o = i14;
        this.f30610p = i15;
        this.f30612r = jUptimeMillis;
    }

    @Override // p218p6.d
    public String b() {
        q.a aVar = q.f30613q;
        Object objC = A5.a.c(this.f30611q);
        p026bb.n.f(objC, "assertNotNull(...)");
        return aVar.a((q) objC);
    }

    @Override // p218p6.d
    public boolean c() {
        return this.f30611q == q.SCROLL;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("top", 0.0d);
        readableMapBuilder.put("bottom", 0.0d);
        readableMapBuilder.put("left", 0.0d);
        readableMapBuilder.put("right", 0.0d);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap2, "createMap(...)");
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
        readableMapBuilder2.put("x", J.g(this.f30603i));
        readableMapBuilder2.put("y", J.g(this.f30604j));
        WritableMap writableMapCreateMap3 = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap3, "createMap(...)");
        ReadableMapBuilder readableMapBuilder3 = new ReadableMapBuilder(writableMapCreateMap3);
        readableMapBuilder3.put(Snapshot.WIDTH, J.g(this.f30607m));
        readableMapBuilder3.put(Snapshot.HEIGHT, J.g(this.f30608n));
        WritableMap writableMapCreateMap4 = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap4, "createMap(...)");
        ReadableMapBuilder readableMapBuilder4 = new ReadableMapBuilder(writableMapCreateMap4);
        readableMapBuilder4.put(Snapshot.WIDTH, J.g(this.f30609o));
        readableMapBuilder4.put(Snapshot.HEIGHT, J.g(this.f30610p));
        WritableMap writableMapCreateMap5 = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap5, "createMap(...)");
        ReadableMapBuilder readableMapBuilder5 = new ReadableMapBuilder(writableMapCreateMap5);
        readableMapBuilder5.put("x", J.g(this.f30605k));
        readableMapBuilder5.put("y", J.g(this.f30606l));
        WritableMap writableMapCreateMap6 = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap6, "createMap(...)");
        writableMapCreateMap6.putMap("contentInset", writableMapCreateMap);
        writableMapCreateMap6.putMap("contentOffset", writableMapCreateMap2);
        writableMapCreateMap6.putMap("contentSize", writableMapCreateMap3);
        writableMapCreateMap6.putMap("layoutMeasurement", writableMapCreateMap4);
        writableMapCreateMap6.putMap("velocity", writableMapCreateMap5);
        writableMapCreateMap6.putInt("target", p());
        writableMapCreateMap6.putDouble("timestamp", this.f30612r);
        writableMapCreateMap6.putBoolean("responderIgnoreScroll", true);
        return writableMapCreateMap6;
    }

    @Override // p218p6.d
    public void x() {
        try {
            f30602u.a(this);
        } catch (IllegalStateException e10) {
            String str = f30601t;
            p026bb.n.f(str, "TAG");
            ReactSoftExceptionLogger.logSoftException(str, e10);
        }
    }

    private p() {
    }
}
