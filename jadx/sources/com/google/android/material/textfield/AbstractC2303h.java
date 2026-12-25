package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: renamed from: com.google.android.material.textfield.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC2303h extends T7.g {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    b f32876P;

    /* JADX INFO: renamed from: com.google.android.material.textfield.h$c */
    private static class c extends AbstractC2303h {
        c(b bVar) {
            super(bVar);
        }

        @Override // T7.g
        protected void r(Canvas canvas) {
            if (this.f32876P.f32877w.isEmpty()) {
                super.r(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.f32876P.f32877w);
            } else {
                canvas.clipRect(this.f32876P.f32877w, Region.Op.DIFFERENCE);
            }
            super.r(canvas);
            canvas.restore();
        }
    }

    static AbstractC2303h i0(T7.k kVar) {
        if (kVar == null) {
            kVar = new T7.k();
        }
        return j0(new b(kVar, new RectF()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AbstractC2303h j0(b bVar) {
        return new c(bVar);
    }

    boolean k0() {
        return !this.f32876P.f32877w.isEmpty();
    }

    void l0() {
        m0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void m0(float f10, float f11, float f12, float f13) {
        if (f10 == this.f32876P.f32877w.left && f11 == this.f32876P.f32877w.top && f12 == this.f32876P.f32877w.right && f13 == this.f32876P.f32877w.bottom) {
            return;
        }
        this.f32876P.f32877w.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    @Override // T7.g, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f32876P = new b(this.f32876P);
        return this;
    }

    void n0(RectF rectF) {
        m0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.h$b */
    private static final class b extends T7.g.c {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final RectF f32877w;

        @Override // T7.g.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AbstractC2303h abstractC2303hJ0 = AbstractC2303h.j0(this);
            abstractC2303hJ0.invalidateSelf();
            return abstractC2303hJ0;
        }

        private b(T7.k kVar, RectF rectF) {
            super(kVar, null);
            this.f32877w = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.f32877w = bVar.f32877w;
        }
    }

    private AbstractC2303h(b bVar) {
        super(bVar);
        this.f32876P = bVar;
    }
}
