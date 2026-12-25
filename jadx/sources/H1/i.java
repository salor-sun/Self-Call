package H1;

import G1.AbstractC0879a;
import G1.G;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f6628a;

        private b(e eVar, d dVar) throws c {
            int i10 = dVar.f6629a;
            AbstractC0879a.a(i10 == 6 || i10 == 3);
            byte[] bArr = new byte[Math.min(4, dVar.f6630b.remaining())];
            dVar.f6630b.asReadOnlyBuffer().get(bArr);
            G g10 = new G(bArr);
            i.f(eVar.f6631a);
            if (g10.g()) {
                this.f6628a = false;
                return;
            }
            int iH = g10.h(2);
            boolean zG = g10.g();
            i.f(eVar.f6632b);
            if (!zG) {
                this.f6628a = true;
                return;
            }
            boolean zG2 = (iH == 3 || iH == 0) ? true : g10.g();
            g10.q();
            i.f(!eVar.f6634d);
            if (g10.g()) {
                i.f(!eVar.f6635e);
                g10.q();
            }
            i.f(eVar.f6633c);
            if (iH != 3) {
                g10.q();
            }
            g10.r(eVar.f6636f);
            if (iH != 2 && iH != 0 && !zG2) {
                g10.r(3);
            }
            this.f6628a = ((iH == 3 || iH == 0) ? 255 : g10.h(8)) != 0;
        }

        public static b b(e eVar, d dVar) {
            try {
                return new b(eVar, dVar);
            } catch (c unused) {
                return null;
            }
        }

        public boolean a() {
            return this.f6628a;
        }
    }

    private static class c extends Exception {
        private c() {
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ByteBuffer f6630b;

        private d(int i10, ByteBuffer byteBuffer) {
            this.f6629a = i10;
            this.f6630b = byteBuffer;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f6631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f6632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f6633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f6634d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f6635e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f6636f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f6637g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f6638h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f6639i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f6640j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f6641k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f6642l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f6643m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final boolean f6644n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f6645o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f6646p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f6647q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final byte f6648r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final byte f6649s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final byte f6650t;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        private e(d dVar) {
            int iH;
            int iH2;
            boolean zG;
            ?? r10;
            AbstractC0879a.a(dVar.f6629a == 1);
            byte[] bArr = new byte[dVar.f6630b.remaining()];
            dVar.f6630b.asReadOnlyBuffer().get(bArr);
            G g10 = new G(bArr);
            this.f6637g = g10.h(3);
            g10.q();
            boolean zG2 = g10.g();
            this.f6631a = zG2;
            if (zG2) {
                iH2 = g10.h(5);
                this.f6632b = false;
                this.f6640j = false;
                r10 = 0;
                iH = 0;
            } else {
                if (g10.g()) {
                    b(g10);
                    boolean zG3 = g10.g();
                    this.f6632b = zG3;
                    if (zG3) {
                        g10.r(47);
                    }
                } else {
                    this.f6632b = false;
                }
                this.f6640j = g10.g();
                int iH3 = g10.h(5);
                int iH4 = 0;
                int i10 = 0;
                boolean z10 = false;
                iH = 0;
                while (i10 <= iH3) {
                    g10.r(12);
                    if (i10 == 0) {
                        iH4 = g10.h(5);
                        zG = z10;
                        if (iH4 > 7) {
                            zG = g10.g();
                        }
                    } else {
                        zG = z10;
                        if (g10.h(5) > 7) {
                            g10.q();
                            zG = z10;
                        }
                    }
                    if (this.f6632b) {
                        g10.q();
                    }
                    if (this.f6640j && g10.g()) {
                        if (i10 == 0) {
                            iH = g10.h(4);
                        } else {
                            g10.r(4);
                        }
                    }
                    i10++;
                    z10 = zG;
                }
                iH2 = iH4;
                r10 = z10;
            }
            int iH5 = g10.h(4);
            int iH6 = g10.h(4);
            g10.r(iH5 + 1);
            g10.r(iH6 + 1);
            if (this.f6631a) {
                this.f6633c = false;
            } else {
                this.f6633c = g10.g();
            }
            if (this.f6633c) {
                g10.r(4);
                g10.r(3);
            }
            g10.r(3);
            if (this.f6631a) {
                this.f6635e = true;
                this.f6634d = true;
                this.f6636f = 0;
            } else {
                g10.r(4);
                boolean zG4 = g10.g();
                if (zG4) {
                    g10.r(2);
                }
                if (g10.g()) {
                    this.f6634d = true;
                } else {
                    this.f6634d = g10.g();
                }
                if (!this.f6634d || g10.g()) {
                    this.f6635e = true;
                } else {
                    this.f6635e = g10.g();
                }
                if (zG4) {
                    this.f6636f = g10.h(3) + 1;
                } else {
                    this.f6636f = 0;
                }
            }
            this.f6638h = iH2;
            this.f6639i = r10;
            this.f6641k = iH;
            g10.r(3);
            boolean zG5 = g10.g();
            this.f6642l = zG5;
            if (this.f6637g == 2 && zG5) {
                this.f6643m = g10.g();
            } else {
                this.f6643m = false;
            }
            if (this.f6637g != 1) {
                this.f6644n = g10.g();
            } else {
                this.f6644n = false;
            }
            if (g10.g()) {
                this.f6648r = (byte) g10.h(8);
                this.f6649s = (byte) g10.h(8);
                this.f6650t = (byte) g10.h(8);
            } else {
                this.f6648r = (byte) 0;
                this.f6649s = (byte) 0;
                this.f6650t = (byte) 0;
            }
            if (this.f6644n) {
                g10.q();
                this.f6645o = false;
                this.f6646p = false;
                this.f6647q = 0;
            } else if (this.f6648r == 1 && this.f6649s == 13 && this.f6650t == 0) {
                this.f6645o = false;
                this.f6646p = false;
                this.f6647q = 0;
            } else {
                g10.q();
                int i11 = this.f6637g;
                if (i11 == 0) {
                    this.f6645o = true;
                    this.f6646p = true;
                } else if (i11 == 1) {
                    this.f6645o = false;
                    this.f6646p = false;
                } else if (this.f6643m) {
                    boolean zG6 = g10.g();
                    this.f6645o = zG6;
                    if (zG6) {
                        this.f6646p = g10.g();
                    } else {
                        this.f6646p = false;
                    }
                } else {
                    this.f6645o = true;
                    this.f6646p = false;
                }
                if (this.f6645o && this.f6646p) {
                    this.f6647q = g10.h(2);
                } else {
                    this.f6647q = 0;
                }
            }
            g10.q();
        }

        public static e a(d dVar) {
            try {
                return new e(dVar);
            } catch (c unused) {
                return null;
            }
        }

        private static void b(G g10) {
            g10.r(64);
            if (g10.g()) {
                i.d(g10);
            }
        }
    }

    private static int c(ByteBuffer byteBuffer) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            byte b10 = byteBuffer.get();
            i10 |= (b10 & 127) << (i11 * 7);
            if ((b10 & 128) == 0) {
                return i10;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(G g10) {
        int i10 = 0;
        while (!g10.g()) {
            i10++;
        }
        if (i10 < 32) {
            g10.r(i10);
        }
    }

    public static List e(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            byte b10 = byteBufferAsReadOnlyBuffer.get();
            int i10 = (b10 >> 3) & 15;
            if (((b10 >> 2) & 1) != 0) {
                byteBufferAsReadOnlyBuffer.get();
            }
            int iC = ((b10 >> 1) & 1) != 0 ? c(byteBufferAsReadOnlyBuffer) : byteBufferAsReadOnlyBuffer.remaining();
            ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
            byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iC);
            arrayList.add(new d(i10, byteBufferDuplicate));
            byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iC);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(boolean z10) throws c {
        if (z10) {
            throw new c();
        }
    }
}
