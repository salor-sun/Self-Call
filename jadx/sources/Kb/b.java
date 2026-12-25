package Kb;

import Ab.I;
import Jb.x;
import Wb.f;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p251rb.h0;

/* JADX INFO: loaded from: classes2.dex */
public class b implements x.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f8309j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map f8310k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f8311a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8312b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8313c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f8314d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String[] f8315e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f8316f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f8317g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Kb.a.EnumC0130a f8318h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f8319i = null;

    /* JADX INFO: renamed from: Kb.b$b, reason: collision with other inner class name */
    private static abstract class AbstractC0132b implements x.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f8320a = new ArrayList();

        private static /* synthetic */ void f(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i10 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i10 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i10 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i10 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Jb.x.b
        public void a() {
            g((String[]) this.f8320a.toArray(new String[0]));
        }

        @Override // Jb.x.b
        public x.a b(Qb.b bVar) {
            if (bVar != null) {
                return null;
            }
            f(3);
            return null;
        }

        @Override // Jb.x.b
        public void c(f fVar) {
            if (fVar == null) {
                f(2);
            }
        }

        @Override // Jb.x.b
        public void d(Object obj) {
            if (obj instanceof String) {
                this.f8320a.add((String) obj);
            }
        }

        @Override // Jb.x.b
        public void e(Qb.b bVar, Qb.f fVar) {
            if (bVar == null) {
                f(0);
            }
            if (fVar == null) {
                f(1);
            }
        }

        protected abstract void g(String[] strArr);
    }

    static {
        try {
            f8309j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f8309j = false;
        }
        HashMap map = new HashMap();
        f8310k = map;
        map.put(Qb.b.k(new Qb.c("kotlin.jvm.internal.KotlinClass")), Kb.a.EnumC0130a.CLASS);
        map.put(Qb.b.k(new Qb.c("kotlin.jvm.internal.KotlinFileFacade")), Kb.a.EnumC0130a.FILE_FACADE);
        map.put(Qb.b.k(new Qb.c("kotlin.jvm.internal.KotlinMultifileClass")), Kb.a.EnumC0130a.MULTIFILE_CLASS);
        map.put(Qb.b.k(new Qb.c("kotlin.jvm.internal.KotlinMultifileClassPart")), Kb.a.EnumC0130a.MULTIFILE_CLASS_PART);
        map.put(Qb.b.k(new Qb.c("kotlin.jvm.internal.KotlinSyntheticClass")), Kb.a.EnumC0130a.SYNTHETIC_CLASS);
    }

    private static /* synthetic */ void d(int i10) {
        Object[] objArr = new Object[3];
        if (i10 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    private boolean o() {
        Kb.a.EnumC0130a enumC0130a = this.f8318h;
        return enumC0130a == Kb.a.EnumC0130a.CLASS || enumC0130a == Kb.a.EnumC0130a.FILE_FACADE || enumC0130a == Kb.a.EnumC0130a.MULTIFILE_CLASS_PART;
    }

    @Override // Jb.x.c
    public x.a c(Qb.b bVar, h0 h0Var) {
        Kb.a.EnumC0130a enumC0130a;
        if (bVar == null) {
            d(0);
        }
        if (h0Var == null) {
            d(1);
        }
        Qb.c cVarA = bVar.a();
        if (cVarA.equals(I.f508a)) {
            return new c();
        }
        if (cVarA.equals(I.f527t)) {
            return new d();
        }
        if (f8309j || this.f8318h != null || (enumC0130a = (Kb.a.EnumC0130a) f8310k.get(bVar)) == null) {
            return null;
        }
        this.f8318h = enumC0130a;
        return new e();
    }

    public Kb.a m(Nb.c cVar) {
        if (this.f8318h == null || this.f8311a == null) {
            return null;
        }
        Nb.c cVar2 = new Nb.c(this.f8311a, (this.f8313c & 8) != 0);
        if (!cVar2.h(cVar)) {
            this.f8317g = this.f8315e;
            this.f8315e = null;
        } else if (o() && this.f8315e == null) {
            return null;
        }
        String[] strArr = this.f8319i;
        return new Kb.a(this.f8318h, cVar2, this.f8315e, this.f8317g, this.f8316f, this.f8312b, this.f8313c, this.f8314d, strArr != null ? Pb.a.e(strArr) : null);
    }

    public Kb.a n() {
        return m(Nb.c.f11736i);
    }

    private class c implements x.a {

        class a extends AbstractC0132b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
            }

            @Override // Kb.b.AbstractC0132b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f8315e = strArr;
            }
        }

        /* JADX INFO: renamed from: Kb.b$c$b, reason: collision with other inner class name */
        class C0133b extends AbstractC0132b {
            C0133b() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
            }

            @Override // Kb.b.AbstractC0132b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f8316f = strArr;
            }
        }

        private c() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        private x.b i() {
            return new C0133b();
        }

        @Override // Jb.x.a
        public x.a b(Qb.f fVar, Qb.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // Jb.x.a
        public void c(Qb.f fVar, Qb.b bVar, Qb.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // Jb.x.a
        public void d(Qb.f fVar, f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        @Override // Jb.x.a
        public x.b e(Qb.f fVar) {
            String strF = fVar != null ? fVar.f() : null;
            if ("d1".equals(strF)) {
                return h();
            }
            if ("d2".equals(strF)) {
                return i();
            }
            return null;
        }

        @Override // Jb.x.a
        public void f(Qb.f fVar, Object obj) {
            if (fVar == null) {
                return;
            }
            String strF = fVar.f();
            if ("k".equals(strF)) {
                if (obj instanceof Integer) {
                    b.this.f8318h = Kb.a.EnumC0130a.g(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strF)) {
                if (obj instanceof int[]) {
                    b.this.f8311a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strF)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    b.this.f8312b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strF)) {
                if (obj instanceof Integer) {
                    b.this.f8313c = ((Integer) obj).intValue();
                    return;
                }
                return;
            }
            if ("pn".equals(strF) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                b.this.f8314d = str2;
            }
        }

        @Override // Jb.x.a
        public void a() {
        }
    }

    private class d implements x.a {

        class a extends AbstractC0132b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
            }

            @Override // Kb.b.AbstractC0132b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f8319i = strArr;
            }
        }

        private d() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        @Override // Jb.x.a
        public x.a b(Qb.f fVar, Qb.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // Jb.x.a
        public void c(Qb.f fVar, Qb.b bVar, Qb.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // Jb.x.a
        public void d(Qb.f fVar, f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        @Override // Jb.x.a
        public x.b e(Qb.f fVar) {
            if ("b".equals(fVar != null ? fVar.f() : null)) {
                return h();
            }
            return null;
        }

        @Override // Jb.x.a
        public void a() {
        }

        @Override // Jb.x.a
        public void f(Qb.f fVar, Object obj) {
        }
    }

    private class e implements x.a {

        class a extends AbstractC0132b {
            a() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
            }

            @Override // Kb.b.AbstractC0132b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f8315e = strArr;
            }
        }

        /* JADX INFO: renamed from: Kb.b$e$b, reason: collision with other inner class name */
        class C0134b extends AbstractC0132b {
            C0134b() {
            }

            private static /* synthetic */ void f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
            }

            @Override // Kb.b.AbstractC0132b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f8316f = strArr;
            }
        }

        private e() {
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        private x.b i() {
            return new C0134b();
        }

        @Override // Jb.x.a
        public x.a b(Qb.f fVar, Qb.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // Jb.x.a
        public void c(Qb.f fVar, Qb.b bVar, Qb.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // Jb.x.a
        public void d(Qb.f fVar, f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        @Override // Jb.x.a
        public x.b e(Qb.f fVar) {
            String strF = fVar != null ? fVar.f() : null;
            if ("data".equals(strF) || "filePartClassNames".equals(strF)) {
                return h();
            }
            if ("strings".equals(strF)) {
                return i();
            }
            return null;
        }

        @Override // Jb.x.a
        public void f(Qb.f fVar, Object obj) {
            if (fVar == null) {
                return;
            }
            String strF = fVar.f();
            if ("version".equals(strF)) {
                if (obj instanceof int[]) {
                    b.this.f8311a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strF)) {
                b.this.f8312b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // Jb.x.a
        public void a() {
        }
    }

    @Override // Jb.x.c
    public void a() {
    }
}
