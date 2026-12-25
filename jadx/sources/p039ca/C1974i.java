package p039ca;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import kotlin.jvm.functions.Function1;
import p025ba.b;
import p026bb.AbstractC1954l;
import p026bb.n;

/* JADX INFO: renamed from: ca.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1974i extends AbstractC1972g {

    /* JADX INFO: renamed from: ca.i$a */
    /* synthetic */ class a extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f27900z = new a();

        a() {
            super(1, b.class, "<init>", "<init>(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final b c(JavaScriptTypedArray javaScriptTypedArray) {
            n.g(javaScriptTypedArray, "p0");
            return new b(javaScriptTypedArray);
        }
    }

    public C1974i() {
        super(a.f27900z);
    }
}
