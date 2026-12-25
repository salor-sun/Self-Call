package G;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC0873y f5679b;

    public K(S.l lVar, boolean z10, AbstractC0873y abstractC0873y) {
        this.f5678a = z10;
        this.f5679b = abstractC0873y;
    }

    public final S.l a() {
        if (this.f5678a) {
            return null;
        }
        this.f5679b.k();
        p026bb.n.c(null, null);
        return null;
    }

    public /* synthetic */ K(S.l lVar, boolean z10, AbstractC0873y abstractC0873y, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : lVar, (i10 & 2) != 0 ? false : z10, abstractC0873y);
    }
}
