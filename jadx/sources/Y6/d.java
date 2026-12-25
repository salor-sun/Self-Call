package Y6;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class d extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f18943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final W6.d f18944c;

    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f18945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f18946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private W6.d f18947c;

        b() {
        }

        @Override // Y6.o.a
        public o a() {
            String str = "";
            if (this.f18945a == null) {
                str = " backendName";
            }
            if (this.f18947c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f18945a, this.f18946b, this.f18947c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // Y6.o.a
        public o.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f18945a = str;
            return this;
        }

        @Override // Y6.o.a
        public o.a c(byte[] bArr) {
            this.f18946b = bArr;
            return this;
        }

        @Override // Y6.o.a
        public o.a d(W6.d dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.f18947c = dVar;
            return this;
        }
    }

    @Override // Y6.o
    public String b() {
        return this.f18942a;
    }

    @Override // Y6.o
    public byte[] c() {
        return this.f18943b;
    }

    @Override // Y6.o
    public W6.d d() {
        return this.f18944c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f18942a.equals(oVar.b())) {
                if (Arrays.equals(this.f18943b, oVar instanceof d ? ((d) oVar).f18943b : oVar.c()) && this.f18944c.equals(oVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f18942a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f18943b)) * 1000003) ^ this.f18944c.hashCode();
    }

    private d(String str, byte[] bArr, W6.d dVar) {
        this.f18942a = str;
        this.f18943b = bArr;
        this.f18944c = dVar;
    }
}
