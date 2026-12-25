package p001a0;

import Z.k;
import android.graphics.Shader;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class v0 extends P {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private B0 f19784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f19785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f19786e;

    public v0() {
        super(null);
        this.f19785d = k.f19070b.a();
    }

    private final B0 c() {
        B0 b10 = this.f19784c;
        if (b10 != null) {
            return b10;
        }
        B0 b11 = new B0();
        this.f19784c = b11;
        return b11;
    }

    @Override // p001a0.P
    public final void a(long j10, m0 m0Var, float f10) {
        B0 b0C = this.f19784c;
        if (b0C == null || !k.f(this.f19785d, j10)) {
            if (k.k(j10)) {
                this.f19784c = null;
                this.f19785d = k.f19070b.a();
                b0C = null;
            } else {
                b0C = c();
                float[] fArr = this.f19786e;
                if (fArr != null) {
                    b0C.d(fArr);
                }
                b0C.c(b(j10));
                this.f19784c = b0C;
                this.f19785d = j10;
            }
        }
        long jB = m0Var.b();
        Z.a aVar = Z.f19739b;
        if (!Z.m(jB, aVar.a())) {
            m0Var.t(aVar.a());
        }
        if (!n.c(m0Var.A(), b0C != null ? b0C.a() : null)) {
            m0Var.z(b0C != null ? b0C.a() : null);
        }
        if (m0Var.a() == f10) {
            return;
        }
        m0Var.e(f10);
    }

    public abstract Shader b(long j10);
}
