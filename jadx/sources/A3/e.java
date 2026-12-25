package A3;

import android.graphics.Bitmap;
import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f130u = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0000a f133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short[] f136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f139i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f140j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f141k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f142l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f143m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f144n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f145o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f146p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f147q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f148r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Boolean f149s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Bitmap.Config f150t;

    public e(a.InterfaceC0000a interfaceC0000a, c cVar, ByteBuffer byteBuffer, int i10) {
        this(interfaceC0000a);
        r(cVar, byteBuffer, i10);
    }

    private int b(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f146p + i10; i18++) {
            byte[] bArr = this.f139i;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f131a[bArr[i18] & 255];
            if (i19 != 0) {
                i13 += (i19 >> 24) & 255;
                i14 += (i19 >> 16) & 255;
                i15 += (i19 >> 8) & 255;
                i16 += i19 & 255;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f146p + i20; i21++) {
            byte[] bArr2 = this.f139i;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f131a[bArr2[i21] & 255];
            if (i22 != 0) {
                i13 += (i22 >> 24) & 255;
                i14 += (i22 >> 16) & 255;
                i15 += (i22 >> 8) & 255;
                i16 += i22 & 255;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    private void k(b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr = this.f140j;
        int i14 = bVar.f105d;
        int i15 = this.f146p;
        int i16 = i14 / i15;
        int i17 = bVar.f103b / i15;
        int i18 = bVar.f104c / i15;
        int i19 = bVar.f102a / i15;
        boolean z10 = this.f141k == 0;
        int i20 = this.f148r;
        int i21 = this.f147q;
        byte[] bArr = this.f139i;
        int[] iArr2 = this.f131a;
        Boolean bool = this.f149s;
        int i22 = 8;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1;
        while (i24 < i16) {
            int[] iArr3 = iArr;
            if (bVar.f106e) {
                if (i23 >= i16) {
                    int i26 = i25 + 1;
                    i10 = i16;
                    if (i26 == 2) {
                        i25 = i26;
                        i23 = 4;
                    } else if (i26 == 3) {
                        i25 = i26;
                        i22 = 4;
                        i23 = 2;
                    } else if (i26 != 4) {
                        i25 = i26;
                    } else {
                        i25 = i26;
                        i23 = 1;
                        i22 = 2;
                    }
                } else {
                    i10 = i16;
                }
                i11 = i23 + i22;
            } else {
                i10 = i16;
                i11 = i23;
                i23 = i24;
            }
            int i27 = i23 + i17;
            boolean z11 = i15 == 1;
            if (i27 < i21) {
                int i28 = i27 * i20;
                int i29 = i28 + i19;
                int i30 = i29 + i18;
                int i31 = i28 + i20;
                if (i31 < i30) {
                    i30 = i31;
                }
                i12 = i11;
                int i32 = i24 * i15 * bVar.f104c;
                if (z11) {
                    int i33 = i29;
                    while (i33 < i30) {
                        int i34 = i33;
                        int i35 = iArr2[bArr[i32] & 255];
                        if (i35 != 0) {
                            iArr3[i34] = i35;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i15;
                        i33 = i34 + 1;
                    }
                } else {
                    int i36 = ((i30 - i29) * i15) + i32;
                    i13 = i15;
                    int i37 = i29;
                    while (i37 < i30) {
                        int i38 = i30;
                        int iB = b(i32, i36, bVar.f104c);
                        if (iB != 0) {
                            iArr3[i37] = iB;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i13;
                        i37++;
                        i30 = i38;
                    }
                }
                i24++;
                i15 = i13;
                iArr = iArr3;
                i16 = i10;
                i23 = i12;
            } else {
                i12 = i11;
            }
            i13 = i15;
            i24++;
            i15 = i13;
            iArr = iArr3;
            i16 = i10;
            i23 = i12;
        }
        if (this.f149s == null) {
            this.f149s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    private void l(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f140j;
        int i10 = bVar2.f105d;
        int i11 = bVar2.f103b;
        int i12 = bVar2.f104c;
        int i13 = bVar2.f102a;
        boolean z10 = this.f141k == 0;
        int i14 = this.f148r;
        byte[] bArr = this.f139i;
        int[] iArr2 = this.f131a;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = bVar2.f104c * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int[] iArr3 = iArr;
                int i22 = b11 & 255;
                if (i22 != b10) {
                    int i23 = iArr2[i22];
                    if (i23 != 0) {
                        iArr3[i21] = i23;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                iArr = iArr3;
            }
            i15++;
            bVar2 = bVar;
        }
        Boolean bool = this.f149s;
        this.f149s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f149s == null && z10 && b10 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private void m(b bVar) {
        int i10;
        int i11;
        short s10;
        e eVar = this;
        if (bVar != null) {
            eVar.f134d.position(bVar.f111j);
        }
        if (bVar == null) {
            c cVar = eVar.f142l;
            i10 = cVar.f118f;
            i11 = cVar.f119g;
        } else {
            i10 = bVar.f104c;
            i11 = bVar.f105d;
        }
        int i12 = i10 * i11;
        byte[] bArr = eVar.f139i;
        if (bArr == null || bArr.length < i12) {
            eVar.f139i = eVar.f133c.b(i12);
        }
        byte[] bArr2 = eVar.f139i;
        if (eVar.f136f == null) {
            eVar.f136f = new short[4096];
        }
        short[] sArr = eVar.f136f;
        if (eVar.f137g == null) {
            eVar.f137g = new byte[4096];
        }
        byte[] bArr3 = eVar.f137g;
        if (eVar.f138h == null) {
            eVar.f138h = new byte[4097];
        }
        byte[] bArr4 = eVar.f138h;
        int iQ = eVar.q();
        int i13 = 1 << iQ;
        int i14 = i13 + 1;
        int i15 = i13 + 2;
        int i16 = iQ + 1;
        int i17 = (1 << i16) - 1;
        byte b10 = 0;
        for (int i18 = 0; i18 < i13; i18++) {
            sArr[i18] = 0;
            bArr3[i18] = (byte) i18;
        }
        byte[] bArr5 = eVar.f135e;
        int i19 = i16;
        int i20 = i15;
        int i21 = i17;
        int i22 = 0;
        int iP = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = -1;
        while (i22 < i12) {
            if (iP == 0) {
                iP = eVar.p();
                if (iP <= 0) {
                    eVar.f145o = 3;
                    break;
                }
                i23 = b10;
            }
            i25 += (bArr5[i23] & 255) << i24;
            i23++;
            iP--;
            int i30 = i24 + 8;
            i20 = i20;
            int i31 = i19;
            int i32 = i29;
            short[] sArr2 = sArr;
            int i33 = i27;
            while (true) {
                bArr3 = bArr3;
                if (i30 < i31) {
                    i27 = i33;
                    break;
                }
                int i34 = i25 & i21;
                i25 >>= i31;
                i30 -= i31;
                if (i34 == i13) {
                    i31 = i16;
                    i20 = i15;
                    i21 = i17;
                    i32 = -1;
                } else {
                    if (i34 == i14) {
                        i27 = i33;
                        break;
                    }
                    byte[] bArr6 = bArr4;
                    if (i32 == -1) {
                        bArr2[i26] = bArr3[i34];
                        i26++;
                        i22++;
                        i32 = i34;
                        i33 = i32;
                        bArr4 = bArr6;
                    } else {
                        if (i34 >= i20) {
                            bArr6[i28] = (byte) i33;
                            i28++;
                            s10 = i32;
                        } else {
                            s10 = i34;
                        }
                        while (s10 >= i13) {
                            bArr6[i28] = bArr3[s10];
                            i28++;
                            s10 = sArr2[s10];
                        }
                        int i35 = bArr3[s10] & 255;
                        byte b11 = (byte) i35;
                        bArr2[i26] = b11;
                        while (true) {
                            i26++;
                            i22++;
                            if (i28 <= 0) {
                                break;
                            }
                            i28--;
                            bArr2[i26] = bArr6[i28];
                        }
                        if (i20 < 4096) {
                            sArr2[i20] = (short) i32;
                            bArr3[i20] = b11;
                            i20++;
                            if ((i20 & i21) == 0 && i20 < 4096) {
                                i31++;
                                i21 += i20;
                            }
                        }
                        i32 = i34;
                        bArr4 = bArr6;
                        i33 = i35;
                    }
                }
            }
            i24 = i30;
            sArr = sArr2;
            bArr3 = bArr3;
            b10 = 0;
            i29 = i32;
            i19 = i31;
            eVar = this;
        }
        Arrays.fill(bArr2, i26, i12, b10);
    }

    private Bitmap o() {
        Boolean bool = this.f149s;
        Bitmap bitmapC = this.f133c.c(this.f148r, this.f147q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f150t);
        bitmapC.setHasAlpha(true);
        return bitmapC;
    }

    private int p() {
        int iQ = q();
        if (iQ <= 0) {
            return iQ;
        }
        ByteBuffer byteBuffer = this.f134d;
        byteBuffer.get(this.f135e, 0, Math.min(iQ, byteBuffer.remaining()));
        return iQ;
    }

    private int q() {
        return this.f134d.get() & 255;
    }

    private Bitmap s(b bVar, b bVar2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f140j;
        int i12 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f143m;
            if (bitmap2 != null) {
                this.f133c.a(bitmap2);
            }
            this.f143m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f108g == 3 && this.f143m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i11 = bVar2.f108g) > 0) {
            if (i11 == 2) {
                if (!bVar.f107f) {
                    c cVar = this.f142l;
                    int i13 = cVar.f124l;
                    if (bVar.f112k == null || cVar.f122j != bVar.f109h) {
                        i12 = i13;
                    }
                }
                int i14 = bVar2.f105d;
                int i15 = this.f146p;
                int i16 = i14 / i15;
                int i17 = bVar2.f103b / i15;
                int i18 = bVar2.f104c / i15;
                int i19 = bVar2.f102a / i15;
                int i20 = this.f148r;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f148r;
                }
            } else if (i11 == 3 && (bitmap = this.f143m) != null) {
                int i25 = this.f148r;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f147q);
            }
        }
        m(bVar);
        if (bVar.f106e || this.f146p != 1) {
            k(bVar);
        } else {
            l(bVar);
        }
        if (this.f144n && ((i10 = bVar.f108g) == 0 || i10 == 1)) {
            if (this.f143m == null) {
                this.f143m = o();
            }
            Bitmap bitmap3 = this.f143m;
            int i26 = this.f148r;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f147q);
        }
        Bitmap bitmapO = o();
        int i27 = this.f148r;
        bitmapO.setPixels(iArr, 0, i27, 0, 0, i27, this.f147q);
        return bitmapO;
    }

    @Override // A3.a
    public int a() {
        return this.f142l.f115c;
    }

    @Override // A3.a
    public ByteBuffer c() {
        return this.f134d;
    }

    @Override // A3.a
    public void clear() {
        this.f142l = null;
        byte[] bArr = this.f139i;
        if (bArr != null) {
            this.f133c.e(bArr);
        }
        int[] iArr = this.f140j;
        if (iArr != null) {
            this.f133c.f(iArr);
        }
        Bitmap bitmap = this.f143m;
        if (bitmap != null) {
            this.f133c.a(bitmap);
        }
        this.f143m = null;
        this.f134d = null;
        this.f149s = null;
        byte[] bArr2 = this.f135e;
        if (bArr2 != null) {
            this.f133c.e(bArr2);
        }
    }

    @Override // A3.a
    public synchronized Bitmap d() {
        try {
            if (this.f142l.f115c <= 0 || this.f141k < 0) {
                String str = f130u;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f142l.f115c + ", framePointer=" + this.f141k);
                }
                this.f145o = 1;
            }
            int i10 = this.f145o;
            if (i10 != 1 && i10 != 2) {
                this.f145o = 0;
                if (this.f135e == null) {
                    this.f135e = this.f133c.b(255);
                }
                b bVar = (b) this.f142l.f117e.get(this.f141k);
                int i11 = this.f141k - 1;
                b bVar2 = i11 >= 0 ? (b) this.f142l.f117e.get(i11) : null;
                int[] iArr = bVar.f112k;
                if (iArr == null) {
                    iArr = this.f142l.f113a;
                }
                this.f131a = iArr;
                if (iArr == null) {
                    String str2 = f130u;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f141k);
                    }
                    this.f145o = 1;
                    return null;
                }
                if (bVar.f107f) {
                    System.arraycopy(iArr, 0, this.f132b, 0, iArr.length);
                    int[] iArr2 = this.f132b;
                    this.f131a = iArr2;
                    iArr2[bVar.f109h] = 0;
                    if (bVar.f108g == 2 && this.f141k == 0) {
                        this.f149s = Boolean.TRUE;
                    }
                }
                return s(bVar, bVar2);
            }
            String str3 = f130u;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f145o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // A3.a
    public void e() {
        this.f141k = (this.f141k + 1) % this.f142l.f115c;
    }

    @Override // A3.a
    public void f(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f150t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // A3.a
    public int g() {
        int i10;
        if (this.f142l.f115c <= 0 || (i10 = this.f141k) < 0) {
            return 0;
        }
        return n(i10);
    }

    @Override // A3.a
    public void h() {
        this.f141k = -1;
    }

    @Override // A3.a
    public int i() {
        return this.f141k;
    }

    @Override // A3.a
    public int j() {
        return this.f134d.limit() + this.f139i.length + (this.f140j.length * 4);
    }

    public int n(int i10) {
        if (i10 < 0) {
            return -1;
        }
        c cVar = this.f142l;
        if (i10 < cVar.f115c) {
            return ((b) cVar.f117e.get(i10)).f110i;
        }
        return -1;
    }

    public synchronized void r(c cVar, ByteBuffer byteBuffer, int i10) {
        try {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
            int iHighestOneBit = Integer.highestOneBit(i10);
            this.f145o = 0;
            this.f142l = cVar;
            this.f141k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f134d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f134d.order(ByteOrder.LITTLE_ENDIAN);
            this.f144n = false;
            Iterator it = cVar.f117e.iterator();
            while (it.hasNext()) {
                if (((b) it.next()).f108g == 3) {
                    this.f144n = true;
                    break;
                }
            }
            this.f146p = iHighestOneBit;
            int i11 = cVar.f118f;
            this.f148r = i11 / iHighestOneBit;
            int i12 = cVar.f119g;
            this.f147q = i12 / iHighestOneBit;
            this.f139i = this.f133c.b(i11 * i12);
            this.f140j = this.f133c.d(this.f148r * this.f147q);
        } catch (Throwable th) {
            throw th;
        }
    }

    public e(a.InterfaceC0000a interfaceC0000a) {
        this.f132b = new int[IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER];
        this.f150t = Bitmap.Config.ARGB_8888;
        this.f133c = interfaceC0000a;
        this.f142l = new c();
    }
}
