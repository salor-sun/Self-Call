package p260s6;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum o {
    ALL { // from class: s6.o.a
        @Override // p260s6.o
        public int g() {
            return 8;
        }
    },
    LEFT { // from class: s6.o.i
        @Override // p260s6.o
        public int g() {
            return 0;
        }
    },
    RIGHT { // from class: s6.o.j
        @Override // p260s6.o
        public int g() {
            return 2;
        }
    },
    TOP { // from class: s6.o.l
        @Override // p260s6.o
        public int g() {
            return 1;
        }
    },
    BOTTOM { // from class: s6.o.e
        @Override // p260s6.o
        public int g() {
            return 3;
        }
    },
    START { // from class: s6.o.k
        @Override // p260s6.o
        public int g() {
            return 4;
        }
    },
    END { // from class: s6.o.g
        @Override // p260s6.o
        public int g() {
            return 5;
        }
    },
    HORIZONTAL { // from class: s6.o.h
        @Override // p260s6.o
        public int g() {
            return 6;
        }
    },
    VERTICAL { // from class: s6.o.m
        @Override // p260s6.o
        public int g() {
            return 7;
        }
    },
    BLOCK_START { // from class: s6.o.d
        @Override // p260s6.o
        public int g() {
            return 11;
        }
    },
    BLOCK_END { // from class: s6.o.c
        @Override // p260s6.o
        public int g() {
            return 10;
        }
    },
    BLOCK { // from class: s6.o.b
        @Override // p260s6.o
        public int g() {
            return 9;
        }
    };


    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f42930E = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final f f42931q = new f(null);

    public static final class f {
        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final o a(int i10) {
            switch (i10) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    return o.LEFT;
                case 1:
                    return o.TOP;
                case 2:
                    return o.RIGHT;
                case 3:
                    return o.BOTTOM;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    return o.START;
                case 5:
                    return o.END;
                case 6:
                    return o.HORIZONTAL;
                case 7:
                    return o.VERTICAL;
                case 8:
                    return o.ALL;
                case 9:
                    return o.BLOCK;
                case 10:
                    return o.BLOCK_END;
                case 11:
                    return o.BLOCK_START;
                default:
                    throw new IllegalArgumentException("Unknown spacing type: " + i10);
            }
        }

        private f() {
        }
    }

    /* synthetic */ o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries f() {
        return f42930E;
    }

    public abstract int g();
}
