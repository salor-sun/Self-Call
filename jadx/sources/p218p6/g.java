package p218p6;

import Ma.D;
import android.util.LongSparseArray;
import android.view.Choreographer;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.EventEmitterImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements EventDispatcher, LifecycleEventListener {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final a f41083G = new a(null);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final Comparator f41084H = new Comparator() { // from class: p6.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return g.g((d) obj, (d) obj2);
        }
    };

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final AtomicInteger f41085A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private d[] f41086B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f41087C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final EventEmitterImpl f41088D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private short f41089E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private volatile boolean f41090F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ReactApplicationContext f41091q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f41092r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f41093s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final LongSparseArray f41094t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map f41095u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final b f41096v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ArrayList f41097w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final CopyOnWriteArrayList f41098x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final CopyOnWriteArrayList f41099y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final c f41100z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long b(int i10, short s10, short s11) {
            return ((((long) s10) & 65535) << 32) | ((long) i10) | ((((long) s11) & 65535) << 48);
        }

        private a() {
        }
    }

    private final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            E6.a.c(0L, "DispatchEventsRunnable");
            try {
                E6.a.f(0L, "ScheduleDispatchFrameCallback", g.this.f41085A.getAndIncrement());
                g.this.f41090F = false;
                Object obj = g.this.f41093s;
                g gVar = g.this;
                synchronized (obj) {
                    try {
                        if (gVar.f41087C > 0) {
                            if (gVar.f41087C > 1) {
                                Arrays.sort(gVar.f41086B, 0, gVar.f41087C, g.f41084H);
                            }
                            int i10 = gVar.f41087C;
                            for (int i11 = 0; i11 < i10; i11++) {
                                d dVar = gVar.f41086B[i11];
                                if (dVar != null) {
                                    E6.a.f(0L, dVar.b(), dVar.o());
                                    dVar.f(gVar.f41088D);
                                    dVar.g();
                                }
                            }
                            gVar.x();
                            gVar.f41094t.clear();
                        }
                        D d10 = D.f10906a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator it = g.this.f41099y.iterator();
                n.f(it, "iterator(...)");
                while (it.hasNext()) {
                    ((p218p6.a) it.next()).onBatchEventDispatched();
                }
                E6.a.i(0L);
            } catch (Throwable th2) {
                E6.a.i(0L);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private volatile boolean f41102q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f41103r;

        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(c cVar) {
            cVar.b();
        }

        public final void b() {
            if (this.f41102q) {
                return;
            }
            this.f41102q = true;
            e();
        }

        public final void c() {
            if (this.f41102q) {
                return;
            }
            if (g.this.f41091q.isOnUiQueueThread()) {
                b();
            } else {
                g.this.f41091q.runOnUiQueueThread(new Runnable() { // from class: p6.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.c.d(this.f41105q);
                    }
                });
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            UiThreadUtil.assertOnUiThread();
            if (this.f41103r) {
                this.f41102q = false;
            } else {
                e();
            }
            E6.a.c(0L, "ScheduleDispatchFrameCallback");
            try {
                g.this.A();
                if (!g.this.f41090F) {
                    g.this.f41090F = true;
                    E6.a.l(0L, "ScheduleDispatchFrameCallback", g.this.f41085A.get());
                    g.this.f41091q.runOnJSQueueThread(g.this.f41096v);
                }
            } finally {
                E6.a.i(0L);
            }
        }

        public final void e() {
            com.facebook.react.modules.core.b.f29661f.a().k(com.facebook.react.modules.core.b.a.TIMERS_EVENTS, g.this.f41100z);
        }

        public final void f() {
            this.f41103r = true;
        }
    }

    public g(ReactApplicationContext reactApplicationContext) {
        n.g(reactApplicationContext, "reactContext");
        this.f41091q = reactApplicationContext;
        this.f41092r = new Object();
        this.f41093s = new Object();
        this.f41094t = new LongSparseArray();
        this.f41095u = new LinkedHashMap();
        this.f41096v = new b();
        this.f41097w = new ArrayList();
        this.f41098x = new CopyOnWriteArrayList();
        this.f41099y = new CopyOnWriteArrayList();
        this.f41100z = new c();
        this.f41085A = new AtomicInteger();
        this.f41086B = new d[16];
        reactApplicationContext.addLifecycleEventListener(this);
        this.f41088D = new EventEmitterImpl(reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A() {
        synchronized (this.f41092r) {
            synchronized (this.f41093s) {
                try {
                    int size = this.f41097w.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        Object obj = this.f41097w.get(i10);
                        n.f(obj, "get(...)");
                        d dVar = (d) obj;
                        if (dVar.c()) {
                            long jY = y(dVar.p(), dVar.b(), dVar.i());
                            Integer num = (Integer) this.f41094t.get(jY);
                            d dVar2 = null;
                            if (num == null) {
                                this.f41094t.put(jY, Integer.valueOf(this.f41087C));
                            } else {
                                d dVar3 = this.f41086B[num.intValue()];
                                if (dVar3 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                d dVarD = dVar.d(dVar3);
                                if (dVarD != dVar3) {
                                    this.f41094t.put(jY, Integer.valueOf(this.f41087C));
                                    this.f41086B[num.intValue()] = null;
                                    dVar2 = dVar3;
                                    dVar = dVarD;
                                } else {
                                    dVar2 = dVar;
                                    dVar = null;
                                }
                            }
                            if (dVar != null) {
                                w(dVar);
                            }
                            if (dVar2 != null) {
                                dVar2.g();
                            }
                        } else {
                            w(dVar);
                        }
                    }
                    D d10 = D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f41097w.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(g gVar) {
        gVar.C();
    }

    private final void C() {
        UiThreadUtil.assertOnUiThread();
        this.f41100z.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(d dVar, d dVar2) {
        if (dVar == null && dVar2 == null) {
            return 0;
        }
        if (dVar == null) {
            return -1;
        }
        if (dVar2 == null) {
            return 1;
        }
        long jN = dVar.n() - dVar2.n();
        if (jN == 0) {
            return 0;
        }
        return jN < 0 ? -1 : 1;
    }

    private final void w(d dVar) {
        int i10 = this.f41087C;
        d[] dVarArr = this.f41086B;
        if (i10 == dVarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(dVarArr, dVarArr.length * 2);
            n.f(objArrCopyOf, "copyOf(...)");
            this.f41086B = (d[]) objArrCopyOf;
        }
        d[] dVarArr2 = this.f41086B;
        int i11 = this.f41087C;
        this.f41087C = i11 + 1;
        dVarArr2[i11] = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        Arrays.fill(this.f41086B, 0, this.f41087C, (Object) null);
        this.f41087C = 0;
    }

    private final long y(int i10, String str, short s10) {
        short sShortValue;
        Short sh = (Short) this.f41095u.get(str);
        if (sh != null) {
            sShortValue = sh.shortValue();
        } else {
            short s11 = this.f41089E;
            this.f41089E = (short) (s11 + 1);
            this.f41095u.put(str, Short.valueOf(s11));
            sShortValue = s11;
        }
        return f41083G.b(i10, sShortValue, s10);
    }

    private final void z() {
        this.f41100z.c();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void a(i iVar) {
        n.g(iVar, "listener");
        this.f41098x.remove(iVar);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void b() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: p6.e
            @Override // java.lang.Runnable
            public final void run() {
                g.B(this.f41082q);
            }
        });
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void c(i iVar) {
        n.g(iVar, "listener");
        this.f41098x.add(iVar);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void d(d dVar) {
        n.g(dVar, "event");
        if (!dVar.w()) {
            throw new IllegalArgumentException("Dispatched event hasn't been initialized");
        }
        Iterator it = this.f41098x.iterator();
        n.f(it, "iterator(...)");
        while (it.hasNext()) {
            ((i) it.next()).onEventDispatch(dVar);
        }
        synchronized (this.f41092r) {
            this.f41097w.add(dVar);
            E6.a.l(0L, dVar.b(), dVar.o());
            D d10 = D.f10906a;
        }
        z();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        C();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        C();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        z();
    }
}
