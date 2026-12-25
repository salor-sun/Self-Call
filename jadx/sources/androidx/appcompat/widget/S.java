package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public abstract class S implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f20872q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f20873r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f20874s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final View f20875t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Runnable f20876u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Runnable f20877v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f20878w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f20879x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f20880y = new int[2];

    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = S.this.f20875t.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            S.this.e();
        }
    }

    public S(View view) {
        this.f20875t = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f20872q = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f20873r = tapTimeout;
        this.f20874s = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f20877v;
        if (runnable != null) {
            this.f20875t.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f20876u;
        if (runnable2 != null) {
            this.f20875t.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        P p10;
        View view = this.f20875t;
        p169m.e eVarB = b();
        if (eVarB != null && eVarB.a() && (p10 = (P) eVarB.o()) != null && p10.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            i(view, motionEventObtainNoHistory);
            j(p10, motionEventObtainNoHistory);
            boolean zE = p10.e(motionEventObtainNoHistory, this.f20879x);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zE && z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f20875t;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f20879x = motionEvent.getPointerId(0);
            if (this.f20876u == null) {
                this.f20876u = new a();
            }
            view.postDelayed(this.f20876u, this.f20873r);
            if (this.f20877v == null) {
                this.f20877v = new b();
            }
            view.postDelayed(this.f20877v, this.f20874s);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f20879x);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f20872q)) {
                a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            a();
        }
        return false;
    }

    private static boolean h(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f20880y;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f20880y;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    public abstract p169m.e b();

    protected abstract boolean c();

    protected boolean d() {
        p169m.e eVarB = b();
        if (eVarB == null || !eVarB.a()) {
            return true;
        }
        eVarB.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f20875t;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f20878w = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f20878w;
        if (z11) {
            z10 = f(motionEvent) || !d();
        } else {
            z10 = g(motionEvent) && c();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f20875t.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f20878w = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f20878w = false;
        this.f20879x = -1;
        Runnable runnable = this.f20876u;
        if (runnable != null) {
            this.f20875t.removeCallbacks(runnable);
        }
    }
}
