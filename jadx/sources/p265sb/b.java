package p265sb;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h f43037q;

    public b(h hVar) {
        if (hVar == null) {
            m0(0);
        }
        this.f43037q = hVar;
    }

    private static /* synthetic */ void m0(int i10) {
        String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 1 ? 3 : 2];
        if (i10 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i10 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i10 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // p265sb.a
    public h getAnnotations() {
        h hVar = this.f43037q;
        if (hVar == null) {
            m0(1);
        }
        return hVar;
    }
}
