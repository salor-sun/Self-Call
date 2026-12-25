package Z6;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f19546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f19547b;

    static final class b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable f19548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f19549b;

        b() {
        }

        @Override // Z6.f.a
        public f a() {
            String str = "";
            if (this.f19548a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f19548a, this.f19549b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // Z6.f.a
        public f.a b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f19548a = iterable;
            return this;
        }

        @Override // Z6.f.a
        public f.a c(byte[] bArr) {
            this.f19549b = bArr;
            return this;
        }
    }

    @Override // Z6.f
    public Iterable b() {
        return this.f19546a;
    }

    @Override // Z6.f
    public byte[] c() {
        return this.f19547b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f19546a.equals(fVar.b())) {
                if (Arrays.equals(this.f19547b, fVar instanceof a ? ((a) fVar).f19547b : fVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19546a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f19547b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f19546a + ", extras=" + Arrays.toString(this.f19547b) + "}";
    }

    private a(Iterable iterable, byte[] bArr) {
        this.f19546a = iterable;
        this.f19547b = bArr;
    }
}
