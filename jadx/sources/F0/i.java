package F0;

import G.Q1;
import G.c2;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import p001a0.AbstractC1629b0;
import p001a0.K;
import p001a0.P;
import p001a0.Z;
import p001a0.m0;
import p001a0.n0;
import p001a0.v0;
import p001a0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m0 f4964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private I0.j f4965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private w0 f4967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Z f4968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private P f4969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c2 f4970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Z.k f4971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p029c0.g f4972i;

    public i(int i10, float f10) {
        super(i10);
        ((TextPaint) this).density = f10;
        this.f4965b = I0.j.f7318b.b();
        this.f4966c = p029c0.f.f27561h.a();
        this.f4967d = w0.f19787d.a();
    }

    private final void b() {
        this.f4970g = null;
        this.f4969f = null;
        this.f4971h = null;
        setShader(null);
    }

    private final m0 d() {
        m0 m0Var = this.f4964a;
        if (m0Var != null) {
            return m0Var;
        }
        m0 m0VarB = K.b(this);
        this.f4964a = m0VarB;
        return m0VarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shader g(P p10, long j10) {
        return ((v0) p10).b(j10);
    }

    public final int c() {
        return this.f4966c;
    }

    public final void e(int i10) {
        if (androidx.compose.ui.graphics.c.E(i10, this.f4966c)) {
            return;
        }
        d().d(i10);
        this.f4966c = i10;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX WARN: Code duplicated, block: B:18:0x002f  */
    public final void f(final P p10, final long j10, float f10) {
        if (p10 == null) {
            b();
            return;
        }
        if (!(p10 instanceof v0)) {
            throw new Ma.n();
        }
        if (p026bb.n.c(this.f4969f, p10)) {
            Z.k kVar = this.f4971h;
            if (!(kVar == null ? false : Z.k.f(kVar.m(), j10))) {
                if (j10 != 9205357640488583168L) {
                    this.f4969f = p10;
                    this.f4971h = Z.k.c(j10);
                    this.f4970g = Q1.b(new p012ab.a() { // from class: F0.h
                        @Override // p012ab.a
                        public final Object invoke() {
                            return i.g(p10, j10);
                        }
                    });
                }
            }
        } else {
            if (j10 != 9205357640488583168L) {
                this.f4969f = p10;
                this.f4971h = Z.k.c(j10);
                this.f4970g = Q1.b(new p012ab.a() { // from class: F0.h
                    @Override // p012ab.a
                    public final Object invoke() {
                        return i.g(p10, j10);
                    }
                });
            }
        }
        m0 m0VarD = d();
        c2 c2Var = this.f4970g;
        m0VarD.z(c2Var != null ? (Shader) c2Var.getValue() : null);
        this.f4968e = null;
        j.a(this, f10);
    }

    public final void h(long j10) {
        Z z10 = this.f4968e;
        if (z10 == null ? false : Z.m(z10.u(), j10)) {
            return;
        }
        if (j10 != 16) {
            this.f4968e = Z.g(j10);
            setColor(AbstractC1629b0.g(j10));
            b();
        }
    }

    public final void i(p029c0.g gVar) {
        if (gVar == null || p026bb.n.c(this.f4972i, gVar)) {
            return;
        }
        this.f4972i = gVar;
        if (p026bb.n.c(gVar, p029c0.j.f27566a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(gVar instanceof p029c0.k)) {
            throw new Ma.n();
        }
        d().D(n0.f19767a.b());
        p029c0.k kVar = (p029c0.k) gVar;
        d().E(kVar.e());
        d().B(kVar.c());
        d().s(kVar.b());
        d().p(kVar.a());
        m0 m0VarD = d();
        kVar.d();
        m0VarD.v(null);
    }

    public final void j(w0 w0Var) {
        if (w0Var == null || p026bb.n.c(this.f4967d, w0Var)) {
            return;
        }
        this.f4967d = w0Var;
        if (p026bb.n.c(w0Var, w0.f19787d.a())) {
            clearShadowLayer();
        } else {
            setShadowLayer(G0.e.b(this.f4967d.b()), Float.intBitsToFloat((int) (this.f4967d.d() >> 32)), Float.intBitsToFloat((int) (this.f4967d.d() & 4294967295L)), AbstractC1629b0.g(this.f4967d.c()));
        }
    }

    public final void k(I0.j jVar) {
        if (jVar == null || p026bb.n.c(this.f4965b, jVar)) {
            return;
        }
        this.f4965b = jVar;
        I0.j.a aVar = I0.j.f7318b;
        setUnderlineText(jVar.d(aVar.c()));
        setStrikeThruText(this.f4965b.d(aVar.a()));
    }
}
