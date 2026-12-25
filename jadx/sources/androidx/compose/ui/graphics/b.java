package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import p001a0.AbstractC1627a0;
import p001a0.K;
import p001a0.m0;
import p001a0.p0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f21836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Shader f21838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AbstractC1627a0 f21839d;

    public b(Paint paint) {
        this.f21836a = paint;
        this.f21837b = c.f21844a.B();
    }

    @Override // p001a0.m0
    public Shader A() {
        return this.f21838c;
    }

    @Override // p001a0.m0
    public void B(float f10) {
        K.t(this.f21836a, f10);
    }

    @Override // p001a0.m0
    public int C() {
        return K.e(this.f21836a);
    }

    @Override // p001a0.m0
    public void D(int i10) {
        K.v(this.f21836a, i10);
    }

    @Override // p001a0.m0
    public void E(float f10) {
        K.u(this.f21836a, f10);
    }

    @Override // p001a0.m0
    public float F() {
        return K.i(this.f21836a);
    }

    @Override // p001a0.m0
    public float a() {
        return K.c(this.f21836a);
    }

    @Override // p001a0.m0
    public long b() {
        return K.d(this.f21836a);
    }

    @Override // p001a0.m0
    public void c(AbstractC1627a0 abstractC1627a0) {
        this.f21839d = abstractC1627a0;
        K.n(this.f21836a, abstractC1627a0);
    }

    @Override // p001a0.m0
    public void d(int i10) {
        if (c.E(this.f21837b, i10)) {
            return;
        }
        this.f21837b = i10;
        K.l(this.f21836a, i10);
    }

    @Override // p001a0.m0
    public void e(float f10) {
        K.k(this.f21836a, f10);
    }

    @Override // p001a0.m0
    public AbstractC1627a0 g() {
        return this.f21839d;
    }

    @Override // p001a0.m0
    public int o() {
        return this.f21837b;
    }

    @Override // p001a0.m0
    public void p(int i10) {
        K.r(this.f21836a, i10);
    }

    @Override // p001a0.m0
    public void q(int i10) {
        K.o(this.f21836a, i10);
    }

    @Override // p001a0.m0
    public int r() {
        return K.f(this.f21836a);
    }

    @Override // p001a0.m0
    public void s(int i10) {
        K.s(this.f21836a, i10);
    }

    @Override // p001a0.m0
    public void t(long j10) {
        K.m(this.f21836a, j10);
    }

    @Override // p001a0.m0
    public p0 u() {
        return null;
    }

    @Override // p001a0.m0
    public void v(p0 p0Var) {
        K.p(this.f21836a, p0Var);
    }

    @Override // p001a0.m0
    public int w() {
        return K.g(this.f21836a);
    }

    @Override // p001a0.m0
    public float x() {
        return K.h(this.f21836a);
    }

    @Override // p001a0.m0
    public Paint y() {
        return this.f21836a;
    }

    @Override // p001a0.m0
    public void z(Shader shader) {
        this.f21838c = shader;
        K.q(this.f21836a, shader);
    }

    public b() {
        this(K.j());
    }
}
