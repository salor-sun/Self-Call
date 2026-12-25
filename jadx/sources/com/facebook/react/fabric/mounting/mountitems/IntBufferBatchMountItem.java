package com.facebook.react.fabric.mounting.mountitems;

import E6.a;
import Q5.b;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.uimanager.InterfaceC2111l0;
import com.swmansion.reanimated.BuildConfig;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.I;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001e¨\u0006$"}, d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;", "Lcom/facebook/react/fabric/mounting/mountitems/BatchMountItem;", "", "surfaceId", "", "intBuffer", "", "", "objBuffer", "commitNumber", "<init>", "(I[I[Ljava/lang/Object;I)V", "", "reason", "LMa/D;", "beginMarkers", "(Ljava/lang/String;)V", "endMarkers", "()V", "Lcom/facebook/react/fabric/mounting/MountingManager;", "mountingManager", "execute", "(Lcom/facebook/react/fabric/mounting/MountingManager;)V", "getSurfaceId", "()I", "", "isBatchEmpty", "()Z", "toString", "()Ljava/lang/String;", "I", "[I", "[Ljava/lang/Object;", "intBufferLen", "objBufferLen", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class IntBufferBatchMountItem implements BatchMountItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int INSTRUCTION_CREATE = 2;
    public static final int INSTRUCTION_DELETE = 4;
    public static final int INSTRUCTION_FLAG_MULTIPLE = 1;
    public static final int INSTRUCTION_INSERT = 8;
    public static final int INSTRUCTION_REMOVE = 16;
    public static final int INSTRUCTION_UPDATE_EVENT_EMITTER = 256;
    public static final int INSTRUCTION_UPDATE_LAYOUT = 128;
    public static final int INSTRUCTION_UPDATE_OVERFLOW_INSET = 1024;
    public static final int INSTRUCTION_UPDATE_PADDING = 512;
    public static final int INSTRUCTION_UPDATE_PROPS = 32;
    public static final int INSTRUCTION_UPDATE_STATE = 64;
    private static final String TAG;
    private final int commitNumber;
    private final int[] intBuffer;
    private final int intBufferLen;
    private final Object[] objBuffer;
    private final int objBufferLen;
    private final int surfaceId;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\tH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "INSTRUCTION_FLAG_MULTIPLE", "", "INSTRUCTION_CREATE", "INSTRUCTION_DELETE", "INSTRUCTION_INSERT", "INSTRUCTION_REMOVE", "INSTRUCTION_UPDATE_PROPS", "INSTRUCTION_UPDATE_STATE", "INSTRUCTION_UPDATE_LAYOUT", "INSTRUCTION_UPDATE_EVENT_EMITTER", "INSTRUCTION_UPDATE_PADDING", "INSTRUCTION_UPDATE_OVERFLOW_INSET", "nameForInstructionString", "type", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String nameForInstructionString(int type) {
            if (type == 2) {
                return "CREATE";
            }
            if (type == 4) {
                return "DELETE";
            }
            if (type == 8) {
                return "INSERT";
            }
            if (type == 16) {
                return "REMOVE";
            }
            if (type == 32) {
                return "UPDATE_PROPS";
            }
            if (type == 64) {
                return "UPDATE_STATE";
            }
            if (type == 128) {
                return "UPDATE_LAYOUT";
            }
            if (type == 256) {
                return "UPDATE_EVENT_EMITTER";
            }
            if (type != 512) {
                return type != 1024 ? "UNKNOWN" : "UPDATE_OVERFLOW_INSET";
            }
            return "UPDATE_PADDING";
        }

        public final String getTAG() {
            return IntBufferBatchMountItem.TAG;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = IntBufferBatchMountItem.class.getSimpleName();
        n.f(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    public IntBufferBatchMountItem(int i10, int[] iArr, Object[] objArr, int i11) {
        n.g(iArr, "intBuffer");
        n.g(objArr, "objBuffer");
        this.surfaceId = i10;
        this.intBuffer = iArr;
        this.objBuffer = objArr;
        this.commitNumber = i11;
        this.intBufferLen = iArr.length;
        this.objBufferLen = objArr.length;
    }

    private final void beginMarkers(String reason) {
        a.c(0L, "IntBufferBatchMountItem::" + reason);
        int i10 = this.commitNumber;
        if (i10 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START, null, i10);
        }
    }

    private final void endMarkers() {
        int i10 = this.commitNumber;
        if (i10 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END, null, i10);
        }
        a.i(0L);
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(MountingManager mountingManager) {
        int i10;
        int i11;
        int i12;
        int i13;
        n.g(mountingManager, "mountingManager");
        SurfaceMountingManager surfaceManager = mountingManager.getSurfaceManager(this.surfaceId);
        if (surfaceManager == null) {
            p146k4.a.o(TAG, "Skipping batch of MountItems; no SurfaceMountingManager found for [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (surfaceManager.isStopped()) {
            p146k4.a.o(TAG, "Skipping batch of MountItems; was stopped [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (b.i()) {
            p146k4.a.c(TAG, "Executing IntBufferBatchMountItem on surface [%d]", Integer.valueOf(this.surfaceId));
        }
        beginMarkers("mountViews");
        int i14 = 0;
        int i15 = 0;
        while (i14 < this.intBufferLen) {
            int[] iArr = this.intBuffer;
            int i16 = i14 + 1;
            int i17 = iArr[i14];
            int i18 = i17 & (-2);
            if ((i17 & 1) != 0) {
                int i19 = iArr[i16];
                i16 = i14 + 2;
                i10 = i19;
            } else {
                i10 = 1;
            }
            int i20 = 2;
            a.d(0L, "IntBufferBatchMountItem::mountInstructions::" + INSTANCE.nameForInstructionString(i18), new String[]{"numInstructions", String.valueOf(i10)}, 2);
            int i21 = 0;
            int i22 = i15;
            while (i21 < i10) {
                if (i18 == i20) {
                    i20 = i20;
                    i21 = i21;
                    int i23 = i22 + 1;
                    String str = (String) this.objBuffer[i22];
                    if (str == null) {
                        str = "";
                    }
                    String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(str);
                    int[] iArr2 = this.intBuffer;
                    int i24 = iArr2[i16];
                    Object[] objArr = this.objBuffer;
                    ReadableMap readableMap = (ReadableMap) objArr[i23];
                    int i25 = i22 + 3;
                    InterfaceC2111l0 interfaceC2111l0 = (InterfaceC2111l0) objArr[i22 + 2];
                    i22 += 4;
                    EventEmitterWrapper eventEmitterWrapper = (EventEmitterWrapper) objArr[i25];
                    int i26 = i16 + 2;
                    surfaceManager.createView(fabricComponentName, i24, readableMap, interfaceC2111l0, eventEmitterWrapper, iArr2[i16 + 1] == 1);
                    i16 = i26;
                } else if (i18 == 4) {
                    i20 = i20;
                    i21 = i21;
                    surfaceManager.deleteView(this.intBuffer[i16]);
                    i16++;
                } else if (i18 == 8) {
                    i20 = i20;
                    i21 = i21;
                    int[] iArr3 = this.intBuffer;
                    int i27 = iArr3[i16];
                    int i28 = i16 + 2;
                    int i29 = iArr3[i16 + 1];
                    i16 += 3;
                    surfaceManager.addViewAt(i29, i27, iArr3[i28]);
                } else if (i18 != 16) {
                    if (i18 == 32) {
                        i11 = i16 + 1;
                        i12 = i22 + 1;
                        surfaceManager.updateProps(this.intBuffer[i16], (ReadableMap) this.objBuffer[i22]);
                    } else if (i18 == 64) {
                        i11 = i16 + 1;
                        i12 = i22 + 1;
                        surfaceManager.updateState(this.intBuffer[i16], (InterfaceC2111l0) this.objBuffer[i22]);
                    } else if (i18 == 128) {
                        int[] iArr4 = this.intBuffer;
                        i20 = i20;
                        i21 = i21;
                        surfaceManager.updateLayout(iArr4[i16], iArr4[i16 + 1], iArr4[i16 + 2], iArr4[i16 + 3], iArr4[i16 + 4], iArr4[i16 + 5], iArr4[i16 + 6], iArr4[i16 + 7]);
                        i16 += 8;
                    } else if (i18 != 256) {
                        if (i18 == 512) {
                            int[] iArr5 = this.intBuffer;
                            i13 = i16 + 5;
                            surfaceManager.updatePadding(iArr5[i16], iArr5[i16 + 1], iArr5[i16 + 2], iArr5[i16 + 3], iArr5[i16 + 4]);
                        } else {
                            if (i18 != 1024) {
                                throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i18 + " at index: " + i16);
                            }
                            int[] iArr6 = this.intBuffer;
                            i13 = i16 + 5;
                            surfaceManager.updateOverflowInset(iArr6[i16], iArr6[i16 + 1], iArr6[i16 + 2], iArr6[i16 + 3], iArr6[i16 + 4]);
                        }
                        i21 = i21;
                        i16 = i13;
                        i20 = i20;
                    } else {
                        i22++;
                        EventEmitterWrapper eventEmitterWrapper2 = (EventEmitterWrapper) this.objBuffer[i22];
                        if (eventEmitterWrapper2 != null) {
                            surfaceManager.updateEventEmitter(this.intBuffer[i16], eventEmitterWrapper2);
                            i16++;
                        }
                        i20 = i20;
                        i21 = i21;
                    }
                    i16 = i11;
                    i22 = i12;
                } else {
                    i20 = i20;
                    i21 = i21;
                    int[] iArr7 = this.intBuffer;
                    int i30 = iArr7[i16];
                    int i31 = i16 + 2;
                    int i32 = iArr7[i16 + 1];
                    i16 += 3;
                    surfaceManager.removeViewAt(i30, i32, iArr7[i31]);
                }
                i21++;
                i20 = i20;
            }
            a.i(0L);
            i14 = i16;
            i15 = i22;
        }
        endMarkers();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.surfaceId;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.BatchMountItem
    public boolean isBatchEmpty() {
        return this.intBufferLen == 0;
    }

    public String toString() {
        int i10;
        int i11;
        int i12;
        int i13;
        try {
            StringBuilder sb2 = new StringBuilder();
            I i14 = I.f27321a;
            int i15 = 1;
            String str = String.format(Locale.ROOT, "IntBufferBatchMountItem [surface:%d]:\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.surfaceId)}, 1));
            n.f(str, "format(...)");
            sb2.append(str);
            int i16 = 0;
            int i17 = 0;
            while (i16 < this.intBufferLen) {
                int[] iArr = this.intBuffer;
                int i18 = i16 + 1;
                int i19 = iArr[i16];
                int i20 = i19 & (-2);
                if ((i19 & i15) != 0) {
                    int i21 = i16 + 2;
                    i10 = iArr[i18];
                    i18 = i21;
                } else {
                    i10 = i15;
                }
                i16 = i18;
                int i22 = 0;
                while (i22 < i10) {
                    if (i20 != 2) {
                        if (i20 == 4) {
                            I i23 = I.f27321a;
                            i11 = i16 + 1;
                            String str2 = String.format(Locale.ROOT, "DELETE [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i16])}, 1));
                            n.f(str2, "format(...)");
                            sb2.append(str2);
                        } else if (i20 == 8) {
                            I i24 = I.f27321a;
                            Locale locale = Locale.ROOT;
                            Integer numValueOf = Integer.valueOf(this.intBuffer[i16]);
                            int i25 = i16 + 2;
                            Integer numValueOf2 = Integer.valueOf(this.intBuffer[i16 + 1]);
                            i16 += 3;
                            String str3 = String.format(locale, "INSERT [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{numValueOf, numValueOf2, Integer.valueOf(this.intBuffer[i25])}, 3));
                            n.f(str3, "format(...)");
                            sb2.append(str3);
                        } else if (i20 != 16) {
                            String string = "<hidden>";
                            if (i20 == 32) {
                                i12 = i17 + 1;
                                Object obj = this.objBuffer[i17];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (obj == null || (string = obj.toString()) == null)) {
                                    string = "<null>";
                                }
                                I i26 = I.f27321a;
                                i13 = i16 + 1;
                                String str4 = String.format(Locale.ROOT, "UPDATE PROPS [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i16]), string}, 2));
                                n.f(str4, "format(...)");
                                sb2.append(str4);
                            } else if (i20 == 64) {
                                i12 = i17 + 1;
                                InterfaceC2111l0 interfaceC2111l0 = (InterfaceC2111l0) this.objBuffer[i17];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (interfaceC2111l0 == null || (string = interfaceC2111l0.toString()) == null)) {
                                    string = "<null>";
                                }
                                I i27 = I.f27321a;
                                i13 = i16 + 1;
                                String str5 = String.format(Locale.ROOT, "UPDATE STATE [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i16]), string}, 2));
                                n.f(str5, "format(...)");
                                sb2.append(str5);
                            } else if (i20 == 128) {
                                I i28 = I.f27321a;
                                Locale locale2 = Locale.ROOT;
                                Integer numValueOf3 = Integer.valueOf(this.intBuffer[i16]);
                                Integer numValueOf4 = Integer.valueOf(this.intBuffer[i16 + 1]);
                                Integer numValueOf5 = Integer.valueOf(this.intBuffer[i16 + 2]);
                                Integer numValueOf6 = Integer.valueOf(this.intBuffer[i16 + 3]);
                                Integer numValueOf7 = Integer.valueOf(this.intBuffer[i16 + 4]);
                                Integer numValueOf8 = Integer.valueOf(this.intBuffer[i16 + 5]);
                                int i29 = i16 + 7;
                                Integer numValueOf9 = Integer.valueOf(this.intBuffer[i16 + 6]);
                                i16 += 8;
                                String str6 = String.format(locale2, "UPDATE LAYOUT [%d]->[%d]: x:%d y:%d w:%d h:%d displayType:%d layoutDirection:%d\n", Arrays.copyOf(new Object[]{numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, numValueOf8, numValueOf9, Integer.valueOf(this.intBuffer[i29])}, 8));
                                n.f(str6, "format(...)");
                                sb2.append(str6);
                            } else if (i20 == 256) {
                                i17++;
                                I i30 = I.f27321a;
                                i11 = i16 + 1;
                                String str7 = String.format(Locale.ROOT, "UPDATE EVENTEMITTER [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i16])}, 1));
                                n.f(str7, "format(...)");
                                sb2.append(str7);
                            } else if (i20 == 512) {
                                I i31 = I.f27321a;
                                Locale locale3 = Locale.ROOT;
                                Integer numValueOf10 = Integer.valueOf(this.intBuffer[i16]);
                                Integer numValueOf11 = Integer.valueOf(this.intBuffer[i16 + 1]);
                                Integer numValueOf12 = Integer.valueOf(this.intBuffer[i16 + 2]);
                                int i32 = i16 + 4;
                                Integer numValueOf13 = Integer.valueOf(this.intBuffer[i16 + 3]);
                                i16 += 5;
                                String str8 = String.format(locale3, "UPDATE PADDING [%d]: top:%d right:%d bottom:%d left:%d\n", Arrays.copyOf(new Object[]{numValueOf10, numValueOf11, numValueOf12, numValueOf13, Integer.valueOf(this.intBuffer[i32])}, 5));
                                n.f(str8, "format(...)");
                                sb2.append(str8);
                            } else {
                                if (i20 != 1024) {
                                    p146k4.a.m(TAG, "String so far: " + ((Object) sb2));
                                    throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i20 + " at index: " + i16);
                                }
                                I i33 = I.f27321a;
                                Locale locale4 = Locale.ROOT;
                                Integer numValueOf14 = Integer.valueOf(this.intBuffer[i16]);
                                Integer numValueOf15 = Integer.valueOf(this.intBuffer[i16 + 1]);
                                Integer numValueOf16 = Integer.valueOf(this.intBuffer[i16 + 2]);
                                int i34 = i16 + 4;
                                Integer numValueOf17 = Integer.valueOf(this.intBuffer[i16 + 3]);
                                i16 += 5;
                                String str9 = String.format(locale4, "UPDATE OVERFLOWINSET [%d]: left:%d top:%d right:%d bottom:%d\n", Arrays.copyOf(new Object[]{numValueOf14, numValueOf15, numValueOf16, numValueOf17, Integer.valueOf(this.intBuffer[i34])}, 5));
                                n.f(str9, "format(...)");
                                sb2.append(str9);
                            }
                            i17 = i12;
                            i16 = i13;
                        } else {
                            I i35 = I.f27321a;
                            Locale locale5 = Locale.ROOT;
                            Integer numValueOf18 = Integer.valueOf(this.intBuffer[i16]);
                            int i36 = i16 + 2;
                            Integer numValueOf19 = Integer.valueOf(this.intBuffer[i16 + 1]);
                            i16 += 3;
                            String str10 = String.format(locale5, "REMOVE [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{numValueOf18, numValueOf19, Integer.valueOf(this.intBuffer[i36])}, 3));
                            n.f(str10, "format(...)");
                            sb2.append(str10);
                        }
                        i16 = i11;
                    } else {
                        String str11 = (String) this.objBuffer[i17];
                        if (str11 == null) {
                            str11 = "";
                        }
                        String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(str11);
                        i17 += 4;
                        I i37 = I.f27321a;
                        Locale locale6 = Locale.ROOT;
                        int i38 = i16 + 1;
                        Integer numValueOf20 = Integer.valueOf(this.intBuffer[i16]);
                        i16 += 2;
                        String str12 = String.format(locale6, "CREATE [%d] - layoutable:%d - %s\n", Arrays.copyOf(new Object[]{numValueOf20, Integer.valueOf(this.intBuffer[i38]), fabricComponentName}, 3));
                        n.f(str12, "format(...)");
                        sb2.append(str12);
                    }
                    i22++;
                    i15 = 1;
                }
            }
            String string2 = sb2.toString();
            n.f(string2, "toString(...)");
            return string2;
        } catch (Exception e10) {
            p146k4.a.n(TAG, "Caught exception trying to print", e10);
            StringBuilder sb3 = new StringBuilder();
            for (int i39 = 0; i39 < this.intBufferLen; i39++) {
                sb3.append(this.intBuffer[i39]);
                sb3.append(", ");
            }
            p146k4.a.m(TAG, sb3.toString());
            for (int i40 = 0; i40 < this.objBufferLen; i40++) {
                String str13 = TAG;
                Object obj2 = this.objBuffer[i40];
                p146k4.a.m(str13, obj2 != null ? String.valueOf(obj2) : "null");
            }
            return "";
        }
    }
}
