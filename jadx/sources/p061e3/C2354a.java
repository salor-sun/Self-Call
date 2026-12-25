package p061e3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import p026bb.n;
import p313w3.AbstractC3091b;

/* JADX INFO: renamed from: e3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2354a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f34415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f34416b;

    public C2354a(Bitmap bitmap, boolean z10) {
        this.f34415a = bitmap;
        this.f34416b = z10;
    }

    @Override // p061e3.n
    public long a() {
        return AbstractC3091b.a(this.f34415a);
    }

    @Override // p061e3.n
    public boolean b() {
        return this.f34416b;
    }

    @Override // p061e3.n
    public void c(Canvas canvas) {
        canvas.drawBitmap(this.f34415a, 0.0f, 0.0f, (Paint) null);
    }

    public final Bitmap d() {
        return this.f34415a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2354a)) {
            return false;
        }
        C2354a c2354a = (C2354a) obj;
        return n.c(this.f34415a, c2354a.f34415a) && this.f34416b == c2354a.f34416b;
    }

    @Override // p061e3.n
    public int getHeight() {
        return this.f34415a.getHeight();
    }

    @Override // p061e3.n
    public int getWidth() {
        return this.f34415a.getWidth();
    }

    public int hashCode() {
        return (this.f34415a.hashCode() * 31) + Boolean.hashCode(this.f34416b);
    }

    public String toString() {
        return "BitmapImage(bitmap=" + this.f34415a + ", shareable=" + this.f34416b + ')';
    }
}
