package F;

import Ma.D;
import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.s0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends View {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f4912v = new a(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int[] f4913w = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int[] f4914x = new int[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private q f4915q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Boolean f4916r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Long f4917s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Runnable f4918t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p012ab.a f4919u;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            q qVar = k.this.f4915q;
            if (qVar != null) {
                qVar.setState(k.f4914x);
            }
            k.this.f4918t = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        super(context);
        p026bb.n.g(context, "context");
    }

    private final void e(boolean z10) {
        q qVar = new q(z10);
        setBackground(qVar);
        D d10 = D.f10906a;
        this.f4915q = qVar;
    }

    private final void setRippleState(boolean z10) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f4918t;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l10 = this.f4917s;
        long jLongValue = jCurrentAnimationTimeMillis - (l10 == null ? 0L : l10.longValue());
        if (z10 || jLongValue >= 5) {
            int[] iArr = z10 ? f4913w : f4914x;
            q qVar = this.f4915q;
            if (qVar != null) {
                qVar.setState(iArr);
            }
        } else {
            b bVar = new b();
            this.f4918t = bVar;
            postDelayed(bVar, 50L);
        }
        this.f4917s = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    public final void d(p309w.n nVar, boolean z10, long j10, int i10, long j11, float f10, p012ab.a aVar) {
        p026bb.n.g(nVar, "interaction");
        p026bb.n.g(aVar, "onInvalidateRipple");
        if (this.f4915q == null || !p026bb.n.c(Boolean.valueOf(z10), this.f4916r)) {
            e(z10);
            this.f4916r = Boolean.valueOf(z10);
        }
        q qVar = this.f4915q;
        p026bb.n.d(qVar);
        this.f4919u = aVar;
        h(j10, i10, j11, f10);
        if (z10) {
            qVar.setHotspot(Z.e.m(nVar.a()), Z.e.n(nVar.a()));
        } else {
            qVar.setHotspot(qVar.getBounds().centerX(), qVar.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void f() {
        this.f4919u = null;
        Runnable runnable = this.f4918t;
        if (runnable != null) {
            removeCallbacks(runnable);
            Runnable runnable2 = this.f4918t;
            p026bb.n.d(runnable2);
            runnable2.run();
        } else {
            q qVar = this.f4915q;
            if (qVar != null) {
                qVar.setState(f4914x);
            }
        }
        q qVar2 = this.f4915q;
        if (qVar2 == null) {
            return;
        }
        qVar2.setVisible(false, false);
        unscheduleDrawable(qVar2);
    }

    public final void g() {
        setRippleState(false);
    }

    public final void h(long j10, int i10, long j11, float f10) {
        q qVar = this.f4915q;
        if (qVar == null) {
            return;
        }
        qVar.c(i10);
        qVar.b(j11, f10);
        Rect rectB = s0.b(Z.l.b(j10));
        setLeft(rectB.left);
        setTop(rectB.top);
        setRight(rectB.right);
        setBottom(rectB.bottom);
        qVar.setBounds(rectB);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        p026bb.n.g(drawable, "who");
        p012ab.a aVar = this.f4919u;
        if (aVar == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void refreshDrawableState() {
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
