package p305v9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.appcompat.widget.r;
import com.bumptech.glide.l;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.enums.ContentFit;
import expo.modules.image.records.ContentPosition;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends r {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private r f44725t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f44726u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f44727v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ContentFit f44728w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ContentFit f44729x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ContentPosition f44730y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        super(context);
        n.g(context, "context");
        setClipToOutline(true);
        setScaleType(ImageView.ScaleType.MATRIX);
        this.f44728w = ContentFit.Cover;
        this.f44729x = ContentFit.ScaleDown;
        this.f44730y = ContentPosition.INSTANCE.a();
    }

    private final void d(Drawable drawable, ContentFit contentFit, ContentPosition contentPosition, Integer num, Integer num2) {
        RectF rectF = new RectF(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        RectF rectF2 = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        Matrix matrix$expo_image_release = contentFit.toMatrix$expo_image_release(rectF, rectF2, num != null ? num.intValue() : -1, num2 != null ? num2.intValue() : -1);
        matrix$expo_image_release.mapRect(rectF);
        contentPosition.apply$expo_image_release(matrix$expo_image_release, rectF, rectF2);
        setImageMatrix(matrix$expo_image_release);
    }

    static /* synthetic */ void e(h hVar, Drawable drawable, ContentFit contentFit, ContentPosition contentPosition, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            contentPosition = ContentPosition.INSTANCE.a();
        }
        ContentPosition contentPosition2 = contentPosition;
        if ((i10 & 8) != 0) {
            r rVar = hVar.f44725t;
            num = rVar != null ? Integer.valueOf(rVar.s()) : null;
        }
        Integer num3 = num;
        if ((i10 & 16) != 0) {
            r rVar2 = hVar.f44725t;
            num2 = rVar2 != null ? Integer.valueOf(rVar2.r()) : null;
        }
        hVar.d(drawable, contentFit, contentPosition2, num3, num2);
    }

    public final void c() {
        if (getDrawable() == null) {
            return;
        }
        if (!this.f44726u) {
            Drawable drawable = getDrawable();
            n.f(drawable, "getDrawable(...)");
            e(this, drawable, this.f44728w, this.f44730y, null, null, 24, null);
            return;
        }
        Drawable drawable2 = getDrawable();
        n.f(drawable2, "getDrawable(...)");
        ContentFit contentFit = this.f44729x;
        r rVar = this.f44725t;
        Integer numValueOf = rVar != null ? Integer.valueOf(rVar.p()) : null;
        r rVar2 = this.f44725t;
        e(this, drawable2, contentFit, null, rVar2 != null ? Integer.valueOf(rVar2.q()) : null, numValueOf, 4, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Bitmap bitmap;
        l requestManager;
        n.g(canvas, "canvas");
        Drawable drawable = getDrawable();
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null && bitmap.isRecycled()) {
            Log.e("ExpoImage", "Trying to use a recycled bitmap");
            r rVarG = g();
            if (rVarG != null) {
                ViewParent parent = getParent();
                ExpoImageViewWrapper expoImageViewWrapper = parent instanceof ExpoImageViewWrapper ? (ExpoImageViewWrapper) parent : null;
                if (expoImageViewWrapper != null && (requestManager = expoImageViewWrapper.getRequestManager()) != null) {
                    rVarG.i(requestManager);
                }
            }
        }
        super.draw(canvas);
    }

    public final boolean f() {
        return this.f44726u;
    }

    public final r g() {
        setImageDrawable(null);
        r rVar = this.f44725t;
        if (rVar != null) {
            rVar.C(false);
        } else {
            rVar = null;
        }
        this.f44725t = null;
        setVisibility(8);
        this.f44726u = false;
        return rVar;
    }

    public final ContentFit getContentFit$expo_image_release() {
        return this.f44728w;
    }

    public final ContentPosition getContentPosition$expo_image_release() {
        return this.f44730y;
    }

    public final r getCurrentTarget() {
        return this.f44725t;
    }

    public final ContentFit getPlaceholderContentFit$expo_image_release() {
        return this.f44729x;
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        c();
    }

    public final void setContentFit$expo_image_release(ContentFit contentFit) {
        n.g(contentFit, "value");
        this.f44728w = contentFit;
        this.f44727v = true;
    }

    public final void setContentPosition$expo_image_release(ContentPosition contentPosition) {
        n.g(contentPosition, "value");
        this.f44730y = contentPosition;
        this.f44727v = true;
    }

    public final void setCurrentTarget(r rVar) {
        this.f44725t = rVar;
    }

    public final void setPlaceholder(boolean z10) {
        this.f44726u = z10;
    }

    public final void setPlaceholderContentFit$expo_image_release(ContentFit contentFit) {
        n.g(contentFit, "value");
        this.f44729x = contentFit;
        this.f44727v = true;
    }

    public final void setTintColor$expo_image_release(Integer num) {
        if (num != null) {
            setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
        } else {
            clearColorFilter();
        }
    }
}
