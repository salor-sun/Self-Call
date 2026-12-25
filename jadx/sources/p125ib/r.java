package p125ib;

import Na.AbstractC1197s;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1954l;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class r implements ParameterizedType, Type {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Class f37759q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Type f37760r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Type[] f37761s;

    static final /* synthetic */ class a extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f37762z = new a();

        a() {
            super(1, t.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final String c(Type type) {
            n.g(type, "p0");
            return t.h(type);
        }
    }

    public r(Class cls, Type type, List list) {
        n.g(cls, "rawType");
        n.g(list, "typeArguments");
        this.f37759q = cls;
        this.f37760r = type;
        this.f37761s = (Type[]) list.toArray(new Type[0]);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return n.c(this.f37759q, parameterizedType.getRawType()) && n.c(this.f37760r, parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.f37761s;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f37760r;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f37759q;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Type type = this.f37760r;
        if (type != null) {
            sb2.append(t.h(type));
            sb2.append("$");
            sb2.append(this.f37759q.getSimpleName());
        } else {
            sb2.append(t.h(this.f37759q));
        }
        Type[] typeArr = this.f37761s;
        if (!(typeArr.length == 0)) {
            AbstractC1197s.g0(typeArr, sb2, (50 & 2) != 0 ? ", " : null, (50 & 4) != 0 ? "" : "<", (50 & 8) == 0 ? ">" : "", (50 & 16) != 0 ? -1 : 0, (50 & 32) != 0 ? "..." : null, (50 & 64) != 0 ? null : a.f37762z);
        }
        return sb2.toString();
    }

    public int hashCode() {
        int iHashCode = this.f37759q.hashCode();
        Type type = this.f37760r;
        return (iHashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(getActualTypeArguments());
    }

    public String toString() {
        return getTypeName();
    }
}
