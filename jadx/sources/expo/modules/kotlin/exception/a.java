package expo.modules.kotlin.exception;

import T9.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p125ib.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C0461a f34980s = new C0461a(null);

    /* JADX INFO: renamed from: expo.modules.kotlin.exception.a$a, reason: collision with other inner class name */
    public static final class C0461a {
        public /* synthetic */ C0461a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(int i10) {
            int i11 = i10 % 100;
            String str = "th";
            if (11 > i11 || i11 >= 14) {
                int i12 = i10 % 10;
                if (i12 == 1) {
                    str = "st";
                } else if (i12 == 2) {
                    str = "nd";
                } else if (i12 == 3) {
                    str = "rd";
                }
            }
            return i10 + str;
        }

        private C0461a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(n nVar, int i10, String str, CodedException codedException) {
        super("The " + f34980s.a(i10 + 1) + " argument cannot be cast to type " + nVar + " (received " + str + ")", codedException);
        p026bb.n.g(nVar, "argDesiredType");
        p026bb.n.g(str, "providedType");
        p026bb.n.g(codedException, "cause");
    }
}
