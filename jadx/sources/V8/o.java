package V8;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Throwable th) {
        super("Failed to prepare the AudioRecorder", th);
        p026bb.n.g(th, "cause");
    }
}
