package A8;

import android.content.Context;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.textinput.C2141j;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends AbstractC0627d {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final b f347R = new b(null);

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final a f348S = new a();

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f349O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f350P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private e f351Q = f348S;

    public static final class a implements e {
        a() {
        }

        @Override // A8.q.e
        public boolean a() {
            return e.a.f(this);
        }

        @Override // A8.q.e
        public Boolean b(AbstractC0627d abstractC0627d) {
            return e.a.g(this, abstractC0627d);
        }

        @Override // A8.q.e
        public boolean c(MotionEvent motionEvent) {
            return e.a.c(this, motionEvent);
        }

        @Override // A8.q.e
        public boolean d() {
            return e.a.h(this);
        }

        @Override // A8.q.e
        public boolean e(View view) {
            return e.a.b(this, view);
        }

        @Override // A8.q.e
        public Boolean f(View view, MotionEvent motionEvent) {
            return e.a.e(this, view, motionEvent);
        }

        @Override // A8.q.e
        public void g(MotionEvent motionEvent) {
            e.a.d(this, motionEvent);
        }

        @Override // A8.q.e
        public void h(MotionEvent motionEvent) {
            e.a.a(this, motionEvent);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(View view, MotionEvent motionEvent) {
            return (view instanceof ViewGroup) && ((ViewGroup) view).onInterceptTouchEvent(motionEvent);
        }

        private b() {
        }
    }

    private static final class c implements e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final q f352q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final C2141j f353r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private float f354s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private float f355t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f356u;

        public c(q qVar, C2141j c2141j) {
            p026bb.n.g(qVar, "handler");
            p026bb.n.g(c2141j, "editText");
            this.f352q = qVar;
            this.f353r = c2141j;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(c2141j.getContext());
            this.f356u = viewConfiguration.getScaledTouchSlop() * viewConfiguration.getScaledTouchSlop();
        }

        @Override // A8.q.e
        public boolean a() {
            return true;
        }

        @Override // A8.q.e
        public Boolean b(AbstractC0627d abstractC0627d) {
            p026bb.n.g(abstractC0627d, "handler");
            return Boolean.valueOf(abstractC0627d.T() > 0 && !(abstractC0627d instanceof q));
        }

        @Override // A8.q.e
        public boolean c(MotionEvent motionEvent) {
            return e.a.c(this, motionEvent);
        }

        @Override // A8.q.e
        public boolean d() {
            return true;
        }

        @Override // A8.q.e
        public boolean e(View view) {
            return e.a.b(this, view);
        }

        @Override // A8.q.e
        public Boolean f(View view, MotionEvent motionEvent) {
            return e.a.e(this, view, motionEvent);
        }

        @Override // A8.q.e
        public void g(MotionEvent motionEvent) {
            p026bb.n.g(motionEvent, "event");
            this.f352q.k();
            this.f353r.onTouchEvent(motionEvent);
            this.f354s = motionEvent.getX();
            this.f355t = motionEvent.getY();
        }

        @Override // A8.q.e
        public void h(MotionEvent motionEvent) {
            p026bb.n.g(motionEvent, "event");
            if (((motionEvent.getX() - this.f354s) * (motionEvent.getX() - this.f354s)) + ((motionEvent.getY() - this.f355t) * (motionEvent.getY() - this.f355t)) < this.f356u) {
                this.f353r.N();
            }
        }
    }

    public static final class d extends AbstractC0627d.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f357d = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f358b = q.class;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f359c = "NativeViewGestureHandler";

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        @Override // A8.AbstractC0627d.c
        public String d() {
            return this.f359c;
        }

        @Override // A8.AbstractC0627d.c
        public Class e() {
            return this.f358b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public q a(Context context) {
            return new q();
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public B8.f c(q qVar) {
            p026bb.n.g(qVar, "handler");
            return new B8.f(qVar);
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(q qVar, ReadableMap readableMap) {
            p026bb.n.g(qVar, "handler");
            p026bb.n.g(readableMap, "config");
            super.f(qVar, readableMap);
            if (readableMap.hasKey("shouldActivateOnStart")) {
                qVar.f349O = readableMap.getBoolean("shouldActivateOnStart");
            }
            if (readableMap.hasKey("disallowInterruption")) {
                qVar.f350P = readableMap.getBoolean("disallowInterruption");
            }
        }
    }

    public interface e {

        public static final class a {
            public static void a(e eVar, MotionEvent motionEvent) {
                p026bb.n.g(motionEvent, "event");
            }

            public static boolean b(e eVar, View view) {
                p026bb.n.g(view, "view");
                return view.isPressed();
            }

            public static boolean c(e eVar, MotionEvent motionEvent) {
                p026bb.n.g(motionEvent, "event");
                return true;
            }

            public static void d(e eVar, MotionEvent motionEvent) {
                p026bb.n.g(motionEvent, "event");
            }

            public static Boolean e(e eVar, View view, MotionEvent motionEvent) {
                p026bb.n.g(motionEvent, "event");
                if (view != null) {
                    return Boolean.valueOf(view.onTouchEvent(motionEvent));
                }
                return null;
            }

            public static boolean f(e eVar) {
                return false;
            }

            public static Boolean g(e eVar, AbstractC0627d abstractC0627d) {
                p026bb.n.g(abstractC0627d, "handler");
                return null;
            }

            public static boolean h(e eVar) {
                return false;
            }
        }

        boolean a();

        Boolean b(AbstractC0627d abstractC0627d);

        boolean c(MotionEvent motionEvent);

        boolean d();

        boolean e(View view);

        Boolean f(View view, MotionEvent motionEvent);

        void g(MotionEvent motionEvent);

        void h(MotionEvent motionEvent);
    }

    private static final class f implements e {
        @Override // A8.q.e
        public boolean a() {
            return e.a.f(this);
        }

        @Override // A8.q.e
        public Boolean b(AbstractC0627d abstractC0627d) {
            return e.a.g(this, abstractC0627d);
        }

        @Override // A8.q.e
        public boolean c(MotionEvent motionEvent) {
            return e.a.c(this, motionEvent);
        }

        @Override // A8.q.e
        public boolean d() {
            return e.a.h(this);
        }

        @Override // A8.q.e
        public boolean e(View view) {
            return e.a.b(this, view);
        }

        @Override // A8.q.e
        public Boolean f(View view, MotionEvent motionEvent) {
            p026bb.n.g(motionEvent, "event");
            if (view != null) {
                return Boolean.valueOf(view.dispatchTouchEvent(motionEvent));
            }
            return null;
        }

        @Override // A8.q.e
        public void g(MotionEvent motionEvent) {
            e.a.d(this, motionEvent);
        }

        @Override // A8.q.e
        public void h(MotionEvent motionEvent) {
            e.a.a(this, motionEvent);
        }
    }

    private static final class g implements e {
        @Override // A8.q.e
        public boolean a() {
            return true;
        }

        @Override // A8.q.e
        public Boolean b(AbstractC0627d abstractC0627d) {
            return e.a.g(this, abstractC0627d);
        }

        @Override // A8.q.e
        public boolean c(MotionEvent motionEvent) {
            return e.a.c(this, motionEvent);
        }

        @Override // A8.q.e
        public boolean d() {
            return e.a.h(this);
        }

        @Override // A8.q.e
        public boolean e(View view) {
            return e.a.b(this, view);
        }

        @Override // A8.q.e
        public Boolean f(View view, MotionEvent motionEvent) {
            return e.a.e(this, view, motionEvent);
        }

        @Override // A8.q.e
        public void g(MotionEvent motionEvent) {
            e.a.d(this, motionEvent);
        }

        @Override // A8.q.e
        public void h(MotionEvent motionEvent) {
            e.a.a(this, motionEvent);
        }
    }

    private static final class h implements e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final q f360q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final com.facebook.react.views.swiperefresh.a f361r;

        public h(q qVar, com.facebook.react.views.swiperefresh.a aVar) {
            p026bb.n.g(qVar, "handler");
            p026bb.n.g(aVar, "swipeRefreshLayout");
            this.f360q = qVar;
            this.f361r = aVar;
        }

        @Override // A8.q.e
        public boolean a() {
            return e.a.f(this);
        }

        @Override // A8.q.e
        public Boolean b(AbstractC0627d abstractC0627d) {
            return e.a.g(this, abstractC0627d);
        }

        @Override // A8.q.e
        public boolean c(MotionEvent motionEvent) {
            return e.a.c(this, motionEvent);
        }

        @Override // A8.q.e
        public boolean d() {
            return true;
        }

        @Override // A8.q.e
        public boolean e(View view) {
            return e.a.b(this, view);
        }

        @Override // A8.q.e
        public Boolean f(View view, MotionEvent motionEvent) {
            return e.a.e(this, view, motionEvent);
        }

        @Override // A8.q.e
        public void g(MotionEvent motionEvent) {
            ArrayList arrayListS;
            p026bb.n.g(motionEvent, "event");
            View childAt = this.f361r.getChildAt(0);
            AbstractC0627d abstractC0627d = null;
            ScrollView scrollView = childAt instanceof ScrollView ? (ScrollView) childAt : null;
            if (scrollView == null) {
                return;
            }
            A8.i iVarP = this.f360q.P();
            if (iVarP != null && (arrayListS = iVarP.s(scrollView)) != null) {
                Iterator it = arrayListS.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    abstractC0627d = (AbstractC0627d) it.next();
                } while (!(abstractC0627d instanceof q));
            }
            if (abstractC0627d == null || abstractC0627d.S() != 4 || scrollView.getScrollY() <= 0) {
                return;
            }
            this.f360q.D();
        }

        @Override // A8.q.e
        public void h(MotionEvent motionEvent) {
            e.a.a(this, motionEvent);
        }
    }

    private static final class i implements e {
        @Override // A8.q.e
        public boolean a() {
            return e.a.f(this);
        }

        @Override // A8.q.e
        public Boolean b(AbstractC0627d abstractC0627d) {
            p026bb.n.g(abstractC0627d, "handler");
            return Boolean.FALSE;
        }

        @Override // A8.q.e
        public boolean c(MotionEvent motionEvent) {
            return e.a.c(this, motionEvent);
        }

        @Override // A8.q.e
        public boolean d() {
            return e.a.h(this);
        }

        @Override // A8.q.e
        public boolean e(View view) {
            p026bb.n.g(view, "view");
            return view instanceof com.facebook.react.views.text.m;
        }

        @Override // A8.q.e
        public Boolean f(View view, MotionEvent motionEvent) {
            return e.a.e(this, view, motionEvent);
        }

        @Override // A8.q.e
        public void g(MotionEvent motionEvent) {
            e.a.d(this, motionEvent);
        }

        @Override // A8.q.e
        public void h(MotionEvent motionEvent) {
            e.a.a(this, motionEvent);
        }
    }

    public q() {
        G0(true);
    }

    private final void W0() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setAction(3);
        e eVar = this.f351Q;
        View viewW = W();
        p026bb.n.d(motionEventObtain);
        eVar.f(viewW, motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // A8.AbstractC0627d
    public boolean K0(AbstractC0627d abstractC0627d) {
        p026bb.n.g(abstractC0627d, "handler");
        return !this.f350P;
    }

    @Override // A8.AbstractC0627d
    public boolean L0(AbstractC0627d abstractC0627d) {
        p026bb.n.g(abstractC0627d, "handler");
        Boolean boolB = this.f351Q.b(abstractC0627d);
        if (boolB != null) {
            return boolB.booleanValue();
        }
        if (super.L0(abstractC0627d)) {
            return true;
        }
        if ((abstractC0627d instanceof q) && abstractC0627d.S() == 4 && ((q) abstractC0627d).f350P) {
            return false;
        }
        boolean z10 = this.f350P;
        return !(S() == 4 && abstractC0627d.S() == 4 && !z10) && S() == 4 && !z10 && (!this.f351Q.a() || abstractC0627d.T() > 0);
    }

    public final boolean X0() {
        return this.f350P;
    }

    @Override // A8.AbstractC0627d
    protected void j0() {
        W0();
    }

    @Override // A8.AbstractC0627d
    protected void k0() {
        W0();
    }

    @Override // A8.AbstractC0627d
    protected void l0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        p026bb.n.g(motionEvent, "event");
        p026bb.n.g(motionEvent2, "sourceEvent");
        View viewW = W();
        p026bb.n.d(viewW);
        Context context = viewW.getContext();
        p026bb.n.f(context, "getContext(...)");
        boolean zC = com.swmansion.gesturehandler.react.a.c(context);
        if ((viewW instanceof RNGestureHandlerButtonViewManager.a) && zC) {
            return;
        }
        if (motionEvent.getActionMasked() == 1) {
            if (S() != 0 || this.f351Q.c(motionEvent)) {
                this.f351Q.f(viewW, motionEvent);
                if ((S() == 0 || S() == 2) && this.f351Q.e(viewW)) {
                    k();
                }
                if (S() == 0) {
                    q();
                } else {
                    B();
                }
            } else {
                q();
            }
            this.f351Q.h(motionEvent);
            return;
        }
        if (S() != 0 && S() != 2) {
            if (S() == 4) {
                this.f351Q.f(viewW, motionEvent);
                return;
            }
            return;
        }
        if (this.f349O) {
            f347R.b(viewW, motionEvent);
            this.f351Q.f(viewW, motionEvent);
            k();
        } else if (f347R.b(viewW, motionEvent)) {
            this.f351Q.f(viewW, motionEvent);
            k();
        } else if (this.f351Q.d()) {
            this.f351Q.g(motionEvent);
        } else {
            if (S() == 2 || !this.f351Q.c(motionEvent)) {
                return;
            }
            p();
        }
    }

    @Override // A8.AbstractC0627d
    protected void n0() {
        KeyEvent.Callback callbackW = W();
        if (callbackW instanceof e) {
            this.f351Q = (e) callbackW;
            return;
        }
        if (callbackW instanceof C2141j) {
            this.f351Q = new c(this, (C2141j) callbackW);
            return;
        }
        if (callbackW instanceof com.facebook.react.views.swiperefresh.a) {
            this.f351Q = new h(this, (com.facebook.react.views.swiperefresh.a) callbackW);
            return;
        }
        if (callbackW instanceof com.facebook.react.views.scroll.h) {
            this.f351Q = new g();
            return;
        }
        if (callbackW instanceof com.facebook.react.views.scroll.g) {
            this.f351Q = new g();
        } else if (callbackW instanceof com.facebook.react.views.text.m) {
            this.f351Q = new i();
        } else if (callbackW instanceof com.facebook.react.views.view.g) {
            this.f351Q = new f();
        }
    }

    @Override // A8.AbstractC0627d
    protected void o0() {
        this.f351Q = f348S;
    }

    @Override // A8.AbstractC0627d
    public void s0() {
        super.s0();
        this.f349O = false;
        this.f350P = false;
        G0(true);
    }
}
