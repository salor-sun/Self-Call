package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC2195g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f31685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f31686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f31687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC2189f3 f31688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f31689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final boolean f31690f;

    static {
        boolean z10;
        AbstractC2189f3 abstractC2189f3;
        Unsafe unsafeG = g();
        f31685a = unsafeG;
        int i10 = AbstractC2259t1.f31796a;
        f31686b = Memory.class;
        Class cls = Long.TYPE;
        boolean zS = s(cls);
        f31687c = zS;
        Class cls2 = Integer.TYPE;
        boolean zS2 = s(cls2);
        AbstractC2189f3 c2177d3 = null;
        if (unsafeG != null) {
            if (zS) {
                c2177d3 = new C2183e3(unsafeG);
            } else if (zS2) {
                c2177d3 = new C2177d3(unsafeG);
            }
        }
        f31688d = c2177d3;
        if (c2177d3 != null) {
            try {
                Class<?> cls3 = c2177d3.f31680a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                w();
            } catch (Throwable th) {
                h(th);
            }
        }
        AbstractC2189f3 abstractC2189f4 = f31688d;
        if (abstractC2189f4 == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls4 = abstractC2189f4.f31680a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z10 = true;
            } catch (Throwable th2) {
                h(th2);
                z10 = false;
            }
        }
        f31689e = z10;
        u(byte[].class);
        u(boolean[].class);
        v(boolean[].class);
        u(int[].class);
        v(int[].class);
        u(long[].class);
        v(long[].class);
        u(float[].class);
        v(float[].class);
        u(double[].class);
        v(double[].class);
        u(Object[].class);
        v(Object[].class);
        Field fieldW = w();
        if (fieldW != null && (abstractC2189f3 = f31688d) != null) {
            abstractC2189f3.f31680a.objectFieldOffset(fieldW);
        }
        f31690f = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    static double a(Object obj, long j10) {
        return f31688d.a(obj, j10);
    }

    static float b(Object obj, long j10) {
        return f31688d.b(obj, j10);
    }

    static int c(Object obj, long j10) {
        return f31688d.f31680a.getInt(obj, j10);
    }

    static long d(Object obj, long j10) {
        return f31688d.f31680a.getLong(obj, j10);
    }

    static Object e(Class cls) {
        try {
            return f31685a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    static Object f(Object obj, long j10) {
        return f31688d.f31680a.getObject(obj, j10);
    }

    static Unsafe g() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new C2171c3());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(AbstractC2195g3.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void h(Throwable th) {
        Logger.getLogger(AbstractC2195g3.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static /* synthetic */ void i(Object obj, long j10, boolean z10) {
        Unsafe unsafe = f31688d.f31680a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((z10 ? 1 : 0) << i11) | ((~(255 << i11)) & i10));
    }

    static /* synthetic */ void j(Object obj, long j10, boolean z10) {
        Unsafe unsafe = f31688d.f31680a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((z10 ? 1 : 0) << i10) | ((~(255 << i10)) & unsafe.getInt(obj, j11)));
    }

    static void k(Object obj, long j10, boolean z10) {
        f31688d.c(obj, j10, z10);
    }

    static void l(Object obj, long j10, double d10) {
        f31688d.d(obj, j10, d10);
    }

    static void m(Object obj, long j10, float f10) {
        f31688d.e(obj, j10, f10);
    }

    static void n(Object obj, long j10, int i10) {
        f31688d.f31680a.putInt(obj, j10, i10);
    }

    static void o(Object obj, long j10, long j11) {
        f31688d.f31680a.putLong(obj, j10, j11);
    }

    static void p(Object obj, long j10, Object obj2) {
        f31688d.f31680a.putObject(obj, j10, obj2);
    }

    static /* bridge */ /* synthetic */ boolean q(Object obj, long j10) {
        return ((byte) ((f31688d.f31680a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean r(Object obj, long j10) {
        return ((byte) ((f31688d.f31680a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    static boolean s(Class cls) {
        int i10 = AbstractC2259t1.f31796a;
        try {
            Class cls2 = f31686b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static boolean t(Object obj, long j10) {
        return f31688d.f(obj, j10);
    }

    private static int u(Class cls) {
        if (f31689e) {
            return f31688d.f31680a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int v(Class cls) {
        if (f31689e) {
            return f31688d.f31680a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field w() {
        int i10 = AbstractC2259t1.f31796a;
        Field fieldX = x(Buffer.class, "effectiveDirectAddress");
        if (fieldX != null) {
            return fieldX;
        }
        Field fieldX2 = x(Buffer.class, "address");
        if (fieldX2 == null || fieldX2.getType() != Long.TYPE) {
            return null;
        }
        return fieldX2;
    }

    private static Field x(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
