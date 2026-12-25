package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p170m0.AbstractC2658a;
import p170m0.t;
import p198o0.D;

/* JADX INFO: loaded from: classes.dex */
final class b extends androidx.compose.ui.e.c implements D {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private AbstractC2658a f21572E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f21573F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f21574G;

    public /* synthetic */ b(AbstractC2658a abstractC2658a, float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC2658a, f10, f11);
    }

    public final void M1(float f10) {
        this.f21574G = f10;
    }

    public final void N1(AbstractC2658a abstractC2658a) {
        this.f21572E = abstractC2658a;
    }

    public final void O1(float f10) {
        this.f21573F = f10;
    }

    @Override // p198o0.D
    public t d0(androidx.compose.ui.layout.j jVar, p170m0.r rVar, long j10) {
        return a.c(jVar, this.f21572E, this.f21573F, this.f21574G, rVar, j10);
    }

    private b(AbstractC2658a abstractC2658a, float f10, float f11) {
        this.f21572E = abstractC2658a;
        this.f21573F = f10;
        this.f21574G = f11;
    }
}
