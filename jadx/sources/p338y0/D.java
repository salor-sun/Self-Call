package p338y0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f45514c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final D f45515d = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f45516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45517b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ D(int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10);
    }

    public final int a() {
        return this.f45517b;
    }

    public final boolean b() {
        return this.f45516a;
    }

    public final D c(D d10) {
        return d10 == null ? this : d10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return this.f45516a == d10.f45516a && C3214h.g(this.f45517b, d10.f45517b);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f45516a) * 31) + C3214h.h(this.f45517b);
    }

    public String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f45516a + ", emojiSupportMatch=" + ((Object) C3214h.i(this.f45517b)) + ')';
    }

    private D(int i10, boolean z10) {
        this.f45516a = z10;
        this.f45517b = i10;
    }

    public D() {
        this(C3214h.f45614b.b(), false, null);
    }
}
