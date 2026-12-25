package Sb;

import java.io.IOException;
import java.io.OutputStream;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
class o extends d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final byte[] f16334r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f16335s = 0;

    private class b implements d.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f16336q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f16337r;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(g());
        }

        @Override // Sb.d.a
        public byte g() {
            try {
                byte[] bArr = o.this.f16334r;
                int i10 = this.f16336q;
                this.f16336q = i10 + 1;
                return bArr[i10];
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f16336q < this.f16337r;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            this.f16336q = 0;
            this.f16337r = o.this.size();
        }
    }

    o(byte[] bArr) {
        this.f16334r = bArr;
    }

    static int M(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    @Override // Sb.d
    protected int B(int i10, int i11, int i12) {
        int iL = L() + i11;
        return x.g(i10, this.f16334r, iL, i12 + iL);
    }

    @Override // Sb.d
    protected int C() {
        return this.f16335s;
    }

    @Override // Sb.d
    public String F(String str) {
        return new String(this.f16334r, L(), size(), str);
    }

    @Override // Sb.d
    void I(OutputStream outputStream, int i10, int i11) throws IOException {
        outputStream.write(this.f16334r, L() + i10, i11);
    }

    boolean J(o oVar, int i10, int i11) {
        if (i11 > oVar.size()) {
            int size = size();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(size);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i10 + i11 > oVar.size()) {
            int size2 = oVar.size();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: ");
            sb3.append(i10);
            sb3.append(", ");
            sb3.append(i11);
            sb3.append(", ");
            sb3.append(size2);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.f16334r;
        byte[] bArr2 = oVar.f16334r;
        int iL = L() + i11;
        int iL2 = L();
        int iL3 = oVar.L() + i10;
        while (iL2 < iL) {
            if (bArr[iL2] != bArr2[iL3]) {
                return false;
            }
            iL2++;
            iL3++;
        }
        return true;
    }

    protected int L() {
        return 0;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public d.a iterator() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d) || size() != ((d) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof o) {
            return J((o) obj, 0, size());
        }
        if (obj instanceof t) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
        sb2.append("Has a new type of ByteString been created? Found ");
        sb2.append(strValueOf);
        throw new IllegalArgumentException(sb2.toString());
    }

    public int hashCode() {
        int iZ = this.f16335s;
        if (iZ == 0) {
            int size = size();
            iZ = z(size, 0, size);
            if (iZ == 0) {
                iZ = 1;
            }
            this.f16335s = iZ;
        }
        return iZ;
    }

    @Override // Sb.d
    protected void q(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f16334r, i10, bArr, i11, i12);
    }

    @Override // Sb.d
    protected int r() {
        return 0;
    }

    @Override // Sb.d
    protected boolean s() {
        return true;
    }

    @Override // Sb.d
    public int size() {
        return this.f16334r.length;
    }

    @Override // Sb.d
    public boolean x() {
        int iL = L();
        return x.f(this.f16334r, iL, size() + iL);
    }

    @Override // Sb.d
    protected int z(int i10, int i11, int i12) {
        return M(i10, this.f16334r, L() + i11, i12);
    }
}
