package p061e3;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import p026bb.n;
import p111hb.g;
import p313w3.F;

/* JADX INFO: loaded from: classes.dex */
public final class i implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f34436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f34437b;

    public i(Drawable drawable, boolean z10) {
        this.f34436a = drawable;
        this.f34437b = z10;
    }

    @Override // p061e3.n
    public long a() {
        return g.f(((long) F.f(this.f34436a)) * 4 * ((long) F.b(this.f34436a)), 0L);
    }

    @Override // p061e3.n
    public boolean b() {
        return this.f34437b;
    }

    @Override // p061e3.n
    public void c(Canvas canvas) {
        this.f34436a.draw(canvas);
    }

    public final Drawable d() {
        return this.f34436a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return n.c(this.f34436a, iVar.f34436a) && this.f34437b == iVar.f34437b;
    }

    @Override // p061e3.n
    public int getHeight() {
        return F.b(this.f34436a);
    }

    @Override // p061e3.n
    public int getWidth() {
        return F.f(this.f34436a);
    }

    public int hashCode() {
        return (this.f34436a.hashCode() * 31) + Boolean.hashCode(this.f34437b);
    }

    public String toString() {
        return "DrawableImage(drawable=" + this.f34436a + ", shareable=" + this.f34437b + ')';
    }
}
