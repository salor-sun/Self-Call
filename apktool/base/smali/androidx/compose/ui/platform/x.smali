.class public final Landroidx/compose/ui/platform/x;
.super Landroidx/core/view/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/x$b;,
        Landroidx/compose/ui/platform/x$c;,
        Landroidx/compose/ui/platform/x$d;,
        Landroidx/compose/ui/platform/x$e;,
        Landroidx/compose/ui/platform/x$f;
    }
.end annotation


# static fields
.field public static final S:Landroidx/compose/ui/platform/x$d;

.field public static final T:I

.field private static final U:Lq/l;


# instance fields
.field private final A:Lq/b;

.field private final B:Lzc/g;

.field private C:Z

.field private D:Landroidx/compose/ui/platform/x$f;

.field private E:Lq/n;

.field private F:Lq/G;

.field private G:Lq/D;

.field private H:Lq/D;

.field private final I:Ljava/lang/String;

.field private final J:Ljava/lang/String;

.field private final K:LF0/u;

.field private L:Lq/F;

.field private M:Landroidx/compose/ui/platform/T0;

.field private N:Z

.field private final O:Lq/D;

.field private final P:Ljava/lang/Runnable;

.field private final Q:Ljava/util/List;

.field private final R:Lkotlin/jvm/functions/Function1;

.field private final d:Landroidx/compose/ui/platform/AndroidComposeView;

.field private e:I

.field private f:Lkotlin/jvm/functions/Function1;

.field private final g:Landroid/view/accessibility/AccessibilityManager;

.field private h:Z

.field private i:J

.field private final j:Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;

.field private final k:Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;

.field private l:Ljava/util/List;

.field private m:Ljava/lang/Boolean;

.field private final n:Landroid/os/Handler;

.field private o:Landroidx/compose/ui/platform/x$e;

.field private p:I

.field private q:I

.field private r:Lg1/B;

.field private s:Lg1/B;

.field private t:Z

.field private final u:Lq/F;

.field private final v:Lq/F;

.field private w:Lq/g0;

.field private x:Lq/g0;

.field private y:I

.field private z:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 33

    .line 1
    new-instance v0, Landroidx/compose/ui/platform/x$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x$d;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Landroidx/compose/ui/platform/x;->S:Landroidx/compose/ui/platform/x$d;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Landroidx/compose/ui/platform/x;->T:I

    .line 12
    .line 13
    sget v1, LT/j;->a:I

    .line 14
    .line 15
    sget v2, LT/j;->b:I

    .line 16
    .line 17
    sget v3, LT/j;->m:I

    .line 18
    .line 19
    sget v4, LT/j;->x:I

    .line 20
    .line 21
    sget v5, LT/j;->A:I

    .line 22
    .line 23
    sget v6, LT/j;->B:I

    .line 24
    .line 25
    sget v7, LT/j;->C:I

    .line 26
    .line 27
    sget v8, LT/j;->D:I

    .line 28
    .line 29
    sget v9, LT/j;->E:I

    .line 30
    .line 31
    sget v10, LT/j;->F:I

    .line 32
    .line 33
    sget v11, LT/j;->c:I

    .line 34
    .line 35
    sget v12, LT/j;->d:I

    .line 36
    .line 37
    sget v13, LT/j;->e:I

    .line 38
    .line 39
    sget v14, LT/j;->f:I

    .line 40
    .line 41
    sget v15, LT/j;->g:I

    .line 42
    .line 43
    sget v16, LT/j;->h:I

    .line 44
    .line 45
    sget v17, LT/j;->i:I

    .line 46
    .line 47
    sget v18, LT/j;->j:I

    .line 48
    .line 49
    sget v19, LT/j;->k:I

    .line 50
    .line 51
    sget v20, LT/j;->l:I

    .line 52
    .line 53
    sget v21, LT/j;->n:I

    .line 54
    .line 55
    sget v22, LT/j;->o:I

    .line 56
    .line 57
    sget v23, LT/j;->p:I

    .line 58
    .line 59
    sget v24, LT/j;->q:I

    .line 60
    .line 61
    sget v25, LT/j;->r:I

    .line 62
    .line 63
    sget v26, LT/j;->s:I

    .line 64
    .line 65
    sget v27, LT/j;->t:I

    .line 66
    .line 67
    sget v28, LT/j;->u:I

    .line 68
    .line 69
    sget v29, LT/j;->v:I

    .line 70
    .line 71
    sget v30, LT/j;->w:I

    .line 72
    .line 73
    sget v31, LT/j;->y:I

    .line 74
    .line 75
    sget v32, LT/j;->z:I

    .line 76
    .line 77
    filled-new-array/range {v1 .. v32}, [I

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v0}, Lq/m;->a([I)Lq/l;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Landroidx/compose/ui/platform/x;->U:Lq/l;

    .line 86
    .line 87
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/core/view/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 5
    .line 6
    const/high16 v0, -0x80000000

    .line 7
    .line 8
    iput v0, p0, Landroidx/compose/ui/platform/x;->e:I

    .line 9
    .line 10
    new-instance v1, Landroidx/compose/ui/platform/x$h;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Landroidx/compose/ui/platform/x$h;-><init>(Landroidx/compose/ui/platform/x;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Landroidx/compose/ui/platform/x;->f:Lkotlin/jvm/functions/Function1;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "accessibility"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"

    .line 28
    .line 29
    invoke-static {v1, v2}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast v1, Landroid/view/accessibility/AccessibilityManager;

    .line 33
    .line 34
    iput-object v1, p0, Landroidx/compose/ui/platform/x;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 35
    .line 36
    const-wide/16 v2, 0x64

    .line 37
    .line 38
    iput-wide v2, p0, Landroidx/compose/ui/platform/x;->i:J

    .line 39
    .line 40
    new-instance v2, Landroidx/compose/ui/platform/u;

    .line 41
    .line 42
    invoke-direct {v2, p0}, Landroidx/compose/ui/platform/u;-><init>(Landroidx/compose/ui/platform/x;)V

    .line 43
    .line 44
    .line 45
    iput-object v2, p0, Landroidx/compose/ui/platform/x;->j:Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;

    .line 46
    .line 47
    new-instance v2, Landroidx/compose/ui/platform/v;

    .line 48
    .line 49
    invoke-direct {v2, p0}, Landroidx/compose/ui/platform/v;-><init>(Landroidx/compose/ui/platform/x;)V

    .line 50
    .line 51
    .line 52
    iput-object v2, p0, Landroidx/compose/ui/platform/x;->k:Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;

    .line 53
    .line 54
    const/4 v2, -0x1

    .line 55
    invoke-virtual {v1, v2}, Landroid/view/accessibility/AccessibilityManager;->getEnabledAccessibilityServiceList(I)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iput-object v1, p0, Landroidx/compose/ui/platform/x;->l:Ljava/util/List;

    .line 60
    .line 61
    new-instance v1, Landroid/os/Handler;

    .line 62
    .line 63
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-direct {v1, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 68
    .line 69
    .line 70
    iput-object v1, p0, Landroidx/compose/ui/platform/x;->n:Landroid/os/Handler;

    .line 71
    .line 72
    new-instance v1, Landroidx/compose/ui/platform/x$e;

    .line 73
    .line 74
    invoke-direct {v1, p0}, Landroidx/compose/ui/platform/x$e;-><init>(Landroidx/compose/ui/platform/x;)V

    .line 75
    .line 76
    .line 77
    iput-object v1, p0, Landroidx/compose/ui/platform/x;->o:Landroidx/compose/ui/platform/x$e;

    .line 78
    .line 79
    iput v0, p0, Landroidx/compose/ui/platform/x;->p:I

    .line 80
    .line 81
    iput v0, p0, Landroidx/compose/ui/platform/x;->q:I

    .line 82
    .line 83
    new-instance v0, Lq/F;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    const/4 v3, 0x1

    .line 87
    const/4 v4, 0x0

    .line 88
    invoke-direct {v0, v1, v3, v4}, Lq/F;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 89
    .line 90
    .line 91
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->u:Lq/F;

    .line 92
    .line 93
    new-instance v0, Lq/F;

    .line 94
    .line 95
    invoke-direct {v0, v1, v3, v4}, Lq/F;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 96
    .line 97
    .line 98
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->v:Lq/F;

    .line 99
    .line 100
    new-instance v0, Lq/g0;

    .line 101
    .line 102
    invoke-direct {v0, v1, v3, v4}, Lq/g0;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 103
    .line 104
    .line 105
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->w:Lq/g0;

    .line 106
    .line 107
    new-instance v0, Lq/g0;

    .line 108
    .line 109
    invoke-direct {v0, v1, v3, v4}, Lq/g0;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 110
    .line 111
    .line 112
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->x:Lq/g0;

    .line 113
    .line 114
    iput v2, p0, Landroidx/compose/ui/platform/x;->y:I

    .line 115
    .line 116
    new-instance v0, Lq/b;

    .line 117
    .line 118
    invoke-direct {v0, v1, v3, v4}, Lq/b;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 119
    .line 120
    .line 121
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->A:Lq/b;

    .line 122
    .line 123
    const/4 v0, 0x6

    .line 124
    invoke-static {v3, v4, v4, v0, v4}, Lzc/j;->b(ILzc/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lzc/g;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->B:Lzc/g;

    .line 129
    .line 130
    iput-boolean v3, p0, Landroidx/compose/ui/platform/x;->C:Z

    .line 131
    .line 132
    invoke-static {}, Lq/o;->b()Lq/n;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->E:Lq/n;

    .line 137
    .line 138
    new-instance v0, Lq/G;

    .line 139
    .line 140
    invoke-direct {v0, v1, v3, v4}, Lq/G;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 141
    .line 142
    .line 143
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->F:Lq/G;

    .line 144
    .line 145
    new-instance v0, Lq/D;

    .line 146
    .line 147
    invoke-direct {v0, v1, v3, v4}, Lq/D;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 148
    .line 149
    .line 150
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->G:Lq/D;

    .line 151
    .line 152
    new-instance v0, Lq/D;

    .line 153
    .line 154
    invoke-direct {v0, v1, v3, v4}, Lq/D;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 155
    .line 156
    .line 157
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->H:Lq/D;

    .line 158
    .line 159
    const-string v0, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL"

    .line 160
    .line 161
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->I:Ljava/lang/String;

    .line 162
    .line 163
    const-string v0, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL"

    .line 164
    .line 165
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->J:Ljava/lang/String;

    .line 166
    .line 167
    new-instance v0, LF0/u;

    .line 168
    .line 169
    invoke-direct {v0}, LF0/u;-><init>()V

    .line 170
    .line 171
    .line 172
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->K:LF0/u;

    .line 173
    .line 174
    invoke-static {}, Lq/o;->c()Lq/F;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->L:Lq/F;

    .line 179
    .line 180
    new-instance v0, Landroidx/compose/ui/platform/T0;

    .line 181
    .line 182
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()Lv0/v;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v1}, Lv0/v;->d()Lv0/s;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-static {}, Lq/o;->b()Lq/n;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/platform/T0;-><init>(Lv0/s;Lq/n;)V

    .line 195
    .line 196
    .line 197
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->M:Landroidx/compose/ui/platform/T0;

    .line 198
    .line 199
    invoke-static {}, Lq/k;->a()Lq/D;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->O:Lq/D;

    .line 204
    .line 205
    new-instance v0, Landroidx/compose/ui/platform/x$a;

    .line 206
    .line 207
    invoke-direct {v0, p0}, Landroidx/compose/ui/platform/x$a;-><init>(Landroidx/compose/ui/platform/x;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 211
    .line 212
    .line 213
    new-instance p1, Landroidx/compose/ui/platform/w;

    .line 214
    .line 215
    invoke-direct {p1, p0}, Landroidx/compose/ui/platform/w;-><init>(Landroidx/compose/ui/platform/x;)V

    .line 216
    .line 217
    .line 218
    iput-object p1, p0, Landroidx/compose/ui/platform/x;->P:Ljava/lang/Runnable;

    .line 219
    .line 220
    new-instance p1, Ljava/util/ArrayList;

    .line 221
    .line 222
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 223
    .line 224
    .line 225
    iput-object p1, p0, Landroidx/compose/ui/platform/x;->Q:Ljava/util/List;

    .line 226
    .line 227
    new-instance p1, Landroidx/compose/ui/platform/x$j;

    .line 228
    .line 229
    invoke-direct {p1, p0}, Landroidx/compose/ui/platform/x$j;-><init>(Landroidx/compose/ui/platform/x;)V

    .line 230
    .line 231
    .line 232
    iput-object p1, p0, Landroidx/compose/ui/platform/x;->R:Lkotlin/jvm/functions/Function1;

    .line 233
    .line 234
    return-void
.end method

.method public static final synthetic A(Landroidx/compose/ui/platform/x;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/x;->n:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z
    .locals 1

    .line 1
    and-int/lit8 p6, p5, 0x4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 5
    .line 6
    move-object p3, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    move-object p4, v0

    .line 12
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/platform/x;->z0(IILjava/lang/Integer;Ljava/util/List;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static final synthetic B(Landroidx/compose/ui/platform/x;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/x;->P:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p0
.end method

.method private final B0(IILjava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->w0(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x20

    .line 6
    .line 7
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/platform/x;->S(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 12
    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->y0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic C(Landroidx/compose/ui/platform/x;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Landroidx/compose/ui/platform/x;->t:Z

    .line 2
    .line 3
    return p0
.end method

.method private final C0(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->D:Landroidx/compose/ui/platform/x$f;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/platform/x$f;->d()Lv0/s;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lv0/s;->q()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eq p1, v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/platform/x$f;->f()J

    .line 21
    .line 22
    .line 23
    move-result-wide v3

    .line 24
    sub-long/2addr v1, v3

    .line 25
    const-wide/16 v3, 0x3e8

    .line 26
    .line 27
    cmp-long p1, v1, v3

    .line 28
    .line 29
    if-gtz p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Landroidx/compose/ui/platform/x$f;->d()Lv0/s;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Lv0/s;->q()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->w0(I)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    const/high16 v1, 0x20000

    .line 44
    .line 45
    invoke-direct {p0, p1, v1}, Landroidx/compose/ui/platform/x;->S(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v0}, Landroidx/compose/ui/platform/x$f;->b()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Landroidx/compose/ui/platform/x$f;->e()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Landroidx/compose/ui/platform/x$f;->a()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityEvent;->setAction(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Landroidx/compose/ui/platform/x$f;->c()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityEvent;->setMovementGranularity(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0}, Landroidx/compose/ui/platform/x$f;->d()Lv0/s;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/x;->c0(Lv0/s;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->y0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 93
    .line 94
    .line 95
    :cond_1
    const/4 p1, 0x0

    .line 96
    iput-object p1, p0, Landroidx/compose/ui/platform/x;->D:Landroidx/compose/ui/platform/x$f;

    .line 97
    .line 98
    return-void
.end method

.method public static final synthetic D(Landroidx/compose/ui/platform/x;)Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/x;->k:Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;

    .line 2
    .line 3
    return-object p0
.end method

.method private final D0(Lq/n;)V
    .locals 52

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    const/16 v1, 0x40

    .line 1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 2
    new-instance v8, Ljava/util/ArrayList;

    iget-object v1, v0, Landroidx/compose/ui/platform/x;->Q:Ljava/util/List;

    invoke-direct {v8, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/platform/x;->Q:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 4
    iget-object v9, v7, Lq/n;->b:[I

    .line 5
    iget-object v10, v7, Lq/n;->a:[J

    .line 6
    array-length v1, v10

    const/4 v11, 0x2

    add-int/lit8 v12, v1, -0x2

    const/4 v13, 0x0

    .line 7
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    if-ltz v12, :cond_3c

    move v15, v13

    .line 8
    :goto_0
    aget-wide v1, v10, v15

    not-long v4, v1

    const/16 v16, 0x7

    shl-long v4, v4, v16

    and-long/2addr v4, v1

    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long v4, v4, v17

    cmp-long v4, v4, v17

    if-eqz v4, :cond_3b

    sub-int v4, v15, v12

    not-int v4, v4

    ushr-int/lit8 v4, v4, 0x1f

    const/16 v5, 0x8

    rsub-int/lit8 v4, v4, 0x8

    move-wide/from16 v19, v1

    move v1, v13

    :goto_1
    if-ge v1, v4, :cond_3a

    const-wide/16 v21, 0xff

    and-long v23, v19, v21

    const-wide/16 v25, 0x80

    cmp-long v2, v23, v25

    if-gez v2, :cond_39

    shl-int/lit8 v2, v15, 0x3

    add-int/2addr v2, v1

    .line 9
    aget v2, v9, v2

    .line 10
    iget-object v6, v0, Landroidx/compose/ui/platform/x;->L:Lq/F;

    invoke-virtual {v6, v2}, Lq/n;->b(I)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v23, v6

    check-cast v23, Landroidx/compose/ui/platform/T0;

    if-nez v23, :cond_0

    move/from16 v40, v1

    move-object/from16 v42, v3

    move v7, v4

    move-object/from16 v29, v8

    move-object/from16 v30, v9

    move-object/from16 v33, v10

    move/from16 v24, v11

    move-object v3, v14

    goto/16 :goto_25

    .line 11
    :cond_0
    invoke-virtual {v7, v2}, Lq/n;->b(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lv0/u;

    move/from16 v24, v11

    if-eqz v6, :cond_1

    invoke-virtual {v6}, Lv0/u;->b()Lv0/s;

    move-result-object v6

    goto :goto_2

    :cond_1
    const/4 v6, 0x0

    :goto_2
    if-eqz v6, :cond_38

    .line 12
    invoke-virtual {v6}, Lv0/s;->y()Lv0/l;

    move-result-object v27

    const/16 v28, 0x0

    invoke-virtual/range {v27 .. v27}, Lv0/l;->y()Lq/O;

    move-result-object v11

    .line 13
    iget-object v13, v11, Lq/Z;->b:[Ljava/lang/Object;

    move/from16 v29, v4

    .line 14
    iget-object v4, v11, Lq/Z;->c:[Ljava/lang/Object;

    .line 15
    iget-object v11, v11, Lq/Z;->a:[J

    move/from16 v30, v5

    .line 16
    array-length v5, v11

    add-int/lit8 v5, v5, -0x2

    if-ltz v5, :cond_34

    move-object/from16 v33, v3

    move-object/from16 v31, v4

    const/16 v32, 0x0

    const/16 v34, 0x0

    .line 17
    :goto_3
    aget-wide v3, v11, v34

    move/from16 v36, v5

    move-object/from16 v35, v6

    not-long v5, v3

    shl-long v5, v5, v16

    and-long/2addr v5, v3

    and-long v5, v5, v17

    cmp-long v5, v5, v17

    if-eqz v5, :cond_33

    sub-int v5, v34, v36

    not-int v5, v5

    ushr-int/lit8 v5, v5, 0x1f

    rsub-int/lit8 v5, v5, 0x8

    move-wide/from16 v37, v3

    const/4 v3, 0x0

    :goto_4
    if-ge v3, v5, :cond_32

    and-long v39, v37, v21

    cmp-long v4, v39, v25

    if-gez v4, :cond_31

    shl-int/lit8 v4, v34, 0x3

    add-int/2addr v4, v3

    .line 18
    aget-object v6, v13, v4

    aget-object v4, v31, v4

    check-cast v6, Lv0/B;

    .line 19
    sget-object v39, Lv0/x;->a:Lv0/x;

    move/from16 v40, v1

    invoke-virtual/range {v39 .. v39}, Lv0/x;->l()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    .line 20
    invoke-virtual/range {v39 .. v39}, Lv0/x;->L()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_5

    :cond_2
    const/4 v1, 0x0

    goto :goto_6

    .line 21
    :cond_3
    :goto_5
    invoke-direct {v0, v2, v8}, Landroidx/compose/ui/platform/x;->s0(ILjava/util/List;)Z

    move-result v1

    :goto_6
    if-nez v1, :cond_4

    .line 22
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/ui/platform/T0;->b()Lv0/l;

    move-result-object v1

    invoke-static {v1, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v4, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    :goto_7
    goto/16 :goto_22

    .line 23
    :cond_4
    invoke-virtual/range {v39 .. v39}, Lv0/x;->x()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    .line 24
    const-string v1, "null cannot be cast to non-null type kotlin.String"

    invoke-static {v4, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/String;

    .line 25
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/ui/platform/T0;->b()Lv0/l;

    move-result-object v1

    invoke-virtual/range {v39 .. v39}, Lv0/x;->x()Lv0/B;

    move-result-object v6

    invoke-virtual {v1, v6}, Lv0/l;->n(Lv0/B;)Z

    move-result v1

    if-eqz v1, :cond_5

    move/from16 v1, v30

    .line 26
    invoke-direct {v0, v2, v1, v4}, Landroidx/compose/ui/platform/x;->B0(IILjava/lang/String;)V

    goto :goto_8

    :cond_5
    move/from16 v1, v30

    :goto_8
    sget-object v4, LMa/D;->a:LMa/D;

    goto :goto_7

    .line 27
    :cond_6
    invoke-virtual/range {v39 .. v39}, Lv0/x;->E()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    .line 28
    invoke-virtual/range {v39 .. v39}, Lv0/x;->J()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    :cond_7
    move-object/from16 v30, v9

    move-object/from16 v41, v13

    move-object/from16 v45, v14

    move-object/from16 v14, v28

    move/from16 v7, v29

    move-object/from16 v42, v33

    move/from16 v9, v36

    const/4 v13, 0x0

    move/from16 v36, v3

    move-object/from16 v29, v8

    move-object/from16 v33, v10

    move/from16 v10, v34

    move v8, v2

    move-object/from16 v34, v11

    move v11, v5

    goto/16 :goto_20

    .line 29
    :cond_8
    invoke-virtual/range {v39 .. v39}, Lv0/x;->z()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    .line 30
    invoke-direct {v0, v2}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    move v4, v5

    const/16 v5, 0x8

    const/4 v6, 0x0

    move/from16 v39, v2

    const/16 v2, 0x800

    move/from16 v41, v4

    const/4 v4, 0x0

    move-object/from16 v30, v9

    move/from16 v7, v29

    move/from16 v9, v36

    move/from16 v36, v3

    move-object/from16 v29, v8

    move-object/from16 v3, v33

    move/from16 v8, v39

    move-object/from16 v33, v10

    move/from16 v10, v34

    move-object/from16 v34, v11

    move/from16 v11, v41

    move-object/from16 v41, v13

    const/16 v13, 0x8

    .line 31
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    move-object/from16 v42, v3

    .line 32
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    move-object v3, v14

    .line 33
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    :goto_9
    move-object/from16 v14, v28

    :goto_a
    const/4 v13, 0x0

    goto/16 :goto_21

    :cond_9
    move-object/from16 v30, v9

    move-object/from16 v41, v13

    move/from16 v7, v29

    move-object/from16 v42, v33

    move/from16 v9, v36

    const/16 v13, 0x8

    move/from16 v36, v3

    move-object/from16 v29, v8

    move-object/from16 v33, v10

    move-object v3, v14

    move/from16 v10, v34

    move v8, v2

    move-object/from16 v34, v11

    move v11, v5

    .line 34
    invoke-virtual/range {v39 .. v39}, Lv0/x;->C()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x4

    if-eqz v1, :cond_11

    .line 35
    invoke-virtual/range {v35 .. v35}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    invoke-virtual/range {v39 .. v39}, Lv0/x;->A()Lv0/B;

    move-result-object v4

    invoke-static {v1, v4}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/g;

    sget-object v4, Lv0/g;->b:Lv0/g$a;

    invoke-virtual {v4}, Lv0/g$a;->h()I

    move-result v4

    if-nez v1, :cond_a

    const/4 v1, 0x0

    goto :goto_b

    :cond_a
    invoke-virtual {v1}, Lv0/g;->p()I

    move-result v1

    invoke-static {v1, v4}, Lv0/g;->m(II)Z

    move-result v1

    :goto_b
    if-eqz v1, :cond_10

    .line 36
    invoke-virtual/range {v35 .. v35}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    invoke-virtual/range {v39 .. v39}, Lv0/x;->C()Lv0/B;

    move-result-object v4

    invoke-static {v1, v4}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    .line 37
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 38
    invoke-static {v1, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_f

    .line 39
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    .line 40
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/platform/x;->S(II)Landroid/view/accessibility/AccessibilityEvent;

    move-result-object v1

    .line 41
    invoke-virtual/range {v35 .. v35}, Lv0/s;->b()Lv0/s;

    move-result-object v2

    .line 42
    invoke-virtual {v2}, Lv0/s;->p()Lv0/l;

    move-result-object v4

    .line 43
    invoke-virtual/range {v39 .. v39}, Lv0/x;->d()Lv0/B;

    move-result-object v5

    invoke-static {v4, v5}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v43, v4

    check-cast v43, Ljava/util/List;

    if-eqz v43, :cond_b

    const/16 v50, 0x3e

    const/16 v51, 0x0

    .line 44
    const-string v44, ","

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    invoke-static/range {v43 .. v51}, LM0/a;->d(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    goto :goto_c

    :cond_b
    move-object/from16 v4, v28

    .line 45
    :goto_c
    invoke-virtual {v2}, Lv0/s;->p()Lv0/l;

    move-result-object v2

    .line 46
    invoke-virtual/range {v39 .. v39}, Lv0/x;->G()Lv0/B;

    move-result-object v5

    invoke-static {v2, v5}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v43, v2

    check-cast v43, Ljava/util/List;

    if-eqz v43, :cond_c

    const/16 v50, 0x3e

    const/16 v51, 0x0

    .line 47
    const-string v44, ","

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    invoke-static/range {v43 .. v51}, LM0/a;->d(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    goto :goto_d

    :cond_c
    move-object/from16 v2, v28

    :goto_d
    if-eqz v4, :cond_d

    .line 48
    invoke-virtual {v1, v4}, Landroid/view/accessibility/AccessibilityRecord;->setContentDescription(Ljava/lang/CharSequence;)V

    sget-object v4, LMa/D;->a:LMa/D;

    :cond_d
    if-eqz v2, :cond_e

    .line 49
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    :cond_e
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->y0(Landroid/view/accessibility/AccessibilityEvent;)Z

    goto/16 :goto_9

    .line 51
    :cond_f
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/16 v2, 0x800

    const/4 v4, 0x0

    .line 52
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    goto/16 :goto_9

    :cond_10
    move-object v14, v3

    .line 53
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/16 v2, 0x800

    const/4 v4, 0x0

    move-object/from16 v3, v42

    .line 54
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 55
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    move-object v3, v14

    .line 56
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    goto/16 :goto_9

    .line 57
    :cond_11
    invoke-virtual/range {v39 .. v39}, Lv0/x;->d()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_12

    .line 58
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    .line 59
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 60
    const-string v5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"

    invoke-static {v4, v5}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/util/List;

    const/16 v5, 0x800

    .line 61
    invoke-direct {v0, v1, v5, v2, v4}, Landroidx/compose/ui/platform/x;->z0(IILjava/lang/Integer;Ljava/util/List;)Z

    goto/16 :goto_9

    .line 62
    :cond_12
    invoke-virtual/range {v39 .. v39}, Lv0/x;->g()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const v2, 0x186a0

    const-string v5, ""

    if-eqz v1, :cond_20

    .line 63
    invoke-virtual/range {v35 .. v35}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v4, Lv0/k;->a:Lv0/k;

    invoke-virtual {v4}, Lv0/k;->x()Lv0/B;

    move-result-object v4

    invoke-virtual {v1, v4}, Lv0/l;->n(Lv0/B;)Z

    move-result v1

    if-eqz v1, :cond_1f

    .line 64
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/ui/platform/T0;->b()Lv0/l;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->e0(Lv0/l;)Ly0/d;

    move-result-object v1

    if-eqz v1, :cond_13

    goto :goto_e

    :cond_13
    move-object v1, v5

    .line 65
    :goto_e
    invoke-virtual/range {v35 .. v35}, Lv0/s;->y()Lv0/l;

    move-result-object v4

    invoke-direct {v0, v4}, Landroidx/compose/ui/platform/x;->e0(Lv0/l;)Ly0/d;

    move-result-object v4

    if-eqz v4, :cond_14

    move-object v5, v4

    .line 66
    :cond_14
    invoke-direct {v0, v5, v2}, Landroidx/compose/ui/platform/x;->S0(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;

    move-result-object v2

    .line 67
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v4

    .line 68
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    move-result v6

    .line 69
    invoke-static {v4, v6}, Lhb/g;->i(II)I

    move-result v14

    const/4 v13, 0x0

    :goto_f
    move-object/from16 v45, v3

    if-ge v13, v14, :cond_16

    .line 70
    invoke-interface {v1, v13}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    move/from16 v39, v4

    invoke-interface {v5, v13}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v4

    if-eq v3, v4, :cond_15

    goto :goto_10

    :cond_15
    add-int/lit8 v13, v13, 0x1

    move/from16 v4, v39

    move-object/from16 v3, v45

    goto :goto_f

    :cond_16
    move/from16 v39, v4

    :goto_10
    const/4 v3, 0x0

    :goto_11
    sub-int v4, v14, v13

    if-ge v3, v4, :cond_18

    add-int/lit8 v4, v39, -0x1

    sub-int/2addr v4, v3

    .line 71
    invoke-interface {v1, v4}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v4

    add-int/lit8 v46, v6, -0x1

    move/from16 v47, v3

    sub-int v3, v46, v47

    .line 72
    invoke-interface {v5, v3}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    if-eq v4, v3, :cond_17

    goto :goto_12

    :cond_17
    add-int/lit8 v3, v47, 0x1

    goto :goto_11

    :cond_18
    move/from16 v47, v3

    :goto_12
    sub-int v4, v39, v47

    sub-int/2addr v4, v13

    sub-int v3, v6, v47

    sub-int/2addr v3, v13

    .line 73
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/ui/platform/T0;->b()Lv0/l;

    move-result-object v5

    sget-object v14, Lv0/x;->a:Lv0/x;

    move/from16 v39, v6

    invoke-virtual {v14}, Lv0/x;->y()Lv0/B;

    move-result-object v6

    invoke-virtual {v5, v6}, Lv0/l;->n(Lv0/B;)Z

    move-result v5

    .line 74
    invoke-virtual/range {v35 .. v35}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    move/from16 v46, v5

    invoke-virtual {v14}, Lv0/x;->y()Lv0/B;

    move-result-object v5

    invoke-virtual {v6, v5}, Lv0/l;->n(Lv0/B;)Z

    move-result v5

    .line 75
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/ui/platform/T0;->b()Lv0/l;

    move-result-object v6

    move/from16 v47, v5

    invoke-virtual {v14}, Lv0/x;->g()Lv0/B;

    move-result-object v5

    invoke-virtual {v6, v5}, Lv0/l;->n(Lv0/B;)Z

    move-result v5

    if-eqz v5, :cond_19

    if-nez v46, :cond_19

    if-eqz v47, :cond_19

    const/4 v6, 0x1

    goto :goto_13

    :cond_19
    const/4 v6, 0x0

    :goto_13
    if-eqz v5, :cond_1a

    if-eqz v46, :cond_1a

    if-nez v47, :cond_1a

    const/16 v43, 0x1

    goto :goto_14

    :cond_1a
    const/16 v43, 0x0

    :goto_14
    if-nez v6, :cond_1b

    if-eqz v43, :cond_1c

    :cond_1b
    move/from16 v46, v6

    goto :goto_15

    .line 76
    :cond_1c
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v5

    move/from16 v46, v6

    const/16 v6, 0x10

    .line 77
    invoke-direct {v0, v5, v6}, Landroidx/compose/ui/platform/x;->S(II)Landroid/view/accessibility/AccessibilityEvent;

    move-result-object v5

    .line 78
    invoke-virtual {v5, v13}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 79
    invoke-virtual {v5, v4}, Landroid/view/accessibility/AccessibilityRecord;->setRemovedCount(I)V

    .line 80
    invoke-virtual {v5, v3}, Landroid/view/accessibility/AccessibilityRecord;->setAddedCount(I)V

    .line 81
    invoke-virtual {v5, v1}, Landroid/view/accessibility/AccessibilityRecord;->setBeforeText(Ljava/lang/CharSequence;)V

    .line 82
    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_16

    .line 83
    :goto_15
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    .line 84
    invoke-static/range {v39 .. v39}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    move-object/from16 v3, v45

    move-object v5, v2

    move-object/from16 v2, v45

    .line 85
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/x;->V(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    move-result-object v5

    .line 86
    :goto_16
    const-string v1, "android.widget.EditText"

    invoke-virtual {v5, v1}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 87
    invoke-direct {v0, v5}, Landroidx/compose/ui/platform/x;->y0(Landroid/view/accessibility/AccessibilityEvent;)Z

    if-nez v46, :cond_1d

    if-eqz v43, :cond_1e

    .line 88
    :cond_1d
    invoke-virtual/range {v35 .. v35}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    invoke-virtual {v14}, Lv0/x;->H()Lv0/B;

    move-result-object v2

    invoke-virtual {v1, v2}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ly0/P0;

    invoke-virtual {v1}, Ly0/P0;->n()J

    move-result-wide v1

    .line 89
    invoke-static {v1, v2}, Ly0/P0;->k(J)I

    move-result v3

    invoke-virtual {v5, v3}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 90
    invoke-static {v1, v2}, Ly0/P0;->g(J)I

    move-result v1

    invoke-virtual {v5, v1}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 91
    invoke-direct {v0, v5}, Landroidx/compose/ui/platform/x;->y0(Landroid/view/accessibility/AccessibilityEvent;)Z

    :cond_1e
    sget-object v1, LMa/D;->a:LMa/D;

    :goto_17
    move-object/from16 v14, v28

    move-object/from16 v3, v45

    goto/16 :goto_a

    :cond_1f
    move-object/from16 v45, v3

    .line 92
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    .line 93
    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/16 v2, 0x800

    const/4 v4, 0x0

    .line 94
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    goto :goto_17

    :cond_20
    move-object/from16 v45, v3

    .line 95
    invoke-virtual/range {v39 .. v39}, Lv0/x;->H()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_23

    .line 96
    invoke-virtual/range {v35 .. v35}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->e0(Lv0/l;)Ly0/d;

    move-result-object v1

    if-eqz v1, :cond_22

    invoke-virtual {v1}, Ly0/d;->i()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_21

    goto :goto_18

    :cond_21
    move-object v5, v1

    .line 97
    :cond_22
    :goto_18
    invoke-virtual/range {v35 .. v35}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    invoke-virtual/range {v39 .. v39}, Lv0/x;->H()Lv0/B;

    move-result-object v3

    invoke-virtual {v1, v3}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ly0/P0;

    invoke-virtual {v1}, Ly0/P0;->n()J

    move-result-wide v3

    .line 98
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    .line 99
    invoke-static {v3, v4}, Ly0/P0;->k(J)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    .line 100
    invoke-static {v3, v4}, Ly0/P0;->g(J)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 101
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 102
    invoke-direct {v0, v5, v2}, Landroidx/compose/ui/platform/x;->S0(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;

    move-result-object v5

    move-object v2, v6

    .line 103
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/x;->V(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    move-result-object v1

    .line 104
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->y0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 105
    invoke-virtual/range {v35 .. v35}, Lv0/s;->q()I

    move-result v1

    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->C0(I)V

    sget-object v1, LMa/D;->a:LMa/D;

    goto :goto_17

    .line 106
    :cond_23
    invoke-virtual/range {v39 .. v39}, Lv0/x;->l()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_24

    .line 107
    invoke-virtual/range {v39 .. v39}, Lv0/x;->L()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_25

    :cond_24
    const/4 v13, 0x0

    goto/16 :goto_1e

    .line 108
    :cond_25
    invoke-virtual/range {v39 .. v39}, Lv0/x;->i()Lv0/B;

    move-result-object v1

    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_27

    .line 109
    const-string v1, "null cannot be cast to non-null type kotlin.Boolean"

    invoke-static {v4, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_26

    .line 110
    invoke-virtual/range {v35 .. v35}, Lv0/s;->q()I

    move-result v1

    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    const/16 v13, 0x8

    .line 111
    invoke-direct {v0, v1, v13}, Landroidx/compose/ui/platform/x;->S(II)Landroid/view/accessibility/AccessibilityEvent;

    move-result-object v1

    .line 112
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->y0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 113
    :cond_26
    invoke-virtual/range {v35 .. v35}, Lv0/s;->q()I

    move-result v1

    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/16 v2, 0x800

    const/4 v4, 0x0

    move-object/from16 v3, v45

    .line 114
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    goto/16 :goto_9

    .line 115
    :cond_27
    sget-object v1, Lv0/k;->a:Lv0/k;

    invoke-virtual {v1}, Lv0/k;->d()Lv0/B;

    move-result-object v2

    invoke-static {v6, v2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2e

    .line 116
    invoke-virtual/range {v35 .. v35}, Lv0/s;->y()Lv0/l;

    move-result-object v2

    invoke-virtual {v1}, Lv0/k;->d()Lv0/B;

    move-result-object v3

    invoke-virtual {v2, v3}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    .line 117
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/ui/platform/T0;->b()Lv0/l;

    move-result-object v3

    invoke-virtual {v1}, Lv0/k;->d()Lv0/B;

    move-result-object v1

    invoke-static {v3, v1}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_2c

    .line 118
    new-instance v3, Ljava/util/LinkedHashSet;

    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 119
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v4

    if-gtz v4, :cond_2b

    .line 120
    new-instance v2, Ljava/util/LinkedHashSet;

    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 121
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v4

    if-gtz v4, :cond_2a

    .line 122
    invoke-interface {v3, v2}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    move-result v1

    if-eqz v1, :cond_29

    invoke-interface {v2, v3}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    move-result v1

    if-nez v1, :cond_28

    goto :goto_19

    :cond_28
    const/16 v32, 0x0

    goto :goto_1a

    :cond_29
    :goto_19
    const/16 v32, 0x1

    :goto_1a
    const/4 v13, 0x0

    goto :goto_1b

    :cond_2a
    const/4 v13, 0x0

    .line 123
    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 124
    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 125
    throw v28

    :cond_2b
    const/4 v13, 0x0

    .line 126
    invoke-interface {v2, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 127
    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 128
    throw v28

    :cond_2c
    const/4 v13, 0x0

    .line 129
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2d

    const/16 v32, 0x1

    .line 130
    :cond_2d
    :goto_1b
    sget-object v1, LMa/D;->a:LMa/D;

    :goto_1c
    move-object/from16 v14, v28

    goto :goto_1f

    :cond_2e
    const/4 v13, 0x0

    .line 131
    instance-of v1, v4, Lv0/a;

    if-eqz v1, :cond_2f

    .line 132
    check-cast v4, Lv0/a;

    invoke-virtual/range {v23 .. v23}, Landroidx/compose/ui/platform/T0;->b()Lv0/l;

    move-result-object v1

    invoke-static {v1, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v4, v1}, Landroidx/compose/ui/platform/y;->a(Lv0/a;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_30

    :cond_2f
    const/16 v32, 0x1

    goto :goto_1d

    :cond_30
    move/from16 v32, v13

    .line 133
    :goto_1d
    sget-object v1, LMa/D;->a:LMa/D;

    goto :goto_1c

    .line 134
    :goto_1e
    invoke-virtual/range {v35 .. v35}, Lv0/s;->s()Lo0/I;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->m0(Lo0/I;)V

    .line 135
    iget-object v1, v0, Landroidx/compose/ui/platform/x;->Q:Ljava/util/List;

    invoke-static {v1, v8}, Landroidx/compose/ui/platform/U0;->a(Ljava/util/List;I)Landroidx/compose/ui/platform/S0;

    move-result-object v1

    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 136
    invoke-virtual/range {v35 .. v35}, Lv0/s;->y()Lv0/l;

    move-result-object v2

    .line 137
    invoke-virtual/range {v39 .. v39}, Lv0/x;->l()Lv0/B;

    move-result-object v3

    .line 138
    invoke-static {v2, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    move-object/from16 v14, v28

    .line 139
    invoke-virtual {v1, v14}, Landroidx/compose/ui/platform/S0;->f(Lv0/i;)V

    .line 140
    invoke-virtual/range {v35 .. v35}, Lv0/s;->y()Lv0/l;

    move-result-object v2

    .line 141
    invoke-virtual/range {v39 .. v39}, Lv0/x;->L()Lv0/B;

    move-result-object v3

    .line 142
    invoke-static {v2, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 143
    invoke-virtual {v1, v14}, Landroidx/compose/ui/platform/S0;->g(Lv0/i;)V

    .line 144
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->u0(Landroidx/compose/ui/platform/S0;)V

    sget-object v1, LMa/D;->a:LMa/D;

    :goto_1f
    move-object/from16 v3, v45

    goto :goto_21

    .line 145
    :goto_20
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/16 v2, 0x800

    const/4 v4, 0x0

    move-object/from16 v3, v42

    .line 146
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 147
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    move-object/from16 v3, v45

    .line 148
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    :goto_21
    const/16 v1, 0x8

    goto :goto_23

    :cond_31
    move/from16 v40, v1

    :goto_22
    move-object/from16 v30, v9

    move-object/from16 v41, v13

    move/from16 v7, v29

    move-object/from16 v42, v33

    move/from16 v9, v36

    const/4 v13, 0x0

    move/from16 v36, v3

    move-object/from16 v29, v8

    move-object/from16 v33, v10

    move-object v3, v14

    move-object/from16 v14, v28

    move/from16 v10, v34

    move v8, v2

    move-object/from16 v34, v11

    move v11, v5

    goto :goto_21

    :goto_23
    shr-long v37, v37, v1

    add-int/lit8 v2, v36, 0x1

    move/from16 v36, v9

    move v5, v11

    move-object/from16 v28, v14

    move-object/from16 v9, v30

    move-object/from16 v11, v34

    move-object/from16 v13, v41

    move/from16 v30, v1

    move-object v14, v3

    move/from16 v34, v10

    move-object/from16 v10, v33

    move/from16 v1, v40

    move-object/from16 v33, v42

    move v3, v2

    move v2, v8

    move-object/from16 v8, v29

    move/from16 v29, v7

    move-object/from16 v7, p1

    goto/16 :goto_4

    :cond_32
    move/from16 v40, v1

    move-object/from16 v41, v13

    move-object v3, v14

    move-object/from16 v14, v28

    move/from16 v7, v29

    move/from16 v1, v30

    move-object/from16 v42, v33

    const/4 v13, 0x0

    move-object/from16 v29, v8

    move-object/from16 v30, v9

    move-object/from16 v33, v10

    move/from16 v10, v34

    move/from16 v9, v36

    move v8, v2

    move-object/from16 v34, v11

    move v11, v5

    if-ne v11, v1, :cond_35

    goto :goto_24

    :cond_33
    move/from16 v40, v1

    move-object/from16 v30, v9

    move-object/from16 v41, v13

    move-object v3, v14

    move-object/from16 v14, v28

    move/from16 v7, v29

    move-object/from16 v42, v33

    move/from16 v9, v36

    const/4 v13, 0x0

    move-object/from16 v29, v8

    move-object/from16 v33, v10

    move/from16 v10, v34

    move v8, v2

    move-object/from16 v34, v11

    :goto_24
    if-eq v10, v9, :cond_35

    add-int/lit8 v1, v10, 0x1

    move v2, v8

    move v5, v9

    move-object/from16 v28, v14

    move-object/from16 v8, v29

    move-object/from16 v9, v30

    move-object/from16 v10, v33

    move-object/from16 v11, v34

    move-object/from16 v6, v35

    move-object/from16 v13, v41

    move-object/from16 v33, v42

    const/16 v30, 0x8

    move/from16 v34, v1

    move-object v14, v3

    move/from16 v29, v7

    move/from16 v1, v40

    move-object/from16 v7, p1

    goto/16 :goto_3

    :cond_34
    move/from16 v40, v1

    move-object/from16 v42, v3

    move-object/from16 v35, v6

    move-object/from16 v30, v9

    move-object/from16 v33, v10

    move-object v3, v14

    move/from16 v7, v29

    const/4 v13, 0x0

    move-object/from16 v29, v8

    move v8, v2

    move/from16 v32, v13

    :cond_35
    if-nez v32, :cond_36

    .line 149
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/ui/platform/T0;->b()Lv0/l;

    move-result-object v1

    move-object/from16 v6, v35

    invoke-static {v6, v1}, Landroidx/compose/ui/platform/y;->j(Lv0/s;Lv0/l;)Z

    move-result v32

    :cond_36
    if-eqz v32, :cond_37

    .line 150
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/16 v2, 0x800

    const/4 v4, 0x0

    .line 151
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    :cond_37
    :goto_25
    const/16 v1, 0x8

    goto :goto_26

    .line 152
    :cond_38
    const-string v0, "no value for specified key"

    .line 153
    invoke-static {v0}, Ll0/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, LMa/g;

    invoke-direct {v0}, LMa/g;-><init>()V

    throw v0

    :cond_39
    move/from16 v40, v1

    move-object/from16 v42, v3

    move v7, v4

    move-object/from16 v29, v8

    move-object/from16 v30, v9

    move-object/from16 v33, v10

    move/from16 v24, v11

    move-object v3, v14

    move v1, v5

    :goto_26
    shr-long v19, v19, v1

    add-int/lit8 v0, v40, 0x1

    move v5, v1

    move-object v14, v3

    move v4, v7

    move/from16 v11, v24

    move-object/from16 v8, v29

    move-object/from16 v9, v30

    move-object/from16 v10, v33

    move-object/from16 v3, v42

    move-object/from16 v7, p1

    move v1, v0

    move-object/from16 v0, p0

    goto/16 :goto_1

    :cond_3a
    move-object/from16 v42, v3

    move v7, v4

    move v1, v5

    move-object/from16 v29, v8

    move-object/from16 v30, v9

    move-object/from16 v33, v10

    move/from16 v24, v11

    move-object v3, v14

    if-ne v7, v1, :cond_3c

    goto :goto_27

    :cond_3b
    move-object/from16 v42, v3

    move-object/from16 v29, v8

    move-object/from16 v30, v9

    move-object/from16 v33, v10

    move/from16 v24, v11

    move-object v3, v14

    :goto_27
    if-eq v15, v12, :cond_3c

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move-object v14, v3

    move/from16 v11, v24

    move-object/from16 v8, v29

    move-object/from16 v9, v30

    move-object/from16 v10, v33

    move-object/from16 v3, v42

    goto/16 :goto_0

    :cond_3c
    return-void
.end method

.method public static final synthetic E(Landroidx/compose/ui/platform/x;Lo0/I;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->m0(Lo0/I;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final E0(Lo0/I;Lq/G;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Lo0/I;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui_release()Landroidx/compose/ui/platform/W;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/platform/W;->getLayoutNodeToHolder()Ljava/util/HashMap;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-virtual {p1}, Lo0/I;->q0()Lo0/b0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/16 v1, 0x8

    .line 30
    .line 31
    invoke-static {v1}, Lo0/f0;->a(I)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {v0, v1}, Lo0/b0;->p(I)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    sget-object v0, Landroidx/compose/ui/platform/x$l;->r:Landroidx/compose/ui/platform/x$l;

    .line 43
    .line 44
    invoke-static {p1, v0}, Landroidx/compose/ui/platform/y;->d(Lo0/I;Lkotlin/jvm/functions/Function1;)Lo0/I;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :goto_0
    if-eqz p1, :cond_6

    .line 49
    .line 50
    invoke-virtual {p1}, Lo0/I;->d()Lv0/l;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-nez v0, :cond_3

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    invoke-virtual {v0}, Lv0/l;->B()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_4

    .line 62
    .line 63
    sget-object v0, Landroidx/compose/ui/platform/x$k;->r:Landroidx/compose/ui/platform/x$k;

    .line 64
    .line 65
    invoke-static {p1, v0}, Landroidx/compose/ui/platform/y;->d(Lo0/I;Lkotlin/jvm/functions/Function1;)Lo0/I;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    move-object p1, v0

    .line 72
    :cond_4
    invoke-virtual {p1}, Lo0/I;->w()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    invoke-virtual {p2, p1}, Lq/G;->g(I)Z

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    if-nez p2, :cond_5

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_5
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->w0(I)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    const/4 p1, 0x1

    .line 88
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    const/16 v5, 0x8

    .line 93
    .line 94
    const/4 v6, 0x0

    .line 95
    const/16 v2, 0x800

    .line 96
    .line 97
    const/4 v4, 0x0

    .line 98
    move-object v0, p0

    .line 99
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    :cond_6
    :goto_1
    return-void
.end method

.method public static final synthetic F(Landroidx/compose/ui/platform/x;IILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/platform/x;->p0(IILandroid/os/Bundle;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final F0(Lo0/I;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lo0/I;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui_release()Landroidx/compose/ui/platform/W;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/platform/W;->getLayoutNodeToHolder()Ljava/util/HashMap;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    :goto_0
    return-void

    .line 25
    :cond_1
    invoke-virtual {p1}, Lo0/I;->w()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->u:Lq/F;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Lq/n;->b(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->v:Lq/F;

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Lq/n;->b(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static final synthetic G(Landroidx/compose/ui/platform/x;Landroidx/compose/ui/platform/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->u0(Landroidx/compose/ui/platform/S0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final G0(Lv0/s;IIZ)Z
    .locals 9

    .line 1
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lv0/k;->a:Lv0/k;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv0/k;->w()Lv0/B;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Lv0/l;->n(Lv0/B;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-static {p1}, Landroidx/compose/ui/platform/y;->b(Lv0/s;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v1}, Lv0/k;->w()Lv0/B;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1, v0}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lv0/a;

    .line 37
    .line 38
    invoke-virtual {p1}, Lv0/a;->a()LMa/e;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lab/o;

    .line 43
    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    invoke-static {p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 55
    .line 56
    .line 57
    move-result-object p4

    .line 58
    invoke-interface {p1, p2, p3, p4}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    return p1

    .line 69
    :cond_0
    return v2

    .line 70
    :cond_1
    if-ne p2, p3, :cond_2

    .line 71
    .line 72
    iget p4, p0, Landroidx/compose/ui/platform/x;->y:I

    .line 73
    .line 74
    if-ne p3, p4, :cond_2

    .line 75
    .line 76
    return v2

    .line 77
    :cond_2
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->c0(Lv0/s;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    if-nez v8, :cond_3

    .line 82
    .line 83
    return v2

    .line 84
    :cond_3
    if-ltz p2, :cond_4

    .line 85
    .line 86
    if-ne p2, p3, :cond_4

    .line 87
    .line 88
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 89
    .line 90
    .line 91
    move-result p4

    .line 92
    if-gt p3, p4, :cond_4

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_4
    const/4 p2, -0x1

    .line 96
    :goto_0
    iput p2, p0, Landroidx/compose/ui/platform/x;->y:I

    .line 97
    .line 98
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    const/4 p3, 0x1

    .line 103
    if-lez p2, :cond_5

    .line 104
    .line 105
    move v2, p3

    .line 106
    :cond_5
    invoke-virtual {p1}, Lv0/s;->q()I

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    invoke-direct {p0, p2}, Landroidx/compose/ui/platform/x;->w0(I)I

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    const/4 p2, 0x0

    .line 115
    if-eqz v2, :cond_6

    .line 116
    .line 117
    iget p4, p0, Landroidx/compose/ui/platform/x;->y:I

    .line 118
    .line 119
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object p4

    .line 123
    move-object v5, p4

    .line 124
    goto :goto_1

    .line 125
    :cond_6
    move-object v5, p2

    .line 126
    :goto_1
    if-eqz v2, :cond_7

    .line 127
    .line 128
    iget p4, p0, Landroidx/compose/ui/platform/x;->y:I

    .line 129
    .line 130
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object p4

    .line 134
    move-object v6, p4

    .line 135
    goto :goto_2

    .line 136
    :cond_7
    move-object v6, p2

    .line 137
    :goto_2
    if-eqz v2, :cond_8

    .line 138
    .line 139
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 140
    .line 141
    .line 142
    move-result p2

    .line 143
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    :cond_8
    move-object v3, p0

    .line 148
    move-object v7, p2

    .line 149
    invoke-direct/range {v3 .. v8}, Landroidx/compose/ui/platform/x;->V(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    invoke-direct {p0, p2}, Landroidx/compose/ui/platform/x;->y0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1}, Lv0/s;->q()I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->C0(I)V

    .line 161
    .line 162
    .line 163
    return p3
.end method

.method public static final synthetic H(Landroidx/compose/ui/platform/x;I)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->w0(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final H0(Lv0/s;Lg1/B;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv0/x;->h()Lv0/B;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Lv0/l;->n(Lv0/B;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p2, v0}, Lg1/B;->z0(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v1}, Lv0/x;->h()Lv0/B;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {p1, v0}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/lang/CharSequence;

    .line 34
    .line 35
    invoke-virtual {p2, p1}, Lg1/B;->D0(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public static final synthetic I(Landroidx/compose/ui/platform/x;Lg1/B;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/x;->r:Lg1/B;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic J(Landroidx/compose/ui/platform/x;Lg1/B;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/x;->s:Lg1/B;

    .line 2
    .line 3
    return-void
.end method

.method private final J0(Lv0/s;Lg1/B;)V
    .locals 0

    .line 1
    invoke-static {p1}, Landroidx/compose/ui/platform/y;->g(Lv0/s;)Ly0/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->P0(Ly0/d;)Landroid/text/SpannableString;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-virtual {p2, p1}, Lg1/B;->d1(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static final synthetic K(Landroidx/compose/ui/platform/x;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/x;->l:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method private final K0(LZ/g;)Landroid/graphics/Rect;
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {p1}, LZ/g;->e()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    float-to-int v1, v1

    .line 8
    invoke-virtual {p1}, LZ/g;->h()F

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    float-to-int v2, v2

    .line 13
    invoke-virtual {p1}, LZ/g;->f()F

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    float-to-int v3, v3

    .line 18
    invoke-virtual {p1}, LZ/g;->c()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    float-to-int p1, p1

    .line 23
    invoke-direct {v0, v1, v2, v3, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method private final L(ILg1/B;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    invoke-direct {v0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual {v4, v1}, Lq/n;->b(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Lv0/u;

    .line 18
    .line 19
    if-eqz v4, :cond_18

    .line 20
    .line 21
    invoke-virtual {v4}, Lv0/u;->b()Lv0/s;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    if-nez v4, :cond_0

    .line 26
    .line 27
    goto/16 :goto_7

    .line 28
    .line 29
    :cond_0
    invoke-direct {v0, v4}, Landroidx/compose/ui/platform/x;->c0(Lv0/s;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget-object v6, v0, Landroidx/compose/ui/platform/x;->I:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v2, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    const/4 v7, -0x1

    .line 40
    if-eqz v6, :cond_1

    .line 41
    .line 42
    iget-object v3, v0, Landroidx/compose/ui/platform/x;->G:Lq/D;

    .line 43
    .line 44
    invoke-virtual {v3, v1, v7}, Lq/j;->e(II)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eq v1, v7, :cond_18

    .line 49
    .line 50
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v3, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    iget-object v6, v0, Landroidx/compose/ui/platform/x;->J:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v2, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    if-eqz v6, :cond_2

    .line 65
    .line 66
    iget-object v3, v0, Landroidx/compose/ui/platform/x;->H:Lq/D;

    .line 67
    .line 68
    invoke-virtual {v3, v1, v7}, Lq/j;->e(II)I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eq v1, v7, :cond_18

    .line 73
    .line 74
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v3, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_2
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    sget-object v6, Lv0/k;->a:Lv0/k;

    .line 87
    .line 88
    invoke-virtual {v6}, Lv0/k;->i()Lv0/B;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    invoke-virtual {v1, v6}, Lv0/l;->n(Lv0/B;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    const/4 v6, 0x0

    .line 97
    if-eqz v1, :cond_9

    .line 98
    .line 99
    if-eqz v3, :cond_9

    .line 100
    .line 101
    const-string v1, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"

    .line 102
    .line 103
    invoke-static {v2, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_9

    .line 108
    .line 109
    const-string v1, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX"

    .line 110
    .line 111
    invoke-virtual {v3, v1, v7}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    const-string v8, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH"

    .line 116
    .line 117
    invoke-virtual {v3, v8, v7}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-lez v3, :cond_8

    .line 122
    .line 123
    if-ltz v1, :cond_8

    .line 124
    .line 125
    if-eqz v5, :cond_3

    .line 126
    .line 127
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    goto :goto_0

    .line 132
    :cond_3
    const v5, 0x7fffffff

    .line 133
    .line 134
    .line 135
    :goto_0
    if-lt v1, v5, :cond_4

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_4
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    invoke-static {v5}, Landroidx/compose/ui/platform/U0;->c(Lv0/l;)Ly0/N0;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    if-nez v5, :cond_5

    .line 147
    .line 148
    goto/16 :goto_7

    .line 149
    .line 150
    :cond_5
    new-instance v7, Ljava/util/ArrayList;

    .line 151
    .line 152
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 153
    .line 154
    .line 155
    move v8, v6

    .line 156
    :goto_1
    if-ge v8, v3, :cond_7

    .line 157
    .line 158
    add-int v9, v1, v8

    .line 159
    .line 160
    invoke-virtual {v5}, Ly0/N0;->k()Ly0/M0;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    invoke-virtual {v10}, Ly0/M0;->j()Ly0/d;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    invoke-virtual {v10}, Ly0/d;->length()I

    .line 169
    .line 170
    .line 171
    move-result v10

    .line 172
    if-lt v9, v10, :cond_6

    .line 173
    .line 174
    const/4 v9, 0x0

    .line 175
    invoke-interface {v7, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_6
    invoke-virtual {v5, v9}, Ly0/N0;->d(I)LZ/g;

    .line 180
    .line 181
    .line 182
    move-result-object v9

    .line 183
    invoke-direct {v0, v4, v9}, Landroidx/compose/ui/platform/x;->O0(Lv0/s;LZ/g;)Landroid/graphics/RectF;

    .line 184
    .line 185
    .line 186
    move-result-object v9

    .line 187
    invoke-interface {v7, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    :goto_2
    add-int/lit8 v8, v8, 0x1

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_7
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    new-array v3, v6, [Landroid/graphics/RectF;

    .line 198
    .line 199
    invoke-interface {v7, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    check-cast v3, [Landroid/os/Parcelable;

    .line 204
    .line 205
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :cond_8
    :goto_3
    const-string v1, "AccessibilityDelegate"

    .line 210
    .line 211
    const-string v2, "Invalid arguments for accessibility character locations"

    .line 212
    .line 213
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 214
    .line 215
    .line 216
    return-void

    .line 217
    :cond_9
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    sget-object v5, Lv0/x;->a:Lv0/x;

    .line 222
    .line 223
    invoke-virtual {v5}, Lv0/x;->F()Lv0/B;

    .line 224
    .line 225
    .line 226
    move-result-object v7

    .line 227
    invoke-virtual {v1, v7}, Lv0/l;->n(Lv0/B;)Z

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    if-eqz v1, :cond_a

    .line 232
    .line 233
    if-eqz v3, :cond_a

    .line 234
    .line 235
    const-string v1, "androidx.compose.ui.semantics.testTag"

    .line 236
    .line 237
    invoke-static {v2, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-eqz v1, :cond_a

    .line 242
    .line 243
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-virtual {v5}, Lv0/x;->F()Lv0/B;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    invoke-static {v1, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    check-cast v1, Ljava/lang/String;

    .line 256
    .line 257
    if-eqz v1, :cond_18

    .line 258
    .line 259
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    invoke-virtual {v3, v2, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 264
    .line 265
    .line 266
    return-void

    .line 267
    :cond_a
    const-string v1, "androidx.compose.ui.semantics.id"

    .line 268
    .line 269
    invoke-static {v2, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    if-eqz v1, :cond_b

    .line 274
    .line 275
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-virtual {v4}, Lv0/s;->q()I

    .line 280
    .line 281
    .line 282
    move-result v3

    .line 283
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 284
    .line 285
    .line 286
    return-void

    .line 287
    :cond_b
    const-string v1, "androidx.compose.ui.semantics.shapeType"

    .line 288
    .line 289
    invoke-static {v2, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v3

    .line 293
    const/4 v7, 0x2

    .line 294
    const-string v8, "androidx.compose.ui.semantics.shapeRegion"

    .line 295
    .line 296
    const-string v9, "androidx.compose.ui.semantics.shapeCorners"

    .line 297
    .line 298
    const-string v10, "androidx.compose.ui.semantics.shapeRect"

    .line 299
    .line 300
    if-eqz v3, :cond_f

    .line 301
    .line 302
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    invoke-virtual {v5}, Lv0/x;->D()Lv0/B;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    invoke-static {v2, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    check-cast v2, La0/x0;

    .line 315
    .line 316
    if-eqz v2, :cond_18

    .line 317
    .line 318
    invoke-direct {v0, v2, v4}, Landroidx/compose/ui/platform/x;->U(La0/x0;Lv0/s;)La0/k0;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    instance-of v3, v2, La0/k0$b;

    .line 323
    .line 324
    if-eqz v3, :cond_c

    .line 325
    .line 326
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    invoke-virtual {v3, v1, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 331
    .line 332
    .line 333
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    invoke-direct {v0, v2}, Landroidx/compose/ui/platform/x;->L0(La0/k0;)Landroid/graphics/Rect;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    invoke-virtual {v1, v10, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 342
    .line 343
    .line 344
    return-void

    .line 345
    :cond_c
    instance-of v3, v2, La0/k0$c;

    .line 346
    .line 347
    if-eqz v3, :cond_d

    .line 348
    .line 349
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    const/4 v4, 0x1

    .line 354
    invoke-virtual {v3, v1, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 355
    .line 356
    .line 357
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    invoke-direct {v0, v2}, Landroidx/compose/ui/platform/x;->L0(La0/k0;)Landroid/graphics/Rect;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    invoke-virtual {v1, v10, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 366
    .line 367
    .line 368
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
    invoke-direct {v0, v2}, Landroidx/compose/ui/platform/x;->M0(La0/k0;)[F

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    invoke-virtual {v1, v9, v2}, Landroid/os/Bundle;->putFloatArray(Ljava/lang/String;[F)V

    .line 377
    .line 378
    .line 379
    return-void

    .line 380
    :cond_d
    instance-of v3, v2, La0/k0$a;

    .line 381
    .line 382
    if-eqz v3, :cond_e

    .line 383
    .line 384
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 385
    .line 386
    .line 387
    move-result-object v3

    .line 388
    invoke-virtual {v3, v1, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 389
    .line 390
    .line 391
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    invoke-direct {v0, v2}, Landroidx/compose/ui/platform/x;->N0(La0/k0;)Landroid/graphics/Region;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    invoke-virtual {v1, v8, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 400
    .line 401
    .line 402
    return-void

    .line 403
    :cond_e
    new-instance v1, LMa/n;

    .line 404
    .line 405
    invoke-direct {v1}, LMa/n;-><init>()V

    .line 406
    .line 407
    .line 408
    throw v1

    .line 409
    :cond_f
    invoke-static {v2, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v1

    .line 413
    if-eqz v1, :cond_10

    .line 414
    .line 415
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    invoke-virtual {v5}, Lv0/x;->D()Lv0/B;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    check-cast v1, La0/x0;

    .line 428
    .line 429
    if-eqz v1, :cond_18

    .line 430
    .line 431
    invoke-direct {v0, v1, v4}, Landroidx/compose/ui/platform/x;->U(La0/x0;Lv0/s;)La0/k0;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->L0(La0/k0;)Landroid/graphics/Rect;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    if-eqz v1, :cond_18

    .line 440
    .line 441
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 442
    .line 443
    .line 444
    move-result-object v2

    .line 445
    invoke-virtual {v2, v10, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 446
    .line 447
    .line 448
    return-void

    .line 449
    :cond_10
    invoke-static {v2, v9}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    move-result v1

    .line 453
    if-eqz v1, :cond_11

    .line 454
    .line 455
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    invoke-virtual {v5}, Lv0/x;->D()Lv0/B;

    .line 460
    .line 461
    .line 462
    move-result-object v2

    .line 463
    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    check-cast v1, La0/x0;

    .line 468
    .line 469
    if-eqz v1, :cond_18

    .line 470
    .line 471
    invoke-direct {v0, v1, v4}, Landroidx/compose/ui/platform/x;->U(La0/x0;Lv0/s;)La0/k0;

    .line 472
    .line 473
    .line 474
    move-result-object v1

    .line 475
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->M0(La0/k0;)[F

    .line 476
    .line 477
    .line 478
    move-result-object v1

    .line 479
    if-eqz v1, :cond_18

    .line 480
    .line 481
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    invoke-virtual {v2, v9, v1}, Landroid/os/Bundle;->putFloatArray(Ljava/lang/String;[F)V

    .line 486
    .line 487
    .line 488
    return-void

    .line 489
    :cond_11
    invoke-static {v2, v8}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    move-result v1

    .line 493
    if-eqz v1, :cond_12

    .line 494
    .line 495
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    .line 496
    .line 497
    .line 498
    move-result-object v1

    .line 499
    invoke-virtual {v5}, Lv0/x;->D()Lv0/B;

    .line 500
    .line 501
    .line 502
    move-result-object v2

    .line 503
    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    check-cast v1, La0/x0;

    .line 508
    .line 509
    if-eqz v1, :cond_18

    .line 510
    .line 511
    invoke-direct {v0, v1, v4}, Landroidx/compose/ui/platform/x;->U(La0/x0;Lv0/s;)La0/k0;

    .line 512
    .line 513
    .line 514
    move-result-object v1

    .line 515
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->N0(La0/k0;)Landroid/graphics/Region;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    if-eqz v1, :cond_18

    .line 520
    .line 521
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 522
    .line 523
    .line 524
    move-result-object v2

    .line 525
    invoke-virtual {v2, v8, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 526
    .line 527
    .line 528
    return-void

    .line 529
    :cond_12
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    .line 530
    .line 531
    .line 532
    move-result-object v1

    .line 533
    invoke-virtual {v1}, Lv0/l;->r()Lq/b0;

    .line 534
    .line 535
    .line 536
    move-result-object v1

    .line 537
    if-eqz v1, :cond_18

    .line 538
    .line 539
    iget-object v3, v1, Lq/b0;->b:[Ljava/lang/Object;

    .line 540
    .line 541
    iget-object v1, v1, Lq/b0;->a:[J

    .line 542
    .line 543
    array-length v5, v1

    .line 544
    sub-int/2addr v5, v7

    .line 545
    if-ltz v5, :cond_18

    .line 546
    .line 547
    move v7, v6

    .line 548
    :goto_4
    aget-wide v8, v1, v7

    .line 549
    .line 550
    not-long v10, v8

    .line 551
    const/4 v12, 0x7

    .line 552
    shl-long/2addr v10, v12

    .line 553
    and-long/2addr v10, v8

    .line 554
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    and-long/2addr v10, v12

    .line 560
    cmp-long v10, v10, v12

    .line 561
    .line 562
    if-eqz v10, :cond_17

    .line 563
    .line 564
    sub-int v10, v7, v5

    .line 565
    .line 566
    not-int v10, v10

    .line 567
    ushr-int/lit8 v10, v10, 0x1f

    .line 568
    .line 569
    const/16 v11, 0x8

    .line 570
    .line 571
    rsub-int/lit8 v10, v10, 0x8

    .line 572
    .line 573
    move v12, v6

    .line 574
    :goto_5
    if-ge v12, v10, :cond_16

    .line 575
    .line 576
    const-wide/16 v13, 0xff

    .line 577
    .line 578
    and-long/2addr v13, v8

    .line 579
    const-wide/16 v15, 0x80

    .line 580
    .line 581
    cmp-long v13, v13, v15

    .line 582
    .line 583
    if-gez v13, :cond_15

    .line 584
    .line 585
    shl-int/lit8 v13, v7, 0x3

    .line 586
    .line 587
    add-int/2addr v13, v12

    .line 588
    aget-object v13, v3, v13

    .line 589
    .line 590
    check-cast v13, Lv0/B;

    .line 591
    .line 592
    invoke-virtual {v13}, Lv0/B;->a()Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v14

    .line 596
    invoke-static {v14, v2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 597
    .line 598
    .line 599
    move-result v15

    .line 600
    if-eqz v15, :cond_15

    .line 601
    .line 602
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    .line 603
    .line 604
    .line 605
    move-result-object v15

    .line 606
    invoke-static {v15, v13}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v13

    .line 610
    instance-of v15, v13, Ljava/io/Serializable;

    .line 611
    .line 612
    if-eqz v15, :cond_13

    .line 613
    .line 614
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 615
    .line 616
    .line 617
    move-result-object v15

    .line 618
    check-cast v13, Ljava/io/Serializable;

    .line 619
    .line 620
    invoke-virtual {v15, v14, v13}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 621
    .line 622
    .line 623
    goto :goto_6

    .line 624
    :cond_13
    instance-of v15, v13, Landroid/os/Parcelable;

    .line 625
    .line 626
    if-eqz v15, :cond_14

    .line 627
    .line 628
    invoke-virtual/range {p2 .. p2}, Lg1/B;->w()Landroid/os/Bundle;

    .line 629
    .line 630
    .line 631
    move-result-object v15

    .line 632
    check-cast v13, Landroid/os/Parcelable;

    .line 633
    .line 634
    invoke-virtual {v15, v14, v13}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 635
    .line 636
    .line 637
    goto :goto_6

    .line 638
    :cond_14
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 639
    .line 640
    const-string v2, "Accessibility extra values must be either Serializable or Parcelable."

    .line 641
    .line 642
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 643
    .line 644
    .line 645
    throw v1

    .line 646
    :cond_15
    :goto_6
    shr-long/2addr v8, v11

    .line 647
    add-int/lit8 v12, v12, 0x1

    .line 648
    .line 649
    goto :goto_5

    .line 650
    :cond_16
    if-ne v10, v11, :cond_18

    .line 651
    .line 652
    :cond_17
    if-eq v7, v5, :cond_18

    .line 653
    .line 654
    add-int/lit8 v7, v7, 0x1

    .line 655
    .line 656
    goto :goto_4

    .line 657
    :cond_18
    :goto_7
    return-void
.end method

.method private final L0(La0/k0;)Landroid/graphics/Rect;
    .locals 1

    .line 1
    instance-of v0, p1, La0/k0$b;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p1, La0/k0$c;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1

    .line 12
    :cond_1
    :goto_0
    invoke-virtual {p1}, La0/k0;->a()LZ/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->K0(LZ/g;)Landroid/graphics/Rect;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method private final M(Lv0/u;)Landroid/graphics/Rect;
    .locals 11

    .line 1
    invoke-virtual {p1}, Lv0/u;->a()LK0/p;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 6
    .line 7
    invoke-virtual {p1}, LK0/p;->f()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    int-to-float v1, v1

    .line 12
    invoke-virtual {p1}, LK0/p;->h()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    int-to-float v2, v2

    .line 17
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    int-to-long v3, v1

    .line 22
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    int-to-long v1, v1

    .line 27
    const/16 v5, 0x20

    .line 28
    .line 29
    shl-long/2addr v3, v5

    .line 30
    const-wide v6, 0xffffffffL

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr v1, v6

    .line 36
    or-long/2addr v1, v3

    .line 37
    invoke-static {v1, v2}, LZ/e;->e(J)J

    .line 38
    .line 39
    .line 40
    move-result-wide v1

    .line 41
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/AndroidComposeView;->z(J)J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    iget-object v2, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 46
    .line 47
    invoke-virtual {p1}, LK0/p;->g()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    int-to-float v3, v3

    .line 52
    invoke-virtual {p1}, LK0/p;->d()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    int-to-float p1, p1

    .line 57
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    int-to-long v3, v3

    .line 62
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    int-to-long v8, p1

    .line 67
    shl-long/2addr v3, v5

    .line 68
    and-long/2addr v8, v6

    .line 69
    or-long/2addr v3, v8

    .line 70
    invoke-static {v3, v4}, LZ/e;->e(J)J

    .line 71
    .line 72
    .line 73
    move-result-wide v3

    .line 74
    invoke-virtual {v2, v3, v4}, Landroidx/compose/ui/platform/AndroidComposeView;->z(J)J

    .line 75
    .line 76
    .line 77
    move-result-wide v2

    .line 78
    new-instance p1, Landroid/graphics/Rect;

    .line 79
    .line 80
    shr-long v8, v0, v5

    .line 81
    .line 82
    long-to-int v4, v8

    .line 83
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    shr-long v9, v2, v5

    .line 88
    .line 89
    long-to-int v5, v9

    .line 90
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    invoke-static {v8, v9}, Ljava/lang/Math;->min(FF)F

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    float-to-double v8, v8

    .line 99
    invoke-static {v8, v9}, Ljava/lang/Math;->floor(D)D

    .line 100
    .line 101
    .line 102
    move-result-wide v8

    .line 103
    double-to-float v8, v8

    .line 104
    float-to-int v8, v8

    .line 105
    and-long/2addr v0, v6

    .line 106
    long-to-int v0, v0

    .line 107
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    and-long/2addr v2, v6

    .line 112
    long-to-int v2, v2

    .line 113
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    float-to-double v6, v1

    .line 122
    invoke-static {v6, v7}, Ljava/lang/Math;->floor(D)D

    .line 123
    .line 124
    .line 125
    move-result-wide v6

    .line 126
    double-to-float v1, v6

    .line 127
    float-to-int v1, v1

    .line 128
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    float-to-double v3, v3

    .line 141
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 142
    .line 143
    .line 144
    move-result-wide v3

    .line 145
    double-to-float v3, v3

    .line 146
    float-to-int v3, v3

    .line 147
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    float-to-double v4, v0

    .line 160
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 161
    .line 162
    .line 163
    move-result-wide v4

    .line 164
    double-to-float v0, v4

    .line 165
    float-to-int v0, v0

    .line 166
    invoke-direct {p1, v8, v1, v3, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 167
    .line 168
    .line 169
    return-object p1
.end method

.method private final M0(La0/k0;)[F
    .locals 6

    .line 1
    instance-of v0, p1, La0/k0$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    new-array v0, v0, [F

    .line 8
    .line 9
    check-cast p1, La0/k0$c;

    .line 10
    .line 11
    invoke-virtual {p1}, La0/k0$c;->b()LZ/i;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, LZ/i;->h()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    const/16 v3, 0x20

    .line 20
    .line 21
    shr-long/2addr v1, v3

    .line 22
    long-to-int v1, v1

    .line 23
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    aput v1, v0, v2

    .line 29
    .line 30
    invoke-virtual {p1}, La0/k0$c;->b()LZ/i;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, LZ/i;->h()J

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    const-wide v4, 0xffffffffL

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    and-long/2addr v1, v4

    .line 44
    long-to-int v1, v1

    .line 45
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    const/4 v2, 0x1

    .line 50
    aput v1, v0, v2

    .line 51
    .line 52
    invoke-virtual {p1}, La0/k0$c;->b()LZ/i;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, LZ/i;->i()J

    .line 57
    .line 58
    .line 59
    move-result-wide v1

    .line 60
    shr-long/2addr v1, v3

    .line 61
    long-to-int v1, v1

    .line 62
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    const/4 v2, 0x2

    .line 67
    aput v1, v0, v2

    .line 68
    .line 69
    invoke-virtual {p1}, La0/k0$c;->b()LZ/i;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, LZ/i;->i()J

    .line 74
    .line 75
    .line 76
    move-result-wide v1

    .line 77
    and-long/2addr v1, v4

    .line 78
    long-to-int v1, v1

    .line 79
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    const/4 v2, 0x3

    .line 84
    aput v1, v0, v2

    .line 85
    .line 86
    invoke-virtual {p1}, La0/k0$c;->b()LZ/i;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1}, LZ/i;->c()J

    .line 91
    .line 92
    .line 93
    move-result-wide v1

    .line 94
    shr-long/2addr v1, v3

    .line 95
    long-to-int v1, v1

    .line 96
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    const/4 v2, 0x4

    .line 101
    aput v1, v0, v2

    .line 102
    .line 103
    invoke-virtual {p1}, La0/k0$c;->b()LZ/i;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v1}, LZ/i;->c()J

    .line 108
    .line 109
    .line 110
    move-result-wide v1

    .line 111
    and-long/2addr v1, v4

    .line 112
    long-to-int v1, v1

    .line 113
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    const/4 v2, 0x5

    .line 118
    aput v1, v0, v2

    .line 119
    .line 120
    invoke-virtual {p1}, La0/k0$c;->b()LZ/i;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1}, LZ/i;->b()J

    .line 125
    .line 126
    .line 127
    move-result-wide v1

    .line 128
    shr-long/2addr v1, v3

    .line 129
    long-to-int v1, v1

    .line 130
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    const/4 v2, 0x6

    .line 135
    aput v1, v0, v2

    .line 136
    .line 137
    invoke-virtual {p1}, La0/k0$c;->b()LZ/i;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, LZ/i;->b()J

    .line 142
    .line 143
    .line 144
    move-result-wide v1

    .line 145
    and-long/2addr v1, v4

    .line 146
    long-to-int p1, v1

    .line 147
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    const/4 v1, 0x7

    .line 152
    aput p1, v0, v1

    .line 153
    .line 154
    return-object v0

    .line 155
    :cond_0
    const/4 p1, 0x0

    .line 156
    return-object p1
.end method

.method private final N0(La0/k0;)Landroid/graphics/Region;
    .locals 3

    .line 1
    instance-of v0, p1, La0/k0$a;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Landroid/graphics/Region;

    .line 6
    .line 7
    check-cast p1, La0/k0$a;

    .line 8
    .line 9
    invoke-virtual {p1}, La0/k0$a;->a()LZ/g;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {p0, v1}, Landroidx/compose/ui/platform/x;->K0(LZ/g;)Landroid/graphics/Rect;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Landroid/graphics/Region;-><init>(Landroid/graphics/Rect;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Landroid/graphics/Region;

    .line 21
    .line 22
    invoke-direct {v1}, Landroid/graphics/Region;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, La0/k0$a;->b()La0/o0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    instance-of v2, p1, La0/L;

    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    check-cast p1, La0/L;

    .line 34
    .line 35
    invoke-virtual {p1}, La0/L;->j()Landroid/graphics/Path;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v1, p1, v0}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 40
    .line 41
    .line 42
    return-object v1

    .line 43
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 44
    .line 45
    const-string v0, "Unable to obtain android.graphics.Path"

    .line 46
    .line 47
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1

    .line 51
    :cond_1
    const/4 p1, 0x0

    .line 52
    return-object p1
.end method

.method private final O0(Lv0/s;LZ/g;)Landroid/graphics/RectF;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Lv0/s;->u()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    invoke-virtual {p2, v1, v2}, LZ/g;->n(J)LZ/g;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1}, Lv0/s;->k()LZ/g;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p2, p1}, LZ/g;->l(LZ/g;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p2, p1}, LZ/g;->j(LZ/g;)LZ/g;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object p1, v0

    .line 29
    :goto_0
    if-eqz p1, :cond_2

    .line 30
    .line 31
    iget-object p2, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 32
    .line 33
    invoke-virtual {p1}, LZ/g;->e()F

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {p1}, LZ/g;->h()F

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    int-to-long v2, v0

    .line 46
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    int-to-long v0, v0

    .line 51
    const/16 v4, 0x20

    .line 52
    .line 53
    shl-long/2addr v2, v4

    .line 54
    const-wide v5, 0xffffffffL

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    and-long/2addr v0, v5

    .line 60
    or-long/2addr v0, v2

    .line 61
    invoke-static {v0, v1}, LZ/e;->e(J)J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    invoke-virtual {p2, v0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->z(J)J

    .line 66
    .line 67
    .line 68
    move-result-wide v0

    .line 69
    iget-object p2, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 70
    .line 71
    invoke-virtual {p1}, LZ/g;->f()F

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    invoke-virtual {p1}, LZ/g;->c()F

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    int-to-long v2, v2

    .line 84
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    int-to-long v7, p1

    .line 89
    shl-long/2addr v2, v4

    .line 90
    and-long/2addr v7, v5

    .line 91
    or-long/2addr v2, v7

    .line 92
    invoke-static {v2, v3}, LZ/e;->e(J)J

    .line 93
    .line 94
    .line 95
    move-result-wide v2

    .line 96
    invoke-virtual {p2, v2, v3}, Landroidx/compose/ui/platform/AndroidComposeView;->z(J)J

    .line 97
    .line 98
    .line 99
    move-result-wide p1

    .line 100
    new-instance v2, Landroid/graphics/RectF;

    .line 101
    .line 102
    shr-long v7, v0, v4

    .line 103
    .line 104
    long-to-int v3, v7

    .line 105
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    shr-long v8, p1, v4

    .line 110
    .line 111
    long-to-int v4, v8

    .line 112
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    invoke-static {v7, v8}, Ljava/lang/Math;->min(FF)F

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    and-long/2addr v0, v5

    .line 121
    long-to-int v0, v0

    .line 122
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    and-long/2addr p1, v5

    .line 127
    long-to-int p1, p1

    .line 128
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 129
    .line 130
    .line 131
    move-result p2

    .line 132
    invoke-static {v1, p2}, Ljava/lang/Math;->min(FF)F

    .line 133
    .line 134
    .line 135
    move-result p2

    .line 136
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    invoke-direct {v2, v7, p2, v1, p1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 161
    .line 162
    .line 163
    return-object v2

    .line 164
    :cond_2
    return-object v0
.end method

.method private final P(Lq/n;ZIJ)Z
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-wide/from16 v2, p4

    .line 6
    .line 7
    sget-object v4, LZ/e;->b:LZ/e$a;

    .line 8
    .line 9
    invoke-virtual {v4}, LZ/e$a;->b()J

    .line 10
    .line 11
    .line 12
    move-result-wide v4

    .line 13
    invoke-static {v2, v3, v4, v5}, LZ/e;->j(JJ)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    const/4 v5, 0x0

    .line 18
    if-nez v4, :cond_7

    .line 19
    .line 20
    const-wide v6, 0x7fffffff7fffffffL

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    and-long/2addr v6, v2

    .line 26
    const-wide v8, 0x7fffff007fffffL

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    add-long/2addr v6, v8

    .line 32
    const-wide v8, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    and-long/2addr v6, v8

    .line 38
    const-wide/16 v8, 0x0

    .line 39
    .line 40
    cmp-long v4, v6, v8

    .line 41
    .line 42
    if-nez v4, :cond_7

    .line 43
    .line 44
    const/4 v4, 0x1

    .line 45
    if-ne v1, v4, :cond_0

    .line 46
    .line 47
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 48
    .line 49
    invoke-virtual {v1}, Lv0/x;->L()Lv0/B;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    if-nez v1, :cond_6

    .line 55
    .line 56
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 57
    .line 58
    invoke-virtual {v1}, Lv0/x;->l()Lv0/B;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :goto_0
    iget-object v4, v0, Lq/n;->c:[Ljava/lang/Object;

    .line 63
    .line 64
    iget-object v0, v0, Lq/n;->a:[J

    .line 65
    .line 66
    array-length v6, v0

    .line 67
    add-int/lit8 v6, v6, -0x2

    .line 68
    .line 69
    if-ltz v6, :cond_5

    .line 70
    .line 71
    move v7, v5

    .line 72
    :goto_1
    aget-wide v8, v0, v7

    .line 73
    .line 74
    not-long v10, v8

    .line 75
    const/4 v12, 0x7

    .line 76
    shl-long/2addr v10, v12

    .line 77
    and-long/2addr v10, v8

    .line 78
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    and-long/2addr v10, v12

    .line 84
    cmp-long v10, v10, v12

    .line 85
    .line 86
    if-eqz v10, :cond_4

    .line 87
    .line 88
    sub-int v10, v7, v6

    .line 89
    .line 90
    not-int v10, v10

    .line 91
    ushr-int/lit8 v10, v10, 0x1f

    .line 92
    .line 93
    const/16 v11, 0x8

    .line 94
    .line 95
    rsub-int/lit8 v10, v10, 0x8

    .line 96
    .line 97
    move v12, v5

    .line 98
    :goto_2
    if-ge v12, v10, :cond_3

    .line 99
    .line 100
    const-wide/16 v13, 0xff

    .line 101
    .line 102
    and-long/2addr v13, v8

    .line 103
    const-wide/16 v15, 0x80

    .line 104
    .line 105
    cmp-long v13, v13, v15

    .line 106
    .line 107
    if-gez v13, :cond_2

    .line 108
    .line 109
    shl-int/lit8 v13, v7, 0x3

    .line 110
    .line 111
    add-int/2addr v13, v12

    .line 112
    aget-object v13, v4, v13

    .line 113
    .line 114
    check-cast v13, Lv0/u;

    .line 115
    .line 116
    invoke-virtual {v13}, Lv0/u;->a()LK0/p;

    .line 117
    .line 118
    .line 119
    move-result-object v14

    .line 120
    invoke-static {v14}, LK0/q;->b(LK0/p;)LZ/g;

    .line 121
    .line 122
    .line 123
    move-result-object v14

    .line 124
    invoke-virtual {v14, v2, v3}, LZ/g;->b(J)Z

    .line 125
    .line 126
    .line 127
    move-result v14

    .line 128
    if-nez v14, :cond_1

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_1
    invoke-virtual {v13}, Lv0/u;->b()Lv0/s;

    .line 132
    .line 133
    .line 134
    move-result-object v13

    .line 135
    invoke-virtual {v13}, Lv0/s;->y()Lv0/l;

    .line 136
    .line 137
    .line 138
    move-result-object v13

    .line 139
    invoke-static {v13, v1}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v13

    .line 143
    invoke-static {v13}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_2
    :goto_3
    shr-long/2addr v8, v11

    .line 147
    add-int/lit8 v12, v12, 0x1

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_3
    if-ne v10, v11, :cond_5

    .line 151
    .line 152
    :cond_4
    if-eq v7, v6, :cond_5

    .line 153
    .line 154
    add-int/lit8 v7, v7, 0x1

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_5
    return v5

    .line 158
    :cond_6
    new-instance v0, LMa/n;

    .line 159
    .line 160
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 161
    .line 162
    .line 163
    throw v0

    .line 164
    :cond_7
    return v5
.end method

.method private final P0(Ly0/d;)Landroid/text/SpannableString;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFontFamilyResolver()LB0/h$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->getDensity()LK0/d;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Landroidx/compose/ui/platform/x;->K:LF0/u;

    .line 14
    .line 15
    invoke-static {p1, v1, v0, v2}, LF0/a;->b(Ly0/d;LK0/d;LB0/h$b;LF0/u;)Landroid/text/SpannableString;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const v0, 0x186a0

    .line 20
    .line 21
    .line 22
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/platform/x;->S0(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Landroid/text/SpannableString;

    .line 27
    .line 28
    return-object p1
.end method

.method private final Q()V
    .locals 2

    .line 1
    const-string v0, "sendAccessibilitySemanticsStructureChangeEvents"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/ui/platform/x;->j0()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()Lv0/v;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lv0/v;->d()Lv0/s;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->M:Landroidx/compose/ui/platform/T0;

    .line 23
    .line 24
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/platform/x;->x0(Lv0/s;Landroidx/compose/ui/platform/T0;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    sget-object v0, LMa/D;->a:LMa/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 33
    .line 34
    .line 35
    const-string v0, "sendSemanticsPropertyChangeEvents"

    .line 36
    .line 37
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :try_start_1
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/x;->D0(Lq/n;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 45
    .line 46
    .line 47
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 48
    .line 49
    .line 50
    const-string v0, "updateSemanticsNodesCopyAndPanes"

    .line 51
    .line 52
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :try_start_2
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->U0()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    .line 57
    .line 58
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :catchall_1
    move-exception v0

    .line 63
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 64
    .line 65
    .line 66
    throw v0

    .line 67
    :catchall_2
    move-exception v0

    .line 68
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 69
    .line 70
    .line 71
    throw v0

    .line 72
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 73
    .line 74
    .line 75
    throw v0
.end method

.method private static final Q0(Landroidx/compose/ui/platform/x;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/compose/ui/platform/x;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityManager;->getEnabledAccessibilityServiceList(I)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/compose/ui/platform/x;->l:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method

.method private final R(I)Z
    .locals 8

    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->h0(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/high16 v0, -0x80000000

    .line 8
    .line 9
    iput v0, p0, Landroidx/compose/ui/platform/x;->p:I

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->r:Lg1/B;

    .line 13
    .line 14
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 17
    .line 18
    .line 19
    const/16 v6, 0xc

    .line 20
    .line 21
    const/4 v7, 0x0

    .line 22
    const/high16 v3, 0x10000

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    move-object v1, p0

    .line 27
    move v2, p1

    .line 28
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method private final R0(Lv0/s;IZZ)Z
    .locals 11

    .line 1
    invoke-virtual {p1}, Lv0/s;->q()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->z:Ljava/lang/Integer;

    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    :goto_0
    iput v2, p0, Landroidx/compose/ui/platform/x;->y:I

    .line 18
    .line 19
    invoke-virtual {p1}, Lv0/s;->q()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->z:Ljava/lang/Integer;

    .line 28
    .line 29
    :cond_1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->c0(Lv0/s;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    if-eqz v0, :cond_e

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    goto/16 :goto_8

    .line 43
    .line 44
    :cond_2
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/platform/x;->d0(Lv0/s;I)Landroidx/compose/ui/platform/g;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    if-nez v3, :cond_3

    .line 49
    .line 50
    return v1

    .line 51
    :cond_3
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->Z(Lv0/s;)I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-ne v4, v2, :cond_5

    .line 56
    .line 57
    if-eqz p3, :cond_4

    .line 58
    .line 59
    move v4, v1

    .line 60
    goto :goto_1

    .line 61
    :cond_4
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    move v4, v0

    .line 66
    :cond_5
    :goto_1
    if-eqz p3, :cond_6

    .line 67
    .line 68
    invoke-interface {v3, v4}, Landroidx/compose/ui/platform/g;->a(I)[I

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    goto :goto_2

    .line 73
    :cond_6
    invoke-interface {v3, v4}, Landroidx/compose/ui/platform/g;->b(I)[I

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :goto_2
    if-nez v0, :cond_7

    .line 78
    .line 79
    return v1

    .line 80
    :cond_7
    aget v7, v0, v1

    .line 81
    .line 82
    const/4 v1, 0x1

    .line 83
    aget v8, v0, v1

    .line 84
    .line 85
    if-eqz p4, :cond_b

    .line 86
    .line 87
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->i0(Lv0/s;)Z

    .line 88
    .line 89
    .line 90
    move-result p4

    .line 91
    if-eqz p4, :cond_b

    .line 92
    .line 93
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->a0(Lv0/s;)I

    .line 94
    .line 95
    .line 96
    move-result p4

    .line 97
    if-ne p4, v2, :cond_9

    .line 98
    .line 99
    if-eqz p3, :cond_8

    .line 100
    .line 101
    move p4, v7

    .line 102
    goto :goto_3

    .line 103
    :cond_8
    move p4, v8

    .line 104
    :cond_9
    :goto_3
    if-eqz p3, :cond_a

    .line 105
    .line 106
    move v0, v8

    .line 107
    goto :goto_5

    .line 108
    :cond_a
    move v0, v7

    .line 109
    goto :goto_5

    .line 110
    :cond_b
    if-eqz p3, :cond_c

    .line 111
    .line 112
    move p4, v8

    .line 113
    goto :goto_4

    .line 114
    :cond_c
    move p4, v7

    .line 115
    :goto_4
    move v0, p4

    .line 116
    :goto_5
    if-eqz p3, :cond_d

    .line 117
    .line 118
    const/16 p3, 0x100

    .line 119
    .line 120
    :goto_6
    move v5, p3

    .line 121
    goto :goto_7

    .line 122
    :cond_d
    const/16 p3, 0x200

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :goto_7
    new-instance v3, Landroidx/compose/ui/platform/x$f;

    .line 126
    .line 127
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 128
    .line 129
    .line 130
    move-result-wide v9

    .line 131
    move-object v4, p1

    .line 132
    move v6, p2

    .line 133
    invoke-direct/range {v3 .. v10}, Landroidx/compose/ui/platform/x$f;-><init>(Lv0/s;IIIIJ)V

    .line 134
    .line 135
    .line 136
    iput-object v3, p0, Landroidx/compose/ui/platform/x;->D:Landroidx/compose/ui/platform/x$f;

    .line 137
    .line 138
    invoke-direct {p0, v4, p4, v0, v1}, Landroidx/compose/ui/platform/x;->G0(Lv0/s;IIZ)Z

    .line 139
    .line 140
    .line 141
    :cond_e
    :goto_8
    return v1
.end method

.method private final S(II)Landroid/view/accessibility/AccessibilityEvent;
    .locals 3

    .line 1
    invoke-static {p2}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityRecord;->setEnabled(Z)V

    .line 7
    .line 8
    .line 9
    const-string v0, "android.view.View"

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityEvent;->setPackageName(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 28
    .line 29
    invoke-virtual {p2, v0, p1}, Landroid/view/accessibility/AccessibilityRecord;->setSource(Landroid/view/View;I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/compose/ui/platform/x;->j0()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, p1}, Lq/n;->b(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lv0/u;

    .line 47
    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    invoke-virtual {p1}, Lv0/u;->b()Lv0/s;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lv0/s;->y()Lv0/l;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 59
    .line 60
    invoke-virtual {v1}, Lv0/x;->y()Lv0/B;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v0, v2}, Lv0/l;->n(Lv0/B;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityRecord;->setPassword(Z)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Lv0/u;->b()Lv0/s;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {v1}, Lv0/x;->r()Lv0/B;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {p1, v0}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-static {p2, p1}, Lg1/b;->b(Landroid/view/accessibility/AccessibilityEvent;Z)V

    .line 94
    .line 95
    .line 96
    :cond_0
    return-object p2
.end method

.method private final S0(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    if-lez p2, :cond_4

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-gt v0, p2, :cond_1

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_1
    add-int/lit8 v0, p2, -0x1

    .line 20
    .line 21
    invoke-interface {p1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-static {v1}, Ljava/lang/Character;->isHighSurrogate(C)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-interface {p1, p2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-static {v1}, Ljava/lang/Character;->isLowSurrogate(C)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    move p2, v0

    .line 42
    :cond_2
    const/4 v0, 0x0

    .line 43
    invoke-interface {p1, v0, p2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-string p2, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize"

    .line 48
    .line 49
    invoke-static {p1, p2}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    :goto_0
    return-object p1

    .line 53
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 54
    .line 55
    const-string p2, "size should be greater than 0"

    .line 56
    .line 57
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p1
.end method

.method private final T(I)Lg1/B;
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getViewTreeOwners()Landroidx/compose/ui/platform/AndroidComposeView$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView$b;->a()Landroidx/lifecycle/r;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, Landroidx/lifecycle/r;->y()Landroidx/lifecycle/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/lifecycle/k;->b()Landroidx/lifecycle/k$b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v0, v1

    .line 28
    :goto_0
    sget-object v2, Landroidx/lifecycle/k$b;->q:Landroidx/lifecycle/k$b;

    .line 29
    .line 30
    if-ne v0, v2, :cond_1

    .line 31
    .line 32
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->X()Lg1/B;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1

    .line 37
    :cond_1
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, p1}, Lq/n;->b(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lv0/u;

    .line 46
    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->X()Lg1/B;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_2
    invoke-virtual {v0}, Lv0/u;->b()Lv0/s;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2}, Lv0/s;->p()Lv0/l;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    sget-object v4, Lv0/x;->a:Lv0/x;

    .line 63
    .line 64
    invoke-virtual {v4}, Lv0/x;->r()Lv0/B;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-static {v3, v4}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 73
    .line 74
    invoke-static {v3, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_3

    .line 79
    .line 80
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->k0()Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-nez v4, :cond_3

    .line 85
    .line 86
    return-object v1

    .line 87
    :cond_3
    invoke-static {}, Lg1/B;->f0()Lg1/B;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-virtual {v4, v3}, Lg1/B;->m0(Z)V

    .line 92
    .line 93
    .line 94
    const/4 v3, -0x1

    .line 95
    if-ne p1, v3, :cond_5

    .line 96
    .line 97
    iget-object v3, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 98
    .line 99
    invoke-virtual {v3}, Landroid/view/View;->getParentForAccessibility()Landroid/view/ViewParent;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    instance-of v5, v3, Landroid/view/View;

    .line 104
    .line 105
    if-eqz v5, :cond_4

    .line 106
    .line 107
    move-object v1, v3

    .line 108
    check-cast v1, Landroid/view/View;

    .line 109
    .line 110
    :cond_4
    invoke-virtual {v4, v1}, Lg1/B;->R0(Landroid/view/View;)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_5
    invoke-virtual {v2}, Lv0/s;->t()Lv0/s;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    if-eqz v5, :cond_6

    .line 119
    .line 120
    invoke-virtual {v5}, Lv0/s;->q()I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    :cond_6
    if-eqz v1, :cond_8

    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    iget-object v5, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 135
    .line 136
    invoke-virtual {v5}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()Lv0/v;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-virtual {v5}, Lv0/v;->d()Lv0/s;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    invoke-virtual {v5}, Lv0/s;->q()I

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-ne v1, v5, :cond_7

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_7
    move v3, v1

    .line 152
    :goto_1
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 153
    .line 154
    invoke-virtual {v4, v1, v3}, Lg1/B;->S0(Landroid/view/View;I)V

    .line 155
    .line 156
    .line 157
    :goto_2
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 158
    .line 159
    invoke-virtual {v4, v1, p1}, Lg1/B;->b1(Landroid/view/View;I)V

    .line 160
    .line 161
    .line 162
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/x;->M(Lv0/u;)Landroid/graphics/Rect;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {v4, v0}, Lg1/B;->r0(Landroid/graphics/Rect;)V

    .line 167
    .line 168
    .line 169
    invoke-direct {p0, p1, v4, v2}, Landroidx/compose/ui/platform/x;->r0(ILg1/B;Lv0/s;)V

    .line 170
    .line 171
    .line 172
    return-object v4

    .line 173
    :cond_8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 176
    .line 177
    .line 178
    const-string v1, "semanticsNode "

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string p1, " has null parent"

    .line 187
    .line 188
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-static {p1}, Ll0/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 196
    .line 197
    .line 198
    new-instance p1, LMa/g;

    .line 199
    .line 200
    invoke-direct {p1}, LMa/g;-><init>()V

    .line 201
    .line 202
    .line 203
    throw p1
.end method

.method private final T0(I)V
    .locals 9

    .line 1
    iget v1, p0, Landroidx/compose/ui/platform/x;->e:I

    .line 2
    .line 3
    if-ne v1, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/compose/ui/platform/x;->e:I

    .line 7
    .line 8
    const/16 v7, 0xc

    .line 9
    .line 10
    const/4 v8, 0x0

    .line 11
    const/16 v4, 0x80

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v2, p0

    .line 16
    move v3, p1

    .line 17
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    const/16 v5, 0xc

    .line 21
    .line 22
    const/16 v2, 0x100

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    move-object v0, p0

    .line 27
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private final U(La0/x0;Lv0/s;)La0/k0;
    .locals 3

    .line 1
    invoke-virtual {p2}, Lv0/s;->w()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, LK0/s;->c(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p2}, Lv0/s;->r()Lm0/m;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-interface {p2}, Lm0/m;->getLayoutDirection()LK0/t;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    iget-object v2, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 18
    .line 19
    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getDensity()LK0/d;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {p1, v0, v1, p2, v2}, La0/x0;->a(JLK0/t;LK0/d;)La0/k0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method private final U0()V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lq/G;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    invoke-direct {v1, v2, v3, v4}, Lq/G;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    .line 10
    .line 11
    iget-object v3, v0, Landroidx/compose/ui/platform/x;->F:Lq/G;

    .line 12
    .line 13
    iget-object v5, v3, Lq/p;->b:[I

    .line 14
    .line 15
    iget-object v3, v3, Lq/p;->a:[J

    .line 16
    .line 17
    array-length v6, v3

    .line 18
    add-int/lit8 v6, v6, -0x2

    .line 19
    .line 20
    const-wide/16 v7, 0x80

    .line 21
    .line 22
    const-wide/16 v9, 0xff

    .line 23
    .line 24
    const/4 v11, 0x7

    .line 25
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    const/16 v14, 0x8

    .line 31
    .line 32
    if-ltz v6, :cond_7

    .line 33
    .line 34
    move v15, v2

    .line 35
    move-object/from16 v16, v3

    .line 36
    .line 37
    :goto_0
    aget-wide v2, v16, v15

    .line 38
    .line 39
    move-object/from16 v18, v5

    .line 40
    .line 41
    not-long v4, v2

    .line 42
    shl-long/2addr v4, v11

    .line 43
    and-long/2addr v4, v2

    .line 44
    and-long/2addr v4, v12

    .line 45
    cmp-long v4, v4, v12

    .line 46
    .line 47
    if-eqz v4, :cond_6

    .line 48
    .line 49
    sub-int v4, v15, v6

    .line 50
    .line 51
    not-int v4, v4

    .line 52
    ushr-int/lit8 v4, v4, 0x1f

    .line 53
    .line 54
    rsub-int/lit8 v4, v4, 0x8

    .line 55
    .line 56
    const/4 v5, 0x0

    .line 57
    :goto_1
    if-ge v5, v4, :cond_5

    .line 58
    .line 59
    and-long v19, v2, v9

    .line 60
    .line 61
    cmp-long v19, v19, v7

    .line 62
    .line 63
    if-gez v19, :cond_3

    .line 64
    .line 65
    shl-int/lit8 v19, v15, 0x3

    .line 66
    .line 67
    add-int v19, v19, v5

    .line 68
    .line 69
    move-wide/from16 v20, v7

    .line 70
    .line 71
    aget v7, v18, v19

    .line 72
    .line 73
    invoke-direct {v0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    invoke-virtual {v8, v7}, Lq/n;->b(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    check-cast v8, Lv0/u;

    .line 82
    .line 83
    if-eqz v8, :cond_0

    .line 84
    .line 85
    invoke-virtual {v8}, Lv0/u;->b()Lv0/s;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    goto :goto_2

    .line 90
    :cond_0
    const/4 v8, 0x0

    .line 91
    :goto_2
    if-eqz v8, :cond_1

    .line 92
    .line 93
    invoke-virtual {v8}, Lv0/s;->y()Lv0/l;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    sget-object v19, Lv0/x;->a:Lv0/x;

    .line 98
    .line 99
    move-wide/from16 v22, v9

    .line 100
    .line 101
    invoke-virtual/range {v19 .. v19}, Lv0/x;->x()Lv0/B;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    invoke-virtual {v8, v9}, Lv0/l;->n(Lv0/B;)Z

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    if-nez v8, :cond_4

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_1
    move-wide/from16 v22, v9

    .line 113
    .line 114
    :goto_3
    invoke-virtual {v1, v7}, Lq/G;->g(I)Z

    .line 115
    .line 116
    .line 117
    iget-object v8, v0, Landroidx/compose/ui/platform/x;->L:Lq/F;

    .line 118
    .line 119
    invoke-virtual {v8, v7}, Lq/n;->b(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    check-cast v8, Landroidx/compose/ui/platform/T0;

    .line 124
    .line 125
    if-eqz v8, :cond_2

    .line 126
    .line 127
    invoke-virtual {v8}, Landroidx/compose/ui/platform/T0;->b()Lv0/l;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    if-eqz v8, :cond_2

    .line 132
    .line 133
    sget-object v9, Lv0/x;->a:Lv0/x;

    .line 134
    .line 135
    invoke-virtual {v9}, Lv0/x;->x()Lv0/B;

    .line 136
    .line 137
    .line 138
    move-result-object v9

    .line 139
    invoke-static {v8, v9}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    check-cast v8, Ljava/lang/String;

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_2
    const/4 v8, 0x0

    .line 147
    :goto_4
    const/16 v9, 0x20

    .line 148
    .line 149
    invoke-direct {v0, v7, v9, v8}, Landroidx/compose/ui/platform/x;->B0(IILjava/lang/String;)V

    .line 150
    .line 151
    .line 152
    goto :goto_5

    .line 153
    :cond_3
    move-wide/from16 v20, v7

    .line 154
    .line 155
    move-wide/from16 v22, v9

    .line 156
    .line 157
    :cond_4
    :goto_5
    shr-long/2addr v2, v14

    .line 158
    add-int/lit8 v5, v5, 0x1

    .line 159
    .line 160
    move-wide/from16 v7, v20

    .line 161
    .line 162
    move-wide/from16 v9, v22

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_5
    move-wide/from16 v20, v7

    .line 166
    .line 167
    move-wide/from16 v22, v9

    .line 168
    .line 169
    if-ne v4, v14, :cond_8

    .line 170
    .line 171
    goto :goto_6

    .line 172
    :cond_6
    move-wide/from16 v20, v7

    .line 173
    .line 174
    move-wide/from16 v22, v9

    .line 175
    .line 176
    :goto_6
    if-eq v15, v6, :cond_8

    .line 177
    .line 178
    add-int/lit8 v15, v15, 0x1

    .line 179
    .line 180
    move-object/from16 v5, v18

    .line 181
    .line 182
    move-wide/from16 v7, v20

    .line 183
    .line 184
    move-wide/from16 v9, v22

    .line 185
    .line 186
    const/4 v4, 0x0

    .line 187
    goto/16 :goto_0

    .line 188
    .line 189
    :cond_7
    move-wide/from16 v20, v7

    .line 190
    .line 191
    move-wide/from16 v22, v9

    .line 192
    .line 193
    :cond_8
    iget-object v2, v0, Landroidx/compose/ui/platform/x;->F:Lq/G;

    .line 194
    .line 195
    invoke-virtual {v2, v1}, Lq/G;->s(Lq/p;)Z

    .line 196
    .line 197
    .line 198
    iget-object v1, v0, Landroidx/compose/ui/platform/x;->L:Lq/F;

    .line 199
    .line 200
    invoke-virtual {v1}, Lq/F;->g()V

    .line 201
    .line 202
    .line 203
    invoke-direct {v0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    iget-object v2, v1, Lq/n;->b:[I

    .line 208
    .line 209
    iget-object v3, v1, Lq/n;->c:[Ljava/lang/Object;

    .line 210
    .line 211
    iget-object v1, v1, Lq/n;->a:[J

    .line 212
    .line 213
    array-length v4, v1

    .line 214
    add-int/lit8 v4, v4, -0x2

    .line 215
    .line 216
    if-ltz v4, :cond_d

    .line 217
    .line 218
    const/4 v5, 0x0

    .line 219
    :goto_7
    aget-wide v6, v1, v5

    .line 220
    .line 221
    not-long v8, v6

    .line 222
    shl-long/2addr v8, v11

    .line 223
    and-long/2addr v8, v6

    .line 224
    and-long/2addr v8, v12

    .line 225
    cmp-long v8, v8, v12

    .line 226
    .line 227
    if-eqz v8, :cond_c

    .line 228
    .line 229
    sub-int v8, v5, v4

    .line 230
    .line 231
    not-int v8, v8

    .line 232
    ushr-int/lit8 v8, v8, 0x1f

    .line 233
    .line 234
    rsub-int/lit8 v8, v8, 0x8

    .line 235
    .line 236
    const/4 v9, 0x0

    .line 237
    :goto_8
    if-ge v9, v8, :cond_b

    .line 238
    .line 239
    and-long v16, v6, v22

    .line 240
    .line 241
    cmp-long v10, v16, v20

    .line 242
    .line 243
    if-gez v10, :cond_a

    .line 244
    .line 245
    shl-int/lit8 v10, v5, 0x3

    .line 246
    .line 247
    add-int/2addr v10, v9

    .line 248
    aget v15, v2, v10

    .line 249
    .line 250
    aget-object v10, v3, v10

    .line 251
    .line 252
    check-cast v10, Lv0/u;

    .line 253
    .line 254
    invoke-virtual {v10}, Lv0/u;->b()Lv0/s;

    .line 255
    .line 256
    .line 257
    move-result-object v16

    .line 258
    invoke-virtual/range {v16 .. v16}, Lv0/s;->y()Lv0/l;

    .line 259
    .line 260
    .line 261
    move-result-object v11

    .line 262
    sget-object v16, Lv0/x;->a:Lv0/x;

    .line 263
    .line 264
    invoke-virtual/range {v16 .. v16}, Lv0/x;->x()Lv0/B;

    .line 265
    .line 266
    .line 267
    move-result-object v12

    .line 268
    invoke-virtual {v11, v12}, Lv0/l;->n(Lv0/B;)Z

    .line 269
    .line 270
    .line 271
    move-result v11

    .line 272
    if-eqz v11, :cond_9

    .line 273
    .line 274
    iget-object v11, v0, Landroidx/compose/ui/platform/x;->F:Lq/G;

    .line 275
    .line 276
    invoke-virtual {v11, v15}, Lq/G;->g(I)Z

    .line 277
    .line 278
    .line 279
    move-result v11

    .line 280
    if-eqz v11, :cond_9

    .line 281
    .line 282
    invoke-virtual {v10}, Lv0/u;->b()Lv0/s;

    .line 283
    .line 284
    .line 285
    move-result-object v11

    .line 286
    invoke-virtual {v11}, Lv0/s;->y()Lv0/l;

    .line 287
    .line 288
    .line 289
    move-result-object v11

    .line 290
    invoke-virtual/range {v16 .. v16}, Lv0/x;->x()Lv0/B;

    .line 291
    .line 292
    .line 293
    move-result-object v12

    .line 294
    invoke-virtual {v11, v12}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v11

    .line 298
    check-cast v11, Ljava/lang/String;

    .line 299
    .line 300
    const/16 v12, 0x10

    .line 301
    .line 302
    invoke-direct {v0, v15, v12, v11}, Landroidx/compose/ui/platform/x;->B0(IILjava/lang/String;)V

    .line 303
    .line 304
    .line 305
    :cond_9
    iget-object v11, v0, Landroidx/compose/ui/platform/x;->L:Lq/F;

    .line 306
    .line 307
    new-instance v12, Landroidx/compose/ui/platform/T0;

    .line 308
    .line 309
    invoke-virtual {v10}, Lv0/u;->b()Lv0/s;

    .line 310
    .line 311
    .line 312
    move-result-object v10

    .line 313
    invoke-direct {v0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 314
    .line 315
    .line 316
    move-result-object v13

    .line 317
    invoke-direct {v12, v10, v13}, Landroidx/compose/ui/platform/T0;-><init>(Lv0/s;Lq/n;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v11, v15, v12}, Lq/F;->q(ILjava/lang/Object;)V

    .line 321
    .line 322
    .line 323
    :cond_a
    shr-long/2addr v6, v14

    .line 324
    add-int/lit8 v9, v9, 0x1

    .line 325
    .line 326
    const/4 v11, 0x7

    .line 327
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    goto :goto_8

    .line 333
    :cond_b
    if-ne v8, v14, :cond_d

    .line 334
    .line 335
    :cond_c
    if-eq v5, v4, :cond_d

    .line 336
    .line 337
    add-int/lit8 v5, v5, 0x1

    .line 338
    .line 339
    const/4 v11, 0x7

    .line 340
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    goto :goto_7

    .line 346
    :cond_d
    new-instance v1, Landroidx/compose/ui/platform/T0;

    .line 347
    .line 348
    iget-object v2, v0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 349
    .line 350
    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()Lv0/v;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    invoke-virtual {v2}, Lv0/v;->d()Lv0/s;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    invoke-direct {v0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    invoke-direct {v1, v2, v3}, Landroidx/compose/ui/platform/T0;-><init>(Lv0/s;Lq/n;)V

    .line 363
    .line 364
    .line 365
    iput-object v1, v0, Landroidx/compose/ui/platform/x;->M:Landroidx/compose/ui/platform/T0;

    .line 366
    .line 367
    return-void
.end method

.method private final V(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;
    .locals 1

    .line 1
    const/16 v0, 0x2000

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/platform/x;->S(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    if-eqz p3, :cond_1

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    if-eqz p4, :cond_2

    .line 26
    .line 27
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 32
    .line 33
    .line 34
    :cond_2
    if-eqz p5, :cond_3

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-interface {p2, p5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    :cond_3
    return-object p1
.end method

.method private final X()Lg1/B;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lg1/B;->f0()Lg1/B;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method private static final Y(Landroidx/compose/ui/platform/x;Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Landroidx/compose/ui/platform/x;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityManager;->getEnabledAccessibilityServiceList(I)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    iput-object p1, p0, Landroidx/compose/ui/platform/x;->l:Ljava/util/List;

    .line 16
    .line 17
    return-void
.end method

.method private final Z(Lv0/s;)I
    .locals 3

    .line 1
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv0/x;->d()Lv0/B;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Lv0/l;->n(Lv0/B;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1}, Lv0/x;->H()Lv0/B;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v2}, Lv0/l;->n(Lv0/B;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v1}, Lv0/x;->H()Lv0/B;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p1, v0}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Ly0/P0;

    .line 44
    .line 45
    invoke-virtual {p1}, Ly0/P0;->n()J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    invoke-static {v0, v1}, Ly0/P0;->g(J)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    return p1

    .line 54
    :cond_0
    iget p1, p0, Landroidx/compose/ui/platform/x;->y:I

    .line 55
    .line 56
    return p1
.end method

.method private final a0(Lv0/s;)I
    .locals 3

    .line 1
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv0/x;->d()Lv0/B;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Lv0/l;->n(Lv0/B;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1}, Lv0/x;->H()Lv0/B;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v2}, Lv0/l;->n(Lv0/B;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v1}, Lv0/x;->H()Lv0/B;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p1, v0}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Ly0/P0;

    .line 44
    .line 45
    invoke-virtual {p1}, Ly0/P0;->n()J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    invoke-static {v0, v1}, Ly0/P0;->k(J)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    return p1

    .line 54
    :cond_0
    iget p1, p0, Landroidx/compose/ui/platform/x;->y:I

    .line 55
    .line 56
    return p1
.end method

.method private final b0()Lq/n;
    .locals 4

    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/x;->C:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/platform/x;->C:Z

    .line 7
    .line 8
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()Lv0/v;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, -0x1

    .line 15
    invoke-static {v0, v1}, Lv0/w;->a(Lv0/v;I)Lq/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Landroidx/compose/ui/platform/x;->E:Lq/n;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/platform/x;->j0()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->E:Lq/n;

    .line 28
    .line 29
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->G:Lq/D;

    .line 30
    .line 31
    iget-object v2, p0, Landroidx/compose/ui/platform/x;->H:Lq/D;

    .line 32
    .line 33
    iget-object v3, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 34
    .line 35
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/platform/y;->k(Lq/n;Lq/D;Lq/D;Landroid/content/res/Resources;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->E:Lq/n;

    .line 47
    .line 48
    return-object v0
.end method

.method private final c0(Lv0/s;)Ljava/lang/String;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lv0/x;->a:Lv0/x;

    .line 10
    .line 11
    invoke-virtual {v2}, Lv0/x;->d()Lv0/B;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v1, v3}, Lv0/l;->n(Lv0/B;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v2}, Lv0/x;->d()Lv0/B;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1, v0}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    move-object v0, p1

    .line 34
    check-cast v0, Ljava/util/List;

    .line 35
    .line 36
    const/16 v7, 0x3e

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    const-string v1, ","

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v6, 0x0

    .line 46
    invoke-static/range {v0 .. v8}, LM0/a;->d(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :cond_1
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v2}, Lv0/x;->g()Lv0/B;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v1, v3}, Lv0/l;->n(Lv0/B;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->e0(Lv0/l;)Ly0/d;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    invoke-virtual {p1}, Ly0/d;->i()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :cond_2
    return-object v0

    .line 81
    :cond_3
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {v2}, Lv0/x;->G()Lv0/B;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-static {p1, v1}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Ljava/util/List;

    .line 94
    .line 95
    if-eqz p1, :cond_4

    .line 96
    .line 97
    invoke-static {p1}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Ly0/d;

    .line 102
    .line 103
    if-eqz p1, :cond_4

    .line 104
    .line 105
    invoke-virtual {p1}, Ly0/d;->i()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    return-object p1

    .line 110
    :cond_4
    return-object v0
.end method

.method private final d0(Lv0/s;I)Landroidx/compose/ui/platform/g;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->c0(Lv0/s;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_9

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    goto/16 :goto_0

    .line 18
    .line 19
    :cond_1
    const/4 v2, 0x1

    .line 20
    if-eq p2, v2, :cond_8

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    if-eq p2, v2, :cond_7

    .line 24
    .line 25
    const/4 v2, 0x4

    .line 26
    if-eq p2, v2, :cond_3

    .line 27
    .line 28
    const/16 v3, 0x8

    .line 29
    .line 30
    if-eq p2, v3, :cond_2

    .line 31
    .line 32
    const/16 v3, 0x10

    .line 33
    .line 34
    if-eq p2, v3, :cond_3

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_2
    sget-object p1, Landroidx/compose/ui/platform/f;->c:Landroidx/compose/ui/platform/f$a;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/platform/f$a;->a()Landroidx/compose/ui/platform/f;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1, v1}, Landroidx/compose/ui/platform/b;->e(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-object p1

    .line 47
    :cond_3
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    sget-object v4, Lv0/k;->a:Lv0/k;

    .line 52
    .line 53
    invoke-virtual {v4}, Lv0/k;->i()Lv0/B;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v3, v4}, Lv0/l;->n(Lv0/B;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-nez v3, :cond_4

    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_4
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-static {v3}, Landroidx/compose/ui/platform/U0;->c(Lv0/l;)Ly0/N0;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    if-nez v3, :cond_5

    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_5
    if-ne p2, v2, :cond_6

    .line 76
    .line 77
    sget-object p1, Landroidx/compose/ui/platform/d;->d:Landroidx/compose/ui/platform/d$a;

    .line 78
    .line 79
    invoke-virtual {p1}, Landroidx/compose/ui/platform/d$a;->a()Landroidx/compose/ui/platform/d;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1, v1, v3}, Landroidx/compose/ui/platform/d;->j(Ljava/lang/String;Ly0/N0;)V

    .line 84
    .line 85
    .line 86
    return-object p1

    .line 87
    :cond_6
    sget-object p2, Landroidx/compose/ui/platform/e;->f:Landroidx/compose/ui/platform/e$a;

    .line 88
    .line 89
    invoke-virtual {p2}, Landroidx/compose/ui/platform/e$a;->a()Landroidx/compose/ui/platform/e;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p2, v1, v3, p1}, Landroidx/compose/ui/platform/e;->j(Ljava/lang/String;Ly0/N0;Lv0/s;)V

    .line 94
    .line 95
    .line 96
    return-object p2

    .line 97
    :cond_7
    sget-object p1, Landroidx/compose/ui/platform/h;->d:Landroidx/compose/ui/platform/h$a;

    .line 98
    .line 99
    iget-object p2, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 100
    .line 101
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    iget-object p2, p2, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 114
    .line 115
    invoke-virtual {p1, p2}, Landroidx/compose/ui/platform/h$a;->a(Ljava/util/Locale;)Landroidx/compose/ui/platform/h;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1, v1}, Landroidx/compose/ui/platform/h;->e(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    return-object p1

    .line 123
    :cond_8
    sget-object p1, Landroidx/compose/ui/platform/c;->d:Landroidx/compose/ui/platform/c$a;

    .line 124
    .line 125
    iget-object p2, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 126
    .line 127
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    iget-object p2, p2, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 140
    .line 141
    invoke-virtual {p1, p2}, Landroidx/compose/ui/platform/c$a;->a(Ljava/util/Locale;)Landroidx/compose/ui/platform/c;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1, v1}, Landroidx/compose/ui/platform/c;->e(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    return-object p1

    .line 149
    :cond_9
    :goto_0
    return-object v0
.end method

.method private final e0(Lv0/l;)Ly0/d;
    .locals 1

    .line 1
    sget-object v0, Lv0/x;->a:Lv0/x;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv0/x;->g()Lv0/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1, v0}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ly0/d;

    .line 12
    .line 13
    return-object p1
.end method

.method private final h0(I)Z
    .locals 1

    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/x;->p:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    return p1

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    return p1
.end method

.method private final i0(Lv0/s;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv0/x;->d()Lv0/B;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Lv0/l;->n(Lv0/B;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v1}, Lv0/x;->g()Lv0/B;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Lv0/l;->n(Lv0/B;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method private final k0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->m:Ljava/lang/Boolean;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    return v0

    .line 23
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 24
    .line 25
    invoke-static {v0}, Lg1/c;->b(Landroid/view/accessibility/AccessibilityManager;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method private final l0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/x;->h:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 25
    return v0
.end method

.method private final m0(Lo0/I;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->A:Lq/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lq/b;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Landroidx/compose/ui/platform/x;->B:Lzc/g;

    .line 10
    .line 11
    sget-object v0, LMa/D;->a:LMa/D;

    .line 12
    .line 13
    invoke-interface {p1, v0}, Lzc/w;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public static synthetic n(Landroidx/compose/ui/platform/x;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/x;->Q0(Landroidx/compose/ui/platform/x;Z)V

    return-void
.end method

.method public static synthetic o(Landroidx/compose/ui/platform/x;)V
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/x;->v0(Landroidx/compose/ui/platform/x;)V

    return-void
.end method

.method public static synthetic p(Landroidx/compose/ui/platform/x;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/platform/x;->Y(Landroidx/compose/ui/platform/x;Z)V

    return-void
.end method

.method private final p0(IILandroid/os/Bundle;)Z
    .locals 12

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    move-result-object v4

    invoke-virtual {v4, p1}, Lq/n;->b(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lv0/u;

    const/4 v7, 0x0

    if-eqz v4, :cond_3c

    invoke-virtual {v4}, Lv0/u;->b()Lv0/s;

    move-result-object v4

    if-nez v4, :cond_0

    goto/16 :goto_f

    .line 2
    :cond_0
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    sget-object v6, Lv0/x;->a:Lv0/x;

    invoke-virtual {v6}, Lv0/x;->r()Lv0/B;

    move-result-object v8

    invoke-static {v5, v8}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v5, v8}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->k0()Z

    move-result v5

    if-nez v5, :cond_1

    return v7

    :cond_1
    const/16 v5, 0x40

    if-eq p2, v5, :cond_3b

    const/16 v5, 0x80

    if-eq p2, v5, :cond_3a

    const/16 v5, 0x100

    const/4 v9, 0x1

    if-eq p2, v5, :cond_37

    const/16 v10, 0x200

    if-eq p2, v10, :cond_37

    const/16 v5, 0x4000

    if-eq p2, v5, :cond_35

    const/high16 v5, 0x20000

    if-eq p2, v5, :cond_31

    .line 4
    invoke-static {v4}, Landroidx/compose/ui/platform/y;->b(Lv0/s;)Z

    move-result v5

    if-nez v5, :cond_2

    return v7

    :cond_2
    if-eq p2, v9, :cond_2e

    const/4 v5, 0x2

    if-eq p2, v5, :cond_2c

    const/4 v8, 0x0

    sparse-switch p2, :sswitch_data_0

    packed-switch p2, :pswitch_data_0

    packed-switch p2, :pswitch_data_1

    .line 5
    iget-object v3, p0, Landroidx/compose/ui/platform/x;->w:Lq/g0;

    invoke-virtual {v3, p1}, Lq/g0;->g(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lq/g0;

    if-eqz v1, :cond_6

    invoke-virtual {v1, p2}, Lq/g0;->g(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    if-nez v1, :cond_3

    goto :goto_0

    .line 6
    :cond_3
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->d()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-nez v1, :cond_4

    return v7

    .line 7
    :cond_4
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v2

    if-gtz v2, :cond_5

    return v7

    .line 8
    :cond_5
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 9
    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 10
    throw v8

    :cond_6
    :goto_0
    return v7

    .line 11
    :pswitch_0
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->p()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_7

    .line 12
    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_7

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_7
    return v7

    .line 13
    :pswitch_1
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->o()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_8

    .line 14
    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_8
    return v7

    .line 15
    :pswitch_2
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->n()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_9

    .line 16
    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_9

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_9
    return v7

    .line 17
    :pswitch_3
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->q()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_a

    .line 18
    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_a

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_a
    return v7

    .line 19
    :sswitch_0
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->l()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_b

    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_b

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_b
    return v7

    :sswitch_1
    if-eqz p3, :cond_d

    .line 20
    const-string v1, "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"

    invoke-virtual {p3, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_c

    goto :goto_1

    .line 21
    :cond_c
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v2

    .line 22
    sget-object v4, Lv0/k;->a:Lv0/k;

    invoke-virtual {v4}, Lv0/k;->v()Lv0/B;

    move-result-object v4

    invoke-static {v2, v4}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lv0/a;

    if-eqz v2, :cond_d

    .line 23
    invoke-virtual {v2}, Lv0/a;->a()LMa/e;

    move-result-object v2

    check-cast v2, Lkotlin/jvm/functions/Function1;

    if-eqz v2, :cond_d

    .line 24
    invoke-virtual {p3, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    .line 25
    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_d
    :goto_1
    return v7

    .line 26
    :sswitch_2
    invoke-virtual {v4}, Lv0/s;->t()Lv0/s;

    move-result-object v1

    if-eqz v1, :cond_e

    .line 27
    invoke-virtual {v1}, Lv0/s;->y()Lv0/l;

    move-result-object v2

    if-eqz v2, :cond_e

    sget-object v3, Lv0/k;->a:Lv0/k;

    invoke-virtual {v3}, Lv0/k;->t()Lv0/B;

    move-result-object v3

    invoke-static {v2, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lv0/a;

    goto :goto_2

    :cond_e
    move-object v2, v8

    :goto_2
    if-eqz v1, :cond_10

    if-eqz v2, :cond_f

    goto :goto_3

    .line 28
    :cond_f
    invoke-virtual {v1}, Lv0/s;->t()Lv0/s;

    move-result-object v1

    if-eqz v1, :cond_e

    .line 29
    invoke-virtual {v1}, Lv0/s;->y()Lv0/l;

    move-result-object v2

    if-eqz v2, :cond_e

    sget-object v3, Lv0/k;->a:Lv0/k;

    invoke-virtual {v3}, Lv0/k;->t()Lv0/B;

    move-result-object v3

    invoke-static {v2, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lv0/a;

    goto :goto_2

    :cond_10
    :goto_3
    if-nez v1, :cond_11

    .line 30
    invoke-virtual {v4}, Lv0/s;->k()LZ/g;

    move-result-object v1

    .line 31
    new-instance v2, Landroid/graphics/Rect;

    .line 32
    invoke-virtual {v1}, LZ/g;->e()F

    move-result v3

    float-to-double v3, v3

    invoke-static {v3, v4}, Ljava/lang/Math;->floor(D)D

    move-result-wide v3

    double-to-float v3, v3

    float-to-int v3, v3

    .line 33
    invoke-virtual {v1}, LZ/g;->h()F

    move-result v4

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    move-result-wide v4

    double-to-float v4, v4

    float-to-int v4, v4

    .line 34
    invoke-virtual {v1}, LZ/g;->f()F

    move-result v5

    float-to-double v5, v5

    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v5

    double-to-float v5, v5

    invoke-static {v5}, Ldb/a;->c(F)I

    move-result v5

    .line 35
    invoke-virtual {v1}, LZ/g;->c()F

    move-result v1

    float-to-double v6, v1

    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v6

    double-to-float v1, v6

    invoke-static {v1}, Ldb/a;->c(F)I

    move-result v1

    .line 36
    invoke-direct {v2, v3, v4, v5, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 37
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1, v2}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    move-result v1

    return v1

    .line 38
    :cond_11
    invoke-virtual {v1}, Lv0/s;->r()Lm0/m;

    move-result-object v3

    invoke-interface {v3}, Lm0/m;->v()Lm0/i;

    move-result-object v3

    invoke-static {v3}, Lm0/j;->a(Lm0/i;)LZ/g;

    move-result-object v3

    .line 39
    invoke-virtual {v1}, Lv0/s;->r()Lm0/m;

    move-result-object v5

    invoke-interface {v5}, Lm0/m;->v()Lm0/i;

    move-result-object v5

    invoke-interface {v5}, Lm0/i;->X()Lm0/i;

    move-result-object v5

    if-eqz v5, :cond_12

    .line 40
    invoke-static {v5}, Lm0/j;->e(Lm0/i;)J

    move-result-wide v5

    goto :goto_4

    :cond_12
    sget-object v5, LZ/e;->b:LZ/e$a;

    invoke-virtual {v5}, LZ/e$a;->c()J

    move-result-wide v5

    .line 41
    :goto_4
    invoke-virtual {v3, v5, v6}, LZ/g;->n(J)LZ/g;

    move-result-object v3

    .line 42
    invoke-virtual {v4}, Lv0/s;->u()J

    move-result-wide v5

    invoke-virtual {v4}, Lv0/s;->w()J

    move-result-wide v10

    invoke-static {v10, v11}, LK0/s;->c(J)J

    move-result-wide v10

    invoke-static {v5, v6, v10, v11}, LZ/h;->a(JJ)LZ/g;

    move-result-object v5

    .line 43
    invoke-virtual {v1}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    .line 44
    sget-object v8, Lv0/x;->a:Lv0/x;

    invoke-virtual {v8}, Lv0/x;->l()Lv0/B;

    move-result-object v10

    .line 45
    invoke-static {v6, v10}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 46
    invoke-virtual {v1}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    .line 47
    invoke-virtual {v8}, Lv0/x;->L()Lv0/B;

    move-result-object v6

    .line 48
    invoke-static {v1, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 49
    invoke-virtual {v5}, LZ/g;->e()F

    move-result v1

    invoke-virtual {v3}, LZ/g;->e()F

    move-result v6

    sub-float/2addr v1, v6

    invoke-virtual {v5}, LZ/g;->f()F

    move-result v6

    invoke-virtual {v3}, LZ/g;->f()F

    move-result v8

    sub-float/2addr v6, v8

    invoke-static {v1, v6}, Landroidx/compose/ui/platform/x;->q0(FF)F

    move-result v1

    .line 50
    invoke-static {v4}, Landroidx/compose/ui/platform/y;->h(Lv0/s;)Z

    move-result v4

    if-eqz v4, :cond_13

    neg-float v1, v1

    .line 51
    :cond_13
    invoke-virtual {v5}, LZ/g;->h()F

    move-result v4

    invoke-virtual {v3}, LZ/g;->h()F

    move-result v6

    sub-float/2addr v4, v6

    invoke-virtual {v5}, LZ/g;->c()F

    move-result v5

    invoke-virtual {v3}, LZ/g;->c()F

    move-result v3

    sub-float/2addr v5, v3

    invoke-static {v4, v5}, Landroidx/compose/ui/platform/x;->q0(FF)F

    move-result v3

    if-eqz v2, :cond_14

    .line 52
    invoke-virtual {v2}, Lv0/a;->a()LMa/e;

    move-result-object v2

    check-cast v2, Lkotlin/jvm/functions/Function2;

    if-eqz v2, :cond_14

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-interface {v2, v1, v3}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-ne v1, v9, :cond_14

    return v9

    :cond_14
    return v7

    :sswitch_3
    if-eqz p3, :cond_15

    .line 53
    const-string v1, "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE"

    .line 54
    invoke-virtual {p3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_5

    :cond_15
    move-object v1, v8

    .line 55
    :goto_5
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v2

    .line 56
    sget-object v3, Lv0/k;->a:Lv0/k;

    invoke-virtual {v3}, Lv0/k;->x()Lv0/B;

    move-result-object v3

    invoke-static {v2, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lv0/a;

    if-eqz v2, :cond_17

    .line 57
    invoke-virtual {v2}, Lv0/a;->a()LMa/e;

    move-result-object v2

    check-cast v2, Lkotlin/jvm/functions/Function1;

    if-eqz v2, :cond_17

    .line 58
    new-instance v3, Ly0/d;

    if-nez v1, :cond_16

    const-string v1, ""

    :cond_16
    invoke-direct {v3, v1, v8, v5, v8}, Ly0/d;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_17
    return v7

    .line 59
    :sswitch_4
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->f()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_18

    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_18

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_18
    return v7

    .line 60
    :sswitch_5
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->b()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_19

    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_19

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_19
    return v7

    .line 61
    :sswitch_6
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->g()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_1a

    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_1a

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_1a
    return v7

    .line 62
    :sswitch_7
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->e()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_1b

    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_1b

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_1b
    return v7

    .line 63
    :sswitch_8
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->r()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_1c

    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_1c

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_1c
    return v7

    :pswitch_4
    :sswitch_9
    const/16 v1, 0x1000

    if-ne p2, v1, :cond_1d

    move v1, v9

    goto :goto_6

    :cond_1d
    move v1, v7

    :goto_6
    const/16 v3, 0x2000

    if-ne p2, v3, :cond_1e

    move v3, v9

    goto :goto_7

    :cond_1e
    move v3, v7

    :goto_7
    const v5, 0x1020039

    if-ne p2, v5, :cond_1f

    move v5, v9

    goto :goto_8

    :cond_1f
    move v5, v7

    :goto_8
    const v8, 0x102003b

    if-ne p2, v8, :cond_20

    move v8, v9

    goto :goto_9

    :cond_20
    move v8, v7

    :goto_9
    const v10, 0x1020038

    if-ne p2, v10, :cond_21

    move v10, v9

    goto :goto_a

    :cond_21
    move v10, v7

    :goto_a
    const v11, 0x102003a

    if-ne p2, v11, :cond_22

    move v2, v9

    goto :goto_b

    :cond_22
    move v2, v7

    :goto_b
    if-nez v1, :cond_23

    if-eqz v3, :cond_27

    .line 64
    :cond_23
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    invoke-virtual {v6}, Lv0/x;->z()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/f;

    .line 65
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v2

    sget-object v5, Lv0/k;->a:Lv0/k;

    invoke-virtual {v5}, Lv0/k;->v()Lv0/B;

    move-result-object v5

    invoke-static {v2, v5}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lv0/a;

    if-eqz v1, :cond_27

    if-eqz v2, :cond_27

    .line 66
    invoke-virtual {v1}, Lv0/f;->c()Lhb/b;

    move-result-object v4

    invoke-interface {v4}, Lhb/c;->a()Ljava/lang/Comparable;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-virtual {v1}, Lv0/f;->c()Lhb/b;

    move-result-object v5

    invoke-interface {v5}, Lhb/c;->b()Ljava/lang/Comparable;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v4, v5}, Lhb/g;->d(FF)F

    move-result v4

    .line 67
    invoke-virtual {v1}, Lv0/f;->c()Lhb/b;

    move-result-object v5

    invoke-interface {v5}, Lhb/c;->b()Ljava/lang/Comparable;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-virtual {v1}, Lv0/f;->c()Lhb/b;

    move-result-object v6

    invoke-interface {v6}, Lhb/c;->a()Ljava/lang/Comparable;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static {v5, v6}, Lhb/g;->h(FF)F

    move-result v5

    .line 68
    invoke-virtual {v1}, Lv0/f;->d()I

    move-result v6

    if-lez v6, :cond_24

    sub-float/2addr v4, v5

    .line 69
    invoke-virtual {v1}, Lv0/f;->d()I

    move-result v5

    add-int/2addr v5, v9

    :goto_c
    int-to-float v5, v5

    div-float/2addr v4, v5

    goto :goto_d

    :cond_24
    sub-float/2addr v4, v5

    const/16 v5, 0x14

    goto :goto_c

    :goto_d
    if-eqz v3, :cond_25

    neg-float v4, v4

    .line 70
    :cond_25
    invoke-virtual {v2}, Lv0/a;->a()LMa/e;

    move-result-object v2

    check-cast v2, Lkotlin/jvm/functions/Function1;

    if-eqz v2, :cond_26

    invoke-virtual {v1}, Lv0/f;->b()F

    move-result v1

    add-float/2addr v1, v4

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_26
    return v7

    .line 71
    :cond_27
    invoke-virtual {v4}, Lv0/s;->r()Lm0/m;

    move-result-object v1

    invoke-interface {v1}, Lm0/m;->v()Lm0/i;

    move-result-object v1

    invoke-static {v1}, Lm0/j;->a(Lm0/i;)LZ/g;

    move-result-object v1

    invoke-virtual {v1}, LZ/g;->g()J

    .line 72
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    invoke-static {v1}, Landroidx/compose/ui/platform/U0;->b(Lv0/l;)Ljava/lang/Float;

    .line 73
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->t()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-nez v1, :cond_28

    return v7

    .line 74
    :cond_28
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    invoke-virtual {v6}, Lv0/x;->l()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 75
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    invoke-virtual {v6}, Lv0/x;->L()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    return v7

    .line 76
    :sswitch_a
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->m()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_29

    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_29

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_29
    return v7

    .line 77
    :sswitch_b
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v2

    sget-object v3, Lv0/k;->a:Lv0/k;

    invoke-virtual {v3}, Lv0/k;->k()Lv0/B;

    move-result-object v3

    invoke-static {v2, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lv0/a;

    if-eqz v2, :cond_2a

    invoke-virtual {v2}, Lv0/a;->a()LMa/e;

    move-result-object v2

    check-cast v2, Lab/a;

    if-eqz v2, :cond_2a

    invoke-interface {v2}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/lang/Boolean;

    :cond_2a
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move v1, p1

    .line 78
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    if-eqz v8, :cond_2b

    .line 79
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_2b
    return v7

    .line 80
    :cond_2c
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    invoke-virtual {v6}, Lv0/x;->i()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v8}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2d

    .line 81
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LY/j;

    move-result-object v1

    .line 82
    sget-object v2, Landroidx/compose/ui/focus/b;->b:Landroidx/compose/ui/focus/b$a;

    invoke-virtual {v2}, Landroidx/compose/ui/focus/b$a;->c()I

    move-result v2

    .line 83
    invoke-interface {v1, v7, v9, v9, v2}, LY/j;->m(ZZZI)Z

    return v9

    :cond_2d
    return v7

    .line 84
    :cond_2e
    sget-boolean v1, LT/f;->f:Z

    if-eqz v1, :cond_2f

    .line 85
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroid/view/View;->isInTouchMode()Z

    move-result v1

    if-eqz v1, :cond_2f

    .line 86
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroid/view/View;->requestFocusFromTouch()Z

    .line 87
    :cond_2f
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->s()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_30

    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_30

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_30
    return v7

    :cond_31
    const/4 v1, -0x1

    if-eqz p3, :cond_32

    .line 88
    const-string v2, "ACTION_ARGUMENT_SELECTION_START_INT"

    .line 89
    invoke-virtual {p3, v2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v2

    goto :goto_e

    :cond_32
    move v2, v1

    :goto_e
    if-eqz p3, :cond_33

    .line 90
    const-string v5, "ACTION_ARGUMENT_SELECTION_END_INT"

    .line 91
    invoke-virtual {p3, v5, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v1

    .line 92
    :cond_33
    invoke-direct {p0, v4, v2, v1, v7}, Landroidx/compose/ui/platform/x;->G0(Lv0/s;IIZ)Z

    move-result v7

    if-eqz v7, :cond_34

    .line 93
    invoke-virtual {v4}, Lv0/s;->q()I

    move-result v1

    invoke-direct {p0, v1}, Landroidx/compose/ui/platform/x;->w0(I)I

    move-result v1

    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    .line 94
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    :cond_34
    return v7

    .line 95
    :cond_35
    invoke-virtual {v4}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    sget-object v2, Lv0/k;->a:Lv0/k;

    invoke-virtual {v2}, Lv0/k;->c()Lv0/B;

    move-result-object v2

    invoke-static {v1, v2}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/a;

    if-eqz v1, :cond_36

    invoke-virtual {v1}, Lv0/a;->a()LMa/e;

    move-result-object v1

    check-cast v1, Lab/a;

    if-eqz v1, :cond_36

    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_36
    return v7

    :cond_37
    if-eqz p3, :cond_39

    .line 96
    const-string v1, "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT"

    .line 97
    invoke-virtual {p3, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 98
    const-string v6, "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN"

    .line 99
    invoke-virtual {p3, v6}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v3

    if-ne p2, v5, :cond_38

    move v7, v9

    .line 100
    :cond_38
    invoke-direct {p0, v4, v1, v7, v3}, Landroidx/compose/ui/platform/x;->R0(Lv0/s;IZZ)Z

    move-result v1

    return v1

    :cond_39
    return v7

    .line 101
    :cond_3a
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/platform/x;->R(I)Z

    move-result v1

    return v1

    .line 102
    :cond_3b
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/platform/x;->t0(I)Z

    move-result v1

    return v1

    :cond_3c
    :goto_f
    return v7

    :sswitch_data_0
    .sparse-switch
        0x10 -> :sswitch_b
        0x20 -> :sswitch_a
        0x1000 -> :sswitch_9
        0x2000 -> :sswitch_9
        0x8000 -> :sswitch_8
        0x10000 -> :sswitch_7
        0x40000 -> :sswitch_6
        0x80000 -> :sswitch_5
        0x100000 -> :sswitch_4
        0x200000 -> :sswitch_3
        0x1020036 -> :sswitch_2
        0x102003d -> :sswitch_1
        0x1020054 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x1020038
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1020046
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final synthetic q(Landroidx/compose/ui/platform/x;ILg1/B;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/platform/x;->L(ILg1/B;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final q0(FF)F
    .locals 2

    .line 1
    invoke-static {p0}, Ljava/lang/Math;->signum(F)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    cmpg-float v0, v0, v1

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    cmpg-float v0, v0, v1

    .line 22
    .line 23
    if-gez v0, :cond_0

    .line 24
    .line 25
    return p0

    .line 26
    :cond_0
    return p1

    .line 27
    :cond_1
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public static final synthetic r(Landroidx/compose/ui/platform/x;Lv0/u;)Landroid/graphics/Rect;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->M(Lv0/u;)Landroid/graphics/Rect;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final r0(ILg1/B;Lv0/s;)V
    .locals 22

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    .line 1
    iget-object v4, v0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    .line 2
    const-string v5, "android.view.View"

    invoke-virtual {v2, v5}, Lg1/B;->u0(Ljava/lang/CharSequence;)V

    .line 3
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    sget-object v6, Lv0/x;->a:Lv0/x;

    invoke-virtual {v6}, Lv0/x;->g()Lv0/B;

    move-result-object v7

    invoke-virtual {v5, v7}, Lv0/l;->n(Lv0/B;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 4
    const-string v5, "android.widget.EditText"

    invoke-virtual {v2, v5}, Lg1/B;->u0(Ljava/lang/CharSequence;)V

    .line 5
    :cond_0
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v6}, Lv0/x;->G()Lv0/B;

    move-result-object v7

    invoke-virtual {v5, v7}, Lv0/l;->n(Lv0/B;)Z

    move-result v5

    if-eqz v5, :cond_1

    .line 6
    const-string v5, "android.widget.TextView"

    invoke-virtual {v2, v5}, Lg1/B;->u0(Ljava/lang/CharSequence;)V

    .line 7
    :cond_1
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v6}, Lv0/x;->A()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/g;

    if-eqz v5, :cond_7

    .line 8
    invoke-virtual {v5}, Lv0/g;->p()I

    .line 9
    invoke-virtual {v3}, Lv0/s;->z()Z

    move-result v6

    if-nez v6, :cond_2

    invoke-virtual {v3}, Lv0/s;->v()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_6

    .line 10
    :cond_2
    sget-object v6, Lv0/g;->b:Lv0/g$a;

    invoke-virtual {v6}, Lv0/g$a;->h()I

    move-result v7

    invoke-virtual {v5}, Lv0/g;->p()I

    move-result v8

    invoke-static {v8, v7}, Lv0/g;->m(II)Z

    move-result v7

    if-eqz v7, :cond_3

    .line 11
    sget v6, LT/k;->m:I

    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Lg1/B;->V0(Ljava/lang/CharSequence;)V

    goto :goto_0

    .line 12
    :cond_3
    invoke-virtual {v6}, Lv0/g$a;->g()I

    move-result v7

    invoke-virtual {v5}, Lv0/g;->p()I

    move-result v8

    invoke-static {v8, v7}, Lv0/g;->m(II)Z

    move-result v7

    if-eqz v7, :cond_4

    .line 13
    sget v6, LT/k;->l:I

    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Lg1/B;->V0(Ljava/lang/CharSequence;)V

    goto :goto_0

    .line 14
    :cond_4
    invoke-virtual {v5}, Lv0/g;->p()I

    move-result v7

    invoke-static {v7}, Landroidx/compose/ui/platform/U0;->e(I)Ljava/lang/String;

    move-result-object v7

    .line 15
    invoke-virtual {v6}, Lv0/g$a;->e()I

    move-result v6

    invoke-virtual {v5}, Lv0/g;->p()I

    move-result v8

    invoke-static {v8, v6}, Lv0/g;->m(II)Z

    move-result v6

    if-eqz v6, :cond_5

    .line 16
    invoke-virtual {v3}, Lv0/s;->C()Z

    move-result v6

    if-nez v6, :cond_5

    .line 17
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v6}, Lv0/l;->B()Z

    move-result v6

    if-eqz v6, :cond_6

    .line 18
    :cond_5
    invoke-virtual {v2, v7}, Lg1/B;->u0(Ljava/lang/CharSequence;)V

    .line 19
    :cond_6
    :goto_0
    sget-object v6, LMa/D;->a:LMa/D;

    .line 20
    :cond_7
    iget-object v6, v0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Lg1/B;->P0(Ljava/lang/CharSequence;)V

    .line 21
    invoke-static {v3}, Lv0/w;->d(Lv0/s;)Z

    move-result v6

    invoke-virtual {v2, v6}, Lg1/B;->I0(Z)V

    .line 22
    invoke-direct {v0}, Landroidx/compose/ui/platform/x;->k0()Z

    move-result v6

    .line 23
    invoke-virtual {v3}, Lv0/s;->v()Ljava/util/List;

    move-result-object v7

    .line 24
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v8

    const/4 v9, 0x0

    move v10, v9

    move v11, v10

    :goto_1
    const/4 v12, -0x1

    if-ge v10, v8, :cond_d

    .line 25
    invoke-interface {v7, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    .line 26
    check-cast v13, Lv0/s;

    .line 27
    invoke-direct {v0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    move-result-object v14

    invoke-virtual {v13}, Lv0/s;->q()I

    move-result v15

    .line 28
    invoke-virtual {v14, v15}, Lq/n;->a(I)Z

    move-result v14

    if-eqz v14, :cond_c

    .line 29
    iget-object v14, v0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v14}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui_release()Landroidx/compose/ui/platform/W;

    move-result-object v14

    invoke-virtual {v14}, Landroidx/compose/ui/platform/W;->getLayoutNodeToHolder()Ljava/util/HashMap;

    move-result-object v14

    invoke-virtual {v13}, Lv0/s;->s()Lo0/I;

    move-result-object v15

    invoke-virtual {v14, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    invoke-static {v14}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 30
    invoke-virtual {v13}, Lv0/s;->q()I

    move-result v14

    if-ne v14, v12, :cond_8

    goto :goto_3

    .line 31
    :cond_8
    invoke-direct {v0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    move-result-object v12

    invoke-virtual {v13}, Lv0/s;->q()I

    move-result v14

    invoke-virtual {v12, v14}, Lq/n;->b(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lv0/u;

    if-eqz v12, :cond_9

    .line 32
    invoke-virtual {v12}, Lv0/u;->b()Lv0/s;

    move-result-object v12

    if-eqz v12, :cond_9

    .line 33
    invoke-virtual {v12}, Lv0/s;->p()Lv0/l;

    move-result-object v12

    if-eqz v12, :cond_9

    .line 34
    sget-object v14, Lv0/x;->a:Lv0/x;

    invoke-virtual {v14}, Lv0/x;->r()Lv0/B;

    move-result-object v14

    invoke-static {v12, v14}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v12

    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 35
    invoke-static {v12, v14}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    goto :goto_2

    :cond_9
    move v12, v9

    :goto_2
    if-nez v6, :cond_a

    if-nez v12, :cond_b

    .line 36
    :cond_a
    iget-object v12, v0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v13}, Lv0/s;->q()I

    move-result v14

    invoke-virtual {v2, v12, v14}, Lg1/B;->d(Landroid/view/View;I)V

    .line 37
    :cond_b
    iget-object v12, v0, Landroidx/compose/ui/platform/x;->O:Lq/D;

    invoke-virtual {v13}, Lv0/s;->q()I

    move-result v13

    invoke-virtual {v12, v13, v11}, Lq/D;->p(II)V

    add-int/lit8 v11, v11, 0x1

    :cond_c
    :goto_3
    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    .line 38
    :cond_d
    iget v6, v0, Landroidx/compose/ui/platform/x;->p:I

    const/4 v7, 0x1

    if-ne v1, v6, :cond_e

    .line 39
    invoke-virtual {v2, v7}, Lg1/B;->n0(Z)V

    .line 40
    sget-object v6, Lg1/B$a;->l:Lg1/B$a;

    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    goto :goto_4

    .line 41
    :cond_e
    invoke-virtual {v2, v9}, Lg1/B;->n0(Z)V

    .line 42
    sget-object v6, Lg1/B$a;->k:Lg1/B$a;

    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    .line 43
    :goto_4
    invoke-direct {v0, v3, v2}, Landroidx/compose/ui/platform/x;->J0(Lv0/s;Lg1/B;)V

    .line 44
    invoke-direct {v0, v3, v2}, Landroidx/compose/ui/platform/x;->H0(Lv0/s;Lg1/B;)V

    .line 45
    invoke-static {v3, v4}, Landroidx/compose/ui/platform/y;->f(Lv0/s;Landroid/content/res/Resources;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Lg1/B;->c1(Ljava/lang/CharSequence;)V

    .line 46
    invoke-static {v3}, Landroidx/compose/ui/platform/y;->e(Lv0/s;)Z

    move-result v6

    invoke-virtual {v2, v6}, Lg1/B;->s0(Z)V

    .line 47
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    sget-object v8, Lv0/x;->a:Lv0/x;

    invoke-virtual {v8}, Lv0/x;->J()Lv0/B;

    move-result-object v10

    invoke-static {v6, v10}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lx0/a;

    if-eqz v6, :cond_11

    .line 48
    sget-object v10, Lx0/a;->q:Lx0/a;

    if-ne v6, v10, :cond_f

    .line 49
    invoke-virtual {v2, v7}, Lg1/B;->t0(Z)V

    goto :goto_5

    .line 50
    :cond_f
    sget-object v10, Lx0/a;->r:Lx0/a;

    if-ne v6, v10, :cond_10

    .line 51
    invoke-virtual {v2, v9}, Lg1/B;->t0(Z)V

    .line 52
    :cond_10
    :goto_5
    sget-object v6, LMa/D;->a:LMa/D;

    .line 53
    :cond_11
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v8}, Lv0/x;->C()Lv0/B;

    move-result-object v10

    invoke-static {v6, v10}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    if-eqz v6, :cond_14

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    .line 54
    sget-object v10, Lv0/g;->b:Lv0/g$a;

    invoke-virtual {v10}, Lv0/g$a;->h()I

    move-result v10

    if-nez v5, :cond_12

    move v10, v9

    goto :goto_6

    :cond_12
    invoke-virtual {v5}, Lv0/g;->p()I

    move-result v11

    invoke-static {v11, v10}, Lv0/g;->m(II)Z

    move-result v10

    :goto_6
    if-eqz v10, :cond_13

    .line 55
    invoke-virtual {v2, v6}, Lg1/B;->Y0(Z)V

    goto :goto_7

    .line 56
    :cond_13
    invoke-virtual {v2, v6}, Lg1/B;->t0(Z)V

    .line 57
    :goto_7
    sget-object v6, LMa/D;->a:LMa/D;

    .line 58
    :cond_14
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v6}, Lv0/l;->B()Z

    move-result v6

    if-eqz v6, :cond_15

    .line 59
    invoke-virtual {v3}, Lv0/s;->v()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_17

    .line 60
    :cond_15
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    .line 61
    invoke-virtual {v8}, Lv0/x;->d()Lv0/B;

    move-result-object v11

    invoke-static {v6, v11}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    if-eqz v6, :cond_16

    .line 62
    invoke-static {v6}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    goto :goto_8

    :cond_16
    const/4 v6, 0x0

    .line 63
    :goto_8
    invoke-virtual {v2, v6}, Lg1/B;->y0(Ljava/lang/CharSequence;)V

    .line 64
    :cond_17
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v8}, Lv0/x;->F()Lv0/B;

    move-result-object v8

    invoke-static {v6, v8}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    if-eqz v6, :cond_1a

    move-object v8, v3

    :goto_9
    if-eqz v8, :cond_19

    .line 65
    invoke-virtual {v8}, Lv0/s;->y()Lv0/l;

    move-result-object v11

    sget-object v13, Lv0/y;->a:Lv0/y;

    invoke-virtual {v13}, Lv0/y;->b()Lv0/B;

    move-result-object v14

    invoke-virtual {v11, v14}, Lv0/l;->n(Lv0/B;)Z

    move-result v11

    if-eqz v11, :cond_18

    .line 66
    invoke-virtual {v8}, Lv0/s;->y()Lv0/l;

    move-result-object v8

    invoke-virtual {v13}, Lv0/y;->b()Lv0/B;

    move-result-object v11

    invoke-virtual {v8, v11}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    goto :goto_a

    .line 67
    :cond_18
    invoke-virtual {v8}, Lv0/s;->t()Lv0/s;

    move-result-object v8

    goto :goto_9

    :cond_19
    move v8, v9

    :goto_a
    if-eqz v8, :cond_1a

    .line 68
    invoke-virtual {v2, v6}, Lg1/B;->j1(Ljava/lang/String;)V

    .line 69
    :cond_1a
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    sget-object v8, Lv0/x;->a:Lv0/x;

    invoke-virtual {v8}, Lv0/x;->j()Lv0/B;

    move-result-object v11

    invoke-static {v6, v11}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LMa/D;

    if-eqz v6, :cond_1b

    .line 70
    invoke-virtual {v2, v7}, Lg1/B;->G0(Z)V

    .line 71
    sget-object v6, LMa/D;->a:LMa/D;

    :cond_1b
    if-eq v1, v12, :cond_1d

    .line 72
    iget-object v6, v0, Landroidx/compose/ui/platform/x;->O:Lq/D;

    invoke-virtual {v3}, Lv0/s;->q()I

    move-result v11

    invoke-virtual {v6, v11, v12}, Lq/j;->e(II)I

    move-result v6

    if-eq v6, v12, :cond_1c

    .line 73
    invoke-virtual {v2, v6}, Lg1/B;->A0(I)V

    sget-object v6, LMa/D;->a:LMa/D;

    goto :goto_b

    .line 74
    :cond_1c
    const-string v6, "AccessibilityDelegate"

    .line 75
    const-string v11, "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?"

    .line 76
    invoke-static {v6, v11}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 77
    :cond_1d
    :goto_b
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v8}, Lv0/x;->y()Lv0/B;

    move-result-object v11

    invoke-virtual {v6, v11}, Lv0/l;->n(Lv0/B;)Z

    move-result v6

    invoke-virtual {v2, v6}, Lg1/B;->T0(Z)V

    .line 78
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v8}, Lv0/x;->q()Lv0/B;

    move-result-object v11

    invoke-virtual {v6, v11}, Lv0/l;->n(Lv0/B;)Z

    move-result v6

    invoke-virtual {v2, v6}, Lg1/B;->B0(Z)V

    .line 79
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v8}, Lv0/x;->w()Lv0/B;

    move-result-object v11

    invoke-static {v6, v11}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    if-eqz v6, :cond_1e

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    goto :goto_c

    :cond_1e
    move v6, v12

    .line 80
    :goto_c
    invoke-virtual {v2, v6}, Lg1/B;->N0(I)V

    .line 81
    invoke-static {v3}, Landroidx/compose/ui/platform/y;->b(Lv0/s;)Z

    move-result v6

    invoke-virtual {v2, v6}, Lg1/B;->C0(Z)V

    .line 82
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v8}, Lv0/x;->i()Lv0/B;

    move-result-object v11

    invoke-virtual {v6, v11}, Lv0/l;->n(Lv0/B;)Z

    move-result v6

    invoke-virtual {v2, v6}, Lg1/B;->E0(Z)V

    .line 83
    invoke-virtual {v2}, Lg1/B;->T()Z

    move-result v6

    const/4 v11, 0x2

    if-eqz v6, :cond_20

    .line 84
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v8}, Lv0/x;->i()Lv0/B;

    move-result-object v13

    invoke-virtual {v6, v13}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-virtual {v2, v6}, Lg1/B;->F0(Z)V

    .line 85
    invoke-virtual {v2}, Lg1/B;->U()Z

    move-result v6

    if-eqz v6, :cond_1f

    .line 86
    invoke-virtual {v2, v11}, Lg1/B;->a(I)V

    .line 87
    iput v1, v0, Landroidx/compose/ui/platform/x;->q:I

    goto :goto_d

    .line 88
    :cond_1f
    invoke-virtual {v2, v7}, Lg1/B;->a(I)V

    .line 89
    :cond_20
    :goto_d
    invoke-static {v3}, Lv0/w;->c(Lv0/s;)Z

    move-result v6

    xor-int/2addr v6, v7

    invoke-virtual {v2, v6}, Lg1/B;->k1(Z)V

    .line 90
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v8}, Lv0/x;->v()Lv0/B;

    move-result-object v13

    invoke-static {v6, v13}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lv0/d;

    if-eqz v6, :cond_23

    invoke-virtual {v6}, Lv0/d;->i()I

    move-result v6

    .line 91
    sget-object v13, Lv0/d;->b:Lv0/d$a;

    invoke-virtual {v13}, Lv0/d$a;->b()I

    move-result v14

    invoke-static {v6, v14}, Lv0/d;->f(II)Z

    move-result v14

    if-eqz v14, :cond_22

    :cond_21
    move v6, v7

    goto :goto_e

    .line 92
    :cond_22
    invoke-virtual {v13}, Lv0/d$a;->a()I

    move-result v13

    invoke-static {v6, v13}, Lv0/d;->f(II)Z

    move-result v6

    if-eqz v6, :cond_21

    move v6, v11

    .line 93
    :goto_e
    invoke-virtual {v2, v6}, Lg1/B;->L0(I)V

    .line 94
    sget-object v6, LMa/D;->a:LMa/D;

    .line 95
    :cond_23
    invoke-virtual {v2, v9}, Lg1/B;->v0(Z)V

    .line 96
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    sget-object v13, Lv0/k;->a:Lv0/k;

    invoke-virtual {v13}, Lv0/k;->k()Lv0/B;

    move-result-object v14

    invoke-static {v6, v14}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lv0/a;

    if-eqz v6, :cond_2b

    .line 97
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v14

    invoke-virtual {v8}, Lv0/x;->C()Lv0/B;

    move-result-object v15

    invoke-static {v14, v15}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v14

    sget-object v15, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v14, v15}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    .line 98
    sget-object v15, Lv0/g;->b:Lv0/g$a;

    move/from16 v16, v11

    invoke-virtual {v15}, Lv0/g$a;->h()I

    move-result v11

    if-nez v5, :cond_24

    move v11, v9

    goto :goto_f

    :cond_24
    invoke-virtual {v5}, Lv0/g;->p()I

    move-result v12

    invoke-static {v12, v11}, Lv0/g;->m(II)Z

    move-result v11

    :goto_f
    if-nez v11, :cond_27

    invoke-virtual {v15}, Lv0/g$a;->f()I

    move-result v11

    if-nez v5, :cond_25

    move v5, v9

    goto :goto_10

    :cond_25
    invoke-virtual {v5}, Lv0/g;->p()I

    move-result v5

    invoke-static {v5, v11}, Lv0/g;->m(II)Z

    move-result v5

    :goto_10
    if-eqz v5, :cond_26

    goto :goto_11

    :cond_26
    move v5, v9

    goto :goto_12

    :cond_27
    :goto_11
    move v5, v7

    :goto_12
    if-eqz v5, :cond_29

    if-eqz v5, :cond_28

    if-nez v14, :cond_28

    goto :goto_13

    :cond_28
    move v5, v9

    goto :goto_14

    :cond_29
    :goto_13
    move v5, v7

    .line 99
    :goto_14
    invoke-virtual {v2, v5}, Lg1/B;->v0(Z)V

    .line 100
    invoke-static {v3}, Landroidx/compose/ui/platform/y;->b(Lv0/s;)Z

    move-result v5

    if-eqz v5, :cond_2a

    invoke-virtual {v2}, Lg1/B;->P()Z

    move-result v5

    if-eqz v5, :cond_2a

    .line 101
    new-instance v5, Lg1/B$a;

    const/16 v11, 0x10

    invoke-virtual {v6}, Lv0/a;->b()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v11, v6}, Lg1/B$a;-><init>(ILjava/lang/CharSequence;)V

    .line 102
    invoke-virtual {v2, v5}, Lg1/B;->b(Lg1/B$a;)V

    .line 103
    :cond_2a
    sget-object v5, LMa/D;->a:LMa/D;

    goto :goto_15

    :cond_2b
    move/from16 v16, v11

    .line 104
    :goto_15
    invoke-virtual {v2, v9}, Lg1/B;->M0(Z)V

    .line 105
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v13}, Lv0/k;->m()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/a;

    if-eqz v5, :cond_2d

    .line 106
    invoke-virtual {v2, v7}, Lg1/B;->M0(Z)V

    .line 107
    invoke-static {v3}, Landroidx/compose/ui/platform/y;->b(Lv0/s;)Z

    move-result v6

    if-eqz v6, :cond_2c

    .line 108
    new-instance v6, Lg1/B$a;

    const/16 v11, 0x20

    .line 109
    invoke-virtual {v5}, Lv0/a;->b()Ljava/lang/String;

    move-result-object v5

    .line 110
    invoke-direct {v6, v11, v5}, Lg1/B$a;-><init>(ILjava/lang/CharSequence;)V

    .line 111
    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    .line 112
    :cond_2c
    sget-object v5, LMa/D;->a:LMa/D;

    .line 113
    :cond_2d
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v13}, Lv0/k;->c()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/a;

    if-eqz v5, :cond_2e

    .line 114
    new-instance v6, Lg1/B$a;

    const/16 v11, 0x4000

    invoke-virtual {v5}, Lv0/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v11, v5}, Lg1/B$a;-><init>(ILjava/lang/CharSequence;)V

    .line 115
    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    .line 116
    sget-object v5, LMa/D;->a:LMa/D;

    .line 117
    :cond_2e
    invoke-static {v3}, Landroidx/compose/ui/platform/y;->b(Lv0/s;)Z

    move-result v5

    if-eqz v5, :cond_33

    .line 118
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v13}, Lv0/k;->x()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/a;

    if-eqz v5, :cond_2f

    .line 119
    new-instance v6, Lg1/B$a;

    const/high16 v11, 0x200000

    invoke-virtual {v5}, Lv0/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v11, v5}, Lg1/B$a;-><init>(ILjava/lang/CharSequence;)V

    .line 120
    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    .line 121
    sget-object v5, LMa/D;->a:LMa/D;

    .line 122
    :cond_2f
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v13}, Lv0/k;->l()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/a;

    if-eqz v5, :cond_30

    .line 123
    new-instance v6, Lg1/B$a;

    const v11, 0x1020054

    invoke-virtual {v5}, Lv0/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v11, v5}, Lg1/B$a;-><init>(ILjava/lang/CharSequence;)V

    .line 124
    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    .line 125
    sget-object v5, LMa/D;->a:LMa/D;

    .line 126
    :cond_30
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v13}, Lv0/k;->e()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/a;

    if-eqz v5, :cond_31

    .line 127
    new-instance v6, Lg1/B$a;

    const/high16 v11, 0x10000

    invoke-virtual {v5}, Lv0/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v11, v5}, Lg1/B$a;-><init>(ILjava/lang/CharSequence;)V

    .line 128
    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    .line 129
    sget-object v5, LMa/D;->a:LMa/D;

    .line 130
    :cond_31
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v13}, Lv0/k;->r()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/a;

    if-eqz v5, :cond_33

    .line 131
    invoke-virtual {v2}, Lg1/B;->U()Z

    move-result v6

    if-eqz v6, :cond_32

    iget-object v6, v0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v6}, Landroidx/compose/ui/platform/AndroidComposeView;->getClipboardManager()Landroidx/compose/ui/platform/l;

    move-result-object v6

    invoke-virtual {v6}, Landroidx/compose/ui/platform/l;->a()Z

    move-result v6

    if-eqz v6, :cond_32

    .line 132
    new-instance v6, Lg1/B$a;

    const v11, 0x8000

    .line 133
    invoke-virtual {v5}, Lv0/a;->b()Ljava/lang/String;

    move-result-object v5

    .line 134
    invoke-direct {v6, v11, v5}, Lg1/B$a;-><init>(ILjava/lang/CharSequence;)V

    .line 135
    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    .line 136
    :cond_32
    sget-object v5, LMa/D;->a:LMa/D;

    .line 137
    :cond_33
    invoke-direct {v0, v3}, Landroidx/compose/ui/platform/x;->c0(Lv0/s;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_35

    .line 138
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    move-result v5

    if-nez v5, :cond_34

    goto :goto_16

    :cond_34
    move v5, v9

    goto :goto_17

    :cond_35
    :goto_16
    move v5, v7

    :goto_17
    if-nez v5, :cond_39

    .line 139
    invoke-direct {v0, v3}, Landroidx/compose/ui/platform/x;->a0(Lv0/s;)I

    move-result v5

    .line 140
    invoke-direct {v0, v3}, Landroidx/compose/ui/platform/x;->Z(Lv0/s;)I

    move-result v6

    .line 141
    invoke-virtual {v2, v5, v6}, Lg1/B;->e1(II)V

    .line 142
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v13}, Lv0/k;->w()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/a;

    .line 143
    new-instance v6, Lg1/B$a;

    if-eqz v5, :cond_36

    .line 144
    invoke-virtual {v5}, Lv0/a;->b()Ljava/lang/String;

    move-result-object v5

    goto :goto_18

    :cond_36
    const/4 v5, 0x0

    :goto_18
    const/high16 v11, 0x20000

    .line 145
    invoke-direct {v6, v11, v5}, Lg1/B$a;-><init>(ILjava/lang/CharSequence;)V

    .line 146
    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    const/16 v5, 0x100

    .line 147
    invoke-virtual {v2, v5}, Lg1/B;->a(I)V

    const/16 v5, 0x200

    .line 148
    invoke-virtual {v2, v5}, Lg1/B;->a(I)V

    const/16 v5, 0xb

    .line 149
    invoke-virtual {v2, v5}, Lg1/B;->O0(I)V

    .line 150
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v8}, Lv0/x;->d()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    if-eqz v5, :cond_38

    .line 151
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_37

    goto :goto_19

    :cond_37
    move v5, v9

    goto :goto_1a

    :cond_38
    :goto_19
    move v5, v7

    :goto_1a
    if-eqz v5, :cond_39

    .line 152
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v13}, Lv0/k;->i()Lv0/B;

    move-result-object v6

    invoke-virtual {v5, v6}, Lv0/l;->n(Lv0/B;)Z

    move-result v5

    if-eqz v5, :cond_39

    .line 153
    invoke-static {v3}, Landroidx/compose/ui/platform/y;->c(Lv0/s;)Z

    move-result v5

    if-nez v5, :cond_39

    .line 154
    invoke-virtual {v2}, Lg1/B;->z()I

    move-result v5

    or-int/lit8 v5, v5, 0x14

    .line 155
    invoke-virtual {v2, v5}, Lg1/B;->O0(I)V

    .line 156
    :cond_39
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1a

    if-lt v5, v6, :cond_45

    .line 157
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 158
    const-string v6, "androidx.compose.ui.semantics.id"

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 159
    invoke-virtual {v2}, Lg1/B;->F()Ljava/lang/CharSequence;

    move-result-object v6

    if-eqz v6, :cond_3b

    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    move-result v6

    if-nez v6, :cond_3a

    goto :goto_1b

    :cond_3a
    move v6, v9

    goto :goto_1c

    :cond_3b
    :goto_1b
    move v6, v7

    :goto_1c
    if-nez v6, :cond_3c

    .line 160
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v13}, Lv0/k;->i()Lv0/B;

    move-result-object v11

    invoke-virtual {v6, v11}, Lv0/l;->n(Lv0/B;)Z

    move-result v6

    if-eqz v6, :cond_3c

    .line 161
    const-string v6, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 162
    :cond_3c
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v8}, Lv0/x;->F()Lv0/B;

    move-result-object v11

    invoke-virtual {v6, v11}, Lv0/l;->n(Lv0/B;)Z

    move-result v6

    if-eqz v6, :cond_3d

    .line 163
    const-string v6, "androidx.compose.ui.semantics.testTag"

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 164
    :cond_3d
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v8}, Lv0/x;->D()Lv0/B;

    move-result-object v8

    invoke-virtual {v6, v8}, Lv0/l;->n(Lv0/B;)Z

    move-result v6

    if-eqz v6, :cond_3e

    .line 165
    const-string v6, "androidx.compose.ui.semantics.shapeType"

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 166
    const-string v6, "androidx.compose.ui.semantics.shapeRect"

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 167
    const-string v6, "androidx.compose.ui.semantics.shapeCorners"

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 168
    const-string v6, "androidx.compose.ui.semantics.shapeRegion"

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 169
    :cond_3e
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v6

    invoke-virtual {v6}, Lv0/l;->r()Lq/b0;

    move-result-object v6

    if-eqz v6, :cond_44

    .line 170
    iget-object v8, v6, Lq/b0;->b:[Ljava/lang/Object;

    .line 171
    iget-object v6, v6, Lq/b0;->a:[J

    .line 172
    array-length v11, v6

    add-int/lit8 v11, v11, -0x2

    if-ltz v11, :cond_43

    move v12, v9

    .line 173
    :goto_1d
    aget-wide v13, v6, v12

    not-long v9, v13

    const/16 v17, 0x7

    shl-long v9, v9, v17

    and-long/2addr v9, v13

    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long v9, v9, v17

    cmp-long v9, v9, v17

    if-eqz v9, :cond_42

    sub-int v9, v12, v11

    not-int v9, v9

    ushr-int/lit8 v9, v9, 0x1f

    const/16 v10, 0x8

    rsub-int/lit8 v9, v9, 0x8

    const/4 v15, 0x0

    :goto_1e
    if-ge v15, v9, :cond_41

    const-wide/16 v18, 0xff

    and-long v18, v13, v18

    const-wide/16 v20, 0x80

    cmp-long v18, v18, v20

    if-gez v18, :cond_3f

    move/from16 v18, v7

    goto :goto_1f

    :cond_3f
    const/16 v18, 0x0

    :goto_1f
    if-eqz v18, :cond_40

    shl-int/lit8 v18, v12, 0x3

    add-int v18, v18, v15

    .line 174
    aget-object v18, v8, v18

    check-cast v18, Lv0/B;

    .line 175
    invoke-virtual/range {v18 .. v18}, Lv0/B;->a()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_40

    invoke-interface {v5, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object v7, LMa/D;->a:LMa/D;

    :cond_40
    shr-long/2addr v13, v10

    add-int/lit8 v15, v15, 0x1

    const/4 v7, 0x1

    goto :goto_1e

    :cond_41
    if-ne v9, v10, :cond_43

    :cond_42
    if-eq v12, v11, :cond_43

    add-int/lit8 v12, v12, 0x1

    const/4 v7, 0x1

    const/4 v9, 0x0

    goto :goto_1d

    .line 176
    :cond_43
    sget-object v6, LMa/D;->a:LMa/D;

    .line 177
    :cond_44
    invoke-virtual {v2, v5}, Lg1/B;->o0(Ljava/util/List;)V

    .line 178
    :cond_45
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    sget-object v6, Lv0/x;->a:Lv0/x;

    invoke-virtual {v6}, Lv0/x;->z()Lv0/B;

    move-result-object v7

    invoke-static {v5, v7}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/f;

    if-eqz v5, :cond_49

    .line 179
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v7

    sget-object v8, Lv0/k;->a:Lv0/k;

    invoke-virtual {v8}, Lv0/k;->v()Lv0/B;

    move-result-object v9

    invoke-virtual {v7, v9}, Lv0/l;->n(Lv0/B;)Z

    move-result v7

    if-eqz v7, :cond_46

    .line 180
    const-string v7, "android.widget.SeekBar"

    invoke-virtual {v2, v7}, Lg1/B;->u0(Ljava/lang/CharSequence;)V

    goto :goto_20

    .line 181
    :cond_46
    const-string v7, "android.widget.ProgressBar"

    invoke-virtual {v2, v7}, Lg1/B;->u0(Ljava/lang/CharSequence;)V

    .line 182
    :goto_20
    sget-object v7, Lv0/f;->d:Lv0/f$a;

    invoke-virtual {v7}, Lv0/f$a;->a()Lv0/f;

    move-result-object v7

    if-eq v5, v7, :cond_47

    .line 183
    invoke-virtual {v5}, Lv0/f;->c()Lhb/b;

    move-result-object v7

    invoke-interface {v7}, Lhb/c;->b()Ljava/lang/Comparable;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    .line 184
    invoke-virtual {v5}, Lv0/f;->c()Lhb/b;

    move-result-object v9

    invoke-interface {v9}, Lhb/c;->a()Ljava/lang/Comparable;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    .line 185
    invoke-virtual {v5}, Lv0/f;->b()F

    move-result v10

    const/4 v11, 0x1

    .line 186
    invoke-static {v11, v7, v9, v10}, Lg1/B$g;->d(IFFF)Lg1/B$g;

    move-result-object v7

    .line 187
    invoke-virtual {v2, v7}, Lg1/B;->U0(Lg1/B$g;)V

    .line 188
    :cond_47
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v7

    invoke-virtual {v8}, Lv0/k;->v()Lv0/B;

    move-result-object v8

    invoke-virtual {v7, v8}, Lv0/l;->n(Lv0/B;)Z

    move-result v7

    if-eqz v7, :cond_49

    .line 189
    invoke-static {v3}, Landroidx/compose/ui/platform/y;->b(Lv0/s;)Z

    move-result v7

    if-eqz v7, :cond_49

    .line 190
    invoke-virtual {v5}, Lv0/f;->b()F

    move-result v7

    .line 191
    invoke-virtual {v5}, Lv0/f;->c()Lhb/b;

    move-result-object v8

    invoke-interface {v8}, Lhb/c;->a()Ljava/lang/Comparable;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-virtual {v5}, Lv0/f;->c()Lhb/b;

    move-result-object v9

    invoke-interface {v9}, Lhb/c;->b()Ljava/lang/Comparable;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    invoke-static {v8, v9}, Lhb/g;->d(FF)F

    move-result v8

    cmpg-float v7, v7, v8

    if-gez v7, :cond_48

    .line 192
    sget-object v7, Lg1/B$a;->q:Lg1/B$a;

    invoke-virtual {v2, v7}, Lg1/B;->b(Lg1/B$a;)V

    .line 193
    :cond_48
    invoke-virtual {v5}, Lv0/f;->b()F

    move-result v7

    .line 194
    invoke-virtual {v5}, Lv0/f;->c()Lhb/b;

    move-result-object v8

    invoke-interface {v8}, Lhb/c;->b()Ljava/lang/Comparable;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-virtual {v5}, Lv0/f;->c()Lhb/b;

    move-result-object v5

    invoke-interface {v5}, Lhb/c;->a()Ljava/lang/Comparable;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v8, v5}, Lhb/g;->h(FF)F

    move-result v5

    cmpl-float v5, v7, v5

    if-lez v5, :cond_49

    .line 195
    sget-object v5, Lg1/B$a;->r:Lg1/B$a;

    invoke-virtual {v2, v5}, Lg1/B;->b(Lg1/B$a;)V

    .line 196
    :cond_49
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 197
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/platform/x$b;->a(Lg1/B;Lv0/s;)V

    .line 198
    invoke-static {v3, v2}, Lp0/a;->b(Lv0/s;Lg1/B;)V

    .line 199
    invoke-static {v3, v2}, Lp0/a;->c(Lv0/s;Lg1/B;)V

    .line 200
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v7

    invoke-virtual {v6}, Lv0/x;->l()Lv0/B;

    move-result-object v8

    invoke-static {v7, v8}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 201
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v7

    sget-object v8, Lv0/k;->a:Lv0/k;

    invoke-virtual {v8}, Lv0/k;->t()Lv0/B;

    move-result-object v9

    invoke-static {v7, v9}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lv0/a;

    .line 202
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v7

    invoke-virtual {v6}, Lv0/x;->L()Lv0/B;

    move-result-object v9

    invoke-static {v7, v9}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    const/16 v7, 0x1d

    if-lt v5, v7, :cond_4a

    .line 203
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/platform/x$c;->a(Lg1/B;Lv0/s;)V

    .line 204
    :cond_4a
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v6}, Lv0/x;->x()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v2, v5}, Lg1/B;->Q0(Ljava/lang/CharSequence;)V

    .line 205
    invoke-static {v3}, Landroidx/compose/ui/platform/y;->b(Lv0/s;)Z

    move-result v5

    if-eqz v5, :cond_54

    .line 206
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v8}, Lv0/k;->g()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/a;

    if-eqz v5, :cond_4b

    .line 207
    new-instance v6, Lg1/B$a;

    const/high16 v7, 0x40000

    invoke-virtual {v5}, Lv0/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v7, v5}, Lg1/B$a;-><init>(ILjava/lang/CharSequence;)V

    .line 208
    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    .line 209
    sget-object v5, LMa/D;->a:LMa/D;

    .line 210
    :cond_4b
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v8}, Lv0/k;->b()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/a;

    if-eqz v5, :cond_4c

    .line 211
    new-instance v6, Lg1/B$a;

    const/high16 v7, 0x80000

    invoke-virtual {v5}, Lv0/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v7, v5}, Lg1/B$a;-><init>(ILjava/lang/CharSequence;)V

    .line 212
    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    .line 213
    sget-object v5, LMa/D;->a:LMa/D;

    .line 214
    :cond_4c
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v8}, Lv0/k;->f()Lv0/B;

    move-result-object v6

    invoke-static {v5, v6}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lv0/a;

    if-eqz v5, :cond_4d

    .line 215
    new-instance v6, Lg1/B$a;

    const/high16 v7, 0x100000

    invoke-virtual {v5}, Lv0/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v7, v5}, Lg1/B$a;-><init>(ILjava/lang/CharSequence;)V

    .line 216
    invoke-virtual {v2, v6}, Lg1/B;->b(Lg1/B$a;)V

    .line 217
    sget-object v5, LMa/D;->a:LMa/D;

    .line 218
    :cond_4d
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v8}, Lv0/k;->d()Lv0/B;

    move-result-object v6

    invoke-virtual {v5, v6}, Lv0/l;->n(Lv0/B;)Z

    move-result v5

    if-eqz v5, :cond_54

    .line 219
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v5

    invoke-virtual {v8}, Lv0/k;->d()Lv0/B;

    move-result-object v6

    invoke-virtual {v5, v6}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 220
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    sget-object v7, Landroidx/compose/ui/platform/x;->U:Lq/l;

    .line 221
    iget v8, v7, Lq/l;->b:I

    if-ge v6, v8, :cond_53

    .line 222
    new-instance v6, Lq/g0;

    const/4 v8, 0x0

    const/4 v11, 0x1

    const/4 v15, 0x0

    invoke-direct {v6, v15, v11, v8}, Lq/g0;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 223
    invoke-static {}, Lq/T;->b()Lq/K;

    move-result-object v9

    .line 224
    iget-object v10, v0, Landroidx/compose/ui/platform/x;->x:Lq/g0;

    invoke-virtual {v10, v1}, Lq/g0;->f(I)Z

    move-result v10

    if-eqz v10, :cond_51

    .line 225
    iget-object v10, v0, Landroidx/compose/ui/platform/x;->x:Lq/g0;

    invoke-virtual {v10, v1}, Lq/g0;->g(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lq/K;

    .line 226
    new-instance v12, Lq/E;

    invoke-direct {v12, v15, v11, v8}, Lq/E;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 227
    iget-object v8, v7, Lq/l;->a:[I

    .line 228
    iget v7, v7, Lq/l;->b:I

    const/4 v11, 0x0

    :goto_21
    if-ge v11, v7, :cond_4e

    .line 229
    aget v13, v8, v11

    .line 230
    invoke-virtual {v12, v13}, Lq/E;->f(I)Z

    add-int/lit8 v11, v11, 0x1

    goto :goto_21

    .line 231
    :cond_4e
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 232
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v8

    if-gtz v8, :cond_50

    .line 233
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v5

    if-gtz v5, :cond_4f

    goto :goto_22

    :cond_4f
    const/4 v15, 0x0

    .line 234
    invoke-interface {v7, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 235
    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 236
    invoke-virtual {v12, v15}, Lq/l;->b(I)I

    const/16 v16, 0x0

    .line 237
    throw v16

    :cond_50
    const/4 v15, 0x0

    const/16 v16, 0x0

    .line 238
    invoke-interface {v5, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 239
    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 240
    invoke-static {v10}, Lbb/n;->d(Ljava/lang/Object;)V

    throw v16

    .line 241
    :cond_51
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v8

    if-gtz v8, :cond_52

    .line 242
    :goto_22
    iget-object v5, v0, Landroidx/compose/ui/platform/x;->w:Lq/g0;

    invoke-virtual {v5, v1, v6}, Lq/g0;->k(ILjava/lang/Object;)V

    .line 243
    iget-object v5, v0, Landroidx/compose/ui/platform/x;->x:Lq/g0;

    invoke-virtual {v5, v1, v9}, Lq/g0;->k(ILjava/lang/Object;)V

    goto :goto_23

    :cond_52
    const/4 v15, 0x0

    .line 244
    invoke-interface {v5, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 245
    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 246
    invoke-virtual {v7, v15}, Lq/l;->b(I)I

    const/16 v16, 0x0

    .line 247
    throw v16

    .line 248
    :cond_53
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 249
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Can\'t have more than "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    iget v3, v7, Lq/l;->b:I

    .line 251
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 252
    const-string v3, " custom actions for one widget"

    .line 253
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 254
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 255
    :cond_54
    :goto_23
    invoke-static {v3, v4}, Landroidx/compose/ui/platform/y;->i(Lv0/s;Landroid/content/res/Resources;)Z

    move-result v4

    invoke-virtual {v2, v4}, Lg1/B;->W0(Z)V

    .line 256
    iget-object v4, v0, Landroidx/compose/ui/platform/x;->G:Lq/D;

    const/4 v5, -0x1

    invoke-virtual {v4, v1, v5}, Lq/j;->e(II)I

    move-result v4

    if-eq v4, v5, :cond_56

    .line 257
    iget-object v5, v0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v5}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui_release()Landroidx/compose/ui/platform/W;

    move-result-object v5

    invoke-static {v5, v4}, Landroidx/compose/ui/platform/U0;->d(Landroidx/compose/ui/platform/W;I)Landroid/view/View;

    move-result-object v5

    if-eqz v5, :cond_55

    .line 258
    invoke-virtual {v2, v5}, Lg1/B;->h1(Landroid/view/View;)V

    goto :goto_24

    .line 259
    :cond_55
    iget-object v5, v0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v2, v5, v4}, Lg1/B;->i1(Landroid/view/View;I)V

    .line 260
    :goto_24
    iget-object v4, v0, Landroidx/compose/ui/platform/x;->I:Ljava/lang/String;

    const/4 v8, 0x0

    .line 261
    invoke-direct {v0, v1, v2, v4, v8}, Landroidx/compose/ui/platform/x;->L(ILg1/B;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 262
    :cond_56
    iget-object v4, v0, Landroidx/compose/ui/platform/x;->H:Lq/D;

    const/4 v5, -0x1

    invoke-virtual {v4, v1, v5}, Lq/j;->e(II)I

    move-result v4

    if-eq v4, v5, :cond_57

    .line 263
    iget-object v5, v0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v5}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui_release()Landroidx/compose/ui/platform/W;

    move-result-object v5

    invoke-static {v5, v4}, Landroidx/compose/ui/platform/U0;->d(Landroidx/compose/ui/platform/W;I)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_57

    .line 264
    invoke-virtual {v2, v4}, Lg1/B;->g1(Landroid/view/View;)V

    .line 265
    iget-object v4, v0, Landroidx/compose/ui/platform/x;->J:Ljava/lang/String;

    const/4 v8, 0x0

    .line 266
    invoke-direct {v0, v1, v2, v4, v8}, Landroidx/compose/ui/platform/x;->L(ILg1/B;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 267
    :cond_57
    invoke-virtual {v3}, Lv0/s;->y()Lv0/l;

    move-result-object v1

    .line 268
    sget-object v3, Lv0/y;->a:Lv0/y;

    invoke-virtual {v3}, Lv0/y;->a()Lv0/B;

    move-result-object v3

    invoke-static {v1, v3}, Lv0/m;->a(Lv0/l;Lv0/B;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_58

    .line 269
    invoke-virtual {v2, v1}, Lg1/B;->u0(Ljava/lang/CharSequence;)V

    sget-object v1, LMa/D;->a:LMa/D;

    :cond_58
    return-void
.end method

.method public static final synthetic s(Landroidx/compose/ui/platform/x;I)Lg1/B;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->T(I)Lg1/B;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final s0(ILjava/util/List;)Z
    .locals 7

    .line 1
    invoke-static {p2, p1}, Landroidx/compose/ui/platform/U0;->a(Ljava/util/List;I)Landroidx/compose/ui/platform/S0;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance v0, Landroidx/compose/ui/platform/S0;

    .line 10
    .line 11
    iget-object v2, p0, Landroidx/compose/ui/platform/x;->Q:Ljava/util/List;

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move v1, p1

    .line 18
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/platform/S0;-><init>(ILjava/util/List;Ljava/lang/Float;Ljava/lang/Float;Lv0/i;Lv0/i;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    move-object p2, v0

    .line 23
    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->Q:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    return p1
.end method

.method public static final synthetic t(Landroidx/compose/ui/platform/x;)I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/compose/ui/platform/x;->p:I

    .line 2
    .line 3
    return p0
.end method

.method private final t0(I)Z
    .locals 7

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->l0()Z

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/platform/x;->h0(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_2

    .line 14
    .line 15
    iget v1, p0, Landroidx/compose/ui/platform/x;->p:I

    .line 16
    .line 17
    const/high16 v2, -0x80000000

    .line 18
    .line 19
    if-eq v1, v2, :cond_1

    .line 20
    .line 21
    const/16 v5, 0xc

    .line 22
    .line 23
    const/4 v6, 0x0

    .line 24
    const/high16 v2, 0x10000

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    move-object v0, p0

    .line 29
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    iput p1, p0, Landroidx/compose/ui/platform/x;->p:I

    .line 33
    .line 34
    iget-object v2, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 35
    .line 36
    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    .line 37
    .line 38
    .line 39
    const/16 v5, 0xc

    .line 40
    .line 41
    const/4 v6, 0x0

    .line 42
    const v2, 0x8000

    .line 43
    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    const/4 v4, 0x0

    .line 47
    move-object v0, p0

    .line 48
    move v1, p1

    .line 49
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/x;->A0(Landroidx/compose/ui/platform/x;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    return v0

    .line 54
    :cond_2
    return v2
.end method

.method public static final synthetic u(Landroidx/compose/ui/platform/x;)Landroid/view/accessibility/AccessibilityManager;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/x;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    return-object p0
.end method

.method private final u0(Landroidx/compose/ui/platform/S0;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/platform/S0;->y0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getSnapshotObserver()Lo0/p0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->R:Lkotlin/jvm/functions/Function1;

    .line 15
    .line 16
    new-instance v2, Landroidx/compose/ui/platform/x$i;

    .line 17
    .line 18
    invoke-direct {v2, p1, p0}, Landroidx/compose/ui/platform/x$i;-><init>(Landroidx/compose/ui/platform/S0;Landroidx/compose/ui/platform/x;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p1, v1, v2}, Lo0/p0;->h(Lo0/o0;Lkotlin/jvm/functions/Function1;Lab/a;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static final synthetic v(Landroidx/compose/ui/platform/x;)Lq/n;
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final v0(Landroidx/compose/ui/platform/x;)V
    .locals 4

    .line 1
    const-string v0, "measureAndLayout"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {v0, v3, v1, v2}, Lo0/n0;->y(Lo0/n0;ZILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, LMa/D;->a:LMa/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    .line 16
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 17
    .line 18
    .line 19
    const-string v0, "checkForSemanticsChanges"

    .line 20
    .line 21
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :try_start_1
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->Q()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    .line 27
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 28
    .line 29
    .line 30
    iput-boolean v3, p0, Landroidx/compose/ui/platform/x;->N:Z

    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :catchall_1
    move-exception p0

    .line 39
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 40
    .line 41
    .line 42
    throw p0
.end method

.method public static final synthetic w(Landroidx/compose/ui/platform/x;)Lg1/B;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/x;->r:Lg1/B;

    .line 2
    .line 3
    return-object p0
.end method

.method private final w0(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()Lv0/v;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lv0/v;->d()Lv0/s;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lv0/s;->q()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p1, -0x1

    .line 18
    :cond_0
    return p1
.end method

.method public static final synthetic x(Landroidx/compose/ui/platform/x;)Lg1/B;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/x;->s:Lg1/B;

    .line 2
    .line 3
    return-object p0
.end method

.method private final x0(Lv0/s;Landroidx/compose/ui/platform/T0;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {}, Lq/q;->b()Lq/G;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual/range {p1 .. p1}, Lv0/s;->v()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const/4 v4, 0x0

    .line 16
    move v5, v4

    .line 17
    :goto_0
    if-ge v5, v3, :cond_2

    .line 18
    .line 19
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    check-cast v6, Lv0/s;

    .line 24
    .line 25
    invoke-direct {v0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-virtual {v6}, Lv0/s;->q()I

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    invoke-virtual {v7, v8}, Lq/n;->a(I)Z

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    if-eqz v7, :cond_1

    .line 38
    .line 39
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/platform/T0;->a()Lq/G;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    invoke-virtual {v6}, Lv0/s;->q()I

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    invoke-virtual {v7, v8}, Lq/p;->a(I)Z

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    if-nez v7, :cond_0

    .line 52
    .line 53
    invoke-virtual/range {p1 .. p1}, Lv0/s;->s()Lo0/I;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->m0(Lo0/I;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    invoke-virtual {v6}, Lv0/s;->q()I

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    invoke-virtual {v1, v6}, Lq/G;->g(I)Z

    .line 66
    .line 67
    .line 68
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/platform/T0;->a()Lq/G;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    iget-object v3, v2, Lq/p;->b:[I

    .line 76
    .line 77
    iget-object v2, v2, Lq/p;->a:[J

    .line 78
    .line 79
    array-length v5, v2

    .line 80
    add-int/lit8 v5, v5, -0x2

    .line 81
    .line 82
    if-ltz v5, :cond_6

    .line 83
    .line 84
    move v6, v4

    .line 85
    :goto_1
    aget-wide v7, v2, v6

    .line 86
    .line 87
    not-long v9, v7

    .line 88
    const/4 v11, 0x7

    .line 89
    shl-long/2addr v9, v11

    .line 90
    and-long/2addr v9, v7

    .line 91
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    and-long/2addr v9, v11

    .line 97
    cmp-long v9, v9, v11

    .line 98
    .line 99
    if-eqz v9, :cond_5

    .line 100
    .line 101
    sub-int v9, v6, v5

    .line 102
    .line 103
    not-int v9, v9

    .line 104
    ushr-int/lit8 v9, v9, 0x1f

    .line 105
    .line 106
    const/16 v10, 0x8

    .line 107
    .line 108
    rsub-int/lit8 v9, v9, 0x8

    .line 109
    .line 110
    move v11, v4

    .line 111
    :goto_2
    if-ge v11, v9, :cond_4

    .line 112
    .line 113
    const-wide/16 v12, 0xff

    .line 114
    .line 115
    and-long/2addr v12, v7

    .line 116
    const-wide/16 v14, 0x80

    .line 117
    .line 118
    cmp-long v12, v12, v14

    .line 119
    .line 120
    if-gez v12, :cond_3

    .line 121
    .line 122
    shl-int/lit8 v12, v6, 0x3

    .line 123
    .line 124
    add-int/2addr v12, v11

    .line 125
    aget v12, v3, v12

    .line 126
    .line 127
    invoke-virtual {v1, v12}, Lq/p;->a(I)Z

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    if-nez v12, :cond_3

    .line 132
    .line 133
    invoke-virtual/range {p1 .. p1}, Lv0/s;->s()Lo0/I;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/x;->m0(Lo0/I;)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :cond_3
    shr-long/2addr v7, v10

    .line 142
    add-int/lit8 v11, v11, 0x1

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_4
    if-ne v9, v10, :cond_6

    .line 146
    .line 147
    :cond_5
    if-eq v6, v5, :cond_6

    .line 148
    .line 149
    add-int/lit8 v6, v6, 0x1

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_6
    invoke-virtual/range {p1 .. p1}, Lv0/s;->v()Ljava/util/List;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    :goto_3
    if-ge v4, v2, :cond_8

    .line 161
    .line 162
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    check-cast v3, Lv0/s;

    .line 167
    .line 168
    iget-object v5, v0, Landroidx/compose/ui/platform/x;->L:Lq/F;

    .line 169
    .line 170
    invoke-virtual {v3}, Lv0/s;->q()I

    .line 171
    .line 172
    .line 173
    move-result v6

    .line 174
    invoke-virtual {v5, v6}, Lq/n;->b(I)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    check-cast v5, Landroidx/compose/ui/platform/T0;

    .line 179
    .line 180
    if-eqz v5, :cond_7

    .line 181
    .line 182
    invoke-direct {v0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    invoke-virtual {v3}, Lv0/s;->q()I

    .line 187
    .line 188
    .line 189
    move-result v7

    .line 190
    invoke-virtual {v6, v7}, Lq/n;->a(I)Z

    .line 191
    .line 192
    .line 193
    move-result v6

    .line 194
    if-eqz v6, :cond_7

    .line 195
    .line 196
    invoke-direct {v0, v3, v5}, Landroidx/compose/ui/platform/x;->x0(Lv0/s;Landroidx/compose/ui/platform/T0;)V

    .line 197
    .line 198
    .line 199
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_8
    return-void
.end method

.method public static final synthetic y(Landroidx/compose/ui/platform/x;)Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/x;->j:Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;

    .line 2
    .line 3
    return-object p0
.end method

.method private final y0(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/x;->j0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v2, 0x800

    .line 14
    .line 15
    if-eq v0, v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const v2, 0x8000

    .line 22
    .line 23
    .line 24
    if-ne v0, v2, :cond_2

    .line 25
    .line 26
    :cond_1
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Landroidx/compose/ui/platform/x;->t:Z

    .line 28
    .line 29
    :cond_2
    :try_start_0
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->f:Lkotlin/jvm/functions/Function1;

    .line 30
    .line 31
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    iput-boolean v1, p0, Landroidx/compose/ui/platform/x;->t:Z

    .line 42
    .line 43
    return p1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    iput-boolean v1, p0, Landroidx/compose/ui/platform/x;->t:Z

    .line 46
    .line 47
    throw p1
.end method

.method public static final synthetic z(Landroidx/compose/ui/platform/x;)I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/compose/ui/platform/x;->q:I

    .line 2
    .line 3
    return p0
.end method

.method private final z0(IILjava/lang/Integer;Ljava/util/List;)Z
    .locals 9

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    if-eq p1, v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/platform/x;->j0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/platform/x;->S(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p3, :cond_1

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    if-eqz p4, :cond_2

    .line 26
    .line 27
    const/16 v7, 0x3e

    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    const-string v1, ","

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    move-object v0, p4

    .line 38
    invoke-static/range {v0 .. v8}, LM0/a;->d(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->y0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    return p1

    .line 50
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 51
    return p1
.end method


# virtual methods
.method public final I0(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/platform/x;->i:J

    .line 2
    .line 3
    return-void
.end method

.method public final N(LQa/e;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p1, Landroidx/compose/ui/platform/x$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/ui/platform/x$g;

    .line 7
    .line 8
    iget v1, v0, Landroidx/compose/ui/platform/x$g;->x:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/ui/platform/x$g;->x:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/ui/platform/x$g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/ui/platform/x$g;-><init>(Landroidx/compose/ui/platform/x;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/ui/platform/x$g;->v:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Landroidx/compose/ui/platform/x$g;->x:I

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    if-eq v2, v5, :cond_3

    .line 39
    .line 40
    if-ne v2, v4, :cond_2

    .line 41
    .line 42
    iget-object v2, v0, Landroidx/compose/ui/platform/x$g;->u:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v2, Lzc/i;

    .line 45
    .line 46
    iget-object v6, v0, Landroidx/compose/ui/platform/x$g;->t:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v6, Lq/G;

    .line 49
    .line 50
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    :cond_1
    move-object p1, v6

    .line 54
    goto :goto_1

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    goto/16 :goto_5

    .line 57
    .line 58
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p1

    .line 66
    :cond_3
    iget-object v2, v0, Landroidx/compose/ui/platform/x$g;->u:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v2, Lzc/i;

    .line 69
    .line 70
    iget-object v6, v0, Landroidx/compose/ui/platform/x$g;->t:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v6, Lq/G;

    .line 73
    .line 74
    :try_start_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :try_start_2
    new-instance p1, Lq/G;

    .line 82
    .line 83
    const/4 v2, 0x0

    .line 84
    invoke-direct {p1, v3, v5, v2}, Lq/G;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 85
    .line 86
    .line 87
    iget-object v2, p0, Landroidx/compose/ui/platform/x;->B:Lzc/g;

    .line 88
    .line 89
    invoke-interface {v2}, Lzc/v;->iterator()Lzc/i;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    :goto_1
    iput-object p1, v0, Landroidx/compose/ui/platform/x$g;->t:Ljava/lang/Object;

    .line 94
    .line 95
    iput-object v2, v0, Landroidx/compose/ui/platform/x$g;->u:Ljava/lang/Object;

    .line 96
    .line 97
    iput v5, v0, Landroidx/compose/ui/platform/x$g;->x:I

    .line 98
    .line 99
    invoke-interface {v2, v0}, Lzc/i;->a(LQa/e;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    if-ne v6, v1, :cond_5

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_5
    move-object v9, v6

    .line 107
    move-object v6, p1

    .line 108
    move-object p1, v9

    .line 109
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_8

    .line 116
    .line 117
    invoke-interface {v2}, Lzc/i;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Landroidx/compose/ui/platform/x;->j0()Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-eqz p1, :cond_7

    .line 125
    .line 126
    iget-object p1, p0, Landroidx/compose/ui/platform/x;->A:Lq/b;

    .line 127
    .line 128
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    move v7, v3

    .line 133
    :goto_3
    if-ge v7, p1, :cond_6

    .line 134
    .line 135
    iget-object v8, p0, Landroidx/compose/ui/platform/x;->A:Lq/b;

    .line 136
    .line 137
    invoke-virtual {v8, v7}, Lq/b;->y(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    check-cast v8, Lo0/I;

    .line 142
    .line 143
    invoke-direct {p0, v8, v6}, Landroidx/compose/ui/platform/x;->E0(Lo0/I;Lq/G;)V

    .line 144
    .line 145
    .line 146
    invoke-direct {p0, v8}, Landroidx/compose/ui/platform/x;->F0(Lo0/I;)V

    .line 147
    .line 148
    .line 149
    add-int/lit8 v7, v7, 0x1

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_6
    invoke-virtual {v6}, Lq/G;->i()V

    .line 153
    .line 154
    .line 155
    iget-boolean p1, p0, Landroidx/compose/ui/platform/x;->N:Z

    .line 156
    .line 157
    if-nez p1, :cond_7

    .line 158
    .line 159
    iput-boolean v5, p0, Landroidx/compose/ui/platform/x;->N:Z

    .line 160
    .line 161
    iget-object p1, p0, Landroidx/compose/ui/platform/x;->n:Landroid/os/Handler;

    .line 162
    .line 163
    iget-object v7, p0, Landroidx/compose/ui/platform/x;->P:Ljava/lang/Runnable;

    .line 164
    .line 165
    invoke-virtual {p1, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 166
    .line 167
    .line 168
    :cond_7
    iget-object p1, p0, Landroidx/compose/ui/platform/x;->A:Lq/b;

    .line 169
    .line 170
    invoke-virtual {p1}, Lq/b;->clear()V

    .line 171
    .line 172
    .line 173
    iget-object p1, p0, Landroidx/compose/ui/platform/x;->u:Lq/F;

    .line 174
    .line 175
    invoke-virtual {p1}, Lq/F;->g()V

    .line 176
    .line 177
    .line 178
    iget-object p1, p0, Landroidx/compose/ui/platform/x;->v:Lq/F;

    .line 179
    .line 180
    invoke-virtual {p1}, Lq/F;->g()V

    .line 181
    .line 182
    .line 183
    iget-wide v7, p0, Landroidx/compose/ui/platform/x;->i:J

    .line 184
    .line 185
    iput-object v6, v0, Landroidx/compose/ui/platform/x$g;->t:Ljava/lang/Object;

    .line 186
    .line 187
    iput-object v2, v0, Landroidx/compose/ui/platform/x$g;->u:Ljava/lang/Object;

    .line 188
    .line 189
    iput v4, v0, Landroidx/compose/ui/platform/x$g;->x:I

    .line 190
    .line 191
    invoke-static {v7, v8, v0}, Lxc/Y;->a(JLQa/e;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 195
    if-ne p1, v1, :cond_1

    .line 196
    .line 197
    :goto_4
    return-object v1

    .line 198
    :cond_8
    iget-object p1, p0, Landroidx/compose/ui/platform/x;->A:Lq/b;

    .line 199
    .line 200
    invoke-virtual {p1}, Lq/b;->clear()V

    .line 201
    .line 202
    .line 203
    sget-object p1, LMa/D;->a:LMa/D;

    .line 204
    .line 205
    return-object p1

    .line 206
    :goto_5
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->A:Lq/b;

    .line 207
    .line 208
    invoke-virtual {v0}, Lq/b;->clear()V

    .line 209
    .line 210
    .line 211
    throw p1
.end method

.method public final O(ZIJ)Z
    .locals 6

    .line 1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_0
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->b0()Lq/n;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    move-object v0, p0

    .line 26
    move v2, p1

    .line 27
    move v3, p2

    .line 28
    move-wide v4, p3

    .line 29
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/x;->P(Lq/n;ZIJ)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public final W(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/x;->l0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x7

    .line 14
    const/4 v3, 0x1

    .line 15
    const/high16 v4, -0x80000000

    .line 16
    .line 17
    if-eq v0, v2, :cond_3

    .line 18
    .line 19
    const/16 v2, 0x9

    .line 20
    .line 21
    if-eq v0, v2, :cond_3

    .line 22
    .line 23
    const/16 v2, 0xa

    .line 24
    .line 25
    if-eq v0, v2, :cond_1

    .line 26
    .line 27
    return v1

    .line 28
    :cond_1
    iget v0, p0, Landroidx/compose/ui/platform/x;->e:I

    .line 29
    .line 30
    if-eq v0, v4, :cond_2

    .line 31
    .line 32
    invoke-direct {p0, v4}, Landroidx/compose/ui/platform/x;->T0(I)V

    .line 33
    .line 34
    .line 35
    return v3

    .line 36
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui_release()Landroidx/compose/ui/platform/W;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, p1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    return p1

    .line 47
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/platform/x;->g0(FF)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 60
    .line 61
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui_release()Landroidx/compose/ui/platform/W;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1, p1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/x;->T0(I)V

    .line 70
    .line 71
    .line 72
    if-ne v0, v4, :cond_4

    .line 73
    .line 74
    return p1

    .line 75
    :cond_4
    return v3
.end method

.method public b(Landroid/view/View;)Lg1/C;
    .locals 0

    .line 1
    iget-object p1, p0, Landroidx/compose/ui/platform/x;->o:Landroidx/compose/ui/platform/x$e;

    .line 2
    .line 3
    return-object p1
.end method

.method public final f0()Landroidx/compose/ui/platform/AndroidComposeView;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g0(FF)I
    .locals 12

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {v0, v3, v1, v2}, Lo0/n0;->y(Lo0/n0;ZILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    new-instance v7, Lo0/w;

    .line 10
    .line 11
    invoke-direct {v7}, Lo0/w;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Lo0/I;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    int-to-long v0, p1

    .line 25
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    int-to-long p1, p1

    .line 30
    const/16 v2, 0x20

    .line 31
    .line 32
    shl-long/2addr v0, v2

    .line 33
    const-wide v5, 0xffffffffL

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    and-long/2addr p1, v5

    .line 39
    or-long/2addr p1, v0

    .line 40
    invoke-static {p1, p2}, LZ/e;->e(J)J

    .line 41
    .line 42
    .line 43
    move-result-wide v5

    .line 44
    const/16 v10, 0xc

    .line 45
    .line 46
    const/4 v11, 0x0

    .line 47
    const/4 v8, 0x0

    .line 48
    const/4 v9, 0x0

    .line 49
    invoke-static/range {v4 .. v11}, Lo0/I;->J0(Lo0/I;JLo0/w;IZILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v7}, LNa/u;->n(Ljava/util/List;)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    :goto_0
    const/4 p2, -0x1

    .line 57
    if-ge p2, p1, :cond_3

    .line 58
    .line 59
    invoke-virtual {v7, p1}, Lo0/w;->x(I)Landroidx/compose/ui/e$c;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-static {p2}, Lo0/k;->l(Lo0/j;)Lo0/I;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 68
    .line 69
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui_release()Landroidx/compose/ui/platform/W;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Landroidx/compose/ui/platform/W;->getLayoutNodeToHolder()Ljava/util/HashMap;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2}, Lo0/I;->q0()Lo0/b0;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const/16 v1, 0x8

    .line 89
    .line 90
    invoke-static {v1}, Lo0/f0;->a(I)I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-virtual {v0, v1}, Lo0/b0;->p(I)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_0

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_0
    invoke-virtual {p2}, Lo0/I;->w()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/x;->w0(I)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    invoke-static {p2, v3}, Lv0/t;->a(Lo0/I;Z)Lv0/s;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-static {p2}, Lv0/w;->d(Lv0/s;)Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-nez v1, :cond_1

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_1
    invoke-virtual {p2}, Lv0/s;->p()Lv0/l;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    sget-object v1, Lv0/x;->a:Lv0/x;

    .line 125
    .line 126
    invoke-virtual {v1}, Lv0/x;->u()Lv0/B;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {p2, v1}, Lv0/l;->n(Lv0/B;)Z

    .line 131
    .line 132
    .line 133
    move-result p2

    .line 134
    if-eqz p2, :cond_2

    .line 135
    .line 136
    :goto_1
    add-int/lit8 p1, p1, -0x1

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_2
    return v0

    .line 140
    :cond_3
    const/high16 p1, -0x80000000

    .line 141
    .line 142
    return p1
.end method

.method public final j0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/x;->h:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->l:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 25
    return v0
.end method

.method public final n0(Lo0/I;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/platform/x;->C:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/platform/x;->j0()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/x;->m0(Lo0/I;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final o0()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/platform/x;->C:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/platform/x;->j0()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-boolean v1, p0, Landroidx/compose/ui/platform/x;->N:Z

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    iput-boolean v0, p0, Landroidx/compose/ui/platform/x;->N:Z

    .line 15
    .line 16
    iget-object v0, p0, Landroidx/compose/ui/platform/x;->n:Landroid/os/Handler;

    .line 17
    .line 18
    iget-object v1, p0, Landroidx/compose/ui/platform/x;->P:Ljava/lang/Runnable;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
