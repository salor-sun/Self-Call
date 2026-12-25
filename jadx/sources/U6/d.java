package U6;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.github.penfeizhou.animation.decode.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final PorterDuffXfermode f17383f = new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final PorterDuffXfermode f17384g = new PorterDuffXfermode(PorterDuff.Mode.SRC);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f17385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f17386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f17387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f17388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f17389e;

    public d(V6.a aVar, c cVar) {
        super(aVar);
        this.frameWidth = cVar.f17376f;
        this.frameHeight = cVar.f17377g;
        this.frameX = cVar.f17374d;
        this.frameY = cVar.f17375e;
        int i10 = cVar.f17378h;
        this.frameDuration = i10;
        if (i10 == 0) {
            this.frameDuration = 100;
        }
        this.f17387c = cVar.d();
        this.f17388d = cVar.e();
        this.f17385a = cVar.f17392c + 24;
        int i11 = cVar.f17391b;
        this.f17386b = (i11 - 16) + (i11 & 1);
        this.f17389e = cVar.f17380j != null;
    }

    private int b(V6.b bVar) {
        int i10 = 30 + this.f17386b;
        bVar.d(i10);
        bVar.h("RIFF");
        bVar.j(i10);
        bVar.h("WEBP");
        bVar.j(k.f17397g);
        bVar.j(10);
        bVar.b((byte) (this.f17389e ? 16 : 0));
        bVar.i(0);
        bVar.g(this.frameWidth);
        bVar.g(this.frameHeight);
        try {
            ((V6.a) this.reader).reset();
            ((V6.a) this.reader).skip(this.f17385a);
            ((V6.a) this.reader).read(bVar.f(), bVar.a(), this.f17386b);
            return i10;
        } catch (IOException e10) {
            e10.printStackTrace();
            return i10;
        }
    }

    @Override // com.github.penfeizhou.animation.decode.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap draw(Canvas canvas, Paint paint, int i10, Bitmap bitmap, V6.b bVar) {
        Bitmap bitmapDecodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i10;
        options.inMutable = true;
        options.inBitmap = bitmap;
        int iB = b(bVar);
        byte[] bArrF = bVar.f();
        try {
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrF, 0, iB, options);
        } catch (IllegalArgumentException unused) {
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inJustDecodeBounds = false;
            options2.inSampleSize = i10;
            options2.inMutable = true;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrF, 0, iB, options2);
        }
        if (bitmapDecodeByteArray == null) {
            return bitmap;
        }
        if (this.f17387c) {
            paint.setXfermode(f17384g);
        } else {
            paint.setXfermode(f17383f);
        }
        Rect rect = this.srcRect;
        rect.left = 0;
        rect.top = 0;
        rect.right = bitmapDecodeByteArray.getWidth();
        this.srcRect.bottom = bitmapDecodeByteArray.getHeight();
        Rect rect2 = this.dstRect;
        int i11 = this.frameX;
        float f10 = i10;
        rect2.left = (int) ((i11 * 2.0f) / f10);
        rect2.top = (int) ((this.frameY * 2.0f) / f10);
        rect2.right = (int) (((i11 * 2.0f) / f10) + bitmapDecodeByteArray.getWidth());
        this.dstRect.bottom = (int) (((this.frameY * 2.0f) / f10) + bitmapDecodeByteArray.getHeight());
        canvas.drawBitmap(bitmapDecodeByteArray, this.srcRect, this.dstRect, paint);
        return bitmapDecodeByteArray;
    }
}
