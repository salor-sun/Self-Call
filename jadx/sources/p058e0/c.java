package p058e0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f34344a;

    public c(View view) {
        this.f34344a = view;
    }

    @Override // p058e0.a
    public void a(int i10) {
        b.a aVar = b.f34343a;
        if (b.b(i10, aVar.a())) {
            this.f34344a.performHapticFeedback(16);
            return;
        }
        if (b.b(i10, aVar.b())) {
            this.f34344a.performHapticFeedback(6);
            return;
        }
        if (b.b(i10, aVar.c())) {
            this.f34344a.performHapticFeedback(13);
            return;
        }
        if (b.b(i10, aVar.d())) {
            this.f34344a.performHapticFeedback(23);
            return;
        }
        if (b.b(i10, aVar.e())) {
            this.f34344a.performHapticFeedback(3);
            return;
        }
        if (b.b(i10, aVar.f())) {
            this.f34344a.performHapticFeedback(0);
            return;
        }
        if (b.b(i10, aVar.g())) {
            this.f34344a.performHapticFeedback(17);
            return;
        }
        if (b.b(i10, aVar.h())) {
            this.f34344a.performHapticFeedback(27);
            return;
        }
        if (b.b(i10, aVar.i())) {
            this.f34344a.performHapticFeedback(26);
            return;
        }
        if (b.b(i10, aVar.j())) {
            this.f34344a.performHapticFeedback(9);
            return;
        }
        if (b.b(i10, aVar.k())) {
            this.f34344a.performHapticFeedback(22);
        } else if (b.b(i10, aVar.l())) {
            this.f34344a.performHapticFeedback(21);
        } else if (b.b(i10, aVar.m())) {
            this.f34344a.performHapticFeedback(1);
        }
    }
}
