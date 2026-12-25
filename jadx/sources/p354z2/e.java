package p354z2;

import D1.AbstractC0728j;
import D1.C0729k;
import D1.C0734p;
import D1.C0739v;
import D1.I;
import D1.J;
import E2.s;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.C0900w;
import G1.H;
import G1.Y;
import H1.h;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p023b8.AbstractC1937u;
import p102h2.AbstractC2457a;
import p102h2.C;
import p102h2.C2460d;
import p102h2.C2463g;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.O;
import p102h2.P;
import p102h2.r;
import p102h2.u;

/* JADX INFO: loaded from: classes.dex */
public class e implements InterfaceC2472p {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final u f45878f0 = new u() { // from class: z2.d
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return e.c();
        }
    };

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final byte[] f45879g0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final byte[] f45880h0 = Y.y0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final byte[] f45881i0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final byte[] f45882j0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final UUID f45883k0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final Map f45884l0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f45885A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f45886B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f45887C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f45888D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f45889E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private C0900w f45890F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private C0900w f45891G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f45892H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f45893I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f45894J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f45895K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f45896L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f45897M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f45898N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int[] f45899O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f45900P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f45901Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f45902R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f45903S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f45904T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long f45905U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f45906V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f45907W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f45908X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f45909Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f45910Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p354z2.c f45911a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f45912a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f45913b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f45914b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f45915c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private byte f45916c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f45917d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f45918d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f45919e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private r f45920e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final E2.r.a f45921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final H f45922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final H f45923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final H f45924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final H f45925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final H f45926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final H f45927l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final H f45928m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final H f45929n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final H f45930o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final H f45931p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ByteBuffer f45932q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f45933r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f45934s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f45935t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f45936u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f45937v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f45938w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private c f45939x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f45940y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f45941z;

    private final class b implements p354z2.b {
        private b() {
        }

        @Override // p354z2.b
        public void a(int i10) throws J {
            e.this.r(i10);
        }

        @Override // p354z2.b
        public void b(int i10, double d10) {
            e.this.u(i10, d10);
        }

        @Override // p354z2.b
        public void c(int i10, int i11, InterfaceC2473q interfaceC2473q) throws J {
            e.this.o(i10, i11, interfaceC2473q);
        }

        @Override // p354z2.b
        public void d(int i10, long j10) throws J {
            e.this.A(i10, j10);
        }

        @Override // p354z2.b
        public int e(int i10) {
            return e.this.x(i10);
        }

        @Override // p354z2.b
        public boolean f(int i10) {
            return e.this.C(i10);
        }

        @Override // p354z2.b
        public void g(int i10, String str) throws J {
            e.this.J(i10, str);
        }

        @Override // p354z2.b
        public void h(int i10, long j10, long j11) throws J {
            e.this.I(i10, j10, j11);
        }
    }

    protected static final class c {

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public byte[] f45958P;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public P f45964V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public boolean f45965W;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public O f45968Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f45969a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f45970a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f45971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f45972c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f45973d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f45974e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f45975f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f45976g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f45977h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f45978i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte[] f45979j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public O.a f45980k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public byte[] f45981l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public C0734p f45982m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f45983n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f45984o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f45985p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f45986q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f45987r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f45988s = 0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f45989t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f45990u = 0.0f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f45991v = 0.0f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public float f45992w = 0.0f;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public byte[] f45993x = null;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f45994y = -1;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f45995z = false;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f45943A = -1;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f45944B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f45945C = -1;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f45946D = 1000;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public int f45947E = 200;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public float f45948F = -1.0f;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public float f45949G = -1.0f;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public float f45950H = -1.0f;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public float f45951I = -1.0f;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public float f45952J = -1.0f;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public float f45953K = -1.0f;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public float f45954L = -1.0f;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public float f45955M = -1.0f;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public float f45956N = -1.0f;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public float f45957O = -1.0f;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f45959Q = 1;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f45960R = -1;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f45961S = 8000;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public long f45962T = 0;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public long f45963U = 0;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public boolean f45966X = true;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        private String f45967Y = "eng";

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            AbstractC0879a.e(this.f45968Z);
        }

        private byte[] g(String str) throws J {
            byte[] bArr = this.f45981l;
            if (bArr != null) {
                return bArr;
            }
            throw J.a("Missing CodecPrivate for codec " + str, null);
        }

        private byte[] h() {
            if (this.f45948F == -1.0f || this.f45949G == -1.0f || this.f45950H == -1.0f || this.f45951I == -1.0f || this.f45952J == -1.0f || this.f45953K == -1.0f || this.f45954L == -1.0f || this.f45955M == -1.0f || this.f45956N == -1.0f || this.f45957O == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f45948F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f45949G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f45950H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f45951I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f45952J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f45953K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f45954L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f45955M * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f45956N + 0.5f));
            byteBufferOrder.putShort((short) (this.f45957O + 0.5f));
            byteBufferOrder.putShort((short) this.f45946D);
            byteBufferOrder.putShort((short) this.f45947E);
            return bArr;
        }

        private static Pair k(H h10) throws J {
            try {
                h10.c0(16);
                long jC = h10.C();
                if (jC == 1482049860) {
                    return new Pair("video/divx", null);
                }
                if (jC == 859189832) {
                    return new Pair("video/3gpp", null);
                }
                if (jC != 826496599) {
                    AbstractC0899v.i("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair("video/x-unknown", null);
                }
                byte[] bArrF = h10.f();
                for (int iG = h10.g() + 20; iG < bArrF.length - 4; iG++) {
                    if (bArrF[iG] == 0 && bArrF[iG + 1] == 0 && bArrF[iG + 2] == 1 && bArrF[iG + 3] == 15) {
                        return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrF, iG, bArrF.length)));
                    }
                }
                throw J.a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw J.a("Error parsing FourCC private data", null);
            }
        }

        private static boolean l(H h10) throws J {
            try {
                int iE = h10.E();
                if (iE == 1) {
                    return true;
                }
                if (iE == 65534) {
                    h10.b0(24);
                    if (h10.F() == e.f45883k0.getMostSignificantBits() && h10.F() == e.f45883k0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw J.a("Error parsing MS/ACM codec private", null);
            }
        }

        private static List m(byte[] bArr) throws J {
            int i10;
            int i11;
            try {
                if (bArr[0] != 2) {
                    throw J.a("Error parsing vorbis codec private", null);
                }
                int i12 = 0;
                int i13 = 1;
                while (true) {
                    i10 = bArr[i13];
                    if ((i10 & 255) != 255) {
                        break;
                    }
                    i12 += 255;
                    i13++;
                }
                int i14 = i13 + 1;
                int i15 = i12 + (i10 & 255);
                int i16 = 0;
                while (true) {
                    i11 = bArr[i14];
                    if ((i11 & 255) != 255) {
                        break;
                    }
                    i16 += 255;
                    i14++;
                }
                int i17 = i14 + 1;
                int i18 = i16 + (i11 & 255);
                if (bArr[i17] != 1) {
                    throw J.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i17, bArr2, 0, i15);
                int i19 = i17 + i15;
                if (bArr[i19] != 3) {
                    throw J.a("Error parsing vorbis codec private", null);
                }
                int i20 = i19 + i18;
                if (bArr[i20] != 5) {
                    throw J.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i20];
                System.arraycopy(bArr, i20, bArr3, 0, bArr.length - i20);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw J.a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean o(boolean z10) {
            if ("A_OPUS".equals(this.f45972c)) {
                return z10;
            }
            return this.f45976g > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:225:0x0458  */
        /* JADX WARN: Code duplicated, block: B:230:0x0471  */
        /* JADX WARN: Code duplicated, block: B:231:0x0473  */
        /* JADX WARN: Code duplicated, block: B:234:0x0480  */
        /* JADX WARN: Code duplicated, block: B:235:0x0492  */
        /* JADX WARN: Code duplicated, block: B:237:0x0498  */
        /* JADX WARN: Code duplicated, block: B:239:0x049c  */
        /* JADX WARN: Code duplicated, block: B:241:0x04a1  */
        /* JADX WARN: Code duplicated, block: B:244:0x04a9  */
        /* JADX WARN: Code duplicated, block: B:246:0x04ae  */
        /* JADX WARN: Code duplicated, block: B:249:0x04b3  */
        /* JADX WARN: Code duplicated, block: B:252:0x04c1  */
        /* JADX WARN: Code duplicated, block: B:255:0x04c7  */
        /* JADX WARN: Code duplicated, block: B:258:0x04fa  */
        /* JADX WARN: Code duplicated, block: B:263:0x051a  */
        /* JADX WARN: Code duplicated, block: B:269:0x0533  */
        /* JADX WARN: Code duplicated, block: B:270:0x0535  */
        /* JADX WARN: Code duplicated, block: B:272:0x053f  */
        /* JADX WARN: Code duplicated, block: B:273:0x0542  */
        /* JADX WARN: Code duplicated, block: B:275:0x054c  */
        /* JADX WARN: Code duplicated, block: B:281:0x0564  */
        /* JADX WARN: Code duplicated, block: B:283:0x058b  */
        /* JADX WARN: Code duplicated, block: B:285:0x0591  */
        /* JADX WARN: Code duplicated, block: B:301:0x05bc  */
        /* JADX WARN: Code duplicated, block: B:306:0x05d7  */
        /* JADX WARN: Code duplicated, block: B:307:0x05da  */
        /* JADX WARN: Code duplicated, block: B:4:0x0015  */
        public void i(r rVar, int i10) throws J {
            byte b10;
            List listSingletonList;
            String str;
            int i11;
            int i12;
            List list;
            String str2;
            String str3;
            int i13;
            C0739v.b bVar;
            int i14;
            int iIntValue;
            int i15;
            float f10;
            int i16;
            int i17;
            int i18;
            String str4;
            H1.a aVarA;
            String str5 = this.f45972c;
            str5.getClass();
            switch (str5) {
                case "V_MPEG4/ISO/AP":
                    b10 = 0;
                    break;
                case "V_MPEG4/ISO/SP":
                    b10 = 1;
                    break;
                case "A_MS/ACM":
                    b10 = 2;
                    break;
                case "A_TRUEHD":
                    b10 = 3;
                    break;
                case "A_VORBIS":
                    b10 = 4;
                    break;
                case "A_MPEG/L2":
                    b10 = 5;
                    break;
                case "A_MPEG/L3":
                    b10 = 6;
                    break;
                case "V_MS/VFW/FOURCC":
                    b10 = 7;
                    break;
                case "S_DVBSUB":
                    b10 = 8;
                    break;
                case "V_MPEG4/ISO/ASP":
                    b10 = 9;
                    break;
                case "V_MPEG4/ISO/AVC":
                    b10 = 10;
                    break;
                case "S_VOBSUB":
                    b10 = 11;
                    break;
                case "A_DTS/LOSSLESS":
                    b10 = 12;
                    break;
                case "A_AAC":
                    b10 = 13;
                    break;
                case "A_AC3":
                    b10 = 14;
                    break;
                case "A_DTS":
                    b10 = 15;
                    break;
                case "V_AV1":
                    b10 = 16;
                    break;
                case "V_VP8":
                    b10 = 17;
                    break;
                case "V_VP9":
                    b10 = 18;
                    break;
                case "S_HDMV/PGS":
                    b10 = 19;
                    break;
                case "V_THEORA":
                    b10 = 20;
                    break;
                case "A_DTS/EXPRESS":
                    b10 = 21;
                    break;
                case "A_PCM/FLOAT/IEEE":
                    b10 = 22;
                    break;
                case "A_PCM/INT/BIG":
                    b10 = 23;
                    break;
                case "A_PCM/INT/LIT":
                    b10 = 24;
                    break;
                case "S_TEXT/ASS":
                    b10 = 25;
                    break;
                case "S_TEXT/SSA":
                    b10 = 26;
                    break;
                case "V_MPEGH/ISO/HEVC":
                    b10 = 27;
                    break;
                case "S_TEXT/WEBVTT":
                    b10 = 28;
                    break;
                case "S_TEXT/UTF8":
                    b10 = 29;
                    break;
                case "V_MPEG2":
                    b10 = 30;
                    break;
                case "A_EAC3":
                    b10 = 31;
                    break;
                case "A_FLAC":
                    b10 = 32;
                    break;
                case "A_OPUS":
                    b10 = 33;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            String str6 = "audio/raw";
            switch (b10) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                case 1:
                case 9:
                    byte[] bArr = this.f45981l;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str6 = "video/mp4v-es";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null && (aVarA = H1.a.a(new H(this.f45958P))) != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z10 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i19 = i13 | (z10 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    } else if (I.t(str3)) {
                        if (this.f45988s == 0) {
                            i17 = this.f45986q;
                            iIntValue = -1;
                            if (i17 == -1) {
                                i17 = this.f45983n;
                            }
                            this.f45986q = i17;
                            i18 = this.f45987r;
                            if (i18 == -1) {
                                i18 = this.f45984o;
                            }
                            this.f45987r = i18;
                        } else {
                            iIntValue = -1;
                        }
                        i15 = this.f45986q;
                        if (i15 != iIntValue || (i16 = this.f45987r) == iIntValue) {
                            f10 = -1.0f;
                        } else {
                            f10 = (this.f45984o * i15) / (this.f45983n * i16);
                        }
                        C0729k c0729kA = this.f45995z ? new C0729k.b().d(this.f45943A).c(this.f45945C).e(this.f45944B).f(h()).g(this.f45985p).b(this.f45985p).a() : null;
                        if (this.f45971b != null && e.f45884l0.containsKey(this.f45971b)) {
                            iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                        }
                        if (this.f45989t == 0 && Float.compare(this.f45990u, 0.0f) == 0 && Float.compare(this.f45991v, 0.0f) == 0) {
                            if (Float.compare(this.f45992w, 0.0f) == 0) {
                                iIntValue = 0;
                            } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                iIntValue = 90;
                            } else if (Float.compare(this.f45992w, -180.0f) != 0 || Float.compare(this.f45992w, 180.0f) == 0) {
                                iIntValue = 180;
                            } else if (Float.compare(this.f45992w, -90.0f) == 0) {
                                iIntValue = 270;
                            }
                        }
                        bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                        i14 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                            throw J.a("Unexpected MIME type.", null);
                        }
                        i14 = 3;
                    }
                    if (this.f45971b != null && !e.f45884l0.containsKey(this.f45971b)) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI0 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP = bVarI0.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i19).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF;
                    oF.e(c0739vP);
                    return;
                case 2:
                    if (l(new H(g(this.f45972c)))) {
                        int iM0 = Y.m0(this.f45960R);
                        if (iM0 == 0) {
                            AbstractC0899v.i("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f45960R + ". Setting mimeType to audio/x-unknown");
                        } else {
                            i11 = iM0;
                            listSingletonList = null;
                            str = null;
                            i12 = -1;
                        }
                        if (this.f45958P != null) {
                            str = aVarA.f6530c;
                            str6 = "video/dolby-vision";
                        }
                        str3 = str6;
                        boolean z11 = this.f45966X;
                        if (this.f45965W) {
                            i13 = 2;
                        } else {
                            i13 = 0;
                        }
                        int i110 = i13 | (z11 ? 1 : 0);
                        bVar = new C0739v.b();
                        if (I.o(str3)) {
                            if (I.t(str3)) {
                                if (this.f45988s == 0) {
                                    i17 = this.f45986q;
                                    iIntValue = -1;
                                    if (i17 == -1) {
                                        i17 = this.f45983n;
                                    }
                                    this.f45986q = i17;
                                    i18 = this.f45987r;
                                    if (i18 == -1) {
                                        i18 = this.f45984o;
                                    }
                                    this.f45987r = i18;
                                } else {
                                    iIntValue = -1;
                                }
                                i15 = this.f45986q;
                                if (i15 != iIntValue) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                if (this.f45995z) {
                                }
                                if (this.f45971b != null) {
                                    iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                                }
                                if (this.f45989t == 0) {
                                    if (Float.compare(this.f45992w, 0.0f) == 0) {
                                        iIntValue = 0;
                                    } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                        iIntValue = 90;
                                    } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                        iIntValue = 180;
                                    } else {
                                        iIntValue = 180;
                                    }
                                }
                                bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                                i14 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i14 = 3;
                            }
                            break;
                        } else {
                            bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                            i14 = 1;
                        }
                        if (this.f45971b != null) {
                            bVar.l0(this.f45971b);
                        }
                        C0739v.b bVarI1 = bVar.i0(i10);
                        if (this.f45969a) {
                            str4 = "video/webm";
                        } else {
                            str4 = "video/x-matroska";
                        }
                        C0739v c0739vP2 = bVarI1.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i110).k0(listSingletonList).U(str).c0(this.f45982m).P();
                        O oF2 = rVar.f(this.f45973d, i14);
                        this.f45968Z = oF2;
                        oF2.e(c0739vP2);
                        return;
                    }
                    AbstractC0899v.i("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str6 = "audio/x-unknown";
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z12 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i111 = i13 | (z12 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI2 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP3 = bVarI2.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i111).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF3 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF3;
                    oF3.e(c0739vP3);
                    return;
                case 3:
                    this.f45964V = new P();
                    str6 = "audio/true-hd";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z13 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i112 = i13 | (z13 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI3 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP4 = bVarI3.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i112).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF4 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF4;
                    oF4.e(c0739vP4);
                    return;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    listSingletonList = m(g(this.f45972c));
                    str6 = "audio/vorbis";
                    i12 = 8192;
                    str = null;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z14 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i113 = i13 | (z14 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI4 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP5 = bVarI4.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i113).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF5 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF5;
                    oF5.e(c0739vP5);
                    return;
                case 5:
                    str6 = "audio/mpeg-L2";
                    listSingletonList = null;
                    str = null;
                    i12 = 4096;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z15 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i114 = i13 | (z15 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI5 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP6 = bVarI5.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i114).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF6 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF6;
                    oF6.e(c0739vP6);
                    return;
                case 6:
                    str6 = "audio/mpeg";
                    listSingletonList = null;
                    str = null;
                    i12 = 4096;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z16 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i115 = i13 | (z16 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI6 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP7 = bVarI6.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i115).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF7 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF7;
                    oF7.e(c0739vP7);
                    return;
                case 7:
                    Pair pairK = k(new H(g(this.f45972c)));
                    str6 = (String) pairK.first;
                    listSingletonList = (List) pairK.second;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z17 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i116 = i13 | (z17 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI7 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP8 = bVarI7.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i116).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF8 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF8;
                    oF8.e(c0739vP8);
                    return;
                case 8:
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(g(this.f45972c), 0, bArr2, 0, 4);
                    listSingletonList = AbstractC1937u.G(bArr2);
                    str = null;
                    str6 = "application/dvbsubs";
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z18 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i117 = i13 | (z18 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI8 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP9 = bVarI8.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i117).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF9 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF9;
                    oF9.e(c0739vP9);
                    return;
                case 10:
                    C2460d c2460dB = C2460d.b(new H(g(this.f45972c)));
                    list = c2460dB.f36944a;
                    this.f45970a0 = c2460dB.f36945b;
                    str2 = c2460dB.f36955l;
                    str6 = "video/avc";
                    List list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z19 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i118 = i13 | (z19 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI9 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP10 = bVarI9.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i118).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF10 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF10;
                    oF10.e(c0739vP10);
                    return;
                case 11:
                    listSingletonList = AbstractC1937u.G(g(this.f45972c));
                    str = null;
                    str6 = "application/vobsub";
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z110 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i119 = i13 | (z110 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI10 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP11 = bVarI10.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i119).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF11 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF11;
                    oF11.e(c0739vP11);
                    return;
                case 12:
                    str6 = "audio/vnd.dts.hd";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z111 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1110 = i13 | (z111 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI11 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP12 = bVarI11.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i1110).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF12 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF12;
                    oF12.e(c0739vP12);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(g(this.f45972c));
                    AbstractC2457a.b bVarF = AbstractC2457a.f(this.f45981l);
                    this.f45961S = bVarF.f36915a;
                    this.f45959Q = bVarF.f36916b;
                    str = bVarF.f36917c;
                    str6 = "audio/mp4a-latm";
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z112 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1111 = i13 | (z112 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI12 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP13 = bVarI12.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i1111).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF13 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF13;
                    oF13.e(c0739vP13);
                    return;
                case 14:
                    str6 = "audio/ac3";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z113 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1112 = i13 | (z113 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI13 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP14 = bVarI13.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i1112).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF14 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF14;
                    oF14.e(c0739vP14);
                    return;
                case 15:
                case 21:
                    str6 = "audio/vnd.dts";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z114 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1113 = i13 | (z114 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI14 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP15 = bVarI14.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i1113).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF15 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF15;
                    oF15.e(c0739vP15);
                    return;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    byte[] bArr3 = this.f45981l;
                    listSingletonList = bArr3 == null ? null : AbstractC1937u.G(bArr3);
                    str6 = "video/av01";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z115 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1114 = i13 | (z115 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI15 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP16 = bVarI15.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i1114).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF16 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF16;
                    oF16.e(c0739vP16);
                    return;
                case 17:
                    str6 = "video/x-vnd.on2.vp8";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z116 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1115 = i13 | (z116 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI16 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP17 = bVarI16.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i1115).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF17 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF17;
                    oF17.e(c0739vP17);
                    return;
                case 18:
                    byte[] bArr4 = this.f45981l;
                    listSingletonList = bArr4 == null ? null : AbstractC1937u.G(bArr4);
                    str6 = "video/x-vnd.on2.vp9";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z117 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1116 = i13 | (z117 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI17 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP18 = bVarI17.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i1116).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF18 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF18;
                    oF18.e(c0739vP18);
                    return;
                case 19:
                    listSingletonList = null;
                    str = null;
                    str6 = "application/pgs";
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z118 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1117 = i13 | (z118 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI18 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP19 = bVarI18.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i1117).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF19 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF19;
                    oF19.e(c0739vP19);
                    return;
                case 20:
                    str6 = "video/x-unknown";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z119 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1118 = i13 | (z119 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI19 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP110 = bVarI19.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i1118).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF110 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF110;
                    oF110.e(c0739vP110);
                    return;
                case 22:
                    if (this.f45960R == 32) {
                        listSingletonList = null;
                        str = null;
                        i12 = -1;
                        i11 = 4;
                    } else {
                        AbstractC0899v.i("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.f45960R + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str = null;
                        str6 = "audio/x-unknown";
                        i12 = -1;
                        i11 = -1;
                    }
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1110 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1119 = i13 | (z1110 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI110 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP111 = bVarI110.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i1119).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF111 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF111;
                    oF111.e(c0739vP111);
                    return;
                case 23:
                    int i20 = this.f45960R;
                    if (i20 == 8) {
                        listSingletonList = null;
                        str = null;
                        i11 = 3;
                    } else {
                        if (i20 == 16) {
                            i11 = 268435456;
                        } else if (i20 == 24) {
                            i11 = 1342177280;
                        } else {
                            if (i20 != 32) {
                                AbstractC0899v.i("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.f45960R + ". Setting mimeType to audio/x-unknown");
                                listSingletonList = null;
                                str = null;
                                str6 = "audio/x-unknown";
                                i12 = -1;
                                i11 = -1;
                                if (this.f45958P != null) {
                                    str = aVarA.f6530c;
                                    str6 = "video/dolby-vision";
                                }
                                str3 = str6;
                                boolean z1111 = this.f45966X;
                                if (this.f45965W) {
                                    i13 = 2;
                                } else {
                                    i13 = 0;
                                }
                                int i11110 = i13 | (z1111 ? 1 : 0);
                                bVar = new C0739v.b();
                                if (I.o(str3)) {
                                    if (I.t(str3)) {
                                        if (this.f45988s == 0) {
                                            i17 = this.f45986q;
                                            iIntValue = -1;
                                            if (i17 == -1) {
                                                i17 = this.f45983n;
                                            }
                                            this.f45986q = i17;
                                            i18 = this.f45987r;
                                            if (i18 == -1) {
                                                i18 = this.f45984o;
                                            }
                                            this.f45987r = i18;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        i15 = this.f45986q;
                                        if (i15 != iIntValue) {
                                            f10 = -1.0f;
                                        } else {
                                            f10 = -1.0f;
                                        }
                                        if (this.f45995z) {
                                        }
                                        if (this.f45971b != null) {
                                            iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                                        }
                                        if (this.f45989t == 0) {
                                            if (Float.compare(this.f45992w, 0.0f) == 0) {
                                                iIntValue = 0;
                                            } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                                iIntValue = 90;
                                            } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                                iIntValue = 180;
                                            } else {
                                                iIntValue = 180;
                                            }
                                        }
                                        bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                                        i14 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str3)) {
                                        }
                                        i14 = 3;
                                    }
                                    break;
                                } else {
                                    bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                                    i14 = 1;
                                }
                                if (this.f45971b != null) {
                                    bVar.l0(this.f45971b);
                                }
                                C0739v.b bVarI111 = bVar.i0(i10);
                                if (this.f45969a) {
                                    str4 = "video/webm";
                                } else {
                                    str4 = "video/x-matroska";
                                }
                                C0739v c0739vP112 = bVarI111.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i11110).k0(listSingletonList).U(str).c0(this.f45982m).P();
                                O oF112 = rVar.f(this.f45973d, i14);
                                this.f45968Z = oF112;
                                oF112.e(c0739vP112);
                                return;
                            }
                            i11 = 1610612736;
                        }
                        listSingletonList = null;
                        str = null;
                    }
                    i12 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1112 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11111 = i13 | (z1112 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI112 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP113 = bVarI112.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i11111).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF113 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF113;
                    oF113.e(c0739vP113);
                    return;
                case 24:
                    int iM1 = Y.m0(this.f45960R);
                    if (iM1 != 0) {
                        i11 = iM1;
                        listSingletonList = null;
                        str = null;
                        i12 = -1;
                        if (this.f45958P != null) {
                            str = aVarA.f6530c;
                            str6 = "video/dolby-vision";
                        }
                        str3 = str6;
                        boolean z1113 = this.f45966X;
                        if (this.f45965W) {
                            i13 = 2;
                        } else {
                            i13 = 0;
                        }
                        int i11112 = i13 | (z1113 ? 1 : 0);
                        bVar = new C0739v.b();
                        if (I.o(str3)) {
                            if (I.t(str3)) {
                                if (this.f45988s == 0) {
                                    i17 = this.f45986q;
                                    iIntValue = -1;
                                    if (i17 == -1) {
                                        i17 = this.f45983n;
                                    }
                                    this.f45986q = i17;
                                    i18 = this.f45987r;
                                    if (i18 == -1) {
                                        i18 = this.f45984o;
                                    }
                                    this.f45987r = i18;
                                } else {
                                    iIntValue = -1;
                                }
                                i15 = this.f45986q;
                                if (i15 != iIntValue) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                if (this.f45995z) {
                                }
                                if (this.f45971b != null) {
                                    iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                                }
                                if (this.f45989t == 0) {
                                    if (Float.compare(this.f45992w, 0.0f) == 0) {
                                        iIntValue = 0;
                                    } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                        iIntValue = 90;
                                    } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                        iIntValue = 180;
                                    } else {
                                        iIntValue = 180;
                                    }
                                }
                                bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                                i14 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i14 = 3;
                            }
                            break;
                        } else {
                            bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                            i14 = 1;
                        }
                        if (this.f45971b != null) {
                            bVar.l0(this.f45971b);
                        }
                        C0739v.b bVarI113 = bVar.i0(i10);
                        if (this.f45969a) {
                            str4 = "video/webm";
                        } else {
                            str4 = "video/x-matroska";
                        }
                        C0739v c0739vP114 = bVarI113.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i11112).k0(listSingletonList).U(str).c0(this.f45982m).P();
                        O oF114 = rVar.f(this.f45973d, i14);
                        this.f45968Z = oF114;
                        oF114.e(c0739vP114);
                        return;
                    }
                    AbstractC0899v.i("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.f45960R + ". Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str6 = "audio/x-unknown";
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1114 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11113 = i13 | (z1114 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI114 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP115 = bVarI114.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i11113).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF115 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF115;
                    oF115.e(c0739vP115);
                    return;
                case 25:
                case 26:
                    listSingletonList = AbstractC1937u.H(e.f45880h0, g(this.f45972c));
                    str6 = "text/x-ssa";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1115 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11114 = i13 | (z1115 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI115 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP116 = bVarI115.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i11114).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF116 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF116;
                    oF116.e(c0739vP116);
                    return;
                case 27:
                    C cA = C.a(new H(g(this.f45972c)));
                    list = cA.f36829a;
                    this.f45970a0 = cA.f36830b;
                    str2 = cA.f36844p;
                    str6 = "video/hevc";
                    List list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1116 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11115 = i13 | (z1116 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI116 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP117 = bVarI116.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i11115).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF117 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF117;
                    oF117.e(c0739vP117);
                    return;
                case 28:
                    str6 = "text/vtt";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1117 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11116 = i13 | (z1117 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI117 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP118 = bVarI117.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i11116).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF118 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF118;
                    oF118.e(c0739vP118);
                    return;
                case 29:
                    str6 = "application/x-subrip";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1118 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11117 = i13 | (z1118 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI118 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP119 = bVarI118.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i11117).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF119 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF119;
                    oF119.e(c0739vP119);
                    return;
                case 30:
                    str6 = "video/mpeg2";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1119 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11118 = i13 | (z1119 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI119 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP1110 = bVarI119.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i11118).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF1110 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF1110;
                    oF1110.e(c0739vP1110);
                    return;
                case 31:
                    str6 = "audio/eac3";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z11110 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11119 = i13 | (z11110 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI1110 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP1111 = bVarI1110.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i11119).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF1111 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF1111;
                    oF1111.e(c0739vP1111);
                    return;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    listSingletonList = Collections.singletonList(g(this.f45972c));
                    str6 = "audio/flac";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z11111 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i111110 = i13 | (z11111 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI1111 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP1112 = bVarI1111.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i111110).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF1112 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF1112;
                    oF1112.e(c0739vP1112);
                    return;
                case 33:
                    listSingletonList = new ArrayList(3);
                    listSingletonList.add(g(this.f45972c));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.f45962T).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f45963U).array());
                    str6 = "audio/opus";
                    i12 = 5760;
                    str = null;
                    i11 = -1;
                    if (this.f45958P != null) {
                        str = aVarA.f6530c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z11112 = this.f45966X;
                    if (this.f45965W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i111111 = i13 | (z11112 ? 1 : 0);
                    bVar = new C0739v.b();
                    if (I.o(str3)) {
                        if (I.t(str3)) {
                            if (this.f45988s == 0) {
                                i17 = this.f45986q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f45983n;
                                }
                                this.f45986q = i17;
                                i18 = this.f45987r;
                                if (i18 == -1) {
                                    i18 = this.f45984o;
                                }
                                this.f45987r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f45986q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f45995z) {
                            }
                            if (this.f45971b != null) {
                                iIntValue = ((Integer) e.f45884l0.get(this.f45971b)).intValue();
                            }
                            if (this.f45989t == 0) {
                                if (Float.compare(this.f45992w, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f45992w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f45992w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.F0(this.f45983n).h0(this.f45984o).u0(f10).x0(iIntValue).v0(this.f45993x).B0(this.f45994y).V(c0729kA);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.T(this.f45959Q).z0(this.f45961S).s0(i11);
                        i14 = 1;
                    }
                    if (this.f45971b != null) {
                        bVar.l0(this.f45971b);
                    }
                    C0739v.b bVarI1112 = bVar.i0(i10);
                    if (this.f45969a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C0739v c0739vP1113 = bVarI1112.W(str4).y0(str3).o0(i12).n0(this.f45967Y).A0(i111111).k0(listSingletonList).U(str).c0(this.f45982m).P();
                    O oF1113 = rVar.f(this.f45973d, i14);
                    this.f45968Z = oF1113;
                    oF1113.e(c0739vP1113);
                    return;
                default:
                    throw J.a("Unrecognized codec identifier.", null);
            }
        }

        public void j() {
            P p10 = this.f45964V;
            if (p10 != null) {
                p10.a(this.f45968Z, this.f45980k);
            }
        }

        public void n() {
            P p10 = this.f45964V;
            if (p10 != null) {
                p10.b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f45884l0 = Collections.unmodifiableMap(map);
    }

    public e(E2.r.a aVar, int i10) {
        this(new p354z2.a(), i10, aVar);
    }

    private static boolean B(String str) {
        str.getClass();
        switch (str) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/WEBVTT":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                return true;
            default:
                return false;
        }
    }

    private boolean D(p102h2.I i10, long j10) {
        if (this.f45886B) {
            this.f45888D = j10;
            i10.f36864a = this.f45887C;
            this.f45886B = false;
            return true;
        }
        if (this.f45940y) {
            long j11 = this.f45888D;
            if (j11 != -1) {
                i10.f36864a = j11;
                this.f45888D = -1L;
                return true;
            }
        }
        return false;
    }

    private void E(InterfaceC2473q interfaceC2473q, int i10) {
        if (this.f45924i.j() >= i10) {
            return;
        }
        if (this.f45924i.b() < i10) {
            H h10 = this.f45924i;
            h10.d(Math.max(h10.b() * 2, i10));
        }
        interfaceC2473q.readFully(this.f45924i.f(), this.f45924i.j(), i10 - this.f45924i.j());
        this.f45924i.a0(i10);
    }

    private void F() {
        this.f45906V = 0;
        this.f45907W = 0;
        this.f45908X = 0;
        this.f45909Y = false;
        this.f45910Z = false;
        this.f45912a0 = false;
        this.f45914b0 = 0;
        this.f45916c0 = (byte) 0;
        this.f45918d0 = false;
        this.f45927l.X(0);
    }

    private long G(long j10) throws J {
        long j11 = this.f45935t;
        if (j11 != -9223372036854775807L) {
            return Y.l1(j10, j11, 1000L);
        }
        throw J.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void H(String str, long j10, byte[] bArr) {
        byte[] bArrV;
        int i10;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
                bArrV = v(j10, "%01d:%02d:%02d:%02d", 10000L);
                i10 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrV = v(j10, "%02d:%02d:%02d.%03d", 1000L);
                i10 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrV = v(j10, "%02d:%02d:%02d,%03d", 1000L);
                i10 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrV, 0, bArr, i10, bArrV.length);
    }

    private int K(InterfaceC2473q interfaceC2473q, c cVar, int i10, boolean z10) throws J {
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f45972c)) {
            L(interfaceC2473q, f45879g0, i10);
            return t();
        }
        if ("S_TEXT/ASS".equals(cVar.f45972c) || "S_TEXT/SSA".equals(cVar.f45972c)) {
            L(interfaceC2473q, f45881i0, i10);
            return t();
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f45972c)) {
            L(interfaceC2473q, f45882j0, i10);
            return t();
        }
        O o10 = cVar.f45968Z;
        if (!this.f45909Y) {
            if (cVar.f45978i) {
                this.f45902R &= -1073741825;
                boolean z11 = this.f45910Z;
                int i12 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                if (!z11) {
                    interfaceC2473q.readFully(this.f45924i.f(), 0, 1);
                    this.f45906V++;
                    if ((this.f45924i.f()[0] & 128) == 128) {
                        throw J.a("Extension bit is set in signal byte", null);
                    }
                    this.f45916c0 = this.f45924i.f()[0];
                    this.f45910Z = true;
                }
                byte b10 = this.f45916c0;
                if ((b10 & 1) == 1) {
                    boolean z12 = (b10 & 2) == 2;
                    this.f45902R |= 1073741824;
                    if (!this.f45918d0) {
                        interfaceC2473q.readFully(this.f45929n.f(), 0, 8);
                        this.f45906V += 8;
                        this.f45918d0 = true;
                        byte[] bArrF = this.f45924i.f();
                        if (!z12) {
                            i12 = 0;
                        }
                        bArrF[0] = (byte) (i12 | 8);
                        this.f45924i.b0(0);
                        o10.g(this.f45924i, 1, 1);
                        this.f45907W++;
                        this.f45929n.b0(0);
                        o10.g(this.f45929n, 8, 1);
                        this.f45907W += 8;
                    }
                    if (z12) {
                        if (!this.f45912a0) {
                            interfaceC2473q.readFully(this.f45924i.f(), 0, 1);
                            this.f45906V++;
                            this.f45924i.b0(0);
                            this.f45914b0 = this.f45924i.M();
                            this.f45912a0 = true;
                        }
                        int i13 = this.f45914b0 * 4;
                        this.f45924i.X(i13);
                        interfaceC2473q.readFully(this.f45924i.f(), 0, i13);
                        this.f45906V += i13;
                        short s10 = (short) ((this.f45914b0 / 2) + 1);
                        int i14 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f45932q;
                        if (byteBuffer == null || byteBuffer.capacity() < i14) {
                            this.f45932q = ByteBuffer.allocate(i14);
                        }
                        this.f45932q.position(0);
                        this.f45932q.putShort(s10);
                        int i15 = 0;
                        int i16 = 0;
                        while (true) {
                            i11 = this.f45914b0;
                            if (i15 >= i11) {
                                break;
                            }
                            int iQ = this.f45924i.Q();
                            if (i15 % 2 == 0) {
                                this.f45932q.putShort((short) (iQ - i16));
                            } else {
                                this.f45932q.putInt(iQ - i16);
                            }
                            i15++;
                            i16 = iQ;
                        }
                        int i17 = (i10 - this.f45906V) - i16;
                        if (i11 % 2 == 1) {
                            this.f45932q.putInt(i17);
                        } else {
                            this.f45932q.putShort((short) i17);
                            this.f45932q.putInt(0);
                        }
                        this.f45930o.Z(this.f45932q.array(), i14);
                        o10.g(this.f45930o, i14, 1);
                        this.f45907W += i14;
                    }
                }
            } else {
                byte[] bArr = cVar.f45979j;
                if (bArr != null) {
                    this.f45927l.Z(bArr, bArr.length);
                }
            }
            if (cVar.o(z10)) {
                this.f45902R |= 268435456;
                this.f45931p.X(0);
                int iJ = (this.f45927l.j() + i10) - this.f45906V;
                this.f45924i.X(4);
                this.f45924i.f()[0] = (byte) ((iJ >> 24) & 255);
                this.f45924i.f()[1] = (byte) ((iJ >> 16) & 255);
                this.f45924i.f()[2] = (byte) ((iJ >> 8) & 255);
                this.f45924i.f()[3] = (byte) (iJ & 255);
                o10.g(this.f45924i, 4, 2);
                this.f45907W += 4;
            }
            this.f45909Y = true;
        }
        int iJ2 = i10 + this.f45927l.j();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f45972c) && !"V_MPEGH/ISO/HEVC".equals(cVar.f45972c)) {
            if (cVar.f45964V != null) {
                AbstractC0879a.g(this.f45927l.j() == 0);
                cVar.f45964V.d(interfaceC2473q);
            }
            while (true) {
                int i18 = this.f45906V;
                if (i18 >= iJ2) {
                    break;
                }
                int iM = M(interfaceC2473q, o10, iJ2 - i18);
                this.f45906V += iM;
                this.f45907W += iM;
            }
        } else {
            byte[] bArrF2 = this.f45923h.f();
            bArrF2[0] = 0;
            bArrF2[1] = 0;
            bArrF2[2] = 0;
            int i19 = cVar.f45970a0;
            int i20 = 4 - i19;
            while (this.f45906V < iJ2) {
                int i21 = this.f45908X;
                if (i21 == 0) {
                    N(interfaceC2473q, bArrF2, i20, i19);
                    this.f45906V += i19;
                    this.f45923h.b0(0);
                    this.f45908X = this.f45923h.Q();
                    this.f45922g.b0(0);
                    o10.c(this.f45922g, 4);
                    this.f45907W += 4;
                } else {
                    int iM2 = M(interfaceC2473q, o10, i21);
                    this.f45906V += iM2;
                    this.f45907W += iM2;
                    this.f45908X -= iM2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f45972c)) {
            this.f45925j.b0(0);
            o10.c(this.f45925j, 4);
            this.f45907W += 4;
        }
        return t();
    }

    private void L(InterfaceC2473q interfaceC2473q, byte[] bArr, int i10) {
        int length = bArr.length + i10;
        if (this.f45928m.b() < length) {
            this.f45928m.Y(Arrays.copyOf(bArr, length + i10));
        } else {
            System.arraycopy(bArr, 0, this.f45928m.f(), 0, bArr.length);
        }
        interfaceC2473q.readFully(this.f45928m.f(), bArr.length, i10);
        this.f45928m.b0(0);
        this.f45928m.a0(length);
    }

    private int M(InterfaceC2473q interfaceC2473q, O o10, int i10) {
        int iA = this.f45927l.a();
        if (iA <= 0) {
            return o10.b(interfaceC2473q, i10, false);
        }
        int iMin = Math.min(i10, iA);
        o10.c(this.f45927l, iMin);
        return iMin;
    }

    private void N(InterfaceC2473q interfaceC2473q, byte[] bArr, int i10, int i11) {
        int iMin = Math.min(i11, this.f45927l.a());
        interfaceC2473q.readFully(bArr, i10 + iMin, i11 - iMin);
        if (iMin > 0) {
            this.f45927l.q(bArr, i10, iMin);
        }
    }

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new e(E2.r.a.f4536a, 2)};
    }

    private void j(int i10) throws J {
        if (this.f45890F == null || this.f45891G == null) {
            throw J.a("Element " + i10 + " must be in a Cues", null);
        }
    }

    private void l(int i10) throws J {
        if (this.f45939x != null) {
            return;
        }
        throw J.a("Element " + i10 + " must be in a TrackEntry", null);
    }

    private void m() {
        AbstractC0879a.i(this.f45920e0);
    }

    private p102h2.J p(C0900w c0900w, C0900w c0900w2) {
        int i10;
        if (this.f45934s == -1 || this.f45937v == -9223372036854775807L || c0900w == null || c0900w.d() == 0 || c0900w2 == null || c0900w2.d() != c0900w.d()) {
            return new h2.J.b(this.f45937v);
        }
        int iD = c0900w.d();
        int[] iArrCopyOf = new int[iD];
        long[] jArrCopyOf = new long[iD];
        long[] jArrCopyOf2 = new long[iD];
        long[] jArrCopyOf3 = new long[iD];
        int i11 = 0;
        for (int i12 = 0; i12 < iD; i12++) {
            jArrCopyOf3[i12] = c0900w.c(i12);
            jArrCopyOf[i12] = this.f45934s + c0900w2.c(i12);
        }
        while (true) {
            i10 = iD - 1;
            if (i11 >= i10) {
                break;
            }
            int i13 = i11 + 1;
            iArrCopyOf[i11] = (int) (jArrCopyOf[i13] - jArrCopyOf[i11]);
            jArrCopyOf2[i11] = jArrCopyOf3[i13] - jArrCopyOf3[i11];
            i11 = i13;
        }
        int i14 = i10;
        while (i14 > 0 && jArrCopyOf3[i14] > this.f45937v) {
            i14--;
        }
        iArrCopyOf[i14] = (int) ((this.f45934s + this.f45933r) - jArrCopyOf[i14]);
        jArrCopyOf2[i14] = this.f45937v - jArrCopyOf3[i14];
        if (i14 < i10) {
            AbstractC0899v.i("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
            int i15 = i14 + 1;
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i15);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i15);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i15);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i15);
        }
        return new C2463g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    private void q(c cVar, long j10, int i10, int i11, int i12) {
        int iJ;
        P p10 = cVar.f45964V;
        if (p10 != null) {
            p10.c(cVar.f45968Z, j10, i10, i11, i12, cVar.f45980k);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f45972c) || "S_TEXT/ASS".equals(cVar.f45972c) || "S_TEXT/SSA".equals(cVar.f45972c) || "S_TEXT/WEBVTT".equals(cVar.f45972c)) {
                if (this.f45898N > 1) {
                    AbstractC0899v.i("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.f45896L;
                    if (j11 == -9223372036854775807L) {
                        AbstractC0899v.i("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        H(cVar.f45972c, j11, this.f45928m.f());
                        for (int iG = this.f45928m.g(); iG < this.f45928m.j(); iG++) {
                            if (this.f45928m.f()[iG] == 0) {
                                this.f45928m.a0(iG);
                                break;
                            }
                        }
                        O o10 = cVar.f45968Z;
                        H h10 = this.f45928m;
                        o10.c(h10, h10.j());
                        iJ = i11 + this.f45928m.j();
                    }
                }
                iJ = i11;
            } else {
                iJ = i11;
            }
            if ((i10 & 268435456) != 0) {
                if (this.f45898N > 1) {
                    this.f45931p.X(0);
                } else {
                    int iJ2 = this.f45931p.j();
                    cVar.f45968Z.g(this.f45931p, iJ2, 2);
                    iJ += iJ2;
                }
            }
            cVar.f45968Z.a(j10, i10, iJ, i12, cVar.f45980k);
        }
        this.f45893I = true;
    }

    private static int[] s(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        return iArr.length >= i10 ? iArr : new int[Math.max(iArr.length * 2, i10)];
    }

    private int t() {
        int i10 = this.f45907W;
        F();
        return i10;
    }

    private static byte[] v(long j10, String str, long j11) {
        AbstractC0879a.a(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        return Y.y0(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    protected void A(int i10, long j10) throws J {
        if (i10 == 20529) {
            if (j10 == 0) {
                return;
            }
            throw J.a("ContentEncodingOrder " + j10 + " not supported", null);
        }
        if (i10 == 20530) {
            if (j10 == 1) {
                return;
            }
            throw J.a("ContentEncodingScope " + j10 + " not supported", null);
        }
        switch (i10) {
            case 131:
                w(i10).f45974e = (int) j10;
                return;
            case 136:
                w(i10).f45966X = j10 == 1;
                return;
            case 155:
                this.f45896L = G(j10);
                return;
            case 159:
                w(i10).f45959Q = (int) j10;
                return;
            case 176:
                w(i10).f45983n = (int) j10;
                return;
            case 179:
                j(i10);
                this.f45890F.a(G(j10));
                return;
            case 186:
                w(i10).f45984o = (int) j10;
                return;
            case 215:
                w(i10).f45973d = (int) j10;
                return;
            case 231:
                this.f45889E = G(j10);
                return;
            case 238:
                this.f45903S = (int) j10;
                return;
            case 241:
                if (this.f45892H) {
                    return;
                }
                j(i10);
                this.f45891G.a(j10);
                this.f45892H = true;
                return;
            case 251:
                this.f45904T = true;
                return;
            case 16871:
                w(i10).f45977h = (int) j10;
                return;
            case 16980:
                if (j10 == 3) {
                    return;
                }
                throw J.a("ContentCompAlgo " + j10 + " not supported", null);
            case 17029:
                if (j10 < 1 || j10 > 2) {
                    throw J.a("DocTypeReadVersion " + j10 + " not supported", null);
                }
                return;
            case 17143:
                if (j10 == 1) {
                    return;
                }
                throw J.a("EBMLReadVersion " + j10 + " not supported", null);
            case 18401:
                if (j10 == 5) {
                    return;
                }
                throw J.a("ContentEncAlgo " + j10 + " not supported", null);
            case 18408:
                if (j10 == 1) {
                    return;
                }
                throw J.a("AESSettingsCipherMode " + j10 + " not supported", null);
            case 21420:
                this.f45885A = j10 + this.f45934s;
                return;
            case 21432:
                int i11 = (int) j10;
                l(i10);
                if (i11 == 0) {
                    this.f45939x.f45994y = 0;
                    return;
                }
                if (i11 == 1) {
                    this.f45939x.f45994y = 2;
                    return;
                } else if (i11 == 3) {
                    this.f45939x.f45994y = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.f45939x.f45994y = 3;
                    return;
                }
            case 21680:
                w(i10).f45986q = (int) j10;
                return;
            case 21682:
                w(i10).f45988s = (int) j10;
                return;
            case 21690:
                w(i10).f45987r = (int) j10;
                return;
            case 21930:
                w(i10).f45965W = j10 == 1;
                return;
            case 21938:
                l(i10);
                c cVar = this.f45939x;
                cVar.f45995z = true;
                cVar.f45985p = (int) j10;
                return;
            case 21998:
                w(i10).f45976g = (int) j10;
                return;
            case 22186:
                w(i10).f45962T = j10;
                return;
            case 22203:
                w(i10).f45963U = j10;
                return;
            case 25188:
                w(i10).f45960R = (int) j10;
                return;
            case 30114:
                this.f45905U = j10;
                return;
            case 30321:
                l(i10);
                int i12 = (int) j10;
                if (i12 == 0) {
                    this.f45939x.f45989t = 0;
                    return;
                }
                if (i12 == 1) {
                    this.f45939x.f45989t = 1;
                    return;
                } else if (i12 == 2) {
                    this.f45939x.f45989t = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f45939x.f45989t = 3;
                    return;
                }
            case 2352003:
                w(i10).f45975f = (int) j10;
                return;
            case 2807729:
                this.f45935t = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        l(i10);
                        int i13 = (int) j10;
                        if (i13 == 1) {
                            this.f45939x.f45945C = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.f45939x.f45945C = 1;
                            return;
                        }
                    case 21946:
                        l(i10);
                        int iL = C0729k.l((int) j10);
                        if (iL != -1) {
                            this.f45939x.f45944B = iL;
                            return;
                        }
                        return;
                    case 21947:
                        l(i10);
                        this.f45939x.f45995z = true;
                        int iK = C0729k.k((int) j10);
                        if (iK != -1) {
                            this.f45939x.f45943A = iK;
                            return;
                        }
                        return;
                    case 21948:
                        w(i10).f45946D = (int) j10;
                        return;
                    case 21949:
                        w(i10).f45947E = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    protected boolean C(int i10) {
        return i10 == 357149030 || i10 == 524531317 || i10 == 475249515 || i10 == 374648427;
    }

    protected void I(int i10, long j10, long j11) throws J {
        m();
        if (i10 == 160) {
            this.f45904T = false;
            this.f45905U = 0L;
            return;
        }
        if (i10 == 174) {
            c cVar = new c();
            this.f45939x = cVar;
            cVar.f45969a = this.f45938w;
            return;
        }
        if (i10 == 187) {
            this.f45892H = false;
            return;
        }
        if (i10 == 19899) {
            this.f45941z = -1;
            this.f45885A = -1L;
            return;
        }
        if (i10 == 20533) {
            w(i10).f45978i = true;
            return;
        }
        if (i10 == 21968) {
            w(i10).f45995z = true;
            return;
        }
        if (i10 == 408125543) {
            long j12 = this.f45934s;
            if (j12 != -1 && j12 != j10) {
                throw J.a("Multiple Segment elements not supported", null);
            }
            this.f45934s = j10;
            this.f45933r = j11;
            return;
        }
        if (i10 == 475249515) {
            this.f45890F = new C0900w();
            this.f45891G = new C0900w();
        } else if (i10 == 524531317 && !this.f45940y) {
            if (this.f45917d && this.f45887C != -1) {
                this.f45886B = true;
            } else {
                this.f45920e0.g(new h2.J.b(this.f45937v));
                this.f45940y = true;
            }
        }
    }

    protected void J(int i10, String str) throws J {
        if (i10 == 134) {
            w(i10).f45972c = str;
            return;
        }
        if (i10 != 17026) {
            if (i10 == 21358) {
                w(i10).f45971b = str;
                return;
            } else {
                if (i10 != 2274716) {
                    return;
                }
                w(i10).f45967Y = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            this.f45938w = Objects.equals(str, "webm");
            return;
        }
        throw J.a("DocType " + str + " not supported", null);
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f45889E = -9223372036854775807L;
        this.f45894J = 0;
        this.f45911a.reset();
        this.f45913b.e();
        F();
        for (int i10 = 0; i10 < this.f45915c.size(); i10++) {
            ((c) this.f45915c.valueAt(i10)).n();
        }
    }

    @Override // p102h2.InterfaceC2472p
    public final void d(r rVar) {
        if (this.f45919e) {
            rVar = new s(rVar, this.f45921f);
        }
        this.f45920e0 = rVar;
    }

    @Override // p102h2.InterfaceC2472p
    public final boolean g(InterfaceC2473q interfaceC2473q) {
        return new f().b(interfaceC2473q);
    }

    @Override // p102h2.InterfaceC2472p
    public final int n(InterfaceC2473q interfaceC2473q, p102h2.I i10) {
        this.f45893I = false;
        boolean zB = true;
        while (zB && !this.f45893I) {
            zB = this.f45911a.b(interfaceC2473q);
            if (zB && D(i10, interfaceC2473q.getPosition())) {
                return 1;
            }
        }
        if (zB) {
            return 0;
        }
        for (int i11 = 0; i11 < this.f45915c.size(); i11++) {
            c cVar = (c) this.f45915c.valueAt(i11);
            cVar.f();
            cVar.j();
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0291  */
    /* JADX WARN: Multi-variable type inference failed */
    protected void o(int i10, int i11, InterfaceC2473q interfaceC2473q) throws J {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        long j10;
        int i17;
        int i18;
        int i19;
        int i20;
        InterfaceC2473q interfaceC2473q2 = interfaceC2473q;
        int i21 = 0;
        int i22 = 1;
        if (i10 != 161 && i10 != 163) {
            if (i10 == 165) {
                if (this.f45894J != 2) {
                    return;
                }
                z((c) this.f45915c.get(this.f45900P), this.f45903S, interfaceC2473q2, i11);
                return;
            }
            if (i10 == 16877) {
                y(w(i10), interfaceC2473q2, i11);
                return;
            }
            if (i10 == 16981) {
                l(i10);
                byte[] bArr = new byte[i11];
                this.f45939x.f45979j = bArr;
                interfaceC2473q2.readFully(bArr, 0, i11);
                return;
            }
            if (i10 == 18402) {
                byte[] bArr2 = new byte[i11];
                interfaceC2473q2.readFully(bArr2, 0, i11);
                w(i10).f45980k = new O.a(1, bArr2, 0, 0);
                return;
            }
            if (i10 == 21419) {
                Arrays.fill(this.f45926k.f(), (byte) 0);
                interfaceC2473q2.readFully(this.f45926k.f(), 4 - i11, i11);
                this.f45926k.b0(0);
                this.f45941z = (int) this.f45926k.O();
                return;
            }
            if (i10 == 25506) {
                l(i10);
                byte[] bArr3 = new byte[i11];
                this.f45939x.f45981l = bArr3;
                interfaceC2473q2.readFully(bArr3, 0, i11);
                return;
            }
            if (i10 != 30322) {
                throw J.a("Unexpected id: " + i10, null);
            }
            l(i10);
            byte[] bArr4 = new byte[i11];
            this.f45939x.f45993x = bArr4;
            interfaceC2473q2.readFully(bArr4, 0, i11);
            return;
        }
        int i23 = 8;
        if (this.f45894J == 0) {
            this.f45900P = (int) this.f45913b.d(interfaceC2473q2, false, true, 8);
            this.f45901Q = this.f45913b.b();
            this.f45896L = -9223372036854775807L;
            this.f45894J = 1;
            this.f45924i.X(0);
        }
        c cVar = (c) this.f45915c.get(this.f45900P);
        if (cVar == null) {
            interfaceC2473q2.m(i11 - this.f45901Q);
            this.f45894J = 0;
            return;
        }
        cVar.f();
        if (this.f45894J == 1) {
            E(interfaceC2473q2, 3);
            int i24 = (this.f45924i.f()[2] & 6) >> 1;
            if (i24 == 0) {
                this.f45898N = 1;
                int[] iArrS = s(this.f45899O, 1);
                this.f45899O = iArrS;
                iArrS[0] = (i11 - this.f45901Q) - 3;
            } else {
                E(interfaceC2473q2, 4);
                int i25 = (this.f45924i.f()[3] & 255) + 1;
                this.f45898N = i25;
                int[] iArrS2 = s(this.f45899O, i25);
                this.f45899O = iArrS2;
                if (i24 == 2) {
                    int i26 = (i11 - this.f45901Q) - 4;
                    int i27 = this.f45898N;
                    Arrays.fill(iArrS2, 0, i27, i26 / i27);
                } else {
                    if (i24 == 1) {
                        int i28 = 0;
                        int i29 = 0;
                        int i30 = 4;
                        while (true) {
                            i17 = this.f45898N;
                            if (i28 >= i17 - 1) {
                                break;
                            }
                            this.f45899O[i28] = 0;
                            while (true) {
                                i18 = i30 + 1;
                                E(interfaceC2473q2, i18);
                                int i31 = this.f45924i.f()[i30] & 255;
                                int[] iArr = this.f45899O;
                                i19 = iArr[i28] + i31;
                                iArr[i28] = i19;
                                if (i31 != 255) {
                                    break;
                                } else {
                                    i30 = i18;
                                }
                            }
                            i29 += i19;
                            i28++;
                            i30 = i18;
                        }
                        this.f45899O[i17 - 1] = ((i11 - this.f45901Q) - i30) - i29;
                    } else {
                        if (i24 != 3) {
                            throw J.a("Unexpected lacing value: " + i24, null);
                        }
                        int i32 = 0;
                        int i33 = 0;
                        int i34 = 4;
                        while (true) {
                            int i35 = this.f45898N;
                            i12 = i22;
                            if (i32 >= i35 - 1) {
                                i13 = i21;
                                this.f45899O[i35 - 1] = ((i11 - this.f45901Q) - i34) - i33;
                                break;
                            }
                            this.f45899O[i32] = i21;
                            int i36 = i34 + 1;
                            E(interfaceC2473q2, i36);
                            if (this.f45924i.f()[i34] == 0) {
                                throw J.a("No valid varint length mask found", null);
                            }
                            int i37 = i21;
                            while (true) {
                                if (i37 >= i23) {
                                    i14 = i21;
                                    i15 = i23;
                                    i16 = i32;
                                    j10 = 0;
                                    break;
                                }
                                i15 = i23;
                                int i38 = i12 << (7 - i37);
                                i14 = i21;
                                if ((this.f45924i.f()[i34] & i38) != 0) {
                                    i36 += i37;
                                    E(interfaceC2473q2, i36);
                                    int i39 = i34 + 1;
                                    j10 = this.f45924i.f()[i34] & 255 & (~i38);
                                    while (true) {
                                        int i40 = i39;
                                        if (i40 >= i36) {
                                            break;
                                        }
                                        i39 = i40 + 1;
                                        j10 = (j10 << i15) | ((long) (this.f45924i.f()[i40] & 255));
                                        i32 = i32;
                                    }
                                    i16 = i32;
                                    if (i16 <= 0) {
                                        break;
                                    }
                                    j10 -= (1 << ((i37 * 7) + 6)) - 1;
                                    break;
                                }
                                i37++;
                                interfaceC2473q2 = interfaceC2473q;
                                i21 = i14;
                                i23 = i15;
                            }
                            i34 = i36;
                            if (j10 < -2147483648L || j10 > 2147483647L) {
                                throw J.a("EBML lacing sample size out of range.", null);
                            }
                            int i41 = (int) j10;
                            int[] iArr2 = this.f45899O;
                            if (i16 != 0) {
                                i41 += iArr2[i16 - 1];
                            }
                            iArr2[i16] = i41;
                            i33 += i41;
                            i32 = i16 + 1;
                            interfaceC2473q2 = interfaceC2473q;
                            i22 = i12;
                            i21 = i14;
                            i23 = i15;
                        }
                    }
                    this.f45895K = this.f45889E + G((this.f45924i.f()[i13] << 8) | (this.f45924i.f()[i12] & 255));
                    if (cVar.f45974e != 2 || (i10 == 163 && (this.f45924i.f()[2] & 128) == 128)) {
                        i20 = i12;
                    } else {
                        i20 = i13;
                    }
                    this.f45902R = i20;
                    this.f45894J = 2;
                    this.f45897M = i13;
                }
            }
            i13 = 0;
            i12 = 1;
            this.f45895K = this.f45889E + G((this.f45924i.f()[i13] << 8) | (this.f45924i.f()[i12] & 255));
            if (cVar.f45974e != 2) {
                i20 = i12;
            } else {
                i20 = i12;
            }
            this.f45902R = i20;
            this.f45894J = 2;
            this.f45897M = i13;
        } else {
            i12 = 1;
        }
        if (i10 == 163) {
            while (true) {
                int i42 = this.f45897M;
                if (i42 >= this.f45898N) {
                    this.f45894J = 0;
                    return;
                }
                int iK = K(interfaceC2473q, cVar, this.f45899O[i42], false);
                c cVar2 = cVar;
                q(cVar2, this.f45895K + ((long) ((this.f45897M * cVar.f45975f) / 1000)), this.f45902R, iK, 0);
                this.f45897M++;
                cVar = cVar2;
            }
        } else {
            while (true) {
                int i43 = this.f45897M;
                if (i43 >= this.f45898N) {
                    return;
                }
                int[] iArr3 = this.f45899O;
                boolean z10 = i12;
                iArr3[i43] = K(interfaceC2473q, cVar, iArr3[i43], z10);
                this.f45897M += z10 ? 1 : 0;
            }
        }
    }

    protected void r(int i10) throws J {
        m();
        if (i10 == 160) {
            if (this.f45894J != 2) {
                return;
            }
            c cVar = (c) this.f45915c.get(this.f45900P);
            cVar.f();
            if (this.f45905U > 0 && "A_OPUS".equals(cVar.f45972c)) {
                this.f45931p.Y(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f45905U).array());
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.f45898N; i12++) {
                i11 += this.f45899O[i12];
            }
            int i13 = 0;
            while (i13 < this.f45898N) {
                long j10 = this.f45895K + ((long) ((cVar.f45975f * i13) / 1000));
                int i14 = this.f45902R;
                if (i13 == 0 && !this.f45904T) {
                    i14 |= 1;
                }
                int i15 = this.f45899O[i13];
                int i16 = i11 - i15;
                q(cVar, j10, i14, i15, i16);
                i13++;
                i11 = i16;
            }
            this.f45894J = 0;
            return;
        }
        if (i10 == 174) {
            c cVar2 = (c) AbstractC0879a.i(this.f45939x);
            String str = cVar2.f45972c;
            if (str == null) {
                throw J.a("CodecId is missing in TrackEntry element", null);
            }
            if (B(str)) {
                cVar2.i(this.f45920e0, cVar2.f45973d);
                this.f45915c.put(cVar2.f45973d, cVar2);
            }
            this.f45939x = null;
            return;
        }
        if (i10 == 19899) {
            int i17 = this.f45941z;
            if (i17 != -1) {
                long j11 = this.f45885A;
                if (j11 != -1) {
                    if (i17 == 475249515) {
                        this.f45887C = j11;
                        return;
                    }
                    return;
                }
            }
            throw J.a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i10 == 25152) {
            l(i10);
            c cVar3 = this.f45939x;
            if (cVar3.f45978i) {
                if (cVar3.f45980k == null) {
                    throw J.a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f45982m = new C0734p(new C0734p.b(AbstractC0728j.f3236a, "video/webm", this.f45939x.f45980k.f36882b));
                return;
            }
            return;
        }
        if (i10 == 28032) {
            l(i10);
            c cVar4 = this.f45939x;
            if (cVar4.f45978i && cVar4.f45979j != null) {
                throw J.a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i10 == 357149030) {
            if (this.f45935t == -9223372036854775807L) {
                this.f45935t = 1000000L;
            }
            long j12 = this.f45936u;
            if (j12 != -9223372036854775807L) {
                this.f45937v = G(j12);
                return;
            }
            return;
        }
        if (i10 == 374648427) {
            if (this.f45915c.size() == 0) {
                throw J.a("No valid tracks were found", null);
            }
            this.f45920e0.r();
        } else {
            if (i10 != 475249515) {
                return;
            }
            if (!this.f45940y) {
                this.f45920e0.g(p(this.f45890F, this.f45891G));
                this.f45940y = true;
            }
            this.f45890F = null;
            this.f45891G = null;
        }
    }

    protected void u(int i10, double d10) {
        if (i10 == 181) {
            w(i10).f45961S = (int) d10;
            return;
        }
        if (i10 == 17545) {
            this.f45936u = (long) d10;
            return;
        }
        switch (i10) {
            case 21969:
                w(i10).f45948F = (float) d10;
                break;
            case 21970:
                w(i10).f45949G = (float) d10;
                break;
            case 21971:
                w(i10).f45950H = (float) d10;
                break;
            case 21972:
                w(i10).f45951I = (float) d10;
                break;
            case 21973:
                w(i10).f45952J = (float) d10;
                break;
            case 21974:
                w(i10).f45953K = (float) d10;
                break;
            case 21975:
                w(i10).f45954L = (float) d10;
                break;
            case 21976:
                w(i10).f45955M = (float) d10;
                break;
            case 21977:
                w(i10).f45956N = (float) d10;
                break;
            case 21978:
                w(i10).f45957O = (float) d10;
                break;
            default:
                switch (i10) {
                    case 30323:
                        w(i10).f45990u = (float) d10;
                        break;
                    case 30324:
                        w(i10).f45991v = (float) d10;
                        break;
                    case 30325:
                        w(i10).f45992w = (float) d10;
                        break;
                }
                break;
        }
    }

    protected c w(int i10) throws J {
        l(i10);
        return this.f45939x;
    }

    protected int x(int i10) {
        switch (i10) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21938:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    protected void y(c cVar, InterfaceC2473q interfaceC2473q, int i10) {
        if (cVar.f45977h != 1685485123 && cVar.f45977h != 1685480259) {
            interfaceC2473q.m(i10);
            return;
        }
        byte[] bArr = new byte[i10];
        cVar.f45958P = bArr;
        interfaceC2473q.readFully(bArr, 0, i10);
    }

    protected void z(c cVar, int i10, InterfaceC2473q interfaceC2473q, int i11) {
        if (i10 != 4 || !"V_VP9".equals(cVar.f45972c)) {
            interfaceC2473q.m(i11);
        } else {
            this.f45931p.X(i11);
            interfaceC2473q.readFully(this.f45931p.f(), 0, i11);
        }
    }

    e(p354z2.c cVar, int i10, E2.r.a aVar) {
        this.f45934s = -1L;
        this.f45935t = -9223372036854775807L;
        this.f45936u = -9223372036854775807L;
        this.f45937v = -9223372036854775807L;
        this.f45887C = -1L;
        this.f45888D = -1L;
        this.f45889E = -9223372036854775807L;
        this.f45911a = cVar;
        cVar.a(new b());
        this.f45921f = aVar;
        this.f45917d = (i10 & 1) == 0;
        this.f45919e = (i10 & 2) == 0;
        this.f45913b = new g();
        this.f45915c = new SparseArray();
        this.f45924i = new H(4);
        this.f45925j = new H(ByteBuffer.allocate(4).putInt(-1).array());
        this.f45926k = new H(4);
        this.f45922g = new H(h.f6546a);
        this.f45923h = new H(4);
        this.f45927l = new H();
        this.f45928m = new H();
        this.f45929n = new H(8);
        this.f45930o = new H();
        this.f45931p = new H();
        this.f45899O = new int[1];
    }

    @Override // p102h2.InterfaceC2472p
    public final void a() {
    }
}
