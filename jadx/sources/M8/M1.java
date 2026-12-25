package M8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum M1 {
    UnknownReplacementMode("unknown-replacement-mode"),
    WithTimeProration("with-time-proration"),
    ChargeProratedPrice("charge-prorated-price"),
    ChargeFullPrice("charge-full-price"),
    WithoutProration("without-proration"),
    Deferred("deferred"),
    KeepExisting("keep-existing");


    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f9819A = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f9820r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f9829q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    M1(String str) {
        this.f9829q = str;
    }
}
