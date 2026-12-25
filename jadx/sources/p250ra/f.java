package p250ra;

import expo.modules.kotlin.exception.CodedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends CodedException {
    public /* synthetic */ f(Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : th);
    }

    public f(Throwable th) {
        super("Could not obtain the content resolver", th);
    }
}
