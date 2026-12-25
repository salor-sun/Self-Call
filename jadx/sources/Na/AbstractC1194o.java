package Na;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: Na.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1194o {
    public static final Object[] a(Object[] objArr, int i10) {
        p026bb.n.g(objArr, "reference");
        Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i10);
        p026bb.n.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (Object[]) objNewInstance;
    }

    public static final void b(int i10, int i11) {
        if (i10 <= i11) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is greater than size (" + i11 + ").");
    }
}
