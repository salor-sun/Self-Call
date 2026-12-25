package M8;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M8.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1055b1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10193c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10194d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC1052a1 f10196b;

    /* JADX INFO: renamed from: M8.b1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1055b1(List list, EnumC1052a1 enumC1052a1) {
        p026bb.n.g(list, "skus");
        this.f10195a = list;
        this.f10196b = enumC1052a1;
    }

    public final List a() {
        return this.f10195a;
    }

    public final EnumC1052a1 b() {
        return this.f10196b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1055b1)) {
            return false;
        }
        C1055b1 c1055b1 = (C1055b1) obj;
        return p026bb.n.c(this.f10195a, c1055b1.f10195a) && this.f10196b == c1055b1.f10196b;
    }

    public int hashCode() {
        int iHashCode = this.f10195a.hashCode() * 31;
        EnumC1052a1 enumC1052a1 = this.f10196b;
        return iHashCode + (enumC1052a1 == null ? 0 : enumC1052a1.hashCode());
    }

    public String toString() {
        return "ProductRequest(skus=" + this.f10195a + ", type=" + this.f10196b + ")";
    }
}
