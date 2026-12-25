package androidx.compose.ui.layout;

import p198o0.n0;

/* JADX INFO: loaded from: classes.dex */
final class l extends m.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n0 f22027r;

    public l(n0 n0Var) {
        this.f22027r = n0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.m.a
    public int H() {
        return this.f22027r.getRoot().C0();
    }

    @Override // K0.l
    public float P0() {
        return this.f22027r.getDensity().P0();
    }

    @Override // K0.d
    public float getDensity() {
        return this.f22027r.getDensity().getDensity();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.m.a
    public K0.t z() {
        return this.f22027r.getLayoutDirection();
    }
}
