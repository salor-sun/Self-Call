.class public final LL9/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY9/b;


# instance fields
.field private final a:Lb9/b;

.field private final b:LL9/x;

.field private final c:LL9/v;

.field private d:Z

.field private final e:Lyc/f;

.field private final f:Lxc/N;

.field private final g:Lxc/N;

.field private final h:Lxc/N;

.field private i:Ljava/lang/ref/WeakReference;

.field private final j:LN9/a;

.field private final k:LN9/p;

.field private final l:Lkotlin/Lazy;

.field private final m:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(LL9/r;Lb9/b;Ljava/lang/ref/WeakReference;)V
    .locals 8

    .line 1
    const-string v0, "modulesProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "legacyModuleRegistry"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "reactContextHolder"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, LL9/c;->a:Lb9/b;

    .line 20
    .line 21
    new-instance v0, LL9/x;

    .line 22
    .line 23
    invoke-direct {v0, p0, p3}, LL9/x;-><init>(LL9/c;Ljava/lang/ref/WeakReference;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, LL9/c;->b:LL9/x;

    .line 27
    .line 28
    new-instance v0, LL9/v;

    .line 29
    .line 30
    invoke-direct {v0, p0}, LL9/v;-><init>(LL9/c;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, LL9/c;->c:LL9/v;

    .line 34
    .line 35
    new-instance v1, Landroid/os/HandlerThread;

    .line 36
    .line 37
    const-string v2, "expo.modules.AsyncFunctionQueue"

    .line 38
    .line 39
    invoke-direct {v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    new-instance v3, Landroid/os/Handler;

    .line 50
    .line 51
    invoke-direct {v3, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 52
    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    const/4 v4, 0x1

    .line 56
    invoke-static {v3, v1, v4, v1}, Lyc/g;->c(Landroid/os/Handler;Ljava/lang/String;ILjava/lang/Object;)Lyc/f;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    iput-object v3, p0, LL9/c;->e:Lyc/f;

    .line 61
    .line 62
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-static {v1, v4, v1}, Lxc/Q0;->b(Lxc/w0;ILjava/lang/Object;)Lxc/z;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    invoke-virtual {v5, v6}, LQa/a;->R0(LQa/i;)LQa/i;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    new-instance v6, Lxc/M;

    .line 75
    .line 76
    const-string v7, "expo.modules.BackgroundCoroutineScope"

    .line 77
    .line 78
    invoke-direct {v6, v7}, Lxc/M;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v5, v6}, LQa/i;->R0(LQa/i;)LQa/i;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-static {v5}, Lxc/O;->a(LQa/i;)Lxc/N;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    iput-object v5, p0, LL9/c;->f:Lxc/N;

    .line 90
    .line 91
    invoke-static {v1, v4, v1}, Lxc/Q0;->b(Lxc/w0;ILjava/lang/Object;)Lxc/z;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    invoke-virtual {v3, v5}, LQa/a;->R0(LQa/i;)LQa/i;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    new-instance v5, Lxc/M;

    .line 100
    .line 101
    invoke-direct {v5, v2}, Lxc/M;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v3, v5}, LQa/i;->R0(LQa/i;)LQa/i;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-static {v2}, Lxc/O;->a(LQa/i;)Lxc/N;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    iput-object v2, p0, LL9/c;->g:Lxc/N;

    .line 113
    .line 114
    invoke-static {}, Lxc/c0;->c()Lxc/G0;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-static {v1, v4, v1}, Lxc/Q0;->b(Lxc/w0;ILjava/lang/Object;)Lxc/z;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {v2, v1}, LQa/a;->R0(LQa/i;)LQa/i;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    new-instance v2, Lxc/M;

    .line 127
    .line 128
    const-string v3, "expo.modules.MainQueue"

    .line 129
    .line 130
    invoke-direct {v2, v3}, Lxc/M;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-interface {v1, v2}, LQa/i;->R0(LQa/i;)LQa/i;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-static {v1}, Lxc/O;->a(LQa/i;)Lxc/N;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    iput-object v1, p0, LL9/c;->h:Lxc/N;

    .line 142
    .line 143
    new-instance v1, LN9/a;

    .line 144
    .line 145
    invoke-direct {v1, p0}, LN9/a;-><init>(LY9/b;)V

    .line 146
    .line 147
    .line 148
    iput-object v1, p0, LL9/c;->j:LN9/a;

    .line 149
    .line 150
    new-instance v2, LN9/p;

    .line 151
    .line 152
    invoke-direct {v2, v1}, LN9/p;-><init>(LN9/a;)V

    .line 153
    .line 154
    .line 155
    iput-object v2, p0, LL9/c;->k:LN9/p;

    .line 156
    .line 157
    invoke-virtual {p3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p3

    .line 161
    if-eqz p3, :cond_0

    .line 162
    .line 163
    check-cast p3, Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 164
    .line 165
    invoke-virtual {p3, v0}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p3, v0}, Lcom/facebook/react/bridge/ReactContext;->addActivityEventListener(Lcom/facebook/react/bridge/ActivityEventListener;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0}, LL9/c;->z()LL9/q;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    new-instance v1, LQ9/f;

    .line 176
    .line 177
    invoke-direct {v1}, LQ9/f;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v1}, LL9/q;->I(LW9/c;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p0}, LL9/c;->z()LL9/q;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    new-instance v1, LQ9/d;

    .line 188
    .line 189
    invoke-direct {v1}, LQ9/d;-><init>()V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, v1}, LL9/q;->I(LW9/c;)V

    .line 193
    .line 194
    .line 195
    new-instance v0, LQ9/c;

    .line 196
    .line 197
    invoke-direct {v0}, LQ9/c;-><init>()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p2, v0}, Lb9/b;->e(Le9/d;)V

    .line 201
    .line 202
    .line 203
    new-instance v0, LQ9/a;

    .line 204
    .line 205
    invoke-direct {v0, p3}, LQ9/a;-><init>(Landroid/content/Context;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2, v0}, Lb9/b;->e(Le9/d;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, LL9/c;->z()LL9/q;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    invoke-virtual {p2, p1}, LL9/q;->H(LL9/r;)LL9/q;

    .line 216
    .line 217
    .line 218
    invoke-static {}, LL9/e;->a()Lg9/d;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    const-string p2, "\u2705 AppContext was initialized"

    .line 223
    .line 224
    invoke-virtual {p1, p2}, Lg9/d;->c(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    new-instance p1, LL9/a;

    .line 228
    .line 229
    invoke-direct {p1, p0}, LL9/a;-><init>(LL9/c;)V

    .line 230
    .line 231
    .line 232
    invoke-static {p1}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    iput-object p1, p0, LL9/c;->l:Lkotlin/Lazy;

    .line 237
    .line 238
    new-instance p1, LL9/b;

    .line 239
    .line 240
    invoke-direct {p1, p0}, LL9/b;-><init>(LL9/c;)V

    .line 241
    .line 242
    .line 243
    invoke-static {p1}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    iput-object p1, p0, LL9/c;->m:Lkotlin/Lazy;

    .line 248
    .line 249
    return-void

    .line 250
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 251
    .line 252
    const-string p2, "The app context should be created with valid react context."

    .line 253
    .line 254
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    throw p1
.end method

.method private static final C(LL9/c;)Lg9/d;
    .locals 3

    .line 1
    iget-object p0, p0, LL9/c;->b:LL9/x;

    .line 2
    .line 3
    invoke-virtual {p0}, LL9/x;->h()LL9/q;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, LL9/q;->x()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Iterable;

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    move-object v2, v0

    .line 33
    check-cast v2, LL9/p;

    .line 34
    .line 35
    invoke-virtual {v2}, LL9/p;->g()LW9/c;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    instance-of v2, v2, LQ9/d;

    .line 40
    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move-object v0, v1

    .line 45
    :goto_0
    check-cast v0, LL9/p;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0}, LL9/p;->g()LW9/c;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    move-object p0, v1

    .line 55
    :goto_1
    instance-of v0, p0, LQ9/d;

    .line 56
    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    move-object p0, v1

    .line 60
    :cond_3
    check-cast p0, LQ9/d;

    .line 61
    .line 62
    if-eqz p0, :cond_4

    .line 63
    .line 64
    invoke-virtual {p0}, LQ9/d;->q()Lg9/d;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :cond_4
    return-object v1
.end method

.method public static synthetic b(LL9/c;)Lg9/d;
    .locals 0

    .line 1
    invoke-static {p0}, LL9/c;->C(LL9/c;)Lg9/d;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(LL9/c;)LQ9/d;
    .locals 0

    .line 1
    invoke-static {p0}, LL9/c;->f(LL9/c;)LQ9/d;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic d(LL9/c;)LL9/v;
    .locals 0

    .line 1
    iget-object p0, p0, LL9/c;->c:LL9/v;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final f(LL9/c;)LQ9/d;
    .locals 3

    .line 1
    iget-object p0, p0, LL9/c;->b:LL9/x;

    .line 2
    .line 3
    invoke-virtual {p0}, LL9/x;->h()LL9/q;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, LL9/q;->x()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Iterable;

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    move-object v2, v0

    .line 33
    check-cast v2, LL9/p;

    .line 34
    .line 35
    invoke-virtual {v2}, LL9/p;->g()LW9/c;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    instance-of v2, v2, LQ9/d;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v2, 0x1

    .line 45
    :goto_0
    if-eqz v2, :cond_0

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move-object v0, v1

    .line 49
    :goto_1
    check-cast v0, LL9/p;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    invoke-virtual {v0}, LL9/p;->g()LW9/c;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    move-object p0, v1

    .line 59
    :goto_2
    instance-of v0, p0, LQ9/d;

    .line 60
    .line 61
    if-nez v0, :cond_4

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    move-object v1, p0

    .line 65
    :goto_3
    check-cast v1, LQ9/d;

    .line 66
    .line 67
    return-object v1
.end method

.method private final k()LH9/a;
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, LL9/c;->s()Lb9/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, LH9/a;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lb9/b;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    check-cast v0, LH9/a;

    .line 14
    .line 15
    return-object v0
.end method


# virtual methods
.method public final A()Landroid/app/Activity;
    .locals 3

    .line 1
    invoke-virtual {p0}, LL9/c;->i()Le9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Le9/a;->a()Landroid/app/Activity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_3

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, LL9/c;->y()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    instance-of v1, v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move-object v0, v2

    .line 26
    :goto_0
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    move-object v0, v2

    .line 34
    :cond_3
    :goto_1
    if-eqz v0, :cond_4

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_4
    new-instance v0, LT9/h;

    .line 38
    .line 39
    invoke-direct {v0}, LT9/h;-><init>()V

    .line 40
    .line 41
    .line 42
    throw v0
.end method

.method public final B()V
    .locals 1

    .line 1
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 2
    .line 3
    invoke-virtual {v0}, LL9/x;->j()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final D(Landroid/app/Activity;IILandroid/content/Intent;)V
    .locals 3

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL9/c;->j:LN9/a;

    .line 7
    .line 8
    invoke-virtual {v0, p2, p3, p4}, LN9/a;->f(IILandroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 12
    .line 13
    invoke-virtual {v0}, LL9/x;->h()LL9/q;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, LS9/f;->w:LS9/f;

    .line 18
    .line 19
    new-instance v2, LS9/k;

    .line 20
    .line 21
    invoke-direct {v2, p2, p3, p4}, LS9/k;-><init>(IILandroid/content/Intent;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1, p1, v2}, LL9/q;->E(LS9/f;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final E()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "ExpoModulesCore"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "] "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "AppContext.onCreate"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lb3/a;->c(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :try_start_0
    invoke-virtual {p0}, LL9/c;->r()LL9/x;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, LL9/x;->h()LL9/q;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, LL9/q;->F()V

    .line 42
    .line 43
    .line 44
    sget-object v0, LMa/D;->a:LMa/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    invoke-static {}, Lb3/a;->f()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    invoke-static {}, Lb3/a;->f()V

    .line 52
    .line 53
    .line 54
    throw v0
.end method

.method public final F()V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "ExpoModulesCore"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "] "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "AppContext.onDestroy"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lb3/a;->c(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :try_start_0
    invoke-virtual {p0}, LL9/c;->r()LL9/x;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, LL9/x;->g()Ljava/lang/ref/WeakReference;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 46
    .line 47
    if-eqz v0, :cond_0

    .line 48
    .line 49
    invoke-static {p0}, LL9/c;->d(LL9/c;)LL9/v;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->removeLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto :goto_1

    .line 59
    :cond_0
    :goto_0
    invoke-virtual {p0}, LL9/c;->r()LL9/x;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, LL9/x;->h()LL9/q;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget-object v1, LS9/f;->r:LS9/f;

    .line 68
    .line 69
    invoke-virtual {v0, v1}, LL9/q;->B(LS9/f;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, LL9/c;->r()LL9/x;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, LL9/x;->h()LL9/q;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, LL9/q;->o()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, LL9/c;->v()Lxc/N;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    new-instance v1, Ld9/c;

    .line 88
    .line 89
    const/4 v2, 0x1

    .line 90
    const/4 v3, 0x0

    .line 91
    invoke-direct {v1, v3, v2, v3}, Ld9/c;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 92
    .line 93
    .line 94
    invoke-static {v0, v1}, Lxc/O;->c(Lxc/N;Ljava/util/concurrent/CancellationException;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, LL9/c;->u()Lxc/N;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    new-instance v1, Ld9/c;

    .line 102
    .line 103
    invoke-direct {v1, v3, v2, v3}, Ld9/c;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v0, v1}, Lxc/O;->c(Lxc/N;Ljava/util/concurrent/CancellationException;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, LL9/c;->l()Lxc/N;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    new-instance v1, Ld9/c;

    .line 114
    .line 115
    invoke-direct {v1, v3, v2, v3}, Ld9/c;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v0, v1}, Lxc/O;->c(Lxc/N;Ljava/util/concurrent/CancellationException;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, LL9/c;->r()LL9/x;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, LL9/x;->a()V

    .line 126
    .line 127
    .line 128
    invoke-static {}, LL9/e;->a()Lg9/d;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    const-string v1, "\u2705 AppContext was destroyed"

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Lg9/d;->c(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    sget-object v0, LMa/D;->a:LMa/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 138
    .line 139
    invoke-static {}, Lb3/a;->f()V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :goto_1
    invoke-static {}, Lb3/a;->f()V

    .line 144
    .line 145
    .line 146
    throw v0
.end method

.method public final G()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LL9/c;->a()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    instance-of v1, v0, Landroidx/appcompat/app/c;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, LL9/c;->a()Landroid/app/Activity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/Activity;->getLocalClassName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "Current Activity is of incorrect class, expected AppCompatActivity, received "

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw v1

    .line 50
    :cond_1
    iget-object v1, p0, LL9/c;->j:LN9/a;

    .line 51
    .line 52
    check-cast v0, Landroidx/appcompat/app/c;

    .line 53
    .line 54
    invoke-virtual {v1, v0}, LN9/a;->g(Landroidx/appcompat/app/c;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 58
    .line 59
    invoke-virtual {v0}, LL9/x;->h()LL9/q;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sget-object v1, LS9/f;->u:LS9/f;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, LL9/q;->B(LS9/f;)V

    .line 66
    .line 67
    .line 68
    const/4 v0, 0x1

    .line 69
    iput-boolean v0, p0, LL9/c;->d:Z

    .line 70
    .line 71
    return-void
.end method

.method public final H()V
    .locals 2

    .line 1
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 2
    .line 3
    invoke-virtual {v0}, LL9/x;->h()LL9/q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LS9/f;->t:LS9/f;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LL9/q;->B(LS9/f;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final I()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LL9/c;->a()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    instance-of v1, v0, Landroidx/appcompat/app/c;

    .line 9
    .line 10
    if-nez v1, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0}, LL9/c;->a()Landroid/app/Activity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/app/Activity;->getLocalClassName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v2, "Current Activity is of incorrect class, expected AppCompatActivity, received "

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v1

    .line 51
    :cond_2
    iget-boolean v1, p0, LL9/c;->d:Z

    .line 52
    .line 53
    if-eqz v1, :cond_3

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    iput-boolean v1, p0, LL9/c;->d:Z

    .line 57
    .line 58
    iget-object v1, p0, LL9/c;->b:LL9/x;

    .line 59
    .line 60
    invoke-virtual {v1}, LL9/x;->h()LL9/q;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, LL9/q;->J()V

    .line 65
    .line 66
    .line 67
    :cond_3
    iget-object v1, p0, LL9/c;->j:LN9/a;

    .line 68
    .line 69
    check-cast v0, Landroidx/appcompat/app/c;

    .line 70
    .line 71
    invoke-virtual {v1, v0}, LN9/a;->h(Landroidx/appcompat/app/c;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 75
    .line 76
    invoke-virtual {v0}, LL9/x;->h()LL9/q;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    sget-object v1, LS9/f;->s:LS9/f;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, LL9/q;->B(LS9/f;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public final J(Landroid/content/Intent;)V
    .locals 2

    .line 1
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 2
    .line 3
    invoke-virtual {v0}, LL9/x;->h()LL9/q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LS9/f;->v:LS9/f;

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1}, LL9/q;->C(LS9/f;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final K()V
    .locals 2

    .line 1
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 2
    .line 3
    invoke-virtual {v0}, LL9/x;->h()LL9/q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LS9/f;->x:LS9/f;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LL9/q;->B(LS9/f;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final L(Ljava/lang/ref/WeakReference;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL9/c;->i:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-void
.end method

.method public a()Landroid/app/Activity;
    .locals 3

    .line 1
    invoke-virtual {p0}, LL9/c;->i()Le9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-interface {v0}, Le9/a;->a()Landroid/app/Activity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object v0

    .line 15
    :cond_1
    :goto_0
    invoke-virtual {p0}, LL9/c;->y()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    instance-of v1, v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    move-object v0, v2

    .line 28
    :goto_1
    if-eqz v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0

    .line 35
    :cond_3
    return-object v2
.end method

.method public final e()V
    .locals 4

    .line 1
    sget-object v0, LL9/y;->a:LL9/y;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v0, LT9/g;

    .line 19
    .line 20
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "getName(...)"

    .line 29
    .line 30
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-static {v3, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-direct {v0, v1, v3}, LT9/g;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v0
.end method

.method public final g(LW9/c;)LS9/b;
    .locals 3

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    invoke-virtual {p0}, LL9/c;->s()Lb9/b;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v2, Lf9/a;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lb9/b;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-object v1, v0

    .line 19
    :goto_0
    check-cast v1, Lf9/a;

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 25
    .line 26
    invoke-virtual {v0}, LL9/x;->h()LL9/q;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, p1}, LL9/q;->q(LW9/c;)LL9/p;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 37
    .line 38
    invoke-virtual {v0}, LL9/x;->g()Ljava/lang/ref/WeakReference;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v2, LS9/i;

    .line 43
    .line 44
    invoke-direct {v2, p1, v1, v0}, LS9/i;-><init>(LL9/p;Lf9/a;Ljava/lang/ref/WeakReference;)V

    .line 45
    .line 46
    .line 47
    return-object v2

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 49
    .line 50
    const-string v0, "Cannot create an event emitter for the module that isn\'t present in the module registry."

    .line 51
    .line 52
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1
.end method

.method public final h(I)Landroid/view/View;
    .locals 2

    .line 1
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 2
    .line 3
    invoke-virtual {v0}, LL9/x;->g()Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-object v1

    .line 17
    :cond_0
    invoke-static {v0, p1}, Lcom/facebook/react/uimanager/q0;->i(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/bridge/UIManager;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/UIManager;->resolveView(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object p1, v1

    .line 29
    :goto_0
    if-eqz p1, :cond_2

    .line 30
    .line 31
    return-object p1

    .line 32
    :cond_2
    return-object v1
.end method

.method public final i()Le9/a;
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, LL9/c;->s()Lb9/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Le9/a;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lb9/b;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    check-cast v0, Le9/a;

    .line 14
    .line 15
    return-object v0
.end method

.method public final j()LN9/p;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/c;->k:LN9/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()Lxc/N;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/c;->f:Lxc/N;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()Ljava/io/File;
    .locals 2

    .line 1
    invoke-direct {p0}, LL9/c;->k()LH9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, LH9/a;->a()Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Ld9/g;

    .line 15
    .line 16
    const-string v1, "expo.modules.interfaces.filesystem.AppDirectories"

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ld9/g;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public final n()LS9/b;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LL9/c;->s()Lb9/b;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-class v2, Lf9/a;

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Lb9/b;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    goto :goto_0

    .line 13
    :catch_0
    move-object v1, v0

    .line 14
    :goto_0
    check-cast v1, Lf9/a;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    new-instance v0, LS9/h;

    .line 20
    .line 21
    iget-object v2, p0, LL9/c;->b:LL9/x;

    .line 22
    .line 23
    invoke-virtual {v2}, LL9/x;->g()Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-direct {v0, v1, v2}, LS9/h;-><init>(Lf9/a;Ljava/lang/ref/WeakReference;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public final o()LG9/a;
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, LL9/c;->s()Lb9/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, LG9/a;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lb9/b;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    check-cast v0, LG9/a;

    .line 14
    .line 15
    return-object v0
.end method

.method public final p()LQ9/d;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/c;->l:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LQ9/d;

    .line 8
    .line 9
    return-object v0
.end method

.method public final q()LH9/b;
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, LL9/c;->s()Lb9/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, LH9/b;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lb9/b;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    check-cast v0, LH9/b;

    .line 14
    .line 15
    return-object v0
.end method

.method public final r()LL9/x;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s()Lb9/b;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/c;->a:Lb9/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final t()Ljava/lang/ref/WeakReference;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/c;->i:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object v0
.end method

.method public final u()Lxc/N;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/c;->h:Lxc/N;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v()Lxc/N;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/c;->g:Lxc/N;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w()LI9/a;
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, LL9/c;->s()Lb9/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, LI9/a;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lb9/b;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    check-cast v0, LI9/a;

    .line 14
    .line 15
    return-object v0
.end method

.method public final x()Ljava/io/File;
    .locals 2

    .line 1
    invoke-direct {p0}, LL9/c;->k()LH9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, LH9/a;->b()Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Ld9/g;

    .line 15
    .line 16
    const-string v1, "expo.modules.interfaces.filesystem.AppDirectories"

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ld9/g;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public final y()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 2
    .line 3
    invoke-virtual {v0}, LL9/x;->g()Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 12
    .line 13
    return-object v0
.end method

.method public final z()LL9/q;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/c;->b:LL9/x;

    .line 2
    .line 3
    invoke-virtual {v0}, LL9/x;->h()LL9/q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
