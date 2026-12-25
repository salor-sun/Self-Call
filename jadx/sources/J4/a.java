package J4;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: J4.a$a, reason: collision with other inner class name */
    public static class C0118a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7891b;
    }

    private static boolean a(int i10) {
        return i10 == 0 || i10 == -2;
    }

    public static void b(C0118a c0118a, float f10, ViewGroup.LayoutParams layoutParams, int i10, int i11) {
        if (f10 <= 0.0f || layoutParams == null) {
            return;
        }
        if (a(layoutParams.height)) {
            c0118a.f7891b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0118a.f7890a) - i10) / f10) + i11), c0118a.f7891b), 1073741824);
        } else if (a(layoutParams.width)) {
            c0118a.f7890a = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0118a.f7891b) - i11) * f10) + i10), c0118a.f7890a), 1073741824);
        }
    }
}
