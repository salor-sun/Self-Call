package M3;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: renamed from: M3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1044e implements D3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G3.d f9566a = new G3.e();

    @Override // D3.j
    public /* bridge */ /* synthetic */ boolean a(Object obj, D3.h hVar) {
        return d(AbstractC1043d.a(obj), hVar);
    }

    @Override // D3.j
    public /* bridge */ /* synthetic */ F3.v b(Object obj, int i10, int i11, D3.h hVar) {
        return c(AbstractC1043d.a(obj), i10, i11, hVar);
    }

    public F3.v c(ImageDecoder.Source source, int i10, int i11, D3.h hVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new L3.f(i10, i11, hVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i10 + "x" + i11 + "]");
        }
        return new f(bitmapDecodeBitmap, this.f9566a);
    }

    public boolean d(ImageDecoder.Source source, D3.h hVar) {
        return true;
    }
}
