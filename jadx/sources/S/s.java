package S;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15635c;

    public s(int i10, String str, String str2) {
        this.f15633a = i10;
        this.f15634b = str;
        this.f15635c = str2;
    }

    public final int a() {
        return this.f15633a;
    }

    public /* synthetic */ s(int i10, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2);
    }
}
