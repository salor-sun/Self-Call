package androidx.transition;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
abstract class G extends E {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f26066f = true;

    static class a {
        static void a(View view, int i10, int i11, int i12, int i13) {
            view.setLeftTopRightBottom(i10, i11, i12, i13);
        }
    }

    G() {
    }

    @Override // androidx.transition.B
    public void d(View view, int i10, int i11, int i12, int i13) {
        if (f26066f) {
            try {
                a.a(view, i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f26066f = false;
            }
        }
    }
}
