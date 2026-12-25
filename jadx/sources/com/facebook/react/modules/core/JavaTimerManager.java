package com.facebook.react.modules.core;

import E5.j;
import Ma.D;
import android.util.SparseArray;
import android.view.Choreographer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.core.JavaTimerManager;
import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public class JavaTimerManager implements LifecycleEventListener, S5.d {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final a f29634G = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final c f29635A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private b f29636B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f29637C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f29638D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f29639E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final PriorityQueue f29640F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ReactApplicationContext f29641q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Z5.c f29642r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.facebook.react.modules.core.b f29643s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final M5.e f29644t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f29645u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Object f29646v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final SparseArray f29647w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AtomicBoolean f29648x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AtomicBoolean f29649y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final e f29650z;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(d dVar, long j10) {
            return !dVar.b() && ((long) dVar.a()) < j10;
        }

        private a() {
        }
    }

    private final class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final long f29651q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private volatile boolean f29652r;

        public b(long j10) {
            this.f29651q = j10;
        }

        public final void a() {
            this.f29652r = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            if (this.f29652r) {
                return;
            }
            long jC = j.c() - (this.f29651q / ((long) 1000000));
            long jA = j.a() - jC;
            if (16.666666f - jC < 1.0f) {
                return;
            }
            Object obj = JavaTimerManager.this.f29646v;
            JavaTimerManager javaTimerManager = JavaTimerManager.this;
            synchronized (obj) {
                z10 = javaTimerManager.f29639E;
                D d10 = D.f10906a;
            }
            if (z10) {
                JavaTimerManager.this.f29642r.callIdleCallbacks(jA);
            }
            JavaTimerManager.this.f29636B = null;
        }
    }

    private final class c implements Choreographer.FrameCallback {
        public c() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            if (!JavaTimerManager.this.f29648x.get() || JavaTimerManager.this.f29649y.get()) {
                b bVar = JavaTimerManager.this.f29636B;
                if (bVar != null) {
                    bVar.a();
                }
                JavaTimerManager javaTimerManager = JavaTimerManager.this;
                javaTimerManager.f29636B = javaTimerManager.new b(j10);
                JavaTimerManager.this.f29641q.runOnJSQueueThread(JavaTimerManager.this.f29636B);
                JavaTimerManager.this.f29643s.k(com.facebook.react.modules.core.b.a.IDLE_EVENT, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f29655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f29656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f29657c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f29658d;

        public d(int i10, long j10, int i11, boolean z10) {
            this.f29655a = i10;
            this.f29656b = j10;
            this.f29657c = i11;
            this.f29658d = z10;
        }

        public final int a() {
            return this.f29657c;
        }

        public final boolean b() {
            return this.f29658d;
        }

        public final long c() {
            return this.f29656b;
        }

        public final int d() {
            return this.f29655a;
        }

        public final void e(long j10) {
            this.f29656b = j10;
        }
    }

    private final class e implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private WritableArray f29659q;

        public e() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            d dVar;
            if (!JavaTimerManager.this.f29648x.get() || JavaTimerManager.this.f29649y.get()) {
                long j11 = j10 / ((long) 1000000);
                Object obj = JavaTimerManager.this.f29645u;
                JavaTimerManager javaTimerManager = JavaTimerManager.this;
                synchronized (obj) {
                    while (!javaTimerManager.f29640F.isEmpty()) {
                        try {
                            Object objPeek = javaTimerManager.f29640F.peek();
                            n.d(objPeek);
                            if (((d) objPeek).c() >= j11 || (dVar = (d) javaTimerManager.f29640F.poll()) == null) {
                                break;
                                break;
                            }
                            if (this.f29659q == null) {
                                this.f29659q = Arguments.createArray();
                            }
                            WritableArray writableArray = this.f29659q;
                            if (writableArray != null) {
                                writableArray.pushInt(dVar.d());
                            }
                            if (dVar.b()) {
                                dVar.e(((long) dVar.a()) + j11);
                                javaTimerManager.f29640F.add(dVar);
                            } else {
                                javaTimerManager.f29647w.remove(dVar.d());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    D d10 = D.f10906a;
                }
                WritableArray writableArray2 = this.f29659q;
                if (writableArray2 != null) {
                    JavaTimerManager.this.f29642r.callTimers(writableArray2);
                    this.f29659q = null;
                }
                JavaTimerManager.this.f29643s.k(com.facebook.react.modules.core.b.a.TIMERS_EVENTS, this);
            }
        }
    }

    public JavaTimerManager(ReactApplicationContext reactApplicationContext, Z5.c cVar, com.facebook.react.modules.core.b bVar, M5.e eVar) {
        n.g(reactApplicationContext, "reactApplicationContext");
        n.g(cVar, "javaScriptTimerExecutor");
        n.g(bVar, "reactChoreographer");
        n.g(eVar, "devSupportManager");
        this.f29641q = reactApplicationContext;
        this.f29642r = cVar;
        this.f29643s = bVar;
        this.f29644t = eVar;
        this.f29645u = new Object();
        this.f29646v = new Object();
        this.f29647w = new SparseArray();
        this.f29648x = new AtomicBoolean(true);
        this.f29649y = new AtomicBoolean(false);
        this.f29650z = new e();
        this.f29635A = new c();
        final Function2 function2 = new Function2() { // from class: com.facebook.react.modules.core.a
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return Integer.valueOf(JavaTimerManager.B((JavaTimerManager.d) obj, (JavaTimerManager.d) obj2));
            }
        };
        this.f29640F = new PriorityQueue(11, new Comparator() { // from class: Z5.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return JavaTimerManager.C(function2, obj, obj2);
            }
        });
        reactApplicationContext.addLifecycleEventListener(this);
        S5.c.f16194g.a(reactApplicationContext).c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(JavaTimerManager javaTimerManager, boolean z10) {
        synchronized (javaTimerManager.f29646v) {
            try {
                if (z10) {
                    javaTimerManager.z();
                } else {
                    javaTimerManager.r();
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int B(d dVar, d dVar2) {
        return p055db.a.a(dVar.c() - dVar2.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int C(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.w(obj, obj2)).intValue();
    }

    private final void r() {
        if (this.f29638D) {
            this.f29643s.n(com.facebook.react.modules.core.b.a.IDLE_EVENT, this.f29635A);
            this.f29638D = false;
        }
    }

    private final void s() {
        S5.c cVarA = S5.c.f16194g.a(this.f29641q);
        if (this.f29637C && this.f29648x.get() && !cVarA.f()) {
            this.f29643s.n(com.facebook.react.modules.core.b.a.TIMERS_EVENTS, this.f29650z);
            this.f29637C = false;
        }
    }

    private final void v() {
        if (!this.f29648x.get() || this.f29649y.get()) {
            return;
        }
        s();
    }

    private final void w() {
        synchronized (this.f29646v) {
            try {
                if (this.f29639E) {
                    z();
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void y() {
        if (this.f29637C) {
            return;
        }
        this.f29643s.k(com.facebook.react.modules.core.b.a.TIMERS_EVENTS, this.f29650z);
        this.f29637C = true;
    }

    private final void z() {
        if (this.f29638D) {
            return;
        }
        this.f29643s.k(com.facebook.react.modules.core.b.a.IDLE_EVENT, this.f29635A);
        this.f29638D = true;
    }

    @Override // S5.d
    public void a(int i10) {
        if (this.f29649y.getAndSet(true)) {
            return;
        }
        y();
        w();
    }

    @Override // S5.d
    public void b(int i10) {
        if (S5.c.f16194g.a(this.f29641q).f()) {
            return;
        }
        this.f29649y.set(false);
        s();
        v();
    }

    public void createTimer(int i10, long j10, boolean z10) {
        d dVar = new d(i10, (j.b() / ((long) 1000000)) + j10, (int) j10, z10);
        synchronized (this.f29645u) {
            this.f29640F.add(dVar);
            this.f29647w.put(i10, dVar);
            D d10 = D.f10906a;
        }
    }

    public void deleteTimer(int i10) {
        synchronized (this.f29645u) {
            d dVar = (d) this.f29647w.get(i10);
            if (dVar == null) {
                return;
            }
            this.f29647w.remove(i10);
            this.f29640F.remove(dVar);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        s();
        v();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.f29648x.set(true);
        s();
        v();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.f29648x.set(false);
        y();
        w();
    }

    public void setSendIdleEvents(final boolean z10) {
        synchronized (this.f29646v) {
            this.f29639E = z10;
            D d10 = D.f10906a;
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: Z5.e
            @Override // java.lang.Runnable
            public final void run() {
                JavaTimerManager.A(this.f19540q, z10);
            }
        });
    }

    public void t(int i10, int i11, double d10, boolean z10) {
        long jA = j.a();
        long j10 = (long) d10;
        if (this.f29644t.n() && Math.abs(j10 - jA) > 60000) {
            this.f29642r.emitTimeDriftWarning("Debugger and device times have drifted by more than 60s. Please correct this by running adb shell \"date `date +%m%d%H%M%Y.%S`\" on your debugger machine.");
        }
        long jMax = Math.max(0L, (j10 - jA) + ((long) i11));
        if (i11 != 0 || z10) {
            createTimer(i10, jMax, z10);
            return;
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        n.f(writableArrayCreateArray, "createArray(...)");
        writableArrayCreateArray.pushInt(i10);
        this.f29642r.callTimers(writableArrayCreateArray);
    }

    public final boolean u(long j10) {
        synchronized (this.f29645u) {
            d dVar = (d) this.f29640F.peek();
            if (dVar == null) {
                return false;
            }
            if (f29634G.b(dVar, j10)) {
                return true;
            }
            Iterator it = this.f29640F.iterator();
            n.f(it, "iterator(...)");
            while (it.hasNext()) {
                d dVar2 = (d) it.next();
                a aVar = f29634G;
                n.d(dVar2);
                if (aVar.b(dVar2, j10)) {
                    return true;
                }
            }
            D d10 = D.f10906a;
            return false;
        }
    }

    public void x() {
        S5.c.f16194g.a(this.f29641q).h(this);
        this.f29641q.removeLifecycleEventListener(this);
        s();
        r();
    }
}
