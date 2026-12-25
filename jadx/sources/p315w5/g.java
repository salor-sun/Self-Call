package p315w5;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.os.Build;
import java.io.OutputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p006a5.b;
import p006a5.c;
import p026bb.n;
import p119i5.h;
import p203o5.k;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f44948d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f44949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f44951c = "SimpleImageTranscoder";

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bitmap.CompressFormat b(c cVar) {
            if (cVar == null) {
                return Bitmap.CompressFormat.JPEG;
            }
            if (cVar == b.f19923b) {
                return Bitmap.CompressFormat.JPEG;
            }
            if (cVar == b.f19924c) {
                return Bitmap.CompressFormat.PNG;
            }
            return b.a(cVar) ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG;
        }

        private a() {
        }
    }

    public g(boolean z10, int i10) {
        this.f44949a = z10;
        this.f44950b = i10;
    }

    private final int e(k kVar, h hVar, p119i5.g gVar) {
        if (this.f44949a) {
            return p315w5.a.b(hVar, gVar, kVar, this.f44950b);
        }
        return 1;
    }

    @Override // p315w5.c
    public String a() {
        return this.f44951c;
    }

    @Override // p315w5.c
    public boolean b(k kVar, h hVar, p119i5.g gVar) {
        n.g(kVar, "encodedImage");
        if (hVar == null) {
            hVar = h.f37671c.a();
        }
        return this.f44949a && p315w5.a.b(hVar, gVar, kVar, this.f44950b) > 1;
    }

    @Override // p315w5.c
    public boolean c(c cVar) {
        n.g(cVar, "imageFormat");
        return cVar == b.f19933l || cVar == b.f19923b;
    }

    @Override // p315w5.c
    public b d(k kVar, OutputStream outputStream, h hVar, p119i5.g gVar, c cVar, Integer num, ColorSpace colorSpace) throws Throwable {
        Bitmap bitmapCreateBitmap;
        n.g(kVar, "encodedImage");
        n.g(outputStream, "outputStream");
        Integer num2 = num == null ? 85 : num;
        h hVarA = hVar == null ? h.f37671c.a() : hVar;
        int iE = e(kVar, hVarA, gVar);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = iE;
        if (colorSpace != null && Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = colorSpace;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(kVar.B(), null, options);
            if (bitmapDecodeStream == null) {
                p146k4.a.m("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                return new b(2);
            }
            Matrix matrixG = e.g(kVar, hVarA);
            if (matrixG != null) {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrixG, false);
                } catch (OutOfMemoryError e10) {
                    e = e10;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    p146k4.a.n("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    b bVar = new b(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return bVar;
                } catch (Throwable th) {
                    th = th;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    throw th;
                }
            } else {
                bitmapCreateBitmap = bitmapDecodeStream;
            }
            try {
                try {
                    bitmapCreateBitmap.compress(f44948d.b(cVar), num2.intValue(), outputStream);
                    b bVar2 = new b(iE > 1 ? 0 : 1);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return bVar2;
                } catch (OutOfMemoryError e11) {
                    e = e11;
                    p146k4.a.n("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    b bVar3 = new b(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return bVar3;
                }
            } catch (Throwable th2) {
                th = th2;
                bitmapCreateBitmap.recycle();
                bitmapDecodeStream.recycle();
                throw th;
            }
        } catch (OutOfMemoryError e12) {
            p146k4.a.n("SimpleImageTranscoder", "Out-Of-Memory during transcode", e12);
            return new b(2);
        }
    }
}
