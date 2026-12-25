package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.AbstractC1735a0;

/* JADX INFO: loaded from: classes.dex */
class a extends ImageView {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Animation.AnimationListener f25967q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f25968r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f25969s;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.a$a, reason: collision with other inner class name */
    private static class C0347a extends OvalShape {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Paint f25970q = new Paint();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f25971r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private a f25972s;

        C0347a(a aVar, int i10) {
            this.f25972s = aVar;
            this.f25971r = i10;
            c((int) rect().width());
        }

        private void c(int i10) {
            float f10 = i10 / 2;
            this.f25970q.setShader(new RadialGradient(f10, f10, this.f25971r, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width = this.f25972s.getWidth() / 2;
            float f10 = width;
            float height = this.f25972s.getHeight() / 2;
            canvas.drawCircle(f10, height, f10, this.f25970q);
            canvas.drawCircle(f10, height, width - this.f25971r, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f10, float f11) {
            super.onResize(f10, f11);
            c((int) f10);
        }
    }

    a(Context context) {
        ShapeDrawable shapeDrawable;
        super(context);
        float f10 = getContext().getResources().getDisplayMetrics().density;
        int i10 = (int) (1.75f * f10);
        int i11 = (int) (0.0f * f10);
        this.f25968r = (int) (3.5f * f10);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(p004a3.a.f19895f);
        this.f25969s = typedArrayObtainStyledAttributes.getColor(p004a3.a.f19896g, -328966);
        typedArrayObtainStyledAttributes.recycle();
        if (a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            AbstractC1735a0.u0(this, f10 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new C0347a(this, this.f25968r));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f25968r, i11, i10, 503316480);
            int i12 = this.f25968r;
            setPadding(i12, i12, i12, i12);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(this.f25969s);
        AbstractC1735a0.q0(this, shapeDrawable);
    }

    private boolean a() {
        return true;
    }

    public void b(Animation.AnimationListener animationListener) {
        this.f25967q = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f25967q;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f25967q;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.f25968r * 2), getMeasuredHeight() + (this.f25968r * 2));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i10);
            this.f25969s = i10;
        }
    }
}
