package p070ec;

import java.util.List;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;

/* JADX INFO: renamed from: ec.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2380w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final InterfaceC2380w f34785a = new a();

    /* JADX INFO: renamed from: ec.w$a */
    static class a implements InterfaceC2380w {
        a() {
        }

        private static /* synthetic */ void c(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i10 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p070ec.InterfaceC2380w
        public void a(InterfaceC2928b interfaceC2928b) {
            if (interfaceC2928b == null) {
                c(2);
            }
        }

        @Override // p070ec.InterfaceC2380w
        public void b(InterfaceC2931e interfaceC2931e, List list) {
            if (interfaceC2931e == null) {
                c(0);
            }
            if (list == null) {
                c(1);
            }
        }
    }

    void a(InterfaceC2928b interfaceC2928b);

    void b(InterfaceC2931e interfaceC2931e, List list);
}
