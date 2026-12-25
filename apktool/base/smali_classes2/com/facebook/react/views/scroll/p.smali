.class public final Lcom/facebook/react/views/scroll/p;
.super Lp6/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/views/scroll/p$a;
    }
.end annotation


# static fields
.field public static final s:Lcom/facebook/react/views/scroll/p$a;

.field private static final t:Ljava/lang/String;

.field private static final u:Lf1/f;


# instance fields
.field private i:F

.field private j:F

.field private k:F

.field private l:F

.field private m:I

.field private n:I

.field private o:I

.field private p:I

.field private q:Lcom/facebook/react/views/scroll/q;

.field private r:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/views/scroll/p$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/react/views/scroll/p$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/react/views/scroll/p;->s:Lcom/facebook/react/views/scroll/p$a;

    .line 8
    .line 9
    const-class v0, Lcom/facebook/react/views/scroll/p;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/facebook/react/views/scroll/p;->t:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v0, Lf1/f;

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    invoke-direct {v0, v1}, Lf1/f;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/facebook/react/views/scroll/p;->u:Lf1/f;

    .line 24
    .line 25
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lp6/d;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/views/scroll/p;-><init>()V

    return-void
.end method

.method private final A(IILcom/facebook/react/views/scroll/q;FFFFIIII)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-super {p0, p1, p2, v0, v1}, Lp6/d;->r(IIJ)V

    .line 6
    .line 7
    .line 8
    iput-object p3, p0, Lcom/facebook/react/views/scroll/p;->q:Lcom/facebook/react/views/scroll/q;

    .line 9
    .line 10
    iput p4, p0, Lcom/facebook/react/views/scroll/p;->i:F

    .line 11
    .line 12
    iput p5, p0, Lcom/facebook/react/views/scroll/p;->j:F

    .line 13
    .line 14
    iput p6, p0, Lcom/facebook/react/views/scroll/p;->k:F

    .line 15
    .line 16
    iput p7, p0, Lcom/facebook/react/views/scroll/p;->l:F

    .line 17
    .line 18
    iput p8, p0, Lcom/facebook/react/views/scroll/p;->m:I

    .line 19
    .line 20
    iput p9, p0, Lcom/facebook/react/views/scroll/p;->n:I

    .line 21
    .line 22
    iput p10, p0, Lcom/facebook/react/views/scroll/p;->o:I

    .line 23
    .line 24
    iput p11, p0, Lcom/facebook/react/views/scroll/p;->p:I

    .line 25
    .line 26
    iput-wide v0, p0, Lcom/facebook/react/views/scroll/p;->r:J

    .line 27
    .line 28
    return-void
.end method

.method public static final synthetic y()Lf1/f;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/react/views/scroll/p;->u:Lf1/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic z(Lcom/facebook/react/views/scroll/p;IILcom/facebook/react/views/scroll/q;FFFFIIII)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p11}, Lcom/facebook/react/views/scroll/p;->A(IILcom/facebook/react/views/scroll/q;FFFFIIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lcom/facebook/react/views/scroll/q;->q:Lcom/facebook/react/views/scroll/q$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/facebook/react/views/scroll/p;->q:Lcom/facebook/react/views/scroll/q;

    .line 4
    .line 5
    invoke-static {v1}, LA5/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "assertNotNull(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v1, Lcom/facebook/react/views/scroll/q;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/facebook/react/views/scroll/q$a;->a(Lcom/facebook/react/views/scroll/q;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public c()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/scroll/p;->q:Lcom/facebook/react/views/scroll/q;

    .line 2
    .line 3
    sget-object v1, Lcom/facebook/react/views/scroll/q;->t:Lcom/facebook/react/views/scroll/q;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method protected l()Lcom/facebook/react/bridge/WritableMap;
    .locals 13

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "createMap(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/facebook/react/bridge/ReadableMapBuilder;

    .line 11
    .line 12
    invoke-direct {v2, v0}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    .line 13
    .line 14
    .line 15
    const-string v3, "top"

    .line 16
    .line 17
    const-wide/16 v4, 0x0

    .line 18
    .line 19
    invoke-virtual {v2, v3, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 20
    .line 21
    .line 22
    const-string v3, "bottom"

    .line 23
    .line 24
    invoke-virtual {v2, v3, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 25
    .line 26
    .line 27
    const-string v3, "left"

    .line 28
    .line 29
    invoke-virtual {v2, v3, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 30
    .line 31
    .line 32
    const-string v3, "right"

    .line 33
    .line 34
    invoke-virtual {v2, v3, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-static {v2, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Lcom/facebook/react/bridge/ReadableMapBuilder;

    .line 45
    .line 46
    invoke-direct {v3, v2}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    .line 47
    .line 48
    .line 49
    iget v4, p0, Lcom/facebook/react/views/scroll/p;->i:F

    .line 50
    .line 51
    invoke-static {v4}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    float-to-double v4, v4

    .line 56
    const-string v6, "x"

    .line 57
    .line 58
    invoke-virtual {v3, v6, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 59
    .line 60
    .line 61
    iget v4, p0, Lcom/facebook/react/views/scroll/p;->j:F

    .line 62
    .line 63
    invoke-static {v4}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    float-to-double v4, v4

    .line 68
    const-string v7, "y"

    .line 69
    .line 70
    invoke-virtual {v3, v7, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-static {v3, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    new-instance v4, Lcom/facebook/react/bridge/ReadableMapBuilder;

    .line 81
    .line 82
    invoke-direct {v4, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    .line 83
    .line 84
    .line 85
    iget v5, p0, Lcom/facebook/react/views/scroll/p;->m:I

    .line 86
    .line 87
    int-to-float v5, v5

    .line 88
    invoke-static {v5}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    float-to-double v8, v5

    .line 93
    const-string v5, "width"

    .line 94
    .line 95
    invoke-virtual {v4, v5, v8, v9}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 96
    .line 97
    .line 98
    iget v8, p0, Lcom/facebook/react/views/scroll/p;->n:I

    .line 99
    .line 100
    int-to-float v8, v8

    .line 101
    invoke-static {v8}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    float-to-double v8, v8

    .line 106
    const-string v10, "height"

    .line 107
    .line 108
    invoke-virtual {v4, v10, v8, v9}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 109
    .line 110
    .line 111
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-static {v4, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    new-instance v8, Lcom/facebook/react/bridge/ReadableMapBuilder;

    .line 119
    .line 120
    invoke-direct {v8, v4}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    .line 121
    .line 122
    .line 123
    iget v9, p0, Lcom/facebook/react/views/scroll/p;->o:I

    .line 124
    .line 125
    int-to-float v9, v9

    .line 126
    invoke-static {v9}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 127
    .line 128
    .line 129
    move-result v9

    .line 130
    float-to-double v11, v9

    .line 131
    invoke-virtual {v8, v5, v11, v12}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 132
    .line 133
    .line 134
    iget v5, p0, Lcom/facebook/react/views/scroll/p;->p:I

    .line 135
    .line 136
    int-to-float v5, v5

    .line 137
    invoke-static {v5}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    float-to-double v11, v5

    .line 142
    invoke-virtual {v8, v10, v11, v12}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 143
    .line 144
    .line 145
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    invoke-static {v5, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    new-instance v8, Lcom/facebook/react/bridge/ReadableMapBuilder;

    .line 153
    .line 154
    invoke-direct {v8, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    .line 155
    .line 156
    .line 157
    iget v9, p0, Lcom/facebook/react/views/scroll/p;->k:F

    .line 158
    .line 159
    invoke-static {v9}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 160
    .line 161
    .line 162
    move-result v9

    .line 163
    float-to-double v9, v9

    .line 164
    invoke-virtual {v8, v6, v9, v10}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 165
    .line 166
    .line 167
    iget v6, p0, Lcom/facebook/react/views/scroll/p;->l:F

    .line 168
    .line 169
    invoke-static {v6}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 170
    .line 171
    .line 172
    move-result v6

    .line 173
    float-to-double v9, v6

    .line 174
    invoke-virtual {v8, v7, v9, v10}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    invoke-static {v6, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    const-string v1, "contentInset"

    .line 185
    .line 186
    invoke-interface {v6, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 187
    .line 188
    .line 189
    const-string v0, "contentOffset"

    .line 190
    .line 191
    invoke-interface {v6, v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 192
    .line 193
    .line 194
    const-string v0, "contentSize"

    .line 195
    .line 196
    invoke-interface {v6, v0, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 197
    .line 198
    .line 199
    const-string v0, "layoutMeasurement"

    .line 200
    .line 201
    invoke-interface {v6, v0, v4}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 202
    .line 203
    .line 204
    const-string v0, "velocity"

    .line 205
    .line 206
    invoke-interface {v6, v0, v5}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 207
    .line 208
    .line 209
    const-string v0, "target"

    .line 210
    .line 211
    invoke-virtual {p0}, Lp6/d;->p()I

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    invoke-interface {v6, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 216
    .line 217
    .line 218
    iget-wide v0, p0, Lcom/facebook/react/views/scroll/p;->r:J

    .line 219
    .line 220
    long-to-double v0, v0

    .line 221
    const-string v2, "timestamp"

    .line 222
    .line 223
    invoke-interface {v6, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 224
    .line 225
    .line 226
    const-string v0, "responderIgnoreScroll"

    .line 227
    .line 228
    const/4 v1, 0x1

    .line 229
    invoke-interface {v6, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 230
    .line 231
    .line 232
    return-object v6
.end method

.method public x()V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lcom/facebook/react/views/scroll/p;->u:Lf1/f;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lf1/f;->a(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception v0

    .line 8
    sget-object v1, Lcom/facebook/react/views/scroll/p;->t:Ljava/lang/String;

    .line 9
    .line 10
    const-string v2, "TAG"

    .line 11
    .line 12
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v1, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
