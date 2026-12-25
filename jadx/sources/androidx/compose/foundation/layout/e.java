package androidx.compose.foundation.layout;

import Ma.D;
import android.support.v4.media.session.b;
import androidx.compose.foundation.layout.e;
import androidx.compose.ui.platform.J0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final androidx.compose.ui.e b(androidx.compose.ui.e eVar, final Function1 function1) {
        return eVar.c(new OffsetPxModifier(function1, true, new Function1() { // from class: y.z
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                Function1 function2 = function1;
                b.a(obj);
                return e.c(function2, null);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D c(Function1 function1, J0 j10) {
        throw null;
    }
}
