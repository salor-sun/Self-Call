package com.google.android.gms.internal.play_billing;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class X1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final X1 f31593d = new X1(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final S2 f31594a = new N2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f31595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f31596c;

    private X1() {
    }

    static int a(EnumC2242p3 enumC2242p3, int i10, Object obj) {
        int iW = N1.w(i10 << 3);
        if (enumC2242p3 == EnumC2242p3.f31759B) {
            iW += iW;
        }
        return iW + b(enumC2242p3, obj);
    }

    static int b(EnumC2242p3 enumC2242p3, Object obj) {
        int iB;
        int iW;
        EnumC2242p3 enumC2242p4 = EnumC2242p3.f31769s;
        EnumC2247q3 enumC2247q3 = EnumC2247q3.INT;
        switch (enumC2242p3.ordinal()) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return N1.x(((Long) obj).longValue());
            case 3:
                return N1.x(((Long) obj).longValue());
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return N1.x(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                return 8;
            case 6:
                ((Integer) obj).getClass();
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                return 1;
            case 8:
                if (!(obj instanceof F1)) {
                    int i10 = AbstractC2222l3.f31711a;
                    iB = AbstractC2207i3.b((String) obj);
                    iW = N1.w(iB);
                } else {
                    iB = ((F1) obj).f();
                    iW = N1.w(iB);
                }
                break;
            case 9:
                return ((A2) obj).e();
            case 10:
                if (!(obj instanceof AbstractC2211j2)) {
                    return N1.v((A2) obj);
                }
                iB = ((AbstractC2211j2) obj).a();
                iW = N1.w(iB);
                break;
                break;
            case 11:
                if (!(obj instanceof F1)) {
                    iB = ((byte[]) obj).length;
                    iW = N1.w(iB);
                } else {
                    iB = ((F1) obj).f();
                    iW = N1.w(iB);
                }
                break;
            case 12:
                return N1.w(((Integer) obj).intValue());
            case 13:
                return obj instanceof InterfaceC2182e2 ? N1.x(((InterfaceC2182e2) obj).c()) : N1.x(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case 15:
                ((Long) obj).getClass();
                return 8;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                int iIntValue = ((Integer) obj).intValue();
                return N1.w((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return N1.x((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iW + iB;
    }

    static void e(N1 n10, EnumC2242p3 enumC2242p3, int i10, Object obj) {
        if (enumC2242p3 == EnumC2242p3.f31759B) {
            n10.q(i10, 3);
            ((A2) obj).f(n10);
            n10.q(i10, 4);
            return;
        }
        n10.q(i10, enumC2242p3.c());
        EnumC2247q3 enumC2247q3 = EnumC2247q3.INT;
        switch (enumC2242p3.ordinal()) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                n10.k(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                n10.i(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                n10.u(((Long) obj).longValue());
                break;
            case 3:
                n10.u(((Long) obj).longValue());
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                n10.m(((Integer) obj).intValue());
                break;
            case 5:
                n10.k(((Long) obj).longValue());
                break;
            case 6:
                n10.i(((Integer) obj).intValue());
                break;
            case 7:
                n10.c(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof F1)) {
                    n10.p((String) obj);
                } else {
                    n10.g((F1) obj);
                }
                break;
            case 9:
                ((A2) obj).f(n10);
                break;
            case 10:
                n10.n((A2) obj);
                break;
            case 11:
                if (!(obj instanceof F1)) {
                    byte[] bArr = (byte[]) obj;
                    n10.e(bArr, 0, bArr.length);
                } else {
                    n10.g((F1) obj);
                }
                break;
            case 12:
                n10.s(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC2182e2)) {
                    n10.m(((Integer) obj).intValue());
                } else {
                    n10.m(((InterfaceC2182e2) obj).c());
                }
                break;
            case 14:
                n10.i(((Integer) obj).intValue());
                break;
            case 15:
                n10.k(((Long) obj).longValue());
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                int iIntValue = ((Integer) obj).intValue();
                n10.s((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                n10.u((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0045 A[RETURN] */
    private static final void f(W1 w10, Object obj) {
        boolean z10;
        EnumC2242p3 enumC2242p3D = w10.d();
        obj.getClass();
        EnumC2242p3 enumC2242p3 = EnumC2242p3.f31769s;
        EnumC2247q3 enumC2247q3 = EnumC2247q3.INT;
        switch (enumC2242p3D.a().ordinal()) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                z10 = obj instanceof Integer;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w10.c()), w10.d().a(), obj.getClass().getName()));
            case 1:
                z10 = obj instanceof Long;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w10.c()), w10.d().a(), obj.getClass().getName()));
            case 2:
                z10 = obj instanceof Float;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w10.c()), w10.d().a(), obj.getClass().getName()));
            case 3:
                z10 = obj instanceof Double;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w10.c()), w10.d().a(), obj.getClass().getName()));
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                z10 = obj instanceof Boolean;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w10.c()), w10.d().a(), obj.getClass().getName()));
            case 5:
                z10 = obj instanceof String;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w10.c()), w10.d().a(), obj.getClass().getName()));
            case 6:
                if ((obj instanceof F1) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w10.c()), w10.d().a(), obj.getClass().getName()));
            case 7:
                if ((obj instanceof Integer) || (obj instanceof InterfaceC2182e2)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w10.c()), w10.d().a(), obj.getClass().getName()));
            case 8:
                if ((obj instanceof A2) || (obj instanceof AbstractC2211j2)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w10.c()), w10.d().a(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w10.c()), w10.d().a(), obj.getClass().getName()));
        }
    }

    public final void c() {
        if (this.f31595b) {
            return;
        }
        S2 s10 = this.f31594a;
        int iC = s10.c();
        for (int i10 = 0; i10 < iC; i10++) {
            Object value = s10.h(i10).getValue();
            if (value instanceof AbstractC2170c2) {
                ((AbstractC2170c2) value).B();
            }
        }
        Iterator it = s10.d().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof AbstractC2170c2) {
                ((AbstractC2170c2) value2).B();
            }
        }
        s10.a();
        this.f31595b = true;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        X1 x10 = new X1();
        S2 s10 = this.f31594a;
        int iC = s10.c();
        for (int i10 = 0; i10 < iC; i10++) {
            Map.Entry entryH = s10.h(i10);
            ((O2) entryH).a();
            x10.d(null, entryH.getValue());
        }
        for (Map.Entry entry : s10.d()) {
            android.support.v4.media.session.b.a(entry.getKey());
            x10.d(null, entry.getValue());
        }
        x10.f31596c = this.f31596c;
        return x10;
    }

    public final void d(W1 w10, Object obj) {
        if (!w10.e()) {
            f(w10, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = list.get(i10);
                f(w10, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof AbstractC2211j2) {
            this.f31596c = true;
        }
        this.f31594a.g(w10, obj);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X1)) {
            return false;
        }
        S2 s10 = this.f31594a;
        S2 s11 = ((X1) obj).f31594a;
        if (s10.size() != s11.size() || !s10.keySet().equals(s11.keySet())) {
            return false;
        }
        for (Map.Entry entry : s10.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = s11.get(key);
            if (value == obj2) {
                zEquals = true;
            } else if (value == null || obj2 == null) {
                zEquals = false;
            } else if (value instanceof AbstractC2211j2) {
                zEquals = value.equals(obj2);
            } else {
                zEquals = obj2 instanceof AbstractC2211j2 ? obj2.equals(value) : value.equals(obj2);
            }
            if (!zEquals) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f31594a.hashCode();
    }

    private X1(boolean z10) {
        c();
        c();
    }
}
