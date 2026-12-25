package A8;

import Na.AbstractC1193n;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;

/* JADX INFO: renamed from: A8.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0627d {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final b f255J = new b(null);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final Void f256K = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static MotionEvent.PointerProperties[] f257L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static MotionEvent.PointerCoords[] f258M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static short f259N;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private i f260A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private r f261B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private e f262C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f263D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f264E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f265F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f266G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f267H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f268I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f269a = new int[12];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f279k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private WritableArray f280l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private WritableArray f281m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f282n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f283o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final C0002d[] f284p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f285q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float[] f286r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private short f287s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f288t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f289u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f290v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f291w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f292x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f293y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f294z;

    /* JADX INFO: renamed from: A8.d$a */
    public static final class a extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC0627d abstractC0627d, MotionEvent motionEvent, IllegalArgumentException illegalArgumentException) {
            super(p308vc.q.j("\n    handler: " + E.b(abstractC0627d.getClass()).A() + "\n    state: " + abstractC0627d.S() + "\n    view: " + abstractC0627d.W() + "\n    orchestrator: " + abstractC0627d.P() + "\n    isEnabled: " + abstractC0627d.d0() + "\n    isActive: " + abstractC0627d.Z() + "\n    isAwaiting: " + abstractC0627d.a0() + "\n    trackedPointersCount: " + abstractC0627d.f270b + "\n    trackedPointers: " + AbstractC1193n.m0(abstractC0627d.f269a, ", ", null, null, 0, null, null, 62, null) + "\n    while handling event: " + motionEvent + "\n      "), illegalArgumentException);
            p026bb.n.g(abstractC0627d, "handler");
            p026bb.n.g(motionEvent, "event");
            p026bb.n.g(illegalArgumentException, "e");
        }
    }

    /* JADX INFO: renamed from: A8.d$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(float f10) {
            return !Float.isNaN(f10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(int i10) {
            if (AbstractC0627d.f257L == null) {
                AbstractC0627d.f257L = new MotionEvent.PointerProperties[12];
                AbstractC0627d.f258M = new MotionEvent.PointerCoords[12];
            }
            while (i10 > 0) {
                MotionEvent.PointerProperties[] pointerPropertiesArr = AbstractC0627d.f257L;
                MotionEvent.PointerCoords[] pointerCoordsArr = null;
                if (pointerPropertiesArr == null) {
                    p026bb.n.t("pointerProps");
                    pointerPropertiesArr = null;
                }
                int i11 = i10 - 1;
                if (pointerPropertiesArr[i11] != null) {
                    return;
                }
                MotionEvent.PointerProperties[] pointerPropertiesArr2 = AbstractC0627d.f257L;
                if (pointerPropertiesArr2 == null) {
                    p026bb.n.t("pointerProps");
                    pointerPropertiesArr2 = null;
                }
                pointerPropertiesArr2[i11] = new MotionEvent.PointerProperties();
                MotionEvent.PointerCoords[] pointerCoordsArr2 = AbstractC0627d.f258M;
                if (pointerCoordsArr2 == null) {
                    p026bb.n.t("pointerCoords");
                } else {
                    pointerCoordsArr = pointerCoordsArr2;
                }
                pointerCoordsArr[i11] = new MotionEvent.PointerCoords();
                i10--;
            }
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: A8.d$c */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f295a = new a(null);

        /* JADX INFO: renamed from: A8.d$c$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void b(AbstractC0627d abstractC0627d, ReadableMap readableMap) {
                if (readableMap.getType("hitSlop") == ReadableType.Number) {
                    float fH = J.h(readableMap.getDouble("hitSlop"));
                    abstractC0627d.z0(fH, fH, fH, fH, Float.NaN, Float.NaN);
                    return;
                }
                ReadableMap map = readableMap.getMap("hitSlop");
                p026bb.n.d(map);
                float fH2 = map.hasKey("horizontal") ? J.h(map.getDouble("horizontal")) : Float.NaN;
                float fH3 = fH2;
                float fH4 = map.hasKey("vertical") ? J.h(map.getDouble("vertical")) : Float.NaN;
                float fH5 = fH4;
                if (map.hasKey("left")) {
                    fH2 = J.h(map.getDouble("left"));
                }
                float f10 = fH2;
                if (map.hasKey("top")) {
                    fH4 = J.h(map.getDouble("top"));
                }
                float f11 = fH4;
                if (map.hasKey("right")) {
                    fH3 = J.h(map.getDouble("right"));
                }
                float f12 = fH3;
                if (map.hasKey("bottom")) {
                    fH5 = J.h(map.getDouble("bottom"));
                }
                abstractC0627d.z0(f10, f11, f12, fH5, map.hasKey(Snapshot.WIDTH) ? J.h(map.getDouble(Snapshot.WIDTH)) : Float.NaN, map.hasKey(Snapshot.HEIGHT) ? J.h(map.getDouble(Snapshot.HEIGHT)) : Float.NaN);
            }

            private a() {
            }
        }

        protected abstract AbstractC0627d a(Context context);

        public final AbstractC0627d b(Context context, int i10) {
            AbstractC0627d abstractC0627dA = a(context);
            abstractC0627dA.I0(i10);
            return abstractC0627dA;
        }

        public abstract B8.b c(AbstractC0627d abstractC0627d);

        public abstract String d();

        public abstract Class e();

        public void f(AbstractC0627d abstractC0627d, ReadableMap readableMap) {
            p026bb.n.g(abstractC0627d, "handler");
            p026bb.n.g(readableMap, "config");
            abstractC0627d.s0();
            if (readableMap.hasKey("shouldCancelWhenOutside")) {
                abstractC0627d.G0(readableMap.getBoolean("shouldCancelWhenOutside"));
            }
            if (readableMap.hasKey("enabled")) {
                abstractC0627d.y0(readableMap.getBoolean("enabled"));
            }
            if (readableMap.hasKey("hitSlop")) {
                f295a.b(abstractC0627d, readableMap);
            }
            if (readableMap.hasKey("needsPointerData")) {
                abstractC0627d.C0(readableMap.getBoolean("needsPointerData"));
            }
            if (readableMap.hasKey("manualActivation")) {
                abstractC0627d.f290v = readableMap.getBoolean("manualActivation");
            }
            if (readableMap.hasKey("mouseButton")) {
                abstractC0627d.B0(readableMap.getInt("mouseButton"));
            }
        }
    }

    /* JADX INFO: renamed from: A8.d$d, reason: collision with other inner class name */
    private static final class C0002d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f299d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f300e;

        public C0002d(int i10, float f10, float f11, float f12, float f13) {
            this.f296a = i10;
            this.f297b = f10;
            this.f298c = f11;
            this.f299d = f12;
            this.f300e = f13;
        }

        public final float a() {
            return this.f299d;
        }

        public final float b() {
            return this.f300e;
        }

        public final int c() {
            return this.f296a;
        }

        public final float d() {
            return this.f297b;
        }

        public final float e() {
            return this.f298c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0002d)) {
                return false;
            }
            C0002d c0002d = (C0002d) obj;
            return this.f296a == c0002d.f296a && Float.compare(this.f297b, c0002d.f297b) == 0 && Float.compare(this.f298c, c0002d.f298c) == 0 && Float.compare(this.f299d, c0002d.f299d) == 0 && Float.compare(this.f300e, c0002d.f300e) == 0;
        }

        public final void f(float f10) {
            this.f299d = f10;
        }

        public final void g(float f10) {
            this.f300e = f10;
        }

        public final void h(float f10) {
            this.f297b = f10;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.f296a) * 31) + Float.hashCode(this.f297b)) * 31) + Float.hashCode(this.f298c)) * 31) + Float.hashCode(this.f299d)) * 31) + Float.hashCode(this.f300e);
        }

        public final void i(float f10) {
            this.f298c = f10;
        }

        public String toString() {
            return "PointerData(pointerId=" + this.f296a + ", x=" + this.f297b + ", y=" + this.f298c + ", absoluteX=" + this.f299d + ", absoluteY=" + this.f300e + ")";
        }
    }

    public AbstractC0627d() {
        int[] iArr = new int[2];
        for (int i10 = 0; i10 < 2; i10++) {
            iArr[i10] = 0;
        }
        this.f271c = iArr;
        this.f278j = true;
        C0002d[] c0002dArr = new C0002d[12];
        for (int i11 = 0; i11 < 12; i11++) {
            c0002dArr[i11] = null;
        }
        this.f284p = c0002dArr;
        this.f263D = 3;
    }

    private final void A(MotionEvent motionEvent, MotionEvent motionEvent2) {
        C();
        this.f280l = null;
        this.f282n = 3;
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        this.f284p[pointerId] = new C0002d(pointerId, motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), (motionEvent2.getX(motionEvent.getActionIndex()) + (motionEvent2.getRawX() - motionEvent2.getX())) - this.f271c[0], (motionEvent2.getY(motionEvent.getActionIndex()) + (motionEvent2.getRawY() - motionEvent2.getY())) - this.f271c[1]);
        C0002d c0002d = this.f284p[pointerId];
        p026bb.n.d(c0002d);
        n(c0002d);
        this.f284p[pointerId] = null;
        this.f283o--;
        y();
    }

    private final void C() {
        this.f281m = null;
        for (C0002d c0002d : this.f284p) {
            if (c0002d != null) {
                o(c0002d);
            }
        }
    }

    private final int E() {
        int[] iArr;
        int i10 = 0;
        while (i10 < this.f270b) {
            int i11 = 0;
            while (true) {
                iArr = this.f269a;
                if (i11 >= iArr.length || iArr[i11] == i10) {
                    break;
                }
                i11++;
            }
            if (i11 == iArr.length) {
                break;
            }
            i10++;
        }
        return i10;
    }

    private final void F0(MotionEvent motionEvent) {
        int toolType = motionEvent.getToolType(motionEvent.getActionIndex());
        int i10 = 1;
        if (toolType == 1) {
            i10 = 0;
        } else if (toolType != 2) {
            i10 = 3;
            if (toolType == 3) {
                i10 = 2;
            }
        }
        this.f263D = i10;
    }

    private final Activity H(Context context) {
        if (context instanceof ReactContext) {
            return ((ReactContext) context).getCurrentActivity();
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return H(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(AbstractC0627d abstractC0627d) {
        abstractC0627d.q();
    }

    private final boolean b0(int i10) {
        int i11 = this.f264E;
        if (i11 == 0) {
            return i10 == 1;
        }
        return (i10 & i11) != 0;
    }

    private final boolean e0(int i10) {
        return this.f269a[i10] != -1;
    }

    private final void h0(int i10) {
        UiThreadUtil.assertOnUiThread();
        if (this.f274f == i10) {
            return;
        }
        if (this.f283o > 0 && (i10 == 5 || i10 == 3 || i10 == 1)) {
            r();
        }
        int i11 = this.f274f;
        this.f274f = i10;
        if (i10 == 4) {
            short s10 = f259N;
            f259N = (short) (s10 + 1);
            this.f287s = s10;
        }
        i iVar = this.f260A;
        p026bb.n.d(iVar);
        iVar.A(this, i10, i11);
        p0(i10, i11);
    }

    private final boolean i0(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != this.f270b) {
            return true;
        }
        int length = this.f269a.length;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = this.f269a[i10];
            if (i11 != -1 && i11 != i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    private final MotionEvent m(MotionEvent motionEvent) throws a {
        int actionIndex;
        MotionEvent.PointerProperties[] pointerPropertiesArr;
        MotionEvent.PointerProperties[] pointerPropertiesArr2;
        MotionEvent.PointerCoords[] pointerCoordsArr;
        if (!i0(motionEvent)) {
            return motionEvent;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i10 = 2;
        int i11 = 0;
        if (actionMasked == 0) {
            actionIndex = motionEvent.getActionIndex();
            if (this.f269a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f270b == 1) {
                    i10 = 0;
                } else {
                    i10 = 5;
                }
            }
        } else if (actionMasked == 1) {
            actionIndex = motionEvent.getActionIndex();
            if (this.f269a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f270b == 1) {
                    i10 = 1;
                } else {
                    i10 = 6;
                }
            }
        } else if (actionMasked == 5) {
            actionIndex = motionEvent.getActionIndex();
            if (this.f269a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f270b == 1) {
                    i10 = 0;
                } else {
                    i10 = 5;
                }
            }
        } else if (actionMasked != 6) {
            i10 = actionMasked;
            actionIndex = -1;
        } else {
            actionIndex = motionEvent.getActionIndex();
            if (this.f269a[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f270b == 1) {
                    i10 = 1;
                } else {
                    i10 = 6;
                }
            }
        }
        f255J.d(this.f270b);
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        int pointerCount = motionEvent.getPointerCount();
        int i12 = i10;
        int i13 = 0;
        while (true) {
            pointerPropertiesArr = null;
            MotionEvent.PointerCoords[] pointerCoordsArr2 = null;
            if (i11 >= pointerCount) {
                break;
            }
            int pointerId = motionEvent.getPointerId(i11);
            if (this.f269a[pointerId] != -1) {
                MotionEvent.PointerProperties[] pointerPropertiesArr3 = f257L;
                if (pointerPropertiesArr3 == null) {
                    p026bb.n.t("pointerProps");
                    pointerPropertiesArr3 = null;
                }
                motionEvent.getPointerProperties(i11, pointerPropertiesArr3[i13]);
                MotionEvent.PointerProperties[] pointerPropertiesArr4 = f257L;
                if (pointerPropertiesArr4 == null) {
                    p026bb.n.t("pointerProps");
                    pointerPropertiesArr4 = null;
                }
                MotionEvent.PointerProperties pointerProperties = pointerPropertiesArr4[i13];
                p026bb.n.d(pointerProperties);
                pointerProperties.id = this.f269a[pointerId];
                MotionEvent.PointerCoords[] pointerCoordsArr3 = f258M;
                if (pointerCoordsArr3 == null) {
                    p026bb.n.t("pointerCoords");
                } else {
                    pointerCoordsArr2 = pointerCoordsArr3;
                }
                motionEvent.getPointerCoords(i11, pointerCoordsArr2[i13]);
                if (i11 == actionIndex) {
                    i12 |= i13 << 8;
                }
                i13++;
            }
            i11++;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr5 = f257L;
        if (pointerPropertiesArr5 == null) {
            p026bb.n.t("pointerProps");
            pointerPropertiesArr5 = null;
        }
        if (pointerPropertiesArr5.length != 0) {
            MotionEvent.PointerCoords[] pointerCoordsArr4 = f258M;
            if (pointerCoordsArr4 == null) {
                p026bb.n.t("pointerCoords");
                pointerCoordsArr4 = null;
            }
            if (pointerCoordsArr4.length != 0) {
                try {
                    long downTime = motionEvent.getDownTime();
                    long eventTime = motionEvent.getEventTime();
                    MotionEvent.PointerProperties[] pointerPropertiesArr6 = f257L;
                    if (pointerPropertiesArr6 == null) {
                        p026bb.n.t("pointerProps");
                        pointerPropertiesArr2 = null;
                    } else {
                        pointerPropertiesArr2 = pointerPropertiesArr6;
                    }
                    MotionEvent.PointerCoords[] pointerCoordsArr5 = f258M;
                    if (pointerCoordsArr5 == null) {
                        p026bb.n.t("pointerCoords");
                        pointerCoordsArr = null;
                    } else {
                        pointerCoordsArr = pointerCoordsArr5;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(downTime, eventTime, i12, i13, pointerPropertiesArr2, pointerCoordsArr, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
                    p026bb.n.f(motionEventObtain, "obtain(...)");
                    float f10 = -rawX;
                    float f11 = -rawY;
                    motionEvent.offsetLocation(f10, f11);
                    motionEventObtain.offsetLocation(f10, f11);
                    return motionEventObtain;
                } catch (IllegalArgumentException e10) {
                    throw new a(this, motionEvent, e10);
                }
            }
        }
        MotionEvent.PointerCoords[] pointerCoordsArr6 = f258M;
        if (pointerCoordsArr6 == null) {
            p026bb.n.t("pointerCoords");
            pointerCoordsArr6 = null;
        }
        int length = pointerCoordsArr6.length;
        MotionEvent.PointerProperties[] pointerPropertiesArr7 = f257L;
        if (pointerPropertiesArr7 == null) {
            p026bb.n.t("pointerProps");
        } else {
            pointerPropertiesArr = pointerPropertiesArr7;
        }
        throw new IllegalStateException("pointerCoords.size=" + length + ", pointerProps.size=" + pointerPropertiesArr.length);
    }

    private final void n(C0002d c0002d) {
        if (this.f280l == null) {
            this.f280l = Arguments.createArray();
        }
        WritableArray writableArray = this.f280l;
        p026bb.n.d(writableArray);
        writableArray.pushMap(u(c0002d));
    }

    private final void o(C0002d c0002d) {
        if (this.f281m == null) {
            this.f281m = Arguments.createArray();
        }
        WritableArray writableArray = this.f281m;
        p026bb.n.d(writableArray);
        writableArray.pushMap(u(c0002d));
    }

    private final void r() {
        this.f282n = 4;
        this.f280l = null;
        C();
        for (C0002d c0002d : this.f284p) {
            if (c0002d != null) {
                n(c0002d);
            }
        }
        this.f283o = 0;
        AbstractC1193n.y(this.f284p, null, 0, 0, 6, null);
        y();
    }

    private final WritableMap u(C0002d c0002d) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", c0002d.c());
        writableMapCreateMap.putDouble("x", J.g(c0002d.d()));
        writableMapCreateMap.putDouble("y", J.g(c0002d.e()));
        writableMapCreateMap.putDouble("absoluteX", J.g(c0002d.a()));
        writableMapCreateMap.putDouble("absoluteY", J.g(c0002d.b()));
        p026bb.n.f(writableMapCreateMap, "apply(...)");
        return writableMapCreateMap;
    }

    private final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        this.f280l = null;
        this.f282n = 1;
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        this.f284p[pointerId] = new C0002d(pointerId, motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), (motionEvent2.getX(motionEvent.getActionIndex()) + (motionEvent2.getRawX() - motionEvent2.getX())) - this.f271c[0], (motionEvent2.getY(motionEvent.getActionIndex()) + (motionEvent2.getRawY() - motionEvent2.getY())) - this.f271c[1]);
        this.f283o++;
        C0002d c0002d = this.f284p[pointerId];
        p026bb.n.d(c0002d);
        n(c0002d);
        C();
        y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y0(boolean z10) {
        if (this.f273e != null && this.f278j != z10) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: A8.c
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC0627d.b(this.f254q);
                }
            });
        }
        this.f278j = z10;
    }

    private final void z(MotionEvent motionEvent, MotionEvent motionEvent2) {
        this.f280l = null;
        this.f282n = 2;
        float rawX = motionEvent2.getRawX() - motionEvent2.getX();
        float rawY = motionEvent2.getRawY() - motionEvent2.getY();
        int pointerCount = motionEvent.getPointerCount();
        int i10 = 0;
        for (int i11 = 0; i11 < pointerCount; i11++) {
            C0002d c0002d = this.f284p[motionEvent.getPointerId(i11)];
            if (c0002d != null && (c0002d.d() != motionEvent.getX(i11) || c0002d.e() != motionEvent.getY(i11))) {
                c0002d.h(motionEvent.getX(i11));
                c0002d.i(motionEvent.getY(i11));
                c0002d.f((motionEvent2.getX(i11) + rawX) - this.f271c[0]);
                c0002d.g((motionEvent2.getY(i11) + rawY) - this.f271c[1]);
                n(c0002d);
                i10++;
            }
        }
        if (i10 > 0) {
            C();
            y();
        }
    }

    public final void A0(e eVar) {
        this.f262C = eVar;
    }

    public final void B() {
        int i10 = this.f274f;
        if (i10 == 2 || i10 == 4) {
            h0(5);
        }
    }

    protected final void B0(int i10) {
        this.f264E = i10;
    }

    public final void C0(boolean z10) {
        this.f285q = z10;
    }

    public final void D() {
        int i10 = this.f274f;
        if (i10 == 4 || i10 == 0 || i10 == 2) {
            k0();
            h0(1);
        }
    }

    protected final void D0(int i10) {
        this.f293y = i10;
    }

    public final void E0(r rVar) {
        this.f261B = rVar;
    }

    public final int F() {
        return this.f279k;
    }

    public final int G() {
        return this.f265F;
    }

    protected final void G0(boolean z10) {
        this.f294z = z10;
    }

    public final void H0(boolean z10) {
        this.f268I = z10;
    }

    public final short I() {
        return this.f287s;
    }

    public final void I0(int i10) {
        this.f272d = i10;
    }

    public final float J() {
        return (this.f288t + this.f291w) - this.f271c[0];
    }

    protected final boolean J0(MotionEvent motionEvent) {
        p026bb.n.g(motionEvent, "sourceEvent");
        if (motionEvent.getToolType(0) == 3) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 5 || !(motionEvent.getAction() == 2 || b0(motionEvent.getActionButton()))) {
                return false;
            }
            if (motionEvent.getAction() == 2 && !b0(motionEvent.getButtonState())) {
                return false;
            }
        }
        return true;
    }

    public final float K() {
        return (this.f289u + this.f292x) - this.f271c[1];
    }

    public boolean K0(AbstractC0627d abstractC0627d) {
        e eVar;
        p026bb.n.g(abstractC0627d, "handler");
        if (abstractC0627d == this || (eVar = this.f262C) == null) {
            return false;
        }
        return eVar.a(this, abstractC0627d);
    }

    public final float L() {
        return this.f288t;
    }

    public boolean L0(AbstractC0627d abstractC0627d) {
        p026bb.n.g(abstractC0627d, "handler");
        if (abstractC0627d == this) {
            return true;
        }
        e eVar = this.f262C;
        if (eVar != null) {
            return eVar.b(this, abstractC0627d);
        }
        return false;
    }

    public final float M() {
        return this.f289u;
    }

    public boolean M0(AbstractC0627d abstractC0627d) {
        e eVar;
        p026bb.n.g(abstractC0627d, "handler");
        if (abstractC0627d == this || (eVar = this.f262C) == null) {
            return false;
        }
        return eVar.c(this, abstractC0627d);
    }

    public final boolean N() {
        return this.f285q;
    }

    public final boolean N0(AbstractC0627d abstractC0627d) {
        e eVar;
        p026bb.n.g(abstractC0627d, "handler");
        if (abstractC0627d == this || (eVar = this.f262C) == null) {
            return false;
        }
        return eVar.d(this, abstractC0627d);
    }

    public final int O() {
        return this.f293y;
    }

    public final void O0(int i10) {
        if (e0(i10)) {
            return;
        }
        this.f269a[i10] = E();
        this.f270b++;
    }

    protected final i P() {
        return this.f260A;
    }

    public final void P0(int i10) {
        if (e0(i10)) {
            this.f269a[i10] = -1;
            this.f270b--;
        }
    }

    public final int Q() {
        return this.f263D;
    }

    protected final PointF Q0(PointF pointF) {
        PointF pointFK;
        p026bb.n.g(pointF, "point");
        i iVar = this.f260A;
        if (iVar != null && (pointFK = iVar.K(this.f273e, pointF)) != null) {
            return pointFK;
        }
        pointF.x = Float.NaN;
        pointF.y = Float.NaN;
        return pointF;
    }

    public final boolean R() {
        return this.f268I;
    }

    public final void R0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        p026bb.n.g(motionEvent, "event");
        p026bb.n.g(motionEvent2, "sourceEvent");
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            x(motionEvent, motionEvent2);
            z(motionEvent, motionEvent2);
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
            z(motionEvent, motionEvent2);
            A(motionEvent, motionEvent2);
        } else if (motionEvent.getActionMasked() == 2) {
            z(motionEvent, motionEvent2);
        }
    }

    public final int S() {
        return this.f274f;
    }

    public final boolean S0(MotionEvent motionEvent) {
        int i10;
        p026bb.n.g(motionEvent, "event");
        return (!this.f278j || (i10 = this.f274f) == 1 || i10 == 3 || i10 == 5 || !e0(motionEvent.getPointerId(motionEvent.getActionIndex()))) ? false : true;
    }

    public final int T() {
        return this.f272d;
    }

    public final void T0(p012ab.a aVar) {
        p026bb.n.g(aVar, "closure");
        this.f277i = true;
        aVar.invoke();
        this.f277i = false;
    }

    public final int U() {
        return this.f282n;
    }

    public final int V() {
        return this.f283o;
    }

    public final View W() {
        return this.f273e;
    }

    public final void X(MotionEvent motionEvent, MotionEvent motionEvent2) {
        int i10;
        p026bb.n.g(motionEvent, "transformedEvent");
        p026bb.n.g(motionEvent2, "sourceEvent");
        if (!this.f278j || (i10 = this.f274f) == 3 || i10 == 1 || i10 == 5 || this.f270b < 1) {
            return;
        }
        try {
            MotionEvent[] motionEventArr = {m(motionEvent), m(motionEvent2)};
            MotionEvent motionEvent3 = motionEventArr[0];
            MotionEvent motionEvent4 = motionEventArr[1];
            this.f275g = motionEvent3.getX();
            this.f276h = motionEvent3.getY();
            this.f293y = motionEvent3.getPointerCount();
            boolean zG0 = g0(this.f273e, this.f275g, this.f276h);
            this.f277i = zG0;
            if (this.f294z && !zG0) {
                int i11 = this.f274f;
                if (i11 == 4) {
                    q();
                    return;
                } else {
                    if (i11 == 2) {
                        D();
                        return;
                    }
                    return;
                }
            }
            k kVar = k.f321a;
            this.f288t = kVar.b(motionEvent3, true);
            this.f289u = kVar.c(motionEvent3, true);
            this.f291w = motionEvent3.getRawX() - motionEvent3.getX();
            this.f292x = motionEvent3.getRawY() - motionEvent3.getY();
            if (motionEvent2.getAction() == 0 || motionEvent2.getAction() == 9 || motionEvent2.getAction() == 7) {
                F0(motionEvent2);
            }
            if (motionEvent2.getAction() == 9 || motionEvent2.getAction() == 7 || motionEvent2.getAction() == 10) {
                m0(motionEvent3, motionEvent4);
            } else {
                l0(motionEvent3, motionEvent4);
            }
            if (!p026bb.n.c(motionEvent3, motionEvent)) {
                motionEvent3.recycle();
            }
            if (p026bb.n.c(motionEvent4, motionEvent2)) {
                return;
            }
            motionEvent4.recycle();
        } catch (a unused) {
            D();
        }
    }

    public final boolean Y(AbstractC0627d abstractC0627d) {
        p026bb.n.g(abstractC0627d, "other");
        int length = this.f269a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f269a[i10] != -1 && abstractC0627d.f269a[i10] != -1) {
                return true;
            }
        }
        return false;
    }

    public final boolean Z() {
        return this.f266G;
    }

    public final boolean a0() {
        return this.f267H;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0018, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c0(A8.AbstractC0627d r4) {
        /*
            r3 = this;
            java.lang.String r0 = "of"
            p026bb.n.g(r4, r0)
            android.view.View r0 = r3.f273e
            r1 = 0
            if (r0 == 0) goto Lf
            android.view.ViewParent r0 = r0.getParent()
            goto L10
        Lf:
            r0 = r1
        L10:
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L17
            android.view.View r0 = (android.view.View) r0
            goto L18
        L17:
            r0 = r1
        L18:
            if (r0 == 0) goto L2f
            android.view.View r2 = r4.f273e
            boolean r2 = p026bb.n.c(r0, r2)
            if (r2 == 0) goto L24
            r4 = 1
            return r4
        L24:
            android.view.ViewParent r0 = r0.getParent()
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L17
            android.view.View r0 = (android.view.View) r0
            goto L18
        L2f:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: A8.AbstractC0627d.c0(A8.d):boolean");
    }

    public final boolean d0() {
        return this.f278j;
    }

    public final boolean f0() {
        return this.f277i;
    }

    public final boolean g0(View view, float f10, float f11) {
        float f12;
        z8.f.a aVar = p360z8.f.f46082a;
        p026bb.n.d(view);
        if (aVar.b(view)) {
            return aVar.a(view, f10, f11);
        }
        float width = view.getWidth();
        float height = view.getHeight();
        float[] fArr = this.f286r;
        float f13 = 0.0f;
        if (fArr != null) {
            float f14 = fArr[0];
            float f15 = fArr[1];
            float f16 = fArr[2];
            float f17 = fArr[3];
            b bVar = f255J;
            float f18 = bVar.c(f14) ? 0.0f - f14 : 0.0f;
            f13 = bVar.c(f15) ? 0.0f - f15 : 0.0f;
            if (bVar.c(f16)) {
                width += f16;
            }
            if (bVar.c(f17)) {
                height += f17;
            }
            float f19 = fArr[4];
            float f20 = fArr[5];
            if (bVar.c(f19)) {
                if (!bVar.c(f14)) {
                    f18 = width - f19;
                } else if (!bVar.c(f16)) {
                    width = f19 + f18;
                }
            }
            if (bVar.c(f20)) {
                if (!bVar.c(f15)) {
                    f13 = height - f20;
                } else if (!bVar.c(f17)) {
                    height = f20 + f13;
                }
            }
            f12 = f13;
            f13 = f18;
        } else {
            f12 = 0.0f;
        }
        return f13 <= f10 && f10 <= width && f12 <= f11 && f11 <= height;
    }

    public final void k() {
        l(false);
    }

    public void l(boolean z10) {
        if (!this.f290v || z10) {
            int i10 = this.f274f;
            if (i10 == 0 || i10 == 2) {
                h0(4);
            }
        }
    }

    protected abstract void l0(MotionEvent motionEvent, MotionEvent motionEvent2);

    protected void m0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        p026bb.n.g(motionEvent, "event");
        p026bb.n.g(motionEvent2, "sourceEvent");
    }

    public final void p() {
        if (this.f274f == 0) {
            h0(2);
        }
    }

    public final void q() {
        int i10 = this.f274f;
        if (i10 == 4 || i10 == 0 || i10 == 2 || this.f267H) {
            j0();
            h0(3);
        }
    }

    public final void q0(View view, i iVar) {
        if (this.f273e != null || this.f260A != null) {
            throw new IllegalStateException("Already prepared or hasn't been reset");
        }
        Arrays.fill(this.f269a, -1);
        this.f270b = 0;
        this.f274f = 0;
        this.f273e = view;
        this.f260A = iVar;
        Activity activityH = H(view != null ? view.getContext() : null);
        View viewFindViewById = activityH != null ? activityH.findViewById(R.id.content) : null;
        if (viewFindViewById != null) {
            viewFindViewById.getLocationOnScreen(this.f271c);
        } else {
            int[] iArr = this.f271c;
            iArr[0] = 0;
            iArr[1] = 0;
        }
        n0();
    }

    public final void r0() {
        this.f273e = null;
        this.f260A = null;
        Arrays.fill(this.f269a, -1);
        this.f270b = 0;
        this.f283o = 0;
        AbstractC1193n.y(this.f284p, null, 0, 0, 6, null);
        this.f282n = 0;
        o0();
    }

    public final WritableArray s() {
        WritableArray writableArray = this.f281m;
        this.f281m = null;
        return writableArray;
    }

    public void s0() {
        this.f285q = false;
        this.f290v = false;
        this.f294z = false;
        y0(true);
        this.f286r = (float[]) f256K;
        this.f264E = 0;
    }

    public final WritableArray t() {
        WritableArray writableArray = this.f280l;
        this.f280l = null;
        return writableArray;
    }

    public String toString() {
        String simpleName;
        View view = this.f273e;
        if (view == null) {
            simpleName = null;
        } else {
            p026bb.n.d(view);
            simpleName = view.getClass().getSimpleName();
        }
        return getClass().getSimpleName() + "@[" + this.f272d + "]:" + simpleName;
    }

    public final void u0(int i10) {
        this.f279k = i10;
    }

    public void v(MotionEvent motionEvent) {
        p026bb.n.g(motionEvent, "event");
        r rVar = this.f261B;
        if (rVar != null) {
            rVar.a(this, motionEvent);
        }
    }

    public final void v0(int i10) {
        this.f265F = i10;
    }

    public void w(int i10, int i11) {
        r rVar = this.f261B;
        if (rVar != null) {
            rVar.c(this, i10, i11);
        }
    }

    public final void w0(boolean z10) {
        this.f266G = z10;
    }

    public final void x0(boolean z10) {
        this.f267H = z10;
    }

    public void y() {
        r rVar;
        if (this.f280l == null || (rVar = this.f261B) == null) {
            return;
        }
        rVar.b(this);
    }

    public final void z0(float f10, float f11, float f12, float f13, float f14, float f15) {
        if (this.f286r == null) {
            this.f286r = new float[6];
        }
        float[] fArr = this.f286r;
        p026bb.n.d(fArr);
        fArr[0] = f10;
        float[] fArr2 = this.f286r;
        p026bb.n.d(fArr2);
        fArr2[1] = f11;
        float[] fArr3 = this.f286r;
        p026bb.n.d(fArr3);
        fArr3[2] = f12;
        float[] fArr4 = this.f286r;
        p026bb.n.d(fArr4);
        fArr4[3] = f13;
        float[] fArr5 = this.f286r;
        p026bb.n.d(fArr5);
        fArr5[4] = f14;
        float[] fArr6 = this.f286r;
        p026bb.n.d(fArr6);
        fArr6[5] = f15;
        b bVar = f255J;
        if (bVar.c(f14) && bVar.c(f10) && bVar.c(f12)) {
            throw new IllegalArgumentException("Cannot have all of left, right and width defined");
        }
        if (bVar.c(f14) && !bVar.c(f10) && !bVar.c(f12)) {
            throw new IllegalArgumentException("When width is set one of left or right pads need to be defined");
        }
        if (bVar.c(f15) && bVar.c(f13) && bVar.c(f11)) {
            throw new IllegalArgumentException("Cannot have all of top, bottom and height defined");
        }
        if (bVar.c(f15) && !bVar.c(f13) && !bVar.c(f11)) {
            throw new IllegalArgumentException("When height is set one of top or bottom pads need to be defined");
        }
    }

    protected void j0() {
    }

    protected void k0() {
    }

    protected void n0() {
    }

    protected void o0() {
    }

    public void t0() {
    }

    protected void p0(int i10, int i11) {
    }
}
