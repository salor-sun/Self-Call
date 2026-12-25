package p136j8;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f38366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d.a f38367b = d.a.DEFAULT;

    /* JADX INFO: renamed from: j8.a$a, reason: collision with other inner class name */
    private static final class C0496a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f38368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d.a f38369b;

        C0496a(int i10, d.a aVar) {
            this.f38368a = i10;
            this.f38369b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f38368a == dVar.tag() && this.f38369b.equals(dVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f38368a) + (this.f38369b.hashCode() ^ 2041407134);
        }

        @Override // p136j8.d
        public d.a intEncoding() {
            return this.f38369b;
        }

        @Override // p136j8.d
        public int tag() {
            return this.f38368a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f38368a + "intEncoding=" + this.f38369b + ')';
        }
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return new C0496a(this.f38366a, this.f38367b);
    }

    public a c(int i10) {
        this.f38366a = i10;
        return this;
    }
}
