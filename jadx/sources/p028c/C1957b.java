package p028c;

import android.window.BackEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: renamed from: c.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1957b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f27449e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f27450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f27451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f27452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27453d;

    /* JADX INFO: renamed from: c.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1957b(float f10, float f11, float f12, int i10) {
        this.f27450a = f10;
        this.f27451b = f11;
        this.f27452c = f12;
        this.f27453d = i10;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.f27450a + ", touchY=" + this.f27451b + ", progress=" + this.f27452c + ", swipeEdge=" + this.f27453d + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1957b(BackEvent backEvent) {
        n.g(backEvent, "backEvent");
        C1956a c1956a = C1956a.f27448a;
        this(c1956a.c(backEvent), c1956a.d(backEvent), c1956a.a(backEvent), c1956a.b(backEvent));
    }
}
