package androidx.compose.ui.layout;

import p198o0.S;

/* JADX INFO: loaded from: classes.dex */
final class i extends m.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final S f22025r;

    public i(S s10) {
        this.f22025r = s10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.m.a
    public int H() {
        return this.f22025r.A0();
    }

    @Override // K0.l
    public float P0() {
        return this.f22025r.P0();
    }

    @Override // K0.d
    public float getDensity() {
        return this.f22025r.getDensity();
    }

    @Override // androidx.compose.ui.layout.m.a
    public float y(s sVar, float f10) {
        return sVar.b() != null ? ((Number) sVar.b().w(this, Float.valueOf(f10))).floatValue() : this.f22025r.m1(sVar, f10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.m.a
    public K0.t z() {
        return this.f22025r.getLayoutDirection();
    }
}
