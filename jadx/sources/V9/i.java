package V9;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum i {
    Int8Array(0, 1, null),
    Int16Array(0, 1, null),
    Int32Array(0, 1, null),
    Uint8Array(0, 1, null),
    Uint8ClampedArray(0, 1, null),
    Uint16Array(0, 1, null),
    Uint32Array(0, 1, null),
    Float32Array(0, 1, null),
    Float64Array(0, 1, null),
    BigInt64Array(0, 1, null),
    BigUint64Array(0, 1, null);


    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f18010D = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f18020q;

    i(int i10) {
        this.f18020q = i10;
    }

    public static EnumEntries f() {
        return f18010D;
    }

    public final int g() {
        return this.f18020q;
    }

    /* synthetic */ i(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? h.b() : i10);
    }
}
