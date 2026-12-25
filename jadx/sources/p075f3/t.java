package p075f3;

import Wc.InterfaceC1575j;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.exifinterface.media.a;
import p313w3.AbstractC3091b;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f35474a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Paint f35475b = new Paint(3);

    private t() {
    }

    public final C2407n a(String str, InterfaceC1575j interfaceC1575j, InterfaceC2411s interfaceC2411s) {
        if (!interfaceC2411s.b(str, interfaceC1575j)) {
            return C2407n.f35464d;
        }
        a aVar = new a(new C2408o(interfaceC1575j.peek().q()));
        return new C2407n(aVar.w(), aVar.o());
    }

    public final Bitmap b(Bitmap bitmap, C2407n c2407n) {
        if (!c2407n.b() && !u.a(c2407n)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width = bitmap.getWidth() / 2.0f;
        float height = bitmap.getHeight() / 2.0f;
        if (c2407n.b()) {
            matrix.postScale(-1.0f, 1.0f, width, height);
        }
        if (u.a(c2407n)) {
            matrix.postRotate(c2407n.a(), width, height);
        }
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        float f10 = rectF.left;
        if (f10 != 0.0f || rectF.top != 0.0f) {
            matrix.postTranslate(-f10, -rectF.top);
        }
        Bitmap bitmapCreateBitmap = u.b(c2407n) ? Bitmap.createBitmap(bitmap.getHeight(), bitmap.getWidth(), AbstractC3091b.c(bitmap)) : Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), AbstractC3091b.c(bitmap));
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, f35475b);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }
}
