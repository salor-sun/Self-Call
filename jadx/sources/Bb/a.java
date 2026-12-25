package Bb;

import Ma.D;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p070ec.InterfaceC2380w;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.t0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: Bb.a$a, reason: collision with other inner class name */
    static class C0022a extends Ub.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2380w f2137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f2138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f2139c;

        /* JADX INFO: renamed from: Bb.a$a$a, reason: collision with other inner class name */
        class C0023a implements Function1 {
            C0023a() {
            }

            private static /* synthetic */ void a(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public D c(InterfaceC2928b interfaceC2928b) {
                if (interfaceC2928b == null) {
                    a(0);
                }
                C0022a.this.f2137a.a(interfaceC2928b);
                return D.f10906a;
            }
        }

        C0022a(InterfaceC2380w interfaceC2380w, Set set, boolean z10) {
            this.f2137a = interfaceC2380w;
            this.f2138b = set;
            this.f2139c = z10;
        }

        private static /* synthetic */ void f(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "fromSuper";
            } else if (i10 == 2) {
                objArr[0] = "fromCurrent";
            } else if (i10 == 3) {
                objArr[0] = "member";
            } else if (i10 != 4) {
                objArr[0] = "fakeOverride";
            } else {
                objArr[0] = "overridden";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "setOverriddenDescriptors";
            } else {
                objArr[2] = "addFakeOverride";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Ub.n
        public void a(InterfaceC2928b interfaceC2928b) {
            if (interfaceC2928b == null) {
                f(0);
            }
            Ub.o.K(interfaceC2928b, new C0023a());
            this.f2138b.add(interfaceC2928b);
        }

        @Override // Ub.n
        public void d(InterfaceC2928b interfaceC2928b, Collection collection) {
            if (interfaceC2928b == null) {
                f(3);
            }
            if (collection == null) {
                f(4);
            }
            if (!this.f2139c || interfaceC2928b.l() == InterfaceC2928b.a.FAKE_OVERRIDE) {
                super.d(interfaceC2928b, collection);
            }
        }

        @Override // Ub.m
        public void e(InterfaceC2928b interfaceC2928b, InterfaceC2928b interfaceC2928b2) {
            if (interfaceC2928b == null) {
                f(1);
            }
            if (interfaceC2928b2 == null) {
                f(2);
            }
        }
    }

    private static /* synthetic */ void a(int i10) {
        String str = i10 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 18 ? 3 : 2];
        switch (i10) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 10:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    public static t0 b(Qb.f fVar, InterfaceC2931e interfaceC2931e) {
        if (fVar == null) {
            a(19);
        }
        if (interfaceC2931e == null) {
            a(20);
        }
        Collection collectionI = interfaceC2931e.i();
        if (collectionI.size() != 1) {
            return null;
        }
        for (t0 t0Var : ((InterfaceC2930d) collectionI.iterator().next()).k()) {
            if (t0Var.getName().equals(fVar)) {
                return t0Var;
            }
        }
        return null;
    }

    private static Collection c(Qb.f fVar, Collection collection, Collection collection2, InterfaceC2931e interfaceC2931e, InterfaceC2380w interfaceC2380w, Ub.o oVar, boolean z10) {
        if (fVar == null) {
            a(12);
        }
        if (collection == null) {
            a(13);
        }
        if (collection2 == null) {
            a(14);
        }
        if (interfaceC2931e == null) {
            a(15);
        }
        if (interfaceC2380w == null) {
            a(16);
        }
        if (oVar == null) {
            a(17);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        oVar.v(fVar, collection, collection2, interfaceC2931e, new C0022a(interfaceC2380w, linkedHashSet, z10));
        return linkedHashSet;
    }

    public static Collection d(Qb.f fVar, Collection collection, Collection collection2, InterfaceC2931e interfaceC2931e, InterfaceC2380w interfaceC2380w, Ub.o oVar) {
        if (fVar == null) {
            a(0);
        }
        if (collection == null) {
            a(1);
        }
        if (collection2 == null) {
            a(2);
        }
        if (interfaceC2931e == null) {
            a(3);
        }
        if (interfaceC2380w == null) {
            a(4);
        }
        if (oVar == null) {
            a(5);
        }
        return c(fVar, collection, collection2, interfaceC2931e, interfaceC2380w, oVar, false);
    }

    public static Collection e(Qb.f fVar, Collection collection, Collection collection2, InterfaceC2931e interfaceC2931e, InterfaceC2380w interfaceC2380w, Ub.o oVar) {
        if (fVar == null) {
            a(6);
        }
        if (collection == null) {
            a(7);
        }
        if (collection2 == null) {
            a(8);
        }
        if (interfaceC2931e == null) {
            a(9);
        }
        if (interfaceC2380w == null) {
            a(10);
        }
        if (oVar == null) {
            a(11);
        }
        return c(fVar, collection, collection2, interfaceC2931e, interfaceC2380w, oVar, true);
    }
}
