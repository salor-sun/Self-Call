package R7;

import T7.g;
import T7.k;
import T7.n;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public class a extends Drawable implements n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f15461q;

    @Override // android.graphics.drawable.Drawable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a mutate() {
        this.f15461q = new b(this.f15461q);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f15461q;
        if (bVar.f15463b) {
            bVar.f15462a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f15461q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f15461q.f15462a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f15461q.f15462a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f15461q.f15462a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zE = R7.b.e(iArr);
        b bVar = this.f15461q;
        if (bVar.f15463b == zE) {
            return zOnStateChange;
        }
        bVar.f15463b = zE;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f15461q.f15462a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f15461q.f15462a.setColorFilter(colorFilter);
    }

    @Override // T7.n
    public void setShapeAppearanceModel(k kVar) {
        this.f15461q.f15462a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        this.f15461q.f15462a.setTint(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f15461q.f15462a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f15461q.f15462a.setTintMode(mode);
    }

    public a(k kVar) {
        this(new b(new g(kVar)));
    }

    static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f15462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f15463b;

        public b(g gVar) {
            this.f15462a = gVar;
            this.f15463b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a newDrawable() {
            return new a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(b bVar) {
            this.f15462a = (g) bVar.f15462a.getConstantState().newDrawable();
            this.f15463b = bVar.f15463b;
        }
    }

    private a(b bVar) {
        this.f15461q = bVar;
    }
}
