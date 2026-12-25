package Ib;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Ib.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0936h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7678e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0936h f7679f = new C0936h(null, null, false, false, 8, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC0939k f7680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC0937i f7681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f7683d;

    /* JADX INFO: renamed from: Ib.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0936h a() {
            return C0936h.f7679f;
        }

        private a() {
        }
    }

    public C0936h(EnumC0939k enumC0939k, EnumC0937i enumC0937i, boolean z10, boolean z11) {
        this.f7680a = enumC0939k;
        this.f7681b = enumC0937i;
        this.f7682c = z10;
        this.f7683d = z11;
    }

    public static /* synthetic */ C0936h c(C0936h c0936h, EnumC0939k enumC0939k, EnumC0937i enumC0937i, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC0939k = c0936h.f7680a;
        }
        if ((i10 & 2) != 0) {
            enumC0937i = c0936h.f7681b;
        }
        if ((i10 & 4) != 0) {
            z10 = c0936h.f7682c;
        }
        if ((i10 & 8) != 0) {
            z11 = c0936h.f7683d;
        }
        return c0936h.b(enumC0939k, enumC0937i, z10, z11);
    }

    public final C0936h b(EnumC0939k enumC0939k, EnumC0937i enumC0937i, boolean z10, boolean z11) {
        return new C0936h(enumC0939k, enumC0937i, z10, z11);
    }

    public final boolean d() {
        return this.f7682c;
    }

    public final EnumC0937i e() {
        return this.f7681b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0936h)) {
            return false;
        }
        C0936h c0936h = (C0936h) obj;
        return this.f7680a == c0936h.f7680a && this.f7681b == c0936h.f7681b && this.f7682c == c0936h.f7682c && this.f7683d == c0936h.f7683d;
    }

    public final EnumC0939k f() {
        return this.f7680a;
    }

    public final boolean g() {
        return this.f7683d;
    }

    public int hashCode() {
        EnumC0939k enumC0939k = this.f7680a;
        int iHashCode = (enumC0939k == null ? 0 : enumC0939k.hashCode()) * 31;
        EnumC0937i enumC0937i = this.f7681b;
        return ((((iHashCode + (enumC0937i != null ? enumC0937i.hashCode() : 0)) * 31) + Boolean.hashCode(this.f7682c)) * 31) + Boolean.hashCode(this.f7683d);
    }

    public String toString() {
        return "JavaTypeQualifiers(nullability=" + this.f7680a + ", mutability=" + this.f7681b + ", definitelyNotNull=" + this.f7682c + ", isNullabilityQualifierForWarning=" + this.f7683d + ')';
    }

    public /* synthetic */ C0936h(EnumC0939k enumC0939k, EnumC0937i enumC0937i, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC0939k, enumC0937i, z10, (i10 & 8) != 0 ? false : z11);
    }
}
