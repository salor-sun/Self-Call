package p114i0;

import K0.d;
import Qa.e;
import androidx.compose.ui.platform.d1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: i0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2506b extends d {
    static /* synthetic */ Object b1(InterfaceC2506b interfaceC2506b, EnumC2522s enumC2522s, e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitPointerEvent");
        }
        if ((i10 & 1) != 0) {
            enumC2522s = EnumC2522s.Main;
        }
        return interfaceC2506b.q0(enumC2522s, eVar);
    }

    Object D0(long j10, Function2 function2, e eVar);

    long f0();

    long g();

    d1 getViewConfiguration();

    Object n0(long j10, Function2 function2, e eVar);

    Object q0(EnumC2522s enumC2522s, e eVar);

    C2521q u0();
}
