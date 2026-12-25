package p119i5;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.I;
import p026bb.n;
import p244r4.b;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f37671c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h f37672d = new h(-1, false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final h f37673e = new h(-2, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h f37674f = new h(-1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37676b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h a() {
            return h.f37672d;
        }

        public final h b() {
            return h.f37673e;
        }

        private a() {
        }
    }

    private h(int i10, boolean z10) {
        this.f37675a = i10;
        this.f37676b = z10;
    }

    public static final h c() {
        return f37671c.a();
    }

    public static final h e() {
        return f37671c.b();
    }

    public final boolean d() {
        return this.f37676b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f37675a == hVar.f37675a && this.f37676b == hVar.f37676b;
    }

    public final int f() {
        if (h()) {
            throw new IllegalStateException("Rotation is set to use EXIF");
        }
        return this.f37675a;
    }

    public final boolean g() {
        return this.f37675a != -2;
    }

    public final boolean h() {
        return this.f37675a == -1;
    }

    public int hashCode() {
        return b.b(Integer.valueOf(this.f37675a), Boolean.valueOf(this.f37676b));
    }

    public String toString() {
        I i10 = I.f27321a;
        String str = String.format(null, "%d defer:%b", Arrays.copyOf(new Object[]{Integer.valueOf(this.f37675a), Boolean.valueOf(this.f37676b)}, 2));
        n.f(str, "format(...)");
        return str;
    }
}
