package O3;

import F3.r;
import F3.v;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements v, r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final Drawable f12257q;

    public j(Drawable drawable) {
        this.f12257q = (Drawable) Z3.k.d(drawable);
    }

    @Override // F3.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.f12257q.getConstantState();
        return constantState == null ? this.f12257q : constantState.newDrawable();
    }

    @Override // F3.r
    public void initialize() {
        Drawable drawable = this.f12257q;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof Q3.c) {
            ((Q3.c) drawable).e().prepareToDraw();
        }
    }
}
