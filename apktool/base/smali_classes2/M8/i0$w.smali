.class final LM8/i0$w;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0;->j(LM8/E;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:I

.field x:I

.field final synthetic y:LM8/i0;

.field final synthetic z:LM8/E;


# direct methods
.method constructor <init>(LM8/i0;LM8/E;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$w;->y:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$w;->z:LM8/E;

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

.method public static synthetic A(LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LM8/i0$w;->E(LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final D(ILM8/i0;LM8/E;Lcom/android/billingclient/api/a;LN8/f;)LMa/D;
    .locals 9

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
    const-class v4, Lx3/t;

    .line 7
    .line 8
    const-class v5, Lx3/t$a;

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
    const-string v7, "setBillingProgram"

    .line 21
    .line 22
    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 23
    .line 24
    filled-new-array {v8}, [Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v8

    .line 28
    invoke-virtual {v5, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {v7, v6, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    const-string p0, "setPlayBillingChoiceImageLayout"

    .line 44
    .line 45
    const-class v7, Ljava/lang/String;

    .line 46
    .line 47
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    invoke-virtual {v5, p0, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p2}, LM8/E;->b()LM8/f;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-static {p1, v7}, LM8/i0;->E(LM8/i0;LM8/f;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p0, v6, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, LM8/E;->c()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_1

    .line 75
    .line 76
    invoke-static {p0}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_0

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    move-object p0, v3

    .line 84
    :goto_0
    if-eqz p0, :cond_1

    .line 85
    .line 86
    const-string p1, "setUserLocale"

    .line 87
    .line 88
    const-class p2, Ljava/util/Locale;

    .line 89
    .line 90
    filled-new-array {p2}, [Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {v5, p1, p2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {p0}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {p1, v6, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :catch_0
    move-exception p0

    .line 111
    goto :goto_2

    .line 112
    :catch_1
    move-exception p0

    .line 113
    goto :goto_3

    .line 114
    :catch_2
    move-exception p0

    .line 115
    goto :goto_4

    .line 116
    :cond_1
    :goto_1
    const-string p0, "build"

    .line 117
    .line 118
    invoke-virtual {v5, p0, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p0, v6, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    const-class p1, Lx3/g;

    .line 127
    .line 128
    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    filled-new-array {p1}, [Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    new-instance v6, LM8/z0;

    .line 137
    .line 138
    invoke-direct {v6, p4}, LM8/z0;-><init>(LN8/f;)V

    .line 139
    .line 140
    .line 141
    invoke-static {p2, v5, v6}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    const-string v6, "getBillingChoiceInfoAsync"

    .line 150
    .line 151
    filled-new-array {v4, p1}, [Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-virtual {v5, v6, p1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    filled-new-array {p0, p2}, [Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    invoke-virtual {p1, p3, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 164
    .line 165
    .line 166
    goto :goto_5

    .line 167
    :goto_2
    sget-object p1, LM8/V;->a:LM8/V;

    .line 168
    .line 169
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    new-instance p3, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 176
    .line 177
    .line 178
    const-string v1, "Failed to get Billing Choice info: "

    .line 179
    .line 180
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    invoke-virtual {p1, p2, p0, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    new-instance p1, LM8/T$t;

    .line 194
    .line 195
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    if-nez p2, :cond_2

    .line 200
    .line 201
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    :cond_2
    invoke-direct {p1, p2}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-static {p4, p1, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    goto :goto_5

    .line 216
    :goto_3
    sget-object p1, LM8/V;->a:LM8/V;

    .line 217
    .line 218
    const-string p2, "GetBillingChoiceInfoParams not found. Requires Billing Library 9.1.0+"

    .line 219
    .line 220
    invoke-virtual {p1, p2, p0, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    new-instance p0, LM8/T$f;

    .line 224
    .line 225
    invoke-direct {p0, v3, v1, v3}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 226
    .line 227
    .line 228
    invoke-static {p4, p0, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    goto :goto_5

    .line 232
    :goto_4
    sget-object p1, LM8/V;->a:LM8/V;

    .line 233
    .line 234
    const-string p2, "getBillingChoiceInfoAsync not found. Requires Billing Library 9.1.0+"

    .line 235
    .line 236
    invoke-virtual {p1, p2, p0, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    new-instance p0, LM8/T$f;

    .line 240
    .line 241
    invoke-direct {p0, v3, v1, v3}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 242
    .line 243
    .line 244
    invoke-static {p4, p0, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    :goto_5
    sget-object p0, LMa/D;->a:LMa/D;

    .line 248
    .line 249
    return-object p0
.end method

.method private static final E(LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "onBillingChoiceInfoResponse"

    .line 6
    .line 7
    invoke-static {p1, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 p2, 0x0

    .line 12
    if-eqz p1, :cond_a

    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    aget-object p1, p3, p1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p1, p2

    .line 21
    :goto_0
    instance-of v0, p1, Lcom/android/billingclient/api/e;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    check-cast p1, Lcom/android/billingclient/api/e;

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move-object p1, p2

    .line 29
    :goto_1
    if-eqz p3, :cond_2

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    invoke-static {p3, v0}, LNa/n;->a0([Ljava/lang/Object;I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move-object p3, p2

    .line 38
    :goto_2
    const/4 v0, 0x2

    .line 39
    if-eqz p1, :cond_7

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_7

    .line 46
    .line 47
    if-eqz p3, :cond_7

    .line 48
    .line 49
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string v1, "getPlayBillingChoiceImageUrl"

    .line 54
    .line 55
    invoke-virtual {p1, v1, p2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1, p3, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    instance-of v1, p1, Ljava/lang/String;

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    check-cast p1, Ljava/lang/String;

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_3
    move-object p1, p2

    .line 71
    :goto_3
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v2, "getPlayBillingLoyaltyInfo"

    .line 76
    .line 77
    invoke-virtual {v1, v2, p2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1, p3, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    instance-of v1, p3, Ljava/lang/String;

    .line 86
    .line 87
    if-eqz v1, :cond_4

    .line 88
    .line 89
    check-cast p3, Ljava/lang/String;

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_4
    move-object p3, p2

    .line 93
    :goto_4
    if-eqz p1, :cond_6

    .line 94
    .line 95
    invoke-static {p1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_5

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_5
    new-instance v1, LM8/g;

    .line 103
    .line 104
    invoke-direct {v1, p1, p3}, LM8/g;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-static {p0, v1, p2, v0, p2}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_6
    :goto_5
    new-instance p1, LM8/T$t;

    .line 112
    .line 113
    const-string p3, "Missing Play Billing choice image URL"

    .line 114
    .line 115
    invoke-direct {p1, p3}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-static {p0, p1, p2, v0, p2}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_7
    if-eqz p1, :cond_8

    .line 123
    .line 124
    invoke-static {p1}, LM8/U;->c(Lcom/android/billingclient/api/e;)LM8/T;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-nez p1, :cond_9

    .line 129
    .line 130
    :cond_8
    new-instance p1, LM8/T$C;

    .line 131
    .line 132
    const-string p3, "Missing Billing Choice info result"

    .line 133
    .line 134
    invoke-direct {p1, p3}, LM8/T$C;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    :cond_9
    invoke-static {p0, p1, p2, v0, p2}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_a
    :goto_6
    return-object p2
.end method

.method public static synthetic z(ILM8/i0;LM8/E;Lcom/android/billingclient/api/a;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LM8/i0$w;->D(ILM8/i0;LM8/E;Lcom/android/billingclient/api/a;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$w;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$w;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$w;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance p1, LM8/i0$w;

    .line 2
    .line 3
    iget-object v0, p0, LM8/i0$w;->y:LM8/i0;

    .line 4
    .line 5
    iget-object v1, p0, LM8/i0$w;->z:LM8/E;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, LM8/i0$w;-><init>(LM8/i0;LM8/E;LQa/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LM8/i0$w;->x:I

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
    iget-object v0, p0, LM8/i0$w;->v:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, LM8/i;

    .line 15
    .line 16
    iget-object v0, p0, LM8/i0$w;->u:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 19
    .line 20
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1

    .line 32
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LM8/i0$w;->y:LM8/i0;

    .line 36
    .line 37
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_5

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/android/billingclient/api/a;->e()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    iget-object v1, p0, LM8/i0$w;->y:LM8/i0;

    .line 50
    .line 51
    iget-object v3, p0, LM8/i0$w;->z:LM8/E;

    .line 52
    .line 53
    invoke-virtual {v3}, LM8/E;->a()LM8/i;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-static {v1, v3}, LM8/i0;->F(LM8/i0;LM8/i;)LM8/i;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    iget-object v3, p0, LM8/i0$w;->y:LM8/i0;

    .line 62
    .line 63
    invoke-static {v3, v1}, LM8/i0;->H(LM8/i0;LM8/i;)I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    sget-object v4, LM8/i;->x:LM8/i;

    .line 68
    .line 69
    if-ne v1, v4, :cond_3

    .line 70
    .line 71
    iget-object v4, p0, LM8/i0$w;->y:LM8/i0;

    .line 72
    .line 73
    invoke-static {v4}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    iget-object v5, p0, LM8/i0$w;->y:LM8/i0;

    .line 78
    .line 79
    iget-object v6, p0, LM8/i0$w;->z:LM8/E;

    .line 80
    .line 81
    new-instance v7, LM8/y0;

    .line 82
    .line 83
    invoke-direct {v7, v3, v5, v6, p1}, LM8/y0;-><init>(ILM8/i0;LM8/E;Lcom/android/billingclient/api/a;)V

    .line 84
    .line 85
    .line 86
    invoke-static {p1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    iput-object v5, p0, LM8/i0$w;->u:Ljava/lang/Object;

    .line 91
    .line 92
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iput-object v1, p0, LM8/i0$w;->v:Ljava/lang/Object;

    .line 97
    .line 98
    iput v3, p0, LM8/i0$w;->w:I

    .line 99
    .line 100
    iput v2, p0, LM8/i0$w;->x:I

    .line 101
    .line 102
    invoke-virtual {v4, p1, v7, p0}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-ne p1, v0, :cond_2

    .line 107
    .line 108
    return-object v0

    .line 109
    :cond_2
    return-object p1

    .line 110
    :cond_3
    new-instance p1, LM8/T$d;

    .line 111
    .line 112
    const-string v0, "getBillingChoiceInfo only supports BILLING_CHOICE"

    .line 113
    .line 114
    invoke-direct {p1, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p1

    .line 118
    :cond_4
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 119
    .line 120
    throw p1

    .line 121
    :cond_5
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 122
    .line 123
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
    invoke-virtual {p0, p1, p2}, LM8/i0$w;->C(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
