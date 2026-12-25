package R4;

import F4.C0799d;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable implements Animatable, p328x4.a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final a f15409H = new a(null);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final Class f15410I = b.class;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final d f15411J = new e();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f15413B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f15414C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final K4.a.InterfaceC0128a f15416E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private C0799d f15417F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Runnable f15418G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private K4.a f15419q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private T4.b f15420r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f15421s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f15422t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f15423u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f15424v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f15425w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f15426x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f15427y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f15428z;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f15412A = 8;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile d f15415D = f15411J;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final T4.b b(K4.a aVar) {
            if (aVar == null) {
                return null;
            }
            return new T4.a(aVar);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: R4.b$b, reason: collision with other inner class name */
    public static final class RunnableC0211b implements Runnable {
        RunnableC0211b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.unscheduleSelf(this);
            b.this.invalidateSelf();
        }
    }

    public b(K4.a aVar) {
        this.f15419q = aVar;
        K4.a.InterfaceC0128a interfaceC0128a = new K4.a.InterfaceC0128a() { // from class: R4.a
        };
        this.f15416E = interfaceC0128a;
        this.f15418G = new RunnableC0211b();
        this.f15420r = f15409H.b(this.f15419q);
        K4.a aVar2 = this.f15419q;
        if (aVar2 != null) {
            aVar2.j(interfaceC0128a);
        }
    }

    private final long b() {
        return SystemClock.uptimeMillis();
    }

    private final void c() {
        this.f15414C++;
        if (p146k4.a.w(2)) {
            p146k4.a.y(f15410I, "Dropped a frame. Count: %s", Integer.valueOf(this.f15414C));
        }
    }

    private final void d(long j10) {
        long j11 = this.f15422t + j10;
        this.f15424v = j11;
        scheduleSelf(this.f15418G, j11);
    }

    @Override // p328x4.a
    public void a() {
        K4.a aVar = this.f15419q;
        if (aVar != null) {
            aVar.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        n.g(canvas, "canvas");
        if (this.f15419q == null || this.f15420r == null) {
            return;
        }
        long jB = b();
        long jMax = this.f15421s ? (jB - this.f15422t) + this.f15413B : (long) Math.max(this.f15423u, 0.0d);
        T4.b bVar = this.f15420r;
        n.d(bVar);
        int iB = bVar.b(jMax, this.f15423u);
        if (iB == -1) {
            K4.a aVar = this.f15419q;
            n.d(aVar);
            iB = aVar.a() - 1;
            this.f15415D.c(this);
            this.f15421s = false;
        } else if (iB == 0 && this.f15425w != -1 && jB >= this.f15424v) {
            this.f15415D.a(this);
        }
        K4.a aVar2 = this.f15419q;
        n.d(aVar2);
        boolean zH = aVar2.h(this, canvas, iB);
        if (zH) {
            this.f15415D.d(this, iB);
            this.f15425w = iB;
        }
        if (!zH) {
            c();
        }
        long jB2 = b();
        if (this.f15421s) {
            T4.b bVar2 = this.f15420r;
            n.d(bVar2);
            long jA = bVar2.a(jB2 - this.f15422t);
            if (jA != -1) {
                d(jA + this.f15412A);
            } else {
                this.f15415D.c(this);
                this.f15421s = false;
            }
        }
        this.f15423u = jMax;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        K4.a aVar = this.f15419q;
        return aVar != null ? aVar.c() : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        K4.a aVar = this.f15419q;
        return aVar != null ? aVar.e() : super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f15421s;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        n.g(rect, "bounds");
        super.onBoundsChange(rect);
        K4.a aVar = this.f15419q;
        if (aVar != null) {
            aVar.d(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        if (this.f15421s) {
            return false;
        }
        long j10 = i10;
        if (this.f15423u == j10) {
            return false;
        }
        this.f15423u = j10;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f15417F == null) {
            this.f15417F = new C0799d();
        }
        C0799d c0799d = this.f15417F;
        n.d(c0799d);
        c0799d.b(i10);
        K4.a aVar = this.f15419q;
        if (aVar != null) {
            aVar.m(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f15417F == null) {
            this.f15417F = new C0799d();
        }
        C0799d c0799d = this.f15417F;
        n.d(c0799d);
        c0799d.c(colorFilter);
        K4.a aVar = this.f15419q;
        if (aVar != null) {
            aVar.f(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        K4.a aVar;
        if (this.f15421s || (aVar = this.f15419q) == null) {
            return;
        }
        n.d(aVar);
        if (aVar.a() <= 1) {
            return;
        }
        this.f15421s = true;
        long jB = b();
        long j10 = jB - this.f15426x;
        this.f15422t = j10;
        this.f15424v = j10;
        this.f15423u = jB - this.f15427y;
        this.f15425w = this.f15428z;
        invalidateSelf();
        this.f15415D.b(this);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f15421s) {
            long jB = b();
            this.f15426x = jB - this.f15422t;
            this.f15427y = jB - this.f15423u;
            this.f15428z = this.f15425w;
            this.f15421s = false;
            this.f15422t = 0L;
            this.f15424v = 0L;
            this.f15423u = -1L;
            this.f15425w = -1;
            unscheduleSelf(this.f15418G);
            this.f15415D.c(this);
        }
    }
}
