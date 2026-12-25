package O3;

import F3.v;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
final class k extends j {
    private k(Drawable drawable) {
        super(drawable);
    }

    static v d(Drawable drawable) {
        if (drawable != null) {
            return new k(drawable);
        }
        return null;
    }

    @Override // F3.v
    public int a() {
        return Math.max(1, this.f12257q.getIntrinsicWidth() * this.f12257q.getIntrinsicHeight() * 4);
    }

    @Override // F3.v
    public Class b() {
        return this.f12257q.getClass();
    }

    @Override // F3.v
    public void recycle() {
    }
}
