package p218p6;

import android.view.MotionEvent;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p073f1.f;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f41165n = new a(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f41166o = v.class.getSimpleName();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final f f41167p = new f(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MotionEvent f41168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private x f41169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private short f41170k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f41171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f41172m;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final v a(int i10, int i11, x xVar, MotionEvent motionEvent, long j10, float f10, float f11, w wVar) {
            n.g(wVar, "touchEventCoalescingKeyHelper");
            v vVar = (v) v.f41167p.b();
            if (vVar == null) {
                vVar = new v(null);
            }
            v vVar2 = vVar;
            Object objC = A5.a.c(motionEvent);
            n.f(objC, "assertNotNull(...)");
            vVar2.E(i10, i11, xVar, (MotionEvent) objC, j10, f10, f11, wVar);
            return vVar2;
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41173a;

        static {
            int[] iArr = new int[x.values().length];
            try {
                iArr[x.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[x.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f41173a = iArr;
        }
    }

    public /* synthetic */ v(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(int i10, int i11, x xVar, MotionEvent motionEvent, long j10, float f10, float f11, w wVar) {
        super.r(i10, i11, motionEvent.getEventTime());
        short sB = 0;
        SoftAssertions.assertCondition(j10 != Long.MIN_VALUE, "Gesture start time must be initialized");
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            wVar.a(j10);
        } else if (action == 1) {
            wVar.e(j10);
        } else if (action == 2) {
            sB = wVar.b(j10);
        } else if (action == 3) {
            wVar.e(j10);
        } else if (action == 5 || action == 6) {
            wVar.d(j10);
        }
        this.f41168i = MotionEvent.obtain(motionEvent);
        this.f41169j = xVar;
        this.f41170k = sB;
        this.f41171l = f10;
        this.f41172m = f11;
    }

    private final boolean F() {
        if (this.f41168i != null) {
            return true;
        }
        String str = f41166o;
        n.f(str, "TAG");
        ReactSoftExceptionLogger.logSoftException(str, new IllegalStateException("Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"));
        return false;
    }

    public final MotionEvent A() {
        Object objC = A5.a.c(this.f41168i);
        n.f(objC, "assertNotNull(...)");
        return (MotionEvent) objC;
    }

    public final x B() {
        Object objC = A5.a.c(this.f41169j);
        n.f(objC, "assertNotNull(...)");
        return (x) objC;
    }

    public final float C() {
        return this.f41171l;
    }

    public final float D() {
        return this.f41172m;
    }

    @Override // p218p6.d
    public String b() {
        x.a aVar = x.f41175r;
        Object objC = A5.a.c(this.f41169j);
        n.f(objC, "assertNotNull(...)");
        return aVar.a((x) objC);
    }

    @Override // p218p6.d
    public boolean c() {
        x xVar = (x) A5.a.c(this.f41169j);
        int i10 = xVar == null ? -1 : b.f41173a[xVar.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return false;
        }
        if (i10 == 4) {
            return true;
        }
        throw new RuntimeException("Unknown touch event type: " + this.f41169j);
    }

    @Override // p218p6.d
    public void e(RCTEventEmitter rCTEventEmitter) {
        n.g(rCTEventEmitter, "rctEventEmitter");
        if (F()) {
            y.d(rCTEventEmitter, this);
        }
    }

    @Override // p218p6.d
    public void f(RCTModernEventEmitter rCTModernEventEmitter) {
        n.g(rCTModernEventEmitter, "rctEventEmitter");
        if (F()) {
            int iB = p176m6.a.b(p(), m());
            if (iB == 1) {
                y.d(rCTModernEventEmitter, this);
            } else {
                if (iB != 2) {
                    return;
                }
                y.c(rCTModernEventEmitter, this);
            }
        }
    }

    @Override // p218p6.d
    public short i() {
        return this.f41170k;
    }

    @Override // p218p6.d
    public int k() {
        x xVar = this.f41169j;
        if (xVar == null) {
            return 2;
        }
        int i10 = b.f41173a[xVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2 || i10 == 3) {
            return 1;
        }
        if (i10 == 4) {
            return 4;
        }
        throw new Ma.n();
    }

    @Override // p218p6.d
    public void x() {
        MotionEvent motionEvent = this.f41168i;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.f41168i = null;
        try {
            f41167p.a(this);
        } catch (IllegalStateException e10) {
            String str = f41166o;
            n.f(str, "TAG");
            ReactSoftExceptionLogger.logSoftException(str, e10);
        }
    }

    private v() {
    }
}
