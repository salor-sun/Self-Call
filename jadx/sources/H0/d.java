package H0;

import F0.j;
import G.InterfaceC0877z0;
import G.Q1;
import G.W1;
import G.c2;
import Z.k;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p001a0.v0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final v0 f6524q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f6525r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final InterfaceC0877z0 f6526s = W1.d(k.c(k.f19070b.a()), null, 2, null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c2 f6527t = Q1.b(new p012ab.a() { // from class: H0.c
        @Override // p012ab.a
        public final Object invoke() {
            return d.d(this.f6523q);
        }
    });

    public d(v0 v0Var, float f10) {
        this.f6524q = v0Var;
        this.f6525r = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shader d(d dVar) {
        if (dVar.b() == 9205357640488583168L || k.k(dVar.b())) {
            return null;
        }
        return dVar.f6524q.b(dVar.b());
    }

    public final long b() {
        return ((k) this.f6526s.getValue()).m();
    }

    public final void c(long j10) {
        this.f6526s.setValue(k.c(j10));
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        j.a(textPaint, this.f6525r);
        textPaint.setShader((Shader) this.f6527t.getValue());
    }
}
