package p205o7;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class a0 implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ AbstractC2724g f40587q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ String f40588r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final /* synthetic */ b0 f40589s;

    a0(b0 b0Var, AbstractC2724g abstractC2724g, String str) {
        this.f40587q = abstractC2724g;
        this.f40588r = str;
        Objects.requireNonNull(b0Var);
        this.f40589s = b0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        b0 b0Var = this.f40589s;
        if (b0Var.k() > 0) {
            AbstractC2724g abstractC2724g = this.f40587q;
            if (b0Var.l() != null) {
                bundle = b0Var.l().getBundle(this.f40588r);
            } else {
                bundle = null;
            }
            abstractC2724g.f(bundle);
        }
        if (b0Var.k() >= 2) {
            this.f40587q.j();
        }
        if (b0Var.k() >= 3) {
            this.f40587q.h();
        }
        if (b0Var.k() >= 4) {
            this.f40587q.k();
        }
        if (b0Var.k() >= 5) {
            this.f40587q.g();
        }
    }
}
