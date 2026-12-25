package androidx.compose.ui.platform;

import Na.AbstractC1193n;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class C0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f22223c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0 f22221a = new C0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p225q.L f22222b = new p225q.L(0, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f22224d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p225q.O f22225e = p225q.a0.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Comparator f22226f = new Comparator() { // from class: androidx.compose.ui.platform.A0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C0.e((View) obj, (View) obj2);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Comparator f22227g = new Comparator() { // from class: androidx.compose.ui.platform.B0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C0.c((View) obj, (View) obj2);
        }
    };

    private C0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(View view, View view2) {
        if (view == view2) {
            return 0;
        }
        p225q.O o10 = f22225e;
        Object objE = o10.e(view);
        p026bb.n.d(objE);
        Rect rect = (Rect) objE;
        Object objE2 = o10.e(view2);
        p026bb.n.d(objE2);
        Rect rect2 = (Rect) objE2;
        int i10 = rect.left - rect2.left;
        return i10 == 0 ? (rect.right - rect2.right) * f22224d : i10 * f22224d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(View view, View view2) {
        if (view == view2) {
            return 0;
        }
        p225q.O o10 = f22225e;
        Object objE = o10.e(view);
        p026bb.n.d(objE);
        Rect rect = (Rect) objE;
        Object objE2 = o10.e(view2);
        p026bb.n.d(objE2);
        Rect rect2 = (Rect) objE2;
        int i10 = rect.top - rect2.top;
        return i10 == 0 ? rect.bottom - rect2.bottom : i10;
    }

    public final void d(View[] viewArr, ViewGroup viewGroup, boolean z10) {
        int length = viewArr.length;
        if (length < 2) {
            return;
        }
        int iD = length - f22222b.d();
        for (int i10 = 0; i10 < iD; i10++) {
            f22222b.k(new Rect());
        }
        for (View view : viewArr) {
            p225q.L l10 = f22222b;
            int i11 = f22223c;
            f22223c = i11 + 1;
            Rect rect = (Rect) l10.c(i11);
            view.getDrawingRect(rect);
            viewGroup.offsetDescendantRectToMyCoords(view, rect);
            f22225e.x(view, rect);
        }
        AbstractC1193n.F(viewArr, f22226f);
        Object objE = f22225e.e(viewArr[0]);
        p026bb.n.d(objE);
        int iMax = ((Rect) objE).bottom;
        f22224d = z10 ? -1 : 1;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            Object objE2 = f22225e.e(viewArr[i13]);
            p026bb.n.d(objE2);
            Rect rect2 = (Rect) objE2;
            if (rect2.top >= iMax) {
                if (i13 - i12 > 1) {
                    AbstractC1193n.G(viewArr, f22227g, i12, i13);
                }
                iMax = rect2.bottom;
                i12 = i13;
            } else {
                iMax = Math.max(iMax, rect2.bottom);
            }
        }
        if (length - i12 > 1) {
            AbstractC1193n.G(viewArr, f22227g, i12, length);
        }
        f22223c = 0;
        f22225e.k();
    }
}
