package p205o7;

import android.app.Dialog;

/* JADX INFO: loaded from: classes2.dex */
final class W extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f40577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ X f40578b;

    W(X x10, Dialog dialog) {
        this.f40578b = x10;
        this.f40577a = dialog;
    }

    @Override // p205o7.E
    public final void a() {
        this.f40578b.f40580r.o();
        if (this.f40577a.isShowing()) {
            this.f40577a.dismiss();
        }
    }
}
