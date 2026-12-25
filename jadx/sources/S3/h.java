package S3;

import M3.t;
import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set f16139a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f16140b;

    class a implements ViewTreeObserver.OnDrawListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f16141q;

        /* JADX INFO: renamed from: S3.h$a$a, reason: collision with other inner class name */
        class RunnableC0234a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnDrawListener f16143q;

            RunnableC0234a(ViewTreeObserver.OnDrawListener onDrawListener) {
                this.f16143q = onDrawListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                t.b().h();
                h.this.f16140b = true;
                h.b(a.this.f16141q, this.f16143q);
                h.this.f16139a.clear();
            }
        }

        a(View view) {
            this.f16141q = view;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Z3.l.v(new RunnableC0234a(this));
        }
    }

    h() {
    }

    static void b(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
    }

    @Override // S3.i
    public void a(Activity activity) {
        if (!this.f16140b && this.f16139a.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new a(decorView));
        }
    }
}
