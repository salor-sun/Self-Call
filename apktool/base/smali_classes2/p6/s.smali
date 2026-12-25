.class public final Lp6/s;
.super Lp6/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp6/s$a;,
        Lp6/s$b;
    }
.end annotation


# static fields
.field public static final o:Lp6/s$a;

.field private static final p:Ljava/lang/String;

.field private static final q:Lf1/f;


# instance fields
.field private i:Landroid/view/MotionEvent;

.field private j:Ljava/lang/String;

.field private k:S

.field private l:Ljava/util/List;

.field private m:Lp6/s$b;

.field private final n:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lp6/s$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lp6/s$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lp6/s;->o:Lp6/s$a;

    .line 8
    .line 9
    const-class v0, Lp6/s;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "getSimpleName(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lp6/s;->p:Ljava/lang/String;

    .line 21
    .line 22
    new-instance v0, Lf1/f;

    .line 23
    .line 24
    const/4 v1, 0x6

    .line 25
    invoke-direct {v0, v1}, Lf1/f;-><init>(I)V

    .line 26
    .line 27
    .line 28
    sput-object v0, Lp6/s;->q:Lf1/f;

    .line 29
    .line 30
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Lp6/d;-><init>()V

    const/4 v0, -0x1

    .line 3
    iput-short v0, p0, Lp6/s;->k:S

    .line 4
    sget-object v0, LMa/m;->s:LMa/m;

    new-instance v1, Lp6/q;

    invoke-direct {v1, p0}, Lp6/q;-><init>(Lp6/s;)V

    invoke-static {v0, v1}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, Lp6/s;->n:Lkotlin/Lazy;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lp6/s;-><init>()V

    return-void
.end method

.method public static final synthetic A()Lf1/f;
    .locals 1

    .line 1
    sget-object v0, Lp6/s;->q:Lf1/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic B(Lp6/s;Ljava/lang/String;ILp6/s$b;Landroid/view/MotionEvent;S)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lp6/s;->I(Ljava/lang/String;ILp6/s$b;Landroid/view/MotionEvent;S)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final C(Lcom/facebook/react/bridge/WritableMap;I)V
    .locals 4

    .line 1
    and-int/lit16 v0, p2, 0x1000

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    const-string v3, "ctrlKey"

    .line 11
    .line 12
    invoke-interface {p1, v3, v0}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 13
    .line 14
    .line 15
    and-int/lit8 v0, p2, 0x1

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    move v0, v2

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move v0, v1

    .line 22
    :goto_1
    const-string v3, "shiftKey"

    .line 23
    .line 24
    invoke-interface {p1, v3, v0}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    and-int/lit8 v0, p2, 0x2

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    move v0, v2

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move v0, v1

    .line 34
    :goto_2
    const-string v3, "altKey"

    .line 35
    .line 36
    invoke-interface {p1, v3, v0}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 37
    .line 38
    .line 39
    const/high16 v0, 0x10000

    .line 40
    .line 41
    and-int/2addr p2, v0

    .line 42
    if-eqz p2, :cond_3

    .line 43
    .line 44
    move v1, v2

    .line 45
    :cond_3
    const-string p2, "metaKey"

    .line 46
    .line 47
    invoke-interface {p1, p2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method private final D()Ljava/util/List;
    .locals 4

    .line 1
    iget-object v0, p0, Lp6/s;->i:Landroid/view/MotionEvent;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lp6/s;->j:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    const-string v1, "_eventName"

    .line 15
    .line 16
    invoke-static {v1}, Lbb/n;->t(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    move-object v1, v2

    .line 20
    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    sparse-switch v3, :sswitch_data_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :sswitch_0
    const-string v3, "topPointerOut"

    .line 29
    .line 30
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_2

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :sswitch_1
    const-string v0, "topPointerCancel"

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :sswitch_2
    const-string v3, "topClick"

    .line 47
    .line 48
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :sswitch_3
    const-string v3, "topPointerUp"

    .line 56
    .line 57
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :sswitch_4
    const-string v3, "topPointerOver"

    .line 65
    .line 66
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_2

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :sswitch_5
    const-string v0, "topPointerMove"

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    invoke-direct {p0}, Lp6/s;->F()Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    return-object v0

    .line 87
    :sswitch_6
    const-string v3, "topPointerDown"

    .line 88
    .line 89
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-nez v1, :cond_2

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :sswitch_7
    const-string v3, "topPointerLeave"

    .line 97
    .line 98
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-nez v1, :cond_2

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :sswitch_8
    const-string v3, "topPointerEnter"

    .line 106
    .line 107
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-nez v1, :cond_2

    .line 112
    .line 113
    :goto_0
    return-object v2

    .line 114
    :cond_2
    invoke-direct {p0, v0}, Lp6/s;->E(I)Lcom/facebook/react/bridge/WritableMap;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-static {v0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    return-object v0

    .line 123
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 124
    .line 125
    const-string v1, "Required value was null."

    .line 126
    .line 127
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw v0

    .line 131
    :sswitch_data_0
    .sparse-switch
        -0x6a7c0b70 -> :sswitch_8
        -0x6a1dc391 -> :sswitch_7
        -0x4dc26016 -> :sswitch_6
        -0x4dbe48e7 -> :sswitch_5
        -0x4dbd47e4 -> :sswitch_4
        -0x3f7b441d -> :sswitch_3
        -0x3b225ecd -> :sswitch_2
        0x16d6f7c2 -> :sswitch_1
        0x5012ab06 -> :sswitch_0
    .end sparse-switch
.end method

.method private final E(I)Lcom/facebook/react/bridge/WritableMap;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "createMap(...)"

    .line 10
    .line 11
    invoke-static {v2, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v3, v0, Lp6/s;->i:Landroid/view/MotionEvent;

    .line 15
    .line 16
    const-string v4, "Required value was null."

    .line 17
    .line 18
    if-eqz v3, :cond_10

    .line 19
    .line 20
    invoke-virtual {v3, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    const-string v6, "pointerId"

    .line 25
    .line 26
    int-to-double v7, v5

    .line 27
    invoke-interface {v2, v6, v7, v8}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, v1}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    invoke-static {v6}, Lp6/t;->e(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    const-string v7, "pointerType"

    .line 39
    .line 40
    invoke-interface {v2, v7, v6}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {v0}, Lp6/s;->J()Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    const/4 v8, 0x1

    .line 48
    const/4 v9, 0x0

    .line 49
    const-string v10, "eventState"

    .line 50
    .line 51
    if-nez v7, :cond_3

    .line 52
    .line 53
    iget-object v7, v0, Lp6/s;->m:Lp6/s$b;

    .line 54
    .line 55
    if-nez v7, :cond_0

    .line 56
    .line 57
    invoke-static {v10}, Lbb/n;->t(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const/4 v7, 0x0

    .line 61
    :cond_0
    invoke-virtual {v7, v5}, Lp6/s$b;->k(I)Z

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    if-nez v7, :cond_2

    .line 66
    .line 67
    iget-object v7, v0, Lp6/s;->m:Lp6/s$b;

    .line 68
    .line 69
    if-nez v7, :cond_1

    .line 70
    .line 71
    invoke-static {v10}, Lbb/n;->t(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const/4 v7, 0x0

    .line 75
    :cond_1
    invoke-virtual {v7}, Lp6/s$b;->h()I

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-ne v5, v7, :cond_3

    .line 80
    .line 81
    :cond_2
    move v7, v8

    .line 82
    goto :goto_0

    .line 83
    :cond_3
    move v7, v9

    .line 84
    :goto_0
    const-string v12, "isPrimary"

    .line 85
    .line 86
    invoke-interface {v2, v12, v7}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 87
    .line 88
    .line 89
    iget-object v7, v0, Lp6/s;->m:Lp6/s$b;

    .line 90
    .line 91
    if-nez v7, :cond_4

    .line 92
    .line 93
    invoke-static {v10}, Lbb/n;->t(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const/4 v7, 0x0

    .line 97
    :cond_4
    invoke-virtual {v7}, Lp6/s$b;->b()Ljava/util/Map;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v12

    .line 105
    invoke-interface {v7, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    if-eqz v7, :cond_f

    .line 110
    .line 111
    check-cast v7, [F

    .line 112
    .line 113
    aget v12, v7, v9

    .line 114
    .line 115
    invoke-static {v12}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 116
    .line 117
    .line 118
    move-result v12

    .line 119
    float-to-double v12, v12

    .line 120
    aget v7, v7, v8

    .line 121
    .line 122
    invoke-static {v7}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    float-to-double v14, v7

    .line 127
    const-string v7, "clientX"

    .line 128
    .line 129
    invoke-interface {v2, v7, v12, v13}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 130
    .line 131
    .line 132
    const-string v7, "clientY"

    .line 133
    .line 134
    invoke-interface {v2, v7, v14, v15}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 135
    .line 136
    .line 137
    iget-object v7, v0, Lp6/s;->m:Lp6/s$b;

    .line 138
    .line 139
    if-nez v7, :cond_5

    .line 140
    .line 141
    invoke-static {v10}, Lbb/n;->t(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    const/4 v7, 0x0

    .line 145
    :cond_5
    invoke-virtual {v7}, Lp6/s$b;->i()Ljava/util/Map;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    move/from16 v16, v8

    .line 150
    .line 151
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v7

    .line 159
    if-eqz v7, :cond_e

    .line 160
    .line 161
    check-cast v7, [F

    .line 162
    .line 163
    aget v8, v7, v9

    .line 164
    .line 165
    invoke-static {v8}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 166
    .line 167
    .line 168
    move-result v8

    .line 169
    move/from16 v17, v9

    .line 170
    .line 171
    move-object/from16 v18, v10

    .line 172
    .line 173
    float-to-double v9, v8

    .line 174
    aget v7, v7, v16

    .line 175
    .line 176
    invoke-static {v7}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 177
    .line 178
    .line 179
    move-result v7

    .line 180
    float-to-double v7, v7

    .line 181
    const-string v11, "screenX"

    .line 182
    .line 183
    invoke-interface {v2, v11, v9, v10}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 184
    .line 185
    .line 186
    const-string v9, "screenY"

    .line 187
    .line 188
    invoke-interface {v2, v9, v7, v8}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 189
    .line 190
    .line 191
    const-string v7, "x"

    .line 192
    .line 193
    invoke-interface {v2, v7, v12, v13}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 194
    .line 195
    .line 196
    const-string v7, "y"

    .line 197
    .line 198
    invoke-interface {v2, v7, v14, v15}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 199
    .line 200
    .line 201
    const-string v7, "pageX"

    .line 202
    .line 203
    invoke-interface {v2, v7, v12, v13}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 204
    .line 205
    .line 206
    const-string v7, "pageY"

    .line 207
    .line 208
    invoke-interface {v2, v7, v14, v15}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 209
    .line 210
    .line 211
    iget-object v7, v0, Lp6/s;->m:Lp6/s$b;

    .line 212
    .line 213
    if-nez v7, :cond_6

    .line 214
    .line 215
    invoke-static/range {v18 .. v18}, Lbb/n;->t(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    const/4 v7, 0x0

    .line 219
    :cond_6
    invoke-virtual {v7}, Lp6/s$b;->g()Ljava/util/Map;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-interface {v7, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    if-eqz v5, :cond_d

    .line 232
    .line 233
    check-cast v5, [F

    .line 234
    .line 235
    aget v4, v5, v17

    .line 236
    .line 237
    invoke-static {v4}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 238
    .line 239
    .line 240
    move-result v4

    .line 241
    float-to-double v7, v4

    .line 242
    const-string v4, "offsetX"

    .line 243
    .line 244
    invoke-interface {v2, v4, v7, v8}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 245
    .line 246
    .line 247
    aget v4, v5, v16

    .line 248
    .line 249
    invoke-static {v4}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 250
    .line 251
    .line 252
    move-result v4

    .line 253
    float-to-double v4, v4

    .line 254
    const-string v7, "offsetY"

    .line 255
    .line 256
    invoke-interface {v2, v7, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 257
    .line 258
    .line 259
    const-string v4, "target"

    .line 260
    .line 261
    invoke-virtual {v0}, Lp6/d;->p()I

    .line 262
    .line 263
    .line 264
    move-result v5

    .line 265
    invoke-interface {v2, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v0}, Lp6/d;->n()J

    .line 269
    .line 270
    .line 271
    move-result-wide v4

    .line 272
    long-to-double v4, v4

    .line 273
    const-string v7, "timestamp"

    .line 274
    .line 275
    invoke-interface {v2, v7, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 276
    .line 277
    .line 278
    const-string v4, "detail"

    .line 279
    .line 280
    move/from16 v5, v17

    .line 281
    .line 282
    invoke-interface {v2, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 283
    .line 284
    .line 285
    const-string v4, "tiltX"

    .line 286
    .line 287
    const-wide/16 v7, 0x0

    .line 288
    .line 289
    invoke-interface {v2, v4, v7, v8}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 290
    .line 291
    .line 292
    const-string v4, "tiltY"

    .line 293
    .line 294
    invoke-interface {v2, v4, v7, v8}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 295
    .line 296
    .line 297
    const-string v4, "twist"

    .line 298
    .line 299
    invoke-interface {v2, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 300
    .line 301
    .line 302
    const-string v4, "mouse"

    .line 303
    .line 304
    invoke-static {v6, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v4

    .line 308
    const-string v5, "height"

    .line 309
    .line 310
    const-string v9, "width"

    .line 311
    .line 312
    if-nez v4, :cond_8

    .line 313
    .line 314
    invoke-direct {v0}, Lp6/s;->J()Z

    .line 315
    .line 316
    .line 317
    move-result v4

    .line 318
    if-eqz v4, :cond_7

    .line 319
    .line 320
    goto :goto_1

    .line 321
    :cond_7
    invoke-virtual {v3, v1}, Landroid/view/MotionEvent;->getTouchMajor(I)F

    .line 322
    .line 323
    .line 324
    move-result v1

    .line 325
    invoke-static {v1}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    float-to-double v10, v1

    .line 330
    invoke-interface {v2, v9, v10, v11}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 331
    .line 332
    .line 333
    invoke-interface {v2, v5, v10, v11}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 334
    .line 335
    .line 336
    goto :goto_2

    .line 337
    :cond_8
    :goto_1
    const-wide/high16 v10, 0x3ff0000000000000L    # 1.0

    .line 338
    .line 339
    invoke-interface {v2, v9, v10, v11}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 340
    .line 341
    .line 342
    invoke-interface {v2, v5, v10, v11}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 343
    .line 344
    .line 345
    :goto_2
    invoke-virtual {v3}, Landroid/view/MotionEvent;->getButtonState()I

    .line 346
    .line 347
    .line 348
    move-result v1

    .line 349
    iget-object v4, v0, Lp6/s;->m:Lp6/s$b;

    .line 350
    .line 351
    if-nez v4, :cond_9

    .line 352
    .line 353
    invoke-static/range {v18 .. v18}, Lbb/n;->t(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    const/4 v4, 0x0

    .line 357
    :cond_9
    invoke-virtual {v4}, Lp6/s$b;->f()I

    .line 358
    .line 359
    .line 360
    move-result v4

    .line 361
    invoke-static {v6, v4, v1}, Lp6/t;->a(Ljava/lang/String;II)I

    .line 362
    .line 363
    .line 364
    move-result v4

    .line 365
    const-string v5, "button"

    .line 366
    .line 367
    invoke-interface {v2, v5, v4}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 368
    .line 369
    .line 370
    iget-object v4, v0, Lp6/s;->j:Ljava/lang/String;

    .line 371
    .line 372
    const-string v5, "_eventName"

    .line 373
    .line 374
    if-nez v4, :cond_a

    .line 375
    .line 376
    invoke-static {v5}, Lbb/n;->t(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    const/4 v4, 0x0

    .line 380
    :cond_a
    invoke-static {v4, v6, v1}, Lp6/t;->b(Ljava/lang/String;Ljava/lang/String;I)I

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    const-string v4, "buttons"

    .line 385
    .line 386
    invoke-interface {v2, v4, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 387
    .line 388
    .line 389
    invoke-direct {v0}, Lp6/s;->J()Z

    .line 390
    .line 391
    .line 392
    move-result v1

    .line 393
    if-eqz v1, :cond_b

    .line 394
    .line 395
    move-wide v4, v7

    .line 396
    goto :goto_4

    .line 397
    :cond_b
    invoke-interface {v2, v4}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 398
    .line 399
    .line 400
    move-result v1

    .line 401
    iget-object v4, v0, Lp6/s;->j:Ljava/lang/String;

    .line 402
    .line 403
    if-nez v4, :cond_c

    .line 404
    .line 405
    invoke-static {v5}, Lbb/n;->t(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    const/4 v11, 0x0

    .line 409
    goto :goto_3

    .line 410
    :cond_c
    move-object v11, v4

    .line 411
    :goto_3
    invoke-static {v1, v11}, Lp6/t;->d(ILjava/lang/String;)D

    .line 412
    .line 413
    .line 414
    move-result-wide v4

    .line 415
    :goto_4
    const-string v1, "pressure"

    .line 416
    .line 417
    invoke-interface {v2, v1, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 418
    .line 419
    .line 420
    const-string v1, "tangentialPressure"

    .line 421
    .line 422
    invoke-interface {v2, v1, v7, v8}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v3}, Landroid/view/MotionEvent;->getMetaState()I

    .line 426
    .line 427
    .line 428
    move-result v1

    .line 429
    invoke-direct {v0, v2, v1}, Lp6/s;->C(Lcom/facebook/react/bridge/WritableMap;I)V

    .line 430
    .line 431
    .line 432
    return-object v2

    .line 433
    :cond_d
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 434
    .line 435
    invoke-direct {v1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 436
    .line 437
    .line 438
    throw v1

    .line 439
    :cond_e
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 440
    .line 441
    invoke-direct {v1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    throw v1

    .line 445
    :cond_f
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 446
    .line 447
    invoke-direct {v1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    throw v1

    .line 451
    :cond_10
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 452
    .line 453
    invoke-direct {v1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    throw v1
.end method

.method private final F()Ljava/util/List;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lp6/s;->i:Landroid/view/MotionEvent;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_0

    .line 16
    .line 17
    invoke-direct {p0, v2}, Lp6/s;->E(I)Lcom/facebook/react/bridge/WritableMap;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-object v0

    .line 28
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v1, "Required value was null."

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0
.end method

.method private static final G(Lp6/s;)Lp6/d$b;
    .locals 1

    .line 1
    new-instance v0, Lp6/r;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lp6/r;-><init>(Lp6/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final H(Lp6/s;ILjava/lang/String;)Z
    .locals 3

    .line 1
    const-string v0, "eventName"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp6/s;->j:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string v0, "_eventName"

    .line 12
    .line 13
    invoke-static {v0}, Lbb/n;->t(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    move-object v0, v1

    .line 17
    :cond_0
    invoke-static {p2, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v2, 0x0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    return v2

    .line 25
    :cond_1
    invoke-static {p2}, Lp6/t;->f(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    const/4 v0, 0x1

    .line 30
    if-eqz p2, :cond_5

    .line 31
    .line 32
    iget-object p0, p0, Lp6/s;->m:Lp6/s$b;

    .line 33
    .line 34
    if-nez p0, :cond_2

    .line 35
    .line 36
    const-string p0, "eventState"

    .line 37
    .line 38
    invoke-static {p0}, Lbb/n;->t(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    move-object v1, p0

    .line 43
    :goto_0
    invoke-virtual {v1}, Lp6/s$b;->d()Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    if-eqz p2, :cond_4

    .line 56
    .line 57
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    check-cast p2, Lcom/facebook/react/uimanager/n0$b;

    .line 62
    .line 63
    invoke-virtual {p2}, Lcom/facebook/react/uimanager/n0$b;->b()I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-ne p2, p1, :cond_3

    .line 68
    .line 69
    return v0

    .line 70
    :cond_4
    return v2

    .line 71
    :cond_5
    invoke-virtual {p0}, Lp6/d;->p()I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-ne p0, p1, :cond_6

    .line 76
    .line 77
    return v0

    .line 78
    :cond_6
    return v2
.end method

.method private final I(Ljava/lang/String;ILp6/s$b;Landroid/view/MotionEvent;S)V
    .locals 3

    .line 1
    invoke-virtual {p3}, Lp6/s$b;->j()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p4}, Landroid/view/MotionEvent;->getEventTime()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    invoke-super {p0, v0, p2, v1, v2}, Lp6/d;->r(IIJ)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lp6/s;->j:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {p4}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lp6/s;->i:Landroid/view/MotionEvent;

    .line 19
    .line 20
    iput-short p5, p0, Lp6/s;->k:S

    .line 21
    .line 22
    iput-object p3, p0, Lp6/s;->m:Lp6/s$b;

    .line 23
    .line 24
    return-void
.end method

.method private final J()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lp6/s;->j:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "_eventName"

    .line 6
    .line 7
    invoke-static {v0}, Lbb/n;->t(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
    const-string v1, "topClick"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public static final K(Ljava/lang/String;ILp6/s$b;Landroid/view/MotionEvent;)Lp6/s;
    .locals 1

    .line 1
    sget-object v0, Lp6/s;->o:Lp6/s$a;

    invoke-virtual {v0, p0, p1, p2, p3}, Lp6/s$a;->a(Ljava/lang/String;ILp6/s$b;Landroid/view/MotionEvent;)Lp6/s;

    move-result-object p0

    return-object p0
.end method

.method public static final L(Ljava/lang/String;ILp6/s$b;Landroid/view/MotionEvent;S)Lp6/s;
    .locals 6

    .line 1
    sget-object v0, Lp6/s;->o:Lp6/s$a;

    move-object v1, p0

    move v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v0 .. v5}, Lp6/s$a;->b(Ljava/lang/String;ILp6/s$b;Landroid/view/MotionEvent;S)Lp6/s;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic y(Lp6/s;ILjava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lp6/s;->H(Lp6/s;ILjava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static synthetic z(Lp6/s;)Lp6/d$b;
    .locals 0

    .line 1
    invoke-static {p0}, Lp6/s;->G(Lp6/s;)Lp6/d$b;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lp6/s;->j:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "_eventName"

    .line 6
    .line 7
    invoke-static {v0}, Lbb/n;->t(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
    return-object v0
.end method

.method public e(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V
    .locals 5

    .line 1
    const-string v0, "rctEventEmitter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp6/s;->i:Landroid/view/MotionEvent;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object p1, Lp6/s;->p:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v1, "Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lp6/s;->l:Ljava/util/List;

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-direct {p0}, Lp6/s;->D()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lp6/s;->l:Ljava/util/List;

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Lp6/s;->l:Ljava/util/List;

    .line 34
    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v2, 0x1

    .line 43
    if-le v1, v2, :cond_3

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    const/4 v2, 0x0

    .line 47
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_6

    .line 56
    .line 57
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Lcom/facebook/react/bridge/WritableMap;

    .line 62
    .line 63
    if-eqz v2, :cond_4

    .line 64
    .line 65
    invoke-interface {v1}, Lcom/facebook/react/bridge/WritableMap;->copy()Lcom/facebook/react/bridge/WritableMap;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    :cond_4
    invoke-virtual {p0}, Lp6/d;->p()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    iget-object v4, p0, Lp6/s;->j:Ljava/lang/String;

    .line 74
    .line 75
    if-nez v4, :cond_5

    .line 76
    .line 77
    const-string v4, "_eventName"

    .line 78
    .line 79
    invoke-static {v4}, Lbb/n;->t(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const/4 v4, 0x0

    .line 83
    :cond_5
    invoke-interface {p1, v3, v4, v1}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_6
    :goto_2
    return-void
.end method

.method public f(Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;)V
    .locals 13

    .line 1
    const-string v0, "rctEventEmitter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp6/s;->i:Landroid/view/MotionEvent;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object p1, Lp6/s;->p:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v1, "Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lp6/s;->l:Ljava/util/List;

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-direct {p0}, Lp6/s;->D()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lp6/s;->l:Ljava/util/List;

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Lp6/s;->l:Ljava/util/List;

    .line 34
    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    goto :goto_4

    .line 38
    :cond_2
    if-eqz v0, :cond_9

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    const/4 v2, 0x0

    .line 45
    const/4 v3, 0x1

    .line 46
    if-le v1, v3, :cond_3

    .line 47
    .line 48
    move v1, v3

    .line 49
    goto :goto_0

    .line 50
    :cond_3
    move v1, v2

    .line 51
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_8

    .line 60
    .line 61
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    check-cast v4, Lcom/facebook/react/bridge/WritableMap;

    .line 66
    .line 67
    if-eqz v1, :cond_4

    .line 68
    .line 69
    invoke-interface {v4}, Lcom/facebook/react/bridge/WritableMap;->copy()Lcom/facebook/react/bridge/WritableMap;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    :cond_4
    move-object v11, v4

    .line 74
    invoke-virtual {p0}, Lp6/d;->m()I

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    invoke-virtual {p0}, Lp6/d;->p()I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    iget-object v4, p0, Lp6/s;->j:Ljava/lang/String;

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    const-string v8, "_eventName"

    .line 86
    .line 87
    if-nez v4, :cond_5

    .line 88
    .line 89
    invoke-static {v8}, Lbb/n;->t(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    move-object v4, v5

    .line 93
    :cond_5
    iget-short v10, p0, Lp6/s;->k:S

    .line 94
    .line 95
    const/4 v9, -0x1

    .line 96
    if-eq v10, v9, :cond_6

    .line 97
    .line 98
    move v9, v3

    .line 99
    goto :goto_2

    .line 100
    :cond_6
    move v9, v2

    .line 101
    :goto_2
    iget-object v12, p0, Lp6/s;->j:Ljava/lang/String;

    .line 102
    .line 103
    if-nez v12, :cond_7

    .line 104
    .line 105
    invoke-static {v8}, Lbb/n;->t(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_7
    move-object v5, v12

    .line 110
    :goto_3
    invoke-static {v5}, Lp6/t;->c(Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result v12

    .line 114
    move-object v5, p1

    .line 115
    move-object v8, v4

    .line 116
    invoke-interface/range {v5 .. v12}, Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;->receiveEvent(IILjava/lang/String;ZILcom/facebook/react/bridge/WritableMap;I)V

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_8
    :goto_4
    return-void

    .line 121
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 122
    .line 123
    const-string v0, "Required value was null."

    .line 124
    .line 125
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p1
.end method

.method public i()S
    .locals 1

    .line 1
    iget-short v0, p0, Lp6/s;->k:S

    .line 2
    .line 3
    return v0
.end method

.method public j()Lp6/d$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lp6/s;->n:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp6/d$b;

    .line 8
    .line 9
    return-object v0
.end method

.method public x()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lp6/s;->l:Ljava/util/List;

    .line 3
    .line 4
    iget-object v1, p0, Lp6/s;->i:Landroid/view/MotionEvent;

    .line 5
    .line 6
    iput-object v0, p0, Lp6/s;->i:Landroid/view/MotionEvent;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/view/MotionEvent;->recycle()V

    .line 11
    .line 12
    .line 13
    :cond_0
    :try_start_0
    sget-object v0, Lp6/s;->q:Lf1/f;

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Lf1/f;->a(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception v0

    .line 20
    sget-object v1, Lp6/s;->p:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {v1, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
