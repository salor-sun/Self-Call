package com.swmansion.rnscreens;

import Na.AbstractC1199u;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class L extends C2323u {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final a f33434H = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final List f33435A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List f33436B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private U f33437C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f33438D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private J8.a f33439E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private List f33440F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f33441G;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ArrayList f33442x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Set f33443y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f33444z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(A a10, C2321s.d dVar) {
            if (dVar == null) {
                dVar = a10.f().getStackAnimation();
            }
            return (Build.VERSION.SDK_INT >= 33 || dVar == C2321s.d.SLIDE_FROM_BOTTOM || dVar == C2321s.d.FADE_FROM_BOTTOM || dVar == C2321s.d.IOS_FROM_RIGHT || dVar == C2321s.d.IOS_FROM_LEFT) && dVar != C2321s.d.NONE;
        }

        private a() {
        }
    }

    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Canvas f33445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f33446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f33447c;

        public b() {
        }

        public final void a() {
            L.this.b0(this);
            this.f33445a = null;
            this.f33446b = null;
            this.f33447c = 0L;
        }

        public final Canvas b() {
            return this.f33445a;
        }

        public final View c() {
            return this.f33446b;
        }

        public final long d() {
            return this.f33447c;
        }

        public final void e(Canvas canvas) {
            this.f33445a = canvas;
        }

        public final void f(View view) {
            this.f33446b = view;
        }

        public final void g(long j10) {
            this.f33447c = j10;
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33449a;

        static {
            int[] iArr = new int[C2321s.e.values().length];
            try {
                iArr[C2321s.e.FORM_SHEET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f33449a = iArr;
        }
    }

    public L(Context context) {
        super(context);
        this.f33442x = new ArrayList();
        this.f33443y = new HashSet();
        this.f33444z = new ArrayList();
        this.f33435A = new ArrayList();
        this.f33436B = new ArrayList();
        this.f33440F = new ArrayList();
    }

    private final void N() {
        int iF = C2121q0.f(this);
        Context context = getContext();
        p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherC = C2121q0.c((ReactContext) context, getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.d(new D8.t(iF, getId()));
        }
    }

    private final void O() {
        List<b> list = this.f33436B;
        this.f33436B = new ArrayList();
        for (b bVar : list) {
            bVar.a();
            this.f33435A.add(bVar);
        }
    }

    private final b P() {
        if (this.f33435A.isEmpty()) {
            return new b();
        }
        List list = this.f33435A;
        return (b) list.remove(AbstractC1199u.n(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q(p026bb.D d10, A a10) {
        p026bb.n.g(a10, "it");
        return a10 != d10.f27317q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R(p026bb.D d10, L l10, A a10) {
        p026bb.n.g(a10, "it");
        return !(a10 == d10.f27317q || AbstractC1199u.b0(l10.f33443y, a10)) || a10.f().getActivityState() == C2321s.a.INACTIVE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S(p026bb.D d10, A a10) {
        p026bb.n.g(a10, "it");
        return a10 != d10.f27317q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(A a10) {
        C2321s c2321sF;
        if (a10 == null || (c2321sF = a10.f()) == null) {
            return;
        }
        c2321sF.bringToFront();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U U(A a10) {
        p026bb.n.g(a10, "it");
        return (U) a10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V(A a10) {
        p026bb.n.g(a10, "it");
        return a10.f().getActivityState() == C2321s.a.INACTIVE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W(L l10, U u10) {
        p026bb.n.g(u10, "wrapper");
        return !l10.f33789q.contains(u10) || l10.f33443y.contains(u10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X(L l10, A a10) {
        p026bb.n.g(a10, "it");
        return (AbstractC1199u.b0(l10.f33443y, a10) || a10.f().getActivityState() == C2321s.a.INACTIVE) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Y(A a10) {
        p026bb.n.g(a10, "it");
        return a10.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z(p026bb.D d10, U u10) {
        p026bb.n.g(u10, "it");
        return u10 != d10.f27317q && u10.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0(b bVar) {
        Canvas canvasB = bVar.b();
        p026bb.n.d(canvasB);
        super.drawChild(canvasB, bVar.c(), bVar.d());
    }

    private final void c0(A a10) {
        U u10;
        if (this.f33789q.size() > 1 && a10 != null && (u10 = this.f33437C) != null && u10.a()) {
            ArrayList arrayList = this.f33789q;
            for (A a11 : AbstractC1199u.R(AbstractC1199u.L0(arrayList, p111hb.g.q(0, arrayList.size() - 1)))) {
                a11.f().d(4);
                if (p026bb.n.c(a11, a10)) {
                    break;
                }
            }
        }
        C2321s topScreen = getTopScreen();
        if (topScreen != null) {
            topScreen.d(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.rnscreens.C2323u
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public U c(C2321s c2321s) {
        p026bb.n.g(c2321s, "screen");
        return c.f33449a[c2321s.getStackPresentation().ordinal()] == 1 ? new T(c2321s) : new T(c2321s);
    }

    public final void M(U u10) {
        p026bb.n.g(u10, "screenFragment");
        this.f33443y.add(u10);
        v();
    }

    public final void a0() {
        if (this.f33438D) {
            return;
        }
        N();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        p026bb.n.g(canvas, "canvas");
        super.dispatchDraw(canvas);
        J8.a aVar = this.f33439E;
        if (aVar != null) {
            aVar.a(this.f33436B);
        }
        O();
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        p026bb.n.g(canvas, "canvas");
        p026bb.n.g(view, "child");
        List list = this.f33436B;
        b bVarP = P();
        bVarP.e(canvas);
        bVarP.f(view);
        bVarP.g(j10);
        list.add(bVarP);
        return true;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        J8.a aVar;
        p026bb.n.g(view, "view");
        super.endViewTransition(view);
        this.f33440F.remove(view);
        if (this.f33440F.isEmpty() && (aVar = this.f33439E) != null) {
            aVar.disable();
        }
        if (this.f33438D) {
            this.f33438D = false;
            N();
        }
    }

    public final ArrayList<U> getFragments() {
        return this.f33442x;
    }

    public final boolean getGoingForward() {
        return this.f33441G;
    }

    public final C2321s getRootScreen() {
        Object next;
        C2321s c2321sF;
        Iterator it = this.f33789q.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (AbstractC1199u.b0(this.f33443y, (A) next));
        A a10 = (A) next;
        if (a10 == null || (c2321sF = a10.f()) == null) {
            throw new IllegalStateException("[RNScreens] Stack has no root screen set");
        }
        return c2321sF;
    }

    public final List<String> getScreenIds() {
        ArrayList arrayList = this.f33789q;
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((A) it.next()).f().getScreenId());
        }
        return arrayList2;
    }

    @Override // com.swmansion.rnscreens.C2323u
    public C2321s getTopScreen() {
        U u10 = this.f33437C;
        if (u10 != null) {
            return u10.f();
        }
        return null;
    }

    @Override // com.swmansion.rnscreens.C2323u
    public boolean n(A a10) {
        return super.n(a10) && !AbstractC1199u.b0(this.f33443y, a10);
    }

    @Override // com.swmansion.rnscreens.C2323u
    protected void o() {
        Iterator it = this.f33442x.iterator();
        while (it.hasNext()) {
            ((U) it.next()).l();
        }
    }

    public final void setGoingForward(boolean z10) {
        this.f33441G = z10;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        J8.a aVar;
        p026bb.n.g(view, "view");
        if (!(view instanceof J8.e)) {
            throw new IllegalStateException(("[RNScreens] Unexpected type of ScreenStack direct subview " + view.getClass()).toString());
        }
        super.startViewTransition(view);
        if (((J8.e) view).getFragment$react_native_screens_release().u0()) {
            this.f33440F.add(view);
        }
        if (!this.f33440F.isEmpty() && (aVar = this.f33439E) != null) {
            aVar.enable();
        }
        this.f33438D = true;
    }

    @Override // com.swmansion.rnscreens.C2323u
    public void t() {
        C2321s.d stackAnimation;
        boolean z10;
        C2321s c2321sF;
        U u10;
        int iV;
        Object obj;
        C2321s c2321sF2;
        final p026bb.D d10 = new p026bb.D();
        final p026bb.D d11 = new p026bb.D();
        this.f33439E = null;
        p294uc.i iVarY = p294uc.l.y(AbstractC1199u.Z(AbstractC1199u.S(this.f33789q)), new Function1() { // from class: com.swmansion.rnscreens.B
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj2) {
                return Boolean.valueOf(L.X(this.f33426q, (A) obj2));
            }
        });
        d10.f27317q = p294uc.l.C(iVarY);
        A a10 = (A) p294uc.l.C(p294uc.l.x(iVarY, new Function1() { // from class: com.swmansion.rnscreens.C
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj2) {
                return Boolean.valueOf(L.Y((A) obj2));
            }
        }));
        if (a10 == null || a10 == d10.f27317q) {
            a10 = null;
        }
        d11.f27317q = a10;
        boolean z11 = AbstractC1199u.b0(this.f33442x, d10.f27317q) && !AbstractC1199u.b0(this.f33444z, d10.f27317q);
        Object obj2 = d10.f27317q;
        U u11 = this.f33437C;
        boolean z12 = obj2 != u11;
        if (obj2 == null || z11) {
            if (obj2 == null || u11 == null || !z12) {
                stackAnimation = null;
                z10 = true;
            } else {
                stackAnimation = (u11 == null || (c2321sF = u11.f()) == null) ? null : c2321sF.getStackAnimation();
                z10 = false;
            }
        } else if (u11 != null) {
            z10 = (u11 != null && this.f33789q.contains(u11)) || (((A) d10.f27317q).f().getReplaceAnimation() == C2321s.c.PUSH);
            if (z10) {
                c2321sF2 = ((A) d10.f27317q).f();
            } else {
                U u12 = this.f33437C;
                if (u12 == null || (c2321sF2 = u12.f()) == null) {
                    stackAnimation = null;
                }
            }
            stackAnimation = c2321sF2.getStackAnimation();
        } else {
            stackAnimation = C2321s.d.NONE;
            this.f33441G = true;
            z10 = true;
        }
        this.f33441G = z10;
        if (z10 && (obj = d10.f27317q) != null && f33434H.b((A) obj, stackAnimation) && d11.f27317q == null) {
            this.f33439E = new J8.d();
        } else if (d10.f27317q != null && z11 && (u10 = this.f33437C) != null && u10.a() && !((A) d10.f27317q).a() && (iV = p294uc.l.v(p294uc.l.P(AbstractC1199u.Z(AbstractC1199u.S(this.f33442x)), new Function1() { // from class: com.swmansion.rnscreens.D
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj3) {
                return Boolean.valueOf(L.Z(d10, (U) obj3));
            }
        }))) > 1) {
            this.f33439E = new J8.c(Math.max((AbstractC1199u.n(this.f33442x) - iV) + 1, 0));
        }
        androidx.fragment.app.x xVarG = g();
        if (stackAnimation != null) {
            L8.c.a(xVarG, stackAnimation, z10);
        }
        Iterator it = p294uc.l.y(AbstractC1199u.Z(this.f33442x), new Function1() { // from class: com.swmansion.rnscreens.E
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj3) {
                return Boolean.valueOf(L.W(this.f33428q, (U) obj3));
            }
        }).iterator();
        while (it.hasNext()) {
            xVarG.m(((U) it.next()).c());
        }
        Iterator it2 = p294uc.l.y(p294uc.l.P(AbstractC1199u.Z(this.f33789q), new Function1() { // from class: com.swmansion.rnscreens.F
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj3) {
                return Boolean.valueOf(L.Q(d11, (A) obj3));
            }
        }), new Function1() { // from class: com.swmansion.rnscreens.G
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj3) {
                return Boolean.valueOf(L.R(d10, this, (A) obj3));
            }
        }).iterator();
        while (it2.hasNext()) {
            xVarG.m(((A) it2.next()).c());
        }
        Object obj3 = d11.f27317q;
        if (obj3 == null || ((A) obj3).c().o0()) {
            Object obj4 = d10.f27317q;
            if (obj4 != null && !((A) obj4).c().o0()) {
                if (C8.l.c(((A) d10.f27317q).f())) {
                    ((A) d10.f27317q).c().D1();
                }
                xVarG.b(getId(), ((A) d10.f27317q).c());
            }
        } else {
            final A a11 = (A) d10.f27317q;
            Iterator it3 = p294uc.l.x(AbstractC1199u.Z(this.f33789q), new Function1() { // from class: com.swmansion.rnscreens.H
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj5) {
                    return Boolean.valueOf(L.S(d11, (A) obj5));
                }
            }).iterator();
            while (it3.hasNext()) {
                xVarG.b(getId(), ((A) it3.next()).c()).p(new Runnable() { // from class: com.swmansion.rnscreens.I
                    @Override // java.lang.Runnable
                    public final void run() {
                        L.T(a11);
                    }
                });
            }
        }
        Object obj5 = d10.f27317q;
        this.f33437C = obj5 instanceof U ? (U) obj5 : null;
        this.f33442x.clear();
        AbstractC1199u.C(this.f33442x, p294uc.l.J(AbstractC1199u.Z(this.f33789q), new Function1() { // from class: com.swmansion.rnscreens.J
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj6) {
                return L.U((A) obj6);
            }
        }));
        this.f33444z = p294uc.l.R(p294uc.l.y(AbstractC1199u.Z(this.f33789q), new Function1() { // from class: com.swmansion.rnscreens.K
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj6) {
                return Boolean.valueOf(L.V((A) obj6));
            }
        }));
        c0((A) d11.f27317q);
        xVarG.j();
    }

    @Override // com.swmansion.rnscreens.C2323u
    public void w() {
        this.f33443y.clear();
        super.w();
    }

    @Override // com.swmansion.rnscreens.C2323u
    public void y(int i10) {
        Set set = this.f33443y;
        p026bb.J.a(set).remove(m(i10));
        super.y(i10);
    }
}
