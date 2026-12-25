package p219p7;

import android.os.Bundle;
import java.util.Objects;
import p177m7.C2661a;

/* JADX INFO: loaded from: classes2.dex */
public final class V extends J {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ AbstractC2796c f41219g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(AbstractC2796c abstractC2796c, int i10, Bundle bundle) {
        super(abstractC2796c, i10, bundle);
        Objects.requireNonNull(abstractC2796c);
        this.f41219g = abstractC2796c;
    }

    @Override // p219p7.J
    protected final boolean e() {
        this.f41219g.f41256p.c(C2661a.f39357v);
        return true;
    }

    @Override // p219p7.J
    protected final void f(C2661a c2661a) {
        AbstractC2796c abstractC2796c = this.f41219g;
        if (abstractC2796c.r() && abstractC2796c.W()) {
            abstractC2796c.V(16);
        } else {
            abstractC2796c.f41256p.c(c2661a);
            abstractC2796c.J(c2661a);
        }
    }
}
