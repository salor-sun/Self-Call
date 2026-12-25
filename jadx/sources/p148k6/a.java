package p148k6;

import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0503a f38475c = new C0503a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile int f38476a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewParent f38477b;

    /* JADX INFO: renamed from: k6.a$a, reason: collision with other inner class name */
    private static final class C0503a {
        public /* synthetic */ C0503a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0503a() {
        }
    }

    private final void c() {
        ViewParent viewParent = this.f38477b;
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(false);
        }
        this.f38477b = null;
    }

    @Override // p148k6.b
    public boolean a(ViewGroup viewGroup, MotionEvent motionEvent) {
        n.g(viewGroup, "view");
        n.g(motionEvent, "event");
        int i10 = this.f38476a;
        return (i10 == -1 || motionEvent.getAction() == 1 || viewGroup.getId() != i10) ? false : true;
    }

    public final void b() {
        this.f38476a = -1;
        c();
    }

    public final void d(int i10, ViewParent viewParent) {
        this.f38476a = i10;
        c();
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(true);
            this.f38477b = viewParent;
        }
    }
}
