package androidx.constraintlayout.widget;

import Q0.l;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected d f22698A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f22699B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private HashMap f22700C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f22701D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f22702E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    int f22703F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    int f22704G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    int f22705H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    int f22706I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private SparseArray f22707J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    c f22708K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f22709L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f22710M;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    SparseArray f22711q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ArrayList f22712r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Q0.f f22713s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22714t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f22715u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f22716v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22717w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected boolean f22718x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f22719y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private e f22720z;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22721a;

        static {
            int[] iArr = new int[Q0.e.b.values().length];
            f22721a = iArr;
            try {
                iArr[Q0.e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22721a[Q0.e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22721a[Q0.e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22721a[Q0.e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class c implements R0.b.InterfaceC0204b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f22790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f22791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f22792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f22793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f22794e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f22795f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f22796g;

        public c(ConstraintLayout constraintLayout) {
            this.f22790a = constraintLayout;
        }

        @Override // R0.b.InterfaceC0204b
        public final void a() {
            int childCount = this.f22790a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.f22790a.getChildAt(i10);
            }
            int size = this.f22790a.f22712r.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((androidx.constraintlayout.widget.c) this.f22790a.f22712r.get(i11)).j(this.f22790a);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0182 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:110:0x0196  */
        /* JADX WARN: Code duplicated, block: B:112:0x019a  */
        /* JADX WARN: Code duplicated, block: B:115:0x01a8  */
        /* JADX WARN: Code duplicated, block: B:118:0x01b9  */
        /* JADX WARN: Code duplicated, block: B:119:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:121:0x01c8  */
        /* JADX WARN: Code duplicated, block: B:122:0x01cf  */
        /* JADX WARN: Code duplicated, block: B:125:0x01d9  */
        /* JADX WARN: Code duplicated, block: B:126:0x01de  */
        /* JADX WARN: Code duplicated, block: B:129:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:132:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:133:0x01f0  */
        /* JADX WARN: Code duplicated, block: B:136:0x01f5  */
        /* JADX WARN: Code duplicated, block: B:139:0x01fd A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:141:0x0206 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:142:0x0208 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:145:0x0212 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:146:0x0214  */
        /* JADX WARN: Code duplicated, block: B:148:0x0218  */
        /* JADX WARN: Code duplicated, block: B:150:0x021e  */
        /* JADX WARN: Code duplicated, block: B:153:0x0235  */
        /* JADX WARN: Code duplicated, block: B:154:0x0238  */
        /* JADX WARN: Code duplicated, block: B:157:0x023e  */
        /* JADX WARN: Code duplicated, block: B:161:0x0246  */
        /* JADX WARN: Code duplicated, block: B:164:0x024e  */
        /* JADX WARN: Code duplicated, block: B:166:0x0252  */
        /* JADX WARN: Code duplicated, block: B:41:0x00bd A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x00bf A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:48:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:52:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:53:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:59:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:61:0x00f5 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:65:0x0106  */
        /* JADX WARN: Code duplicated, block: B:66:0x0117  */
        /* JADX WARN: Code duplicated, block: B:67:0x0123  */
        /* JADX WARN: Code duplicated, block: B:70:0x0133  */
        /* JADX WARN: Code duplicated, block: B:71:0x0135  */
        /* JADX WARN: Code duplicated, block: B:73:0x0139  */
        /* JADX WARN: Code duplicated, block: B:74:0x013b  */
        /* JADX WARN: Code duplicated, block: B:77:0x0143  */
        /* JADX WARN: Code duplicated, block: B:81:0x014b  */
        /* JADX WARN: Code duplicated, block: B:83:0x014e  */
        /* JADX WARN: Code duplicated, block: B:87:0x0156  */
        /* JADX WARN: Code duplicated, block: B:90:0x015a  */
        /* JADX WARN: Code duplicated, block: B:93:0x0162  */
        /* JADX WARN: Code duplicated, block: B:95:0x0166  */
        /* JADX WARN: Code duplicated, block: B:98:0x0170  */
        @Override // R0.b.InterfaceC0204b
        public final void b(Q0.e eVar, R0.b.a aVar) {
            int iMakeMeasureSpec;
            boolean z10;
            int i10;
            int iMakeMeasureSpec2;
            boolean z11;
            Q0.e.b bVar;
            boolean z12;
            boolean z13;
            Q0.e.b bVar2;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            b bVar3;
            int measuredWidth;
            int measuredHeight;
            int baseline;
            int i11;
            int measuredWidth2;
            int i12;
            int i13;
            int measuredHeight2;
            int i14;
            boolean z18;
            boolean z19;
            boolean z20;
            boolean z21;
            if (eVar == null) {
                return;
            }
            if (eVar.O() == 8 && !eVar.W()) {
                aVar.f13975e = 0;
                aVar.f13976f = 0;
                aVar.f13977g = 0;
                return;
            }
            Q0.e.b bVar4 = aVar.f13971a;
            Q0.e.b bVar5 = aVar.f13972b;
            int i15 = aVar.f13973c;
            int i16 = aVar.f13974d;
            int i17 = this.f22791b + this.f22792c;
            int i18 = this.f22793d;
            View view = (View) eVar.q();
            int[] iArr = a.f22721a;
            int i19 = iArr[bVar4.ordinal()];
            if (i19 != 1) {
                if (i19 == 2) {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f22795f, i18, -2);
                    eVar.f13359h[2] = -2;
                } else {
                    if (i19 != 3) {
                        if (i19 != 4) {
                            iMakeMeasureSpec = 0;
                            z10 = false;
                        } else {
                            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f22795f, i18, -2);
                            boolean z22 = eVar.f13367l == 1;
                            int[] iArr2 = eVar.f13359h;
                            iArr2[2] = 0;
                            if (aVar.f13980j) {
                                boolean z23 = (!z22 || iArr2[3] == 0 || iArr2[0] == eVar.P()) ? false : true;
                                if (!z22 || z23) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.P(), 1073741824);
                                }
                            }
                        }
                        i10 = iArr[bVar5.ordinal()];
                        if (i10 != 1) {
                            if (i10 == 2) {
                                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f22796g, i17, -2);
                                eVar.f13359h[3] = -2;
                            } else {
                                if (i10 != 3) {
                                    if (i10 != 4) {
                                        iMakeMeasureSpec2 = 0;
                                        z11 = false;
                                    } else {
                                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f22796g, i17, -2);
                                        if (eVar.f13369m == 1) {
                                            z20 = true;
                                        } else {
                                            z20 = false;
                                        }
                                        int[] iArr3 = eVar.f13359h;
                                        iArr3[3] = 0;
                                        if (aVar.f13980j) {
                                            if (z20 || iArr3[2] == 0 || iArr3[1] == eVar.v()) {
                                                z21 = false;
                                            } else {
                                                z21 = true;
                                            }
                                            if (z20 || z21) {
                                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                                            }
                                        }
                                    }
                                    bVar = Q0.e.b.MATCH_CONSTRAINT;
                                    if (bVar4 == bVar) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (bVar5 == bVar) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    bVar2 = Q0.e.b.MATCH_PARENT;
                                    if (bVar5 != bVar2 || bVar5 == Q0.e.b.FIXED) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (bVar4 != bVar2 || bVar4 == Q0.e.b.FIXED) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    if (z12 || eVar.f13335Q <= 0.0f) {
                                        z16 = false;
                                    } else {
                                        z16 = true;
                                    }
                                    if (z13 || eVar.f13335Q <= 0.0f) {
                                        z17 = false;
                                    } else {
                                        z17 = true;
                                    }
                                    bVar3 = (b) view.getLayoutParams();
                                    if (aVar.f13980j && z12 && eVar.f13367l == 0 && z13 && eVar.f13369m == 0) {
                                        measuredWidth2 = 0;
                                        measuredHeight2 = 0;
                                        baseline = 0;
                                    } else {
                                        if ((view instanceof j) || !(eVar instanceof l)) {
                                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        } else {
                                            ((j) view).n((l) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                                        }
                                        measuredWidth = view.getMeasuredWidth();
                                        measuredHeight = view.getMeasuredHeight();
                                        baseline = view.getBaseline();
                                        if (z10) {
                                            int[] iArr4 = eVar.f13359h;
                                            iArr4[0] = measuredWidth;
                                            iArr4[2] = measuredHeight;
                                        } else {
                                            int[] iArr5 = eVar.f13359h;
                                            iArr5[0] = 0;
                                            iArr5[2] = 0;
                                        }
                                        if (z11) {
                                            int[] iArr6 = eVar.f13359h;
                                            iArr6[1] = measuredHeight;
                                            iArr6[3] = measuredWidth;
                                        } else {
                                            int[] iArr7 = eVar.f13359h;
                                            iArr7[1] = 0;
                                            iArr7[3] = 0;
                                        }
                                        i11 = eVar.f13373o;
                                        if (i11 > 0) {
                                            measuredWidth2 = Math.max(i11, measuredWidth);
                                        } else {
                                            measuredWidth2 = measuredWidth;
                                        }
                                        i12 = eVar.f13375p;
                                        if (i12 > 0) {
                                            measuredWidth2 = Math.min(i12, measuredWidth2);
                                        }
                                        i13 = eVar.f13379r;
                                        if (i13 > 0) {
                                            measuredHeight2 = Math.max(i13, measuredHeight);
                                        } else {
                                            measuredHeight2 = measuredHeight;
                                        }
                                        i14 = eVar.f13381s;
                                        if (i14 > 0) {
                                            measuredHeight2 = Math.min(i14, measuredHeight2);
                                        }
                                        if (!z16 && z14) {
                                            measuredWidth2 = (int) ((measuredHeight2 * eVar.f13335Q) + 0.5f);
                                        } else if (z17 && z15) {
                                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                        }
                                        if (measuredWidth == measuredWidth2 || measuredHeight != measuredHeight2) {
                                            if (measuredWidth != measuredWidth2) {
                                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                            }
                                            if (measuredHeight != measuredHeight2) {
                                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                            }
                                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                            measuredWidth2 = view.getMeasuredWidth();
                                            measuredHeight2 = view.getMeasuredHeight();
                                            baseline = view.getBaseline();
                                        }
                                    }
                                    if (baseline != -1) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (measuredWidth2 == aVar.f13973c || measuredHeight2 != aVar.f13974d) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    aVar.f13979i = z19;
                                    if (bVar3.f22746Y) {
                                        z18 = true;
                                    }
                                    if (z18 && baseline != -1 && eVar.n() != baseline) {
                                        aVar.f13979i = true;
                                    }
                                    aVar.f13975e = measuredWidth2;
                                    aVar.f13976f = measuredHeight2;
                                    aVar.f13978h = z18;
                                    aVar.f13977g = baseline;
                                }
                                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f22796g, i17 + eVar.N(), -1);
                                eVar.f13359h[3] = -1;
                            }
                            z11 = true;
                            bVar = Q0.e.b.MATCH_CONSTRAINT;
                            if (bVar4 == bVar) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (bVar5 == bVar) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            bVar2 = Q0.e.b.MATCH_PARENT;
                            if (bVar5 != bVar2) {
                                z14 = true;
                            } else {
                                z14 = true;
                            }
                            if (bVar4 != bVar2) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            if (z12) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (z13) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            bVar3 = (b) view.getLayoutParams();
                            if (aVar.f13980j) {
                                if (view instanceof j) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                if (z10) {
                                    int[] iArr8 = eVar.f13359h;
                                    iArr8[0] = measuredWidth;
                                    iArr8[2] = measuredHeight;
                                } else {
                                    int[] iArr9 = eVar.f13359h;
                                    iArr9[0] = 0;
                                    iArr9[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr10 = eVar.f13359h;
                                    iArr10[1] = measuredHeight;
                                    iArr10[3] = measuredWidth;
                                } else {
                                    int[] iArr11 = eVar.f13359h;
                                    iArr11[1] = 0;
                                    iArr11[3] = 0;
                                }
                                i11 = eVar.f13373o;
                                if (i11 > 0) {
                                    measuredWidth2 = Math.max(i11, measuredWidth);
                                } else {
                                    measuredWidth2 = measuredWidth;
                                }
                                i12 = eVar.f13375p;
                                if (i12 > 0) {
                                    measuredWidth2 = Math.min(i12, measuredWidth2);
                                }
                                i13 = eVar.f13379r;
                                if (i13 > 0) {
                                    measuredHeight2 = Math.max(i13, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i14 = eVar.f13381s;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.min(i14, measuredHeight2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                }
                                if (measuredWidth == measuredWidth2) {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                            } else {
                                if (view instanceof j) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                if (z10) {
                                    int[] iArr12 = eVar.f13359h;
                                    iArr12[0] = measuredWidth;
                                    iArr12[2] = measuredHeight;
                                } else {
                                    int[] iArr13 = eVar.f13359h;
                                    iArr13[0] = 0;
                                    iArr13[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr14 = eVar.f13359h;
                                    iArr14[1] = measuredHeight;
                                    iArr14[3] = measuredWidth;
                                } else {
                                    int[] iArr15 = eVar.f13359h;
                                    iArr15[1] = 0;
                                    iArr15[3] = 0;
                                }
                                i11 = eVar.f13373o;
                                if (i11 > 0) {
                                    measuredWidth2 = Math.max(i11, measuredWidth);
                                } else {
                                    measuredWidth2 = measuredWidth;
                                }
                                i12 = eVar.f13375p;
                                if (i12 > 0) {
                                    measuredWidth2 = Math.min(i12, measuredWidth2);
                                }
                                i13 = eVar.f13379r;
                                if (i13 > 0) {
                                    measuredHeight2 = Math.max(i13, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i14 = eVar.f13381s;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.min(i14, measuredHeight2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                }
                                if (measuredWidth == measuredWidth2) {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                            }
                            if (baseline != -1) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (measuredWidth2 == aVar.f13973c) {
                                z19 = true;
                            } else {
                                z19 = true;
                            }
                            aVar.f13979i = z19;
                            if (bVar3.f22746Y) {
                                z18 = true;
                            }
                            if (z18) {
                                aVar.f13979i = true;
                            }
                            aVar.f13975e = measuredWidth2;
                            aVar.f13976f = measuredHeight2;
                            aVar.f13978h = z18;
                            aVar.f13977g = baseline;
                        }
                        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        eVar.f13359h[3] = i16;
                        iMakeMeasureSpec2 = iMakeMeasureSpec3;
                        z11 = false;
                        bVar = Q0.e.b.MATCH_CONSTRAINT;
                        if (bVar4 == bVar) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (bVar5 == bVar) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        bVar2 = Q0.e.b.MATCH_PARENT;
                        if (bVar5 != bVar2) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (bVar4 != bVar2) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (z12) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (z13) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        bVar3 = (b) view.getLayoutParams();
                        if (aVar.f13980j) {
                            if (view instanceof j) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z10) {
                                int[] iArr16 = eVar.f13359h;
                                iArr16[0] = measuredWidth;
                                iArr16[2] = measuredHeight;
                            } else {
                                int[] iArr17 = eVar.f13359h;
                                iArr17[0] = 0;
                                iArr17[2] = 0;
                            }
                            if (z11) {
                                int[] iArr18 = eVar.f13359h;
                                iArr18[1] = measuredHeight;
                                iArr18[3] = measuredWidth;
                            } else {
                                int[] iArr19 = eVar.f13359h;
                                iArr19[1] = 0;
                                iArr19[3] = 0;
                            }
                            i11 = eVar.f13373o;
                            if (i11 > 0) {
                                measuredWidth2 = Math.max(i11, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i12 = eVar.f13375p;
                            if (i12 > 0) {
                                measuredWidth2 = Math.min(i12, measuredWidth2);
                            }
                            i13 = eVar.f13379r;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = eVar.f13381s;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (!z16) {
                                if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                }
                            } else if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        } else {
                            if (view instanceof j) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z10) {
                                int[] iArr110 = eVar.f13359h;
                                iArr110[0] = measuredWidth;
                                iArr110[2] = measuredHeight;
                            } else {
                                int[] iArr111 = eVar.f13359h;
                                iArr111[0] = 0;
                                iArr111[2] = 0;
                            }
                            if (z11) {
                                int[] iArr112 = eVar.f13359h;
                                iArr112[1] = measuredHeight;
                                iArr112[3] = measuredWidth;
                            } else {
                                int[] iArr113 = eVar.f13359h;
                                iArr113[1] = 0;
                                iArr113[3] = 0;
                            }
                            i11 = eVar.f13373o;
                            if (i11 > 0) {
                                measuredWidth2 = Math.max(i11, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i12 = eVar.f13375p;
                            if (i12 > 0) {
                                measuredWidth2 = Math.min(i12, measuredWidth2);
                            }
                            i13 = eVar.f13379r;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = eVar.f13381s;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (!z16) {
                                if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                }
                            } else if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        }
                        if (baseline != -1) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (measuredWidth2 == aVar.f13973c) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        aVar.f13979i = z19;
                        if (bVar3.f22746Y) {
                            z18 = true;
                        }
                        if (z18) {
                            aVar.f13979i = true;
                        }
                        aVar.f13975e = measuredWidth2;
                        aVar.f13976f = measuredHeight2;
                        aVar.f13978h = z18;
                        aVar.f13977g = baseline;
                    }
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f22795f, i18 + eVar.z(), -1);
                    eVar.f13359h[2] = -1;
                }
                z10 = true;
                i10 = iArr[bVar5.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f22796g, i17, -2);
                        eVar.f13359h[3] = -2;
                    } else {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                iMakeMeasureSpec2 = 0;
                                z11 = false;
                            } else {
                                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f22796g, i17, -2);
                                if (eVar.f13369m == 1) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                int[] iArr20 = eVar.f13359h;
                                iArr20[3] = 0;
                                if (aVar.f13980j) {
                                    if (z20) {
                                        z21 = false;
                                    } else {
                                        z21 = false;
                                    }
                                    if (z20) {
                                    }
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                                }
                            }
                            bVar = Q0.e.b.MATCH_CONSTRAINT;
                            if (bVar4 == bVar) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (bVar5 == bVar) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            bVar2 = Q0.e.b.MATCH_PARENT;
                            if (bVar5 != bVar2) {
                                z14 = true;
                            } else {
                                z14 = true;
                            }
                            if (bVar4 != bVar2) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            if (z12) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (z13) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            bVar3 = (b) view.getLayoutParams();
                            if (aVar.f13980j) {
                                if (view instanceof j) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                if (z10) {
                                    int[] iArr114 = eVar.f13359h;
                                    iArr114[0] = measuredWidth;
                                    iArr114[2] = measuredHeight;
                                } else {
                                    int[] iArr115 = eVar.f13359h;
                                    iArr115[0] = 0;
                                    iArr115[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr116 = eVar.f13359h;
                                    iArr116[1] = measuredHeight;
                                    iArr116[3] = measuredWidth;
                                } else {
                                    int[] iArr117 = eVar.f13359h;
                                    iArr117[1] = 0;
                                    iArr117[3] = 0;
                                }
                                i11 = eVar.f13373o;
                                if (i11 > 0) {
                                    measuredWidth2 = Math.max(i11, measuredWidth);
                                } else {
                                    measuredWidth2 = measuredWidth;
                                }
                                i12 = eVar.f13375p;
                                if (i12 > 0) {
                                    measuredWidth2 = Math.min(i12, measuredWidth2);
                                }
                                i13 = eVar.f13379r;
                                if (i13 > 0) {
                                    measuredHeight2 = Math.max(i13, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i14 = eVar.f13381s;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.min(i14, measuredHeight2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                }
                                if (measuredWidth == measuredWidth2) {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                            } else {
                                if (view instanceof j) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                if (z10) {
                                    int[] iArr118 = eVar.f13359h;
                                    iArr118[0] = measuredWidth;
                                    iArr118[2] = measuredHeight;
                                } else {
                                    int[] iArr119 = eVar.f13359h;
                                    iArr119[0] = 0;
                                    iArr119[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr1110 = eVar.f13359h;
                                    iArr1110[1] = measuredHeight;
                                    iArr1110[3] = measuredWidth;
                                } else {
                                    int[] iArr1111 = eVar.f13359h;
                                    iArr1111[1] = 0;
                                    iArr1111[3] = 0;
                                }
                                i11 = eVar.f13373o;
                                if (i11 > 0) {
                                    measuredWidth2 = Math.max(i11, measuredWidth);
                                } else {
                                    measuredWidth2 = measuredWidth;
                                }
                                i12 = eVar.f13375p;
                                if (i12 > 0) {
                                    measuredWidth2 = Math.min(i12, measuredWidth2);
                                }
                                i13 = eVar.f13379r;
                                if (i13 > 0) {
                                    measuredHeight2 = Math.max(i13, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i14 = eVar.f13381s;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.min(i14, measuredHeight2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                }
                                if (measuredWidth == measuredWidth2) {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != measuredWidth2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                            }
                            if (baseline != -1) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (measuredWidth2 == aVar.f13973c) {
                                z19 = true;
                            } else {
                                z19 = true;
                            }
                            aVar.f13979i = z19;
                            if (bVar3.f22746Y) {
                                z18 = true;
                            }
                            if (z18) {
                                aVar.f13979i = true;
                            }
                            aVar.f13975e = measuredWidth2;
                            aVar.f13976f = measuredHeight2;
                            aVar.f13978h = z18;
                            aVar.f13977g = baseline;
                        }
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f22796g, i17 + eVar.N(), -1);
                        eVar.f13359h[3] = -1;
                    }
                    z11 = true;
                    bVar = Q0.e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (bVar5 == bVar) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    bVar2 = Q0.e.b.MATCH_PARENT;
                    if (bVar5 != bVar2) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (bVar4 != bVar2) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    if (z12) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (z13) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    bVar3 = (b) view.getLayoutParams();
                    if (aVar.f13980j) {
                        if (view instanceof j) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z10) {
                            int[] iArr1112 = eVar.f13359h;
                            iArr1112[0] = measuredWidth;
                            iArr1112[2] = measuredHeight;
                        } else {
                            int[] iArr1113 = eVar.f13359h;
                            iArr1113[0] = 0;
                            iArr1113[2] = 0;
                        }
                        if (z11) {
                            int[] iArr1114 = eVar.f13359h;
                            iArr1114[1] = measuredHeight;
                            iArr1114[3] = measuredWidth;
                        } else {
                            int[] iArr1115 = eVar.f13359h;
                            iArr1115[1] = 0;
                            iArr1115[3] = 0;
                        }
                        i11 = eVar.f13373o;
                        if (i11 > 0) {
                            measuredWidth2 = Math.max(i11, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i12 = eVar.f13375p;
                        if (i12 > 0) {
                            measuredWidth2 = Math.min(i12, measuredWidth2);
                        }
                        i13 = eVar.f13379r;
                        if (i13 > 0) {
                            measuredHeight2 = Math.max(i13, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i14 = eVar.f13381s;
                        if (i14 > 0) {
                            measuredHeight2 = Math.min(i14, measuredHeight2);
                        }
                        if (!z16) {
                            if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                            }
                        } else if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    } else {
                        if (view instanceof j) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        if (z10) {
                            int[] iArr1116 = eVar.f13359h;
                            iArr1116[0] = measuredWidth;
                            iArr1116[2] = measuredHeight;
                        } else {
                            int[] iArr1117 = eVar.f13359h;
                            iArr1117[0] = 0;
                            iArr1117[2] = 0;
                        }
                        if (z11) {
                            int[] iArr1118 = eVar.f13359h;
                            iArr1118[1] = measuredHeight;
                            iArr1118[3] = measuredWidth;
                        } else {
                            int[] iArr1119 = eVar.f13359h;
                            iArr1119[1] = 0;
                            iArr1119[3] = 0;
                        }
                        i11 = eVar.f13373o;
                        if (i11 > 0) {
                            measuredWidth2 = Math.max(i11, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i12 = eVar.f13375p;
                        if (i12 > 0) {
                            measuredWidth2 = Math.min(i12, measuredWidth2);
                        }
                        i13 = eVar.f13379r;
                        if (i13 > 0) {
                            measuredHeight2 = Math.max(i13, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i14 = eVar.f13381s;
                        if (i14 > 0) {
                            measuredHeight2 = Math.min(i14, measuredHeight2);
                        }
                        if (!z16) {
                            if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                            }
                        } else if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                        }
                        if (measuredWidth == measuredWidth2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                    }
                    if (baseline != -1) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (measuredWidth2 == aVar.f13973c) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    aVar.f13979i = z19;
                    if (bVar3.f22746Y) {
                        z18 = true;
                    }
                    if (z18) {
                        aVar.f13979i = true;
                    }
                    aVar.f13975e = measuredWidth2;
                    aVar.f13976f = measuredHeight2;
                    aVar.f13978h = z18;
                    aVar.f13977g = baseline;
                }
                int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                eVar.f13359h[3] = i16;
                iMakeMeasureSpec2 = iMakeMeasureSpec4;
                z11 = false;
                bVar = Q0.e.b.MATCH_CONSTRAINT;
                if (bVar4 == bVar) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (bVar5 == bVar) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                bVar2 = Q0.e.b.MATCH_PARENT;
                if (bVar5 != bVar2) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (bVar4 != bVar2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                bVar3 = (b) view.getLayoutParams();
                if (aVar.f13980j) {
                    if (view instanceof j) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z10) {
                        int[] iArr11110 = eVar.f13359h;
                        iArr11110[0] = measuredWidth;
                        iArr11110[2] = measuredHeight;
                    } else {
                        int[] iArr11111 = eVar.f13359h;
                        iArr11111[0] = 0;
                        iArr11111[2] = 0;
                    }
                    if (z11) {
                        int[] iArr11112 = eVar.f13359h;
                        iArr11112[1] = measuredHeight;
                        iArr11112[3] = measuredWidth;
                    } else {
                        int[] iArr11113 = eVar.f13359h;
                        iArr11113[1] = 0;
                        iArr11113[3] = 0;
                    }
                    i11 = eVar.f13373o;
                    if (i11 > 0) {
                        measuredWidth2 = Math.max(i11, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i12 = eVar.f13375p;
                    if (i12 > 0) {
                        measuredWidth2 = Math.min(i12, measuredWidth2);
                    }
                    i13 = eVar.f13379r;
                    if (i13 > 0) {
                        measuredHeight2 = Math.max(i13, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i14 = eVar.f13381s;
                    if (i14 > 0) {
                        measuredHeight2 = Math.min(i14, measuredHeight2);
                    }
                    if (!z16) {
                        if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                        }
                    } else if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                } else {
                    if (view instanceof j) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z10) {
                        int[] iArr11114 = eVar.f13359h;
                        iArr11114[0] = measuredWidth;
                        iArr11114[2] = measuredHeight;
                    } else {
                        int[] iArr11115 = eVar.f13359h;
                        iArr11115[0] = 0;
                        iArr11115[2] = 0;
                    }
                    if (z11) {
                        int[] iArr11116 = eVar.f13359h;
                        iArr11116[1] = measuredHeight;
                        iArr11116[3] = measuredWidth;
                    } else {
                        int[] iArr11117 = eVar.f13359h;
                        iArr11117[1] = 0;
                        iArr11117[3] = 0;
                    }
                    i11 = eVar.f13373o;
                    if (i11 > 0) {
                        measuredWidth2 = Math.max(i11, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i12 = eVar.f13375p;
                    if (i12 > 0) {
                        measuredWidth2 = Math.min(i12, measuredWidth2);
                    }
                    i13 = eVar.f13379r;
                    if (i13 > 0) {
                        measuredHeight2 = Math.max(i13, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i14 = eVar.f13381s;
                    if (i14 > 0) {
                        measuredHeight2 = Math.min(i14, measuredHeight2);
                    }
                    if (!z16) {
                        if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                        }
                    } else if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                }
                if (baseline != -1) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (measuredWidth2 == aVar.f13973c) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                aVar.f13979i = z19;
                if (bVar3.f22746Y) {
                    z18 = true;
                }
                if (z18) {
                    aVar.f13979i = true;
                }
                aVar.f13975e = measuredWidth2;
                aVar.f13976f = measuredHeight2;
                aVar.f13978h = z18;
                aVar.f13977g = baseline;
            }
            int iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
            eVar.f13359h[2] = i15;
            iMakeMeasureSpec = iMakeMeasureSpec5;
            z10 = false;
            i10 = iArr[bVar5.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f22796g, i17, -2);
                    eVar.f13359h[3] = -2;
                } else {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            iMakeMeasureSpec2 = 0;
                            z11 = false;
                        } else {
                            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f22796g, i17, -2);
                            if (eVar.f13369m == 1) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            int[] iArr21 = eVar.f13359h;
                            iArr21[3] = 0;
                            if (aVar.f13980j) {
                                if (z20) {
                                    z21 = false;
                                } else {
                                    z21 = false;
                                }
                                if (z20) {
                                }
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                            }
                        }
                        bVar = Q0.e.b.MATCH_CONSTRAINT;
                        if (bVar4 == bVar) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (bVar5 == bVar) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        bVar2 = Q0.e.b.MATCH_PARENT;
                        if (bVar5 != bVar2) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (bVar4 != bVar2) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (z12) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (z13) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        bVar3 = (b) view.getLayoutParams();
                        if (aVar.f13980j) {
                            if (view instanceof j) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z10) {
                                int[] iArr11118 = eVar.f13359h;
                                iArr11118[0] = measuredWidth;
                                iArr11118[2] = measuredHeight;
                            } else {
                                int[] iArr11119 = eVar.f13359h;
                                iArr11119[0] = 0;
                                iArr11119[2] = 0;
                            }
                            if (z11) {
                                int[] iArr111110 = eVar.f13359h;
                                iArr111110[1] = measuredHeight;
                                iArr111110[3] = measuredWidth;
                            } else {
                                int[] iArr111111 = eVar.f13359h;
                                iArr111111[1] = 0;
                                iArr111111[3] = 0;
                            }
                            i11 = eVar.f13373o;
                            if (i11 > 0) {
                                measuredWidth2 = Math.max(i11, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i12 = eVar.f13375p;
                            if (i12 > 0) {
                                measuredWidth2 = Math.min(i12, measuredWidth2);
                            }
                            i13 = eVar.f13379r;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = eVar.f13381s;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (!z16) {
                                if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                }
                            } else if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        } else {
                            if (view instanceof j) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            if (z10) {
                                int[] iArr111112 = eVar.f13359h;
                                iArr111112[0] = measuredWidth;
                                iArr111112[2] = measuredHeight;
                            } else {
                                int[] iArr111113 = eVar.f13359h;
                                iArr111113[0] = 0;
                                iArr111113[2] = 0;
                            }
                            if (z11) {
                                int[] iArr111114 = eVar.f13359h;
                                iArr111114[1] = measuredHeight;
                                iArr111114[3] = measuredWidth;
                            } else {
                                int[] iArr111115 = eVar.f13359h;
                                iArr111115[1] = 0;
                                iArr111115[3] = 0;
                            }
                            i11 = eVar.f13373o;
                            if (i11 > 0) {
                                measuredWidth2 = Math.max(i11, measuredWidth);
                            } else {
                                measuredWidth2 = measuredWidth;
                            }
                            i12 = eVar.f13375p;
                            if (i12 > 0) {
                                measuredWidth2 = Math.min(i12, measuredWidth2);
                            }
                            i13 = eVar.f13379r;
                            if (i13 > 0) {
                                measuredHeight2 = Math.max(i13, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i14 = eVar.f13381s;
                            if (i14 > 0) {
                                measuredHeight2 = Math.min(i14, measuredHeight2);
                            }
                            if (!z16) {
                                if (z17) {
                                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                                }
                            } else if (z17) {
                                measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                            }
                            if (measuredWidth == measuredWidth2) {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != measuredWidth2) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                        }
                        if (baseline != -1) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (measuredWidth2 == aVar.f13973c) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        aVar.f13979i = z19;
                        if (bVar3.f22746Y) {
                            z18 = true;
                        }
                        if (z18) {
                            aVar.f13979i = true;
                        }
                        aVar.f13975e = measuredWidth2;
                        aVar.f13976f = measuredHeight2;
                        aVar.f13978h = z18;
                        aVar.f13977g = baseline;
                    }
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f22796g, i17 + eVar.N(), -1);
                    eVar.f13359h[3] = -1;
                }
                z11 = true;
                bVar = Q0.e.b.MATCH_CONSTRAINT;
                if (bVar4 == bVar) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (bVar5 == bVar) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                bVar2 = Q0.e.b.MATCH_PARENT;
                if (bVar5 != bVar2) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (bVar4 != bVar2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                bVar3 = (b) view.getLayoutParams();
                if (aVar.f13980j) {
                    if (view instanceof j) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z10) {
                        int[] iArr111116 = eVar.f13359h;
                        iArr111116[0] = measuredWidth;
                        iArr111116[2] = measuredHeight;
                    } else {
                        int[] iArr111117 = eVar.f13359h;
                        iArr111117[0] = 0;
                        iArr111117[2] = 0;
                    }
                    if (z11) {
                        int[] iArr111118 = eVar.f13359h;
                        iArr111118[1] = measuredHeight;
                        iArr111118[3] = measuredWidth;
                    } else {
                        int[] iArr111119 = eVar.f13359h;
                        iArr111119[1] = 0;
                        iArr111119[3] = 0;
                    }
                    i11 = eVar.f13373o;
                    if (i11 > 0) {
                        measuredWidth2 = Math.max(i11, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i12 = eVar.f13375p;
                    if (i12 > 0) {
                        measuredWidth2 = Math.min(i12, measuredWidth2);
                    }
                    i13 = eVar.f13379r;
                    if (i13 > 0) {
                        measuredHeight2 = Math.max(i13, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i14 = eVar.f13381s;
                    if (i14 > 0) {
                        measuredHeight2 = Math.min(i14, measuredHeight2);
                    }
                    if (!z16) {
                        if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                        }
                    } else if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                } else {
                    if (view instanceof j) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    if (z10) {
                        int[] iArr1111110 = eVar.f13359h;
                        iArr1111110[0] = measuredWidth;
                        iArr1111110[2] = measuredHeight;
                    } else {
                        int[] iArr1111111 = eVar.f13359h;
                        iArr1111111[0] = 0;
                        iArr1111111[2] = 0;
                    }
                    if (z11) {
                        int[] iArr1111112 = eVar.f13359h;
                        iArr1111112[1] = measuredHeight;
                        iArr1111112[3] = measuredWidth;
                    } else {
                        int[] iArr1111113 = eVar.f13359h;
                        iArr1111113[1] = 0;
                        iArr1111113[3] = 0;
                    }
                    i11 = eVar.f13373o;
                    if (i11 > 0) {
                        measuredWidth2 = Math.max(i11, measuredWidth);
                    } else {
                        measuredWidth2 = measuredWidth;
                    }
                    i12 = eVar.f13375p;
                    if (i12 > 0) {
                        measuredWidth2 = Math.min(i12, measuredWidth2);
                    }
                    i13 = eVar.f13379r;
                    if (i13 > 0) {
                        measuredHeight2 = Math.max(i13, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i14 = eVar.f13381s;
                    if (i14 > 0) {
                        measuredHeight2 = Math.min(i14, measuredHeight2);
                    }
                    if (!z16) {
                        if (z17) {
                            measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                        }
                    } else if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                    }
                    if (measuredWidth == measuredWidth2) {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != measuredWidth2) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                }
                if (baseline != -1) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (measuredWidth2 == aVar.f13973c) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                aVar.f13979i = z19;
                if (bVar3.f22746Y) {
                    z18 = true;
                }
                if (z18) {
                    aVar.f13979i = true;
                }
                aVar.f13975e = measuredWidth2;
                aVar.f13976f = measuredHeight2;
                aVar.f13978h = z18;
                aVar.f13977g = baseline;
            }
            int iMakeMeasureSpec6 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
            eVar.f13359h[3] = i16;
            iMakeMeasureSpec2 = iMakeMeasureSpec6;
            z11 = false;
            bVar = Q0.e.b.MATCH_CONSTRAINT;
            if (bVar4 == bVar) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (bVar5 == bVar) {
                z13 = true;
            } else {
                z13 = false;
            }
            bVar2 = Q0.e.b.MATCH_PARENT;
            if (bVar5 != bVar2) {
                z14 = true;
            } else {
                z14 = true;
            }
            if (bVar4 != bVar2) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (z12) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (z13) {
                z17 = false;
            } else {
                z17 = false;
            }
            bVar3 = (b) view.getLayoutParams();
            if (aVar.f13980j) {
                if (view instanceof j) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z10) {
                    int[] iArr1111114 = eVar.f13359h;
                    iArr1111114[0] = measuredWidth;
                    iArr1111114[2] = measuredHeight;
                } else {
                    int[] iArr1111115 = eVar.f13359h;
                    iArr1111115[0] = 0;
                    iArr1111115[2] = 0;
                }
                if (z11) {
                    int[] iArr1111116 = eVar.f13359h;
                    iArr1111116[1] = measuredHeight;
                    iArr1111116[3] = measuredWidth;
                } else {
                    int[] iArr1111117 = eVar.f13359h;
                    iArr1111117[1] = 0;
                    iArr1111117[3] = 0;
                }
                i11 = eVar.f13373o;
                if (i11 > 0) {
                    measuredWidth2 = Math.max(i11, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i12 = eVar.f13375p;
                if (i12 > 0) {
                    measuredWidth2 = Math.min(i12, measuredWidth2);
                }
                i13 = eVar.f13379r;
                if (i13 > 0) {
                    measuredHeight2 = Math.max(i13, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i14 = eVar.f13381s;
                if (i14 > 0) {
                    measuredHeight2 = Math.min(i14, measuredHeight2);
                }
                if (!z16) {
                    if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                    }
                } else if (z17) {
                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            } else {
                if (view instanceof j) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                if (z10) {
                    int[] iArr1111118 = eVar.f13359h;
                    iArr1111118[0] = measuredWidth;
                    iArr1111118[2] = measuredHeight;
                } else {
                    int[] iArr1111119 = eVar.f13359h;
                    iArr1111119[0] = 0;
                    iArr1111119[2] = 0;
                }
                if (z11) {
                    int[] iArr11111110 = eVar.f13359h;
                    iArr11111110[1] = measuredHeight;
                    iArr11111110[3] = measuredWidth;
                } else {
                    int[] iArr11111111 = eVar.f13359h;
                    iArr11111111[1] = 0;
                    iArr11111111[3] = 0;
                }
                i11 = eVar.f13373o;
                if (i11 > 0) {
                    measuredWidth2 = Math.max(i11, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i12 = eVar.f13375p;
                if (i12 > 0) {
                    measuredWidth2 = Math.min(i12, measuredWidth2);
                }
                i13 = eVar.f13379r;
                if (i13 > 0) {
                    measuredHeight2 = Math.max(i13, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i14 = eVar.f13381s;
                if (i14 > 0) {
                    measuredHeight2 = Math.min(i14, measuredHeight2);
                }
                if (!z16) {
                    if (z17) {
                        measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                    }
                } else if (z17) {
                    measuredHeight2 = (int) ((measuredWidth2 / eVar.f13335Q) + 0.5f);
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
            }
            if (baseline != -1) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (measuredWidth2 == aVar.f13973c) {
                z19 = true;
            } else {
                z19 = true;
            }
            aVar.f13979i = z19;
            if (bVar3.f22746Y) {
                z18 = true;
            }
            if (z18) {
                aVar.f13979i = true;
            }
            aVar.f13975e = measuredWidth2;
            aVar.f13976f = measuredHeight2;
            aVar.f13978h = z18;
            aVar.f13977g = baseline;
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f22791b = i12;
            this.f22792c = i13;
            this.f22793d = i14;
            this.f22794e = i15;
            this.f22795f = i10;
            this.f22796g = i11;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22711q = new SparseArray();
        this.f22712r = new ArrayList(4);
        this.f22713s = new Q0.f();
        this.f22714t = 0;
        this.f22715u = 0;
        this.f22716v = Integer.MAX_VALUE;
        this.f22717w = Integer.MAX_VALUE;
        this.f22718x = true;
        this.f22719y = 263;
        this.f22720z = null;
        this.f22698A = null;
        this.f22699B = -1;
        this.f22700C = new HashMap();
        this.f22701D = -1;
        this.f22702E = -1;
        this.f22703F = -1;
        this.f22704G = -1;
        this.f22705H = 0;
        this.f22706I = 0;
        this.f22707J = new SparseArray();
        this.f22708K = new c(this);
        this.f22709L = 0;
        this.f22710M = 0;
        j(attributeSet, 0, 0);
    }

    private final Q0.e g(int i10) {
        if (i10 == 0) {
            return this.f22713s;
        }
        View viewFindViewById = (View) this.f22711q.get(i10);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i10)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f22713s;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((b) viewFindViewById.getLayoutParams()).f22775n0;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    private void j(AttributeSet attributeSet, int i10, int i11) {
        this.f22713s.c0(this);
        this.f22713s.f1(this.f22708K);
        this.f22711q.put(getId(), this);
        this.f22720z = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f23099a1, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == i.f23169k1) {
                    this.f22714t = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22714t);
                } else if (index == i.f23176l1) {
                    this.f22715u = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22715u);
                } else if (index == i.f23155i1) {
                    this.f22716v = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22716v);
                } else if (index == i.f23162j1) {
                    this.f22717w = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22717w);
                } else if (index == i.f23010L2) {
                    this.f22719y = typedArrayObtainStyledAttributes.getInt(index, this.f22719y);
                } else if (index == i.f23015M1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f22698A = null;
                        }
                    }
                } else if (index == i.f23225s1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        e eVar = new e();
                        this.f22720z = eVar;
                        eVar.k(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f22720z = null;
                    }
                    this.f22699B = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f22713s.g1(this.f22719y);
    }

    private void l() {
        this.f22718x = true;
        this.f22701D = -1;
        this.f22702E = -1;
        this.f22703F = -1;
        this.f22704G = -1;
        this.f22705H = 0;
        this.f22706I = 0;
    }

    private void p() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            Q0.e eVarI = i(getChildAt(i10));
            if (eVarI != null) {
                eVarI.Y();
            }
        }
        if (zIsInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    q(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    g(childAt.getId()).d0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f22699B != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                getChildAt(i12).getId();
            }
        }
        e eVar = this.f22720z;
        if (eVar != null) {
            eVar.d(this, true);
        }
        this.f22713s.M0();
        int size = this.f22712r.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                ((androidx.constraintlayout.widget.c) this.f22712r.get(i13)).l(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            getChildAt(i14);
        }
        this.f22707J.clear();
        this.f22707J.put(0, this.f22713s);
        this.f22707J.put(getId(), this.f22713s);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = getChildAt(i15);
            this.f22707J.put(childAt2.getId(), i(childAt2));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt3 = getChildAt(i16);
            Q0.e eVarI2 = i(childAt3);
            if (eVarI2 != null) {
                b bVar = (b) childAt3.getLayoutParams();
                this.f22713s.b(eVarI2);
                b(zIsInEditMode, childAt3, eVarI2, bVar, this.f22707J);
            }
        }
    }

    private boolean s() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            p();
        }
        return z10;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a1  */
    protected void b(boolean z10, View view, Q0.e eVar, b bVar, SparseArray sparseArray) {
        Q0.e eVar2;
        Q0.e eVar3;
        Q0.e eVar4;
        Q0.e eVar5;
        Q0.e eVar6;
        int i10;
        float f10;
        View view2;
        Q0.e eVar7;
        int i11;
        bVar.a();
        bVar.f22777o0 = false;
        eVar.D0(view.getVisibility());
        if (bVar.f22751b0) {
            eVar.p0(true);
            eVar.D0(8);
        }
        eVar.c0(view);
        if (view instanceof androidx.constraintlayout.widget.c) {
            ((androidx.constraintlayout.widget.c) view).h(eVar, this.f22713s.a1());
        }
        if (bVar.f22747Z) {
            Q0.h hVar = (Q0.h) eVar;
            int i12 = bVar.f22769k0;
            int i13 = bVar.f22771l0;
            float f11 = bVar.f22773m0;
            if (f11 != -1.0f) {
                hVar.Q0(f11);
                return;
            } else if (i12 != -1) {
                hVar.O0(i12);
                return;
            } else {
                if (i13 != -1) {
                    hVar.P0(i13);
                    return;
                }
                return;
            }
        }
        int i14 = bVar.f22755d0;
        int i15 = bVar.f22757e0;
        int i16 = bVar.f22759f0;
        int i17 = bVar.f22761g0;
        int i18 = bVar.f22763h0;
        int i19 = bVar.f22765i0;
        float f12 = bVar.f22767j0;
        int i20 = bVar.f22772m;
        if (i20 != -1) {
            Q0.e eVar8 = (Q0.e) sparseArray.get(i20);
            if (eVar8 != null) {
                eVar.k(eVar8, bVar.f22776o, bVar.f22774n);
            }
            eVar6 = eVar;
        } else {
            if (i14 != -1) {
                Q0.e eVar9 = (Q0.e) sparseArray.get(i14);
                if (eVar9 != null) {
                    Q0.d.b bVar2 = Q0.d.b.LEFT;
                    eVar.T(bVar2, eVar9, bVar2, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i18);
                }
            } else if (i15 != -1 && (eVar2 = (Q0.e) sparseArray.get(i15)) != null) {
                eVar.T(Q0.d.b.LEFT, eVar2, Q0.d.b.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i18);
            }
            if (i16 != -1) {
                Q0.e eVar10 = (Q0.e) sparseArray.get(i16);
                if (eVar10 != null) {
                    eVar.T(Q0.d.b.RIGHT, eVar10, Q0.d.b.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i19);
                }
            } else if (i17 != -1 && (eVar3 = (Q0.e) sparseArray.get(i17)) != null) {
                Q0.d.b bVar3 = Q0.d.b.RIGHT;
                eVar.T(bVar3, eVar3, bVar3, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i19);
            }
            int i21 = bVar.f22762h;
            if (i21 != -1) {
                Q0.e eVar11 = (Q0.e) sparseArray.get(i21);
                if (eVar11 != null) {
                    Q0.d.b bVar4 = Q0.d.b.TOP;
                    eVar.T(bVar4, eVar11, bVar4, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f22783u);
                }
            } else {
                int i22 = bVar.f22764i;
                if (i22 != -1 && (eVar4 = (Q0.e) sparseArray.get(i22)) != null) {
                    eVar.T(Q0.d.b.TOP, eVar4, Q0.d.b.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f22783u);
                }
            }
            int i23 = bVar.f22766j;
            if (i23 != -1) {
                Q0.e eVar12 = (Q0.e) sparseArray.get(i23);
                if (eVar12 != null) {
                    eVar.T(Q0.d.b.BOTTOM, eVar12, Q0.d.b.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f22785w);
                }
            } else {
                int i24 = bVar.f22768k;
                if (i24 != -1 && (eVar5 = (Q0.e) sparseArray.get(i24)) != null) {
                    Q0.d.b bVar5 = Q0.d.b.BOTTOM;
                    eVar6 = eVar;
                    eVar6.T(bVar5, eVar5, bVar5, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f22785w);
                }
                i10 = bVar.f22770l;
                if (i10 != -1) {
                    view2 = (View) this.f22711q.get(i10);
                    eVar7 = (Q0.e) sparseArray.get(bVar.f22770l);
                    if (eVar7 != null && view2 != null && (view2.getLayoutParams() instanceof b)) {
                        b bVar6 = (b) view2.getLayoutParams();
                        bVar.f22746Y = true;
                        bVar6.f22746Y = true;
                        Q0.d.b bVar7 = Q0.d.b.BASELINE;
                        eVar6.m(bVar7).b(eVar7.m(bVar7), 0, -1, true);
                        eVar6.g0(true);
                        bVar6.f22775n0.g0(true);
                        eVar6.m(Q0.d.b.TOP).l();
                        eVar6.m(Q0.d.b.BOTTOM).l();
                    }
                }
                if (f12 >= 0.0f) {
                    eVar6.i0(f12);
                }
                f10 = bVar.f22722A;
                if (f10 >= 0.0f) {
                    eVar6.x0(f10);
                }
            }
            eVar6 = eVar;
            i10 = bVar.f22770l;
            if (i10 != -1) {
                view2 = (View) this.f22711q.get(i10);
                eVar7 = (Q0.e) sparseArray.get(bVar.f22770l);
                if (eVar7 != null) {
                    b bVar8 = (b) view2.getLayoutParams();
                    bVar.f22746Y = true;
                    bVar8.f22746Y = true;
                    Q0.d.b bVar9 = Q0.d.b.BASELINE;
                    eVar6.m(bVar9).b(eVar7.m(bVar9), 0, -1, true);
                    eVar6.g0(true);
                    bVar8.f22775n0.g0(true);
                    eVar6.m(Q0.d.b.TOP).l();
                    eVar6.m(Q0.d.b.BOTTOM).l();
                }
            }
            if (f12 >= 0.0f) {
                eVar6.i0(f12);
            }
            f10 = bVar.f22722A;
            if (f10 >= 0.0f) {
                eVar6.x0(f10);
            }
        }
        if (z10 && ((i11 = bVar.f22738Q) != -1 || bVar.f22739R != -1)) {
            eVar6.v0(i11, bVar.f22739R);
        }
        if (bVar.f22744W) {
            eVar6.l0(Q0.e.b.FIXED);
            eVar6.E0(((ViewGroup.MarginLayoutParams) bVar).width);
            if (((ViewGroup.MarginLayoutParams) bVar).width == -2) {
                eVar6.l0(Q0.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).width == -1) {
            if (bVar.f22741T) {
                eVar6.l0(Q0.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.l0(Q0.e.b.MATCH_PARENT);
            }
            eVar6.m(Q0.d.b.LEFT).f13304e = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            eVar6.m(Q0.d.b.RIGHT).f13304e = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        } else {
            eVar6.l0(Q0.e.b.MATCH_CONSTRAINT);
            eVar6.E0(0);
        }
        if (bVar.f22745X) {
            eVar6.A0(Q0.e.b.FIXED);
            eVar6.h0(((ViewGroup.MarginLayoutParams) bVar).height);
            if (((ViewGroup.MarginLayoutParams) bVar).height == -2) {
                eVar6.A0(Q0.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).height == -1) {
            if (bVar.f22742U) {
                eVar6.A0(Q0.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.A0(Q0.e.b.MATCH_PARENT);
            }
            eVar6.m(Q0.d.b.TOP).f13304e = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            eVar6.m(Q0.d.b.BOTTOM).f13304e = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        } else {
            eVar6.A0(Q0.e.b.MATCH_CONSTRAINT);
            eVar6.h0(0);
        }
        eVar6.e0(bVar.f22723B);
        eVar6.n0(bVar.f22726E);
        eVar6.C0(bVar.f22727F);
        eVar6.j0(bVar.f22728G);
        eVar6.y0(bVar.f22729H);
        eVar6.m0(bVar.f22730I, bVar.f22732K, bVar.f22734M, bVar.f22736O);
        eVar6.B0(bVar.f22731J, bVar.f22733L, bVar.f22735N, bVar.f22737P);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f22712r;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                ((androidx.constraintlayout.widget.c) this.f22712r.get(i10)).k(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    public Object e(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap map = this.f22700C;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f22700C.get(str);
    }

    @Override // android.view.View
    public void forceLayout() {
        l();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.f22717w;
    }

    public int getMaxWidth() {
        return this.f22716v;
    }

    public int getMinHeight() {
        return this.f22715u;
    }

    public int getMinWidth() {
        return this.f22714t;
    }

    public int getOptimizationLevel() {
        return this.f22713s.V0();
    }

    public View h(int i10) {
        return (View) this.f22711q.get(i10);
    }

    public final Q0.e i(View view) {
        if (view == this) {
            return this.f22713s;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f22775n0;
    }

    protected boolean k() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    protected void m(int i10) {
        this.f22698A = new d(getContext(), this, i10);
    }

    protected void n(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.f22708K;
        int i14 = cVar.f22794e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f22793d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.f22716v, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f22717w, iResolveSizeAndState2);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f22701D = iMin;
        this.f22702E = iMin2;
    }

    protected void o(Q0.f fVar, int i10, int i11, int i12) {
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i14 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.f22708K.c(i11, i12, iMax, iMax2, paddingWidth, i14);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (k()) {
                i13 = iMax4;
            }
            int i15 = size - paddingWidth;
            int i16 = size2 - i14;
            r(fVar, mode, i15, mode2, i16);
            fVar.c1(i10, mode, i15, mode2, i16, this.f22701D, this.f22702E, i13, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i13 = iMax3;
        int i17 = size - paddingWidth;
        int i18 = size2 - i14;
        r(fVar, mode, i17, mode2, i18);
        fVar.c1(i10, mode, i17, mode2, i18, this.f22701D, this.f22702E, i13, iMax);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            Q0.e eVar = bVar.f22775n0;
            if ((childAt.getVisibility() != 8 || bVar.f22747Z || bVar.f22749a0 || bVar.f22753c0 || zIsInEditMode) && !bVar.f22751b0) {
                int iQ = eVar.Q();
                int iR = eVar.R();
                childAt.layout(iQ, iR, eVar.P() + iQ, eVar.v() + iR);
            }
        }
        int size = this.f22712r.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                ((androidx.constraintlayout.widget.c) this.f22712r.get(i15)).i(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        this.f22709L = i10;
        this.f22710M = i11;
        this.f22713s.h1(k());
        if (this.f22718x) {
            this.f22718x = false;
            if (s()) {
                this.f22713s.j1();
            }
        }
        o(this.f22713s, this.f22719y, i10, i11);
        n(i10, i11, this.f22713s.P(), this.f22713s.v(), this.f22713s.b1(), this.f22713s.Z0());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        Q0.e eVarI = i(view);
        if ((view instanceof g) && !(eVarI instanceof Q0.h)) {
            b bVar = (b) view.getLayoutParams();
            Q0.h hVar = new Q0.h();
            bVar.f22775n0 = hVar;
            bVar.f22747Z = true;
            hVar.R0(bVar.f22740S);
        }
        if (view instanceof androidx.constraintlayout.widget.c) {
            androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) view;
            cVar.m();
            ((b) view.getLayoutParams()).f22749a0 = true;
            if (!this.f22712r.contains(cVar)) {
                this.f22712r.add(cVar);
            }
        }
        this.f22711q.put(view.getId(), view);
        this.f22718x = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f22711q.remove(view.getId());
        this.f22713s.L0(i(view));
        this.f22712r.remove(view);
        this.f22718x = true;
    }

    public void q(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f22700C == null) {
                this.f22700C = new HashMap();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f22700C.put(strSubstring, num);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 Q0.e$b) = (r2v3 Q0.e$b), (r2v0 Q0.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    protected void r(Q0.f fVar, int i10, int i11, int i12, int i13) {
        Q0.e.b bVar;
        c cVar = this.f22708K;
        int i14 = cVar.f22794e;
        int i15 = cVar.f22793d;
        Q0.e.b bVar2 = Q0.e.b.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            bVar = Q0.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f22714t);
            }
        } else if (i10 == 0) {
            bVar = Q0.e.b.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.f22714t) : 0;
        } else if (i10 != 1073741824) {
            bVar = bVar2;
        } else {
            i11 = Math.min(this.f22716v - i15, i11);
            bVar = bVar2;
        }
        if (i12 == Integer.MIN_VALUE) {
            bVar2 = Q0.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f22715u);
            }
        } else if (i12 == 0) {
            bVar2 = Q0.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f22715u);
            } else {
                i13 = 0;
            }
        } else if (i12 != 1073741824) {
            i13 = 0;
        } else {
            i13 = Math.min(this.f22717w - i14, i13);
        }
        if (i11 != fVar.P() || i13 != fVar.v()) {
            fVar.Y0();
        }
        fVar.F0(0);
        fVar.G0(0);
        fVar.s0(this.f22716v - i15);
        fVar.r0(this.f22717w - i14);
        fVar.u0(0);
        fVar.t0(0);
        fVar.l0(bVar);
        fVar.E0(i11);
        fVar.A0(bVar2);
        fVar.h0(i13);
        fVar.u0(this.f22714t - i15);
        fVar.t0(this.f22715u - i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        l();
        super.requestLayout();
    }

    public void setConstraintSet(e eVar) {
        this.f22720z = eVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.f22711q.remove(getId());
        super.setId(i10);
        this.f22711q.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f22717w) {
            return;
        }
        this.f22717w = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f22716v) {
            return;
        }
        this.f22716v = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f22715u) {
            return;
        }
        this.f22715u = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f22714t) {
            return;
        }
        this.f22714t = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(f fVar) {
        d dVar = this.f22698A;
        if (dVar != null) {
            dVar.c(fVar);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f22719y = i10;
        this.f22713s.g1(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f22711q = new SparseArray();
        this.f22712r = new ArrayList(4);
        this.f22713s = new Q0.f();
        this.f22714t = 0;
        this.f22715u = 0;
        this.f22716v = Integer.MAX_VALUE;
        this.f22717w = Integer.MAX_VALUE;
        this.f22718x = true;
        this.f22719y = 263;
        this.f22720z = null;
        this.f22698A = null;
        this.f22699B = -1;
        this.f22700C = new HashMap();
        this.f22701D = -1;
        this.f22702E = -1;
        this.f22703F = -1;
        this.f22704G = -1;
        this.f22705H = 0;
        this.f22706I = 0;
        this.f22707J = new SparseArray();
        this.f22708K = new c(this);
        this.f22709L = 0;
        this.f22710M = 0;
        j(attributeSet, i10, 0);
    }

    public static class b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public float f22722A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public String f22723B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        float f22724C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        int f22725D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public float f22726E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public float f22727F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f22728G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f22729H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f22730I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f22731J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f22732K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f22733L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f22734M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f22735N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public float f22736O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public float f22737P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f22738Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f22739R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f22740S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public boolean f22741T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public boolean f22742U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public String f22743V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        boolean f22744W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        boolean f22745X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        boolean f22746Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        boolean f22747Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22748a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        boolean f22749a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22750b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        boolean f22751b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f22752c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        boolean f22753c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22754d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        int f22755d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f22756e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        int f22757e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f22758f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        int f22759f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f22760g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        int f22761g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f22762h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        int f22763h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f22764i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        int f22765i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f22766j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        float f22767j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f22768k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        int f22769k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f22770l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f22771l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f22772m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        float f22773m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f22774n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        Q0.e f22775n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f22776o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f22777o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f22778p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f22779q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f22780r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f22781s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f22782t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f22783u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f22784v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f22785w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f22786x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f22787y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f22788z;

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f22789a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f22789a = sparseIntArray;
                sparseIntArray.append(i.f23177l2, 8);
                sparseIntArray.append(i.f23184m2, 9);
                sparseIntArray.append(i.f23198o2, 10);
                sparseIntArray.append(i.f23205p2, 11);
                sparseIntArray.append(i.f23247v2, 12);
                sparseIntArray.append(i.f23240u2, 13);
                sparseIntArray.append(i.f23057T1, 14);
                sparseIntArray.append(i.f23051S1, 15);
                sparseIntArray.append(i.f23039Q1, 16);
                sparseIntArray.append(i.f23063U1, 2);
                sparseIntArray.append(i.f23075W1, 3);
                sparseIntArray.append(i.f23069V1, 4);
                sparseIntArray.append(i.f22962D2, 49);
                sparseIntArray.append(i.f22968E2, 50);
                sparseIntArray.append(i.f23100a2, 5);
                sparseIntArray.append(i.f23107b2, 6);
                sparseIntArray.append(i.f23114c2, 7);
                sparseIntArray.append(i.f23106b1, 1);
                sparseIntArray.append(i.f23212q2, 17);
                sparseIntArray.append(i.f23219r2, 18);
                sparseIntArray.append(i.f23093Z1, 19);
                sparseIntArray.append(i.f23087Y1, 20);
                sparseIntArray.append(i.f22986H2, 21);
                sparseIntArray.append(i.f23004K2, 22);
                sparseIntArray.append(i.f22992I2, 23);
                sparseIntArray.append(i.f22974F2, 24);
                sparseIntArray.append(i.f22998J2, 25);
                sparseIntArray.append(i.f22980G2, 26);
                sparseIntArray.append(i.f23149h2, 29);
                sparseIntArray.append(i.f23254w2, 30);
                sparseIntArray.append(i.f23081X1, 44);
                sparseIntArray.append(i.f23163j2, 45);
                sparseIntArray.append(i.f23266y2, 46);
                sparseIntArray.append(i.f23156i2, 47);
                sparseIntArray.append(i.f23260x2, 48);
                sparseIntArray.append(i.f23027O1, 27);
                sparseIntArray.append(i.f23021N1, 28);
                sparseIntArray.append(i.f23272z2, 31);
                sparseIntArray.append(i.f23121d2, 32);
                sparseIntArray.append(i.f22950B2, 33);
                sparseIntArray.append(i.f22944A2, 34);
                sparseIntArray.append(i.f22956C2, 35);
                sparseIntArray.append(i.f23135f2, 36);
                sparseIntArray.append(i.f23128e2, 37);
                sparseIntArray.append(i.f23142g2, 38);
                sparseIntArray.append(i.f23170k2, 39);
                sparseIntArray.append(i.f23233t2, 40);
                sparseIntArray.append(i.f23191n2, 41);
                sparseIntArray.append(i.f23045R1, 42);
                sparseIntArray.append(i.f23033P1, 43);
                sparseIntArray.append(i.f23226s2, 51);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            int i10;
            super(context, attributeSet);
            this.f22748a = -1;
            this.f22750b = -1;
            this.f22752c = -1.0f;
            this.f22754d = -1;
            this.f22756e = -1;
            this.f22758f = -1;
            this.f22760g = -1;
            this.f22762h = -1;
            this.f22764i = -1;
            this.f22766j = -1;
            this.f22768k = -1;
            this.f22770l = -1;
            this.f22772m = -1;
            this.f22774n = 0;
            this.f22776o = 0.0f;
            this.f22778p = -1;
            this.f22779q = -1;
            this.f22780r = -1;
            this.f22781s = -1;
            this.f22782t = -1;
            this.f22783u = -1;
            this.f22784v = -1;
            this.f22785w = -1;
            this.f22786x = -1;
            this.f22787y = -1;
            this.f22788z = 0.5f;
            this.f22722A = 0.5f;
            this.f22723B = null;
            this.f22724C = 0.0f;
            this.f22725D = 1;
            this.f22726E = -1.0f;
            this.f22727F = -1.0f;
            this.f22728G = 0;
            this.f22729H = 0;
            this.f22730I = 0;
            this.f22731J = 0;
            this.f22732K = 0;
            this.f22733L = 0;
            this.f22734M = 0;
            this.f22735N = 0;
            this.f22736O = 1.0f;
            this.f22737P = 1.0f;
            this.f22738Q = -1;
            this.f22739R = -1;
            this.f22740S = -1;
            this.f22741T = false;
            this.f22742U = false;
            this.f22743V = null;
            this.f22744W = true;
            this.f22745X = true;
            this.f22746Y = false;
            this.f22747Z = false;
            this.f22749a0 = false;
            this.f22751b0 = false;
            this.f22753c0 = false;
            this.f22755d0 = -1;
            this.f22757e0 = -1;
            this.f22759f0 = -1;
            this.f22761g0 = -1;
            this.f22763h0 = -1;
            this.f22765i0 = -1;
            this.f22767j0 = 0.5f;
            this.f22775n0 = new Q0.e();
            this.f22777o0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f23099a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = a.f22789a.get(index);
                switch (i12) {
                    case 1:
                        this.f22740S = typedArrayObtainStyledAttributes.getInt(index, this.f22740S);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f22772m);
                        this.f22772m = resourceId;
                        if (resourceId == -1) {
                            this.f22772m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f22774n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22774n);
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f22776o) % 360.0f;
                        this.f22776o = f10;
                        if (f10 < 0.0f) {
                            this.f22776o = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f22748a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22748a);
                        break;
                    case 6:
                        this.f22750b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22750b);
                        break;
                    case 7:
                        this.f22752c = typedArrayObtainStyledAttributes.getFloat(index, this.f22752c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22754d);
                        this.f22754d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f22754d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22756e);
                        this.f22756e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f22756e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22758f);
                        this.f22758f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f22758f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22760g);
                        this.f22760g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f22760g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22762h);
                        this.f22762h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f22762h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22764i);
                        this.f22764i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f22764i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22766j);
                        this.f22766j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f22766j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22768k);
                        this.f22768k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f22768k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22770l);
                        this.f22770l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f22770l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22778p);
                        this.f22778p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f22778p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22779q);
                        this.f22779q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f22779q = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22780r);
                        this.f22780r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f22780r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f22781s);
                        this.f22781s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f22781s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f22782t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22782t);
                        break;
                    case 22:
                        this.f22783u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22783u);
                        break;
                    case 23:
                        this.f22784v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22784v);
                        break;
                    case 24:
                        this.f22785w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22785w);
                        break;
                    case 25:
                        this.f22786x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22786x);
                        break;
                    case 26:
                        this.f22787y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22787y);
                        break;
                    case 27:
                        this.f22741T = typedArrayObtainStyledAttributes.getBoolean(index, this.f22741T);
                        break;
                    case 28:
                        this.f22742U = typedArrayObtainStyledAttributes.getBoolean(index, this.f22742U);
                        break;
                    case 29:
                        this.f22788z = typedArrayObtainStyledAttributes.getFloat(index, this.f22788z);
                        break;
                    case 30:
                        this.f22722A = typedArrayObtainStyledAttributes.getFloat(index, this.f22722A);
                        break;
                    case 31:
                        int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f22730I = i13;
                        if (i13 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        int i14 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f22731J = i14;
                        if (i14 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f22732K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22732K);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f22732K) == -2) {
                                this.f22732K = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f22734M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22734M);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f22734M) == -2) {
                                this.f22734M = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f22736O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f22736O));
                        this.f22730I = 2;
                        break;
                    case 36:
                        try {
                            this.f22733L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22733L);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f22733L) == -2) {
                                this.f22733L = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f22735N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22735N);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f22735N) == -2) {
                                this.f22735N = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f22737P = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f22737P));
                        this.f22731J = 2;
                        break;
                    default:
                        switch (i12) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.f22723B = string;
                                this.f22724C = Float.NaN;
                                this.f22725D = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.f22723B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i10 = 0;
                                    } else {
                                        String strSubstring = this.f22723B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.f22725D = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.f22725D = 1;
                                        }
                                        i10 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.f22723B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.f22723B.substring(i10);
                                        if (strSubstring2.length() > 0) {
                                            this.f22724C = Float.parseFloat(strSubstring2);
                                        }
                                    } else {
                                        String strSubstring3 = this.f22723B.substring(i10, iIndexOf2);
                                        String strSubstring4 = this.f22723B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                            try {
                                                float f11 = Float.parseFloat(strSubstring3);
                                                float f12 = Float.parseFloat(strSubstring4);
                                                if (f11 > 0.0f && f12 > 0.0f) {
                                                    if (this.f22725D == 1) {
                                                        this.f22724C = Math.abs(f12 / f11);
                                                    } else {
                                                        this.f22724C = Math.abs(f11 / f12);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.f22726E = typedArrayObtainStyledAttributes.getFloat(index, this.f22726E);
                                break;
                            case 46:
                                this.f22727F = typedArrayObtainStyledAttributes.getFloat(index, this.f22727F);
                                break;
                            case 47:
                                this.f22728G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f22729H = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f22738Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22738Q);
                                break;
                            case 50:
                                this.f22739R = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22739R);
                                break;
                            case 51:
                                this.f22743V = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.f22747Z = false;
            this.f22744W = true;
            this.f22745X = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f22741T) {
                this.f22744W = false;
                if (this.f22730I == 0) {
                    this.f22730I = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f22742U) {
                this.f22745X = false;
                if (this.f22731J == 0) {
                    this.f22731J = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f22744W = false;
                if (i10 == 0 && this.f22730I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f22741T = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f22745X = false;
                if (i11 == 0 && this.f22731J == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f22742U = true;
                }
            }
            if (this.f22752c == -1.0f && this.f22748a == -1 && this.f22750b == -1) {
                return;
            }
            this.f22747Z = true;
            this.f22744W = true;
            this.f22745X = true;
            if (!(this.f22775n0 instanceof Q0.h)) {
                this.f22775n0 = new Q0.h();
            }
            ((Q0.h) this.f22775n0).R0(this.f22740S);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0048  */
        /* JADX WARN: Code duplicated, block: B:20:0x004f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0056  */
        /* JADX WARN: Code duplicated, block: B:26:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x0062  */
        /* JADX WARN: Code duplicated, block: B:36:0x0074  */
        /* JADX WARN: Code duplicated, block: B:37:0x007c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x007e  */
        /* JADX WARN: Code duplicated, block: B:39:0x0085 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0087  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f22759f0 = -1;
            this.f22761g0 = -1;
            this.f22755d0 = -1;
            this.f22757e0 = -1;
            this.f22763h0 = this.f22782t;
            this.f22765i0 = this.f22784v;
            float f10 = this.f22788z;
            this.f22767j0 = f10;
            int i17 = this.f22748a;
            this.f22769k0 = i17;
            int i18 = this.f22750b;
            this.f22771l0 = i18;
            float f11 = this.f22752c;
            this.f22773m0 = f11;
            if (z11) {
                int i19 = this.f22778p;
                if (i19 != -1) {
                    this.f22759f0 = i19;
                } else {
                    int i20 = this.f22779q;
                    if (i20 != -1) {
                        this.f22761g0 = i20;
                    } else {
                        i11 = this.f22780r;
                        if (i11 != -1) {
                            this.f22757e0 = i11;
                            z10 = true;
                        }
                        i12 = this.f22781s;
                        if (i12 != -1) {
                            this.f22755d0 = i12;
                            z10 = true;
                        }
                        i13 = this.f22786x;
                        if (i13 != -1) {
                            this.f22765i0 = i13;
                        }
                        i14 = this.f22787y;
                        if (i14 != -1) {
                            this.f22763h0 = i14;
                        }
                        if (z10) {
                            this.f22767j0 = 1.0f - f10;
                        }
                        if (this.f22747Z && this.f22740S == 1) {
                            if (f11 != -1.0f) {
                                this.f22773m0 = 1.0f - f11;
                                this.f22769k0 = -1;
                                this.f22771l0 = -1;
                            } else if (i17 != -1) {
                                this.f22771l0 = i17;
                                this.f22769k0 = -1;
                                this.f22773m0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f22769k0 = i18;
                                this.f22771l0 = -1;
                                this.f22773m0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f22780r;
                if (i11 != -1) {
                    this.f22757e0 = i11;
                    z10 = true;
                }
                i12 = this.f22781s;
                if (i12 != -1) {
                    this.f22755d0 = i12;
                    z10 = true;
                }
                i13 = this.f22786x;
                if (i13 != -1) {
                    this.f22765i0 = i13;
                }
                i14 = this.f22787y;
                if (i14 != -1) {
                    this.f22763h0 = i14;
                }
                if (z10) {
                    this.f22767j0 = 1.0f - f10;
                }
                if (this.f22747Z) {
                    if (f11 != -1.0f) {
                        this.f22773m0 = 1.0f - f11;
                        this.f22769k0 = -1;
                        this.f22771l0 = -1;
                    } else if (i17 != -1) {
                        this.f22771l0 = i17;
                        this.f22769k0 = -1;
                        this.f22773m0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f22769k0 = i18;
                        this.f22771l0 = -1;
                        this.f22773m0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f22778p;
                if (i21 != -1) {
                    this.f22757e0 = i21;
                }
                int i22 = this.f22779q;
                if (i22 != -1) {
                    this.f22755d0 = i22;
                }
                int i23 = this.f22780r;
                if (i23 != -1) {
                    this.f22759f0 = i23;
                }
                int i24 = this.f22781s;
                if (i24 != -1) {
                    this.f22761g0 = i24;
                }
                int i25 = this.f22786x;
                if (i25 != -1) {
                    this.f22763h0 = i25;
                }
                int i26 = this.f22787y;
                if (i26 != -1) {
                    this.f22765i0 = i26;
                }
            }
            if (this.f22780r == -1 && this.f22781s == -1 && this.f22779q == -1 && this.f22778p == -1) {
                int i27 = this.f22758f;
                if (i27 != -1) {
                    this.f22759f0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f22760g;
                    if (i28 != -1) {
                        this.f22761g0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f22754d;
                if (i29 != -1) {
                    this.f22755d0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f22756e;
                if (i30 != -1) {
                    this.f22757e0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f22748a = -1;
            this.f22750b = -1;
            this.f22752c = -1.0f;
            this.f22754d = -1;
            this.f22756e = -1;
            this.f22758f = -1;
            this.f22760g = -1;
            this.f22762h = -1;
            this.f22764i = -1;
            this.f22766j = -1;
            this.f22768k = -1;
            this.f22770l = -1;
            this.f22772m = -1;
            this.f22774n = 0;
            this.f22776o = 0.0f;
            this.f22778p = -1;
            this.f22779q = -1;
            this.f22780r = -1;
            this.f22781s = -1;
            this.f22782t = -1;
            this.f22783u = -1;
            this.f22784v = -1;
            this.f22785w = -1;
            this.f22786x = -1;
            this.f22787y = -1;
            this.f22788z = 0.5f;
            this.f22722A = 0.5f;
            this.f22723B = null;
            this.f22724C = 0.0f;
            this.f22725D = 1;
            this.f22726E = -1.0f;
            this.f22727F = -1.0f;
            this.f22728G = 0;
            this.f22729H = 0;
            this.f22730I = 0;
            this.f22731J = 0;
            this.f22732K = 0;
            this.f22733L = 0;
            this.f22734M = 0;
            this.f22735N = 0;
            this.f22736O = 1.0f;
            this.f22737P = 1.0f;
            this.f22738Q = -1;
            this.f22739R = -1;
            this.f22740S = -1;
            this.f22741T = false;
            this.f22742U = false;
            this.f22743V = null;
            this.f22744W = true;
            this.f22745X = true;
            this.f22746Y = false;
            this.f22747Z = false;
            this.f22749a0 = false;
            this.f22751b0 = false;
            this.f22753c0 = false;
            this.f22755d0 = -1;
            this.f22757e0 = -1;
            this.f22759f0 = -1;
            this.f22761g0 = -1;
            this.f22763h0 = -1;
            this.f22765i0 = -1;
            this.f22767j0 = 0.5f;
            this.f22775n0 = new Q0.e();
            this.f22777o0 = false;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f22748a = -1;
            this.f22750b = -1;
            this.f22752c = -1.0f;
            this.f22754d = -1;
            this.f22756e = -1;
            this.f22758f = -1;
            this.f22760g = -1;
            this.f22762h = -1;
            this.f22764i = -1;
            this.f22766j = -1;
            this.f22768k = -1;
            this.f22770l = -1;
            this.f22772m = -1;
            this.f22774n = 0;
            this.f22776o = 0.0f;
            this.f22778p = -1;
            this.f22779q = -1;
            this.f22780r = -1;
            this.f22781s = -1;
            this.f22782t = -1;
            this.f22783u = -1;
            this.f22784v = -1;
            this.f22785w = -1;
            this.f22786x = -1;
            this.f22787y = -1;
            this.f22788z = 0.5f;
            this.f22722A = 0.5f;
            this.f22723B = null;
            this.f22724C = 0.0f;
            this.f22725D = 1;
            this.f22726E = -1.0f;
            this.f22727F = -1.0f;
            this.f22728G = 0;
            this.f22729H = 0;
            this.f22730I = 0;
            this.f22731J = 0;
            this.f22732K = 0;
            this.f22733L = 0;
            this.f22734M = 0;
            this.f22735N = 0;
            this.f22736O = 1.0f;
            this.f22737P = 1.0f;
            this.f22738Q = -1;
            this.f22739R = -1;
            this.f22740S = -1;
            this.f22741T = false;
            this.f22742U = false;
            this.f22743V = null;
            this.f22744W = true;
            this.f22745X = true;
            this.f22746Y = false;
            this.f22747Z = false;
            this.f22749a0 = false;
            this.f22751b0 = false;
            this.f22753c0 = false;
            this.f22755d0 = -1;
            this.f22757e0 = -1;
            this.f22759f0 = -1;
            this.f22761g0 = -1;
            this.f22763h0 = -1;
            this.f22765i0 = -1;
            this.f22767j0 = 0.5f;
            this.f22775n0 = new Q0.e();
            this.f22777o0 = false;
        }
    }
}
