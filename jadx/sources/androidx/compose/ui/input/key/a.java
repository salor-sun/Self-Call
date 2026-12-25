package androidx.compose.ui.input.key;

import androidx.compose.ui.e;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final e a(e eVar, Function1 function1) {
        return eVar.c(new KeyInputElement(function1, null));
    }
}
