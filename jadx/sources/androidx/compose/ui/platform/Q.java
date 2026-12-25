package androidx.compose.ui.platform;

import G.InterfaceC0853r0;
import Na.C1192m;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends p336xc.J {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final c f22317C = new c(null);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int f22318D = 8;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Lazy f22319E = Ma.j.b(a.f22331r);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final ThreadLocal f22320F = new b();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final d f22321A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final InterfaceC0853r0 f22322B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Choreographer f22323s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Handler f22324t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f22325u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C1192m f22326v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f22327w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f22328x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f22329y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f22330z;

    static final class a extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f22331r = new a();

        /* JADX INFO: renamed from: androidx.compose.ui.platform.Q$a$a, reason: collision with other inner class name */
        static final class C0307a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f22332u;

            C0307a(Qa.e eVar) {
                super(2, eVar);
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new C0307a(eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Ra.b.e();
                if (this.f22332u != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return Choreographer.getInstance();
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((C0307a) m(n10, eVar)).t(Ma.D.f10906a);
            }
        }

        a() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Qa.i invoke() {
            Q q10 = new Q(S.b() ? Choreographer.getInstance() : (Choreographer) AbstractC3145i.e(C3134c0.c(), new C0307a(null)), p016b1.f.a(Looper.getMainLooper()), null);
            return q10.R0(q10.i1());
        }
    }

    public static final class b extends ThreadLocal {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Qa.i initialValue() {
            Choreographer choreographer = Choreographer.getInstance();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                throw new IllegalStateException("no Looper on this thread");
            }
            Q q10 = new Q(choreographer, p016b1.f.a(looperMyLooper), null);
            return q10.R0(q10.i1());
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Qa.i a() {
            if (S.b()) {
                return b();
            }
            Qa.i iVar = (Qa.i) Q.f22320F.get();
            if (iVar != null) {
                return iVar;
            }
            throw new IllegalStateException("no AndroidUiDispatcher for this thread");
        }

        public final Qa.i b() {
            return (Qa.i) Q.f22319E.getValue();
        }

        private c() {
        }
    }

    public static final class d implements Choreographer.FrameCallback, Runnable {
        d() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            Q.this.f22324t.removeCallbacks(this);
            Q.this.l1();
            Q.this.k1(j10);
        }

        @Override // java.lang.Runnable
        public void run() {
            Q.this.l1();
            Object obj = Q.this.f22325u;
            Q q10 = Q.this;
            synchronized (obj) {
                try {
                    if (q10.f22327w.isEmpty()) {
                        q10.h1().removeFrameCallback(this);
                        q10.f22330z = false;
                    }
                    Ma.D d10 = Ma.D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public /* synthetic */ Q(Choreographer choreographer, Handler handler, DefaultConstructorMarker defaultConstructorMarker) {
        this(choreographer, handler);
    }

    private final Runnable j1() {
        Runnable runnable;
        synchronized (this.f22325u) {
            runnable = (Runnable) this.f22326v.C();
        }
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k1(long j10) {
        synchronized (this.f22325u) {
            if (this.f22330z) {
                this.f22330z = false;
                List list = this.f22327w;
                this.f22327w = this.f22328x;
                this.f22328x = list;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Choreographer.FrameCallback) list.get(i10)).doFrame(j10);
                }
                list.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l1() {
        boolean z10;
        do {
            Runnable runnableJ1 = j1();
            while (runnableJ1 != null) {
                runnableJ1.run();
                runnableJ1 = j1();
            }
            synchronized (this.f22325u) {
                if (this.f22326v.isEmpty()) {
                    z10 = false;
                    this.f22329y = false;
                } else {
                    z10 = true;
                }
            }
        } while (z10);
    }

    @Override // p336xc.J
    public void V0(Qa.i iVar, Runnable runnable) {
        synchronized (this.f22325u) {
            try {
                this.f22326v.addLast(runnable);
                if (!this.f22329y) {
                    this.f22329y = true;
                    this.f22324t.post(this.f22321A);
                    if (!this.f22330z) {
                        this.f22330z = true;
                        this.f22323s.postFrameCallback(this.f22321A);
                    }
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Choreographer h1() {
        return this.f22323s;
    }

    public final InterfaceC0853r0 i1() {
        return this.f22322B;
    }

    public final void m1(Choreographer.FrameCallback frameCallback) {
        synchronized (this.f22325u) {
            try {
                this.f22327w.add(frameCallback);
                if (!this.f22330z) {
                    this.f22330z = true;
                    this.f22323s.postFrameCallback(this.f22321A);
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n1(Choreographer.FrameCallback frameCallback) {
        synchronized (this.f22325u) {
            this.f22327w.remove(frameCallback);
        }
    }

    private Q(Choreographer choreographer, Handler handler) {
        this.f22323s = choreographer;
        this.f22324t = handler;
        this.f22325u = new Object();
        this.f22326v = new C1192m();
        this.f22327w = new ArrayList();
        this.f22328x = new ArrayList();
        this.f22321A = new d();
        this.f22322B = new T(choreographer, this);
    }
}
