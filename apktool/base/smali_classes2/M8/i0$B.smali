.class final LM8/i0$B;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0;->g(Landroid/app/Activity;LM8/O;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM8/i0$B$a;
    }
.end annotation


# instance fields
.field final synthetic A:LM8/O;

.field final synthetic B:Landroid/app/Activity;

.field u:Ljava/lang/Object;

.field v:I

.field w:I

.field x:I

.field y:I

.field final synthetic z:LM8/i0;


# direct methods
.method constructor <init>(LM8/i0;LM8/O;Landroid/app/Activity;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$B;->z:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$B;->A:LM8/O;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$B;->B:Landroid/app/Activity;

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

.method public static synthetic A(IIILM8/O;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, LM8/i0$B;->D(IIILM8/O;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final D(IIILM8/O;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;LN8/f;)LMa/D;
    .locals 11

    .line 1
    move-object/from16 v1, p7

    .line 2
    .line 3
    const-string v2, "OpenIapModule"

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x2

    .line 7
    const/4 v5, 0x0

    .line 8
    :try_start_0
    const-class v0, Lx3/x;

    .line 9
    .line 10
    const-class v6, Lx3/x$a;

    .line 11
    .line 12
    const-string v7, "newBuilder"

    .line 13
    .line 14
    invoke-virtual {v0, v7, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    .line 16
    .line 17
    move-result-object v7

    .line 18
    invoke-virtual {v7, v5, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v7

    .line 22
    const-string v8, "setBillingProgram"

    .line 23
    .line 24
    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 25
    .line 26
    filled-new-array {v9}, [Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    invoke-virtual {v6, v8, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 31
    .line 32
    .line 33
    move-result-object v8

    .line 34
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v8, v7, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    const-string p0, "setLaunchMode"

    .line 46
    .line 47
    filled-new-array {v9}, [Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    invoke-virtual {v6, p0, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p0, v7, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    const-string p0, "setLinkType"

    .line 67
    .line 68
    filled-new-array {v9}, [Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v6, p0, p1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p0, v7, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    const-string p0, "setLinkUri"

    .line 88
    .line 89
    const-class p1, Landroid/net/Uri;

    .line 90
    .line 91
    filled-new-array {p1}, [Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {v6, p0, p1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {p3}, LM8/O;->e()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p0, v7, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p3}, LM8/O;->b()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    if-eqz p0, :cond_1

    .line 119
    .line 120
    invoke-static {p0}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-nez p1, :cond_0

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_0
    move-object p0, v5

    .line 128
    :goto_0
    if-eqz p0, :cond_1

    .line 129
    .line 130
    const-string p1, "setExternalTransactionToken"

    .line 131
    .line 132
    const-class p2, Ljava/lang/String;

    .line 133
    .line 134
    filled-new-array {p2}, [Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    invoke-virtual {v6, p1, p2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-virtual {p1, v7, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :catch_0
    move-exception v0

    .line 151
    move-object p0, v0

    .line 152
    goto :goto_2

    .line 153
    :catch_1
    move-exception v0

    .line 154
    move-object p0, v0

    .line 155
    goto :goto_3

    .line 156
    :cond_1
    :goto_1
    const-string p0, "build"

    .line 157
    .line 158
    invoke-virtual {v6, p0, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-virtual {p0, v7, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    const-class p1, Lx3/y;

    .line 167
    .line 168
    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    filled-new-array {p1}, [Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    move-result-object p3

    .line 176
    new-instance v6, LM8/H0;

    .line 177
    .line 178
    move-object/from16 v7, p6

    .line 179
    .line 180
    invoke-direct {v6, v7, v1}, LM8/H0;-><init>(LM8/i0;LN8/f;)V

    .line 181
    .line 182
    .line 183
    invoke-static {p2, p3, v6}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    .line 189
    .line 190
    move-result-object p3

    .line 191
    const-string v6, "launchExternalLink"

    .line 192
    .line 193
    const-class v7, Landroid/app/Activity;

    .line 194
    .line 195
    filled-new-array {v7, v0, p1}, [Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    invoke-virtual {p3, v6, p1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    move-object/from16 p3, p5

    .line 204
    .line 205
    filled-new-array {p3, p0, p2}, [Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    invoke-virtual {p1, p4, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 210
    .line 211
    .line 212
    goto :goto_4

    .line 213
    :goto_2
    sget-object p1, LM8/V;->a:LM8/V;

    .line 214
    .line 215
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object p2

    .line 219
    new-instance p3, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 222
    .line 223
    .line 224
    const-string v0, "Failed to launch external link: "

    .line 225
    .line 226
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p2

    .line 236
    invoke-virtual {p1, p2, p0, v2}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    new-instance p1, LM8/T$t;

    .line 240
    .line 241
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p2

    .line 245
    if-nez p2, :cond_2

    .line 246
    .line 247
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    :cond_2
    invoke-direct {p1, p2}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    invoke-static {v1, p1, v5, v4, v5}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    goto :goto_4

    .line 262
    :catch_2
    new-instance p0, LM8/T$f;

    .line 263
    .line 264
    invoke-direct {p0, v5, v3, v5}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 265
    .line 266
    .line 267
    invoke-static {v1, p0, v5, v4, v5}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    goto :goto_4

    .line 271
    :goto_3
    sget-object p1, LM8/V;->a:LM8/V;

    .line 272
    .line 273
    const-string p2, "launchExternalLink not found. Requires Billing Library 8.2.0+"

    .line 274
    .line 275
    invoke-virtual {p1, p2, p0, v2}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    new-instance p0, LM8/T$f;

    .line 279
    .line 280
    invoke-direct {p0, v5, v3, v5}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 281
    .line 282
    .line 283
    invoke-static {v1, p0, v5, v4, v5}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    :goto_4
    sget-object p0, LMa/D;->a:LMa/D;

    .line 287
    .line 288
    return-object p0
.end method

.method private static final E(LM8/i0;LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-string p3, "onLaunchExternalLinkResponse"

    .line 6
    .line 7
    invoke-static {p2, p3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    const/4 p3, 0x0

    .line 12
    if-eqz p2, :cond_6

    .line 13
    .line 14
    if-eqz p4, :cond_0

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    aget-object p2, p4, p2

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p2, p3

    .line 21
    :goto_0
    instance-of p4, p2, Lcom/android/billingclient/api/e;

    .line 22
    .line 23
    if-eqz p4, :cond_1

    .line 24
    .line 25
    check-cast p2, Lcom/android/billingclient/api/e;

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move-object p2, p3

    .line 29
    :goto_1
    if-nez p2, :cond_2

    .line 30
    .line 31
    const-string p2, "Missing external link launch result"

    .line 32
    .line 33
    invoke-static {p0, p2}, LM8/i0;->I(LM8/i0;Ljava/lang/String;)Lcom/android/billingclient/api/e;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    :cond_2
    sget-object p0, LM8/V;->a:LM8/V;

    .line 38
    .line 39
    if-eqz p2, :cond_3

    .line 40
    .line 41
    invoke-virtual {p2}, Lcom/android/billingclient/api/e;->c()I

    .line 42
    .line 43
    .line 44
    move-result p4

    .line 45
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object p4

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    move-object p4, p3

    .line 51
    :goto_2
    if-eqz p2, :cond_4

    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    goto :goto_3

    .line 58
    :cond_4
    move-object v0, p3

    .line 59
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v2, "External link launch result: "

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string p4, " - "

    .line 73
    .line 74
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p4

    .line 84
    const-string v0, "OpenIapModule"

    .line 85
    .line 86
    invoke-virtual {p0, p4, v0}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2}, Lcom/android/billingclient/api/e;->c()I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    const/4 p4, 0x2

    .line 94
    if-nez p0, :cond_5

    .line 95
    .line 96
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 97
    .line 98
    invoke-static {p1, p0, p3, p4, p3}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_5
    invoke-static {p2}, LM8/U;->c(Lcom/android/billingclient/api/e;)LM8/T;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-static {p1, p0, p3, p4, p3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_6
    :goto_4
    return-object p3
.end method

.method public static synthetic z(LM8/i0;LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LM8/i0$B;->E(LM8/i0;LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$B;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$B;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$B;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance p1, LM8/i0$B;

    .line 2
    .line 3
    iget-object v0, p0, LM8/i0$B;->z:LM8/i0;

    .line 4
    .line 5
    iget-object v1, p0, LM8/i0$B;->A:LM8/O;

    .line 6
    .line 7
    iget-object v2, p0, LM8/i0$B;->B:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, LM8/i0$B;-><init>(LM8/i0;LM8/O;Landroid/app/Activity;LQa/e;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LM8/i0$B;->y:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LM8/i0$B;->u:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 15
    .line 16
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, LM8/i0$B;->z:LM8/i0;

    .line 32
    .line 33
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    if-eqz v8, :cond_a

    .line 38
    .line 39
    invoke-virtual {v8}, Lcom/android/billingclient/api/a;->e()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_9

    .line 44
    .line 45
    sget-object p1, LM8/V;->a:LM8/V;

    .line 46
    .line 47
    iget-object v1, p0, LM8/i0$B;->A:LM8/O;

    .line 48
    .line 49
    invoke-virtual {v1}, LM8/O;->a()LM8/i;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v3, p0, LM8/i0$B;->A:LM8/O;

    .line 54
    .line 55
    invoke-virtual {v3}, LM8/O;->c()LM8/y;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    iget-object v4, p0, LM8/i0$B;->A:LM8/O;

    .line 60
    .line 61
    invoke-virtual {v4}, LM8/O;->d()LM8/z;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    new-instance v5, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v6, "Launching external link: program="

    .line 71
    .line 72
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v1, ", launchMode="

    .line 79
    .line 80
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v1, ", linkType="

    .line 87
    .line 88
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    const-string v3, "OpenIapModule"

    .line 99
    .line 100
    invoke-virtual {p1, v1, v3}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, LM8/i0$B;->z:LM8/i0;

    .line 104
    .line 105
    iget-object v1, p0, LM8/i0$B;->A:LM8/O;

    .line 106
    .line 107
    invoke-virtual {v1}, LM8/O;->a()LM8/i;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-static {p1, v1}, LM8/i0;->H(LM8/i0;LM8/i;)I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    iget-object p1, p0, LM8/i0$B;->A:LM8/O;

    .line 116
    .line 117
    invoke-virtual {p1}, LM8/O;->c()LM8/y;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    sget-object v1, LM8/i0$B$a;->a:[I

    .line 122
    .line 123
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    aget p1, v1, p1

    .line 128
    .line 129
    const/4 v1, 0x3

    .line 130
    const/4 v3, 0x2

    .line 131
    if-eq p1, v2, :cond_4

    .line 132
    .line 133
    if-eq p1, v3, :cond_3

    .line 134
    .line 135
    if-eq p1, v1, :cond_2

    .line 136
    .line 137
    new-instance p1, LMa/n;

    .line 138
    .line 139
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 140
    .line 141
    .line 142
    throw p1

    .line 143
    :cond_2
    new-instance p1, LM8/T$d;

    .line 144
    .line 145
    const-string v0, "Cannot launch with UNSPECIFIED launch mode"

    .line 146
    .line 147
    invoke-direct {p1, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw p1

    .line 151
    :cond_3
    move v5, v3

    .line 152
    goto :goto_0

    .line 153
    :cond_4
    move v5, v2

    .line 154
    :goto_0
    iget-object p1, p0, LM8/i0$B;->A:LM8/O;

    .line 155
    .line 156
    invoke-virtual {p1}, LM8/O;->d()LM8/z;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    sget-object v6, LM8/i0$B$a;->b:[I

    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    aget p1, v6, p1

    .line 167
    .line 168
    if-eq p1, v2, :cond_7

    .line 169
    .line 170
    if-eq p1, v3, :cond_6

    .line 171
    .line 172
    if-eq p1, v1, :cond_5

    .line 173
    .line 174
    new-instance p1, LMa/n;

    .line 175
    .line 176
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 177
    .line 178
    .line 179
    throw p1

    .line 180
    :cond_5
    new-instance p1, LM8/T$d;

    .line 181
    .line 182
    const-string v0, "Cannot launch with UNSPECIFIED link type"

    .line 183
    .line 184
    invoke-direct {p1, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    throw p1

    .line 188
    :cond_6
    move v6, v3

    .line 189
    goto :goto_1

    .line 190
    :cond_7
    move v6, v2

    .line 191
    :goto_1
    iget-object p1, p0, LM8/i0$B;->z:LM8/i0;

    .line 192
    .line 193
    invoke-static {p1}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    iget-object v7, p0, LM8/i0$B;->A:LM8/O;

    .line 198
    .line 199
    iget-object v9, p0, LM8/i0$B;->B:Landroid/app/Activity;

    .line 200
    .line 201
    iget-object v10, p0, LM8/i0$B;->z:LM8/i0;

    .line 202
    .line 203
    new-instance v3, LM8/G0;

    .line 204
    .line 205
    invoke-direct/range {v3 .. v10}, LM8/G0;-><init>(IIILM8/O;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;)V

    .line 206
    .line 207
    .line 208
    invoke-static {v8}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    iput-object v1, p0, LM8/i0$B;->u:Ljava/lang/Object;

    .line 213
    .line 214
    iput v4, p0, LM8/i0$B;->v:I

    .line 215
    .line 216
    iput v5, p0, LM8/i0$B;->w:I

    .line 217
    .line 218
    iput v6, p0, LM8/i0$B;->x:I

    .line 219
    .line 220
    iput v2, p0, LM8/i0$B;->y:I

    .line 221
    .line 222
    invoke-virtual {p1, v8, v3, p0}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    if-ne p1, v0, :cond_8

    .line 227
    .line 228
    return-object v0

    .line 229
    :cond_8
    return-object p1

    .line 230
    :cond_9
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 231
    .line 232
    throw p1

    .line 233
    :cond_a
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 234
    .line 235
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
    invoke-virtual {p0, p1, p2}, LM8/i0$B;->C(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
