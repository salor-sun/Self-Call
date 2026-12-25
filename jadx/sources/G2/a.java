package G2;

import E2.r;
import G1.AbstractC0899v;
import G1.G;
import G1.H;
import G1.InterfaceC0891m;
import G1.Y;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f6240h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f6241i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f6242j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f6243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f6244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Canvas f6245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f6246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0079a f6247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f6248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f6249g;

    /* JADX INFO: renamed from: G2.a$a, reason: collision with other inner class name */
    private static final class C0079a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f6251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f6252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f6253d;

        public C0079a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f6250a = i10;
            this.f6251b = iArr;
            this.f6252c = iArr2;
            this.f6253d = iArr3;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6256c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6257d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6258e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f6259f;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f6254a = i10;
            this.f6255b = i11;
            this.f6256c = i12;
            this.f6257d = i13;
            this.f6258e = i14;
            this.f6259f = i15;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f6261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f6262c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f6263d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f6260a = i10;
            this.f6261b = z10;
            this.f6262c = bArr;
            this.f6263d = bArr2;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray f6267d;

        public d(int i10, int i11, int i12, SparseArray sparseArray) {
            this.f6264a = i10;
            this.f6265b = i11;
            this.f6266c = i12;
            this.f6267d = sparseArray;
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6269b;

        public e(int i10, int i11) {
            this.f6268a = i10;
            this.f6269b = i11;
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f6271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6273d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6274e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f6275f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f6276g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f6277h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f6278i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f6279j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray f6280k;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, SparseArray sparseArray) {
            this.f6270a = i10;
            this.f6271b = z10;
            this.f6272c = i11;
            this.f6273d = i12;
            this.f6274e = i13;
            this.f6275f = i14;
            this.f6276g = i15;
            this.f6277h = i16;
            this.f6278i = i17;
            this.f6279j = i18;
            this.f6280k = sparseArray;
        }

        public void a(f fVar) {
            SparseArray sparseArray = fVar.f6280k;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                this.f6280k.put(sparseArray.keyAt(i10), (g) sparseArray.valueAt(i10));
            }
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6283c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6284d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6285e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f6286f;

        public g(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f6281a = i10;
            this.f6282b = i11;
            this.f6283c = i12;
            this.f6284d = i13;
            this.f6285e = i14;
            this.f6286f = i15;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray f6289c = new SparseArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray f6290d = new SparseArray();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray f6291e = new SparseArray();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray f6292f = new SparseArray();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray f6293g = new SparseArray();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f6294h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f6295i;

        public h(int i10, int i11) {
            this.f6287a = i10;
            this.f6288b = i11;
        }

        public void a() {
            this.f6289c.clear();
            this.f6290d.clear();
            this.f6291e.clear();
            this.f6292f.clear();
            this.f6293g.clear();
            this.f6294h = null;
            this.f6295i = null;
        }
    }

    public a(List list) {
        H h10 = new H((byte[]) list.get(0));
        int iU = h10.U();
        int iU2 = h10.U();
        Paint paint = new Paint();
        this.f6243a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f6244b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f6245c = new Canvas();
        this.f6246d = new b(719, 575, 0, 719, 0, 575);
        this.f6247e = new C0079a(0, e(), f(), g());
        this.f6248f = new h(iU, iU2);
    }

    private static byte[] d(int i10, int i11, G g10) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) g10.h(i11);
        }
        return bArr;
    }

    private static int[] e() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] f() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = h(255, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = h(255, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] g() {
        int[] iArr = new int[IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER];
        iArr[0] = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (i10 < 8) {
                iArr[i10] = h(63, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) == 0 ? 0 : 255);
            } else {
                int i11 = i10 & 136;
                if (i11 == 0) {
                    iArr[i10] = h(255, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 8) {
                    iArr[i10] = h(127, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 128) {
                    iArr[i10] = h(255, ((i10 & 1) != 0 ? 43 : 0) + 127 + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + 127 + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + 127 + ((i10 & 64) == 0 ? 0 : 85));
                } else if (i11 == 136) {
                    iArr[i10] = h(255, ((i10 & 1) != 0 ? 43 : 0) + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + ((i10 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int h(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    private static int i(G g10, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iH;
        int iH2;
        boolean z10 = false;
        while (true) {
            int iH3 = g10.h(2);
            if (iH3 != 0) {
                z10 = z10;
                i12 = 1;
            } else {
                if (g10.g()) {
                    iH = g10.h(3) + 3;
                    iH2 = g10.h(2);
                } else {
                    if (g10.g()) {
                        i12 = 1;
                    } else {
                        int iH4 = g10.h(2);
                        if (iH4 == 0) {
                            z10 = true;
                        } else if (iH4 == 1) {
                            i12 = 2;
                        } else if (iH4 == 2) {
                            iH = g10.h(4) + 12;
                            iH2 = g10.h(2);
                        } else if (iH4 != 3) {
                            z10 = z10;
                        } else {
                            iH = g10.h(8) + 29;
                            iH2 = g10.h(2);
                        }
                        iH3 = 0;
                        i12 = 0;
                    }
                    iH3 = 0;
                }
                z10 = z10;
                i12 = iH;
                iH3 = iH2;
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z10 = z10;
        }
    }

    private static int j(G g10, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iH;
        int iH2;
        boolean z10 = false;
        while (true) {
            int iH3 = g10.h(4);
            if (iH3 != 0) {
                z10 = z10;
                i12 = 1;
            } else if (g10.g()) {
                if (g10.g()) {
                    int iH4 = g10.h(2);
                    if (iH4 == 0) {
                        i12 = 1;
                        iH3 = 0;
                    } else if (iH4 == 1) {
                        iH3 = 0;
                        i12 = 2;
                        z10 = z10;
                    } else if (iH4 == 2) {
                        iH = g10.h(4) + 9;
                        iH2 = g10.h(4);
                    } else if (iH4 != 3) {
                        z10 = z10;
                        iH3 = 0;
                        i12 = 0;
                    } else {
                        iH = g10.h(8) + 25;
                        iH2 = g10.h(4);
                    }
                } else {
                    iH = g10.h(2) + 4;
                    iH2 = g10.h(4);
                }
                z10 = z10;
                i12 = iH;
                iH3 = iH2;
            } else {
                int iH5 = g10.h(3);
                if (iH5 != 0) {
                    i12 = iH5 + 2;
                    iH3 = 0;
                } else {
                    z10 = true;
                    iH3 = 0;
                    i12 = 0;
                }
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z10 = z10;
        }
    }

    private static int k(G g10, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int iH;
        boolean z11 = false;
        while (true) {
            int iH2 = g10.h(8);
            if (iH2 != 0) {
                z10 = z11;
                iH = 1;
            } else if (g10.g()) {
                z10 = z11;
                iH = g10.h(7);
                iH2 = g10.h(8);
            } else {
                int iH3 = g10.h(7);
                if (iH3 != 0) {
                    z10 = z11;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    z10 = true;
                    iH2 = 0;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (bArr != null) {
                    iH2 = bArr[iH2];
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i10, i11, i10 + iH, 1 + i11, paint);
            }
            i10 += iH;
            if (z10) {
                return i10;
            }
            z11 = z10;
        }
    }

    private static void l(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        G g10 = new G(bArr);
        byte[] bArrD = null;
        byte[] bArrD2 = null;
        int i13 = i11;
        int i14 = i12;
        byte[] bArrD3 = null;
        while (g10.b() != 0) {
            int iH = g10.h(8);
            if (iH != 240) {
                switch (iH) {
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        if (i10 != 3) {
                            if (i10 == 2) {
                                bArr3 = bArrD2 == null ? f6240h : bArrD2;
                            } else {
                                bArr2 = null;
                            }
                            i13 = i(g10, iArr2, bArr2, i13, i14, paint2, canvas2);
                            g10.c();
                        } else {
                            bArr3 = bArrD3 == null ? f6241i : bArrD3;
                        }
                        bArr2 = bArr3;
                        i13 = i(g10, iArr2, bArr2, i13, i14, paint2, canvas2);
                        g10.c();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        paint2 = paint3;
                        i13 = j(g10, iArr2, i10 == 3 ? bArrD == null ? f6242j : bArrD : null, i13, i14, paint2, canvas2);
                        g10.c();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        i13 = k(g10, iArr2, null, i13, i14, paint2, canvas2);
                        break;
                    default:
                        switch (iH) {
                            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                                bArrD2 = d(4, 4, g10);
                                break;
                            case 33:
                                bArrD3 = d(4, 8, g10);
                                break;
                            case 34:
                                bArrD = d(16, 8, g10);
                                break;
                        }
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        break;
                }
            } else {
                iArr2 = iArr;
                paint2 = paint;
                canvas2 = canvas;
                i14 += 2;
                i13 = i11;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    private static void m(c cVar, C0079a c0079a, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i10 == 3) {
            iArr = c0079a.f6253d;
        } else {
            iArr = i10 == 2 ? c0079a.f6252c : c0079a.f6251b;
        }
        int[] iArr2 = iArr;
        l(cVar.f6262c, iArr2, i10, i11, i12, paint, canvas);
        l(cVar.f6263d, iArr2, i10, i11, i12 + 1, paint, canvas);
    }

    private E2.d n(G g10) {
        int i10;
        while (g10.b() >= 48 && g10.h(8) == 15) {
            t(g10, this.f6248f);
        }
        h hVar = this.f6248f;
        d dVar = hVar.f6295i;
        if (dVar == null) {
            return new E2.d(AbstractC1937u.F(), -9223372036854775807L, -9223372036854775807L);
        }
        b bVar = hVar.f6294h;
        if (bVar == null) {
            bVar = this.f6246d;
        }
        Bitmap bitmap = this.f6249g;
        if (bitmap == null || bVar.f6254a + 1 != bitmap.getWidth() || bVar.f6255b + 1 != this.f6249g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f6254a + 1, bVar.f6255b + 1, Bitmap.Config.ARGB_8888);
            this.f6249g = bitmapCreateBitmap;
            this.f6245c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = dVar.f6267d;
        int i11 = 0;
        while (i11 < sparseArray.size()) {
            this.f6245c.save();
            e eVar = (e) sparseArray.valueAt(i11);
            f fVar = (f) this.f6248f.f6289c.get(sparseArray.keyAt(i11));
            int i12 = eVar.f6268a + bVar.f6256c;
            int i13 = eVar.f6269b + bVar.f6258e;
            this.f6245c.clipRect(i12, i13, Math.min(fVar.f6272c + i12, bVar.f6257d), Math.min(fVar.f6273d + i13, bVar.f6259f));
            C0079a c0079a = (C0079a) this.f6248f.f6290d.get(fVar.f6276g);
            if (c0079a == null && (c0079a = (C0079a) this.f6248f.f6292f.get(fVar.f6276g)) == null) {
                c0079a = this.f6247e;
            }
            C0079a c0079a2 = c0079a;
            SparseArray sparseArray2 = fVar.f6280k;
            int i14 = 0;
            while (i14 < sparseArray2.size()) {
                int iKeyAt = sparseArray2.keyAt(i14);
                g gVar = (g) sparseArray2.valueAt(i14);
                c cVar = (c) this.f6248f.f6291e.get(iKeyAt);
                if (cVar == null) {
                    cVar = (c) this.f6248f.f6293g.get(iKeyAt);
                }
                if (cVar != null) {
                    m(cVar, c0079a2, fVar.f6275f, gVar.f6283c + i12, gVar.f6284d + i13, cVar.f6261b ? null : this.f6243a, this.f6245c);
                }
                i14++;
                sparseArray = sparseArray;
            }
            SparseArray sparseArray3 = sparseArray;
            if (fVar.f6271b) {
                int i15 = fVar.f6275f;
                if (i15 == 3) {
                    i10 = c0079a2.f6253d[fVar.f6277h];
                } else {
                    i10 = i15 == 2 ? c0079a2.f6252c[fVar.f6278i] : c0079a2.f6251b[fVar.f6279j];
                }
                this.f6244b.setColor(i10);
                this.f6245c.drawRect(i12, i13, fVar.f6272c + i12, fVar.f6273d + i13, this.f6244b);
            }
            arrayList.add(new F1.a.b().f(Bitmap.createBitmap(this.f6249g, i12, i13, fVar.f6272c, fVar.f6273d)).k(i12 / bVar.f6254a).l(0).h(i13 / bVar.f6255b, 0).i(0).n(fVar.f6272c / bVar.f6254a).g(fVar.f6273d / bVar.f6255b).a());
            this.f6245c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f6245c.restore();
            i11++;
            sparseArray = sparseArray3;
        }
        return new E2.d(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    private static C0079a o(G g10, int i10) {
        int[] iArr;
        int iH;
        int i11;
        int iH2;
        int iH3;
        int iH4;
        int i12 = 8;
        int iH5 = g10.h(8);
        g10.r(8);
        int i13 = 2;
        int i14 = i10 - 2;
        int[] iArrE = e();
        int[] iArrF = f();
        int[] iArrG = g();
        while (i14 > 0) {
            int iH6 = g10.h(i12);
            int iH7 = g10.h(i12);
            if ((iH7 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                iArr = iArrE;
            } else {
                iArr = (iH7 & 64) != 0 ? iArrF : iArrG;
            }
            if ((iH7 & 1) != 0) {
                iH3 = g10.h(i12);
                iH4 = g10.h(i12);
                iH = g10.h(i12);
                iH2 = g10.h(i12);
                i11 = i14 - 6;
            } else {
                int iH8 = g10.h(6) << i13;
                int iH9 = g10.h(4) << 4;
                iH = g10.h(4) << 4;
                i11 = i14 - 4;
                iH2 = g10.h(i13) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH2 = 255;
                iH4 = 0;
                iH = 0;
            }
            double d10 = iH3;
            double d11 = iH4 - 128;
            double d12 = iH - 128;
            iArr[iH6] = h((byte) (255 - (iH2 & 255)), Y.r((int) (d10 + (1.402d * d11)), 0, 255), Y.r((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255), Y.r((int) (d10 + (d12 * 1.772d)), 0, 255));
            i14 = i11;
            iH5 = iH5;
            i12 = 8;
            i13 = 2;
        }
        return new C0079a(iH5, iArrE, iArrF, iArrG);
    }

    private static b p(G g10) {
        int i10;
        int i11;
        int i12;
        int iH;
        g10.r(4);
        boolean zG = g10.g();
        g10.r(3);
        int iH2 = g10.h(16);
        int iH3 = g10.h(16);
        if (zG) {
            int iH4 = g10.h(16);
            int iH5 = g10.h(16);
            int iH6 = g10.h(16);
            iH = g10.h(16);
            i12 = iH5;
            i11 = iH6;
            i10 = iH4;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = iH2;
            iH = iH3;
        }
        return new b(iH2, iH3, i10, i12, i11, iH);
    }

    private static c q(G g10) {
        byte[] bArr;
        int iH = g10.h(16);
        g10.r(4);
        int iH2 = g10.h(2);
        boolean zG = g10.g();
        g10.r(1);
        byte[] bArr2 = Y.f6145f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = g10.h(16);
                int iH4 = g10.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    g10.k(bArr2, 0, iH3);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    g10.k(bArr, 0, iH4);
                }
            }
            return new c(iH, zG, bArr2, bArr);
        }
        g10.r(g10.h(8) * 16);
        bArr = bArr2;
        return new c(iH, zG, bArr2, bArr);
    }

    private static d r(G g10, int i10) {
        int iH = g10.h(8);
        int iH2 = g10.h(4);
        int iH3 = g10.h(2);
        g10.r(2);
        int i11 = i10 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int iH4 = g10.h(8);
            g10.r(8);
            i11 -= 6;
            sparseArray.put(iH4, new e(g10.h(16), g10.h(16)));
        }
        return new d(iH, iH2, iH3, sparseArray);
    }

    private static f s(G g10, int i10) {
        int i11;
        int iH;
        int iH2;
        char c10;
        int iH3 = g10.h(8);
        int i12 = 4;
        g10.r(4);
        boolean zG = g10.g();
        g10.r(3);
        int i13 = 16;
        int iH4 = g10.h(16);
        int iH5 = g10.h(16);
        int iH6 = g10.h(3);
        int iH7 = g10.h(3);
        int i14 = 2;
        g10.r(2);
        int iH8 = g10.h(8);
        int iH9 = g10.h(8);
        int iH10 = g10.h(4);
        int iH11 = g10.h(2);
        g10.r(2);
        int i15 = i10 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i15 > 0) {
            int iH12 = g10.h(i13);
            int iH13 = g10.h(i14);
            int iH14 = g10.h(i14);
            int iH15 = g10.h(12);
            g10.r(i12);
            int iH16 = g10.h(12);
            int i16 = i15 - 6;
            if (iH13 != 1) {
                i11 = 2;
                if (iH13 != 2) {
                    iH2 = 0;
                    iH = 0;
                    i15 = i16;
                    c10 = '\b';
                }
                sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
                i13 = 16;
                i14 = i11;
                i12 = 4;
            } else {
                i11 = 2;
            }
            c10 = '\b';
            i15 -= 8;
            iH2 = g10.h(8);
            iH = g10.h(8);
            sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
            i13 = 16;
            i14 = i11;
            i12 = 4;
        }
        return new f(iH3, zG, iH4, iH5, iH6, iH7, iH8, iH9, iH10, iH11, sparseArray);
    }

    private static void t(G g10, h hVar) {
        f fVar;
        int iH = g10.h(8);
        int iH2 = g10.h(16);
        int iH3 = g10.h(16);
        int iD = g10.d() + iH3;
        if (iH3 * 8 > g10.b()) {
            AbstractC0899v.i("DvbParser", "Data field length exceeds limit");
            g10.r(g10.b());
            return;
        }
        switch (iH) {
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                if (iH2 == hVar.f6287a) {
                    d dVar = hVar.f6295i;
                    d dVarR = r(g10, iH3);
                    if (dVarR.f6266c != 0) {
                        hVar.f6295i = dVarR;
                        hVar.f6289c.clear();
                        hVar.f6290d.clear();
                        hVar.f6291e.clear();
                    } else if (dVar != null && dVar.f6265b != dVarR.f6265b) {
                        hVar.f6295i = dVarR;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f6295i;
                if (iH2 == hVar.f6287a && dVar2 != null) {
                    f fVarS = s(g10, iH3);
                    if (dVar2.f6266c == 0 && (fVar = (f) hVar.f6289c.get(fVarS.f6270a)) != null) {
                        fVarS.a(fVar);
                    }
                    hVar.f6289c.put(fVarS.f6270a, fVarS);
                }
                break;
            case 18:
                if (iH2 == hVar.f6287a) {
                    C0079a c0079aO = o(g10, iH3);
                    hVar.f6290d.put(c0079aO.f6250a, c0079aO);
                } else if (iH2 == hVar.f6288b) {
                    C0079a c0079aO2 = o(g10, iH3);
                    hVar.f6292f.put(c0079aO2.f6250a, c0079aO2);
                }
                break;
            case 19:
                if (iH2 == hVar.f6287a) {
                    c cVarQ = q(g10);
                    hVar.f6291e.put(cVarQ.f6260a, cVarQ);
                } else if (iH2 == hVar.f6288b) {
                    c cVarQ2 = q(g10);
                    hVar.f6293g.put(cVarQ2.f6260a, cVarQ2);
                }
                break;
            case 20:
                if (iH2 == hVar.f6287a) {
                    hVar.f6294h = p(g10);
                }
                break;
        }
        g10.s(iD - g10.d());
    }

    @Override // E2.r
    public int b() {
        return 2;
    }

    @Override // E2.r
    public void c(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC0891m interfaceC0891m) {
        G g10 = new G(bArr, i11 + i10);
        g10.p(i10);
        interfaceC0891m.accept(n(g10));
    }

    @Override // E2.r
    public void reset() {
        this.f6248f.a();
    }
}
