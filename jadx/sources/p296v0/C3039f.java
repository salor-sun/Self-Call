package p296v0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p111hb.b;
import p111hb.g;

/* JADX INFO: renamed from: v0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3039f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f44395d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C3039f f44396e = new C3039f(0.0f, g.b(0.0f, 0.0f), 0, 4, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f44397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f44398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44399c;

    /* JADX INFO: renamed from: v0.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C3039f a() {
            return C3039f.f44396e;
        }

        private a() {
        }
    }

    public C3039f(float f10, b bVar, int i10) {
        this.f44397a = f10;
        this.f44398b = bVar;
        this.f44399c = i10;
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final float b() {
        return this.f44397a;
    }

    public final b c() {
        return this.f44398b;
    }

    public final int d() {
        return this.f44399c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3039f)) {
            return false;
        }
        C3039f c3039f = (C3039f) obj;
        return this.f44397a == c3039f.f44397a && n.c(this.f44398b, c3039f.f44398b) && this.f44399c == c3039f.f44399c;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f44397a) * 31) + this.f44398b.hashCode()) * 31) + this.f44399c;
    }

    public String toString() {
        return "ProgressBarRangeInfo(current=" + this.f44397a + ", range=" + this.f44398b + ", steps=" + this.f44399c + ')';
    }

    public /* synthetic */ C3039f(float f10, b bVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, bVar, (i11 & 4) != 0 ? 0 : i10);
    }
}
