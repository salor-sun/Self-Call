package com.facebook.react.views.scroll;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.C2121q0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements UIManagerListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ViewGroup f30470q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f30471r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f30472s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private WeakReference f30473t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Rect f30474u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f30475v;

    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0414a f30476c = new C0414a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Integer f30478b;

        /* JADX INFO: renamed from: com.facebook.react.views.scroll.c$a$a, reason: collision with other inner class name */
        public static final class C0414a {
            public /* synthetic */ C0414a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(ReadableMap readableMap) {
                p026bb.n.g(readableMap, "value");
                return new a(readableMap.getInt("minIndexForVisible"), readableMap.hasKey("autoscrollToTopThreshold") ? Integer.valueOf(readableMap.getInt("autoscrollToTopThreshold")) : null);
            }

            private C0414a() {
            }
        }

        public a(int i10, Integer num) {
            this.f30477a = i10;
            this.f30478b = num;
        }

        public final Integer a() {
            return this.f30478b;
        }

        public final int b() {
            return this.f30477a;
        }
    }

    public c(ViewGroup viewGroup, boolean z10) {
        this.f30470q = viewGroup;
        this.f30471r = z10;
    }

    private final void b() {
        ViewGroup viewGroup;
        com.facebook.react.views.view.g gVarC;
        float y10;
        int height;
        a aVar = this.f30472s;
        if (aVar == null || (viewGroup = this.f30470q) == null || (gVarC = c()) == null) {
            return;
        }
        int scrollX = this.f30471r ? viewGroup.getScrollX() : viewGroup.getScrollY();
        int childCount = gVarC.getChildCount();
        for (int iB = aVar.b(); iB < childCount; iB++) {
            View childAt = gVarC.getChildAt(iB);
            if (this.f30471r) {
                y10 = childAt.getX();
                height = childAt.getWidth();
            } else {
                y10 = childAt.getY();
                height = childAt.getHeight();
            }
            if (y10 + height > scrollX || iB == gVarC.getChildCount() - 1) {
                this.f30473t = new WeakReference(childAt);
                Rect rect = new Rect();
                childAt.getHitRect(rect);
                this.f30474u = rect;
                return;
            }
        }
    }

    private final com.facebook.react.views.view.g c() {
        ViewGroup viewGroup = this.f30470q;
        return (com.facebook.react.views.view.g) (viewGroup != null ? viewGroup.getChildAt(0) : null);
    }

    private final UIManager d() {
        ViewGroup viewGroup = this.f30470q;
        ReactContext reactContext = (ReactContext) (viewGroup != null ? viewGroup.getContext() : null);
        if (reactContext == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ViewGroup viewGroup2 = this.f30470q;
        UIManager uIManagerG = C2121q0.g(reactContext, p176m6.a.a(viewGroup2 != null ? viewGroup2.getId() : 0));
        if (uIManagerG != null) {
            return uIManagerG;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void i() {
        WeakReference weakReference;
        Rect rect;
        View view;
        ViewGroup viewGroup;
        a aVar = this.f30472s;
        if (aVar == null || (weakReference = this.f30473t) == null || (rect = this.f30474u) == null || (view = (View) weakReference.get()) == null || (viewGroup = this.f30470q) == 0) {
            return;
        }
        Rect rect2 = new Rect();
        view.getHitRect(rect2);
        if (this.f30471r) {
            int i10 = rect2.left - rect.left;
            if (i10 != 0) {
                int scrollX = viewGroup.getScrollX();
                o.d dVar = (o.d) viewGroup;
                dVar.a(i10 + scrollX, viewGroup.getScrollY());
                this.f30474u = rect2;
                if (aVar.a() == null || scrollX > aVar.a().intValue()) {
                    return;
                }
                dVar.b(0, viewGroup.getScrollY());
                return;
            }
            return;
        }
        int i11 = rect2.top - rect.top;
        if (i11 != 0) {
            int scrollY = viewGroup.getScrollY();
            o.d dVar2 = (o.d) viewGroup;
            dVar2.a(viewGroup.getScrollX(), i11 + scrollY);
            this.f30474u = rect2;
            if (aVar.a() == null || scrollY > aVar.a().intValue()) {
                return;
            }
            dVar2.b(viewGroup.getScrollX(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(c cVar) {
        cVar.b();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uIManager) {
        p026bb.n.g(uIManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(UIManager uIManager) {
        p026bb.n.g(uIManager, "uiManager");
        i();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uIManager) {
        p026bb.n.g(uIManager, "uiManager");
    }

    public final void e(a aVar) {
        this.f30472s = aVar;
    }

    public final void f() {
        if (this.f30475v) {
            return;
        }
        this.f30475v = true;
        d().addUIManagerEventListener(this);
    }

    public final void g() {
        if (this.f30475v) {
            this.f30475v = false;
            d().removeUIManagerEventListener(this);
        }
    }

    public final void h() {
        ViewGroup viewGroup = this.f30470q;
        if (viewGroup == null || p176m6.a.a(viewGroup.getId()) == 2) {
            return;
        }
        i();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uIManager) {
        p026bb.n.g(uIManager, "uiManager");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.views.scroll.b
            @Override // java.lang.Runnable
            public final void run() {
                c.j(this.f30469q);
            }
        });
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(UIManager uIManager) {
        p026bb.n.g(uIManager, "uiManager");
        b();
    }
}
