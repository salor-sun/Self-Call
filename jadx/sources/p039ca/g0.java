package p039ca;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import kotlin.jvm.functions.Function1;
import p025ba.l;
import p026bb.AbstractC1954l;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends AbstractC1972g {

    /* synthetic */ class a extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f27897z = new a();

        a() {
            super(1, l.class, "<init>", "<init>(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final l c(JavaScriptTypedArray javaScriptTypedArray) {
            n.g(javaScriptTypedArray, "p0");
            return new l(javaScriptTypedArray);
        }
    }

    public g0() {
        super(a.f27897z);
    }
}
