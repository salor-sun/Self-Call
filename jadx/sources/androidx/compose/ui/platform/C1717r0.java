package androidx.compose.ui.platform;

import android.view.View;

/* JADX INFO: renamed from: androidx.compose.ui.platform.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1717r0 implements p058e0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f22551a;

    public C1717r0(View view) {
        this.f22551a = view;
    }

    @Override // p058e0.a
    public void a(int i10) {
        e0.b.a aVar = p058e0.b.f34343a;
        if (p058e0.b.b(i10, aVar.a())) {
            this.f22551a.performHapticFeedback(16);
            return;
        }
        if (p058e0.b.b(i10, aVar.b())) {
            this.f22551a.performHapticFeedback(6);
            return;
        }
        if (p058e0.b.b(i10, aVar.c())) {
            this.f22551a.performHapticFeedback(13);
            return;
        }
        if (p058e0.b.b(i10, aVar.d())) {
            this.f22551a.performHapticFeedback(23);
            return;
        }
        if (p058e0.b.b(i10, aVar.e())) {
            this.f22551a.performHapticFeedback(3);
            return;
        }
        if (p058e0.b.b(i10, aVar.f())) {
            this.f22551a.performHapticFeedback(0);
            return;
        }
        if (p058e0.b.b(i10, aVar.g())) {
            this.f22551a.performHapticFeedback(17);
            return;
        }
        if (p058e0.b.b(i10, aVar.h())) {
            this.f22551a.performHapticFeedback(27);
            return;
        }
        if (p058e0.b.b(i10, aVar.i())) {
            this.f22551a.performHapticFeedback(26);
            return;
        }
        if (p058e0.b.b(i10, aVar.j())) {
            this.f22551a.performHapticFeedback(9);
            return;
        }
        if (p058e0.b.b(i10, aVar.k())) {
            this.f22551a.performHapticFeedback(22);
        } else if (p058e0.b.b(i10, aVar.l())) {
            this.f22551a.performHapticFeedback(21);
        } else if (p058e0.b.b(i10, aVar.m())) {
            this.f22551a.performHapticFeedback(1);
        }
    }
}
