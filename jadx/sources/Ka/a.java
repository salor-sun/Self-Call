package Ka;

import D3.l;
import F3.v;
import G3.d;
import M3.f;
import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements l {
    @Override // D3.l
    public final v a(Context context, v vVar, int i10, int i11) {
        if (!Z3.l.u(i10, i11)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i10 + " or height: " + i11 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        d dVarG = c.d(context).g();
        Bitmap bitmap = (Bitmap) vVar.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        int i12 = i10;
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapD = d(context.getApplicationContext(), dVarG, bitmap, i12, i11);
        return bitmap.equals(bitmapD) ? vVar : f.d(bitmapD, dVarG);
    }

    void c(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setDensity(bitmap.getDensity());
    }

    protected abstract Bitmap d(Context context, d dVar, Bitmap bitmap, int i10, int i11);
}
