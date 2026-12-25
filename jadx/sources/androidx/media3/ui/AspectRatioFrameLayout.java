package androidx.media3.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f25319q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f25320r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f25321s;

    public interface b {
    }

    private final class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f25322q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private float f25323r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f25324s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f25325t;

        private c() {
        }

        public void a(float f10, float f11, boolean z10) {
            this.f25322q = f10;
            this.f25323r = f11;
            this.f25324s = z10;
            if (this.f25325t) {
                return;
            }
            this.f25325t = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f25325t = false;
            AspectRatioFrameLayout.a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25321s = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, T2.e.f16685a, 0, 0);
            try {
                this.f25321s = typedArrayObtainStyledAttributes.getInt(T2.e.f16686b, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f25319q = new c();
    }

    static /* synthetic */ b a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f25321s;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        float f10;
        float f11;
        super.onMeasure(i10, i11);
        if (this.f25320r <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f12 = measuredWidth;
        float f13 = measuredHeight;
        float f14 = f12 / f13;
        float f15 = (this.f25320r / f14) - 1.0f;
        if (Math.abs(f15) <= 0.01f) {
            this.f25319q.a(this.f25320r, f14, false);
            return;
        }
        int i12 = this.f25321s;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    f10 = this.f25320r;
                } else if (i12 == 4) {
                    if (f15 > 0.0f) {
                        f10 = this.f25320r;
                    } else {
                        f11 = this.f25320r;
                    }
                }
                measuredWidth = (int) (f13 * f10);
            } else {
                f11 = this.f25320r;
            }
            measuredHeight = (int) (f12 / f11);
        } else if (f15 > 0.0f) {
            f11 = this.f25320r;
            measuredHeight = (int) (f12 / f11);
        } else {
            f10 = this.f25320r;
            measuredWidth = (int) (f13 * f10);
        }
        this.f25319q.a(this.f25320r, f14, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f10) {
        if (this.f25320r != f10) {
            this.f25320r = f10;
            requestLayout();
        }
    }

    public void setAspectRatioListener(b bVar) {
    }

    public void setResizeMode(int i10) {
        if (this.f25321s != i10) {
            this.f25321s = i10;
            requestLayout();
        }
    }
}
