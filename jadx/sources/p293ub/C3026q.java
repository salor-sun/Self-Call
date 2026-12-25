package p293ub;

import Qb.f;
import Ub.m;
import Ub.o;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p027bc.k;
import p027bc.l;
import p112hc.g;
import p112hc.i;
import p112hc.n;
import p126ic.C2557u;
import p126ic.S;
import p126ic.v0;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.h0;
import p251rb.r0;
import p265sb.h;

/* JADX INFO: renamed from: ub.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3026q extends AbstractC3019j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final i f43991A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final h f43992B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final v0 f43993y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final k f43994z;

    /* JADX INFO: renamed from: ub.q$a */
    private class a extends l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f43995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f43996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i f43997d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C3026q f43998e;

        /* JADX INFO: renamed from: ub.q$a$a, reason: collision with other inner class name */
        class C0596a implements Function1 {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ C3026q f43999q;

            C0596a(C3026q c3026q) {
                this.f43999q = c3026q;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection c(f fVar) {
                return a.this.m(fVar);
            }
        }

        /* JADX INFO: renamed from: ub.q$a$b */
        class b implements Function1 {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ C3026q f44001q;

            b(C3026q c3026q) {
                this.f44001q = c3026q;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection c(f fVar) {
                return a.this.n(fVar);
            }
        }

        /* JADX INFO: renamed from: ub.q$a$c */
        class c implements p012ab.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ C3026q f44003q;

            c(C3026q c3026q) {
                this.f44003q = c3026q;
            }

            @Override // p012ab.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection invoke() {
                return a.this.l();
            }
        }

        /* JADX INFO: renamed from: ub.q$a$d */
        class d extends m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Set f44005a;

            d(Set set) {
                this.f44005a = set;
            }

            private static /* synthetic */ void f(int i10) {
                Object[] objArr = new Object[3];
                if (i10 == 1) {
                    objArr[0] = "fromSuper";
                } else if (i10 != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i10 == 1 || i10 == 2) {
                    objArr[2] = "conflict";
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
                o.K(interfaceC2928b, null);
                this.f44005a.add(interfaceC2928b);
            }

            @Override // Ub.m
            protected void e(InterfaceC2928b interfaceC2928b, InterfaceC2928b interfaceC2928b2) {
                if (interfaceC2928b == null) {
                    f(1);
                }
                if (interfaceC2928b2 == null) {
                    f(2);
                }
            }
        }

        public a(C3026q c3026q, n nVar) {
            if (nVar == null) {
                h(0);
            }
            this.f43998e = c3026q;
            this.f43995b = nVar.i(new C0596a(c3026q));
            this.f43996c = nVar.i(new b(c3026q));
            this.f43997d = nVar.c(new c(c3026q));
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0014  */
        private static /* synthetic */ void h(int i10) {
            String str;
            int i11;
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    case 17:
                    case 18:
                    case 19:
                        str = "@NotNull method %s.%s must not return null";
                        break;
                    default:
                        str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                        break;
                }
            } else {
                str = "@NotNull method %s.%s must not return null";
            }
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    case 17:
                    case 18:
                    case 19:
                        i11 = 2;
                        break;
                    default:
                        i11 = 3;
                        break;
                }
            } else {
                i11 = 2;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                case 5:
                case 8:
                case 10:
                    objArr[0] = "name";
                    break;
                case 2:
                case 6:
                    objArr[0] = "location";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                case 17:
                case 18:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                case 11:
                    objArr[0] = "fromSupertypes";
                    break;
                case 13:
                    objArr[0] = "kindFilter";
                    break;
                case 14:
                    objArr[0] = "nameFilter";
                    break;
                case 20:
                    objArr[0] = "p";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 3) {
                objArr[1] = "getContributedVariables";
            } else if (i10 == 7) {
                objArr[1] = "getContributedFunctions";
            } else if (i10 == 9) {
                objArr[1] = "getSupertypeScope";
            } else if (i10 != 12) {
                switch (i10) {
                    case 15:
                        objArr[1] = "getContributedDescriptors";
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        objArr[1] = "computeAllDeclarations";
                        break;
                    case 17:
                        objArr[1] = "getFunctionNames";
                        break;
                    case 18:
                        objArr[1] = "getClassifierNames";
                        break;
                    case 19:
                        objArr[1] = "getVariableNames";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                        break;
                }
            } else {
                objArr[1] = "resolveFakeOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "getContributedVariables";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                case 17:
                case 18:
                case 19:
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    objArr[2] = "computeProperties";
                    break;
                case 5:
                case 6:
                    objArr[2] = "getContributedFunctions";
                    break;
                case 8:
                    objArr[2] = "computeFunctions";
                    break;
                case 10:
                case 11:
                    objArr[2] = "resolveFakeOverrides";
                    break;
                case 13:
                case 14:
                    objArr[2] = "getContributedDescriptors";
                    break;
                case 20:
                    objArr[2] = "printScopeStructure";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        throw new IllegalArgumentException(str2);
                }
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection l() {
            HashSet hashSet = new HashSet();
            for (f fVar : (Set) this.f43998e.f43991A.invoke()) {
                p363zb.d dVar = p363zb.d.FOR_NON_TRACKED_SCOPE;
                hashSet.addAll(a(fVar, dVar));
                hashSet.addAll(c(fVar, dVar));
            }
            return hashSet;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection m(f fVar) {
            if (fVar == null) {
                h(8);
            }
            return p(fVar, o().a(fVar, p363zb.d.FOR_NON_TRACKED_SCOPE));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection n(f fVar) {
            if (fVar == null) {
                h(4);
            }
            return p(fVar, o().c(fVar, p363zb.d.FOR_NON_TRACKED_SCOPE));
        }

        private k o() {
            k kVarQ = ((S) this.f43998e.n().m().iterator().next()).q();
            if (kVarQ == null) {
                h(9);
            }
            return kVarQ;
        }

        private Collection p(f fVar, Collection collection) {
            if (fVar == null) {
                h(10);
            }
            if (collection == null) {
                h(11);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            o.f17503f.v(fVar, collection, Collections.EMPTY_SET, this.f43998e, new d(linkedHashSet));
            return linkedHashSet;
        }

        @Override // p027bc.l, p027bc.k
        public Collection a(f fVar, p363zb.b bVar) {
            if (fVar == null) {
                h(5);
            }
            if (bVar == null) {
                h(6);
            }
            Collection collection = (Collection) this.f43995b.c(fVar);
            if (collection == null) {
                h(7);
            }
            return collection;
        }

        @Override // p027bc.l, p027bc.k
        public Set b() {
            Set set = (Set) this.f43998e.f43991A.invoke();
            if (set == null) {
                h(17);
            }
            return set;
        }

        @Override // p027bc.l, p027bc.k
        public Collection c(f fVar, p363zb.b bVar) {
            if (fVar == null) {
                h(1);
            }
            if (bVar == null) {
                h(2);
            }
            Collection collection = (Collection) this.f43996c.c(fVar);
            if (collection == null) {
                h(3);
            }
            return collection;
        }

        @Override // p027bc.l, p027bc.k
        public Set d() {
            Set set = (Set) this.f43998e.f43991A.invoke();
            if (set == null) {
                h(19);
            }
            return set;
        }

        @Override // p027bc.l, p027bc.n
        public Collection e(p027bc.d dVar, Function1 function1) {
            if (dVar == null) {
                h(13);
            }
            if (function1 == null) {
                h(14);
            }
            Collection collection = (Collection) this.f43997d.invoke();
            if (collection == null) {
                h(15);
            }
            return collection;
        }

        @Override // p027bc.l, p027bc.k
        public Set g() {
            Set set = Collections.EMPTY_SET;
            if (set == null) {
                h(18);
            }
            return set;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C3026q(n nVar, InterfaceC2931e interfaceC2931e, S s10, f fVar, i iVar, h hVar, h0 h0Var) {
        super(nVar, interfaceC2931e, fVar, h0Var, false);
        if (nVar == null) {
            J0(6);
        }
        if (interfaceC2931e == null) {
            J0(7);
        }
        if (s10 == null) {
            J0(8);
        }
        if (fVar == null) {
            J0(9);
        }
        if (iVar == null) {
            J0(10);
        }
        if (hVar == null) {
            J0(11);
        }
        if (h0Var == null) {
            J0(12);
        }
        this.f43992B = hVar;
        this.f43993y = new C2557u(this, Collections.EMPTY_LIST, Collections.singleton(s10), nVar);
        this.f43994z = new a(this, nVar);
        this.f43991A = iVar;
    }

    private static /* synthetic */ void J0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static C3026q S0(n nVar, InterfaceC2931e interfaceC2931e, f fVar, i iVar, h hVar, h0 h0Var) {
        if (nVar == null) {
            J0(0);
        }
        if (interfaceC2931e == null) {
            J0(1);
        }
        if (fVar == null) {
            J0(2);
        }
        if (iVar == null) {
            J0(3);
        }
        if (hVar == null) {
            J0(4);
        }
        if (h0Var == null) {
            J0(5);
        }
        return new C3026q(nVar, interfaceC2931e, interfaceC2931e.r(), fVar, iVar, hVar, h0Var);
    }

    @Override // p251rb.InterfaceC2931e
    public Collection E() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            J0(23);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2935i
    public boolean F() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2930d J() {
        return null;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean P0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public r0 Z() {
        return null;
    }

    @Override // p251rb.D
    public boolean c0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean f0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D, p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        AbstractC2946u abstractC2946u = AbstractC2945t.f42552e;
        if (abstractC2946u == null) {
            J0(20);
        }
        return abstractC2946u;
    }

    @Override // p265sb.a
    public h getAnnotations() {
        h hVar = this.f43992B;
        if (hVar == null) {
            J0(21);
        }
        return hVar;
    }

    @Override // p251rb.InterfaceC2931e
    public Collection i() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            J0(16);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean j0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public EnumC2932f l() {
        EnumC2932f enumC2932f = EnumC2932f.ENUM_ENTRY;
        if (enumC2932f == null) {
            J0(18);
        }
        return enumC2932f;
    }

    @Override // p251rb.InterfaceC2934h
    public v0 n() {
        v0 v0Var = this.f43993y;
        if (v0Var == null) {
            J0(17);
        }
        return v0Var;
    }

    @Override // p251rb.D
    public boolean o0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public k q0() {
        k.b bVar = k.b.f27407b;
        if (bVar == null) {
            J0(15);
        }
        return bVar;
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2931e r0() {
        return null;
    }

    public String toString() {
        return "enum entry " + getName();
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2935i
    public List u() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            J0(22);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D
    public E w() {
        E e10 = E.FINAL;
        if (e10 == null) {
            J0(19);
        }
        return e10;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean x() {
        return false;
    }

    @Override // p293ub.z
    public k x0(p140jc.g gVar) {
        if (gVar == null) {
            J0(13);
        }
        k kVar = this.f43994z;
        if (kVar == null) {
            J0(14);
        }
        return kVar;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean z() {
        return false;
    }
}
