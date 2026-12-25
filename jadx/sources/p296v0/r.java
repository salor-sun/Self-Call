package p296v0;

import androidx.compose.ui.e;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicInteger f44450a = new AtomicInteger(0);

    public static final int a() {
        return f44450a.addAndGet(1);
    }

    public static final e b(e eVar, boolean z10, Function1 function1) {
        return eVar.c(new AppendedSemanticsElement(z10, function1));
    }

    public static /* synthetic */ e c(e eVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return b(eVar, z10, function1);
    }
}
