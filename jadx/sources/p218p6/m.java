package p218p6;

import android.os.Handler;
import android.view.Choreographer;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.EventEmitterImpl;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements EventDispatcher, LifecycleEventListener {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final a f41108x = new a(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Handler f41109y = UiThreadUtil.getUiThreadHandler();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ReactApplicationContext f41110q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final EventEmitterImpl f41111r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final CopyOnWriteArrayList f41112s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final CopyOnWriteArrayList f41113t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f41114u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f41115v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f41116w;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class b implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private volatile boolean f41117q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f41118r;

        public b() {
        }

        private final void b() {
            com.facebook.react.modules.core.b.f29661f.a().k(com.facebook.react.modules.core.b.a.TIMERS_EVENTS, m.this.f41114u);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(b bVar) {
            bVar.c();
        }

        public final void c() {
            if (this.f41117q) {
                return;
            }
            this.f41117q = true;
            b();
        }

        public final void d() {
            if (this.f41117q) {
                return;
            }
            if (m.this.f41110q.isOnUiQueueThread()) {
                c();
            } else {
                m.this.f41110q.runOnUiQueueThread(new Runnable() { // from class: p6.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.b.e(this.f41120q);
                    }
                });
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            UiThreadUtil.assertOnUiThread();
            if (this.f41118r) {
                this.f41117q = false;
            } else {
                b();
            }
            E6.a.c(0L, "BatchEventDispatchedListeners");
            try {
                Iterator it = m.this.f41113t.iterator();
                n.f(it, "iterator(...)");
                while (it.hasNext()) {
                    ((p218p6.a) it.next()).onBatchEventDispatched();
                }
                E6.a.i(0L);
            } catch (Throwable th) {
                E6.a.i(0L);
                throw th;
            }
        }

        public final void f() {
            this.f41118r = false;
        }

        public final void g() {
            this.f41118r = true;
        }
    }

    public m(ReactApplicationContext reactApplicationContext, RCTModernEventEmitter rCTModernEventEmitter) {
        n.g(reactApplicationContext, "reactContext");
        n.g(rCTModernEventEmitter, "fabricEventEmitter");
        this.f41110q = reactApplicationContext;
        EventEmitterImpl eventEmitterImpl = new EventEmitterImpl(reactApplicationContext);
        this.f41111r = eventEmitterImpl;
        this.f41112s = new CopyOnWriteArrayList();
        this.f41113t = new CopyOnWriteArrayList();
        this.f41114u = new b();
        this.f41116w = new Runnable() { // from class: p6.l
            @Override // java.lang.Runnable
            public final void run() {
                m.m(this.f41107q);
            }
        };
        reactApplicationContext.addLifecycleEventListener(this);
        eventEmitterImpl.registerFabricEventEmitter(rCTModernEventEmitter);
    }

    private final void k() {
        UiThreadUtil.assertOnUiThread();
        if (!Q5.b.y()) {
            this.f41114u.g();
        } else {
            this.f41115v = false;
            f41109y.removeCallbacks(this.f41116w);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(m mVar) {
        mVar.f41115v = false;
        E6.a.c(0L, "BatchEventDispatchedListeners");
        try {
            Iterator it = mVar.f41113t.iterator();
            n.f(it, "iterator(...)");
            while (it.hasNext()) {
                ((p218p6.a) it.next()).onBatchEventDispatched();
            }
            E6.a.i(0L);
        } catch (Throwable th) {
            E6.a.i(0L);
            throw th;
        }
    }

    private final void n(d dVar) {
        E6.a.c(0L, "FabricEventDispatcher.dispatchSynchronous('" + dVar.b() + "')");
        try {
            UIManager uIManagerG = C2121q0.g(this.f41110q, 2);
            if (uIManagerG instanceof u) {
                ((u) uIManagerG).receiveEvent(dVar.m(), dVar.p(), dVar.b(), dVar.c(), dVar.u(), dVar.t(), true);
            } else {
                ReactSoftExceptionLogger.logSoftException("FabricEventDispatcher", new IllegalStateException("Fabric UIManager expected to implement SynchronousEventReceiver."));
            }
        } finally {
            E6.a.i(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(m mVar) {
        mVar.k();
    }

    private final void r() {
        if (!Q5.b.y()) {
            this.f41114u.d();
        } else {
            if (this.f41115v) {
                return;
            }
            this.f41115v = true;
            f41109y.postAtFrontOfQueue(this.f41116w);
        }
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void a(i iVar) {
        n.g(iVar, "listener");
        this.f41112s.remove(iVar);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void b() {
        o();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void c(i iVar) {
        n.g(iVar, "listener");
        this.f41112s.add(iVar);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void d(d dVar) {
        n.g(dVar, "event");
        Iterator it = this.f41112s.iterator();
        n.f(it, "iterator(...)");
        while (it.hasNext()) {
            ((i) it.next()).onEventDispatch(dVar);
        }
        if (dVar.s()) {
            n(dVar);
        } else {
            dVar.f(this.f41111r);
        }
        dVar.g();
        r();
    }

    public void j(p218p6.a aVar) {
        n.g(aVar, "listener");
        this.f41113t.add(aVar);
    }

    public void l() {
        r();
    }

    public final void o() {
        this.f41111r.registerFabricEventEmitter(null);
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: p6.k
            @Override // java.lang.Runnable
            public final void run() {
                m.p(this.f41106q);
            }
        });
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        k();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        k();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        r();
        if (Q5.b.y()) {
            return;
        }
        this.f41114u.f();
    }

    public void q(p218p6.a aVar) {
        n.g(aVar, "listener");
        this.f41113t.remove(aVar);
    }
}
