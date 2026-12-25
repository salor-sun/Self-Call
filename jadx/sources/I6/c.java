package I6;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.github.penfeizhou.animation.decode.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f7569f = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f7570g = {0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadLocal f7571h = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f7572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f7573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte[] f7574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    List f7575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List f7576e;

    public c(J6.a aVar, f fVar) {
        super(aVar);
        this.f7575d = new ArrayList();
        this.f7576e = new ArrayList();
        this.f7572a = fVar.f7590m;
        this.f7573b = fVar.f7589l;
        int i10 = fVar.f7587j * 1000;
        short s10 = fVar.f7588k;
        int i11 = i10 / (s10 == 0 ? (short) 100 : s10);
        this.frameDuration = i11;
        if (i11 < 10) {
            this.frameDuration = 100;
        }
        this.frameWidth = fVar.f7583f;
        this.frameHeight = fVar.f7584g;
        this.frameX = fVar.f7585h;
        this.frameY = fVar.f7586i;
    }

    private int b(J6.b bVar) {
        int i10;
        Iterator it = this.f7576e.iterator();
        int i11 = 33;
        while (it.hasNext()) {
            i11 += ((e) it.next()).f7577a + 12;
        }
        for (e eVar : this.f7575d) {
            if (eVar instanceof h) {
                i10 = eVar.f7577a + 12;
            } else if (eVar instanceof g) {
                i10 = eVar.f7577a + 8;
            }
            i11 += i10;
        }
        int length = i11 + f7570g.length;
        bVar.d(length);
        bVar.c(f7569f);
        bVar.h(13);
        int iA = bVar.a();
        bVar.g(j.f7595h);
        bVar.h(this.frameWidth);
        bVar.h(this.frameHeight);
        bVar.c(this.f7574c);
        CRC32 crc32C = c();
        crc32C.reset();
        crc32C.update(bVar.f(), iA, 17);
        bVar.h((int) crc32C.getValue());
        for (e eVar2 : this.f7576e) {
            if (!(eVar2 instanceof i)) {
                ((J6.a) this.reader).reset();
                ((J6.a) this.reader).skip(eVar2.f7580d);
                ((J6.a) this.reader).read(bVar.f(), bVar.a(), eVar2.f7577a + 12);
                bVar.e(eVar2.f7577a + 12);
            }
        }
        for (e eVar3 : this.f7575d) {
            if (eVar3 instanceof h) {
                ((J6.a) this.reader).reset();
                ((J6.a) this.reader).skip(eVar3.f7580d);
                ((J6.a) this.reader).read(bVar.f(), bVar.a(), eVar3.f7577a + 12);
                bVar.e(eVar3.f7577a + 12);
            } else if (eVar3 instanceof g) {
                bVar.h(eVar3.f7577a - 4);
                int iA2 = bVar.a();
                bVar.g(h.f7593e);
                ((J6.a) this.reader).reset();
                ((J6.a) this.reader).skip(eVar3.f7580d + 12);
                ((J6.a) this.reader).read(bVar.f(), bVar.a(), eVar3.f7577a - 4);
                bVar.e(eVar3.f7577a - 4);
                crc32C.reset();
                crc32C.update(bVar.f(), iA2, eVar3.f7577a);
                bVar.h((int) crc32C.getValue());
            }
        }
        bVar.c(f7570g);
        return length;
    }

    private CRC32 c() {
        ThreadLocal threadLocal = f7571h;
        CRC32 crc32 = (CRC32) threadLocal.get();
        if (crc32 != null) {
            return crc32;
        }
        CRC32 crc33 = new CRC32();
        threadLocal.set(crc33);
        return crc33;
    }

    @Override // com.github.penfeizhou.animation.decode.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap draw(Canvas canvas, Paint paint, int i10, Bitmap bitmap, J6.b bVar) {
        Bitmap bitmapDecodeByteArray;
        try {
            int iB = b(bVar);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inSampleSize = i10;
            options.inMutable = true;
            options.inBitmap = bitmap;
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
            Rect rect = this.srcRect;
            rect.left = 0;
            rect.top = 0;
            rect.right = bitmapDecodeByteArray.getWidth();
            this.srcRect.bottom = bitmapDecodeByteArray.getHeight();
            Rect rect2 = this.dstRect;
            int i11 = this.frameX;
            float f10 = i10;
            rect2.left = (int) (i11 / f10);
            rect2.top = (int) (this.frameY / f10);
            rect2.right = (int) ((i11 / f10) + bitmapDecodeByteArray.getWidth());
            this.dstRect.bottom = (int) ((this.frameY / f10) + bitmapDecodeByteArray.getHeight());
            canvas.drawBitmap(bitmapDecodeByteArray, this.srcRect, this.dstRect, paint);
            return bitmapDecodeByteArray;
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
