.class final LM8/i0$T;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0;->k(Landroid/app/Activity;LM8/J;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:I

.field private synthetic w:Ljava/lang/Object;

.field final synthetic x:LM8/i0;

.field final synthetic y:LM8/J;

.field final synthetic z:Landroid/app/Activity;


# direct methods
.method constructor <init>(LM8/i0;LM8/J;Landroid/app/Activity;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$T;->x:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$T;->y:LM8/J;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$T;->z:Landroid/app/Activity;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic A(LM8/J;LM8/i0;Lcom/android/billingclient/api/a;Landroid/app/Activity;Lxc/N;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LM8/i0$T;->D(LM8/J;LM8/i0;Lcom/android/billingclient/api/a;Landroid/app/Activity;Lxc/N;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final D(LM8/J;LM8/i0;Lcom/android/billingclient/api/a;Landroid/app/Activity;Lxc/N;LN8/f;)LMa/D;
    .locals 10

    .line 1
    const-string v0, "OpenIapModule"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x0

    .line 6
    :try_start_0
    const-class v4, Lx3/v;

    .line 7
    .line 8
    const-class v5, Lx3/v$a;

    .line 9
    .line 10
    const-string v6, "newBuilder"

    .line 11
    .line 12
    invoke-virtual {v4, v6, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    invoke-virtual {v6, v3, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, LM8/J;->a()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    if-nez v7, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object p0, v3

    .line 36
    :goto_0
    if-nez p0, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catch_0
    move-exception p0

    .line 40
    goto/16 :goto_4

    .line 41
    .line 42
    :catch_1
    move-exception p0

    .line 43
    goto/16 :goto_5

    .line 44
    .line 45
    :catch_2
    move-exception p0

    .line 46
    goto/16 :goto_6

    .line 47
    .line 48
    :cond_1
    :goto_1
    sget-object p0, LM8/I;->t:LM8/I;

    .line 49
    .line 50
    invoke-static {p0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    :cond_2
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-eqz v7, :cond_3

    .line 63
    .line 64
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    check-cast v7, LM8/I;

    .line 69
    .line 70
    const-string v8, "addInAppMessageCategoryToShow"

    .line 71
    .line 72
    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 73
    .line 74
    filled-new-array {v9}, [Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    invoke-virtual {v5, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    invoke-static {p1, v7}, LM8/i0;->h0(LM8/i0;LM8/I;)I

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    invoke-virtual {v8, v6, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_3
    const-string p0, "build"

    .line 99
    .line 100
    invoke-virtual {v5, p0, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {p0, v6, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    const-class v5, Lx3/w;

    .line 109
    .line 110
    invoke-virtual {v5}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    filled-new-array {v5}, [Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    new-instance v8, LM8/N0;

    .line 119
    .line 120
    invoke-direct {v8, p4, p5, p1}, LM8/N0;-><init>(Lxc/N;LN8/f;LM8/i0;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v6, v7, v8}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    move-result-object p4

    .line 131
    const-string v6, "showInAppMessages"

    .line 132
    .line 133
    const-class v7, Landroid/app/Activity;

    .line 134
    .line 135
    filled-new-array {v7, v4, v5}, [Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    invoke-virtual {p4, v6, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 140
    .line 141
    .line 142
    move-result-object p4

    .line 143
    filled-new-array {p3, p0, p1}, [Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-virtual {p4, p2, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    instance-of p1, p0, Lcom/android/billingclient/api/e;

    .line 152
    .line 153
    if-eqz p1, :cond_4

    .line 154
    .line 155
    check-cast p0, Lcom/android/billingclient/api/e;

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_4
    move-object p0, v3

    .line 159
    :goto_3
    if-eqz p0, :cond_6

    .line 160
    .line 161
    invoke-virtual {p0}, Lcom/android/billingclient/api/e;->c()I

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    if-eqz p1, :cond_6

    .line 166
    .line 167
    new-instance p1, LM8/T$t;

    .line 168
    .line 169
    invoke-virtual {p0}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-direct {p1, p0}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-static {p5, p1, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 177
    .line 178
    .line 179
    goto :goto_7

    .line 180
    :goto_4
    sget-object p1, LM8/V;->a:LM8/V;

    .line 181
    .line 182
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    new-instance p3, Ljava/lang/StringBuilder;

    .line 187
    .line 188
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 189
    .line 190
    .line 191
    const-string p4, "Failed to show in-app messages: "

    .line 192
    .line 193
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    invoke-virtual {p1, p2, p0, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    new-instance p1, LM8/T$t;

    .line 207
    .line 208
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    if-nez p2, :cond_5

    .line 213
    .line 214
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    :cond_5
    invoke-direct {p1, p2}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-static {p5, p1, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    goto :goto_7

    .line 229
    :goto_5
    sget-object p1, LM8/V;->a:LM8/V;

    .line 230
    .line 231
    const-string p2, "InAppMessageParams not found. Requires Billing Library 4.1.0+"

    .line 232
    .line 233
    invoke-virtual {p1, p2, p0, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    new-instance p0, LM8/T$f;

    .line 237
    .line 238
    invoke-direct {p0, v3, v1, v3}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 239
    .line 240
    .line 241
    invoke-static {p5, p0, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    goto :goto_7

    .line 245
    :goto_6
    sget-object p1, LM8/V;->a:LM8/V;

    .line 246
    .line 247
    const-string p2, "showInAppMessages not found. Requires Billing Library 4.1.0+"

    .line 248
    .line 249
    invoke-virtual {p1, p2, p0, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    new-instance p0, LM8/T$f;

    .line 253
    .line 254
    invoke-direct {p0, v3, v1, v3}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 255
    .line 256
    .line 257
    invoke-static {p5, p0, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    :cond_6
    :goto_7
    sget-object p0, LMa/D;->a:LMa/D;

    .line 261
    .line 262
    return-object p0
.end method

.method private static final E(Lxc/N;LN8/f;LM8/i0;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p4}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p3, "onInAppMessageResponse"

    .line 6
    .line 7
    invoke-static {p0, p3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 p3, 0x0

    .line 12
    if-eqz p0, :cond_7

    .line 13
    .line 14
    if-eqz p5, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    aget-object p0, p5, p0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p0, p3

    .line 21
    :goto_0
    :try_start_0
    sget-object p4, LMa/q;->r:LMa/q$a;

    .line 22
    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object p4

    .line 29
    const-string p5, "getResponseCode"

    .line 30
    .line 31
    invoke-virtual {p4, p5, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 32
    .line 33
    .line 34
    move-result-object p4

    .line 35
    if-eqz p4, :cond_1

    .line 36
    .line 37
    invoke-virtual {p4, p0, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p4

    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p4

    .line 43
    goto :goto_3

    .line 44
    :cond_1
    move-object p4, p3

    .line 45
    :goto_1
    instance-of p5, p4, Ljava/lang/Integer;

    .line 46
    .line 47
    if-eqz p5, :cond_2

    .line 48
    .line 49
    check-cast p4, Ljava/lang/Integer;

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    move-object p4, p3

    .line 53
    :goto_2
    invoke-static {p4}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    goto :goto_4

    .line 58
    :goto_3
    sget-object p5, LMa/q;->r:LMa/q$a;

    .line 59
    .line 60
    invoke-static {p4}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p4

    .line 64
    invoke-static {p4}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p4

    .line 68
    :goto_4
    invoke-static {p4}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p5

    .line 72
    if-eqz p5, :cond_3

    .line 73
    .line 74
    move-object p4, p3

    .line 75
    :cond_3
    check-cast p4, Ljava/lang/Integer;

    .line 76
    .line 77
    if-eqz p0, :cond_4

    .line 78
    .line 79
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    move-result-object p5

    .line 83
    const-string v0, "getPurchaseToken"

    .line 84
    .line 85
    invoke-virtual {p5, v0, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 86
    .line 87
    .line 88
    move-result-object p5

    .line 89
    if-eqz p5, :cond_4

    .line 90
    .line 91
    invoke-virtual {p5, p0, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    goto :goto_5

    .line 96
    :catchall_1
    move-exception p0

    .line 97
    goto :goto_7

    .line 98
    :cond_4
    move-object p0, p3

    .line 99
    :goto_5
    instance-of p5, p0, Ljava/lang/String;

    .line 100
    .line 101
    if-eqz p5, :cond_5

    .line 102
    .line 103
    check-cast p0, Ljava/lang/String;

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_5
    move-object p0, p3

    .line 107
    :goto_6
    invoke-static {p0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 111
    goto :goto_8

    .line 112
    :goto_7
    sget-object p5, LMa/q;->r:LMa/q$a;

    .line 113
    .line 114
    invoke-static {p0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-static {p0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    :goto_8
    invoke-static {p0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result p5

    .line 126
    if-eqz p5, :cond_6

    .line 127
    .line 128
    move-object p0, p3

    .line 129
    :cond_6
    check-cast p0, Ljava/lang/String;

    .line 130
    .line 131
    invoke-static {p2, p4}, LM8/i0;->i0(LM8/i0;Ljava/lang/Integer;)LM8/K;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    new-instance p4, LM8/L;

    .line 136
    .line 137
    invoke-direct {p4, p0, p2}, LM8/L;-><init>(Ljava/lang/String;LM8/K;)V

    .line 138
    .line 139
    .line 140
    const/4 p0, 0x2

    .line 141
    invoke-static {p1, p4, p3, p0, p3}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_7
    return-object p3
.end method

.method public static synthetic z(Lxc/N;LN8/f;LM8/i0;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LM8/i0$T;->E(Lxc/N;LN8/f;LM8/i0;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$T;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$T;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$T;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 4

    .line 1
    new-instance v0, LM8/i0$T;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0$T;->x:LM8/i0;

    .line 4
    .line 5
    iget-object v2, p0, LM8/i0$T;->y:LM8/J;

    .line 6
    .line 7
    iget-object v3, p0, LM8/i0$T;->z:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, LM8/i0$T;-><init>(LM8/i0;LM8/J;Landroid/app/Activity;LQa/e;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LM8/i0$T;->w:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LM8/i0$T;->w:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v6, v0

    .line 4
    check-cast v6, Lxc/N;

    .line 5
    .line 6
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, LM8/i0$T;->v:I

    .line 11
    .line 12
    const/4 v7, 0x1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    if-ne v1, v7, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LM8/i0$T;->u:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 20
    .line 21
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, LM8/i0$T;->x:LM8/i0;

    .line 37
    .line 38
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    if-eqz v4, :cond_4

    .line 43
    .line 44
    invoke-virtual {v4}, Lcom/android/billingclient/api/a;->e()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    iget-object p1, p0, LM8/i0$T;->x:LM8/i0;

    .line 51
    .line 52
    invoke-static {p1}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object v2, p0, LM8/i0$T;->y:LM8/J;

    .line 57
    .line 58
    iget-object v3, p0, LM8/i0$T;->x:LM8/i0;

    .line 59
    .line 60
    iget-object v5, p0, LM8/i0$T;->z:Landroid/app/Activity;

    .line 61
    .line 62
    new-instance v1, LM8/M0;

    .line 63
    .line 64
    invoke-direct/range {v1 .. v6}, LM8/M0;-><init>(LM8/J;LM8/i0;Lcom/android/billingclient/api/a;Landroid/app/Activity;Lxc/N;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v6}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    iput-object v2, p0, LM8/i0$T;->w:Ljava/lang/Object;

    .line 72
    .line 73
    invoke-static {v4}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    iput-object v2, p0, LM8/i0$T;->u:Ljava/lang/Object;

    .line 78
    .line 79
    iput v7, p0, LM8/i0$T;->v:I

    .line 80
    .line 81
    invoke-virtual {p1, v4, v1, p0}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-ne p1, v0, :cond_2

    .line 86
    .line 87
    return-object v0

    .line 88
    :cond_2
    return-object p1

    .line 89
    :cond_3
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 90
    .line 91
    throw p1

    .line 92
    :cond_4
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 93
    .line 94
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LM8/i0$T;->C(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
