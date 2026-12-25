package p198o0;

import androidx.compose.ui.graphics.f;
import androidx.compose.ui.graphics.i;

/* JADX INFO: loaded from: classes.dex */
final class B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f39942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f39943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f39944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f39945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f39946g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f39940a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f39941b = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f39947h = 8.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f39948i = i.f21920a.a();

    public final void a(f fVar) {
        this.f39940a = fVar.s();
        this.f39941b = fVar.F();
        this.f39942c = fVar.C();
        this.f39943d = fVar.A();
        this.f39944e = fVar.D();
        this.f39945f = fVar.h();
        this.f39946g = fVar.i();
        this.f39947h = fVar.l();
        this.f39948i = fVar.h0();
    }

    public final void b(B b10) {
        this.f39940a = b10.f39940a;
        this.f39941b = b10.f39941b;
        this.f39942c = b10.f39942c;
        this.f39943d = b10.f39943d;
        this.f39944e = b10.f39944e;
        this.f39945f = b10.f39945f;
        this.f39946g = b10.f39946g;
        this.f39947h = b10.f39947h;
        this.f39948i = b10.f39948i;
    }

    public final boolean c(B b10) {
        return this.f39940a == b10.f39940a && this.f39941b == b10.f39941b && this.f39942c == b10.f39942c && this.f39943d == b10.f39943d && this.f39944e == b10.f39944e && this.f39945f == b10.f39945f && this.f39946g == b10.f39946g && this.f39947h == b10.f39947h && i.c(this.f39948i, b10.f39948i);
    }
}
