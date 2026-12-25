package Q4;

import L4.c;
import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p049d5.d;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f13678f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Class f13679g = b.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L4.b f13680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p020b5.a f13681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f13682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f13683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.b f13684e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: Q4.b$b, reason: collision with other inner class name */
    public static final class C0197b implements d.b {
        C0197b() {
        }

        @Override // d5.d.b
        public void a(int i10, Bitmap bitmap) {
            n.g(bitmap, "bitmap");
        }

        @Override // d5.d.b
        public p188n4.a b(int i10) {
            return b.this.f13680a.i(i10);
        }
    }

    public b(L4.b bVar, p020b5.a aVar, boolean z10) {
        n.g(bVar, "bitmapFrameCache");
        n.g(aVar, "animatedDrawableBackend");
        this.f13680a = bVar;
        this.f13681b = aVar;
        this.f13682c = z10;
        C0197b c0197b = new C0197b();
        this.f13684e = c0197b;
        this.f13683d = new d(this.f13681b, z10, c0197b);
    }

    @Override // L4.c
    public boolean a(int i10, Bitmap bitmap) {
        n.g(bitmap, "targetBitmap");
        try {
            this.f13683d.h(i10, bitmap);
            return true;
        } catch (IllegalStateException e10) {
            p146k4.a.l(f13679g, e10, "Rendering of frame unsuccessful. Frame number: %d", Integer.valueOf(i10));
            return false;
        }
    }

    @Override // L4.c
    public int c() {
        return this.f13681b.getHeight();
    }

    @Override // L4.c
    public void d(Rect rect) {
        p020b5.a aVarF = this.f13681b.f(rect);
        n.f(aVarF, "forNewBounds(...)");
        if (aVarF != this.f13681b) {
            this.f13681b = aVarF;
            this.f13683d = new d(aVarF, this.f13682c, this.f13684e);
        }
    }

    @Override // L4.c
    public int e() {
        return this.f13681b.getWidth();
    }
}
