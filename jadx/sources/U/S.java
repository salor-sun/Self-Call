package U;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* JADX INFO: loaded from: classes.dex */
public final class S implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AutofillManager f17030a;

    public S(AutofillManager autofillManager) {
        this.f17030a = autofillManager;
    }

    @Override // U.M
    public void a(View view, int i10, AutofillValue autofillValue) {
        this.f17030a.notifyValueChanged(view, i10, autofillValue);
    }

    @Override // U.M
    public void b(View view, int i10) {
        this.f17030a.notifyViewExited(view, i10);
    }

    @Override // U.M
    public void c(View view, int i10, boolean z10) {
        if (Build.VERSION.SDK_INT >= 27) {
            z.f17051a.a(view, this.f17030a, i10, z10);
        }
    }

    @Override // U.M
    public void commit() {
        this.f17030a.commit();
    }

    @Override // U.M
    public void d(View view, int i10, Rect rect) {
        this.f17030a.notifyViewEntered(view, i10, rect);
    }
}
