package M3;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements D3.l {
    @Override // D3.l
    public final F3.v a(Context context, F3.v vVar, int i10, int i11) {
        if (!Z3.l.u(i10, i11)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i10 + " or height: " + i11 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        G3.d dVarG = com.bumptech.glide.c.d(context).g();
        Bitmap bitmap = (Bitmap) vVar.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(dVarG, bitmap, i10, i11);
        return bitmap.equals(bitmapC) ? vVar : f.d(bitmapC, dVarG);
    }

    protected abstract Bitmap c(G3.d dVar, Bitmap bitmap, int i10, int i11);
}
