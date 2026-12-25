package Sb;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
class c extends o {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f16268t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f16269u;

    private class b implements d.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f16270q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f16271r;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(g());
        }

        @Override // Sb.d.a
        public byte g() {
            int i10 = this.f16270q;
            if (i10 >= this.f16271r) {
                throw new NoSuchElementException();
            }
            byte[] bArr = c.this.f16334r;
            this.f16270q = i10 + 1;
            return bArr[i10];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f16270q < this.f16271r;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            int iL = c.this.L();
            this.f16270q = iL;
            this.f16271r = iL + c.this.size();
        }
    }

    c(byte[] bArr, int i10, int i11) {
        super(bArr);
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Offset too small: ");
            sb2.append(i10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(29);
            sb3.append("Length too small: ");
            sb3.append(i10);
            throw new IllegalArgumentException(sb3.toString());
        }
        if (((long) i10) + ((long) i11) <= bArr.length) {
            this.f16268t = i10;
            this.f16269u = i11;
            return;
        }
        StringBuilder sb4 = new StringBuilder(48);
        sb4.append("Offset+Length too large: ");
        sb4.append(i10);
        sb4.append("+");
        sb4.append(i11);
        throw new IllegalArgumentException(sb4.toString());
    }

    @Override // Sb.o
    protected int L() {
        return this.f16268t;
    }

    @Override // Sb.o, java.lang.Iterable
    /* JADX INFO: renamed from: N */
    public d.a iterator() {
        return new b();
    }

    @Override // Sb.o, Sb.d
    protected void q(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f16334r, L() + i10, bArr, i11, i12);
    }

    @Override // Sb.o, Sb.d
    public int size() {
        return this.f16269u;
    }
}
