package com.facebook.react.uimanager;

import android.os.SystemClock;
import android.view.View;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class v0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f30242A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F f30244b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f30247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ReactApplicationContext f30248f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p190n6.a f30253k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f30257o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f30258p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f30259q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f30260r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f30261s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f30262t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f30263u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f30264v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f30265w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f30266x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f30267y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f30268z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f30243a = new int[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f30245c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f30246d = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f30249g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f30250h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f30251i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayDeque f30252j = new ArrayDeque();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f30254l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f30255m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f30256n = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f30269q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ ArrayList f30270r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ ArrayDeque f30271s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ ArrayList f30272t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ long f30273u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ long f30274v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ long f30275w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f30276x;

        a(int i10, ArrayList arrayList, ArrayDeque arrayDeque, ArrayList arrayList2, long j10, long j11, long j12, long j13) {
            this.f30269q = i10;
            this.f30270r = arrayList;
            this.f30271s = arrayDeque;
            this.f30272t = arrayList2;
            this.f30273u = j10;
            this.f30274v = j11;
            this.f30275w = j12;
            this.f30276x = j13;
        }

        @Override // java.lang.Runnable
        public void run() {
            E6.b.a(0L, "DispatchUI").a("BatchId", this.f30269q).c();
            try {
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    ArrayList<g> arrayList = this.f30270r;
                    if (arrayList != null) {
                        for (g gVar : arrayList) {
                            try {
                                gVar.d();
                            } catch (RetryableMountingLayerException e10) {
                                if (gVar.b() == 0) {
                                    gVar.c();
                                    v0.this.f30249g.add(gVar);
                                } else {
                                    ReactSoftExceptionLogger.logSoftException(v0.f30242A, new ReactNoCrashSoftException(e10));
                                }
                            } catch (Throwable th) {
                                ReactSoftExceptionLogger.logSoftException(v0.f30242A, th);
                            }
                        }
                    }
                    ArrayDeque arrayDeque = this.f30271s;
                    if (arrayDeque != null) {
                        Iterator it = arrayDeque.iterator();
                        while (it.hasNext()) {
                            ((r) it.next()).a();
                        }
                    }
                    ArrayList arrayList2 = this.f30272t;
                    if (arrayList2 != null) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ((r) it2.next()).a();
                        }
                    }
                    if (v0.this.f30256n && v0.this.f30258p == 0) {
                        v0.this.f30258p = this.f30273u;
                        v0.this.f30259q = SystemClock.uptimeMillis();
                        v0.this.f30260r = this.f30274v;
                        v0.this.f30261s = this.f30275w;
                        v0.this.f30262t = jUptimeMillis;
                        v0 v0Var = v0.this;
                        v0Var.f30263u = v0Var.f30259q;
                        v0.this.f30266x = this.f30276x;
                        E6.a.b(0L, "delayBeforeDispatchViewUpdates", 0, v0.this.f30258p * 1000000);
                        E6.a.h(0L, "delayBeforeDispatchViewUpdates", 0, v0.this.f30261s * 1000000);
                        E6.a.b(0L, "delayBeforeBatchRunStart", 0, v0.this.f30261s * 1000000);
                        E6.a.h(0L, "delayBeforeBatchRunStart", 0, v0.this.f30262t * 1000000);
                    }
                    v0.this.f30244b.clearLayoutAnimation();
                    if (v0.this.f30253k != null) {
                        v0.this.f30253k.a();
                    }
                    E6.a.i(0L);
                } catch (Exception e11) {
                    v0.this.f30255m = true;
                    throw e11;
                }
            } catch (Throwable th2) {
                E6.a.i(0L);
                throw th2;
            }
        }
    }

    class b extends GuardedRunnable {
        b(ReactContext reactContext) {
            super(reactContext);
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            v0.this.R();
        }
    }

    private final class c extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f30279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f30280d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f30281e;

        public c(int i10, int i11, boolean z10, boolean z11) {
            super(i10);
            this.f30279c = i11;
            this.f30281e = z10;
            this.f30280d = z11;
        }

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            if (this.f30281e) {
                v0.this.f30244b.clearJSResponder();
            } else {
                v0.this.f30244b.setJSResponder(this.f30333a, this.f30279c, this.f30280d);
            }
        }
    }

    private class d implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReadableMap f30283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callback f30284b;

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            v0.this.f30244b.configureLayoutAnimation(this.f30283a, this.f30284b);
        }

        private d(ReadableMap readableMap, Callback callback) {
            this.f30283a = readableMap;
            this.f30284b = callback;
        }
    }

    private final class e extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C2113m0 f30286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f30287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Z f30288e;

        public e(C2113m0 c2113m0, int i10, String str, Z z10) {
            super(i10);
            this.f30286c = c2113m0;
            this.f30287d = str;
            this.f30288e = z10;
            E6.a.l(0L, "createView", this.f30333a);
        }

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            E6.a.f(0L, "createView", this.f30333a);
            v0.this.f30244b.createView(this.f30286c, this.f30333a, this.f30287d, this.f30288e);
        }
    }

    private final class f extends v implements g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f30290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ReadableArray f30291d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f30292e;

        public f(int i10, int i11, ReadableArray readableArray) {
            super(i10);
            this.f30292e = 0;
            this.f30290c = i11;
            this.f30291d = readableArray;
        }

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            try {
                v0.this.f30244b.dispatchCommand(this.f30333a, this.f30290c, this.f30291d);
            } catch (Throwable th) {
                ReactSoftExceptionLogger.logSoftException(v0.f30242A, new RuntimeException("Error dispatching View Command", th));
            }
        }

        @Override // com.facebook.react.uimanager.v0.g
        public int b() {
            return this.f30292e;
        }

        @Override // com.facebook.react.uimanager.v0.g
        public void c() {
            this.f30292e++;
        }

        @Override // com.facebook.react.uimanager.v0.g
        public void d() {
            v0.this.f30244b.dispatchCommand(this.f30333a, this.f30290c, this.f30291d);
        }
    }

    private interface g {
        int b();

        void c();

        void d();
    }

    private final class h extends v implements g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f30294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ReadableArray f30295d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f30296e;

        public h(int i10, String str, ReadableArray readableArray) {
            super(i10);
            this.f30296e = 0;
            this.f30294c = str;
            this.f30295d = readableArray;
        }

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            try {
                v0.this.f30244b.dispatchCommand(this.f30333a, this.f30294c, this.f30295d);
            } catch (Throwable th) {
                ReactSoftExceptionLogger.logSoftException(v0.f30242A, new RuntimeException("Error dispatching View Command", th));
            }
        }

        @Override // com.facebook.react.uimanager.v0.g
        public int b() {
            return this.f30296e;
        }

        @Override // com.facebook.react.uimanager.v0.g
        public void c() {
            this.f30296e++;
        }

        @Override // com.facebook.react.uimanager.v0.g
        public void d() {
            v0.this.f30244b.dispatchCommand(this.f30333a, this.f30294c, this.f30295d);
        }
    }

    private class i extends com.facebook.react.uimanager.r {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f30298q;

        private void a(long j10) throws Exception {
            r rVar;
            while (16 - ((System.nanoTime() - j10) / 1000000) >= this.f30298q) {
                synchronized (v0.this.f30246d) {
                    try {
                        if (v0.this.f30252j.isEmpty()) {
                            return;
                        } else {
                            rVar = (r) v0.this.f30252j.pollFirst();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    rVar.a();
                    v0.this.f30257o += SystemClock.uptimeMillis() - jUptimeMillis;
                } catch (Exception e10) {
                    v0.this.f30255m = true;
                    throw e10;
                }
            }
        }

        @Override // com.facebook.react.uimanager.r
        public void doFrameGuarded(long j10) {
            if (v0.this.f30255m) {
                p146k4.a.I("ReactNative", "Not flushing pending UI operations because of previously thrown Exception");
                return;
            }
            E6.a.c(0L, "dispatchNonBatchedUIOperations");
            try {
                a(j10);
                E6.a.i(0L);
                v0.this.R();
                com.facebook.react.modules.core.b.h().k(com.facebook.react.modules.core.b.a.DISPATCH_UI, this);
            } catch (Throwable th) {
                E6.a.i(0L);
                throw th;
            }
        }

        private i(ReactContext reactContext, int i10) {
            super(reactContext);
            this.f30298q = i10;
        }
    }

    private final class j implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f30301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f30302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Callback f30303d;

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            try {
                v0.this.f30244b.measure(this.f30300a, v0.this.f30243a);
                float f10 = v0.this.f30243a[0];
                float f11 = v0.this.f30243a[1];
                int iFindTargetTagForTouch = v0.this.f30244b.findTargetTagForTouch(this.f30300a, this.f30301b, this.f30302c);
                try {
                    v0.this.f30244b.measure(iFindTargetTagForTouch, v0.this.f30243a);
                    this.f30303d.invoke(Integer.valueOf(iFindTargetTagForTouch), Float.valueOf(J.g(v0.this.f30243a[0] - f10)), Float.valueOf(J.g(v0.this.f30243a[1] - f11)), Float.valueOf(J.g(v0.this.f30243a[2])), Float.valueOf(J.g(v0.this.f30243a[3])));
                } catch (C2125u unused) {
                    this.f30303d.invoke(new Object[0]);
                }
            } catch (C2125u unused2) {
                this.f30303d.invoke(new Object[0]);
            }
        }

        private j(int i10, float f10, float f11, Callback callback) {
            this.f30300a = i10;
            this.f30301b = f10;
            this.f30302c = f11;
            this.f30303d = callback;
        }
    }

    private final class k extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f30305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final y0[] f30306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f30307e;

        public k(int i10, int[] iArr, y0[] y0VarArr, int[] iArr2) {
            super(i10);
            this.f30305c = iArr;
            this.f30306d = y0VarArr;
            this.f30307e = iArr2;
        }

        @Override // com.facebook.react.uimanager.v0.r
        public void a() throws Throwable {
            v0.this.f30244b.manageChildren(this.f30333a, this.f30305c, this.f30306d, this.f30307e);
        }
    }

    private final class l implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callback f30310b;

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            try {
                v0.this.f30244b.measureInWindow(this.f30309a, v0.this.f30243a);
                this.f30310b.invoke(Float.valueOf(J.g(v0.this.f30243a[0])), Float.valueOf(J.g(v0.this.f30243a[1])), Float.valueOf(J.g(v0.this.f30243a[2])), Float.valueOf(J.g(v0.this.f30243a[3])));
            } catch (H unused) {
                this.f30310b.invoke(new Object[0]);
            }
        }

        private l(int i10, Callback callback) {
            this.f30309a = i10;
            this.f30310b = callback;
        }
    }

    private final class m implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callback f30313b;

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            try {
                v0.this.f30244b.measure(this.f30312a, v0.this.f30243a);
                this.f30313b.invoke(0, 0, Float.valueOf(J.g(v0.this.f30243a[2])), Float.valueOf(J.g(v0.this.f30243a[3])), Float.valueOf(J.g(v0.this.f30243a[0])), Float.valueOf(J.g(v0.this.f30243a[1])));
            } catch (H unused) {
                this.f30313b.invoke(new Object[0]);
            }
        }

        private m(int i10, Callback callback) {
            this.f30312a = i10;
            this.f30313b = callback;
        }
    }

    private final class n extends v {
        public n(int i10) {
            super(i10);
        }

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            v0.this.f30244b.removeRootView(this.f30333a);
        }
    }

    private final class o extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f30316c;

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            try {
                v0.this.f30244b.sendAccessibilityEvent(this.f30333a, this.f30316c);
            } catch (RetryableMountingLayerException e10) {
                ReactSoftExceptionLogger.logSoftException(v0.f30242A, e10);
            }
        }

        private o(int i10, int i11) {
            super(i10);
            this.f30316c = i11;
        }
    }

    private class p implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f30318a;

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            v0.this.f30244b.setLayoutAnimationEnabled(this.f30318a);
        }

        private p(boolean z10) {
            this.f30318a = z10;
        }
    }

    private class q implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC2117o0 f30320a;

        public q(InterfaceC2117o0 interfaceC2117o0) {
            this.f30320a = interfaceC2117o0;
        }

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            this.f30320a.a(v0.this.f30244b);
        }
    }

    public interface r {
        void a();
    }

    private final class s extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f30322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f30323d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f30324e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f30325f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f30326g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final com.facebook.yoga.h f30327h;

        public s(int i10, int i11, int i12, int i13, int i14, int i15, com.facebook.yoga.h hVar) {
            super(i11);
            this.f30322c = i10;
            this.f30323d = i12;
            this.f30324e = i13;
            this.f30325f = i14;
            this.f30326g = i15;
            this.f30327h = hVar;
            E6.a.l(0L, "updateLayout", this.f30333a);
        }

        @Override // com.facebook.react.uimanager.v0.r
        public void a() throws Throwable {
            E6.a.f(0L, "updateLayout", this.f30333a);
            v0.this.f30244b.updateLayout(this.f30322c, this.f30333a, this.f30323d, this.f30324e, this.f30325f, this.f30326g, this.f30327h);
        }
    }

    private final class t extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Z f30329c;

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            v0.this.f30244b.updateProperties(this.f30333a, this.f30329c);
        }

        private t(int i10, Z z10) {
            super(i10);
            this.f30329c = z10;
        }
    }

    private final class u extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f30331c;

        public u(int i10, Object obj) {
            super(i10);
            this.f30331c = obj;
        }

        @Override // com.facebook.react.uimanager.v0.r
        public void a() {
            v0.this.f30244b.updateViewExtraData(this.f30333a, this.f30331c);
        }
    }

    private abstract class v implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30333a;

        public v(int i10) {
            this.f30333a = i10;
        }
    }

    static {
        G5.b.a("UIViewOperationQueue", G5.a.ERROR);
        f30242A = v0.class.getSimpleName();
    }

    public v0(ReactApplicationContext reactApplicationContext, F f10, int i10) {
        this.f30244b = f10;
        this.f30247e = new i(reactApplicationContext, i10 == -1 ? 8 : i10);
        this.f30248f = reactApplicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        if (this.f30255m) {
            p146k4.a.I("ReactNative", "Not flushing pending UI operations because of previously thrown Exception");
            return;
        }
        synchronized (this.f30245c) {
            if (this.f30251i.isEmpty()) {
                return;
            }
            ArrayList arrayList = this.f30251i;
            this.f30251i = new ArrayList();
            long jUptimeMillis = SystemClock.uptimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (this.f30256n) {
                this.f30264v = SystemClock.uptimeMillis() - jUptimeMillis;
                this.f30265w = this.f30257o;
                this.f30256n = false;
                E6.a.b(0L, "batchedExecutionTime", 0, jUptimeMillis * 1000000);
                E6.a.g(0L, "batchedExecutionTime", 0);
            }
            this.f30257o = 0L;
        }
    }

    public void A() {
        this.f30250h.add(new c(0, 0, true, false));
    }

    public void B(ReadableMap readableMap, Callback callback) {
        this.f30250h.add(new d(readableMap, callback));
    }

    public void C(C2113m0 c2113m0, int i10, String str, Z z10) {
        synchronized (this.f30246d) {
            this.f30267y++;
            this.f30252j.addLast(new e(c2113m0, i10, str, z10));
        }
    }

    public void D(int i10, int i11, ReadableArray readableArray) {
        this.f30249g.add(new f(i10, i11, readableArray));
    }

    public void E(int i10, String str, ReadableArray readableArray) {
        this.f30249g.add(new h(i10, str, readableArray));
    }

    public void F(int i10, float f10, float f11, Callback callback) {
        this.f30250h.add(new j(i10, f10, f11, callback));
    }

    public void G(int i10, int[] iArr, y0[] y0VarArr, int[] iArr2) {
        this.f30250h.add(new k(i10, iArr, y0VarArr, iArr2));
    }

    public void H(int i10, Callback callback) {
        this.f30250h.add(new m(i10, callback));
    }

    public void I(int i10, Callback callback) {
        this.f30250h.add(new l(i10, callback));
    }

    public void J(int i10) {
        this.f30250h.add(new n(i10));
    }

    public void K(int i10, int i11) {
        this.f30250h.add(new o(i10, i11));
    }

    public void L(int i10, int i11, boolean z10) {
        this.f30250h.add(new c(i10, i11, false, z10));
    }

    public void M(boolean z10) {
        this.f30250h.add(new p(z10));
    }

    public void N(InterfaceC2117o0 interfaceC2117o0) {
        this.f30250h.add(new q(interfaceC2117o0));
    }

    public void O(int i10, Object obj) {
        this.f30250h.add(new u(i10, obj));
    }

    public void P(int i10, int i11, int i12, int i13, int i14, int i15, com.facebook.yoga.h hVar) {
        this.f30250h.add(new s(i10, i11, i12, i13, i14, i15, hVar));
    }

    public void Q(int i10, String str, Z z10) {
        this.f30268z++;
        this.f30250h.add(new t(i10, z10));
    }

    F S() {
        return this.f30244b;
    }

    public Map T() {
        HashMap map = new HashMap();
        map.put("CommitStartTime", Long.valueOf(this.f30258p));
        map.put("CommitEndTime", Long.valueOf(this.f30259q));
        map.put("LayoutTime", Long.valueOf(this.f30260r));
        map.put("DispatchViewUpdatesTime", Long.valueOf(this.f30261s));
        map.put("RunStartTime", Long.valueOf(this.f30262t));
        map.put("RunEndTime", Long.valueOf(this.f30263u));
        map.put("BatchedExecutionTime", Long.valueOf(this.f30264v));
        map.put("NonBatchedExecutionTime", Long.valueOf(this.f30265w));
        map.put("NativeModulesThreadCpuTime", Long.valueOf(this.f30266x));
        map.put("CreateViewCount", Long.valueOf(this.f30267y));
        map.put("UpdatePropsCount", Long.valueOf(this.f30268z));
        return map;
    }

    public boolean U() {
        return this.f30250h.isEmpty() && this.f30249g.isEmpty();
    }

    void V() {
        this.f30254l = false;
        com.facebook.react.modules.core.b.h().n(com.facebook.react.modules.core.b.a.DISPATCH_UI, this.f30247e);
        R();
    }

    public void W(InterfaceC2117o0 interfaceC2117o0) {
        this.f30250h.add(0, new q(interfaceC2117o0));
    }

    public void X() {
        this.f30256n = true;
        this.f30258p = 0L;
        this.f30267y = 0L;
        this.f30268z = 0L;
    }

    void Y() {
        this.f30254l = true;
        com.facebook.react.modules.core.b.h().k(com.facebook.react.modules.core.b.a.DISPATCH_UI, this.f30247e);
    }

    public void Z(p190n6.a aVar) {
        this.f30253k = aVar;
    }

    public void y(int i10, View view) {
        this.f30244b.addRootView(i10, view);
    }

    public void z(int i10, long j10, long j11) {
        ArrayList arrayList;
        ArrayList arrayList2;
        E6.b.a(0L, "UIViewOperationQueue.dispatchViewUpdates").a("batchId", i10).c();
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            ArrayDeque arrayDeque = null;
            if (this.f30249g.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = this.f30249g;
                this.f30249g = new ArrayList();
            }
            if (this.f30250h.isEmpty()) {
                arrayList2 = null;
            } else {
                ArrayList arrayList3 = this.f30250h;
                this.f30250h = new ArrayList();
                arrayList2 = arrayList3;
            }
            synchronized (this.f30246d) {
                try {
                    if (!this.f30252j.isEmpty()) {
                        arrayDeque = this.f30252j;
                        this.f30252j = new ArrayDeque();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            p190n6.a aVar = this.f30253k;
            if (aVar != null) {
                aVar.b();
            }
            a aVar2 = new a(i10, arrayList, arrayDeque, arrayList2, j10, j11, jUptimeMillis, jCurrentThreadTimeMillis);
            E6.b.a(0L, "acquiring mDispatchRunnablesLock").a("batchId", i10).c();
            synchronized (this.f30245c) {
                E6.a.i(0L);
                this.f30251i.add(aVar2);
            }
            if (!this.f30254l) {
                UiThreadUtil.runOnUiThread(new b(this.f30248f));
            }
            E6.a.i(0L);
        } catch (Throwable th2) {
            E6.a.i(0L);
            throw th2;
        }
    }
}
