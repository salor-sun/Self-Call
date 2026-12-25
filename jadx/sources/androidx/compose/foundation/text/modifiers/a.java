package androidx.compose.foundation.text.modifiers;

import B.A;
import B0.AbstractC0689h;
import C.g;
import I0.s;
import androidx.compose.ui.layout.j;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.InterfaceC1631c0;
import p029c0.c;
import p170m0.i;
import p170m0.r;
import p170m0.t;
import p198o0.AbstractC2705m;
import p198o0.D;
import p198o0.G;
import p198o0.InterfaceC2711t;
import p198o0.InterfaceC2713v;
import p338y0.C3206d;
import p338y0.R0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC2705m implements D, InterfaceC2711t, InterfaceC2713v {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private g f21679G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Function1 f21680H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final b f21681I;

    public /* synthetic */ a(C3206d c3206d, R0 r10, AbstractC0689h.b bVar, Function1 function1, int i10, boolean z10, int i11, int i12, List list, Function1 function2, g gVar, InterfaceC1631c0 interfaceC1631c0, A a10, Function1 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3206d, r10, bVar, function1, i10, z10, i11, i12, list, function2, gVar, interfaceC1631c0, a10, function3);
    }

    public final void S1(C3206d c3206d, R0 r10, List list, int i10, int i11, boolean z10, AbstractC0689h.b bVar, int i12, Function1 function1, Function1 function2, g gVar, InterfaceC1631c0 interfaceC1631c0, A a10) {
        b bVar2 = this.f21681I;
        bVar2.W1(bVar2.f2(interfaceC1631c0, r10), this.f21681I.h2(c3206d), this.f21681I.g2(r10, list, i10, i11, z10, bVar, i12, a10), this.f21681I.e2(function1, function2, gVar, this.f21680H));
        this.f21679G = gVar;
        G.b(this);
    }

    @Override // p198o0.D
    public t d0(j jVar, r rVar, long j10) {
        return this.f21681I.b2(jVar, rVar, j10);
    }

    @Override // p198o0.InterfaceC2711t
    public void o(c cVar) {
        this.f21681I.X1(cVar);
    }

    @Override // androidx.compose.ui.e.c
    public boolean r1() {
        return false;
    }

    public /* synthetic */ a(C3206d c3206d, R0 r10, AbstractC0689h.b bVar, Function1 function1, int i10, boolean z10, int i11, int i12, List list, Function1 function2, g gVar, InterfaceC1631c0 interfaceC1631c0, A a10, Function1 function3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3206d, r10, bVar, (i13 & 8) != 0 ? null : function1, (i13 & 16) != 0 ? s.f7354a.a() : i10, (i13 & 32) != 0 ? true : z10, (i13 & 64) != 0 ? Integer.MAX_VALUE : i11, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? 1 : i12, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : list, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? null : function2, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : gVar, (i13 & 2048) != 0 ? null : interfaceC1631c0, (i13 & 4096) != 0 ? null : a10, (i13 & 8192) != 0 ? null : function3, null);
    }

    private a(C3206d c3206d, R0 r10, AbstractC0689h.b bVar, Function1 function1, int i10, boolean z10, int i11, int i12, List list, Function1 function2, g gVar, InterfaceC1631c0 interfaceC1631c0, A a10, Function1 function3) {
        this.f21679G = gVar;
        this.f21680H = function3;
        this.f21681I = (b) M1(new b(c3206d, r10, bVar, function1, i10, z10, i11, i12, list, function2, this.f21679G, interfaceC1631c0, a10, this.f21680H, null));
        p323x.a.b("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        throw new Ma.g();
    }

    @Override // p198o0.InterfaceC2713v
    public void K(i iVar) {
    }
}
