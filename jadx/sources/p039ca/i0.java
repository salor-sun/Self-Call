package p039ca;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import kotlin.jvm.functions.Function1;
import p025ba.n;
import p026bb.AbstractC1954l;

/* JADX INFO: loaded from: classes2.dex */
public final class i0 extends AbstractC1972g {

    /* synthetic */ class a extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f27901z = new a();

        a() {
            super(1, n.class, "<init>", "<init>(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final n c(JavaScriptTypedArray javaScriptTypedArray) {
            p026bb.n.g(javaScriptTypedArray, "p0");
            return new n(javaScriptTypedArray);
        }
    }

    public i0() {
        super(a.f27901z);
    }
}
