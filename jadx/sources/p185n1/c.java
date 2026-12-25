package p185n1;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.AbstractC1735a0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Interpolator f39622x = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f39623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39624b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f39626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f39627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f39628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f39629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f39630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f39631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f39632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f39633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f39634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f39635m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f39636n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f39637o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f39638p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f39639q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private OverScroller f39640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC0525c f39641s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f39642t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f39643u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ViewGroup f39644v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39625c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f39645w = new b();

    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.K(0);
        }
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0525c abstractC0525c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0525c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f39644v = viewGroup;
        this.f39641s = abstractC0525c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f39638p = i10;
        this.f39637o = i10;
        this.f39624b = viewConfiguration.getScaledTouchSlop();
        this.f39635m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f39636n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f39640r = new OverScroller(context, f39622x);
    }

    private boolean D(int i10) {
        if (C(i10)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    private void G() {
        this.f39634l.computeCurrentVelocity(1000, this.f39635m);
        p(g(this.f39634l.getXVelocity(this.f39625c), this.f39636n, this.f39635m), g(this.f39634l.getYVelocity(this.f39625c), this.f39636n, this.f39635m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [n1.c$c] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void H(float f10, float f11, int i10) {
        boolean zC = c(f10, f11, i10, 1);
        ?? r10 = zC;
        if (c(f11, f10, i10, 4)) {
            r10 = (zC ? 1 : 0) | 4;
        }
        ?? r11 = r10;
        if (c(f10, f11, i10, 2)) {
            r11 = (r10 == true ? 1 : 0) | 2;
        }
        ?? r12 = r11;
        if (c(f11, f10, i10, 8)) {
            r12 = (r11 == true ? 1 : 0) | 8;
        }
        if (r12 != 0) {
            int[] iArr = this.f39631i;
            iArr[i10] = (iArr[i10] | r12) == true ? 1 : 0;
            this.f39641s.f(r12, i10);
        }
    }

    private void I(float f10, float f11, int i10) {
        s(i10);
        float[] fArr = this.f39626d;
        this.f39628f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f39627e;
        this.f39629g[i10] = f11;
        fArr2[i10] = f11;
        this.f39630h[i10] = y((int) f10, (int) f11);
        this.f39633k |= 1 << i10;
    }

    private void J(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (D(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f39628f[pointerId] = x10;
                this.f39629g[pointerId] = y10;
            }
        }
    }

    private boolean c(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f39630h[i10] & i11) == i11 && (this.f39639q & i11) != 0 && (this.f39632j[i10] & i11) != i11 && (this.f39631i[i10] & i11) != i11) {
            int i12 = this.f39624b;
            if (fAbs > i12 || fAbs2 > i12) {
                if (fAbs < fAbs2 * 0.5f && this.f39641s.g(i11)) {
                    int[] iArr = this.f39632j;
                    iArr[i10] = iArr[i10] | i11;
                    return false;
                }
                if ((this.f39631i[i10] & i11) == 0 && fAbs > this.f39624b) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean f(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.f39641s.d(view) > 0;
        boolean z11 = this.f39641s.e(view) > 0;
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i10 = this.f39624b;
            return f12 > ((float) (i10 * i10));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f39624b);
        }
        return z11 && Math.abs(f11) > ((float) this.f39624b);
    }

    private float g(float f10, float f11, float f12) {
        float fAbs = Math.abs(f10);
        if (fAbs < f11) {
            return 0.0f;
        }
        if (fAbs > f12) {
            return f10 > 0.0f ? f12 : -f12;
        }
        return f10;
    }

    private int h(int i10, int i11, int i12) {
        int iAbs = Math.abs(i10);
        if (iAbs < i11) {
            return 0;
        }
        if (iAbs > i12) {
            return i10 > 0 ? i12 : -i12;
        }
        return i10;
    }

    private void i() {
        float[] fArr = this.f39626d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f39627e, 0.0f);
        Arrays.fill(this.f39628f, 0.0f);
        Arrays.fill(this.f39629g, 0.0f);
        Arrays.fill(this.f39630h, 0);
        Arrays.fill(this.f39631i, 0);
        Arrays.fill(this.f39632j, 0);
        this.f39633k = 0;
    }

    private void j(int i10) {
        if (this.f39626d == null || !C(i10)) {
            return;
        }
        this.f39626d[i10] = 0.0f;
        this.f39627e[i10] = 0.0f;
        this.f39628f[i10] = 0.0f;
        this.f39629g[i10] = 0.0f;
        this.f39630h[i10] = 0;
        this.f39631i[i10] = 0;
        this.f39632j[i10] = 0;
        this.f39633k = (~(1 << i10)) & this.f39633k;
    }

    private int k(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f39644v.getWidth();
        float f10 = width / 2;
        float fQ = f10 + (q(Math.min(1.0f, Math.abs(i10) / width)) * f10);
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fQ / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    private int l(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int iH = h(i12, (int) this.f39636n, (int) this.f39635m);
        int iH2 = h(i13, (int) this.f39636n, (int) this.f39635m);
        int iAbs = Math.abs(i10);
        int iAbs2 = Math.abs(i11);
        int iAbs3 = Math.abs(iH);
        int iAbs4 = Math.abs(iH2);
        int i14 = iAbs3 + iAbs4;
        int i15 = iAbs + iAbs2;
        if (iH != 0) {
            f10 = iAbs3;
            f11 = i14;
        } else {
            f10 = iAbs;
            f11 = i15;
        }
        float f14 = f10 / f11;
        if (iH2 != 0) {
            f12 = iAbs4;
            f13 = i14;
        } else {
            f12 = iAbs2;
            f13 = i15;
        }
        return (int) ((k(i10, iH, this.f39641s.d(view)) * f14) + (k(i11, iH2, this.f39641s.e(view)) * (f12 / f13)));
    }

    public static c n(ViewGroup viewGroup, float f10, AbstractC0525c abstractC0525c) {
        c cVarO = o(viewGroup, abstractC0525c);
        cVarO.f39624b = (int) (cVarO.f39624b * (1.0f / f10));
        return cVarO;
    }

    public static c o(ViewGroup viewGroup, AbstractC0525c abstractC0525c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0525c);
    }

    private void p(float f10, float f11) {
        this.f39643u = true;
        this.f39641s.l(this.f39642t, f10, f11);
        this.f39643u = false;
        if (this.f39623a == 1) {
            K(0);
        }
    }

    private float q(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    private void r(int i10, int i11, int i12, int i13) {
        int left = this.f39642t.getLeft();
        int top = this.f39642t.getTop();
        if (i12 != 0) {
            i10 = this.f39641s.a(this.f39642t, i10, i12);
            AbstractC1735a0.W(this.f39642t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f39641s.b(this.f39642t, i11, i13);
            AbstractC1735a0.X(this.f39642t, i11 - top);
        }
        int i15 = i11;
        if (i12 == 0 && i13 == 0) {
            return;
        }
        this.f39641s.k(this.f39642t, i14, i15, i14 - left, i15 - top);
    }

    private void s(int i10) {
        float[] fArr = this.f39626d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f39627e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f39628f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f39629g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f39630h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f39631i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f39632j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f39626d = fArr2;
            this.f39627e = fArr3;
            this.f39628f = fArr4;
            this.f39629g = fArr5;
            this.f39630h = iArr;
            this.f39631i = iArr2;
            this.f39632j = iArr3;
        }
    }

    private boolean u(int i10, int i11, int i12, int i13) {
        int left = this.f39642t.getLeft();
        int top = this.f39642t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f39640r.abortAnimation();
            K(0);
            return false;
        }
        this.f39640r.startScroll(left, top, i14, i15, l(this.f39642t, i14, i15, i12, i13));
        K(2);
        return true;
    }

    private int y(int i10, int i11) {
        int i12 = i10 < this.f39644v.getLeft() + this.f39637o ? 1 : 0;
        if (i11 < this.f39644v.getTop() + this.f39637o) {
            i12 |= 4;
        }
        if (i10 > this.f39644v.getRight() - this.f39637o) {
            i12 |= 2;
        }
        return i11 > this.f39644v.getBottom() - this.f39637o ? i12 | 8 : i12;
    }

    public int A() {
        return this.f39623a;
    }

    public boolean B(int i10, int i11) {
        return E(this.f39642t, i10, i11);
    }

    public boolean C(int i10) {
        return ((1 << i10) & this.f39633k) != 0;
    }

    public boolean E(View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    public void F(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f39634l == null) {
            this.f39634l = VelocityTracker.obtain();
        }
        this.f39634l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewT = t((int) x10, (int) y10);
            I(x10, y10, pointerId);
            R(viewT, pointerId);
            int i12 = this.f39630h[pointerId];
            int i13 = this.f39639q;
            if ((i12 & i13) != 0) {
                this.f39641s.h(i12 & i13, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f39623a == 1) {
                G();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f39623a == 1) {
                if (D(this.f39625c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f39625c);
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f39628f;
                    int i14 = this.f39625c;
                    int i15 = (int) (x11 - fArr[i14]);
                    int i16 = (int) (y11 - this.f39629g[i14]);
                    r(this.f39642t.getLeft() + i15, this.f39642t.getTop() + i16, i15, i16);
                    J(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i11 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i11);
                if (D(pointerId2)) {
                    float x12 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x12 - this.f39626d[pointerId2];
                    float f11 = y12 - this.f39627e[pointerId2];
                    H(f10, f11, pointerId2);
                    if (this.f39623a != 1) {
                        View viewT2 = t((int) x12, (int) y12);
                        if (f(viewT2, f10, f11) && R(viewT2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i11++;
            }
            J(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f39623a == 1) {
                p(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x13 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            I(x13, y13, pointerId3);
            if (this.f39623a != 0) {
                if (B((int) x13, (int) y13)) {
                    R(this.f39642t, pointerId3);
                    return;
                }
                return;
            } else {
                R(t((int) x13, (int) y13), pointerId3);
                int i17 = this.f39630h[pointerId3];
                int i18 = this.f39639q;
                if ((i17 & i18) != 0) {
                    this.f39641s.h(i17 & i18, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f39623a == 1 && pointerId4 == this.f39625c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.f39625c) {
                    View viewT3 = t((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view = this.f39642t;
                    if (viewT3 == view && R(view, pointerId5)) {
                        i10 = this.f39625c;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                G();
            }
        }
        j(pointerId4);
    }

    void K(int i10) {
        this.f39644v.removeCallbacks(this.f39645w);
        if (this.f39623a != i10) {
            this.f39623a = i10;
            this.f39641s.j(i10);
            if (this.f39623a == 0) {
                this.f39642t = null;
            }
        }
    }

    public void L(int i10) {
        this.f39637o = i10;
    }

    public void M(int i10) {
        this.f39639q = i10;
    }

    public void N(float f10) {
        this.f39636n = f10;
    }

    public boolean O(int i10, int i11) {
        if (this.f39643u) {
            return u(i10, i11, (int) this.f39634l.getXVelocity(this.f39625c), (int) this.f39634l.getYVelocity(this.f39625c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    public boolean P(MotionEvent motionEvent) {
        View viewT;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f39634l == null) {
            this.f39634l = VelocityTracker.obtain();
        }
        this.f39634l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            I(x10, y10, pointerId);
            View viewT2 = t((int) x10, (int) y10);
            if (viewT2 == this.f39642t && this.f39623a == 2) {
                R(viewT2, pointerId);
            }
            int i10 = this.f39630h[pointerId];
            int i11 = this.f39639q;
            if ((i10 & i11) != 0) {
                this.f39641s.h(i10 & i11, pointerId);
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                I(x11, y11, pointerId2);
                int i12 = this.f39623a;
                if (i12 == 0) {
                    int i13 = this.f39630h[pointerId2];
                    int i14 = this.f39639q;
                    if ((i13 & i14) != 0) {
                        this.f39641s.h(i13 & i14, pointerId2);
                    }
                } else if (i12 == 2 && (viewT = t((int) x11, (int) y11)) == this.f39642t) {
                    R(viewT, pointerId2);
                }
            } else if (actionMasked == 6) {
                j(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f39626d != null && this.f39627e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i15 = 0; i15 < pointerCount; i15++) {
                int pointerId3 = motionEvent.getPointerId(i15);
                if (D(pointerId3)) {
                    float x12 = motionEvent.getX(i15);
                    float y12 = motionEvent.getY(i15);
                    float f10 = x12 - this.f39626d[pointerId3];
                    float f11 = y12 - this.f39627e[pointerId3];
                    View viewT3 = t((int) x12, (int) y12);
                    boolean z10 = viewT3 != null && f(viewT3, f10, f11);
                    if (!z10) {
                        H(f10, f11, pointerId3);
                        if (this.f39623a != 1) {
                            break;
                        }
                    } else {
                        int left = viewT3.getLeft();
                        int i16 = (int) f10;
                        int iA = this.f39641s.a(viewT3, left + i16, i16);
                        int top = viewT3.getTop();
                        int i17 = (int) f11;
                        int iB = this.f39641s.b(viewT3, top + i17, i17);
                        int iD = this.f39641s.d(viewT3);
                        int iE = this.f39641s.e(viewT3);
                        if ((iD == 0 || (iD > 0 && iA == left)) && (iE == 0 || (iE > 0 && iB == top))) {
                            break;
                        }
                        H(f10, f11, pointerId3);
                        if (this.f39623a != 1 || (z10 && R(viewT3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            J(motionEvent);
        }
        return this.f39623a == 1;
    }

    public boolean Q(View view, int i10, int i11) {
        this.f39642t = view;
        this.f39625c = -1;
        boolean zU = u(i10, i11, 0, 0);
        if (!zU && this.f39623a == 0 && this.f39642t != null) {
            this.f39642t = null;
        }
        return zU;
    }

    boolean R(View view, int i10) {
        if (view == this.f39642t && this.f39625c == i10) {
            return true;
        }
        if (view == null || !this.f39641s.m(view, i10)) {
            return false;
        }
        this.f39625c = i10;
        b(view, i10);
        return true;
    }

    public void a() {
        this.f39625c = -1;
        i();
        VelocityTracker velocityTracker = this.f39634l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f39634l = null;
        }
    }

    public void b(View view, int i10) {
        if (view.getParent() == this.f39644v) {
            this.f39642t = view;
            this.f39625c = i10;
            this.f39641s.i(view, i10);
            K(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f39644v + ")");
    }

    public boolean d(int i10) {
        int length = this.f39626d.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (e(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(int i10, int i11) {
        if (!C(i11)) {
            return false;
        }
        boolean z10 = (i10 & 1) == 1;
        boolean z11 = (i10 & 2) == 2;
        float f10 = this.f39628f[i11] - this.f39626d[i11];
        float f11 = this.f39629g[i11] - this.f39627e[i11];
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i12 = this.f39624b;
            return f12 > ((float) (i12 * i12));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f39624b);
        }
        return z11 && Math.abs(f11) > ((float) this.f39624b);
    }

    public boolean m(boolean z10) {
        if (this.f39623a == 2) {
            boolean zComputeScrollOffset = this.f39640r.computeScrollOffset();
            int currX = this.f39640r.getCurrX();
            int currY = this.f39640r.getCurrY();
            int left = currX - this.f39642t.getLeft();
            int top = currY - this.f39642t.getTop();
            if (left != 0) {
                AbstractC1735a0.W(this.f39642t, left);
            }
            if (top != 0) {
                AbstractC1735a0.X(this.f39642t, top);
            }
            if (left != 0 || top != 0) {
                this.f39641s.k(this.f39642t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f39640r.getFinalX() && currY == this.f39640r.getFinalY()) {
                this.f39640r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z10) {
                    this.f39644v.post(this.f39645w);
                } else {
                    K(0);
                }
            }
        }
        return this.f39623a == 2;
    }

    public View t(int i10, int i11) {
        for (int childCount = this.f39644v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f39644v.getChildAt(this.f39641s.c(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public View v() {
        return this.f39642t;
    }

    public int w() {
        return this.f39638p;
    }

    public int x() {
        return this.f39637o;
    }

    public int z() {
        return this.f39624b;
    }

    /* JADX INFO: renamed from: n1.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0525c {
        public abstract int a(View view, int i10, int i11);

        public abstract int b(View view, int i10, int i11);

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public boolean g(int i10) {
            return false;
        }

        public abstract void j(int i10);

        public abstract void k(View view, int i10, int i11, int i12, int i13);

        public abstract void l(View view, float f10, float f11);

        public abstract boolean m(View view, int i10);

        public int c(int i10) {
            return i10;
        }

        public void f(int i10, int i11) {
        }

        public void h(int i10, int i11) {
        }

        public void i(View view, int i10) {
        }
    }
}
