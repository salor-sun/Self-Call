package androidx.compose.ui.graphics;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import p001a0.AbstractC1627a0;
import p001a0.g0;
import p001a0.t0;
import p001a0.u0;
import p001a0.x0;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final androidx.compose.ui.e a(androidx.compose.ui.e eVar, Function1 function1) {
        return eVar.c(new BlockGraphicsLayerElement(function1));
    }

    public static final androidx.compose.ui.e b(androidx.compose.ui.e eVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, x0 x0Var, boolean z10, u0 u0Var, long j11, long j12, int i10, int i11, AbstractC1627a0 abstractC1627a0) {
        return eVar.c(new GraphicsLayerElement(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, x0Var, z10, u0Var, j11, j12, i10, i11, abstractC1627a0, null));
    }

    public static /* synthetic */ androidx.compose.ui.e c(androidx.compose.ui.e eVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, x0 x0Var, boolean z10, u0 u0Var, long j11, long j12, int i10, int i11, AbstractC1627a0 abstractC1627a0, int i12, Object obj) {
        return b(eVar, (i12 & 1) != 0 ? 1.0f : f10, (i12 & 2) != 0 ? 1.0f : f11, (i12 & 4) == 0 ? f12 : 1.0f, (i12 & 8) != 0 ? 0.0f : f13, (i12 & 16) != 0 ? 0.0f : f14, (i12 & 32) != 0 ? 0.0f : f15, (i12 & 64) != 0 ? 0.0f : f16, (i12 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? 0.0f : f17, (i12 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0 ? f18 : 0.0f, (i12 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? 8.0f : f19, (i12 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? i.f21920a.a() : j10, (i12 & 2048) != 0 ? t0.a() : x0Var, (i12 & 4096) != 0 ? false : z10, (i12 & 8192) != 0 ? null : u0Var, (i12 & 16384) != 0 ? g0.a() : j11, (32768 & i12) != 0 ? g0.a() : j12, (65536 & i12) != 0 ? d.f21870a.a() : i10, (i12 & 131072) != 0 ? c.f21844a.B() : i11, (i12 & 262144) != 0 ? null : abstractC1627a0);
    }

    public static final /* synthetic */ androidx.compose.ui.e d(androidx.compose.ui.e eVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, x0 x0Var, boolean z10) {
        return c(eVar, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, x0Var, z10, null, 0L, 0L, 0, c.f21844a.B(), null, 114688, null);
    }

    public static /* synthetic */ androidx.compose.ui.e e(androidx.compose.ui.e eVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, x0 x0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return d(eVar, f10, (i10 & 2) != 0 ? 1.0f : f11, (i10 & 4) == 0 ? f12 : 1.0f, (i10 & 8) != 0 ? 0.0f : f13, (i10 & 16) != 0 ? 0.0f : f14, (i10 & 32) != 0 ? 0.0f : f15, (i10 & 64) != 0 ? 0.0f : f16, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? 0.0f : f17, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0 ? f18 : 0.0f, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? 8.0f : f19, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? i.f21920a.a() : j10, (i10 & 2048) != 0 ? t0.a() : x0Var, (i10 & 4096) != 0 ? false : z10);
    }
}
