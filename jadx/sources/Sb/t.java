package Sb;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
class t extends Sb.d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int[] f16339x;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f16340r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f16341s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Sb.d f16342t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f16343u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f16344v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f16345w;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Stack f16346a;

        private b() {
            this.f16346a = new Stack();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Sb.d b(Sb.d dVar, Sb.d dVar2) {
            c(dVar);
            c(dVar2);
            Sb.d tVar = (Sb.d) this.f16346a.pop();
            while (!this.f16346a.isEmpty()) {
                tVar = new t((Sb.d) this.f16346a.pop(), tVar);
            }
            return tVar;
        }

        private void c(Sb.d dVar) {
            if (dVar.s()) {
                e(dVar);
                return;
            }
            if (dVar instanceof t) {
                t tVar = (t) dVar;
                c(tVar.f16341s);
                c(tVar.f16342t);
            } else {
                String strValueOf = String.valueOf(dVar.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
                sb2.append("Has a new type of ByteString been created? Found ");
                sb2.append(strValueOf);
                throw new IllegalArgumentException(sb2.toString());
            }
        }

        private int d(int i10) {
            int iBinarySearch = Arrays.binarySearch(t.f16339x, i10);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void e(Sb.d dVar) {
            int iD = d(dVar.size());
            int i10 = t.f16339x[iD + 1];
            if (this.f16346a.isEmpty() || ((Sb.d) this.f16346a.peek()).size() >= i10) {
                this.f16346a.push(dVar);
                return;
            }
            int i11 = t.f16339x[iD];
            Sb.d tVar = (Sb.d) this.f16346a.pop();
            while (true) {
                if (this.f16346a.isEmpty() || ((Sb.d) this.f16346a.peek()).size() >= i11) {
                    break;
                } else {
                    tVar = new t((Sb.d) this.f16346a.pop(), tVar);
                }
            }
            t tVar2 = new t(tVar, dVar);
            while (!this.f16346a.isEmpty()) {
                if (((Sb.d) this.f16346a.peek()).size() >= t.f16339x[d(tVar2.size()) + 1]) {
                    break;
                } else {
                    tVar2 = new t((Sb.d) this.f16346a.pop(), tVar2);
                }
            }
            this.f16346a.push(tVar2);
        }
    }

    private static class c implements Iterator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Stack f16347q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private o f16348r;

        private o a(Sb.d dVar) {
            while (dVar instanceof t) {
                t tVar = (t) dVar;
                this.f16347q.push(tVar);
                dVar = tVar.f16341s;
            }
            return (o) dVar;
        }

        private o b() {
            while (!this.f16347q.isEmpty()) {
                o oVarA = a(((t) this.f16347q.pop()).f16342t);
                if (!oVarA.isEmpty()) {
                    return oVarA;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public o next() {
            o oVar = this.f16348r;
            if (oVar == null) {
                throw new NoSuchElementException();
            }
            this.f16348r = b();
            return oVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f16348r != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(Sb.d dVar) {
            this.f16347q = new Stack();
            this.f16348r = a(dVar);
        }
    }

    private class d implements Sb.d.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c f16349q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Sb.d.a f16350r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f16351s;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(g());
        }

        @Override // Sb.d.a
        public byte g() {
            if (!this.f16350r.hasNext()) {
                this.f16350r = this.f16349q.next().iterator();
            }
            this.f16351s--;
            return this.f16350r.g();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f16351s > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private d() {
            c cVar = new c(t.this);
            this.f16349q = cVar;
            this.f16350r = cVar.next().iterator();
            this.f16351s = t.this.size();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 1;
        while (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
            int i12 = i11 + i10;
            i11 = i10;
            i10 = i12;
        }
        arrayList.add(Integer.MAX_VALUE);
        f16339x = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f16339x;
            if (i13 >= iArr.length) {
                return;
            }
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }

    static Sb.d N(Sb.d dVar, Sb.d dVar2) {
        t tVar = dVar instanceof t ? (t) dVar : null;
        if (dVar2.size() == 0) {
            return dVar;
        }
        if (dVar.size() == 0) {
            return dVar2;
        }
        int size = dVar.size() + dVar2.size();
        if (size < 128) {
            return O(dVar, dVar2);
        }
        if (tVar != null && tVar.f16342t.size() + dVar2.size() < 128) {
            return new t(tVar.f16341s, O(tVar.f16342t, dVar2));
        }
        if (tVar == null || tVar.f16341s.r() <= tVar.f16342t.r() || tVar.r() <= dVar2.r()) {
            return size >= f16339x[Math.max(dVar.r(), dVar2.r()) + 1] ? new t(dVar, dVar2) : new b().b(dVar, dVar2);
        }
        return new t(tVar.f16341s, new t(tVar.f16342t, dVar2));
    }

    private static o O(Sb.d dVar, Sb.d dVar2) {
        int size = dVar.size();
        int size2 = dVar2.size();
        byte[] bArr = new byte[size + size2];
        dVar.p(bArr, 0, 0, size);
        dVar2.p(bArr, 0, size, size2);
        return new o(bArr);
    }

    private boolean P(Sb.d dVar) {
        c cVar = new c(this);
        o oVar = (o) cVar.next();
        c cVar2 = new c(dVar);
        o oVar2 = (o) cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = oVar.size() - i10;
            int size2 = oVar2.size() - i11;
            int iMin = Math.min(size, size2);
            if (!(i10 == 0 ? oVar.J(oVar2, i11, iMin) : oVar2.J(oVar, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.f16340r;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                oVar = (o) cVar.next();
                i10 = 0;
            } else {
                i10 += iMin;
            }
            if (iMin == size2) {
                oVar2 = (o) cVar2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    @Override // Sb.d
    protected int B(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f16343u;
        if (i13 <= i14) {
            return this.f16341s.B(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f16342t.B(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f16342t.B(this.f16341s.B(i10, i11, i15), 0, i12 - i15);
    }

    @Override // Sb.d
    protected int C() {
        return this.f16345w;
    }

    @Override // Sb.d
    public String F(String str) {
        return new String(E(), str);
    }

    @Override // Sb.d
    void I(OutputStream outputStream, int i10, int i11) {
        int i12 = i10 + i11;
        int i13 = this.f16343u;
        if (i12 <= i13) {
            this.f16341s.I(outputStream, i10, i11);
        } else {
            if (i10 >= i13) {
                this.f16342t.I(outputStream, i10 - i13, i11);
                return;
            }
            int i14 = i13 - i10;
            this.f16341s.I(outputStream, i10, i14);
            this.f16342t.I(outputStream, 0, i11 - i14);
        }
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public Sb.d.a iterator() {
        return new d();
    }

    public boolean equals(Object obj) {
        int iC;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Sb.d)) {
            return false;
        }
        Sb.d dVar = (Sb.d) obj;
        if (this.f16340r != dVar.size()) {
            return false;
        }
        if (this.f16340r == 0) {
            return true;
        }
        if (this.f16345w == 0 || (iC = dVar.C()) == 0 || this.f16345w == iC) {
            return P(dVar);
        }
        return false;
    }

    public int hashCode() {
        int iZ = this.f16345w;
        if (iZ == 0) {
            int i10 = this.f16340r;
            iZ = z(i10, 0, i10);
            if (iZ == 0) {
                iZ = 1;
            }
            this.f16345w = iZ;
        }
        return iZ;
    }

    @Override // Sb.d
    protected void q(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.f16343u;
        if (i13 <= i14) {
            this.f16341s.q(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.f16342t.q(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.f16341s.q(bArr, i10, i11, i15);
            this.f16342t.q(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // Sb.d
    protected int r() {
        return this.f16344v;
    }

    @Override // Sb.d
    protected boolean s() {
        return this.f16340r >= f16339x[this.f16344v];
    }

    @Override // Sb.d
    public int size() {
        return this.f16340r;
    }

    @Override // Sb.d
    public boolean x() {
        int iB = this.f16341s.B(0, 0, this.f16343u);
        Sb.d dVar = this.f16342t;
        return dVar.B(iB, 0, dVar.size()) == 0;
    }

    @Override // Sb.d
    protected int z(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f16343u;
        if (i13 <= i14) {
            return this.f16341s.z(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f16342t.z(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f16342t.z(this.f16341s.z(i10, i11, i15), 0, i12 - i15);
    }

    private t(Sb.d dVar, Sb.d dVar2) {
        this.f16345w = 0;
        this.f16341s = dVar;
        this.f16342t = dVar2;
        int size = dVar.size();
        this.f16343u = size;
        this.f16340r = size + dVar2.size();
        this.f16344v = Math.max(dVar.r(), dVar2.r()) + 1;
    }
}
