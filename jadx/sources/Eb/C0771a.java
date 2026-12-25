package Eb;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Eb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0771a implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0772b f4708q;

    public C0771a(C0772b c0772b) {
        this.f4708q = c0772b;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return Boolean.valueOf(C0772b.h(this.f4708q, (Hb.r) obj));
    }
}
