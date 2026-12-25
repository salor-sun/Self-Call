package Ma;

import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10922a;

        static {
            int[] iArr = new int[m.values().length];
            try {
                iArr[m.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10922a = iArr;
        }
    }

    public static Lazy a(m mVar, p012ab.a aVar) {
        p026bb.n.g(mVar, "mode");
        p026bb.n.g(aVar, "initializer");
        int i10 = a.f10922a[mVar.ordinal()];
        int i11 = 2;
        if (i10 == 1) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            return new t(aVar, defaultConstructorMarker, i11, defaultConstructorMarker);
        }
        if (i10 == 2) {
            return new s(aVar);
        }
        if (i10 == 3) {
            return new E(aVar);
        }
        throw new n();
    }

    public static Lazy b(p012ab.a aVar) {
        p026bb.n.g(aVar, "initializer");
        DefaultConstructorMarker defaultConstructorMarker = null;
        return new t(aVar, defaultConstructorMarker, 2, defaultConstructorMarker);
    }
}
