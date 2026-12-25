package p308vc;

import p026bb.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y extends x {
    public static StringBuilder m(StringBuilder sb2, String... strArr) {
        n.g(sb2, "<this>");
        n.g(strArr, "value");
        for (String str : strArr) {
            sb2.append(str);
        }
        return sb2;
    }
}
