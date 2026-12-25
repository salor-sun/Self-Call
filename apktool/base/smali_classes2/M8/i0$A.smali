.class final LM8/i0$A;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0;->o(LM8/i;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:I

.field w:I

.field private synthetic x:Ljava/lang/Object;

.field final synthetic y:LM8/i0;

.field final synthetic z:LM8/i;


# direct methods
.method constructor <init>(LM8/i0;LM8/i;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$A;->y:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$A;->z:LM8/i;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic A(LM8/i0;LN8/f;LM8/i;Lxc/N;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, LM8/i0$A;->E(LM8/i0;LN8/f;LM8/i;Lxc/N;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final D(Lcom/android/billingclient/api/a;ILM8/i0;LM8/i;Lxc/N;LN8/f;)LMa/D;
    .locals 8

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
    const-class v4, Lx3/k;

    .line 7
    .line 8
    invoke-virtual {v4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    new-instance v7, LM8/F0;

    .line 17
    .line 18
    invoke-direct {v7, p2, p5, p3, p4}, LM8/F0;-><init>(LM8/i0;LN8/f;LM8/i;Lxc/N;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v5, v6, v7}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    const-string p4, "isBillingProgramAvailableAsync"

    .line 30
    .line 31
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 32
    .line 33
    filled-new-array {v5, v4}, [Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {p3, p4, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p3, p0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :catch_0
    move-exception p0

    .line 54
    goto :goto_0

    .line 55
    :catch_1
    move-exception p0

    .line 56
    goto :goto_1

    .line 57
    :goto_0
    sget-object p1, LM8/V;->a:LM8/V;

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    new-instance p3, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string p4, "Failed to check billing program availability: "

    .line 69
    .line 70
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p1, p2, p0, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance p1, LM8/T$t;

    .line 84
    .line 85
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    if-nez p2, :cond_0

    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    :cond_0
    invoke-direct {p1, p2}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-static {p5, p1, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :catch_2
    new-instance p0, LM8/T$f;

    .line 107
    .line 108
    invoke-direct {p0, v3, v1, v3}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 109
    .line 110
    .line 111
    invoke-static {p5, p0, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :goto_1
    sget-object p1, LM8/V;->a:LM8/V;

    .line 116
    .line 117
    const-string p2, "isBillingProgramAvailableAsync not found. Requires Billing Library 8.2.0+"

    .line 118
    .line 119
    invoke-virtual {p1, p2, p0, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    new-instance p0, LM8/T$f;

    .line 123
    .line 124
    invoke-direct {p0, v3, v1, v3}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 125
    .line 126
    .line 127
    invoke-static {p5, p0, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :goto_2
    sget-object p0, LMa/D;->a:LMa/D;

    .line 131
    .line 132
    return-object p0
.end method

.method private static final E(LM8/i0;LN8/f;LM8/i;Lxc/N;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p5}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    const-string p4, "onBillingProgramAvailabilityResponse"

    .line 6
    .line 7
    invoke-static {p3, p4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const/4 p4, 0x0

    .line 12
    if-eqz p3, :cond_11

    .line 13
    .line 14
    const/4 p3, 0x0

    .line 15
    if-eqz p6, :cond_0

    .line 16
    .line 17
    aget-object p5, p6, p3

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p5, p4

    .line 21
    :goto_0
    instance-of v0, p5, Lcom/android/billingclient/api/e;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    check-cast p5, Lcom/android/billingclient/api/e;

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move-object p5, p4

    .line 29
    :goto_1
    if-nez p5, :cond_2

    .line 30
    .line 31
    const-string p5, "Missing Billing Program availability result"

    .line 32
    .line 33
    invoke-static {p0, p5}, LM8/i0;->I(LM8/i0;Ljava/lang/String;)Lcom/android/billingclient/api/e;

    .line 34
    .line 35
    .line 36
    move-result-object p5

    .line 37
    :cond_2
    sget-object v0, LM8/V;->a:LM8/V;

    .line 38
    .line 39
    if-eqz p5, :cond_3

    .line 40
    .line 41
    invoke-virtual {p5}, Lcom/android/billingclient/api/e;->c()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    move-object v1, p4

    .line 51
    :goto_2
    if-eqz p5, :cond_4

    .line 52
    .line 53
    invoke-virtual {p5}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    goto :goto_3

    .line 58
    :cond_4
    move-object v2, p4

    .line 59
    :goto_3
    new-instance v3, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v4, "Billing program availability result: "

    .line 65
    .line 66
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v1, " - "

    .line 73
    .line 74
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const-string v2, "OpenIapModule"

    .line 85
    .line 86
    invoke-virtual {v0, v1, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p5}, Lcom/android/billingclient/api/e;->c()I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    const/4 v1, -0x2

    .line 94
    const/4 v2, 0x1

    .line 95
    const/4 v3, 0x2

    .line 96
    if-eq v0, v1, :cond_6

    .line 97
    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    invoke-static {p5}, LM8/U;->c(Lcom/android/billingclient/api/e;)LM8/T;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-static {p1, p0, p4, v3, p4}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    return-object p4

    .line 108
    :cond_5
    move p3, v2

    .line 109
    :cond_6
    if-eqz p6, :cond_7

    .line 110
    .line 111
    invoke-static {p6, v2}, LNa/n;->a0([Ljava/lang/Object;I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p5

    .line 115
    goto :goto_4

    .line 116
    :cond_7
    move-object p5, p4

    .line 117
    :goto_4
    sget-object p6, LM8/i;->x:LM8/i;

    .line 118
    .line 119
    if-ne p2, p6, :cond_9

    .line 120
    .line 121
    if-eqz p3, :cond_9

    .line 122
    .line 123
    :try_start_0
    sget-object p6, LMa/q;->r:LMa/q$a;

    .line 124
    .line 125
    if-eqz p5, :cond_8

    .line 126
    .line 127
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    move-result-object p6

    .line 131
    const-string v0, "getBillingChoiceAvailabilityDetails"

    .line 132
    .line 133
    invoke-virtual {p6, v0, p4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 134
    .line 135
    .line 136
    move-result-object p6

    .line 137
    if-eqz p6, :cond_8

    .line 138
    .line 139
    invoke-virtual {p6, p5, p4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p5

    .line 143
    goto :goto_5

    .line 144
    :catchall_0
    move-exception p5

    .line 145
    goto :goto_6

    .line 146
    :cond_8
    move-object p5, p4

    .line 147
    :goto_5
    invoke-static {p5}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 151
    goto :goto_7

    .line 152
    :goto_6
    sget-object p6, LMa/q;->r:LMa/q$a;

    .line 153
    .line 154
    invoke-static {p5}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p5

    .line 158
    invoke-static {p5}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p5

    .line 162
    :goto_7
    invoke-static {p5}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result p6

    .line 166
    if-eqz p6, :cond_a

    .line 167
    .line 168
    :cond_9
    move-object p5, p4

    .line 169
    :cond_a
    :try_start_1
    sget-object p6, LMa/q;->r:LMa/q$a;

    .line 170
    .line 171
    if-eqz p5, :cond_b

    .line 172
    .line 173
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    .line 175
    .line 176
    move-result-object p6

    .line 177
    const-string v0, "getChoiceScreenType"

    .line 178
    .line 179
    invoke-virtual {p6, v0, p4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 180
    .line 181
    .line 182
    move-result-object p6

    .line 183
    if-eqz p6, :cond_b

    .line 184
    .line 185
    invoke-virtual {p6, p5, p4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p6

    .line 189
    goto :goto_8

    .line 190
    :catchall_1
    move-exception p0

    .line 191
    goto :goto_a

    .line 192
    :cond_b
    move-object p6, p4

    .line 193
    :goto_8
    instance-of v0, p6, Ljava/lang/Integer;

    .line 194
    .line 195
    if-eqz v0, :cond_c

    .line 196
    .line 197
    check-cast p6, Ljava/lang/Integer;

    .line 198
    .line 199
    goto :goto_9

    .line 200
    :cond_c
    move-object p6, p4

    .line 201
    :goto_9
    invoke-static {p0, p6}, LM8/i0;->G(LM8/i0;Ljava/lang/Integer;)LM8/h;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    invoke-static {p0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 209
    goto :goto_b

    .line 210
    :goto_a
    sget-object p6, LMa/q;->r:LMa/q$a;

    .line 211
    .line 212
    invoke-static {p0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    invoke-static {p0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    :goto_b
    invoke-static {p0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result p6

    .line 224
    if-eqz p6, :cond_d

    .line 225
    .line 226
    move-object p0, p4

    .line 227
    :cond_d
    check-cast p0, LM8/h;

    .line 228
    .line 229
    if-eqz p5, :cond_e

    .line 230
    .line 231
    :try_start_2
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    move-result-object p6

    .line 235
    const-string v0, "isExternalLinkAvailable"

    .line 236
    .line 237
    invoke-virtual {p6, v0, p4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 238
    .line 239
    .line 240
    move-result-object p6

    .line 241
    if-eqz p6, :cond_e

    .line 242
    .line 243
    invoke-virtual {p6, p5, p4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p5

    .line 247
    goto :goto_c

    .line 248
    :catchall_2
    move-exception p5

    .line 249
    goto :goto_e

    .line 250
    :cond_e
    move-object p5, p4

    .line 251
    :goto_c
    instance-of p6, p5, Ljava/lang/Boolean;

    .line 252
    .line 253
    if-eqz p6, :cond_f

    .line 254
    .line 255
    check-cast p5, Ljava/lang/Boolean;

    .line 256
    .line 257
    goto :goto_d

    .line 258
    :cond_f
    move-object p5, p4

    .line 259
    :goto_d
    invoke-static {p5}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object p5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 263
    goto :goto_f

    .line 264
    :goto_e
    sget-object p6, LMa/q;->r:LMa/q$a;

    .line 265
    .line 266
    invoke-static {p5}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object p5

    .line 270
    invoke-static {p5}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object p5

    .line 274
    :goto_f
    invoke-static {p5}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result p6

    .line 278
    if-eqz p6, :cond_10

    .line 279
    .line 280
    move-object p5, p4

    .line 281
    :cond_10
    check-cast p5, Ljava/lang/Boolean;

    .line 282
    .line 283
    new-instance p6, LM8/j;

    .line 284
    .line 285
    invoke-direct {p6, p2, p0, p3, p5}, LM8/j;-><init>(LM8/i;LM8/h;ZLjava/lang/Boolean;)V

    .line 286
    .line 287
    .line 288
    invoke-static {p1, p6, p4, v3, p4}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    :cond_11
    return-object p4
.end method

.method public static synthetic z(Lcom/android/billingclient/api/a;ILM8/i0;LM8/i;Lxc/N;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LM8/i0$A;->D(Lcom/android/billingclient/api/a;ILM8/i0;LM8/i;Lxc/N;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$A;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$A;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$A;->t(Ljava/lang/Object;)Ljava/lang/Object;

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
    new-instance v0, LM8/i0$A;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0$A;->y:LM8/i0;

    .line 4
    .line 5
    iget-object v2, p0, LM8/i0$A;->z:LM8/i;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LM8/i0$A;-><init>(LM8/i0;LM8/i;LQa/e;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LM8/i0$A;->x:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LM8/i0$A;->x:Ljava/lang/Object;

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
    iget v1, p0, LM8/i0$A;->w:I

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
    iget-object v0, p0, LM8/i0$A;->u:Ljava/lang/Object;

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
    iget-object p1, p0, LM8/i0$A;->y:LM8/i0;

    .line 37
    .line 38
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_4

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/android/billingclient/api/a;->e()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    sget-object p1, LM8/V;->a:LM8/V;

    .line 51
    .line 52
    iget-object v1, p0, LM8/i0$A;->z:LM8/i;

    .line 53
    .line 54
    new-instance v3, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v4, "Checking billing program availability for: "

    .line 60
    .line 61
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const-string v3, "OpenIapModule"

    .line 72
    .line 73
    invoke-virtual {p1, v1, v3}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, LM8/i0$A;->y:LM8/i0;

    .line 77
    .line 78
    iget-object v1, p0, LM8/i0$A;->z:LM8/i;

    .line 79
    .line 80
    invoke-static {p1, v1}, LM8/i0;->H(LM8/i0;LM8/i;)I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    iget-object p1, p0, LM8/i0$A;->y:LM8/i0;

    .line 85
    .line 86
    invoke-static {p1}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    iget-object v4, p0, LM8/i0$A;->y:LM8/i0;

    .line 91
    .line 92
    iget-object v5, p0, LM8/i0$A;->z:LM8/i;

    .line 93
    .line 94
    new-instance v1, LM8/E0;

    .line 95
    .line 96
    invoke-direct/range {v1 .. v6}, LM8/E0;-><init>(Lcom/android/billingclient/api/a;ILM8/i0;LM8/i;Lxc/N;)V

    .line 97
    .line 98
    .line 99
    invoke-static {v6}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    iput-object v4, p0, LM8/i0$A;->x:Ljava/lang/Object;

    .line 104
    .line 105
    invoke-static {v2}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    iput-object v4, p0, LM8/i0$A;->u:Ljava/lang/Object;

    .line 110
    .line 111
    iput v3, p0, LM8/i0$A;->v:I

    .line 112
    .line 113
    iput v7, p0, LM8/i0$A;->w:I

    .line 114
    .line 115
    invoke-virtual {p1, v2, v1, p0}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-ne p1, v0, :cond_2

    .line 120
    .line 121
    return-object v0

    .line 122
    :cond_2
    return-object p1

    .line 123
    :cond_3
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 124
    .line 125
    throw p1

    .line 126
    :cond_4
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 127
    .line 128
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
    invoke-virtual {p0, p1, p2}, LM8/i0$A;->C(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
