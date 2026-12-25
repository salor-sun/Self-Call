package p336xc;

import Dc.b;
import Ma.n;
import Qa.e;
import Qa.g;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public enum P {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f45315v = Ta.a.a(a());

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45316a;

        static {
            int[] iArr = new int[P.values().length];
            try {
                iArr[P.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[P.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[P.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[P.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f45316a = iArr;
        }
    }

    public final void f(Function2 function2, Object obj, e eVar) {
        int i10 = a.f45316a[ordinal()];
        if (i10 == 1) {
            Dc.a.c(function2, obj, eVar);
            return;
        }
        if (i10 == 2) {
            g.b(function2, obj, eVar);
        } else if (i10 == 3) {
            b.a(function2, obj, eVar);
        } else if (i10 != 4) {
            throw new n();
        }
    }

    public final boolean g() {
        return this == LAZY;
    }
}
