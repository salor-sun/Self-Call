package Z8;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str) {
        super("Only file:// URIs are supported for contact images. Provided URI: '" + str + "'. Download the image first using File.downloadFileAsync from expo-file-system and provide a local file URI.", null, 2, null);
        p026bb.n.g(str, "uri");
    }
}
