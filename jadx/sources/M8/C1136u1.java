package M8;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1136u1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f10783d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f10784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC1052a1 f10785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f10786c;

    /* JADX INFO: renamed from: M8.u1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: M8.u1$b */
    public static abstract class b {

        /* JADX INFO: renamed from: M8.u1$b$a */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final C1139v1 f10787a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1139v1 c1139v1) {
                super(null);
                p026bb.n.g(c1139v1, "value");
                this.f10787a = c1139v1;
            }

            public final C1139v1 a() {
                return this.f10787a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && p026bb.n.c(this.f10787a, ((a) obj).f10787a);
            }

            public int hashCode() {
                return this.f10787a.hashCode();
            }

            public String toString() {
                return "Purchase(value=" + this.f10787a + ")";
            }
        }

        /* JADX INFO: renamed from: M8.u1$b$b, reason: collision with other inner class name */
        public static final class C0158b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final A1 f10788a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0158b(A1 a10) {
                super(null);
                p026bb.n.g(a10, "value");
                this.f10788a = a10;
            }

            public final A1 a() {
                return this.f10788a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0158b) && p026bb.n.c(this.f10788a, ((C0158b) obj).f10788a);
            }

            public int hashCode() {
                return this.f10788a.hashCode();
            }

            public String toString() {
                return "Subscription(value=" + this.f10788a + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public C1136u1(b bVar, EnumC1052a1 enumC1052a1, Boolean bool) {
        p026bb.n.g(bVar, "request");
        p026bb.n.g(enumC1052a1, "type");
        this.f10784a = bVar;
        this.f10785b = enumC1052a1;
        this.f10786c = bool;
        if (bVar instanceof b.a) {
            if (enumC1052a1 != EnumC1052a1.InApp) {
                throw new IllegalArgumentException("type must be IN_APP when request is purchase");
            }
        } else {
            if (!(bVar instanceof b.C0158b)) {
                throw new Ma.n();
            }
            if (enumC1052a1 != EnumC1052a1.Subs) {
                throw new IllegalArgumentException("type must be SUBS when request is subscription");
            }
        }
    }

    public final b a() {
        return this.f10784a;
    }

    public final EnumC1052a1 b() {
        return this.f10785b;
    }

    public final Boolean c() {
        return this.f10786c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1136u1)) {
            return false;
        }
        C1136u1 c1136u1 = (C1136u1) obj;
        return p026bb.n.c(this.f10784a, c1136u1.f10784a) && this.f10785b == c1136u1.f10785b && p026bb.n.c(this.f10786c, c1136u1.f10786c);
    }

    public int hashCode() {
        int iHashCode = ((this.f10784a.hashCode() * 31) + this.f10785b.hashCode()) * 31;
        Boolean bool = this.f10786c;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "RequestPurchaseProps(request=" + this.f10784a + ", type=" + this.f10785b + ", useAlternativeBilling=" + this.f10786c + ")";
    }

    public /* synthetic */ C1136u1(b bVar, EnumC1052a1 enumC1052a1, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, enumC1052a1, (i10 & 4) != 0 ? null : bool);
    }
}
