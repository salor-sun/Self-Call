package p246r6;

import G5.b;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends Animation implements k {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final a f42455z = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final WeakReference f42456q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f42457r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f42458s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f42459t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f42460u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f42461v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f42462w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f42463x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f42464y;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        b.a("PositionAndSizeAnimation", G5.a.ERROR);
    }

    public n(View view, int i10, int i11, int i12, int i13) {
        p026bb.n.g(view, "view");
        this.f42456q = new WeakReference(view);
        d(i10, i11, i12, i13);
    }

    private final void d(int i10, int i11, int i12, int i13) {
        View view = (View) this.f42456q.get();
        if (view != null) {
            this.f42457r = view.getX() - view.getTranslationX();
            this.f42458s = view.getY() - view.getTranslationY();
            this.f42461v = view.getWidth();
            int height = view.getHeight();
            this.f42462w = height;
            this.f42459t = i10 - this.f42457r;
            this.f42460u = i11 - this.f42458s;
            this.f42463x = i12 - this.f42461v;
            this.f42464y = i13 - height;
        }
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f10, Transformation transformation) {
        p026bb.n.g(transformation, "t");
        View view = (View) this.f42456q.get();
        if (view != null) {
            float f11 = this.f42457r + (this.f42459t * f10);
            float f12 = this.f42458s + (this.f42460u * f10);
            view.layout(Math.round(f11), Math.round(f12), Math.round(f11 + this.f42461v + (this.f42463x * f10)), Math.round(f12 + this.f42462w + (this.f42464y * f10)));
        }
    }

    @Override // p246r6.k
    public void c(int i10, int i11, int i12, int i13) {
        d(i10, i11, i12, i13);
    }

    @Override // p246r6.k
    public boolean isValid() {
        return this.f42456q.get() != null;
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
