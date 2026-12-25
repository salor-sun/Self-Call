package com.facebook.react.views.textinput;

import Ma.InterfaceC1149a;
import Na.AbstractC1199u;
import Na.O;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.AbstractC2098f;
import com.facebook.react.uimanager.AbstractC2100g;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.C2088a;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.C2129y;
import com.facebook.react.uimanager.InterfaceC2111l0;
import com.facebook.react.uimanager.Z;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1945c;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = ReactTextInputManager.REACT_CLASS)
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000 ¼\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002½\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0012\"\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001d\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001d\u0010!J\u0017\u0010#\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\"H\u0016¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b)\u0010(J\u001b\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0%H\u0016¢\u0006\u0004\b*\u0010(J)\u0010/\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\b/\u00100J)\u0010/\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00101J\u001f\u00103\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u00102\u001a\u00020&H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u00105\u001a\u00020\bH\u0007¢\u0006\u0004\b6\u0010\u0011J\u001f\u00109\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010;\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b<\u0010=J\u001f\u0010?\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010>\u001a\u000207H\u0007¢\u0006\u0004\b?\u0010:J!\u0010A\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bA\u0010=J!\u0010C\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010B\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bC\u0010=J!\u0010E\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010D\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\bE\u0010FJ\u001f\u0010I\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bI\u0010JJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010K\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0010\u0010=J\u001f\u0010M\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010L\u001a\u00020GH\u0007¢\u0006\u0004\bM\u0010JJ!\u0010O\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010N\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bO\u0010=J\u001f\u0010Q\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010P\u001a\u00020GH\u0007¢\u0006\u0004\bQ\u0010JJ\u001f\u0010S\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010R\u001a\u00020GH\u0007¢\u0006\u0004\bS\u0010JJ\u001f\u0010U\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010T\u001a\u00020GH\u0007¢\u0006\u0004\bU\u0010JJ\u001f\u0010W\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010V\u001a\u000207H\u0007¢\u0006\u0004\bW\u0010:J\u001f\u0010Y\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010X\u001a\u00020GH\u0007¢\u0006\u0004\bY\u0010JJ!\u0010[\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010Z\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b[\u0010=J!\u0010]\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\\\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b]\u0010^J!\u0010_\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\\\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b_\u0010^J!\u0010`\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\\\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b`\u0010^J!\u0010a\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\\\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\ba\u0010^J\u001f\u0010c\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010b\u001a\u00020GH\u0007¢\u0006\u0004\bc\u0010JJ\u001f\u0010e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010d\u001a\u00020GH\u0007¢\u0006\u0004\be\u0010JJ\u001f\u0010g\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010f\u001a\u00020GH\u0007¢\u0006\u0004\bg\u0010JJ!\u0010h\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\\\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bh\u0010^J!\u0010j\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010i\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bj\u0010^J!\u0010l\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010k\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bl\u0010=J!\u0010n\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010m\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bn\u0010=J!\u0010p\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010o\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bp\u0010=J\u001f\u0010r\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010q\u001a\u00020\bH\u0007¢\u0006\u0004\br\u0010\u0011J\u001f\u0010t\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010s\u001a\u00020GH\u0007¢\u0006\u0004\bt\u0010JJ\u001f\u0010v\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010u\u001a\u00020\bH\u0007¢\u0006\u0004\bv\u0010\u0011J!\u0010x\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010w\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bx\u0010^J!\u0010z\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010y\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bz\u0010=J!\u0010|\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010{\u001a\u0004\u0018\u00010GH\u0007¢\u0006\u0004\b|\u0010}J\u001f\u0010\u007f\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010~\u001a\u00020GH\u0007¢\u0006\u0004\b\u007f\u0010JJ\"\u0010\u0081\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u0080\u0001\u001a\u00020GH\u0007¢\u0006\u0005\b\u0081\u0001\u0010JJ$\u0010\u0084\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0007¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J$\u0010\u0087\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0087\u0001\u0010=J$\u0010\u0089\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0089\u0001\u0010=J$\u0010\u008b\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0005\b\u008b\u0001\u0010FJ\"\u0010\u008d\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u008c\u0001\u001a\u00020GH\u0007¢\u0006\u0005\b\u008d\u0001\u0010JJ$\u0010\u008f\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u008f\u0001\u0010=J,\u0010\u0092\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u0090\u0001\u001a\u00020\b2\u0007\u0010\u0091\u0001\u001a\u000207H\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J$\u0010\u0095\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0095\u0001\u0010=J\"\u0010\u0096\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u0096\u0001\u001a\u00020GH\u0007¢\u0006\u0005\b\u0096\u0001\u0010JJ\"\u0010\u0098\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u0097\u0001\u001a\u00020GH\u0007¢\u0006\u0005\b\u0098\u0001\u0010JJ$\u0010\u009a\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u009a\u0001\u0010=J,\u0010\u009c\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u0090\u0001\u001a\u00020\b2\u0007\u0010\u009b\u0001\u001a\u000207H\u0007¢\u0006\u0006\b\u009c\u0001\u0010\u0093\u0001J-\u0010\u009d\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010\u0090\u0001\u001a\u00020\b2\b\u0010\\\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J$\u0010 \u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b \u0001\u0010=J\u001a\u0010¡\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0006\b¡\u0001\u0010¢\u0001J$\u0010¥\u0001\u001a\u00020\u000f2\u0007\u0010£\u0001\u001a\u00020\u00182\u0007\u0010¤\u0001\u001a\u00020\u0002H\u0014¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001d\u0010§\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0005\b§\u0001\u0010(J>\u0010¬\u0001\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0007\u0010¨\u0001\u001a\u00020\b2\u0007\u0010©\u0001\u001a\u00020\b2\u0007\u0010ª\u0001\u001a\u00020\b2\u0007\u0010«\u0001\u001a\u00020\bH\u0016¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J0\u0010²\u0001\u001a\u0004\u0018\u00010&2\u0006\u0010\r\u001a\u00020\u00022\b\u0010¯\u0001\u001a\u00030®\u00012\b\u0010±\u0001\u001a\u00030°\u0001H\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J,\u0010\u000b\u001a\u0004\u0018\u00010&2\u0006\u0010\r\u001a\u00020\u00022\b\u0010¯\u0001\u001a\u00030®\u00012\b\u0010µ\u0001\u001a\u00030´\u0001¢\u0006\u0005\b\u000b\u0010¶\u0001R)\u0010 \u001a\u0004\u0018\u00010\u001f8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b \u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001¨\u0006¾\u0001"}, d2 = {"Lcom/facebook/react/views/textinput/ReactTextInputManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/textinput/j;", "Lcom/facebook/react/uimanager/y;", "<init>", "()V", "", "text", "", "mostRecentEventCount", "Lcom/facebook/react/views/text/i;", "getReactTextUpdate", "(Ljava/lang/String;I)Lcom/facebook/react/views/text/i;", "view", "mode", "LMa/D;", "setImportantForAutofill", "(Lcom/facebook/react/views/textinput/j;I)V", "", "hints", "setAutofillHints", "(Lcom/facebook/react/views/textinput/j;[Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/m0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/facebook/react/views/textinput/j;", "Lcom/facebook/react/views/text/d;", "createShadowNodeInstance", "()Lcom/facebook/react/views/text/d;", "Lcom/facebook/react/views/text/o;", "reactTextViewManagerCallback", "(Lcom/facebook/react/views/text/o;)Lcom/facebook/react/views/text/d;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "", "", "getExportedCustomBubblingEventTypeConstants", "()Ljava/util/Map;", "getExportedCustomDirectEventTypeConstants", "getCommandsMap", "reactEditText", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(Lcom/facebook/react/views/textinput/j;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lcom/facebook/react/views/textinput/j;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "extraData", "updateExtraData", "(Lcom/facebook/react/views/textinput/j;Ljava/lang/Object;)V", "lineHeight", "setLineHeight", "", "fontSize", "setFontSize", "(Lcom/facebook/react/views/textinput/j;F)V", "fontFamily", "setFontFamily", "(Lcom/facebook/react/views/textinput/j;Ljava/lang/String;)V", "maxFontSizeMultiplier", "setMaxFontSizeMultiplier", "fontWeight", "setFontWeight", "fontStyle", "setFontStyle", "fontVariant", "setFontVariant", "(Lcom/facebook/react/views/textinput/j;Lcom/facebook/react/bridge/ReadableArray;)V", "", "includepad", "setIncludeFontPadding", "(Lcom/facebook/react/views/textinput/j;Z)V", "value", "onSelectionChange", "setOnSelectionChange", "submitBehavior", "setSubmitBehavior", "onContentSizeChange", "setOnContentSizeChange", "onScroll", "setOnScroll", "onKeyPress", "setOnKeyPress", "letterSpacing", "setLetterSpacing", "allowFontScaling", "setAllowFontScaling", "placeholder", "setPlaceholder", "color", "setPlaceholderTextColor", "(Lcom/facebook/react/views/textinput/j;Ljava/lang/Integer;)V", "setSelectionColor", "setSelectionHandleColor", "setCursorColor", "caretHidden", "setCaretHidden", "contextMenuHidden", "setContextMenuHidden", "selectTextOnFocus", "setSelectTextOnFocus", "setColor", "underlineColor", "setUnderlineColor", "textAlign", "setTextAlign", "textAlignVertical", "setTextAlignVertical", "resource", "setInlineImageLeft", "padding", "setInlineImagePadding", "editable", "setEditable", "numLines", "setNumLines", "maxLength", "setMaxLength", "autoComplete", "setTextContentType", "autoCorrect", "setAutoCorrect", "(Lcom/facebook/react/views/textinput/j;Ljava/lang/Boolean;)V", "multiline", "setMultiline", "password", "setSecureTextEntry", "Lcom/facebook/react/bridge/Dynamic;", "autoCapitalize", "setAutoCapitalize", "(Lcom/facebook/react/views/textinput/j;Lcom/facebook/react/bridge/Dynamic;)V", "keyboardType", "setKeyboardType", "returnKeyType", "setReturnKeyType", "acceptDragAndDropTypes", "setAcceptDragAndDropTypes", "disableFullscreenUI", "setDisableFullscreenUI", "returnKeyLabel", "setReturnKeyLabel", "index", Snapshot.BORDER_RADIUS, "setBorderRadius", "(Lcom/facebook/react/views/textinput/j;IF)V", "borderStyle", "setBorderStyle", "showKeyboardOnFocus", "autoFocus", "setAutoFocus", "textDecorationLineString", "setTextDecorationLine", Snapshot.WIDTH, "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/textinput/j;ILjava/lang/Integer;)V", "overflow", "setOverflow", "onAfterUpdateTransaction", "(Lcom/facebook/react/views/textinput/j;)V", "reactContext", "editText", "addEventEmitters", "(Lcom/facebook/react/uimanager/m0;Lcom/facebook/react/views/textinput/j;)V", "getExportedViewConstants", "left", "top", "right", "bottom", "setPadding", "(Lcom/facebook/react/views/textinput/j;IIII)V", "Lcom/facebook/react/uimanager/Z;", "props", "Lcom/facebook/react/uimanager/l0;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/textinput/j;Lcom/facebook/react/uimanager/Z;Lcom/facebook/react/uimanager/l0;)Ljava/lang/Object;", "Lcom/facebook/react/common/mapbuffer/a;", "state", "(Lcom/facebook/react/views/textinput/j;Lcom/facebook/react/uimanager/Z;Lcom/facebook/react/common/mapbuffer/a;)Ljava/lang/Object;", "Lcom/facebook/react/views/text/o;", "getReactTextViewManagerCallback", "()Lcom/facebook/react/views/text/o;", "setReactTextViewManagerCallback", "(Lcom/facebook/react/views/text/o;)V", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public class ReactTextInputManager extends BaseViewManager<C2141j, C2129y> {
    private static final int AUTOCAPITALIZE_FLAGS = 28672;
    private static final int BLUR_TEXT_INPUT = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String[] DRAWABLE_HANDLE_FIELDS;
    private static final String[] DRAWABLE_HANDLE_RESOURCES;
    private static final InputFilter[] EMPTY_FILTERS;
    private static final int FOCUS_TEXT_INPUT = 1;
    private static final int IME_ACTION_ID = 1648;
    private static final int INPUT_TYPE_KEYBOARD_DECIMAL_PAD = 8194;
    private static final int INPUT_TYPE_KEYBOARD_NUMBERED = 12290;
    private static final int INPUT_TYPE_KEYBOARD_NUMBER_PAD = 2;
    private static final String KEYBOARD_TYPE_DECIMAL_PAD = "decimal-pad";
    private static final String KEYBOARD_TYPE_EMAIL_ADDRESS = "email-address";
    private static final String KEYBOARD_TYPE_NUMBER_PAD = "number-pad";
    private static final String KEYBOARD_TYPE_NUMERIC = "numeric";
    private static final String KEYBOARD_TYPE_PHONE_PAD = "phone-pad";
    private static final String KEYBOARD_TYPE_URI = "url";
    private static final String KEYBOARD_TYPE_VISIBLE_PASSWORD = "visible-password";
    public static final String REACT_CLASS = "AndroidTextInput";
    private static final Map<String, String> REACT_PROPS_AUTOFILL_HINTS_MAP;
    private static final int SET_MOST_RECENT_EVENT_COUNT = 3;
    private static final int SET_TEXT_AND_SELECTION = 4;
    private static final String TAG;
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_MOST_RECENT_EVENT_COUNT = 3;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private static final int UNSET = -1;
    private com.facebook.react.views.text.o reactTextViewManagerCallback;

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.ReactTextInputManager$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(C2141j c2141j) {
            if ((c2141j.getStagedInputType() & ReactTextInputManager.INPUT_TYPE_KEYBOARD_NUMBERED) == 0 || (c2141j.getStagedInputType() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                return;
            }
            h(c2141j, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, 16);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final EventDispatcher f(ReactContext reactContext, C2141j c2141j) {
            return C2121q0.c(reactContext, c2141j.getId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean g() {
            String str = Build.MANUFACTURER;
            p026bb.n.f(str, "MANUFACTURER");
            String lowerCase = str.toLowerCase(Locale.ROOT);
            p026bb.n.f(lowerCase, "toLowerCase(...)");
            return Build.VERSION.SDK_INT == 29 && p308vc.q.T(lowerCase, "xiaomi", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h(C2141j c2141j, int i10, int i11) {
            c2141j.setStagedInputType(((~i10) & c2141j.getStagedInputType()) | i11);
        }

        private Companion() {
        }
    }

    static {
        String simpleName = ReactTextInputManager.class.getSimpleName();
        p026bb.n.f(simpleName, "getSimpleName(...)");
        TAG = simpleName;
        REACT_PROPS_AUTOFILL_HINTS_MAP = O.l(Ma.v.a("birthdate-day", "birthDateDay"), Ma.v.a("birthdate-full", "birthDateFull"), Ma.v.a("birthdate-month", "birthDateMonth"), Ma.v.a("birthdate-year", "birthDateYear"), Ma.v.a("cc-csc", "creditCardSecurityCode"), Ma.v.a("cc-exp", "creditCardExpirationDate"), Ma.v.a("cc-exp-day", "creditCardExpirationDay"), Ma.v.a("cc-exp-month", "creditCardExpirationMonth"), Ma.v.a("cc-exp-year", "creditCardExpirationYear"), Ma.v.a("cc-number", "creditCardNumber"), Ma.v.a("email", "emailAddress"), Ma.v.a("gender", "gender"), Ma.v.a("name", "personName"), Ma.v.a("name-family", "personFamilyName"), Ma.v.a("name-given", "personGivenName"), Ma.v.a("name-middle", "personMiddleName"), Ma.v.a("name-middle-initial", "personMiddleInitial"), Ma.v.a("name-prefix", "personNamePrefix"), Ma.v.a("name-suffix", "personNameSuffix"), Ma.v.a("password", "password"), Ma.v.a("password-new", "newPassword"), Ma.v.a("postal-address", "postalAddress"), Ma.v.a("postal-address-country", "addressCountry"), Ma.v.a("postal-address-extended", "extendedAddress"), Ma.v.a("postal-address-extended-postal-code", "extendedPostalCode"), Ma.v.a("postal-address-locality", "addressLocality"), Ma.v.a("postal-address-region", "addressRegion"), Ma.v.a("postal-code", "postalCode"), Ma.v.a("street-address", "streetAddress"), Ma.v.a("sms-otp", "smsOTPCode"), Ma.v.a("tel", "phoneNumber"), Ma.v.a("tel-country-code", "phoneCountryCode"), Ma.v.a("tel-national", "phoneNational"), Ma.v.a("tel-device", "phoneNumberDevice"), Ma.v.a("username", "username"), Ma.v.a("username-new", "newUsername"));
        EMPTY_FILTERS = new InputFilter[0];
        DRAWABLE_HANDLE_RESOURCES = new String[]{"mTextSelectHandleLeftRes", "mTextSelectHandleRightRes", "mTextSelectHandleRes"};
        DRAWABLE_HANDLE_FIELDS = new String[]{"mSelectHandleLeft", "mSelectHandleRight", "mSelectHandleCenter"};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$2(C2113m0 c2113m0, C2141j c2141j, View view, boolean z10) {
        int iC = c2113m0.c();
        EventDispatcher eventDispatcherF = INSTANCE.f(c2113m0, c2141j);
        if (z10) {
            if (eventDispatcherF != null) {
                eventDispatcherF.d(new p218p6.o(iC, c2141j.getId()));
            }
        } else {
            if (eventDispatcherF != null) {
                eventDispatcherF.d(new p218p6.c(iC, c2141j.getId()));
            }
            if (eventDispatcherF != null) {
                eventDispatcherF.d(new n(iC, c2141j.getId(), String.valueOf(c2141j.getText())));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addEventEmitters$lambda$3(C2141j c2141j, C2113m0 c2113m0, TextView textView, int i10, KeyEvent keyEvent) {
        EventDispatcher eventDispatcherF;
        if ((i10 & 255) == 0 && i10 != 0) {
            return true;
        }
        boolean zC = c2141j.C();
        boolean zS = c2141j.S();
        boolean zR = c2141j.R();
        if (zS && (eventDispatcherF = INSTANCE.f(c2113m0, c2141j)) != null) {
            eventDispatcherF.d(new G(c2113m0.c(), c2141j.getId(), String.valueOf(c2141j.getText())));
        }
        if (zR) {
            c2141j.x();
        }
        return zR || zS || !zC || i10 == 5 || i10 == 7;
    }

    private final com.facebook.react.views.text.i getReactTextUpdate(String text, int mostRecentEventCount) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) text);
        return new com.facebook.react.views.text.i(spannableStringBuilder, mostRecentEventCount, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0);
    }

    private final void setAutofillHints(C2141j view, String... hints) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        view.setAutofillHints((String[]) Arrays.copyOf(hints, hints.length));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return O.l(Ma.v.a("focusTextInput", 1), Ma.v.a("blurTextInput", 2));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants == null) {
            exportedCustomBubblingEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomBubblingEventTypeConstants.putAll(O.l(Ma.v.a("topSubmitEditing", O.f(Ma.v.a("phasedRegistrationNames", O.l(Ma.v.a("bubbled", "onSubmitEditing"), Ma.v.a("captured", "onSubmitEditingCapture"))))), Ma.v.a("topEndEditing", O.f(Ma.v.a("phasedRegistrationNames", O.l(Ma.v.a("bubbled", "onEndEditing"), Ma.v.a("captured", "onEndEditingCapture"))))), Ma.v.a("topKeyPress", O.f(Ma.v.a("phasedRegistrationNames", O.l(Ma.v.a("bubbled", "onKeyPress"), Ma.v.a("captured", "onKeyPressCapture")))))));
        return exportedCustomBubblingEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(O.f(Ma.v.a(com.facebook.react.views.scroll.q.f30613q.a(com.facebook.react.views.scroll.q.SCROLL), O.f(Ma.v.a("registrationName", "onScroll")))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return O.f(Ma.v.a("AutoCapitalizationType", O.l(Ma.v.a("none", 0), Ma.v.a("characters", 4096), Ma.v.a("words", 8192), Ma.v.a("sentences", 16384))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    protected final com.facebook.react.views.text.o getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends C2129y> getShadowNodeClass() {
        return F.class;
    }

    @p162l6.a(name = "acceptDragAndDropTypes")
    public final void setAcceptDragAndDropTypes(C2141j view, ReadableArray acceptDragAndDropTypes) {
        p026bb.n.g(view, "view");
        if (acceptDragAndDropTypes == null) {
            view.setDragAndDropFilter(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = acceptDragAndDropTypes.size();
        for (int i10 = 0; i10 < size; i10++) {
            String string = acceptDragAndDropTypes.getString(i10);
            if (string != null) {
                arrayList.add(string);
            }
        }
        view.setDragAndDropFilter(arrayList);
    }

    @p162l6.a(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "allowFontScaling")
    public final void setAllowFontScaling(C2141j view, boolean allowFontScaling) {
        p026bb.n.g(view, "view");
        view.setAllowFontScaling(allowFontScaling);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    @p162l6.a(name = "autoCapitalize")
    public final void setAutoCapitalize(C2141j view, Dynamic autoCapitalize) {
        int iAsInt;
        String strAsString;
        p026bb.n.g(view, "view");
        p026bb.n.g(autoCapitalize, "autoCapitalize");
        if (autoCapitalize.getType() == ReadableType.Number) {
            iAsInt = autoCapitalize.asInt();
        } else if (autoCapitalize.getType() == ReadableType.String && (strAsString = autoCapitalize.asString()) != null) {
            switch (strAsString.hashCode()) {
                case 3387192:
                    if (!strAsString.equals("none")) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 0;
                    }
                    break;
                case 113318569:
                    if (!strAsString.equals("words")) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 8192;
                    }
                    break;
                case 490141296:
                    strAsString.equals("sentences");
                    iAsInt = 16384;
                    break;
                case 1245424234:
                    if (!strAsString.equals("characters")) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 4096;
                    }
                    break;
                default:
                    iAsInt = 16384;
                    break;
            }
        } else {
            iAsInt = 16384;
        }
        INSTANCE.h(view, AUTOCAPITALIZE_FLAGS, iAsInt);
    }

    @p162l6.a(name = "autoCorrect")
    public final void setAutoCorrect(C2141j view, Boolean autoCorrect) {
        int i10;
        p026bb.n.g(view, "view");
        Companion companion = INSTANCE;
        if (p026bb.n.c(autoCorrect, Boolean.TRUE)) {
            i10 = 32768;
        } else {
            i10 = p026bb.n.c(autoCorrect, Boolean.FALSE) ? 524288 : 0;
        }
        companion.h(view, 557056, i10);
    }

    @p162l6.a(defaultBoolean = false, name = "autoFocus")
    public final void setAutoFocus(C2141j view, boolean autoFocus) {
        p026bb.n.g(view, "view");
        view.setAutoFocus(autoFocus);
    }

    @p162l6.b(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(C2141j view, int index, Integer color) {
        p026bb.n.g(view, "view");
        C2088a.q(view, p260s6.o.ALL, color);
    }

    @p162l6.b(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius(C2141j view, int index, float borderRadius) {
        p026bb.n.g(view, "view");
        C2088a.r(view, (p260s6.d) p260s6.d.f().get(index), Float.isNaN(borderRadius) ? null : new com.facebook.react.uimanager.A(borderRadius, com.facebook.react.uimanager.B.POINT));
    }

    @p162l6.a(name = "borderStyle")
    public final void setBorderStyle(C2141j view, String borderStyle) {
        p026bb.n.g(view, "view");
        C2088a.s(view, borderStyle != null ? p260s6.f.f42884q.a(borderStyle) : null);
    }

    @p162l6.b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(C2141j view, int index, float width) {
        p026bb.n.g(view, "view");
        C2088a.t(view, (p260s6.o) p260s6.o.f().get(index), Float.valueOf(width));
    }

    @p162l6.a(defaultBoolean = false, name = "caretHidden")
    public final void setCaretHidden(C2141j view, boolean caretHidden) {
        p026bb.n.g(view, "view");
        if (view.getStagedInputType() == 32 && INSTANCE.g()) {
            return;
        }
        view.setCursorVisible(!caretHidden);
    }

    @p162l6.a(customType = "Color", name = "color")
    public final void setColor(C2141j view, Integer color) {
        p026bb.n.g(view, "view");
        if (color != null) {
            view.setTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        p026bb.n.f(context, "getContext(...)");
        ColorStateList colorStateListB = com.facebook.react.views.text.a.b(context);
        if (colorStateListB != null) {
            view.setTextColor(colorStateListB);
            return;
        }
        Context context2 = view.getContext();
        ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Could not get default text color from View Context: " + (context2 != null ? context2.getClass().getCanonicalName() : "null")));
    }

    @p162l6.a(defaultBoolean = false, name = "contextMenuHidden")
    public final void setContextMenuHidden(C2141j view, boolean contextMenuHidden) {
        p026bb.n.g(view, "view");
        view.setContextMenuHidden(contextMenuHidden);
    }

    @p162l6.a(customType = "Color", name = "cursorColor")
    public final void setCursorColor(C2141j view, Integer color) {
        p026bb.n.g(view, "view");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            Drawable textCursorDrawable = view.getTextCursorDrawable();
            if (textCursorDrawable != null) {
                if (color != null) {
                    AbstractC2100g.a();
                    textCursorDrawable.setColorFilter(AbstractC2098f.a(color.intValue(), BlendMode.SRC_IN));
                } else {
                    textCursorDrawable.clearColorFilter();
                }
                view.setTextCursorDrawable(textCursorDrawable);
                return;
            }
            return;
        }
        if (i10 == 28) {
            return;
        }
        try {
            Field declaredField = view.getClass().getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i11 = declaredField.getInt(view);
            if (i11 == 0) {
                return;
            }
            Drawable drawableD = V0.b.d(view.getContext(), i11);
            Drawable drawableMutate = drawableD != null ? drawableD.mutate() : null;
            if (drawableMutate == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (color != null) {
                drawableMutate.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                drawableMutate.clearColorFilter();
            }
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(view);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(obj, new Drawable[]{drawableMutate, drawableMutate});
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
    }

    @p162l6.a(defaultBoolean = false, name = "disableFullscreenUI")
    public final void setDisableFullscreenUI(C2141j view, boolean disableFullscreenUI) {
        p026bb.n.g(view, "view");
        view.setDisableFullscreenUI(disableFullscreenUI);
    }

    @p162l6.a(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "editable")
    public final void setEditable(C2141j view, boolean editable) {
        p026bb.n.g(view, "view");
        view.setEnabled(editable);
    }

    @p162l6.a(name = "fontFamily")
    public final void setFontFamily(C2141j view, String fontFamily) {
        p026bb.n.g(view, "view");
        view.setFontFamily(fontFamily);
    }

    @p162l6.a(defaultFloat = 14.0f, name = "fontSize")
    public final void setFontSize(C2141j view, float fontSize) {
        p026bb.n.g(view, "view");
        view.setFontSize(fontSize);
    }

    @p162l6.a(name = "fontStyle")
    public final void setFontStyle(C2141j view, String fontStyle) {
        p026bb.n.g(view, "view");
        view.setFontStyle(fontStyle);
    }

    @p162l6.a(name = "fontVariant")
    public final void setFontVariant(C2141j view, ReadableArray fontVariant) {
        p026bb.n.g(view, "view");
        view.setFontFeatureSettings(com.facebook.react.views.text.p.c(fontVariant));
    }

    @p162l6.a(name = "fontWeight")
    public final void setFontWeight(C2141j view, String fontWeight) {
        p026bb.n.g(view, "view");
        view.setFontWeight(fontWeight);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    @p162l6.a(name = "importantForAutofill")
    public final void setImportantForAutofill(C2141j view, String value) {
        int i10;
        p026bb.n.g(view, "view");
        if (value == null) {
            i10 = 0;
        } else {
            int iHashCode = value.hashCode();
            if (iHashCode != 3521) {
                if (iHashCode != 119527) {
                    if (iHashCode != 1723649149) {
                        if (iHashCode == 1828836387 && value.equals("yesExcludeDescendants")) {
                            i10 = 4;
                        } else {
                            i10 = 0;
                        }
                    } else if (value.equals("noExcludeDescendants")) {
                        i10 = 8;
                    } else {
                        i10 = 0;
                    }
                } else if (value.equals("yes")) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
            } else if (value.equals("no")) {
                i10 = 2;
            } else {
                i10 = 0;
            }
        }
        setImportantForAutofill(view, i10);
    }

    @p162l6.a(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "includeFontPadding")
    public final void setIncludeFontPadding(C2141j view, boolean includepad) {
        p026bb.n.g(view, "view");
        view.setIncludeFontPadding(includepad);
    }

    @p162l6.a(name = "inlineImageLeft")
    public final void setInlineImageLeft(C2141j view, String resource) {
        p026bb.n.g(view, "view");
        Context context = view.getContext();
        p026bb.n.f(context, "getContext(...)");
        view.setCompoundDrawablesWithIntrinsicBounds(p344y6.c.d(context, resource), 0, 0, 0);
    }

    @p162l6.a(name = "inlineImagePadding")
    public final void setInlineImagePadding(C2141j view, int padding) {
        p026bb.n.g(view, "view");
        view.setCompoundDrawablePadding(padding);
    }

    @p162l6.a(name = "keyboardType")
    public final void setKeyboardType(C2141j view, String keyboardType) {
        p026bb.n.g(view, "view");
        int i10 = 1;
        if (p308vc.q.y(KEYBOARD_TYPE_NUMERIC, keyboardType, true)) {
            i10 = INPUT_TYPE_KEYBOARD_NUMBERED;
        } else if (p308vc.q.y(KEYBOARD_TYPE_NUMBER_PAD, keyboardType, true)) {
            i10 = 2;
        } else if (p308vc.q.y(KEYBOARD_TYPE_DECIMAL_PAD, keyboardType, true)) {
            i10 = INPUT_TYPE_KEYBOARD_DECIMAL_PAD;
        } else if (p308vc.q.y(KEYBOARD_TYPE_EMAIL_ADDRESS, keyboardType, true)) {
            if (INSTANCE.g()) {
                view.setCursorVisible(false);
            }
            i10 = 33;
        } else if (p308vc.q.y(KEYBOARD_TYPE_PHONE_PAD, keyboardType, true)) {
            i10 = SET_MOST_RECENT_EVENT_COUNT;
        } else if (p308vc.q.y(KEYBOARD_TYPE_VISIBLE_PASSWORD, keyboardType, true)) {
            i10 = 144;
        } else if (p308vc.q.y(KEYBOARD_TYPE_URI, keyboardType, true)) {
            i10 = 16;
        }
        Companion companion = INSTANCE;
        companion.h(view, 15, i10);
        companion.e(view);
    }

    @p162l6.a(defaultFloat = 0.0f, name = "letterSpacing")
    public final void setLetterSpacing(C2141j view, float letterSpacing) {
        p026bb.n.g(view, "view");
        view.setLetterSpacingPt(letterSpacing);
    }

    @p162l6.a(defaultFloat = 0.0f, name = "lineHeight")
    public final void setLineHeight(C2141j view, int lineHeight) {
        p026bb.n.g(view, "view");
        view.setLineHeight(lineHeight);
    }

    @p162l6.a(defaultFloat = Float.NaN, name = "maxFontSizeMultiplier")
    public final void setMaxFontSizeMultiplier(C2141j view, float maxFontSizeMultiplier) {
        p026bb.n.g(view, "view");
        view.setMaxFontSizeMultiplier(maxFontSizeMultiplier);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046 A[PHI: r1
      0x0046: PHI (r1v10 android.text.InputFilter[]) = (r1v8 android.text.InputFilter[]), (r1v0 android.text.InputFilter[]), (r1v0 android.text.InputFilter[]) binds: [B:31:0x006f, B:8:0x0017, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @p162l6.a(name = "maxLength")
    public final void setMaxLength(C2141j view, Integer maxLength) {
        p026bb.n.g(view, "view");
        InputFilter[] filters = view.getFilters();
        InputFilter[] inputFilterArr = EMPTY_FILTERS;
        if (maxLength == null) {
            p026bb.n.d(filters);
            if (filters.length == 0) {
                filters = inputFilterArr;
            } else {
                LinkedList linkedList = new LinkedList();
                Iterator itA = AbstractC1945c.a(filters);
                while (itA.hasNext()) {
                    InputFilter inputFilter = (InputFilter) itA.next();
                    if (!(inputFilter instanceof InputFilter.LengthFilter)) {
                        linkedList.add(inputFilter);
                    }
                }
                if (linkedList.isEmpty()) {
                    filters = inputFilterArr;
                } else {
                    filters = (InputFilter[]) linkedList.toArray(new InputFilter[0]);
                }
            }
        } else {
            p026bb.n.d(filters);
            if (filters.length == 0) {
                filters = new InputFilter[]{new InputFilter.LengthFilter(maxLength.intValue())};
            } else {
                int length = filters.length;
                boolean z10 = false;
                for (int i10 = 0; i10 < length; i10++) {
                    if (filters[i10] instanceof InputFilter.LengthFilter) {
                        filters[i10] = new InputFilter.LengthFilter(maxLength.intValue());
                        z10 = true;
                    }
                }
                if (!z10) {
                    inputFilterArr = new InputFilter[filters.length + 1];
                    System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
                    filters[filters.length] = new InputFilter.LengthFilter(maxLength.intValue());
                    filters = inputFilterArr;
                }
            }
        }
        view.setFilters(filters);
    }

    @p162l6.a(defaultBoolean = false, name = "multiline")
    public final void setMultiline(C2141j view, boolean multiline) {
        p026bb.n.g(view, "view");
        INSTANCE.h(view, multiline ? 0 : 131072, multiline ? 131072 : 0);
    }

    @p162l6.a(defaultInt = 1, name = "numberOfLines")
    public final void setNumLines(C2141j view, int numLines) {
        p026bb.n.g(view, "view");
        view.setLines(numLines);
    }

    @p162l6.a(defaultBoolean = false, name = "onContentSizeChange")
    public final void setOnContentSizeChange(C2141j view, boolean onContentSizeChange) {
        p026bb.n.g(view, "view");
        if (onContentSizeChange) {
            view.setContentSizeWatcher(new m(view));
        } else {
            view.setContentSizeWatcher(null);
        }
    }

    @p162l6.a(defaultBoolean = false, name = "onKeyPress")
    public final void setOnKeyPress(C2141j view, boolean onKeyPress) {
        p026bb.n.g(view, "view");
        view.setOnKeyPress(onKeyPress);
    }

    @p162l6.a(defaultBoolean = false, name = "onScroll")
    public final void setOnScroll(C2141j view, boolean onScroll) {
        p026bb.n.g(view, "view");
        if (onScroll) {
            view.setScrollWatcher(new I(view));
        } else {
            view.setScrollWatcher(null);
        }
    }

    @p162l6.a(defaultBoolean = false, name = "onSelectionChange")
    public final void setOnSelectionChange(C2141j view, boolean onSelectionChange) {
        p026bb.n.g(view, "view");
        if (onSelectionChange) {
            view.setSelectionWatcher$ReactAndroid_release(new J(view));
        } else {
            view.setSelectionWatcher$ReactAndroid_release(null);
        }
    }

    @p162l6.a(name = "overflow")
    public final void setOverflow(C2141j view, String overflow) {
        p026bb.n.g(view, "view");
        view.setOverflow(overflow);
    }

    @p162l6.a(name = "placeholder")
    public final void setPlaceholder(C2141j view, String placeholder) {
        p026bb.n.g(view, "view");
        view.setPlaceholder(placeholder);
    }

    @p162l6.a(customType = "Color", name = "placeholderTextColor")
    public final void setPlaceholderTextColor(C2141j view, Integer color) {
        p026bb.n.g(view, "view");
        if (color != null) {
            view.setHintTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        p026bb.n.f(context, "getContext(...)");
        view.setHintTextColor(com.facebook.react.views.text.a.d(context));
    }

    protected final void setReactTextViewManagerCallback(com.facebook.react.views.text.o oVar) {
        this.reactTextViewManagerCallback = oVar;
    }

    @p162l6.a(name = "returnKeyLabel")
    public final void setReturnKeyLabel(C2141j view, String returnKeyLabel) {
        p026bb.n.g(view, "view");
        view.setImeActionLabel(returnKeyLabel, IME_ACTION_ID);
    }

    @p162l6.a(name = "returnKeyType")
    public final void setReturnKeyType(C2141j view, String returnKeyType) {
        p026bb.n.g(view, "view");
        view.setReturnKeyType(returnKeyType);
    }

    @p162l6.a(defaultBoolean = false, name = "secureTextEntry")
    public final void setSecureTextEntry(C2141j view, boolean password) {
        p026bb.n.g(view, "view");
        Companion companion = INSTANCE;
        companion.h(view, 144, password ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT : 0);
        companion.e(view);
    }

    @p162l6.a(defaultBoolean = false, name = "selectTextOnFocus")
    public final void setSelectTextOnFocus(C2141j view, boolean selectTextOnFocus) {
        p026bb.n.g(view, "view");
        view.setSelectTextOnFocus(selectTextOnFocus);
    }

    @p162l6.a(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(C2141j view, Integer color) {
        p026bb.n.g(view, "view");
        if (color != null) {
            view.setHighlightColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        p026bb.n.f(context, "getContext(...)");
        view.setHighlightColor(com.facebook.react.views.text.a.c(context));
    }

    @p162l6.a(customType = "Color", name = "selectionHandleColor")
    public final void setSelectionHandleColor(C2141j view, Integer color) {
        p026bb.n.g(view, "view");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            Drawable textSelectHandle = view.getTextSelectHandle();
            Drawable drawableMutate = textSelectHandle != null ? textSelectHandle.mutate() : null;
            if (drawableMutate == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Drawable textSelectHandleLeft = view.getTextSelectHandleLeft();
            Drawable drawableMutate2 = textSelectHandleLeft != null ? textSelectHandleLeft.mutate() : null;
            if (drawableMutate2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Drawable textSelectHandleRight = view.getTextSelectHandleRight();
            Drawable drawableMutate3 = textSelectHandleRight != null ? textSelectHandleRight.mutate() : null;
            if (drawableMutate3 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (color != null) {
                AbstractC2100g.a();
                BlendModeColorFilter blendModeColorFilterA = AbstractC2098f.a(color.intValue(), BlendMode.SRC_IN);
                drawableMutate.setColorFilter(blendModeColorFilterA);
                drawableMutate2.setColorFilter(blendModeColorFilterA);
                drawableMutate3.setColorFilter(blendModeColorFilterA);
            } else {
                drawableMutate.clearColorFilter();
                drawableMutate2.clearColorFilter();
                drawableMutate3.clearColorFilter();
            }
            view.setTextSelectHandle(drawableMutate);
            view.setTextSelectHandleLeft(drawableMutate2);
            view.setTextSelectHandleRight(drawableMutate3);
            return;
        }
        if (i10 == 28) {
            return;
        }
        int length = DRAWABLE_HANDLE_RESOURCES.length;
        for (int i11 = 0; i11 < length; i11++) {
            try {
                Field declaredField = view.getClass().getDeclaredField(DRAWABLE_HANDLE_RESOURCES[i11]);
                declaredField.setAccessible(true);
                int i12 = declaredField.getInt(view);
                if (i12 == 0) {
                    return;
                }
                Drawable drawableD = V0.b.d(view.getContext(), i12);
                Drawable drawableMutate4 = drawableD != null ? drawableD.mutate() : null;
                if (drawableMutate4 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (color != null) {
                    drawableMutate4.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
                } else {
                    drawableMutate4.clearColorFilter();
                }
                Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                declaredField2.setAccessible(true);
                Object obj = declaredField2.get(view);
                if (obj == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Field declaredField3 = obj.getClass().getDeclaredField(DRAWABLE_HANDLE_FIELDS[i11]);
                declaredField3.setAccessible(true);
                declaredField3.set(obj, drawableMutate4);
            } catch (IllegalAccessException | NoSuchFieldException unused) {
            }
        }
    }

    @p162l6.a(name = "submitBehavior")
    public final void setSubmitBehavior(C2141j view, String submitBehavior) {
        p026bb.n.g(view, "view");
        view.setSubmitBehavior(submitBehavior);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
    
        if (r7.equals("auto") == false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @p162l6.a(name = "textAlign")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextAlign(com.facebook.react.views.textinput.C2141j r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            p026bb.n.g(r6, r0)
            java.lang.String r0 = "justify"
            boolean r0 = p026bb.n.c(r0, r7)
            r1 = 3
            r2 = 1
            r3 = 26
            if (r0 == 0) goto L1c
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r3) goto L18
            com.facebook.react.views.textinput.y.a(r6, r2)
        L18:
            r6.setGravityHorizontal$ReactAndroid_release(r1)
            return
        L1c:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 0
            if (r0 < r3) goto L24
            com.facebook.react.views.textinput.y.a(r6, r4)
        L24:
            if (r7 == 0) goto L78
            int r0 = r7.hashCode()
            switch(r0) {
                case -1364013995: goto L52;
                case 3005871: goto L49;
                case 3317767: goto L3c;
                case 108511772: goto L2e;
                default: goto L2d;
            }
        L2d:
            goto L5a
        L2e:
            java.lang.String r0 = "right"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L37
            goto L5a
        L37:
            r7 = 5
            r6.setGravityHorizontal$ReactAndroid_release(r7)
            return
        L3c:
            java.lang.String r0 = "left"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L45
            goto L5a
        L45:
            r6.setGravityHorizontal$ReactAndroid_release(r1)
            return
        L49:
            java.lang.String r0 = "auto"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L78
            goto L5a
        L52:
            java.lang.String r0 = "center"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L74
        L5a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid textAlign: "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "ReactNative"
            p146k4.a.I(r0, r7)
            r6.setGravityHorizontal$ReactAndroid_release(r4)
            return
        L74:
            r6.setGravityHorizontal$ReactAndroid_release(r2)
            return
        L78:
            r6.setGravityHorizontal$ReactAndroid_release(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlign(com.facebook.react.views.textinput.j, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r5.equals("auto") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @p162l6.a(name = "textAlignVertical")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextAlignVertical(com.facebook.react.views.textinput.C2141j r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "view"
            p026bb.n.g(r4, r0)
            r0 = 0
            if (r5 == 0) goto L5f
            int r1 = r5.hashCode()
            switch(r1) {
                case -1383228885: goto L37;
                case -1364013995: goto L28;
                case 115029: goto L19;
                case 3005871: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L3f
        L10:
            java.lang.String r1 = "auto"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L5f
            goto L3f
        L19:
            java.lang.String r1 = "top"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L22
            goto L3f
        L22:
            r5 = 48
            r4.setGravityVertical$ReactAndroid_release(r5)
            return
        L28:
            java.lang.String r1 = "center"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L31
            goto L3f
        L31:
            r5 = 16
            r4.setGravityVertical$ReactAndroid_release(r5)
            return
        L37:
            java.lang.String r1 = "bottom"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L59
        L3f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Invalid textAlignVertical: "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r1 = "ReactNative"
            p146k4.a.I(r1, r5)
            r4.setGravityVertical$ReactAndroid_release(r0)
            return
        L59:
            r5 = 80
            r4.setGravityVertical$ReactAndroid_release(r5)
            return
        L5f:
            r4.setGravityVertical$ReactAndroid_release(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlignVertical(com.facebook.react.views.textinput.j, java.lang.String):void");
    }

    @p162l6.a(name = "autoComplete")
    public final void setTextContentType(C2141j view, String autoComplete) {
        p026bb.n.g(view, "view");
        if (autoComplete == null) {
            setImportantForAutofill(view, 2);
            return;
        }
        if (p026bb.n.c("off", autoComplete)) {
            setImportantForAutofill(view, 2);
            return;
        }
        Map<String, String> map = REACT_PROPS_AUTOFILL_HINTS_MAP;
        if (!map.containsKey(autoComplete)) {
            p146k4.a.I("ReactNative", "Invalid autoComplete: " + autoComplete);
            setImportantForAutofill(view, 2);
            return;
        }
        String[] strArr = new String[1];
        String str = map.get(autoComplete);
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        strArr[0] = str;
        setAutofillHints(view, strArr);
    }

    @p162l6.a(name = "textDecorationLine")
    public final void setTextDecorationLine(C2141j view, String textDecorationLineString) {
        List listL;
        p026bb.n.g(view, "view");
        view.setPaintFlags(view.getPaintFlags() & (-25));
        if (textDecorationLineString == null) {
            return;
        }
        List listF = new p308vc.o(" ").f(textDecorationLineString, 0);
        if (listF.isEmpty()) {
            listL = AbstractC1199u.l();
            break;
        }
        ListIterator listIterator = listF.listIterator(listF.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listL = AbstractC1199u.O0(listF, listIterator.nextIndex() + 1);
                    break;
                }
            } else {
                listL = AbstractC1199u.l();
                break;
            }
        }
        for (String str : (String[]) listL.toArray(new String[0])) {
            if (p026bb.n.c(str, "underline")) {
                view.setPaintFlags(view.getPaintFlags() | 8);
            } else if (p026bb.n.c(str, "line-through")) {
                view.setPaintFlags(view.getPaintFlags() | 16);
            }
        }
    }

    @p162l6.a(customType = "Color", name = "underlineColorAndroid")
    public final void setUnderlineColor(C2141j view, Integer underlineColor) {
        p026bb.n.g(view, "view");
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        if (background.getConstantState() != null) {
            try {
                Drawable drawableMutate = background.mutate();
                if (drawableMutate == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                background = drawableMutate;
            } catch (NullPointerException e10) {
                p146k4.a.n(TAG, "NullPointerException when setting underlineColorAndroid for TextInput", e10);
            }
        }
        if (underlineColor == null) {
            background.clearColorFilter();
        } else {
            background.setColorFilter(underlineColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    @p162l6.a(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "showSoftInputOnFocus")
    public final void showKeyboardOnFocus(C2141j view, boolean showKeyboardOnFocus) {
        p026bb.n.g(view, "view");
        view.setShowSoftInputOnFocus(showKeyboardOnFocus);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final C2113m0 reactContext, final C2141j editText) {
        p026bb.n.g(reactContext, "reactContext");
        p026bb.n.g(editText, "editText");
        editText.setEventDispatcher(INSTANCE.f(reactContext, editText));
        editText.addTextChangedListener(new H(reactContext, editText));
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.facebook.react.views.textinput.C
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                ReactTextInputManager.addEventEmitters$lambda$2(reactContext, editText, view, z10);
            }
        });
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.facebook.react.views.textinput.D
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return ReactTextInputManager.addEventEmitters$lambda$3(editText, reactContext, textView, i10, keyEvent);
            }
        });
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public com.facebook.react.views.text.d createShadowNodeInstance() {
        return new F(null, 1, null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C2141j createViewInstance(C2113m0 context) {
        p026bb.n.g(context, "context");
        C2141j c2141j = new C2141j(context);
        c2141j.setInputType(c2141j.getInputType() & (-131073));
        c2141j.setReturnKeyType("done");
        c2141j.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return c2141j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C2141j view) {
        p026bb.n.g(view, "view");
        super.onAfterUpdateTransaction(view);
        view.L();
        view.z();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(C2141j view, int left, int top, int right, int bottom) {
        p026bb.n.g(view, "view");
        view.setPadding(left, top, right, bottom);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(C2141j view, Object extraData) {
        p026bb.n.g(view, "view");
        p026bb.n.g(extraData, "extraData");
        if (extraData instanceof com.facebook.react.views.text.i) {
            com.facebook.react.views.text.i iVar = (com.facebook.react.views.text.i) extraData;
            int iE = (int) iVar.e();
            int iG = (int) iVar.g();
            int iF = (int) iVar.f();
            int iD = (int) iVar.d();
            int length = UNSET;
            if (iE != UNSET || iG != UNSET || iF != UNSET || iD != UNSET) {
                if (iE == UNSET) {
                    iE = view.getPaddingLeft();
                }
                if (iG == UNSET) {
                    iG = view.getPaddingTop();
                }
                if (iF == UNSET) {
                    iF = view.getPaddingRight();
                }
                if (iD == UNSET) {
                    iD = view.getPaddingBottom();
                }
                view.setPadding(iE, iG, iF, iD);
            }
            if (iVar.a()) {
                A6.p.f180q.a(iVar.h(), view);
            }
            if (view.getSelectionStart() == view.getSelectionEnd()) {
                Editable text = view.getText();
                length = iVar.h().length() - ((text != null ? text.length() : 0) - view.getSelectionStart());
            }
            view.K(iVar);
            view.H(iVar.b(), length, length);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(C2141j view, Z props, InterfaceC2111l0 stateWrapper) {
        p026bb.n.g(view, "view");
        p026bb.n.g(props, "props");
        p026bb.n.g(stateWrapper, "stateWrapper");
        if (C2141j.f30858i0.b()) {
            p146k4.a.m(TAG, "updateState: [" + view.getId() + "]");
        }
        if (view.getStateWrapper() == null) {
            view.setPadding(0, 0, 0, 0);
        }
        view.setStateWrapper(stateWrapper);
        ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
        if (stateDataMapBuffer != null) {
            return getReactTextUpdate(view, props, stateDataMapBuffer);
        }
        return null;
    }

    private final void setImportantForAutofill(C2141j view, int mode) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        view.setImportantForAutofill(mode);
    }

    public final com.facebook.react.views.text.d createShadowNodeInstance(com.facebook.react.views.text.o reactTextViewManagerCallback) {
        return new F(reactTextViewManagerCallback);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @InterfaceC1149a
    public void receiveCommand(C2141j reactEditText, int commandId, ReadableArray args) {
        p026bb.n.g(reactEditText, "reactEditText");
        if (commandId == 1) {
            receiveCommand(reactEditText, "focus", args);
        } else if (commandId == 2) {
            receiveCommand(reactEditText, "blur", args);
        } else {
            if (commandId != 4) {
                return;
            }
            receiveCommand(reactEditText, "setTextAndSelection", args);
        }
    }

    public final Object getReactTextUpdate(C2141j view, Z props, com.facebook.react.common.mapbuffer.a state) {
        p026bb.n.g(view, "view");
        p026bb.n.g(props, "props");
        p026bb.n.g(state, "state");
        if (state.getCount() == 0) {
            return null;
        }
        com.facebook.react.common.mapbuffer.a aVarU = state.u(0);
        com.facebook.react.common.mapbuffer.a aVarU2 = state.u(1);
        com.facebook.react.views.text.t tVar = com.facebook.react.views.text.t.f30793a;
        Context context = view.getContext();
        p026bb.n.f(context, "getContext(...)");
        return com.facebook.react.views.text.i.f30719k.a(tVar.m(context, aVarU, this.reactTextViewManagerCallback), state.getInt(SET_MOST_RECENT_EVENT_COUNT), com.facebook.react.views.text.r.r(props, tVar.t(aVarU), view.getGravityHorizontal$ReactAndroid_release()), com.facebook.react.views.text.r.s(aVarU2.getString(2)), com.facebook.react.views.text.r.m(props, Build.VERSION.SDK_INT >= 26 ? view.getJustificationMode() : 0));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C2141j reactEditText, String commandId, ReadableArray args) {
        p026bb.n.g(reactEditText, "reactEditText");
        p026bb.n.g(commandId, "commandId");
        switch (commandId.hashCode()) {
            case -1699362314:
                if (!commandId.equals("blurTextInput")) {
                    return;
                }
                break;
            case 3027047:
                if (!commandId.equals("blur")) {
                    return;
                }
                break;
            case 97604824:
                if (!commandId.equals("focus")) {
                    return;
                }
                reactEditText.N();
                return;
            case 1427010500:
                if (commandId.equals("setTextAndSelection")) {
                    if (args != null) {
                        int i10 = args.getInt(0);
                        if (i10 == UNSET) {
                            return;
                        }
                        int i11 = args.getInt(2);
                        int i12 = args.getInt(SET_MOST_RECENT_EVENT_COUNT);
                        if (i12 == UNSET) {
                            i12 = i11;
                        }
                        if (!args.isNull(1)) {
                            reactEditText.J(getReactTextUpdate(args.getString(1), i10));
                        }
                        reactEditText.H(i10, i11, i12);
                        return;
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                return;
            case 1690703013:
                if (!commandId.equals("focusTextInput")) {
                    return;
                }
                reactEditText.N();
                return;
            default:
                return;
        }
        reactEditText.y();
    }
}
