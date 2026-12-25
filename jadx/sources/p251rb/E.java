package p251rb;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum E {
    FINAL,
    SEALED,
    OPEN,
    ABSTRACT;


    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f42493w = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f42487q = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final E a(boolean z10, boolean z11, boolean z12) {
            if (z10) {
                return E.SEALED;
            }
            if (z11) {
                return E.ABSTRACT;
            }
            return z12 ? E.OPEN : E.FINAL;
        }

        private a() {
        }
    }
}
