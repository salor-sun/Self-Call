package p260s6;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f42953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f42954b;

    public r(Integer num, Float f10) {
        this.f42953a = num;
        this.f42954b = f10;
    }

    public final Integer a() {
        return this.f42953a;
    }

    public final Float b() {
        return this.f42954b;
    }

    public final void c(Integer num) {
        this.f42953a = num;
    }

    public /* synthetic */ r(Integer num, Float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : f10);
    }
}
