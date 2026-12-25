package p198o0;

import androidx.compose.ui.e;
import p012ab.a;

/* JADX INFO: renamed from: o0.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2701i0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(e.c cVar, a aVar) {
        j0 j0VarP1 = cVar.p1();
        if (j0VarP1 == null) {
            j0VarP1 = new j0((InterfaceC2699h0) cVar);
            cVar.I1(j0VarP1);
        }
        AbstractC2703k.m(cVar).getSnapshotObserver().h(j0VarP1, j0.f40301r.a(), aVar);
    }
}
