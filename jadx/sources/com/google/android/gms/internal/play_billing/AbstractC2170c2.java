package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2170c2 extends AbstractC2249r1 {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C2159a3 zzc = C2159a3.c();

    protected static Object A(A2 a10, String str, Object[] objArr) {
        return new K2(a10, str, objArr);
    }

    protected static void i(Class cls, AbstractC2170c2 abstractC2170c2) {
        abstractC2170c2.h();
        zzb.put(cls, abstractC2170c2);
    }

    private final int l(L2 l10) {
        return H2.a().b(getClass()).d(this);
    }

    private static AbstractC2170c2 m(AbstractC2170c2 abstractC2170c2, byte[] bArr, int i10, int i11, S1 s10) throws C2226m2 {
        if (i11 == 0) {
            return abstractC2170c2;
        }
        AbstractC2170c2 abstractC2170c2U = abstractC2170c2.u();
        try {
            L2 l2B = H2.a().b(abstractC2170c2U.getClass());
            l2B.i(abstractC2170c2U, bArr, 0, i11, new C2264u1(s10));
            l2B.b(abstractC2170c2U);
            return abstractC2170c2U;
        } catch (Y2 e10) {
            throw e10.a();
        } catch (C2226m2 e11) {
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof C2226m2) {
                throw ((C2226m2) e12.getCause());
            }
            throw new C2226m2(e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new C2226m2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private static final boolean n(AbstractC2170c2 abstractC2170c2, boolean z10) {
        byte bByteValue = ((Byte) abstractC2170c2.o(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zH = H2.a().b(abstractC2170c2.getClass()).h(abstractC2170c2);
        if (z10) {
            abstractC2170c2.o(2, true != zH ? null : abstractC2170c2, null);
        }
        return zH;
    }

    static AbstractC2170c2 t(Class cls) {
        Map map = zzb;
        AbstractC2170c2 abstractC2170c2 = (AbstractC2170c2) map.get(cls);
        if (abstractC2170c2 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC2170c2 = (AbstractC2170c2) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC2170c2 != null) {
            return abstractC2170c2;
        }
        AbstractC2170c2 abstractC2170c3 = (AbstractC2170c2) ((AbstractC2170c2) AbstractC2195g3.e(cls)).o(6, null, null);
        if (abstractC2170c3 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC2170c3);
        return abstractC2170c3;
    }

    protected static AbstractC2170c2 v(AbstractC2170c2 abstractC2170c2, byte[] bArr) throws C2226m2 {
        int length = bArr.length;
        S1 s10 = S1.f31567b;
        int i10 = AbstractC2259t1.f31796a;
        AbstractC2170c2 abstractC2170c2M = m(abstractC2170c2, bArr, 0, length, S1.f31567b);
        if (abstractC2170c2M == null || n(abstractC2170c2M, true)) {
            return abstractC2170c2M;
        }
        throw new Y2(abstractC2170c2M).a();
    }

    protected static InterfaceC2194g2 w() {
        return C2176d2.j();
    }

    protected static InterfaceC2200h2 x() {
        return I2.f();
    }

    static Object y(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected final void B() {
        H2.a().b(getClass()).b(this);
        h();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2249r1
    final int b(L2 l10) {
        if (k()) {
            int iD = l10.d(this);
            if (iD >= 0) {
                return iD;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iD);
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iD2 = l10.d(this);
        if (iD2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iD2;
            return iD2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iD2);
    }

    @Override // com.google.android.gms.internal.play_billing.A2
    public final /* synthetic */ InterfaceC2290z2 c() {
        return (AbstractC2158a2) o(5, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.B2
    public final /* synthetic */ A2 d() {
        return (AbstractC2170c2) o(6, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.A2
    public final int e() {
        if (k()) {
            int iL = l(null);
            if (iL >= 0) {
                return iL;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iL);
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iL2 = l(null);
        if (iL2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iL2;
            return iL2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iL2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return H2.a().b(getClass()).g(this, (AbstractC2170c2) obj);
    }

    @Override // com.google.android.gms.internal.play_billing.A2
    public final void f(N1 n10) {
        H2.a().b(getClass()).c(this, O1.L(n10));
    }

    final void h() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (k()) {
            return p();
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iP = p();
        this.zza = iP;
        return iP;
    }

    final void j(int i10) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final boolean k() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    protected abstract Object o(int i10, Object obj, Object obj2);

    final int p() {
        return H2.a().b(getClass()).a(this);
    }

    public final boolean q() {
        return n(this, true);
    }

    protected final AbstractC2158a2 r() {
        return (AbstractC2158a2) o(5, null, null);
    }

    public final AbstractC2158a2 s() {
        AbstractC2158a2 abstractC2158a2 = (AbstractC2158a2) o(5, null, null);
        abstractC2158a2.i(this);
        return abstractC2158a2;
    }

    public final String toString() {
        return C2.a(this, super.toString());
    }

    final AbstractC2170c2 u() {
        return (AbstractC2170c2) o(4, null, null);
    }
}
