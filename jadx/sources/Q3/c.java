package Q3;

import D3.l;
import Z3.k;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable implements g.b, Animatable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private List f13635A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a f13636q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f13637r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f13638s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f13639t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f13640u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f13641v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f13642w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f13643x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Paint f13644y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Rect f13645z;

    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f13646a;

        a(g gVar) {
            this.f13646a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    public c(Context context, A3.a aVar, l lVar, int i10, int i11, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.c.d(context), aVar, i10, i11, lVar, bitmap)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect d() {
        if (this.f13645z == null) {
            this.f13645z = new Rect();
        }
        return this.f13645z;
    }

    private Paint h() {
        if (this.f13644y == null) {
            this.f13644y = new Paint(2);
        }
        return this.f13644y;
    }

    private void j() {
        List list = this.f13635A;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((androidx.vectordrawable.graphics.drawable.b) this.f13635A.get(i10)).b(this);
            }
        }
    }

    private void l() {
        this.f13641v = 0;
    }

    private void n() {
        k.a(!this.f13639t, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f13636q.f13646a.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f13637r) {
                return;
            }
            this.f13637r = true;
            this.f13636q.f13646a.r(this);
            invalidateSelf();
        }
    }

    private void o() {
        this.f13637r = false;
        this.f13636q.f13646a.s(this);
    }

    @Override // Q3.g.b
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f13641v++;
        }
        int i10 = this.f13642w;
        if (i10 == -1 || this.f13641v < i10) {
            return;
        }
        j();
        stop();
    }

    public ByteBuffer c() {
        return this.f13636q.f13646a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f13639t) {
            return;
        }
        if (this.f13643x) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f13643x = false;
        }
        canvas.drawBitmap(this.f13636q.f13646a.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f13636q.f13646a.e();
    }

    public int f() {
        return this.f13636q.f13646a.f();
    }

    public int g() {
        return this.f13636q.f13646a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f13636q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f13636q.f13646a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f13636q.f13646a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f13636q.f13646a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f13637r;
    }

    public void k() {
        this.f13639t = true;
        this.f13636q.f13646a.a();
    }

    public void m(l lVar, Bitmap bitmap) {
        this.f13636q.f13646a.o(lVar, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f13643x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        h().setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        k.a(!this.f13639t, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f13640u = z10;
        if (!z10) {
            o();
        } else if (this.f13638s) {
            n();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f13638s = true;
        l();
        if (this.f13640u) {
            n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f13638s = false;
        o();
    }

    c(a aVar) {
        this.f13640u = true;
        this.f13642w = -1;
        this.f13636q = (a) k.d(aVar);
    }
}
