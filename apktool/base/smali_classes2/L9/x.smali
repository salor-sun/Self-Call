.class public final LL9/x;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/lang/ref/WeakReference;

.field private final b:Ljava/lang/ref/WeakReference;

.field private final c:LL9/q;

.field public d:Lexpo/modules/kotlin/jni/JSIContext;

.field private final e:LL9/p;

.field private final f:Lexpo/modules/kotlin/jni/JNIDeallocator;

.field private final g:Laa/e;

.field private final h:Laa/b;


# direct methods
.method public constructor <init>(LL9/c;Ljava/lang/ref/WeakReference;)V
    .locals 2

    .line 1
    const-string v0, "appContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "reactContextHolder"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LL9/x;->a:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-static {p1}, LL9/z;->a(Ljava/lang/Object;)Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, LL9/x;->b:Ljava/lang/ref/WeakReference;

    .line 21
    .line 22
    new-instance p1, LL9/q;

    .line 23
    .line 24
    invoke-static {p0}, LL9/z;->a(Ljava/lang/Object;)Ljava/lang/ref/WeakReference;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-direct {p1, p2}, LL9/q;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, LL9/x;->c:LL9/q;

    .line 32
    .line 33
    new-instance p1, LQ9/b;

    .line 34
    .line 35
    invoke-direct {p1}, LQ9/b;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p0}, LW9/c;->m(LL9/x;)V

    .line 39
    .line 40
    .line 41
    new-instance p2, LL9/p;

    .line 42
    .line 43
    invoke-direct {p2, p1}, LL9/p;-><init>(LW9/c;)V

    .line 44
    .line 45
    .line 46
    iput-object p2, p0, LL9/x;->e:LL9/p;

    .line 47
    .line 48
    new-instance p1, Lexpo/modules/kotlin/jni/JNIDeallocator;

    .line 49
    .line 50
    const/4 p2, 0x1

    .line 51
    const/4 v0, 0x0

    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-direct {p1, v1, p2, v0}, Lexpo/modules/kotlin/jni/JNIDeallocator;-><init>(ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, LL9/x;->f:Lexpo/modules/kotlin/jni/JNIDeallocator;

    .line 57
    .line 58
    new-instance p1, Laa/e;

    .line 59
    .line 60
    invoke-direct {p1, p0}, Laa/e;-><init>(LL9/x;)V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, LL9/x;->g:Laa/e;

    .line 64
    .line 65
    new-instance p1, Laa/b;

    .line 66
    .line 67
    invoke-direct {p1}, Laa/b;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object p1, p0, LL9/x;->h:Laa/b;

    .line 71
    .line 72
    return-void
.end method

.method private final k()Z
    .locals 1

    .line 1
    iget-object v0, p0, LL9/x;->d:Lexpo/modules/kotlin/jni/JSIContext;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LL9/x;->e:LL9/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LL9/p;->g()LW9/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LQ9/b;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, LW9/c;->m(LL9/x;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LL9/x;->f:Lexpo/modules/kotlin/jni/JNIDeallocator;

    .line 14
    .line 15
    invoke-virtual {v0}, Lexpo/modules/kotlin/jni/JNIDeallocator;->b()LMa/D;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final b()LL9/c;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/x;->b:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LL9/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public final c()Laa/b;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/x;->h:Laa/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LL9/p;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/x;->e:LL9/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Lexpo/modules/kotlin/jni/JNIDeallocator;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/x;->f:Lexpo/modules/kotlin/jni/JNIDeallocator;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Lexpo/modules/kotlin/jni/JSIContext;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/x;->d:Lexpo/modules/kotlin/jni/JSIContext;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "jsiContext"

    .line 7
    .line 8
    invoke-static {v0}, Lbb/n;->t(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0
.end method

.method public final g()Ljava/lang/ref/WeakReference;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/x;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()LL9/q;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/x;->c:LL9/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()Laa/e;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/x;->g:Laa/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, LL9/x;->k()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x2

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {}, LL9/e;->a()Lg9/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v3, "\u26a0\ufe0f JSI interop was already installed"

    .line 15
    .line 16
    invoke-static {v0, v3, v2, v1, v2}, Lg9/d;->g(Lg9/d;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto/16 :goto_4

    .line 23
    .line 24
    :cond_0
    :try_start_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v3, ".installJSIContext"

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v3, "ExpoModulesCore"

    .line 42
    .line 43
    new-instance v4, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v5, "["

    .line 49
    .line 50
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v3, "] "

    .line 57
    .line 58
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0}, Lb3/a;->c(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    .line 70
    .line 71
    :try_start_2
    new-instance v0, Lexpo/modules/kotlin/jni/JSIContext;

    .line 72
    .line 73
    invoke-direct {v0}, Lexpo/modules/kotlin/jni/JSIContext;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v0}, LL9/x;->l(Lexpo/modules/kotlin/jni/JSIContext;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, LL9/x;->g()Ljava/lang/ref/WeakReference;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 88
    .line 89
    if-nez v0, :cond_1

    .line 90
    .line 91
    goto/16 :goto_3

    .line 92
    .line 93
    :cond_1
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getJavaScriptContextHolder()Lcom/facebook/react/bridge/JavaScriptContextHolder;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    if-eqz v3, :cond_5

    .line 98
    .line 99
    invoke-virtual {v3}, Lcom/facebook/react/bridge/JavaScriptContextHolder;->get()J

    .line 100
    .line 101
    .line 102
    move-result-wide v3

    .line 103
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    .line 108
    .line 109
    .line 110
    move-result-wide v4

    .line 111
    const-wide/16 v6, 0x0

    .line 112
    .line 113
    cmp-long v4, v4, v6

    .line 114
    .line 115
    if-eqz v4, :cond_2

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_2
    move-object v3, v2

    .line 119
    :goto_0
    if-nez v3, :cond_3

    .line 120
    .line 121
    invoke-static {}, LL9/e;->a()Lg9/d;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    const-string v3, "\u274c Cannot install JSI interop - JS runtime pointer is null"

    .line 126
    .line 127
    invoke-static {v0, v3, v2, v1, v2}, Lg9/d;->b(Lg9/d;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    goto :goto_3

    .line 131
    :catchall_1
    move-exception v0

    .line 132
    goto :goto_2

    .line 133
    :cond_3
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    .line 134
    .line 135
    .line 136
    move-result-wide v1

    .line 137
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->isBridgeless()Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_4

    .line 142
    .line 143
    invoke-virtual {p0}, LL9/x;->f()Lexpo/modules/kotlin/jni/JSIContext;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCatalystInstance()Lcom/facebook/react/bridge/CatalystInstance;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-interface {v0}, Lcom/facebook/react/bridge/CatalystInstance;->getRuntimeExecutor()Lcom/facebook/react/bridge/RuntimeExecutor;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v3, p0, v1, v2, v0}, Lexpo/modules/kotlin/jni/JSIContext;->j(LL9/x;JLcom/facebook/react/bridge/RuntimeExecutor;)V

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_4
    invoke-virtual {p0}, LL9/x;->f()Lexpo/modules/kotlin/jni/JSIContext;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCatalystInstance()Lcom/facebook/react/bridge/CatalystInstance;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-interface {v0}, Lcom/facebook/react/bridge/CatalystInstance;->getJSCallInvokerHolder()Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    const-string v4, "null cannot be cast to non-null type com.facebook.react.turbomodule.core.CallInvokerHolderImpl"

    .line 175
    .line 176
    invoke-static {v0, v4}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    check-cast v0, Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;

    .line 180
    .line 181
    invoke-virtual {v3, p0, v1, v2, v0}, Lexpo/modules/kotlin/jni/JSIContext;->e(LL9/x;JLcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;)V

    .line 182
    .line 183
    .line 184
    :goto_1
    invoke-static {}, LL9/e;->a()Lg9/d;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    const-string v1, "\u2705 JSI interop was installed"

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Lg9/d;->c(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 191
    .line 192
    .line 193
    goto :goto_3

    .line 194
    :goto_2
    :try_start_3
    invoke-static {}, LL9/e;->a()Lg9/d;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    new-instance v2, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 201
    .line 202
    .line 203
    const-string v3, "\u274c Cannot install JSI interop: "

    .line 204
    .line 205
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-virtual {v1, v2, v0}, Lg9/d;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 216
    .line 217
    .line 218
    :cond_5
    :goto_3
    sget-object v0, LMa/D;->a:LMa/D;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 219
    .line 220
    :try_start_4
    invoke-static {}, Lb3/a;->f()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 221
    .line 222
    .line 223
    monitor-exit p0

    .line 224
    return-void

    .line 225
    :catchall_2
    move-exception v0

    .line 226
    :try_start_5
    invoke-static {}, Lb3/a;->f()V

    .line 227
    .line 228
    .line 229
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 230
    :goto_4
    monitor-exit p0

    .line 231
    throw v0
.end method

.method public final l(Lexpo/modules/kotlin/jni/JSIContext;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LL9/x;->d:Lexpo/modules/kotlin/jni/JSIContext;

    .line 7
    .line 8
    return-void
.end method
