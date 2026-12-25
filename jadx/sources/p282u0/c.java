package p282u0;

import G.AbstractC0856s0;
import K0.p;
import Ma.D;
import Ma.g;
import Ma.r;
import Sa.m;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.View;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p001a0.s0;
import p296v0.s;
import p296v0.x;
import p336xc.AbstractC3149k;
import p336xc.I0;
import p336xc.N;
import p336xc.O;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f43358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f43359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f43360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final View f43361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N f43362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f43363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f43364g;

    public interface a {
        void a();

        void b();
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f43365u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Runnable f43367w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Runnable runnable, Qa.e eVar) {
            super(2, eVar);
            this.f43367w = runnable;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return c.this.new b(this.f43367w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f43365u;
            if (i10 == 0) {
                r.b(obj);
                g gVar = c.this.f43363f;
                this.f43365u = 1;
                if (gVar.g(0.0f, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            c.this.f43360c.b();
            this.f43367w.run();
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX INFO: renamed from: u0.c$c, reason: collision with other inner class name */
    static final class C0587c extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f43368u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ ScrollCaptureSession f43370w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Rect f43371x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Consumer f43372y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0587c(ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, Qa.e eVar) {
            super(2, eVar);
            this.f43370w = scrollCaptureSession;
            this.f43371x = rect;
            this.f43372y = consumer;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return c.this.new C0587c(this.f43370w, this.f43371x, this.f43372y, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f43368u;
            if (i10 == 0) {
                r.b(obj);
                c cVar = c.this;
                ScrollCaptureSession scrollCaptureSession = this.f43370w;
                p pVarD = s0.d(this.f43371x);
                this.f43368u = 1;
                obj = cVar.e(scrollCaptureSession, pVarD, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            this.f43372y.accept(s0.a((p) obj));
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((C0587c) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class d extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f43373t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f43374u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f43375v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f43376w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f43377x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f43379z;

        d(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f43377x = obj;
            this.f43379z |= Integer.MIN_VALUE;
            return c.this.e(null, null, this);
        }
    }

    static final class f extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f43381u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f43382v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ float f43383w;

        f(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            f fVar = c.this.new f(eVar);
            fVar.f43383w = ((Number) obj).floatValue();
            return fVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            int i10 = this.f43382v;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z10 = this.f43381u;
                r.b(obj);
                long jT = ((Z.e) obj).t();
                return Sa.b.b(z10 ? -Float.intBitsToFloat((int) (jT & 4294967295L)) : Float.intBitsToFloat((int) (jT & 4294967295L)));
            }
            r.b(obj);
            if (m.c(c.this.f43358a) == null) {
                p156l0.a.c("Required value was null.");
                throw new g();
            }
            android.support.v4.media.session.b.a(c.this.f43358a.y().q(x.f44485a.L()));
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return z(((Number) obj).floatValue(), (Qa.e) obj2);
        }

        public final Object z(float f10, Qa.e eVar) {
            return ((f) m(Float.valueOf(f10), eVar)).t(D.f10906a);
        }
    }

    public c(s sVar, p pVar, N n10, a aVar, View view) {
        this.f43358a = sVar;
        this.f43359b = pVar;
        this.f43360c = aVar;
        this.f43361d = view;
        this.f43362e = O.h(n10, p282u0.f.f43387q);
        this.f43363f = new g(pVar.e(), new f(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ScrollCaptureSession scrollCaptureSession, p pVar, Qa.e eVar) {
        d dVar;
        int iH;
        int iD;
        p pVar2;
        int i10;
        ScrollCaptureSession scrollCaptureSession2;
        int i11;
        int iC;
        int iC2;
        p pVarC;
        Canvas canvasLockHardwareCanvas;
        if (eVar instanceof d) {
            dVar = (d) eVar;
            int i12 = dVar.f43379z;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                dVar.f43379z = i12 - Integer.MIN_VALUE;
            } else {
                dVar = new d(eVar);
            }
        } else {
            dVar = new d(eVar);
        }
        Object obj = dVar.f43377x;
        Object objE = Ra.b.e();
        int i13 = dVar.f43379z;
        if (i13 == 0) {
            r.b(obj);
            iH = pVar.h();
            iD = pVar.d();
            g gVar = this.f43363f;
            dVar.f43373t = scrollCaptureSession;
            dVar.f43374u = pVar;
            dVar.f43375v = iH;
            dVar.f43376w = iD;
            dVar.f43379z = 1;
            if (gVar.f(iH, iD, dVar) != objE) {
            }
            return objE;
        }
        if (i13 == 1) {
            int i14 = dVar.f43376w;
            int i15 = dVar.f43375v;
            p pVar3 = (p) dVar.f43374u;
            ScrollCaptureSession scrollCaptureSessionA = p282u0.a.a(dVar.f43373t);
            r.b(obj);
            iH = i15;
            pVar = pVar3;
            iD = i14;
            scrollCaptureSession = scrollCaptureSessionA;
        } else {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = dVar.f43376w;
            i10 = dVar.f43375v;
            p pVar4 = (p) dVar.f43374u;
            ScrollCaptureSession scrollCaptureSessionA2 = p282u0.a.a(dVar.f43373t);
            r.b(obj);
            scrollCaptureSession2 = scrollCaptureSessionA2;
            pVar2 = pVar4;
        }
        iC = this.f43363f.c(i10);
        iC2 = this.f43363f.c(i11);
        pVarC = p.c(pVar2, 0, iC, 0, iC2, 5, null);
        if (iC == iC2) {
            return p.f8091e.a();
        }
        canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-pVarC.f(), -pVarC.h());
            canvasLockHardwareCanvas.translate(-this.f43359b.f(), -this.f43359b.h());
            this.f43361d.getRootView().draw(canvasLockHardwareCanvas);
            return pVarC.l(0, p055db.a.c(this.f43363f.b()));
        } finally {
            scrollCaptureSession2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        e eVar2 = e.f43380r;
        dVar.f43373t = scrollCaptureSession;
        dVar.f43374u = pVar;
        dVar.f43375v = iH;
        dVar.f43376w = iD;
        dVar.f43379z = 2;
        if (AbstractC0856s0.b(eVar2, dVar) != objE) {
            pVar2 = pVar;
            i10 = iH;
            scrollCaptureSession2 = scrollCaptureSession;
            i11 = iD;
            iC = this.f43363f.c(i10);
            iC2 = this.f43363f.c(i11);
            pVarC = p.c(pVar2, 0, iC, 0, iC2, 5, null);
            if (iC == iC2) {
                return p.f8091e.a();
            }
            canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-pVarC.f(), -pVarC.h());
            canvasLockHardwareCanvas.translate(-this.f43359b.f(), -this.f43359b.h());
            this.f43361d.getRootView().draw(canvasLockHardwareCanvas);
            return pVarC.l(0, p055db.a.c(this.f43363f.b()));
        }
        return objE;
    }

    public void onScrollCaptureEnd(Runnable runnable) {
        AbstractC3149k.d(this.f43362e, I0.f45301r, null, new b(runnable, null), 2, null);
    }

    public void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        p282u0.e.c(this.f43362e, cancellationSignal, new C0587c(scrollCaptureSession, rect, consumer, null));
    }

    public void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(s0.a(this.f43359b));
    }

    public void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f43363f.d();
        this.f43364g = 0;
        this.f43360c.a();
        runnable.run();
    }

    static final class e extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final e f43380r = new e();

        e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a(((Number) obj).longValue());
            return D.f10906a;
        }

        public final void a(long j10) {
        }
    }
}
