package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class U implements p169m.e {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static Method f21029W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static Method f21030X;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f21031A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f21032B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f21033C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f21034D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    int f21035E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private View f21036F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f21037G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private DataSetObserver f21038H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private View f21039I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Drawable f21040J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private AdapterView.OnItemClickListener f21041K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f21042L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    final i f21043M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final h f21044N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final g f21045O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final e f21046P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private Runnable f21047Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    final Handler f21048R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final Rect f21049S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Rect f21050T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f21051U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    PopupWindow f21052V;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f21053q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ListAdapter f21054r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    P f21055s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f21056t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f21057u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f21058v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f21059w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f21060x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f21061y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f21062z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewT = U.this.t();
            if (viewT == null || viewT.getWindowToken() == null) {
                return;
            }
            U.this.b();
        }
    }

    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            P p10;
            if (i10 == -1 || (p10 = U.this.f21055s) == null) {
                return;
            }
            p10.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    static class c {
        static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            U.this.r();
        }
    }

    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (U.this.a()) {
                U.this.b();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            U.this.dismiss();
        }
    }

    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || U.this.A() || U.this.f21052V.getContentView() == null) {
                return;
            }
            U u10 = U.this;
            u10.f21048R.removeCallbacks(u10.f21043M);
            U.this.f21043M.run();
        }
    }

    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = U.this.f21052V) != null && popupWindow.isShowing() && x10 >= 0 && x10 < U.this.f21052V.getWidth() && y10 >= 0 && y10 < U.this.f21052V.getHeight()) {
                U u10 = U.this;
                u10.f21048R.postDelayed(u10.f21043M, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            U u11 = U.this;
            u11.f21048R.removeCallbacks(u11.f21043M);
            return false;
        }
    }

    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            P p10 = U.this.f21055s;
            if (p10 == null || !p10.isAttachedToWindow() || U.this.f21055s.getCount() <= U.this.f21055s.getChildCount()) {
                return;
            }
            int childCount = U.this.f21055s.getChildCount();
            U u10 = U.this;
            if (childCount <= u10.f21035E) {
                u10.f21052V.setInputMethodMode(2);
                U.this.b();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f21029W = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f21030X = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public U(Context context) {
        this(context, null, p099h.a.f36095C);
    }

    private void C() {
        View view = this.f21036F;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f21036F);
            }
        }
    }

    private void O(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            d.b(this.f21052V, z10);
            return;
        }
        Method method = f21029W;
        if (method != null) {
            try {
                method.invoke(this.f21052V, Boolean.valueOf(z10));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    private int q() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.f21055s == null) {
            Context context = this.f21053q;
            this.f21047Q = new a();
            P pS = s(context, !this.f21051U);
            this.f21055s = pS;
            Drawable drawable = this.f21040J;
            if (drawable != null) {
                pS.setSelector(drawable);
            }
            this.f21055s.setAdapter(this.f21054r);
            this.f21055s.setOnItemClickListener(this.f21041K);
            this.f21055s.setFocusable(true);
            this.f21055s.setFocusableInTouchMode(true);
            this.f21055s.setOnItemSelectedListener(new b());
            this.f21055s.setOnScrollListener(this.f21045O);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f21042L;
            if (onItemSelectedListener != null) {
                this.f21055s.setOnItemSelectedListener(onItemSelectedListener);
            }
            P p10 = this.f21055s;
            View view2 = this.f21036F;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f21037G;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(p10, layoutParams);
                } else if (i12 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f21037G);
                } else {
                    linearLayout.addView(p10, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f21057u;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = p10;
            }
            this.f21052V.setContentView(view);
        } else {
            View view3 = this.f21036F;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f21052V.getBackground();
        if (background != null) {
            background.getPadding(this.f21049S);
            Rect rect = this.f21049S;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.f21061y) {
                this.f21059w = -i14;
            }
        } else {
            this.f21049S.setEmpty();
            i10 = 0;
        }
        int iU = u(t(), this.f21059w, this.f21052V.getInputMethodMode() == 2);
        if (this.f21033C || this.f21056t == -1) {
            return iU + i10;
        }
        int i15 = this.f21057u;
        if (i15 == -2) {
            int i16 = this.f21053q.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f21049S;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.f21053q.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f21049S;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int iD = this.f21055s.d(iMakeMeasureSpec, 0, -1, iU - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i10 + this.f21055s.getPaddingTop() + this.f21055s.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int u(View view, int i10, boolean z10) {
        return c.a(this.f21052V, view, i10, z10);
    }

    public boolean A() {
        return this.f21052V.getInputMethodMode() == 2;
    }

    public boolean B() {
        return this.f21051U;
    }

    public void D(View view) {
        this.f21039I = view;
    }

    public void E(int i10) {
        this.f21052V.setAnimationStyle(i10);
    }

    public void F(int i10) {
        Drawable background = this.f21052V.getBackground();
        if (background == null) {
            R(i10);
            return;
        }
        background.getPadding(this.f21049S);
        Rect rect = this.f21049S;
        this.f21057u = rect.left + rect.right + i10;
    }

    public void G(int i10) {
        this.f21032B = i10;
    }

    public void H(Rect rect) {
        this.f21050T = rect != null ? new Rect(rect) : null;
    }

    public void I(int i10) {
        this.f21052V.setInputMethodMode(i10);
    }

    public void J(boolean z10) {
        this.f21051U = z10;
        this.f21052V.setFocusable(z10);
    }

    public void K(PopupWindow.OnDismissListener onDismissListener) {
        this.f21052V.setOnDismissListener(onDismissListener);
    }

    public void L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f21041K = onItemClickListener;
    }

    public void M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f21042L = onItemSelectedListener;
    }

    public void N(boolean z10) {
        this.f21031A = true;
        this.f21062z = z10;
    }

    public void P(int i10) {
        this.f21037G = i10;
    }

    public void Q(int i10) {
        P p10 = this.f21055s;
        if (!a() || p10 == null) {
            return;
        }
        p10.setListSelectionHidden(false);
        p10.setSelection(i10);
        if (p10.getChoiceMode() != 0) {
            p10.setItemChecked(i10, true);
        }
    }

    public void R(int i10) {
        this.f21057u = i10;
    }

    @Override // p169m.e
    public boolean a() {
        return this.f21052V.isShowing();
    }

    @Override // p169m.e
    public void b() {
        int iQ = q();
        boolean zA = A();
        androidx.core.widget.h.b(this.f21052V, this.f21060x);
        if (this.f21052V.isShowing()) {
            if (t().isAttachedToWindow()) {
                int width = this.f21057u;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = t().getWidth();
                }
                int i10 = this.f21056t;
                if (i10 == -1) {
                    if (!zA) {
                        iQ = -1;
                    }
                    if (zA) {
                        this.f21052V.setWidth(this.f21057u == -1 ? -1 : 0);
                        this.f21052V.setHeight(0);
                    } else {
                        this.f21052V.setWidth(this.f21057u == -1 ? -1 : 0);
                        this.f21052V.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iQ = i10;
                }
                this.f21052V.setOutsideTouchable((this.f21034D || this.f21033C) ? false : true);
                this.f21052V.update(t(), this.f21058v, this.f21059w, width < 0 ? -1 : width, iQ < 0 ? -1 : iQ);
                return;
            }
            return;
        }
        int width2 = this.f21057u;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = t().getWidth();
        }
        int i11 = this.f21056t;
        if (i11 == -1) {
            iQ = -1;
        } else if (i11 != -2) {
            iQ = i11;
        }
        this.f21052V.setWidth(width2);
        this.f21052V.setHeight(iQ);
        O(true);
        this.f21052V.setOutsideTouchable((this.f21034D || this.f21033C) ? false : true);
        this.f21052V.setTouchInterceptor(this.f21044N);
        if (this.f21031A) {
            androidx.core.widget.h.a(this.f21052V, this.f21062z);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f21030X;
            if (method != null) {
                try {
                    method.invoke(this.f21052V, this.f21050T);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            d.a(this.f21052V, this.f21050T);
        }
        androidx.core.widget.h.c(this.f21052V, t(), this.f21058v, this.f21059w, this.f21032B);
        this.f21055s.setSelection(-1);
        if (!this.f21051U || this.f21055s.isInTouchMode()) {
            r();
        }
        if (this.f21051U) {
            return;
        }
        this.f21048R.post(this.f21046P);
    }

    public int c() {
        return this.f21058v;
    }

    @Override // p169m.e
    public void dismiss() {
        this.f21052V.dismiss();
        C();
        this.f21052V.setContentView(null);
        this.f21055s = null;
        this.f21048R.removeCallbacks(this.f21043M);
    }

    public void e(int i10) {
        this.f21058v = i10;
    }

    public Drawable g() {
        return this.f21052V.getBackground();
    }

    public void i(int i10) {
        this.f21059w = i10;
        this.f21061y = true;
    }

    public int l() {
        if (this.f21061y) {
            return this.f21059w;
        }
        return 0;
    }

    public void m(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f21038H;
        if (dataSetObserver == null) {
            this.f21038H = new f();
        } else {
            ListAdapter listAdapter2 = this.f21054r;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f21054r = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f21038H);
        }
        P p10 = this.f21055s;
        if (p10 != null) {
            p10.setAdapter(this.f21054r);
        }
    }

    @Override // p169m.e
    public ListView o() {
        return this.f21055s;
    }

    public void p(Drawable drawable) {
        this.f21052V.setBackgroundDrawable(drawable);
    }

    public void r() {
        P p10 = this.f21055s;
        if (p10 != null) {
            p10.setListSelectionHidden(true);
            p10.requestLayout();
        }
    }

    P s(Context context, boolean z10) {
        return new P(context, z10);
    }

    public View t() {
        return this.f21039I;
    }

    public Object v() {
        if (a()) {
            return this.f21055s.getSelectedItem();
        }
        return null;
    }

    public long w() {
        if (a()) {
            return this.f21055s.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int x() {
        if (a()) {
            return this.f21055s.getSelectedItemPosition();
        }
        return -1;
    }

    public View y() {
        if (a()) {
            return this.f21055s.getSelectedView();
        }
        return null;
    }

    public int z() {
        return this.f21057u;
    }

    public U(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public U(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f21056t = -2;
        this.f21057u = -2;
        this.f21060x = 1002;
        this.f21032B = 0;
        this.f21033C = false;
        this.f21034D = false;
        this.f21035E = Integer.MAX_VALUE;
        this.f21037G = 0;
        this.f21043M = new i();
        this.f21044N = new h();
        this.f21045O = new g();
        this.f21046P = new e();
        this.f21049S = new Rect();
        this.f21053q = context;
        this.f21048R = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p099h.j.f36459l1, i10, i11);
        this.f21058v = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p099h.j.f36464m1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p099h.j.f36469n1, 0);
        this.f21059w = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f21061y = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C1674t c1674t = new C1674t(context, attributeSet, i10, i11);
        this.f21052V = c1674t;
        c1674t.setInputMethodMode(1);
    }
}
