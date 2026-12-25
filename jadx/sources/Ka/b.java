package Ka;

import D3.f;
import G3.d;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.RSRuntimeException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class b extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8288c;

    public b(int i10, int i11) {
        this.f8287b = i10;
        this.f8288c = i11;
    }

    @Override // D3.f
    public void b(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.BlurTransformation.1" + this.f8287b + this.f8288c).getBytes(f.f3440a));
    }

    @Override // Ka.a
    protected Bitmap d(Context context, d dVar, Bitmap bitmap, int i10, int i11) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i12 = this.f8288c;
        Bitmap bitmapD = dVar.d(width / i12, height / i12, Bitmap.Config.ARGB_8888);
        c(bitmap, bitmapD);
        Canvas canvas = new Canvas(bitmapD);
        int i13 = this.f8288c;
        canvas.scale(1.0f / i13, 1.0f / i13);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        try {
            return La.b.a(context, bitmapD, this.f8287b);
        } catch (RSRuntimeException unused) {
            return La.a.a(bitmapD, this.f8287b, true);
        }
    }

    @Override // D3.f
    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return bVar.f8287b == this.f8287b && bVar.f8288c == this.f8288c;
    }

    @Override // D3.f
    public int hashCode() {
        return 737513610 + (this.f8287b * 1000) + (this.f8288c * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.f8287b + ", sampling=" + this.f8288c + ")";
    }
}
