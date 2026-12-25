package Sb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements Iterable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f16273q = new o(new byte[0]);

    public interface a extends Iterator {
        byte g();
    }

    d() {
    }

    private static d a(Iterator it, int i10) {
        if (i10 == 1) {
            return (d) it.next();
        }
        int i11 = i10 >>> 1;
        return a(it, i11).b(a(it, i10 - i11));
    }

    public static d f(Iterable iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add((d) it.next());
            }
        }
        return arrayList.isEmpty() ? f16273q : a(arrayList.iterator(), arrayList.size());
    }

    public static d j(byte[] bArr) {
        return n(bArr, 0, bArr.length);
    }

    public static d n(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new o(bArr2);
    }

    public static d o(String str) {
        try {
            return new o(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    public static b y() {
        return new b(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
    }

    protected abstract int B(int i10, int i11, int i12);

    protected abstract int C();

    public byte[] E() {
        int size = size();
        if (size == 0) {
            return j.f16328a;
        }
        byte[] bArr = new byte[size];
        q(bArr, 0, 0, size);
        return bArr;
    }

    public abstract String F(String str);

    public String G() {
        try {
            return F("UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    void H(OutputStream outputStream, int i10, int i11) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i12 = i10 + i11;
        if (i12 <= size()) {
            if (i11 > 0) {
                I(outputStream, i10, i11);
            }
        } else {
            StringBuilder sb4 = new StringBuilder(39);
            sb4.append("Source end offset exceeded: ");
            sb4.append(i12);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
    }

    abstract void I(OutputStream outputStream, int i10, int i11);

    public d b(d dVar) {
        int size = size();
        int size2 = dVar.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return t.N(this, dVar);
        }
        StringBuilder sb2 = new StringBuilder(53);
        sb2.append("ByteString would be too long: ");
        sb2.append(size);
        sb2.append("+");
        sb2.append(size2);
        throw new IllegalArgumentException(sb2.toString());
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public void p(byte[] bArr, int i10, int i11, int i12) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Target offset < 0: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        if (i12 < 0) {
            StringBuilder sb4 = new StringBuilder(23);
            sb4.append("Length < 0: ");
            sb4.append(i12);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i13 = i10 + i12;
        if (i13 > size()) {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Source end offset < 0: ");
            sb5.append(i13);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
        int i14 = i11 + i12;
        if (i14 <= bArr.length) {
            if (i12 > 0) {
                q(bArr, i10, i11, i12);
            }
        } else {
            StringBuilder sb6 = new StringBuilder(34);
            sb6.append("Target end offset < 0: ");
            sb6.append(i14);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
    }

    protected abstract void q(byte[] bArr, int i10, int i11, int i12);

    protected abstract int r();

    protected abstract boolean s();

    public abstract int size();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract boolean x();

    protected abstract int z(int i10, int i11, int i12);

    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final byte[] f16274v = new byte[0];

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f16275q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final ArrayList f16276r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f16277s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private byte[] f16278t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f16279u;

        b(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f16275q = i10;
            this.f16276r = new ArrayList();
            this.f16278t = new byte[i10];
        }

        private byte[] a(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
            return bArr2;
        }

        private void b(int i10) {
            this.f16276r.add(new o(this.f16278t));
            int length = this.f16277s + this.f16278t.length;
            this.f16277s = length;
            this.f16278t = new byte[Math.max(this.f16275q, Math.max(i10, length >>> 1))];
            this.f16279u = 0;
        }

        private void e() {
            int i10 = this.f16279u;
            byte[] bArr = this.f16278t;
            if (i10 >= bArr.length) {
                this.f16276r.add(new o(this.f16278t));
                this.f16278t = f16274v;
            } else if (i10 > 0) {
                this.f16276r.add(new o(a(bArr, i10)));
            }
            this.f16277s += this.f16279u;
            this.f16279u = 0;
        }

        public synchronized d j() {
            e();
            return d.f(this.f16276r);
        }

        public synchronized int size() {
            return this.f16277s + this.f16279u;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i10) {
            try {
                if (this.f16279u == this.f16278t.length) {
                    b(1);
                }
                byte[] bArr = this.f16278t;
                int i11 = this.f16279u;
                this.f16279u = i11 + 1;
                bArr[i11] = (byte) i10;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i10, int i11) {
            try {
                byte[] bArr2 = this.f16278t;
                int length = bArr2.length;
                int i12 = this.f16279u;
                if (i11 <= length - i12) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.f16279u += i11;
                } else {
                    int length2 = bArr2.length - i12;
                    System.arraycopy(bArr, i10, bArr2, i12, length2);
                    int i13 = i11 - length2;
                    b(i13);
                    System.arraycopy(bArr, i10 + length2, this.f16278t, 0, i13);
                    this.f16279u = i13;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
