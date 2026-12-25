package F;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.AbstractC1629b0;
import p001a0.Z;

/* JADX INFO: loaded from: classes.dex */
final class q extends RippleDrawable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f4942u = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f4943q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Z f4944r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Integer f4945s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f4946t;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4947a = new b();

        private b() {
        }

        public final void a(RippleDrawable rippleDrawable, int i10) {
            p026bb.n.g(rippleDrawable, "ripple");
            rippleDrawable.setRadius(i10);
        }
    }

    public q(boolean z10) {
        super(ColorStateList.valueOf(-16777216), null, z10 ? new ColorDrawable(-1) : null);
        this.f4943q = z10;
    }

    private final long a(long j10, float f10) {
        if (Build.VERSION.SDK_INT < 28) {
            f10 *= 2;
        }
        return Z.k(j10, f10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final void b(long j10, float f10) {
        long jA = a(j10, f10);
        Z z10 = this.f4944r;
        if (z10 == null ? false : Z.m(z10.u(), jA)) {
            return;
        }
        this.f4944r = Z.g(jA);
        setColor(ColorStateList.valueOf(AbstractC1629b0.g(jA)));
    }

    public final void c(int i10) {
        Integer num = this.f4945s;
        if (num != null && num.intValue() == i10) {
            return;
        }
        this.f4945s = Integer.valueOf(i10);
        b.f4947a.a(this, i10);
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        if (!this.f4943q) {
            this.f4946t = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        p026bb.n.f(dirtyBounds, "super.getDirtyBounds()");
        this.f4946t = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean isProjected() {
        return this.f4946t;
    }
}
