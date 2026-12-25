package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2268v0 extends AbstractC2253s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Unsafe f31808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f31809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f31810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final long f31811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final long f31812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final long f31813f;

    static {
        Unsafe unsafeH;
        try {
            try {
                unsafeH = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeH = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.play_billing.B0
                        @Override // java.security.PrivilegedExceptionAction
                        public final Object run() {
                            return C2268v0.h();
                        }
                    });
                } catch (Exception unused2) {
                    unsafeH = h();
                    Unsafe unsafe = unsafeH;
                }
            }
            try {
                f31810c = unsafeH.objectFieldOffset(AbstractC2278x0.class.getDeclaredField("s"));
                f31809b = unsafeH.objectFieldOffset(AbstractC2278x0.class.getDeclaredField("r"));
                f31811d = unsafeH.objectFieldOffset(AbstractC2278x0.class.getDeclaredField("q"));
                f31812e = unsafeH.objectFieldOffset(C2273w0.class.getDeclaredField("a"));
                f31813f = unsafeH.objectFieldOffset(C2273w0.class.getDeclaredField("b"));
                f31808a = unsafeH;
            } catch (NoSuchFieldException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11);
        }
    }

    /* synthetic */ C2268v0(C0 c10) {
        super(null);
    }

    static /* synthetic */ Unsafe h() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final C2239p0 a(AbstractC2278x0 abstractC2278x0, C2239p0 c2239p0) {
        C2239p0 c2239p1;
        do {
            c2239p1 = abstractC2278x0.f31832r;
            if (c2239p0 == c2239p1) {
                break;
            }
        } while (!e(abstractC2278x0, c2239p1, c2239p0));
        return c2239p1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final C2273w0 b(AbstractC2278x0 abstractC2278x0, C2273w0 c2273w0) {
        C2273w0 c2273w1;
        do {
            c2273w1 = abstractC2278x0.f31833s;
            if (c2273w0 == c2273w1) {
                break;
            }
        } while (!g(abstractC2278x0, c2273w1, c2273w0));
        return c2273w1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final void c(C2273w0 c2273w0, C2273w0 c2273w1) {
        f31808a.putObject(c2273w0, f31813f, c2273w1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    public final void d(C2273w0 c2273w0, Thread thread) {
        f31808a.putObject(c2273w0, f31812e, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final boolean e(AbstractC2278x0 abstractC2278x0, C2239p0 c2239p0, C2239p0 c2239p1) {
        return A0.a(f31808a, abstractC2278x0, f31809b, c2239p0, c2239p1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final boolean f(AbstractC2278x0 abstractC2278x0, Object obj, Object obj2) {
        return A0.a(f31808a, abstractC2278x0, f31811d, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2253s0
    final boolean g(AbstractC2278x0 abstractC2278x0, C2273w0 c2273w0, C2273w0 c2273w1) {
        return A0.a(f31808a, abstractC2278x0, f31810c, c2273w0, c2273w1);
    }
}
