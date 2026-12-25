package p305v9;

import W3.c;
import Z3.k;
import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import expo.modules.image.ExpoImageViewWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f44764e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Integer f44765f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f44766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f44767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f44768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f44769d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(Context context) {
            if (c() == null) {
                Object systemService = context.getSystemService("window");
                n.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) k.d((WindowManager) systemService)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                d(Integer.valueOf(Math.max(point.x, point.y)));
            }
            Integer numC = c();
            n.d(numC);
            return numC.intValue();
        }

        public final Integer c() {
            return y.f44765f;
        }

        public final void d(Integer num) {
            y.f44765f = num;
        }

        private a() {
        }
    }

    private static final class b implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final WeakReference f44770q;

        public b(y yVar) {
            n.g(yVar, "sizeDeterminer");
            this.f44770q = new WeakReference(yVar);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            y yVar = (y) this.f44770q.get();
            if (yVar == null) {
                return true;
            }
            yVar.c();
            return true;
        }
    }

    public y(WeakReference weakReference) {
        n.g(weakReference, "imageViewHolder");
        this.f44766a = weakReference;
        this.f44767b = new ArrayList();
    }

    private final int f(int i10, int i11, int i12) {
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.f44766a.get();
        if (expoImageViewWrapper == null) {
            return Integer.MIN_VALUE;
        }
        int i13 = i11 - i12;
        if (i13 > 0) {
            return i13;
        }
        if (this.f44768c && expoImageViewWrapper.isLayoutRequested()) {
            return 0;
        }
        int i14 = i10 - i12;
        if (i14 > 0) {
            return i14;
        }
        if (expoImageViewWrapper.isLayoutRequested() || i11 != -2) {
            return 0;
        }
        a aVar = f44764e;
        Context context = expoImageViewWrapper.getContext();
        n.f(context, "getContext(...)");
        return aVar.b(context);
    }

    private final int g() {
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.f44766a.get();
        if (expoImageViewWrapper == null) {
            return Integer.MIN_VALUE;
        }
        int paddingTop = expoImageViewWrapper.getPaddingTop() + expoImageViewWrapper.getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = expoImageViewWrapper.getLayoutParams();
        return f(expoImageViewWrapper.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
    }

    private final int h() {
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.f44766a.get();
        if (expoImageViewWrapper == null) {
            return Integer.MIN_VALUE;
        }
        int paddingLeft = expoImageViewWrapper.getPaddingLeft() + expoImageViewWrapper.getPaddingRight();
        ViewGroup.LayoutParams layoutParams = expoImageViewWrapper.getLayoutParams();
        return f(expoImageViewWrapper.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
    }

    private final boolean i(int i10) {
        return i10 > 0 || i10 == Integer.MIN_VALUE;
    }

    private final boolean j(int i10, int i11) {
        return i(i10) && i(i11);
    }

    private final void k(int i10, int i11) {
        Iterator it = new ArrayList(this.f44767b).iterator();
        n.f(it, "iterator(...)");
        while (it.hasNext()) {
            ((c) it.next()).c(i10, i11);
        }
    }

    public final void c() {
        if (this.f44767b.isEmpty()) {
            return;
        }
        int iH = h();
        int iG = g();
        if (j(iH, iG)) {
            k(iH, iG);
            d();
        }
    }

    public final void d() {
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.f44766a.get();
        ViewTreeObserver viewTreeObserver = expoImageViewWrapper != null ? expoImageViewWrapper.getViewTreeObserver() : null;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f44769d);
        }
        this.f44769d = null;
        this.f44767b.clear();
    }

    public final void e(c cVar) {
        n.g(cVar, "cb");
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.f44766a.get();
        if (expoImageViewWrapper == null) {
            return;
        }
        int iH = h();
        int iG = g();
        if (j(iH, iG)) {
            cVar.c(iH, iG);
            return;
        }
        if (!this.f44767b.contains(cVar)) {
            this.f44767b.add(cVar);
        }
        if (this.f44769d == null) {
            ViewTreeObserver viewTreeObserver = expoImageViewWrapper.getViewTreeObserver();
            b bVar = new b(this);
            this.f44769d = bVar;
            viewTreeObserver.addOnPreDrawListener(bVar);
        }
    }

    public final void l(c cVar) {
        n.g(cVar, "cb");
        this.f44767b.remove(cVar);
    }
}
