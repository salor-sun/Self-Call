package p125ib;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class a implements GenericArrayType, Type {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Type f37743q;

    public a(Type type) {
        n.g(type, "elementType");
        this.f37743q = type;
    }

    public boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && n.c(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.f37743q;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        return t.h(this.f37743q) + "[]";
    }

    public int hashCode() {
        return getGenericComponentType().hashCode();
    }

    public String toString() {
        return getTypeName();
    }
}
