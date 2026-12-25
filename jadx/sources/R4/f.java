package R4;

import F4.C0799d;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public class f extends Drawable implements Animatable, p328x4.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private K4.a f15442q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c f15443r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private d f15444s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C0799d f15445t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a f15446u;

    public static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.unscheduleSelf(this);
            f.this.invalidateSelf();
        }
    }

    public f(K4.a aVar) {
        n.g(aVar, "animationBackend");
        this.f15442q = aVar;
        this.f15443r = new c(new T4.a(this.f15442q));
        this.f15444s = new e();
        C0799d c0799d = new C0799d();
        c0799d.a(this);
        this.f15445t = c0799d;
        this.f15446u = new a();
    }

    @Override // p328x4.a
    public void a() {
        this.f15442q.clear();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        n.g(canvas, "canvas");
        int iA = this.f15443r.a();
        if (iA == -1) {
            iA = this.f15442q.a() - 1;
            this.f15443r.g(false);
            this.f15444s.c(this);
        } else if (iA == 0 && this.f15443r.h()) {
            this.f15444s.a(this);
        }
        if (this.f15442q.h(this, canvas, iA)) {
            this.f15444s.d(this, iA);
            this.f15443r.f(iA);
        } else {
            this.f15443r.e();
        }
        long jC = this.f15443r.c();
        if (jC != -1) {
            scheduleSelf(this.f15446u, jC);
        } else {
            this.f15444s.c(this);
            this.f15443r.g(false);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f15442q.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f15442q.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f15443r.b();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        n.g(rect, "bounds");
        this.f15442q.d(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f15445t.b(i10);
        this.f15442q.m(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f15445t.c(colorFilter);
        this.f15442q.f(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f15442q.a() <= 0) {
            return;
        }
        this.f15443r.i();
        this.f15444s.b(this);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f15443r.j();
        this.f15444s.c(this);
        unscheduleSelf(this.f15446u);
    }
}
