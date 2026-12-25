package p260s6;

import Na.AbstractC1193n;
import com.facebook.react.uimanager.A;
import com.facebook.react.uimanager.B;
import com.facebook.react.uimanager.C2120q;
import com.facebook.react.uimanager.J;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f42904a = new j();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42905a;

        static {
            int[] iArr = new int[B.values().length];
            try {
                iArr[B.POINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[B.PERCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f42905a = iArr;
        }
    }

    private j() {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007e A[PHI: r6
      0x007e: PHI (r6v2 int) = (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v5 int) binds: [B:5:0x0013, B:8:0x0018, B:11:0x003d, B:12:0x003f, B:13:0x0041, B:24:0x0099, B:21:0x0089, B:17:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    private final List b(r[] rVarArr) {
        int i10;
        int i11;
        r[] rVarArr2 = rVarArr;
        List listR0 = AbstractC1193n.R0(rVarArr2);
        int i12 = 1;
        int length = rVarArr2.length - 1;
        int i13 = 1;
        int i14 = 0;
        while (i13 < length) {
            if (rVarArr2[i13].a() == null && (i11 = i13 + i14) >= i12) {
                int i15 = i11 - 1;
                Float fB = ((r) listR0.get(i15)).b();
                int i16 = i11 + 1;
                Float fB2 = ((r) listR0.get(i16)).b();
                Float fB3 = ((r) listR0.get(i11)).b();
                if (fB == null || fB2 == null || fB3 == null) {
                    i10 = length;
                } else {
                    float fFloatValue = fB3.floatValue() - fB.floatValue();
                    float fFloatValue2 = fB2.floatValue() - fB3.floatValue();
                    float fFloatValue3 = fB2.floatValue() - fB.floatValue();
                    Integer numA = ((r) listR0.get(i15)).a();
                    Integer numA2 = ((r) listR0.get(i16)).a();
                    if (C2120q.a(fFloatValue, fFloatValue2)) {
                        listR0.remove(i11);
                        i14--;
                    } else if (C2120q.a(fFloatValue, 0.0f)) {
                        ((r) listR0.get(i11)).c(numA2);
                    } else if (C2120q.a(fFloatValue2, 0.0f)) {
                        ((r) listR0.get(i11)).c(numA);
                    } else {
                        ArrayList arrayList = new ArrayList(9);
                        if (fFloatValue > fFloatValue2) {
                            int i17 = 0;
                            while (i17 < 7) {
                                arrayList.add(new r(null, Float.valueOf(fB.floatValue() + (((i17 + 7.0f) / 13.0f) * fFloatValue))));
                                i17++;
                                length = length;
                            }
                            i10 = length;
                            arrayList.add(new r(null, Float.valueOf(fB3.floatValue() + (0.33333334f * fFloatValue2))));
                            arrayList.add(new r(null, Float.valueOf(fB3.floatValue() + (fFloatValue2 * 0.6666667f))));
                        } else {
                            i10 = length;
                            arrayList.add(new r(null, Float.valueOf(fB.floatValue() + (0.33333334f * fFloatValue))));
                            arrayList.add(new r(null, Float.valueOf(fB.floatValue() + (0.6666667f * fFloatValue))));
                            for (int i18 = 0; i18 < 7; i18++) {
                                arrayList.add(new r(null, Float.valueOf(fB3.floatValue() + ((i18 / 13.0f) * fFloatValue2))));
                            }
                        }
                        double dLog = Math.log(0.5d) / ((double) ((float) Math.log(fFloatValue / fFloatValue3)));
                        Iterator it = arrayList.iterator();
                        n.f(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            n.f(next, "next(...)");
                            r rVar = (r) next;
                            if (rVar.b() != null) {
                                float fPow = (float) Math.pow((rVar.b().floatValue() - fB.floatValue()) / fFloatValue3, dLog);
                                if (Math.abs(fPow) <= Float.MAX_VALUE && !Float.isNaN(fPow) && numA != null) {
                                    int iIntValue = numA.intValue();
                                    if (numA2 != null) {
                                        rVar.c(Integer.valueOf(X0.a.c(iIntValue, numA2.intValue(), fPow)));
                                    }
                                }
                            }
                        }
                        listR0.remove(i11);
                        listR0.addAll(i11, arrayList);
                        i14 += 8;
                    }
                    i10 = length;
                }
            } else {
                i10 = length;
            }
            i13++;
            rVarArr2 = rVarArr;
            length = i10;
            i12 = 1;
        }
        return listR0;
    }

    private final Float c(A a10, float f10) {
        if (a10 == null) {
            return null;
        }
        int i10 = a.f42905a[a10.a().ordinal()];
        if (i10 == 1) {
            return Float.valueOf(J.i(a10.b(0.0f)) / f10);
        }
        if (i10 == 2) {
            return Float.valueOf(a10.b(1.0f));
        }
        throw new Ma.n();
    }

    public final List a(List list, float f10) {
        n.g(list, "colorStops");
        int size = list.size();
        r[] rVarArr = new r[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            rVarArr[i11] = new r(null, null, 3, null);
        }
        Float fC = c(((i) list.get(0)).b(), f10);
        float fFloatValue = fC != null ? fC.floatValue() : 0.0f;
        int size2 = list.size();
        int i12 = 0;
        boolean z10 = false;
        while (i12 < size2) {
            i iVar = (i) list.get(i12);
            Float fC2 = c(iVar.b(), f10);
            if (fC2 == null) {
                fC2 = i12 == 0 ? Float.valueOf(0.0f) : i12 == list.size() - 1 ? Float.valueOf(1.0f) : null;
            }
            if (fC2 != null) {
                fFloatValue = Math.max(fC2.floatValue(), fFloatValue);
                rVarArr[i12] = new r(iVar.a(), Float.valueOf(fFloatValue));
            } else {
                z10 = true;
            }
            i12++;
        }
        if (z10) {
            for (int i13 = 1; i13 < size; i13++) {
                Float fB = rVarArr[i13].b();
                Float fB2 = rVarArr[i10].b();
                int i14 = i13 - i10;
                int i15 = i14 - 1;
                if (fB != null && fB2 != null && i15 > 0) {
                    float fFloatValue2 = (fB.floatValue() - fB2.floatValue()) / i14;
                    if (1 <= i15) {
                        int i16 = 1;
                        while (true) {
                            int i17 = i10 + i16;
                            rVarArr[i17] = new r(((i) list.get(i17)).a(), Float.valueOf(fB2.floatValue() + (i16 * fFloatValue2)));
                            if (i16 == i15) {
                                break;
                            }
                            i16++;
                        }
                    }
                    i10 = i13;
                }
            }
        }
        return b(rVarArr);
    }
}
