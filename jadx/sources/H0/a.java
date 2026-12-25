package H0;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p026bb.n;
import p029c0.g;
import p029c0.j;
import p029c0.k;

/* JADX INFO: loaded from: classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final g f6522q;

    public a(g gVar) {
        this.f6522q = gVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            g gVar = this.f6522q;
            if (n.c(gVar, j.f27566a)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(gVar instanceof k)) {
                throw new Ma.n();
            }
            textPaint.setStyle(Paint.Style.STROKE);
            textPaint.setStrokeWidth(((k) this.f6522q).e());
            textPaint.setStrokeMiter(((k) this.f6522q).c());
            textPaint.setStrokeJoin(b.b(((k) this.f6522q).b()));
            textPaint.setStrokeCap(b.a(((k) this.f6522q).a()));
            ((k) this.f6522q).d();
            textPaint.setPathEffect(null);
        }
    }
}
