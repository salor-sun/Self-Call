package A8;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends AbstractC0627d {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final a f323R = new a(null);

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final com.swmansion.gesturehandler.react.o f324S = new com.swmansion.gesturehandler.react.o();

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Handler f325O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Runnable f326P = new Runnable() { // from class: A8.l
        @Override // java.lang.Runnable
        public final void run() {
            m.W0(this.f322q);
        }
    };

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private z f327Q = new z(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends AbstractC0627d.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f328b = m.class;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f329c = "HoverGestureHandler";

        @Override // A8.AbstractC0627d.c
        public String d() {
            return this.f329c;
        }

        @Override // A8.AbstractC0627d.c
        public Class e() {
            return this.f328b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public m a(Context context) {
            return new m();
        }

        @Override // A8.AbstractC0627d.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public B8.c c(m mVar) {
            p026bb.n.g(mVar, "handler");
            return new B8.c(mVar);
        }
    }

    private final void V0() {
        int iS = S();
        if (iS == 0) {
            q();
        } else if (iS == 2) {
            D();
        } else {
            if (iS != 4) {
                return;
            }
            B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(m mVar) {
        mVar.V0();
    }

    private final boolean Y0(AbstractC0627d abstractC0627d) {
        View viewW = abstractC0627d.W();
        while (viewW != null) {
            if (p026bb.n.c(viewW, W())) {
                return true;
            }
            Object parent = viewW.getParent();
            viewW = parent instanceof View ? (View) parent : null;
        }
        return false;
    }

    private final Boolean Z0(View view, View view2, View view3) {
        if (p026bb.n.c(view3, view2)) {
            return Boolean.TRUE;
        }
        if (p026bb.n.c(view3, view)) {
            return Boolean.FALSE;
        }
        if (!(view3 instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view3;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            Boolean boolZ0 = Z0(view, view2, f324S.c(viewGroup, i10));
            if (boolZ0 != null) {
                return boolZ0;
            }
        }
        return null;
    }

    static /* synthetic */ Boolean a1(m mVar, View view, View view2, View view3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            view3 = view.getRootView();
        }
        return mVar.Z0(view, view2, view3);
    }

    @Override // A8.AbstractC0627d
    public boolean K0(AbstractC0627d abstractC0627d) {
        p026bb.n.g(abstractC0627d, "handler");
        if (!(abstractC0627d instanceof m) || ((m) abstractC0627d).Y0(this)) {
            return super.K0(abstractC0627d);
        }
        View viewW = abstractC0627d.W();
        p026bb.n.d(viewW);
        View viewW2 = W();
        p026bb.n.d(viewW2);
        Boolean boolA1 = a1(this, viewW, viewW2, null, 4, null);
        p026bb.n.d(boolA1);
        return boolA1.booleanValue();
    }

    @Override // A8.AbstractC0627d
    public boolean L0(AbstractC0627d abstractC0627d) {
        p026bb.n.g(abstractC0627d, "handler");
        if (((abstractC0627d instanceof m) && (Y0(abstractC0627d) || ((m) abstractC0627d).Y0(this))) || (abstractC0627d instanceof com.swmansion.gesturehandler.react.k.b)) {
            return true;
        }
        return super.L0(abstractC0627d);
    }

    @Override // A8.AbstractC0627d
    public boolean M0(AbstractC0627d abstractC0627d) {
        p026bb.n.g(abstractC0627d, "handler");
        if ((abstractC0627d instanceof m) && !Y0(abstractC0627d) && !((m) abstractC0627d).Y0(this)) {
            View viewW = W();
            p026bb.n.d(viewW);
            View viewW2 = abstractC0627d.W();
            p026bb.n.d(viewW2);
            Boolean boolA1 = a1(this, viewW, viewW2, null, 4, null);
            if (boolA1 != null) {
                return boolA1.booleanValue();
            }
        }
        return super.M0(abstractC0627d);
    }

    public final z X0() {
        return this.f327Q;
    }

    @Override // A8.AbstractC0627d
    protected void l0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        p026bb.n.g(motionEvent, "event");
        p026bb.n.g(motionEvent2, "sourceEvent");
        if (motionEvent.getAction() == 0) {
            Handler handler = this.f325O;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f325O = null;
            return;
        }
        if (motionEvent.getAction() != 1 || f0()) {
            return;
        }
        V0();
    }

    @Override // A8.AbstractC0627d
    protected void m0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        p026bb.n.g(motionEvent, "event");
        p026bb.n.g(motionEvent2, "sourceEvent");
        if (motionEvent.getAction() == 10) {
            if (this.f325O == null) {
                this.f325O = new Handler(Looper.getMainLooper());
            }
            Handler handler = this.f325O;
            p026bb.n.d(handler);
            handler.postDelayed(this.f326P, 4L);
            return;
        }
        if (!f0()) {
            V0();
            return;
        }
        if (S() == 4 && motionEvent.getToolType(0) == 2) {
            this.f327Q = z.f458f.a(motionEvent);
            return;
        }
        if (S() == 0) {
            if (motionEvent.getAction() == 7 || motionEvent.getAction() == 9) {
                p();
                k();
            }
        }
    }

    @Override // A8.AbstractC0627d
    protected void o0() {
        super.o0();
        this.f327Q = new z(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null);
    }
}
