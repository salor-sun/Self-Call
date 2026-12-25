package p125ib;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class u implements WildcardType, Type {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f37766s = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final u f37767t = new u(null, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Type f37768q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Type f37769r;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u a() {
            return u.f37767t;
        }

        private a() {
        }
    }

    public u(Type type, Type type2) {
        this.f37768q = type;
        this.f37769r = type2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType = (WildcardType) obj;
        return Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds());
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        Type type = this.f37769r;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        if (this.f37769r != null) {
            return "? super " + t.h(this.f37769r);
        }
        Type type = this.f37768q;
        if (type == null || n.c(type, Object.class)) {
            return "?";
        }
        return "? extends " + t.h(this.f37768q);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        Type type = this.f37768q;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public int hashCode() {
        return Arrays.hashCode(getUpperBounds()) ^ Arrays.hashCode(getLowerBounds());
    }

    public String toString() {
        return getTypeName();
    }
}
