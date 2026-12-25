package p348ya;

import expo.modules.kotlin.types.Either;
import expo.modules.medialibrary.next.objects.wrappers.MediaType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0620a f45761a = new C0620a(null);

    /* JADX INFO: renamed from: ya.a$a, reason: collision with other inner class name */
    public static final class C0620a {
        public /* synthetic */ C0620a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(int i10) {
            return String.valueOf(i10);
        }

        public final String b(Either either) {
            n.g(either, "value");
            return either.e(E.b(MediaType.class)) ? c((MediaType) either.b(E.b(MediaType.class))) : a(((Number) either.c(E.b(Integer.TYPE))).intValue());
        }

        public final String c(MediaType mediaType) {
            n.g(mediaType, "value");
            return String.valueOf(mediaType.toMediaStoreValue());
        }

        private C0620a() {
        }
    }
}
