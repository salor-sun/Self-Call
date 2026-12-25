package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends CodedException {
    /* JADX WARN: Illegal instructions before constructor call */
    public b(String str, CodedException codedException) {
        p026bb.n.g(str, "message");
        p026bb.n.g(codedException, "cause");
        String code = codedException.getCode();
        String strLineSeparator = System.lineSeparator();
        Object localizedMessage = codedException.getLocalizedMessage();
        super(code, str + strLineSeparator + "→ Caused by: " + (localizedMessage == null ? codedException : localizedMessage), codedException);
    }
}
