package D8;

import android.animation.Animator;
import com.swmansion.rnscreens.U;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f3686e = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U f3687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f3688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f3690d;

    public enum a {
        ENTER,
        EXIT;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f3694t = Ta.a.a(a());
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    private enum c {
        INITIALIZED,
        START_DISPATCHED,
        END_DISPATCHED;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f3699u = Ta.a.a(a());
    }

    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f3701b;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.START_DISPATCHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.END_DISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3700a = iArr;
            int[] iArr2 = new int[a.values().length];
            try {
                iArr2[a.ENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[a.EXIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f3701b = iArr2;
        }
    }

    public e(U u10, i iVar, a aVar) {
        p026bb.n.g(u10, "wrapper");
        p026bb.n.g(aVar, "animationType");
        this.f3687a = u10;
        this.f3688b = iVar;
        this.f3689c = aVar;
        this.f3690d = c.INITIALIZED;
    }

    private final void a() {
        c cVar;
        int i10 = d.f3700a[this.f3690d.ordinal()];
        if (i10 == 1) {
            cVar = c.START_DISPATCHED;
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new Ma.n();
            }
            cVar = c.END_DISPATCHED;
        }
        this.f3690d = cVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        p026bb.n.g(animator, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        p026bb.n.g(animator, "animation");
        if (this.f3690d == c.START_DISPATCHED) {
            a();
            animator.removeListener(this);
            int i10 = d.f3701b[this.f3689c.ordinal()];
            if (i10 == 1) {
                i iVar = this.f3688b;
                if (iVar != null) {
                    iVar.a();
                }
            } else {
                if (i10 != 2) {
                    throw new Ma.n();
                }
                i iVar2 = this.f3688b;
                if (iVar2 != null) {
                    iVar2.b();
                }
            }
            boolean z10 = this.f3689c == a.EXIT;
            i iVar3 = this.f3688b;
            if (iVar3 != null) {
                iVar3.e(1.0f, z10, z10);
            }
            this.f3687a.f().g();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        p026bb.n.g(animator, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        p026bb.n.g(animator, "animation");
        if (this.f3690d == c.INITIALIZED) {
            a();
            int i10 = d.f3701b[this.f3689c.ordinal()];
            if (i10 == 1) {
                i iVar = this.f3688b;
                if (iVar != null) {
                    iVar.c();
                }
            } else {
                if (i10 != 2) {
                    throw new Ma.n();
                }
                i iVar2 = this.f3688b;
                if (iVar2 != null) {
                    iVar2.d();
                }
            }
            boolean z10 = this.f3689c == a.EXIT;
            i iVar3 = this.f3688b;
            if (iVar3 != null) {
                iVar3.e(0.0f, z10, z10);
            }
        }
    }
}
