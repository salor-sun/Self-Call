package p026bb;

import Ma.D;
import Ma.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p125ib.o;
import p125ib.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class K implements o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f27322q = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: bb.K$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C0372a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f27323a;

            static {
                int[] iArr = new int[q.values().length];
                try {
                    iArr[q.INVARIANT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[q.IN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[q.OUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f27323a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(o oVar) {
            n.g(oVar, "typeParameter");
            StringBuilder sb2 = new StringBuilder();
            int i10 = C0372a.f27323a[oVar.o().ordinal()];
            if (i10 == 1) {
                D d10 = D.f10906a;
            } else if (i10 == 2) {
                sb2.append("in ");
            } else {
                if (i10 != 3) {
                    throw new n();
                }
                sb2.append("out ");
            }
            sb2.append(oVar.getName());
            return sb2.toString();
        }

        private a() {
        }
    }
}
