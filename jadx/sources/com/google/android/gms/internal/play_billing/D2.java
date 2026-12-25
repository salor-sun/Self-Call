package com.google.android.gms.internal.play_billing;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class D2 implements L2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f31481l = new int[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Unsafe f31482m = AbstractC2195g3.g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f31483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f31484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f31486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A2 f31487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f31488f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f31489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f31490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f31491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Z2 f31492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final T1 f31493k;

    private D2(int[] iArr, Object[] objArr, int i10, int i11, A2 a10, boolean z10, int[] iArr2, int i12, int i13, F2 f10, C2236o2 c2236o2, Z2 z11, T1 t10, C2275w2 c2275w2) {
        this.f31483a = iArr;
        this.f31484b = objArr;
        this.f31485c = i10;
        this.f31486d = i11;
        this.f31489g = iArr2;
        this.f31490h = i12;
        this.f31491i = i13;
        this.f31492j = z11;
        this.f31493k = t10;
        this.f31487e = a10;
    }

    static C2159a3 A(Object obj) {
        AbstractC2170c2 abstractC2170c2 = (AbstractC2170c2) obj;
        C2159a3 c2159a3 = abstractC2170c2.zzc;
        if (c2159a3 != C2159a3.c()) {
            return c2159a3;
        }
        C2159a3 c2159a3F = C2159a3.f();
        abstractC2170c2.zzc = c2159a3F;
        return c2159a3F;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0260  */
    /* JADX WARN: Code duplicated, block: B:129:0x0264  */
    /* JADX WARN: Code duplicated, block: B:132:0x0282  */
    /* JADX WARN: Code duplicated, block: B:134:0x0286  */
    static D2 B(Class cls, InterfaceC2285y2 interfaceC2285y2, F2 f10, C2236o2 c2236o2, Z2 z10, T1 t10, C2275w2 c2275w2) {
        int i10;
        int iCharAt;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        char cCharAt;
        int i17;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        Field fieldO;
        int i31;
        char cCharAt8;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        Object obj;
        Field fieldO2;
        int i38;
        Object obj2;
        Field fieldO3;
        int i39;
        char cCharAt9;
        int i40;
        char cCharAt10;
        int i41;
        char cCharAt11;
        int i42;
        char cCharAt12;
        Unsafe unsafe = f31482m;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(interfaceC2285y2 instanceof K2)) {
            android.support.v4.media.session.b.a(interfaceC2285y2);
            throw null;
        }
        K2 k10 = (K2) interfaceC2285y2;
        String strA = k10.a();
        int length = strA.length();
        int i43 = 0;
        char c10 = 55296;
        if (strA.charAt(0) >= 55296) {
            int i44 = 1;
            while (true) {
                i10 = i44 + 1;
                if (strA.charAt(i44) < 55296) {
                    break;
                }
                i44 = i10;
            }
        } else {
            i10 = 1;
        }
        int i45 = i10 + 1;
        int iCharAt2 = strA.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i46 = iCharAt2 & 8191;
            int i47 = 13;
            while (true) {
                i42 = i45 + 1;
                cCharAt12 = strA.charAt(i45);
                if (cCharAt12 < 55296) {
                    break;
                }
                i46 |= (cCharAt12 & 8191) << i47;
                i47 += 13;
                i45 = i42;
            }
            iCharAt2 = i46 | (cCharAt12 << i47);
            i45 = i42;
        }
        if (iCharAt2 == 0) {
            iCharAt = 0;
            i14 = 0;
            i15 = 0;
            i11 = 0;
            i13 = 0;
            iArr = f31481l;
            i12 = 0;
        } else {
            int i48 = i45 + 1;
            int iCharAt3 = strA.charAt(i45);
            if (iCharAt3 >= 55296) {
                int i49 = iCharAt3 & 8191;
                int i50 = 13;
                while (true) {
                    i23 = i48 + 1;
                    cCharAt7 = strA.charAt(i48);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt7 & 8191) << i50;
                    i50 += 13;
                    i48 = i23;
                }
                iCharAt3 = i49 | (cCharAt7 << i50);
                i48 = i23;
            }
            int i51 = i48 + 1;
            int iCharAt4 = strA.charAt(i48);
            if (iCharAt4 >= 55296) {
                int i52 = iCharAt4 & 8191;
                int i53 = 13;
                while (true) {
                    i22 = i51 + 1;
                    cCharAt6 = strA.charAt(i51);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i22;
                }
                iCharAt4 = i52 | (cCharAt6 << i53);
                i51 = i22;
            }
            int i54 = i51 + 1;
            int iCharAt5 = strA.charAt(i51);
            if (iCharAt5 >= 55296) {
                int i55 = iCharAt5 & 8191;
                int i56 = 13;
                while (true) {
                    i21 = i54 + 1;
                    cCharAt5 = strA.charAt(i54);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i21;
                }
                iCharAt5 = i55 | (cCharAt5 << i56);
                i54 = i21;
            }
            int i57 = i54 + 1;
            int iCharAt6 = strA.charAt(i54);
            if (iCharAt6 >= 55296) {
                int i58 = iCharAt6 & 8191;
                int i59 = 13;
                while (true) {
                    i20 = i57 + 1;
                    cCharAt4 = strA.charAt(i57);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i20;
                }
                iCharAt6 = i58 | (cCharAt4 << i59);
                i57 = i20;
            }
            int i60 = i57 + 1;
            iCharAt = strA.charAt(i57);
            if (iCharAt >= 55296) {
                int i61 = iCharAt & 8191;
                int i62 = 13;
                while (true) {
                    i19 = i60 + 1;
                    cCharAt3 = strA.charAt(i60);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i19;
                }
                iCharAt = i61 | (cCharAt3 << i62);
                i60 = i19;
            }
            int i63 = i60 + 1;
            int iCharAt7 = strA.charAt(i60);
            if (iCharAt7 >= 55296) {
                int i64 = iCharAt7 & 8191;
                int i65 = 13;
                while (true) {
                    i18 = i63 + 1;
                    cCharAt2 = strA.charAt(i63);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt2 & 8191) << i65;
                    i65 += 13;
                    i63 = i18;
                }
                iCharAt7 = i64 | (cCharAt2 << i65);
                i63 = i18;
            }
            int i66 = i63 + 1;
            if (strA.charAt(i63) >= 55296) {
                while (true) {
                    i17 = i66 + 1;
                    if (strA.charAt(i66) < 55296) {
                        break;
                    }
                    i66 = i17;
                }
                i66 = i17;
            }
            int i67 = i66 + 1;
            int iCharAt8 = strA.charAt(i66);
            if (iCharAt8 >= 55296) {
                int i68 = iCharAt8 & 8191;
                int i69 = 13;
                while (true) {
                    i16 = i67 + 1;
                    cCharAt = strA.charAt(i67);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i68 |= (cCharAt & 8191) << i69;
                    i69 += 13;
                    i67 = i16;
                }
                iCharAt8 = i68 | (cCharAt << i69);
                i67 = i16;
            }
            i11 = iCharAt3 + iCharAt3 + iCharAt4;
            i43 = iCharAt3;
            iArr = new int[iCharAt8 + iCharAt7 + iCharAt3];
            i12 = iCharAt7;
            i45 = i67;
            i13 = iCharAt8;
            i14 = iCharAt5;
            i15 = iCharAt6;
        }
        Object[] objArrB = k10.b();
        Class<?> cls2 = k10.c().getClass();
        int i70 = i13 + i12;
        int i71 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i71];
        int i72 = i13;
        int i73 = i70;
        int i74 = 0;
        int i75 = 0;
        while (i45 < length) {
            int i76 = i45 + 1;
            int iCharAt9 = strA.charAt(i45);
            if (iCharAt9 >= c10) {
                int i77 = iCharAt9 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i41 = i78 + 1;
                    cCharAt11 = strA.charAt(i78);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i78 = i41;
                }
                iCharAt9 = i77 | (cCharAt11 << i79);
                i24 = i41;
            } else {
                i24 = i76;
            }
            int i80 = i24 + 1;
            int iCharAt10 = strA.charAt(i24);
            if (iCharAt10 >= c10) {
                int i81 = iCharAt10 & 8191;
                int i82 = i80;
                int i83 = 13;
                while (true) {
                    i40 = i82 + 1;
                    cCharAt10 = strA.charAt(i82);
                    if (cCharAt10 < c10) {
                        break;
                    }
                    i81 |= (cCharAt10 & 8191) << i83;
                    i83 += 13;
                    i82 = i40;
                }
                iCharAt10 = i81 | (cCharAt10 << i83);
                i25 = i40;
            } else {
                i25 = i80;
            }
            if ((iCharAt10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0) {
                iArr[i74] = i75;
                i74++;
            }
            int i84 = iCharAt10 & 255;
            K2 k11 = k10;
            int i85 = iCharAt10 & 2048;
            if (i84 >= 51) {
                int i86 = i25 + 1;
                int iCharAt11 = strA.charAt(i25);
                char c11 = 55296;
                if (iCharAt11 >= 55296) {
                    int i87 = iCharAt11 & 8191;
                    int i88 = i86;
                    int i89 = 13;
                    while (true) {
                        i39 = i88 + 1;
                        cCharAt9 = strA.charAt(i88);
                        if (cCharAt9 < c11) {
                            break;
                        }
                        i87 |= (cCharAt9 & 8191) << i89;
                        i89 += 13;
                        i88 = i39;
                        c11 = 55296;
                    }
                    iCharAt11 = i87 | (cCharAt9 << i89);
                    i34 = i39;
                } else {
                    i34 = i86;
                }
                int i90 = i34;
                int i91 = i84 - 51;
                i26 = length;
                if (i91 == 9 || i91 == 17) {
                    i35 = i11 + 1;
                    int i92 = i75 / 3;
                    objArr[i92 + i92 + 1] = objArrB[i11];
                } else {
                    if (i91 != 12) {
                        i36 = i85;
                    } else if (k11.g() == 1 || i85 != 0) {
                        i35 = i11 + 1;
                        int i93 = i75 / 3;
                        objArr[i93 + i93 + 1] = objArrB[i11];
                    } else {
                        i36 = 0;
                    }
                    i37 = iCharAt11 + iCharAt11;
                    obj = objArrB[i37];
                    int i94 = i36;
                    if (obj instanceof Field) {
                        fieldO2 = (Field) obj;
                    } else {
                        fieldO2 = O(cls2, (String) obj);
                        objArrB[i37] = fieldO2;
                        iArr[i73] = i75;
                        i73++;
                    }
                    int i95 = i43;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO2);
                    i38 = i37 + 1;
                    obj2 = objArrB[i38];
                    i27 = i95;
                    if (obj2 instanceof Field) {
                        fieldO3 = (Field) obj2;
                    } else {
                        fieldO3 = O(cls2, (String) obj2);
                        objArrB[i38] = fieldO3;
                    }
                    i25 = i90;
                    i30 = 0;
                    i28 = i11;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i29 = i94;
                }
                i11 = i35;
                i36 = i85;
                i37 = iCharAt11 + iCharAt11;
                obj = objArrB[i37];
                int i96 = i36;
                if (obj instanceof Field) {
                    fieldO2 = (Field) obj;
                } else {
                    fieldO2 = O(cls2, (String) obj);
                    objArrB[i37] = fieldO2;
                    iArr[i73] = i75;
                    i73++;
                }
                int i97 = i43;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldO2);
                i38 = i37 + 1;
                obj2 = objArrB[i38];
                i27 = i97;
                if (obj2 instanceof Field) {
                    fieldO3 = (Field) obj2;
                } else {
                    fieldO3 = O(cls2, (String) obj2);
                    objArrB[i38] = fieldO3;
                }
                i25 = i90;
                i30 = 0;
                i28 = i11;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                iObjectFieldOffset = iObjectFieldOffset4;
                i29 = i96;
            } else {
                i26 = length;
                i27 = i43;
                int i98 = i11 + 1;
                Field fieldO4 = O(cls2, (String) objArrB[i11]);
                if (i84 == 9 || i84 == 17) {
                    i28 = i98;
                    int i99 = i75 / 3;
                    objArr[i99 + i99 + 1] = fieldO4.getType();
                } else {
                    if (i84 == 27) {
                        i32 = 1;
                        i33 = i11 + 2;
                    } else if (i84 == 49) {
                        i33 = i11 + 2;
                        i32 = 1;
                    } else if (i84 == 12 || i84 == 30 || i84 == 44) {
                        i28 = i98;
                        if (k11.g() == 1 || i85 != 0) {
                            i33 = i11 + 2;
                            int i100 = i75 / 3;
                            objArr[i100 + i100 + 1] = objArrB[i28];
                            i28 = i33;
                        } else {
                            i85 = 0;
                        }
                    } else if (i84 == 50) {
                        int i101 = i11 + 2;
                        int i102 = i72 + 1;
                        iArr[i72] = i75;
                        int i103 = i75 / 3;
                        int i104 = i103 + i103;
                        objArr[i104] = objArrB[i98];
                        if (i85 != 0) {
                            i98 = i11 + 3;
                            objArr[i104 + 1] = objArrB[i101];
                            i72 = i102;
                            i28 = i98;
                        } else {
                            i72 = i102;
                            i85 = 0;
                            i28 = i101;
                        }
                    } else {
                        i28 = i98;
                    }
                    int i105 = i75 / 3;
                    objArr[i105 + i105 + i32] = objArrB[i98];
                    i28 = i33;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & 4096) == 0 || i84 > 17) {
                    i29 = i85;
                    i30 = 0;
                } else {
                    int i106 = i25 + 1;
                    int iCharAt12 = strA.charAt(i25);
                    if (iCharAt12 >= 55296) {
                        int i107 = iCharAt12 & 8191;
                        int i108 = 13;
                        while (true) {
                            i31 = i106 + 1;
                            cCharAt8 = strA.charAt(i106);
                            if (cCharAt8 < 55296) {
                                break;
                            }
                            i107 |= (cCharAt8 & 8191) << i108;
                            i108 += 13;
                            i106 = i31;
                        }
                        iCharAt12 = i107 | (cCharAt8 << i108);
                        i106 = i31;
                    }
                    int i109 = i27 + i27 + (iCharAt12 / 32);
                    Object obj3 = objArrB[i109];
                    if (obj3 instanceof Field) {
                        fieldO = (Field) obj3;
                    } else {
                        fieldO = O(cls2, (String) obj3);
                        objArrB[i109] = fieldO;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO);
                    i30 = iCharAt12 % 32;
                    i29 = i85;
                    iObjectFieldOffset = iObjectFieldOffset;
                    i25 = i106;
                }
            }
            int i110 = i75 + 1;
            iArr2[i75] = iCharAt9;
            int i111 = i75 + 2;
            iArr2[i110] = ((iCharAt10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? 536870912 : 0) | ((iCharAt10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? 268435456 : 0) | (i29 != 0 ? Integer.MIN_VALUE : 0) | (i84 << 20) | iObjectFieldOffset;
            i75 += 3;
            iArr2[i111] = (i30 << 20) | iObjectFieldOffset2;
            i45 = i25;
            k10 = k11;
            i11 = i28;
            strA = strA;
            length = i26;
            i43 = i27;
            c10 = 55296;
        }
        return new D2(iArr2, objArr, i14, i15, k10.c(), false, iArr, i13, i70, f10, c2236o2, z10, t10, c2275w2);
    }

    private static int C(Object obj, long j10) {
        return ((Integer) AbstractC2195g3.f(obj, j10)).intValue();
    }

    private final int D(int i10) {
        return this.f31483a[i10 + 2];
    }

    private final int E(int i10, int i11) {
        int[] iArr = this.f31483a;
        int length = (iArr.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = iArr[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static int F(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int G(int i10) {
        return this.f31483a[i10 + 1];
    }

    private static long H(Object obj, long j10) {
        return ((Long) AbstractC2195g3.f(obj, j10)).longValue();
    }

    private final InterfaceC2188f2 I(int i10) {
        int i11 = i10 / 3;
        return (InterfaceC2188f2) this.f31484b[i11 + i11 + 1];
    }

    private final L2 J(int i10) {
        Object[] objArr = this.f31484b;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        L2 l10 = (L2) objArr[i12];
        if (l10 != null) {
            return l10;
        }
        L2 l2B = H2.a().b((Class) objArr[i12 + 1]);
        objArr[i12] = l2B;
        return l2B;
    }

    private final Object K(Object obj, int i10, Object obj2, Z2 z10, Object obj3) {
        InterfaceC2188f2 interfaceC2188f2I;
        int i11 = this.f31483a[i10];
        Object objF = AbstractC2195g3.f(obj, G(i10) & 1048575);
        if (objF == null || (interfaceC2188f2I = I(i10)) == null) {
            return obj2;
        }
        C2260t2 c2260t2C = ((C2265u2) L(i10)).c();
        Iterator it = ((C2270v2) objF).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!interfaceC2188f2I.y(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = C2165b3.a(obj3);
                }
                int iB = C2265u2.b(c2260t2C, entry.getKey(), entry.getValue());
                F1 f10 = F1.f31501r;
                byte[] bArr = new byte[iB];
                K1 k10 = new K1(bArr, 0, iB);
                try {
                    C2265u2.e(k10, c2260t2C, entry.getKey(), entry.getValue());
                    ((C2159a3) obj2).j((i11 << 3) | 2, B1.a(k10, bArr));
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj2;
    }

    private final Object L(int i10) {
        int i11 = i10 / 3;
        return this.f31484b[i11 + i11];
    }

    private final Object M(Object obj, int i10) {
        L2 l2J = J(i10);
        int iG = G(i10) & 1048575;
        if (!q(obj, i10)) {
            return l2J.e();
        }
        Object object = f31482m.getObject(obj, iG);
        if (t(object)) {
            return object;
        }
        Object objE = l2J.e();
        if (object != null) {
            l2J.f(objE, object);
        }
        return objE;
    }

    private final Object N(Object obj, int i10, int i11) {
        L2 l2J = J(i11);
        if (!v(obj, i10, i11)) {
            return l2J.e();
        }
        Object object = f31482m.getObject(obj, G(i11) & 1048575);
        if (t(object)) {
            return object;
        }
        Object objE = l2J.e();
        if (object != null) {
            l2J.f(objE, object);
        }
        return objE;
    }

    private static Field O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e10);
        }
    }

    private static void P(Object obj) {
        if (!t(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void j(Object obj, Object obj2, int i10) {
        if (q(obj2, i10)) {
            int iG = G(i10) & 1048575;
            Unsafe unsafe = f31482m;
            long j10 = iG;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f31483a[i10] + " is present but null: " + obj2.toString());
            }
            L2 l2J = J(i10);
            if (!q(obj, i10)) {
                if (t(object)) {
                    Object objE = l2J.e();
                    l2J.f(objE, object);
                    unsafe.putObject(obj, j10, objE);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                l(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!t(object2)) {
                Object objE2 = l2J.e();
                l2J.f(objE2, object2);
                unsafe.putObject(obj, j10, objE2);
                object2 = objE2;
            }
            l2J.f(object2, object);
        }
    }

    private final void k(Object obj, Object obj2, int i10) {
        int[] iArr = this.f31483a;
        int i11 = iArr[i10];
        if (v(obj2, i11, i10)) {
            int iG = G(i10) & 1048575;
            Unsafe unsafe = f31482m;
            long j10 = iG;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2.toString());
            }
            L2 l2J = J(i10);
            if (!v(obj, i11, i10)) {
                if (t(object)) {
                    Object objE = l2J.e();
                    l2J.f(objE, object);
                    unsafe.putObject(obj, j10, objE);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!t(object2)) {
                Object objE2 = l2J.e();
                l2J.f(objE2, object2);
                unsafe.putObject(obj, j10, objE2);
                object2 = objE2;
            }
            l2J.f(object2, object);
        }
    }

    private final void l(Object obj, int i10) {
        int iD = D(i10);
        long j10 = 1048575 & iD;
        if (j10 == 1048575) {
            return;
        }
        AbstractC2195g3.n(obj, j10, (1 << (iD >>> 20)) | AbstractC2195g3.c(obj, j10));
    }

    private final void m(Object obj, int i10, int i11) {
        AbstractC2195g3.n(obj, D(i11) & 1048575, i10);
    }

    private final void n(Object obj, int i10, Object obj2) {
        f31482m.putObject(obj, G(i10) & 1048575, obj2);
        l(obj, i10);
    }

    private final void o(Object obj, int i10, int i11, Object obj2) {
        f31482m.putObject(obj, G(i11) & 1048575, obj2);
        m(obj, i10, i11);
    }

    private final boolean p(Object obj, Object obj2, int i10) {
        return q(obj, i10) == q(obj2, i10);
    }

    private final boolean q(Object obj, int i10) {
        int iD = D(i10);
        long j10 = iD & 1048575;
        if (j10 != 1048575) {
            return (AbstractC2195g3.c(obj, j10) & (1 << (iD >>> 20))) != 0;
        }
        int iG = G(i10);
        long j11 = iG & 1048575;
        switch (F(iG)) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                return Double.doubleToRawLongBits(AbstractC2195g3.a(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC2195g3.b(obj, j11)) != 0;
            case 2:
                return AbstractC2195g3.d(obj, j11) != 0;
            case 3:
                return AbstractC2195g3.d(obj, j11) != 0;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return AbstractC2195g3.c(obj, j11) != 0;
            case 5:
                return AbstractC2195g3.d(obj, j11) != 0;
            case 6:
                return AbstractC2195g3.c(obj, j11) != 0;
            case 7:
                return AbstractC2195g3.t(obj, j11);
            case 8:
                Object objF = AbstractC2195g3.f(obj, j11);
                if (objF instanceof String) {
                    return !((String) objF).isEmpty();
                }
                if (objF instanceof F1) {
                    return !F1.f31501r.equals(objF);
                }
                return w();
            case 9:
                return AbstractC2195g3.f(obj, j11) != null;
            case 10:
                return !F1.f31501r.equals(AbstractC2195g3.f(obj, j11));
            case 11:
                return AbstractC2195g3.c(obj, j11) != 0;
            case 12:
                return AbstractC2195g3.c(obj, j11) != 0;
            case 13:
                return AbstractC2195g3.c(obj, j11) != 0;
            case 14:
                return AbstractC2195g3.d(obj, j11) != 0;
            case 15:
                return AbstractC2195g3.c(obj, j11) != 0;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return AbstractC2195g3.d(obj, j11) != 0;
            case 17:
                return AbstractC2195g3.f(obj, j11) != null;
            default:
                return w();
        }
    }

    private final boolean r(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return q(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    private static boolean s(Object obj, int i10, L2 l10) {
        return l10.h(AbstractC2195g3.f(obj, i10 & 1048575));
    }

    private static boolean t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC2170c2) {
            return ((AbstractC2170c2) obj).k();
        }
        return true;
    }

    private final boolean u(Object obj, Object obj2, int i10) {
        long jD = D(i10) & 1048575;
        return AbstractC2195g3.c(obj, jD) == AbstractC2195g3.c(obj2, jD);
    }

    private final boolean v(Object obj, int i10, int i11) {
        return AbstractC2195g3.c(obj, (long) (D(i11) & 1048575)) == i10;
    }

    private boolean w() {
        throw new IllegalArgumentException();
    }

    private static final int x(byte[] bArr, int i10, int i11, EnumC2242p3 enumC2242p3, Class cls, C2264u1 c2264u1) {
        EnumC2242p3 enumC2242p4 = EnumC2242p3.f31769s;
        switch (enumC2242p3.ordinal()) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                int i12 = i10 + 8;
                c2264u1.f31803c = Double.valueOf(Double.longBitsToDouble(AbstractC2269v1.p(bArr, i10)));
                return i12;
            case 1:
                int i13 = i10 + 4;
                c2264u1.f31803c = Float.valueOf(Float.intBitsToFloat(AbstractC2269v1.b(bArr, i10)));
                return i13;
            case 2:
            case 3:
                int iL = AbstractC2269v1.l(bArr, i10, c2264u1);
                c2264u1.f31803c = Long.valueOf(c2264u1.f31802b);
                return iL;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 12:
            case 13:
                int i14 = AbstractC2269v1.i(bArr, i10, c2264u1);
                c2264u1.f31803c = Integer.valueOf(c2264u1.f31801a);
                return i14;
            case 5:
            case 15:
                int i15 = i10 + 8;
                c2264u1.f31803c = Long.valueOf(AbstractC2269v1.p(bArr, i10));
                return i15;
            case 6:
            case 14:
                int i16 = i10 + 4;
                c2264u1.f31803c = Integer.valueOf(AbstractC2269v1.b(bArr, i10));
                return i16;
            case 7:
                int iL2 = AbstractC2269v1.l(bArr, i10, c2264u1);
                c2264u1.f31803c = Boolean.valueOf(c2264u1.f31802b != 0);
                return iL2;
            case 8:
                return AbstractC2269v1.g(bArr, i10, c2264u1);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return AbstractC2269v1.d(H2.a().b(cls), bArr, i10, i11, c2264u1);
            case 11:
                return AbstractC2269v1.a(bArr, i10, c2264u1);
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                int i17 = AbstractC2269v1.i(bArr, i10, c2264u1);
                c2264u1.f31803c = Integer.valueOf(J1.a(c2264u1.f31801a));
                return i17;
            case 17:
                int iL3 = AbstractC2269v1.l(bArr, i10, c2264u1);
                c2264u1.f31803c = Long.valueOf(J1.b(c2264u1.f31802b));
                return iL3;
        }
    }

    private static final void y(int i10, Object obj, InterfaceC2251r3 interfaceC2251r3) {
        if (obj instanceof String) {
            interfaceC2251r3.h(i10, (String) obj);
        } else {
            interfaceC2251r3.k(i10, (F1) obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final int a(Object obj) {
        int i10;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i11;
        int iHashCode = 0;
        for (int i12 = 0; i12 < this.f31483a.length; i12 += 3) {
            int iG = G(i12);
            int iF = F(iG);
            if (iF <= 50 || iF >= 69) {
                long j10 = iG & 1048575;
                int iHashCode2 = 37;
                switch (iF) {
                    case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(AbstractC2195g3.a(obj, j10));
                        byte[] bArr = AbstractC2206i2.f31698a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 1:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(AbstractC2195g3.b(obj, j10));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 2:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = AbstractC2195g3.d(obj, j10);
                        byte[] bArr2 = AbstractC2206i2.f31698a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 3:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = AbstractC2195g3.d(obj, j10);
                        byte[] bArr3 = AbstractC2206i2.f31698a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = AbstractC2195g3.c(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 5:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = AbstractC2195g3.d(obj, j10);
                        byte[] bArr4 = AbstractC2206i2.f31698a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 6:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = AbstractC2195g3.c(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 7:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = AbstractC2206i2.a(AbstractC2195g3.t(obj, j10));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 8:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ((String) AbstractC2195g3.f(obj, j10)).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 9:
                        i11 = iHashCode * 53;
                        Object objF = AbstractC2195g3.f(obj, j10);
                        if (objF != null) {
                            iHashCode2 = objF.hashCode();
                        }
                        iHashCode = i11 + iHashCode2;
                        break;
                    case 10:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = AbstractC2195g3.f(obj, j10).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 11:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = AbstractC2195g3.c(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 12:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = AbstractC2195g3.c(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 13:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = AbstractC2195g3.c(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 14:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = AbstractC2195g3.d(obj, j10);
                        byte[] bArr5 = AbstractC2206i2.f31698a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 15:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = AbstractC2195g3.c(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = AbstractC2195g3.d(obj, j10);
                        byte[] bArr6 = AbstractC2206i2.f31698a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 17:
                        i11 = iHashCode * 53;
                        Object objF2 = AbstractC2195g3.f(obj, j10);
                        if (objF2 != null) {
                            iHashCode2 = objF2.hashCode();
                        }
                        iHashCode = i11 + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = AbstractC2195g3.f(obj, j10).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 50:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = AbstractC2195g3.f(obj, j10).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i13 = this.f31491i;
        while (true) {
            int[] iArr = this.f31489g;
            if (i13 >= iArr.length) {
                int iHashCode3 = (iHashCode * 53) + ((AbstractC2170c2) obj).zzc.hashCode();
                if (!this.f31488f) {
                    return iHashCode3;
                }
                android.support.v4.media.session.b.a(obj);
                throw null;
            }
            int i14 = iArr[i13];
            if (!v(obj, 0, i14)) {
                iHashCode = (iHashCode * 53) + AbstractC2195g3.f(obj, G(i14) & 1048575).hashCode();
            }
            i13++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.L2
    public final void b(Object obj) {
        if (t(obj)) {
            if (obj instanceof AbstractC2170c2) {
                AbstractC2170c2 abstractC2170c2 = (AbstractC2170c2) obj;
                abstractC2170c2.j(Integer.MAX_VALUE);
                abstractC2170c2.zza = 0;
                abstractC2170c2.h();
            }
            int[] iArr = this.f31483a;
            for (int i10 = 0; i10 < iArr.length; i10 += 3) {
                int iG = G(i10);
                int i11 = 1048575 & iG;
                int iF = F(iG);
                long j10 = i11;
                if (iF != 9) {
                    if (iF != 60 && iF != 68) {
                        switch (iF) {
                            case 17:
                                if (q(obj, i10)) {
                                    J(i10).b(f31482m.getObject(obj, j10));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((InterfaceC2200h2) AbstractC2195g3.f(obj, j10)).d();
                                break;
                            case 50:
                                Unsafe unsafe = f31482m;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((C2270v2) object).e();
                                    unsafe.putObject(obj, j10, object);
                                }
                                break;
                        }
                    } else if (v(obj, iArr[i10], i10)) {
                        J(i10).b(f31482m.getObject(obj, j10));
                    }
                } else if (q(obj, i10)) {
                    J(i10).b(f31482m.getObject(obj, j10));
                }
            }
            ((AbstractC2170c2) obj).zzc.h();
            if (this.f31488f) {
                android.support.v4.media.session.b.a(obj);
                throw null;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final void c(Object obj, InterfaceC2251r3 interfaceC2251r3) {
        int i10;
        D2 d10 = this;
        if (d10.f31488f) {
            android.support.v4.media.session.b.a(obj);
            throw null;
        }
        int[] iArr = d10.f31483a;
        Unsafe unsafe = f31482m;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < iArr.length) {
            int iG = d10.G(i13);
            int iF = F(iG);
            int i15 = iArr[i13];
            if (iF <= 17) {
                int i16 = iArr[i13 + 2];
                int i17 = i16 & i11;
                if (i17 != i12) {
                    i14 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = iG & i11;
            switch (iF) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.j(i15, AbstractC2195g3.a(obj, j10));
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 1:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.D(i15, AbstractC2195g3.b(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 2:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.e(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 3:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.C(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.i(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 5:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.J(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 6:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.x(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 7:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.b(i15, AbstractC2195g3.t(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 8:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        y(i15, unsafe.getObject(obj, j10), interfaceC2251r3);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 9:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.r(i15, unsafe.getObject(obj, j10), d10.J(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 10:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.k(i15, (F1) unsafe.getObject(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 11:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.I(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 12:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.A(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 13:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.y(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 14:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.d(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 15:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.t(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.n(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 17:
                    if (d10.r(obj, i13, i12, i14, i10)) {
                        interfaceC2251r3.v(i15, unsafe.getObject(obj, j10), d10.J(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 18:
                    M2.w(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 19:
                    M2.A(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 20:
                    M2.C(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 21:
                    M2.d(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 22:
                    M2.B(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 23:
                    M2.z(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 24:
                    M2.y(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 25:
                    M2.v(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 26:
                    int i18 = iArr[i13];
                    List list = (List) unsafe.getObject(obj, j10);
                    int i19 = M2.f31542b;
                    if (list != null && !list.isEmpty()) {
                        interfaceC2251r3.G(i18, list);
                    }
                    break;
                case 27:
                    int i20 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    L2 l2J = d10.J(i13);
                    int i21 = M2.f31542b;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i22 = 0; i22 < list2.size(); i22++) {
                            ((O1) interfaceC2251r3).r(i20, list2.get(i22), l2J);
                        }
                    }
                    break;
                case 28:
                    int i23 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    int i24 = M2.f31542b;
                    if (list3 != null && !list3.isEmpty()) {
                        interfaceC2251r3.a(i23, list3);
                    }
                    break;
                case 29:
                    M2.c(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 30:
                    M2.x(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 31:
                    M2.D(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    M2.E(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 33:
                    M2.a(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 34:
                    M2.b(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    d10 = this;
                    break;
                case 35:
                    M2.w(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 36:
                    M2.A(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 37:
                    M2.C(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 38:
                    M2.d(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 39:
                    M2.B(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 40:
                    M2.z(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 41:
                    M2.y(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 42:
                    M2.v(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 43:
                    M2.c(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 44:
                    M2.x(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 45:
                    M2.D(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 46:
                    M2.E(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 47:
                    M2.a(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 48:
                    M2.b(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2251r3, true);
                    break;
                case 49:
                    int i25 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    L2 l2J2 = d10.J(i13);
                    int i26 = M2.f31542b;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i27 = 0; i27 < list4.size(); i27++) {
                            ((O1) interfaceC2251r3).v(i25, list4.get(i27), l2J2);
                        }
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j10);
                    if (object != null) {
                        interfaceC2251r3.q(i15, ((C2265u2) d10.L(i13)).c(), (C2270v2) object);
                    }
                    break;
                case 51:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.j(i15, ((Double) AbstractC2195g3.f(obj, j10)).doubleValue());
                    }
                    break;
                case 52:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.D(i15, ((Float) AbstractC2195g3.f(obj, j10)).floatValue());
                    }
                    break;
                case 53:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.e(i15, H(obj, j10));
                    }
                    break;
                case 54:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.C(i15, H(obj, j10));
                    }
                    break;
                case 55:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.i(i15, C(obj, j10));
                    }
                    break;
                case 56:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.J(i15, H(obj, j10));
                    }
                    break;
                case 57:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.x(i15, C(obj, j10));
                    }
                    break;
                case 58:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.b(i15, ((Boolean) AbstractC2195g3.f(obj, j10)).booleanValue());
                    }
                    break;
                case 59:
                    if (d10.v(obj, i15, i13)) {
                        y(i15, unsafe.getObject(obj, j10), interfaceC2251r3);
                    }
                    break;
                case 60:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.r(i15, unsafe.getObject(obj, j10), d10.J(i13));
                    }
                    break;
                case 61:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.k(i15, (F1) unsafe.getObject(obj, j10));
                    }
                    break;
                case 62:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.I(i15, C(obj, j10));
                    }
                    break;
                case 63:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.A(i15, C(obj, j10));
                    }
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.y(i15, C(obj, j10));
                    }
                    break;
                case 65:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.d(i15, H(obj, j10));
                    }
                    break;
                case 66:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.t(i15, C(obj, j10));
                    }
                    break;
                case 67:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.n(i15, H(obj, j10));
                    }
                    break;
                case 68:
                    if (d10.v(obj, i15, i13)) {
                        interfaceC2251r3.v(i15, unsafe.getObject(obj, j10), d10.J(i13));
                    }
                    break;
            }
            i13 += 3;
            i11 = 1048575;
            d10 = this;
        }
        ((AbstractC2170c2) obj).zzc.k(interfaceC2251r3);
    }

    /* JADX WARN: Code duplicated, block: B:143:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f1  */
    @Override // com.google.android.gms.internal.play_billing.L2
    public final int d(Object obj) {
        int i10;
        int iW;
        int iW2;
        int iX;
        int iW3;
        int iW4;
        int iW5;
        int iB;
        int iW6;
        int iW7;
        int iB2;
        int iW8;
        int iF;
        int iM;
        int size;
        int iQ;
        int iW9;
        int iB3;
        int iW10;
        int iW11;
        int iW12;
        int iX2;
        int iK;
        int iW13;
        int iW14;
        int iF2;
        int iW15;
        int iW16;
        D2 d10 = this;
        Unsafe unsafe = f31482m;
        int i11 = 0;
        int i12 = 0;
        int iW17 = 0;
        int i13 = 1048575;
        while (true) {
            int[] iArr = d10.f31483a;
            if (i11 >= iArr.length) {
                int iA = iW17 + ((AbstractC2170c2) obj).zzc.a();
                if (!d10.f31488f) {
                    return iA;
                }
                android.support.v4.media.session.b.a(obj);
                throw null;
            }
            int iG = d10.G(i11);
            int iF3 = F(iG);
            int i14 = iArr[i11];
            int i15 = iArr[i11 + 2];
            int i16 = i15 & 1048575;
            if (iF3 <= 17) {
                if (i16 != i13) {
                    i12 = i16 == 1048575 ? 0 : unsafe.getInt(obj, i16);
                    i13 = i16;
                }
                i10 = 1 << (i15 >>> 20);
            } else {
                i10 = 0;
            }
            int i17 = iG & 1048575;
            if (iF3 >= Y1.f31623a0.c()) {
                Y1.f31636n0.c();
            }
            long j10 = i17;
            switch (iF3) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        iW17 += N1.w(i14 << 3) + 8;
                    }
                    break;
                case 1:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        iW = N1.w(i14 << 3);
                        iW4 = iW + 4;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 2:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        iW2 = N1.w(i14 << 3);
                        iX = N1.x(j11);
                        iW4 = iW2 + iX;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 3:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        long j12 = unsafe.getLong(obj, j10);
                        iW2 = N1.w(i14 << 3);
                        iX = N1.x(j12);
                        iW4 = iW2 + iX;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        long j13 = unsafe.getInt(obj, j10);
                        iW2 = N1.w(i14 << 3);
                        iX = N1.x(j13);
                        iW4 = iW2 + iX;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 5:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        iW3 = N1.w(i14 << 3);
                        iW4 = iW3 + 8;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 6:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        iW = N1.w(i14 << 3);
                        iW4 = iW + 4;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 7:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        iW4 = N1.w(i14 << 3) + 1;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 8:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        int i18 = i14 << 3;
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof F1) {
                            iW5 = N1.w(i18);
                            iB = ((F1) object).f();
                            iW6 = N1.w(iB);
                        } else {
                            iW5 = N1.w(i18);
                            int i19 = AbstractC2222l3.f31711a;
                            iB = AbstractC2207i3.b((String) object);
                            iW6 = N1.w(iB);
                        }
                        iW4 = iW5 + iW6 + iB;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 9:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        int i20 = i14 << 3;
                        Object object2 = unsafe.getObject(obj, j10);
                        L2 l2J = d10.J(i11);
                        int i21 = M2.f31542b;
                        iW7 = N1.w(i20);
                        iB2 = ((AbstractC2249r1) object2).b(l2J);
                        iW8 = N1.w(iB2);
                        iF = iW7 + iW8 + iB2;
                        iW17 += iF;
                    }
                    break;
                case 10:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        F1 f10 = (F1) unsafe.getObject(obj, j10);
                        iW5 = N1.w(i14 << 3);
                        iB = f10.f();
                        iW6 = N1.w(iB);
                        iW4 = iW5 + iW6 + iB;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 11:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        int i22 = unsafe.getInt(obj, j10);
                        iW2 = N1.w(i14 << 3);
                        iX = N1.w(i22);
                        iW4 = iW2 + iX;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 12:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        long j14 = unsafe.getInt(obj, j10);
                        iW2 = N1.w(i14 << 3);
                        iX = N1.x(j14);
                        iW4 = iW2 + iX;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 13:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        iW = N1.w(i14 << 3);
                        iW4 = iW + 4;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 14:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        iW3 = N1.w(i14 << 3);
                        iW4 = iW3 + 8;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 15:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        int i23 = unsafe.getInt(obj, j10);
                        iW2 = N1.w(i14 << 3);
                        iX = N1.w((i23 >> 31) ^ (i23 + i23));
                        iW4 = iW2 + iX;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        long j15 = unsafe.getLong(obj, j10);
                        iW2 = N1.w(i14 << 3);
                        iX = N1.x((j15 >> 63) ^ (j15 + j15));
                        iW4 = iW2 + iX;
                        iW17 += iW4;
                    }
                    d10 = this;
                    break;
                case 17:
                    if (d10.r(obj, i11, i13, i12, i10)) {
                        iF = M2.f(i14, (A2) unsafe.getObject(obj, j10), d10.J(i11));
                        iW17 += iF;
                    }
                    break;
                case 18:
                    iF = M2.j(i14, (List) unsafe.getObject(obj, j10), false);
                    iW17 += iF;
                    break;
                case 19:
                    iF = M2.h(i14, (List) unsafe.getObject(obj, j10), false);
                    iW17 += iF;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j10);
                    int i24 = M2.f31542b;
                    if (list.size() == 0) {
                        iM = 0;
                    } else {
                        iM = M2.m(list) + (list.size() * N1.w(i14 << 3));
                    }
                    iW17 += iM;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j10);
                    int i25 = M2.f31542b;
                    size = list2.size();
                    if (size == 0) {
                        iF = 0;
                    } else {
                        iQ = M2.q(list2);
                        iW9 = N1.w(i14 << 3);
                        iX2 = size * iW9;
                        iF = iQ + iX2;
                    }
                    iW17 += iF;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j10);
                    int i26 = M2.f31542b;
                    size = list3.size();
                    if (size == 0) {
                        iF = 0;
                    } else {
                        iQ = M2.l(list3);
                        iW9 = N1.w(i14 << 3);
                        iX2 = size * iW9;
                        iF = iQ + iX2;
                    }
                    iW17 += iF;
                    break;
                case 23:
                    iF = M2.j(i14, (List) unsafe.getObject(obj, j10), false);
                    iW17 += iF;
                    break;
                case 24:
                    iF = M2.h(i14, (List) unsafe.getObject(obj, j10), false);
                    iW17 += iF;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j10);
                    int i27 = M2.f31542b;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iF = 0;
                    } else {
                        iF = size2 * (N1.w(i14 << 3) + 1);
                    }
                    iW17 += iF;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j10);
                    int i28 = M2.f31542b;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iM = 0;
                    } else {
                        iM = N1.w(i14 << 3) * size3;
                        for (int i29 = 0; i29 < size3; i29++) {
                            Object obj2 = list5.get(i29);
                            if (obj2 instanceof F1) {
                                iB3 = ((F1) obj2).f();
                                iW10 = N1.w(iB3);
                            } else {
                                int i30 = AbstractC2222l3.f31711a;
                                iB3 = AbstractC2207i3.b((String) obj2);
                                iW10 = N1.w(iB3);
                            }
                            iM += iW10 + iB3;
                        }
                    }
                    iW17 += iM;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j10);
                    L2 l2J2 = d10.J(i11);
                    int i31 = M2.f31542b;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iW11 = 0;
                    } else {
                        iW11 = N1.w(i14 << 3) * size4;
                        for (int i32 = 0; i32 < size4; i32++) {
                            int iB4 = ((AbstractC2249r1) list6.get(i32)).b(l2J2);
                            iW11 += N1.w(iB4) + iB4;
                        }
                    }
                    iW17 += iW11;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j10);
                    int i33 = M2.f31542b;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iW12 = 0;
                    } else {
                        iW12 = size5 * N1.w(i14 << 3);
                        for (int i34 = 0; i34 < list7.size(); i34++) {
                            int iF4 = ((F1) list7.get(i34)).f();
                            iW12 += N1.w(iF4) + iF4;
                        }
                    }
                    iW17 += iW12;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j10);
                    int i35 = M2.f31542b;
                    size = list8.size();
                    if (size == 0) {
                        iF = 0;
                    } else {
                        iQ = M2.p(list8);
                        iW9 = N1.w(i14 << 3);
                        iX2 = size * iW9;
                        iF = iQ + iX2;
                    }
                    iW17 += iF;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j10);
                    int i36 = M2.f31542b;
                    size = list9.size();
                    if (size == 0) {
                        iF = 0;
                    } else {
                        iQ = M2.g(list9);
                        iW9 = N1.w(i14 << 3);
                        iX2 = size * iW9;
                        iF = iQ + iX2;
                    }
                    iW17 += iF;
                    break;
                case 31:
                    iF = M2.h(i14, (List) unsafe.getObject(obj, j10), false);
                    iW17 += iF;
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    iF = M2.j(i14, (List) unsafe.getObject(obj, j10), false);
                    iW17 += iF;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j10);
                    int i37 = M2.f31542b;
                    size = list10.size();
                    if (size == 0) {
                        iF = 0;
                    } else {
                        iQ = M2.n(list10);
                        iW9 = N1.w(i14 << 3);
                        iX2 = size * iW9;
                        iF = iQ + iX2;
                    }
                    iW17 += iF;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j10);
                    int i38 = M2.f31542b;
                    size = list11.size();
                    if (size == 0) {
                        iF = 0;
                    } else {
                        iQ = M2.o(list11);
                        iW9 = N1.w(i14 << 3);
                        iX2 = size * iW9;
                        iF = iQ + iX2;
                    }
                    iW17 += iF;
                    break;
                case 35:
                    iK = M2.k((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 36:
                    iK = M2.i((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 37:
                    iK = M2.m((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 38:
                    iK = M2.q((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 39:
                    iK = M2.l((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 40:
                    iK = M2.k((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 41:
                    iK = M2.i((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j10);
                    int i39 = M2.f31542b;
                    iK = list12.size();
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 43:
                    iK = M2.p((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 44:
                    iK = M2.g((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 45:
                    iK = M2.i((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 46:
                    iK = M2.k((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 47:
                    iK = M2.n((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 48:
                    iK = M2.o((List) unsafe.getObject(obj, j10));
                    if (iK > 0) {
                        iW13 = N1.w(i14 << 3);
                        iW14 = N1.w(iK);
                        iW12 = iW13 + iW14 + iK;
                        iW17 += iW12;
                    }
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j10);
                    L2 l2J3 = d10.J(i11);
                    int i40 = M2.f31542b;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iF2 = 0;
                    } else {
                        iF2 = 0;
                        for (int i41 = 0; i41 < size6; i41++) {
                            iF2 += M2.f(i14, (A2) list13.get(i41), l2J3);
                        }
                    }
                    iW17 += iF2;
                    break;
                case 50:
                    C2270v2 c2270v2 = (C2270v2) unsafe.getObject(obj, j10);
                    C2265u2 c2265u2 = (C2265u2) d10.L(i11);
                    if (c2270v2.isEmpty()) {
                        iM = 0;
                    } else {
                        iM = 0;
                        for (Map.Entry entry : c2270v2.entrySet()) {
                            iM += c2265u2.a(i14, entry.getKey(), entry.getValue());
                        }
                    }
                    iW17 += iM;
                    break;
                case 51:
                    if (d10.v(obj, i14, i11)) {
                        iW15 = N1.w(i14 << 3);
                        iF = iW15 + 8;
                        iW17 += iF;
                    }
                    break;
                case 52:
                    if (d10.v(obj, i14, i11)) {
                        iW16 = N1.w(i14 << 3);
                        iF = iW16 + 4;
                        iW17 += iF;
                    }
                    break;
                case 53:
                    if (d10.v(obj, i14, i11)) {
                        long jH = H(obj, j10);
                        iQ = N1.w(i14 << 3);
                        iX2 = N1.x(jH);
                        iF = iQ + iX2;
                        iW17 += iF;
                    }
                    break;
                case 54:
                    if (d10.v(obj, i14, i11)) {
                        long jH2 = H(obj, j10);
                        iQ = N1.w(i14 << 3);
                        iX2 = N1.x(jH2);
                        iF = iQ + iX2;
                        iW17 += iF;
                    }
                    break;
                case 55:
                    if (d10.v(obj, i14, i11)) {
                        long jC = C(obj, j10);
                        iQ = N1.w(i14 << 3);
                        iX2 = N1.x(jC);
                        iF = iQ + iX2;
                        iW17 += iF;
                    }
                    break;
                case 56:
                    if (d10.v(obj, i14, i11)) {
                        iW15 = N1.w(i14 << 3);
                        iF = iW15 + 8;
                        iW17 += iF;
                    }
                    break;
                case 57:
                    if (d10.v(obj, i14, i11)) {
                        iW16 = N1.w(i14 << 3);
                        iF = iW16 + 4;
                        iW17 += iF;
                    }
                    break;
                case 58:
                    if (d10.v(obj, i14, i11)) {
                        iF = N1.w(i14 << 3) + 1;
                        iW17 += iF;
                    }
                    break;
                case 59:
                    if (d10.v(obj, i14, i11)) {
                        int i42 = i14 << 3;
                        Object object3 = unsafe.getObject(obj, j10);
                        if (object3 instanceof F1) {
                            iW7 = N1.w(i42);
                            iB2 = ((F1) object3).f();
                            iW8 = N1.w(iB2);
                        } else {
                            iW7 = N1.w(i42);
                            int i43 = AbstractC2222l3.f31711a;
                            iB2 = AbstractC2207i3.b((String) object3);
                            iW8 = N1.w(iB2);
                        }
                        iF = iW7 + iW8 + iB2;
                        iW17 += iF;
                    }
                    break;
                case 60:
                    if (d10.v(obj, i14, i11)) {
                        int i44 = i14 << 3;
                        Object object4 = unsafe.getObject(obj, j10);
                        L2 l2J4 = d10.J(i11);
                        int i45 = M2.f31542b;
                        iW7 = N1.w(i44);
                        iB2 = ((AbstractC2249r1) object4).b(l2J4);
                        iW8 = N1.w(iB2);
                        iF = iW7 + iW8 + iB2;
                        iW17 += iF;
                    }
                    break;
                case 61:
                    if (d10.v(obj, i14, i11)) {
                        F1 f11 = (F1) unsafe.getObject(obj, j10);
                        iW7 = N1.w(i14 << 3);
                        iB2 = f11.f();
                        iW8 = N1.w(iB2);
                        iF = iW7 + iW8 + iB2;
                        iW17 += iF;
                    }
                    break;
                case 62:
                    if (d10.v(obj, i14, i11)) {
                        int iC = C(obj, j10);
                        iQ = N1.w(i14 << 3);
                        iX2 = N1.w(iC);
                        iF = iQ + iX2;
                        iW17 += iF;
                    }
                    break;
                case 63:
                    if (d10.v(obj, i14, i11)) {
                        long jC2 = C(obj, j10);
                        iQ = N1.w(i14 << 3);
                        iX2 = N1.x(jC2);
                        iF = iQ + iX2;
                        iW17 += iF;
                    }
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                    if (d10.v(obj, i14, i11)) {
                        iW16 = N1.w(i14 << 3);
                        iF = iW16 + 4;
                        iW17 += iF;
                    }
                    break;
                case 65:
                    if (d10.v(obj, i14, i11)) {
                        iW15 = N1.w(i14 << 3);
                        iF = iW15 + 8;
                        iW17 += iF;
                    }
                    break;
                case 66:
                    if (d10.v(obj, i14, i11)) {
                        int iC2 = C(obj, j10);
                        iQ = N1.w(i14 << 3);
                        iX2 = N1.w((iC2 >> 31) ^ (iC2 + iC2));
                        iF = iQ + iX2;
                        iW17 += iF;
                    }
                    break;
                case 67:
                    if (d10.v(obj, i14, i11)) {
                        long jH3 = H(obj, j10);
                        iQ = N1.w(i14 << 3);
                        iX2 = N1.x((jH3 >> 63) ^ (jH3 + jH3));
                        iF = iQ + iX2;
                        iW17 += iF;
                    }
                    break;
                case 68:
                    if (d10.v(obj, i14, i11)) {
                        iF = M2.f(i14, (A2) unsafe.getObject(obj, j10), d10.J(i11));
                        iW17 += iF;
                    }
                    break;
            }
            i11 += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final Object e() {
        return ((AbstractC2170c2) this.f31487e).u();
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final void f(Object obj, Object obj2) {
        P(obj);
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f31483a;
            if (i10 >= iArr.length) {
                M2.u(this.f31492j, obj, obj2);
                if (this.f31488f) {
                    M2.t(this.f31493k, obj, obj2);
                    return;
                }
                return;
            }
            int iG = G(i10);
            int i11 = 1048575 & iG;
            int iF = F(iG);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iF) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.l(obj, j10, AbstractC2195g3.a(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 1:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.m(obj, j10, AbstractC2195g3.b(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 2:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.o(obj, j10, AbstractC2195g3.d(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 3:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.o(obj, j10, AbstractC2195g3.d(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.n(obj, j10, AbstractC2195g3.c(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 5:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.o(obj, j10, AbstractC2195g3.d(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 6:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.n(obj, j10, AbstractC2195g3.c(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 7:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.k(obj, j10, AbstractC2195g3.t(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 8:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.p(obj, j10, AbstractC2195g3.f(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 9:
                    j(obj, obj2, i10);
                    break;
                case 10:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.p(obj, j10, AbstractC2195g3.f(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 11:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.n(obj, j10, AbstractC2195g3.c(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 12:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.n(obj, j10, AbstractC2195g3.c(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 13:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.n(obj, j10, AbstractC2195g3.c(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 14:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.o(obj, j10, AbstractC2195g3.d(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 15:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.n(obj, j10, AbstractC2195g3.c(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    if (q(obj2, i10)) {
                        AbstractC2195g3.o(obj, j10, AbstractC2195g3.d(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 17:
                    j(obj, obj2, i10);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    InterfaceC2200h2 interfaceC2200h2I = (InterfaceC2200h2) AbstractC2195g3.f(obj, j10);
                    InterfaceC2200h2 interfaceC2200h2 = (InterfaceC2200h2) AbstractC2195g3.f(obj2, j10);
                    int size = interfaceC2200h2I.size();
                    int size2 = interfaceC2200h2.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC2200h2I.g()) {
                            interfaceC2200h2I = interfaceC2200h2I.i(size2 + size);
                        }
                        interfaceC2200h2I.addAll(interfaceC2200h2);
                    }
                    if (size > 0) {
                        interfaceC2200h2 = interfaceC2200h2I;
                    }
                    AbstractC2195g3.p(obj, j10, interfaceC2200h2);
                    break;
                case 50:
                    int i13 = M2.f31542b;
                    AbstractC2195g3.p(obj, j10, C2275w2.a(AbstractC2195g3.f(obj, j10), AbstractC2195g3.f(obj2, j10)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (v(obj2, i12, i10)) {
                        AbstractC2195g3.p(obj, j10, AbstractC2195g3.f(obj2, j10));
                        m(obj, i12, i10);
                    }
                    break;
                case 60:
                    k(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                case 65:
                case 66:
                case 67:
                    if (v(obj2, i12, i10)) {
                        AbstractC2195g3.p(obj, j10, AbstractC2195g3.f(obj2, j10));
                        m(obj, i12, i10);
                    }
                    break;
                case 68:
                    k(obj, obj2, i10);
                    break;
            }
            i10 += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final boolean g(Object obj, Object obj2) {
        boolean zE;
        for (int i10 = 0; i10 < this.f31483a.length; i10 += 3) {
            int iG = G(i10);
            int iF = F(iG);
            if (iF <= 50 || iF >= 69) {
                long j10 = iG & 1048575;
                switch (iF) {
                    case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                        if (!p(obj, obj2, i10) || Double.doubleToLongBits(AbstractC2195g3.a(obj, j10)) != Double.doubleToLongBits(AbstractC2195g3.a(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 1:
                        if (!p(obj, obj2, i10) || Float.floatToIntBits(AbstractC2195g3.b(obj, j10)) != Float.floatToIntBits(AbstractC2195g3.b(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 2:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.d(obj, j10) != AbstractC2195g3.d(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 3:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.d(obj, j10) != AbstractC2195g3.d(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.c(obj, j10) != AbstractC2195g3.c(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 5:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.d(obj, j10) != AbstractC2195g3.d(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 6:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.c(obj, j10) != AbstractC2195g3.c(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 7:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.t(obj, j10) != AbstractC2195g3.t(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 8:
                        if (!p(obj, obj2, i10) || !M2.e(AbstractC2195g3.f(obj, j10), AbstractC2195g3.f(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 9:
                        if (!p(obj, obj2, i10) || !M2.e(AbstractC2195g3.f(obj, j10), AbstractC2195g3.f(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 10:
                        if (!p(obj, obj2, i10) || !M2.e(AbstractC2195g3.f(obj, j10), AbstractC2195g3.f(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 11:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.c(obj, j10) != AbstractC2195g3.c(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 12:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.c(obj, j10) != AbstractC2195g3.c(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 13:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.c(obj, j10) != AbstractC2195g3.c(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 14:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.d(obj, j10) != AbstractC2195g3.d(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 15:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.c(obj, j10) != AbstractC2195g3.c(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        if (!p(obj, obj2, i10) || AbstractC2195g3.d(obj, j10) != AbstractC2195g3.d(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 17:
                        if (!p(obj, obj2, i10) || !M2.e(AbstractC2195g3.f(obj, j10), AbstractC2195g3.f(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zE = M2.e(AbstractC2195g3.f(obj, j10), AbstractC2195g3.f(obj2, j10));
                        break;
                    case 50:
                        zE = M2.e(AbstractC2195g3.f(obj, j10), AbstractC2195g3.f(obj2, j10));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        if (!u(obj, obj2, i10) || !M2.e(AbstractC2195g3.f(obj, j10), AbstractC2195g3.f(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    default:
                        continue;
                }
                if (!zE) {
                    return false;
                }
            }
        }
        int i11 = this.f31491i;
        while (true) {
            int[] iArr = this.f31489g;
            if (i11 >= iArr.length) {
                if (!((AbstractC2170c2) obj).zzc.equals(((AbstractC2170c2) obj2).zzc)) {
                    return false;
                }
                if (!this.f31488f) {
                    return true;
                }
                android.support.v4.media.session.b.a(obj);
                throw null;
            }
            int i12 = iArr[i11];
            if (!u(obj, obj2, i12)) {
                return false;
            }
            if (!v(obj, 0, i12)) {
                long jG = G(i12) & 1048575;
                if (!M2.e(AbstractC2195g3.f(obj, jG), AbstractC2195g3.f(obj2, jG))) {
                    return false;
                }
            }
            i11++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7 A[LOOP:2: B:53:0x00d6->B:58:0x00e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00fc A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.L2
    public final boolean h(Object obj) {
        int i10;
        int i11;
        int i12;
        List list;
        L2 l2J;
        int i13;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1048575;
        while (true) {
            L2 l2B = null;
            if (i15 >= this.f31490h) {
                if (!this.f31488f) {
                    return true;
                }
                android.support.v4.media.session.b.a(obj);
                throw null;
            }
            int i17 = this.f31489g[i15];
            int iG = G(i17);
            int[] iArr = this.f31483a;
            int i18 = iArr[i17 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i16) {
                if (i19 != 1048575) {
                    i14 = f31482m.getInt(obj, i19);
                }
                i10 = i14;
                i16 = i19;
            } else {
                i10 = i14;
            }
            if ((268435456 & iG) != 0) {
                i11 = i17;
                i12 = i16;
                if (!r(obj, i11, i12, i10, i20)) {
                    return false;
                }
            } else {
                i11 = i17;
                i12 = i16;
            }
            int iF = F(iG);
            if (iF == 9 || iF == 17) {
                if (r(obj, i11, i12, i10, i20) && !s(obj, iG, J(i11))) {
                    return false;
                }
            } else if (iF == 27) {
                list = (List) AbstractC2195g3.f(obj, iG & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    l2J = J(i11);
                    for (i13 = 0; i13 < list.size(); i13++) {
                        if (!l2J.h(list.get(i13))) {
                            return false;
                        }
                    }
                }
            } else if (iF == 60 || iF == 68) {
                if (v(obj, iArr[i11], i11) && !s(obj, iG, J(i11))) {
                    return false;
                }
            } else if (iF == 49) {
                list = (List) AbstractC2195g3.f(obj, iG & 1048575);
                if (list.isEmpty()) {
                    l2J = J(i11);
                    while (i13 < list.size()) {
                        if (!l2J.h(list.get(i13))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iF != 50) {
                continue;
            } else {
                C2270v2 c2270v2 = (C2270v2) AbstractC2195g3.f(obj, iG & 1048575);
                if (!c2270v2.isEmpty() && ((C2265u2) L(i11)).c().f31799c.a() == EnumC2247q3.MESSAGE) {
                    for (Object obj2 : c2270v2.values()) {
                        if (l2B == null) {
                            l2B = H2.a().b(obj2.getClass());
                        }
                        if (!l2B.h(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i15++;
            i16 = i12;
            i14 = i10;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.L2
    public final void i(Object obj, byte[] bArr, int i10, int i11, C2264u1 c2264u1) {
        z(obj, bArr, i10, i11, 0, c2264u1);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 37981. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int z(java.lang.Object r35, byte[] r36, int r37, int r38, int r39, com.google.android.gms.internal.play_billing.C2264u1 r40) {
        /*
            Method dump skipped, instruction units count: 3798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.D2.z(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.u1):int");
    }
}
