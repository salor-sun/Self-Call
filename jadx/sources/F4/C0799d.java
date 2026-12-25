package F4;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: F4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0799d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f5417f = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorFilter f5420c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5418a = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5421d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5422e = -1;

    /* JADX INFO: renamed from: F4.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final void a(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        int i10 = this.f5418a;
        if (i10 != -1) {
            drawable.setAlpha(i10);
        }
        if (this.f5419b) {
            drawable.setColorFilter(this.f5420c);
        }
        int i11 = this.f5421d;
        if (i11 != -1) {
            drawable.setDither(i11 != 0);
        }
        int i12 = this.f5422e;
        if (i12 != -1) {
            drawable.setFilterBitmap(i12 != 0);
        }
    }

    public final void b(int i10) {
        this.f5418a = i10;
    }

    public final void c(ColorFilter colorFilter) {
        this.f5420c = colorFilter;
        this.f5419b = colorFilter != null;
    }

    public final void d(boolean z10) {
        this.f5421d = z10 ? 1 : 0;
    }

    public final void e(boolean z10) {
        this.f5422e = z10 ? 1 : 0;
    }
}
