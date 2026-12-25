package A8;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: A8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0625b extends AbstractC0627d {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final a f240W = new a(null);

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final double f241X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final double f242Y;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private Handler f247S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f248T;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private VelocityTracker f250V;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f243O = 1;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f244P = 1;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final long f245Q = 800;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final long f246R = 2000;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final Runnable f249U = new Runnable() { // from class: A8.a
        @Override // java.lang.Runnable
        public final void run() {
            C0625b.X0(this.f239q);
        }
    };

    /* JADX INFO: renamed from: A8.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: A8.b$b, reason: collision with other inner class name */
    public static final class C0001b extends AbstractC0627d.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f251d = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f252b = C0625b.class;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f253c = "FlingGestureHandler";

        /* JADX INFO: renamed from: A8.b$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        @Override // A8.AbstractC0627d.c
        public String d() {
            return this.f253c;
        }

        @Override // A8.AbstractC0627d.c
        public Class e() {
            return this.f252b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C0625b a(Context context) {
            return new C0625b();
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public B8.a c(C0625b c0625b) {
            p026bb.n.g(c0625b, "handler");
            return new B8.a(c0625b);
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(C0625b c0625b, ReadableMap readableMap) {
            p026bb.n.g(c0625b, "handler");
            p026bb.n.g(readableMap, "config");
            super.f(c0625b, readableMap);
            if (readableMap.hasKey("numberOfPointers")) {
                c0625b.Z0(readableMap.getInt("numberOfPointers"));
            }
            if (readableMap.hasKey("direction")) {
                c0625b.Y0(readableMap.getInt("direction"));
            }
        }
    }

    static {
        k kVar = k.f321a;
        f241X = kVar.a(30.0d);
        f242Y = kVar.a(60.0d);
    }

    private final void V0(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        p026bb.n.d(velocityTracker);
        velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    private final void W0(MotionEvent motionEvent) {
        if (b1(motionEvent)) {
            return;
        }
        D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(C0625b c0625b) {
        c0625b.D();
    }

    private final void a1(MotionEvent motionEvent) {
        this.f250V = VelocityTracker.obtain();
        p();
        this.f248T = 1;
        Handler handler = this.f247S;
        if (handler == null) {
            this.f247S = new Handler(Looper.getMainLooper());
        } else {
            p026bb.n.d(handler);
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.f247S;
        p026bb.n.d(handler2);
        handler2.postDelayed(this.f249U, this.f245Q);
    }

    private final boolean b1(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        V0(this.f250V, motionEvent);
        C.a aVar = C.f224f;
        VelocityTracker velocityTracker = this.f250V;
        p026bb.n.d(velocityTracker);
        C cB = aVar.b(velocityTracker);
        Integer[] numArr = {2, 1, 4, 8};
        ArrayList arrayList = new ArrayList(4);
        for (int i10 = 0; i10 < 4; i10++) {
            arrayList.add(Boolean.valueOf(c1(this, cB, numArr[i10].intValue(), f241X)));
        }
        Integer[] numArr2 = {5, 9, 6, 10};
        ArrayList arrayList2 = new ArrayList(4);
        for (int i11 = 0; i11 < 4; i11++) {
            arrayList2.add(Boolean.valueOf(c1(this, cB, numArr2[i11].intValue(), f242Y)));
        }
        if (arrayList.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            if (((Boolean) it.next()).booleanValue()) {
                z10 = true;
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            z11 = false;
            break;
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z11 = false;
                break;
            }
            if (((Boolean) it2.next()).booleanValue()) {
                z11 = true;
                break;
            }
        }
        boolean z12 = z10 | z11;
        boolean z13 = cB.k() > ((double) this.f246R);
        if (this.f248T != this.f243O || !z12 || !z13) {
            return false;
        }
        Handler handler = this.f247S;
        p026bb.n.d(handler);
        handler.removeCallbacksAndMessages(null);
        k();
        return true;
    }

    private static final boolean c1(C0625b c0625b, C c10, int i10, double d10) {
        return (c0625b.f244P & i10) == i10 && c10.l(C.f224f.a(i10), d10);
    }

    public final void Y0(int i10) {
        this.f244P = i10;
    }

    public final void Z0(int i10) {
        this.f243O = i10;
    }

    @Override // A8.AbstractC0627d
    protected void j0() {
        Handler handler = this.f247S;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // A8.AbstractC0627d
    public void l(boolean z10) {
        super.l(z10);
        B();
    }

    @Override // A8.AbstractC0627d
    protected void l0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        p026bb.n.g(motionEvent, "event");
        p026bb.n.g(motionEvent2, "sourceEvent");
        if (J0(motionEvent2)) {
            int iS = S();
            if (iS == 0) {
                a1(motionEvent2);
            }
            if (iS == 2) {
                b1(motionEvent2);
                if (motionEvent2.getPointerCount() > this.f248T) {
                    this.f248T = motionEvent2.getPointerCount();
                }
                if (motionEvent2.getActionMasked() == 1) {
                    W0(motionEvent2);
                }
            }
        }
    }

    @Override // A8.AbstractC0627d
    protected void o0() {
        VelocityTracker velocityTracker = this.f250V;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f250V = null;
        Handler handler = this.f247S;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // A8.AbstractC0627d
    public void s0() {
        super.s0();
        this.f243O = 1;
        this.f244P = 1;
    }
}
