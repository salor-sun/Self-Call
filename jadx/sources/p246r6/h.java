package p246r6;

import G5.b;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public enum h {
    CREATE,
    UPDATE,
    DELETE;


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f42445v = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f42440q = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: r6.h$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0564a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f42446a;

            static {
                int[] iArr = new int[h.values().length];
                try {
                    iArr[h.CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[h.UPDATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[h.DELETE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f42446a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(h hVar) {
            n.g(hVar, "type");
            int i10 = C0564a.f42446a[hVar.ordinal()];
            if (i10 == 1) {
                return "create";
            }
            if (i10 == 2) {
                return "update";
            }
            if (i10 == 3) {
                return "delete";
            }
            throw new Ma.n();
        }

        private a() {
        }
    }

    static {
        b.a("LayoutAnimationType", G5.a.ERROR);
    }
}
