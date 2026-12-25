package J4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import p132j4.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends ImageView {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static boolean f7898w = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a.C0118a f7899q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f7900r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private b f7901s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f7902t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f7903u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object f7904v;

    public c(Context context) {
        super(context);
        this.f7899q = new a.C0118a();
        this.f7900r = 0.0f;
        this.f7902t = false;
        this.f7903u = false;
        this.f7904v = null;
        c(context);
    }

    private void c(Context context) {
        boolean zD;
        try {
            if (p301v5.b.d()) {
                p301v5.b.a("DraweeView#init");
            }
            if (this.f7902t) {
                if (zD) {
                    return;
                } else {
                    return;
                }
            }
            boolean z10 = true;
            this.f7902t = true;
            this.f7901s = b.c(null, context);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                if (zD) {
                    return;
                } else {
                    return;
                }
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!f7898w || context.getApplicationInfo().targetSdkVersion < 24) {
                z10 = false;
            }
            this.f7903u = z10;
        } finally {
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        }
    }

    private void d() {
        Drawable drawable;
        if (!this.f7903u || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z10) {
        f7898w = z10;
    }

    protected void a() {
        this.f7901s.i();
    }

    protected void b() {
        this.f7901s.j();
    }

    protected void e() {
        a();
    }

    protected void f() {
        b();
    }

    public float getAspectRatio() {
        return this.f7900r;
    }

    public I4.a getController() {
        return this.f7901s.e();
    }

    public Object getExtraData() {
        return this.f7904v;
    }

    public I4.b getHierarchy() {
        return this.f7901s.f();
    }

    public Drawable getTopLevelDrawable() {
        return this.f7901s.g();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        e();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        f();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        d();
        e();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        a.C0118a c0118a = this.f7899q;
        c0118a.f7890a = i10;
        c0118a.f7891b = i11;
        a.b(c0118a, this.f7900r, getLayoutParams(), getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
        a.C0118a c0118a2 = this.f7899q;
        super.onMeasure(c0118a2.f7890a, c0118a2.f7891b);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        d();
        f();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f7901s.k(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        d();
    }

    public void setAspectRatio(float f10) {
        if (f10 == this.f7900r) {
            return;
        }
        this.f7900r = f10;
        requestLayout();
    }

    public void setController(I4.a aVar) {
        this.f7901s.n(aVar);
        super.setImageDrawable(this.f7901s.g());
    }

    public void setExtraData(Object obj) {
        this.f7904v = obj;
    }

    public void setHierarchy(I4.b bVar) {
        this.f7901s.p(bVar);
        super.setImageDrawable(this.f7901s.g());
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        c(getContext());
        this.f7901s.m();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        c(getContext());
        this.f7901s.m();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i10) {
        c(getContext());
        this.f7901s.m();
        super.setImageResource(i10);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        c(getContext());
        this.f7901s.m();
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z10) {
        this.f7903u = z10;
    }

    @Override // android.view.View
    public String toString() {
        i.a aVarB = i.b(this);
        b bVar = this.f7901s;
        return aVarB.b("holder", bVar != null ? bVar.toString() : "<no holder set>").toString();
    }
}
