.class final LM8/i0$o;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0;->l(LM8/i;LM8/q;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:LM8/q;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:I

.field x:I

.field final synthetic y:LM8/i0;

.field final synthetic z:LM8/i;


# direct methods
.method constructor <init>(LM8/i0;LM8/i;LM8/q;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$o;->y:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$o;->z:LM8/i;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$o;->A:LM8/q;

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

.method public static synthetic A(LN8/f;LM8/i;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LM8/i0$o;->E(LN8/f;LM8/i;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final D(ILjava/lang/Integer;Lcom/android/billingclient/api/a;LM8/i;LN8/f;)LMa/D;
    .locals 9

    .line 1
    const-string v0, "Billing program reporting details require Play Billing 8.2.0+ (8.2.1+ for External Offer)"

    .line 2
    .line 3
    const-string v1, "OpenIapModule"

    .line 4
    .line 5
    :try_start_0
    const-class v2, Lx3/n;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    new-instance v5, LM8/s0;

    .line 16
    .line 17
    invoke-direct {v5, p4, p3}, LM8/s0;-><init>(LN8/f;LM8/i;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v3, v4, v5}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    const-class p4, Lx3/o;

    .line 25
    .line 26
    const-class v3, Lx3/o$a;

    .line 27
    .line 28
    const-string v4, "newBuilder"

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    invoke-virtual {p4, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v4, v5, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    const-string v6, "setBillingProgram"

    .line 40
    .line 41
    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 42
    .line 43
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    invoke-virtual {v3, v6, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {v6, v4, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    if-eqz p1, :cond_0

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result p0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch LM8/T; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    :try_start_1
    const-string p1, "setDeveloperBillingType"

    .line 69
    .line 70
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    invoke-virtual {v3, p1, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p1, v4, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch LM8/T; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :catch_0
    move-exception p0

    .line 91
    goto :goto_1

    .line 92
    :catch_1
    move-exception p0

    .line 93
    goto :goto_2

    .line 94
    :catch_2
    move-exception p0

    .line 95
    :try_start_2
    sget-object p1, LM8/V;->a:LM8/V;

    .line 96
    .line 97
    const-string p2, "setDeveloperBillingType not found. Requires Billing Library 9.1.0+"

    .line 98
    .line 99
    invoke-virtual {p1, p2, p0, v1}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    new-instance p0, LM8/T$f;

    .line 103
    .line 104
    const/4 p1, 0x1

    .line 105
    invoke-direct {p0, v5, p1, v5}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 106
    .line 107
    .line 108
    throw p0

    .line 109
    :catch_3
    move-exception p0

    .line 110
    goto :goto_3

    .line 111
    :cond_0
    :goto_0
    const-string p0, "build"

    .line 112
    .line 113
    invoke-virtual {v3, p0, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p0, v4, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    const-string v3, "createBillingProgramReportingDetailsAsync"

    .line 126
    .line 127
    filled-new-array {p4, v2}, [Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    move-result-object p4

    .line 131
    invoke-virtual {p1, v3, p4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    filled-new-array {p0, p3}, [Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {p1, p2, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_1
    .catch LM8/T; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 140
    .line 141
    .line 142
    sget-object p0, LMa/D;->a:LMa/D;

    .line 143
    .line 144
    return-object p0

    .line 145
    :goto_1
    sget-object p1, LM8/V;->a:LM8/V;

    .line 146
    .line 147
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    new-instance p3, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    const-string p4, "Failed to create billing program reporting details: "

    .line 157
    .line 158
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    invoke-virtual {p1, p2, p0, v1}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    new-instance p1, LM8/T$t;

    .line 172
    .line 173
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    if-nez p2, :cond_1

    .line 178
    .line 179
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    :cond_1
    invoke-direct {p1, p2}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw p1

    .line 191
    :catch_4
    move-exception p0

    .line 192
    throw p0

    .line 193
    :goto_2
    sget-object p1, LM8/V;->a:LM8/V;

    .line 194
    .line 195
    const-string p2, "BillingProgramReportingDetailsParams not found. Requires Billing Library 8.2.0+ (8.2.1+ for External Offer)"

    .line 196
    .line 197
    invoke-virtual {p1, p2, p0, v1}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    new-instance p0, LM8/T$f;

    .line 201
    .line 202
    invoke-direct {p0, v0}, LM8/T$f;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw p0

    .line 206
    :goto_3
    sget-object p1, LM8/V;->a:LM8/V;

    .line 207
    .line 208
    const-string p2, "createBillingProgramReportingDetailsAsync not found. Requires Billing Library 8.2.0+ (8.2.1+ for External Offer)"

    .line 209
    .line 210
    invoke-virtual {p1, p2, p0, v1}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    new-instance p0, LM8/T$f;

    .line 214
    .line 215
    invoke-direct {p0, v0}, LM8/T$f;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    throw p0
.end method

.method private static final E(LN8/f;LM8/i;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    const-string p2, "OpenIapModule"

    .line 2
    .line 3
    invoke-virtual {p3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    const-string v0, "onCreateBillingProgramReportingDetailsResponse"

    .line 8
    .line 9
    invoke-static {p3, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz p3, :cond_a

    .line 15
    .line 16
    if-eqz p4, :cond_0

    .line 17
    .line 18
    const/4 p3, 0x0

    .line 19
    aget-object p3, p4, p3

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object p3, v1

    .line 23
    :goto_0
    instance-of v0, p3, Lcom/android/billingclient/api/e;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    check-cast p3, Lcom/android/billingclient/api/e;

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object p3, v1

    .line 31
    :goto_1
    if-eqz p4, :cond_2

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-static {p4, v0}, LNa/n;->a0([Ljava/lang/Object;I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p4

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move-object p4, v1

    .line 40
    :goto_2
    const/4 v2, 0x2

    .line 41
    if-eqz p3, :cond_6

    .line 42
    .line 43
    invoke-virtual {p3}, Lcom/android/billingclient/api/e;->c()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_6

    .line 48
    .line 49
    if-eqz p4, :cond_6

    .line 50
    .line 51
    :try_start_0
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    const-string v0, "getExternalTransactionToken"

    .line 56
    .line 57
    invoke-virtual {p3, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    invoke-virtual {p3, p4, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    instance-of p4, p3, Ljava/lang/String;

    .line 66
    .line 67
    if-eqz p4, :cond_3

    .line 68
    .line 69
    check-cast p3, Ljava/lang/String;

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :catch_0
    move-exception v0

    .line 73
    move-object p1, v0

    .line 74
    goto :goto_4

    .line 75
    :cond_3
    move-object p3, v1

    .line 76
    :goto_3
    sget-object p4, LM8/V;->a:LM8/V;

    .line 77
    .line 78
    const-string v0, "Billing program reporting token created"

    .line 79
    .line 80
    invoke-virtual {p4, v0, p2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    if-eqz p3, :cond_4

    .line 84
    .line 85
    new-instance p4, LM8/l;

    .line 86
    .line 87
    invoke-direct {p4, p1, p3}, LM8/l;-><init>(LM8/i;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-static {p0, p4, v1, v2, v1}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_6

    .line 94
    .line 95
    :cond_4
    new-instance p1, LM8/T$t;

    .line 96
    .line 97
    const-string p3, "Missing external transaction token"

    .line 98
    .line 99
    invoke-direct {p1, p3}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-static {p0, p1, v1, v2, v1}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    goto :goto_6

    .line 106
    :goto_4
    sget-object p3, LM8/V;->a:LM8/V;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p4

    .line 112
    new-instance v0, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string v3, "Failed to extract token: "

    .line 118
    .line 119
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p4

    .line 129
    invoke-virtual {p3, p4, p1, p2}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    new-instance p2, LM8/T$t;

    .line 133
    .line 134
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p3

    .line 138
    if-nez p3, :cond_5

    .line 139
    .line 140
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p3

    .line 148
    :cond_5
    invoke-direct {p2, p3}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-static {p0, p2, v1, v2, v1}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_6
    sget-object v3, LM8/V;->a:LM8/V;

    .line 156
    .line 157
    if-eqz p3, :cond_7

    .line 158
    .line 159
    invoke-virtual {p3}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    goto :goto_5

    .line 164
    :cond_7
    move-object p1, v1

    .line 165
    :goto_5
    new-instance p2, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    const-string p4, "Reporting details creation failed: "

    .line 171
    .line 172
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    const/4 v7, 0x2

    .line 183
    const/4 v8, 0x0

    .line 184
    const/4 v5, 0x0

    .line 185
    const-string v6, "OpenIapModule"

    .line 186
    .line 187
    invoke-static/range {v3 .. v8}, LM8/V;->e(LM8/V;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    if-eqz p3, :cond_8

    .line 191
    .line 192
    invoke-static {p3}, LM8/U;->c(Lcom/android/billingclient/api/e;)LM8/T;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    if-nez p1, :cond_9

    .line 197
    .line 198
    :cond_8
    new-instance p1, LM8/T$C;

    .line 199
    .line 200
    const-string p2, "Missing Billing Program reporting result"

    .line 201
    .line 202
    invoke-direct {p1, p2}, LM8/T$C;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :cond_9
    invoke-static {p0, p1, v1, v2, v1}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    :cond_a
    :goto_6
    return-object v1
.end method

.method public static synthetic z(ILjava/lang/Integer;Lcom/android/billingclient/api/a;LM8/i;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LM8/i0$o;->D(ILjava/lang/Integer;Lcom/android/billingclient/api/a;LM8/i;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$o;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$o;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$o;->t(Ljava/lang/Object;)Ljava/lang/Object;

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
    new-instance p1, LM8/i0$o;

    .line 2
    .line 3
    iget-object v0, p0, LM8/i0$o;->y:LM8/i0;

    .line 4
    .line 5
    iget-object v1, p0, LM8/i0$o;->z:LM8/i;

    .line 6
    .line 7
    iget-object v2, p0, LM8/i0$o;->A:LM8/q;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, LM8/i0$o;-><init>(LM8/i0;LM8/i;LM8/q;LQa/e;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LM8/i0$o;->x:I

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
    iget-object v0, p0, LM8/i0$o;->v:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Ljava/lang/Integer;

    .line 15
    .line 16
    iget-object v0, p0, LM8/i0$o;->u:Ljava/lang/Object;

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
    iget-object p1, p0, LM8/i0$o;->y:LM8/i0;

    .line 36
    .line 37
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/android/billingclient/api/a;->e()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    sget-object v1, LM8/V;->a:LM8/V;

    .line 50
    .line 51
    iget-object v3, p0, LM8/i0$o;->z:LM8/i;

    .line 52
    .line 53
    new-instance v4, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v5, "Creating billing program reporting details for: "

    .line 59
    .line 60
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    const-string v4, "OpenIapModule"

    .line 71
    .line 72
    invoke-virtual {v1, v3, v4}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, LM8/i0$o;->y:LM8/i0;

    .line 76
    .line 77
    iget-object v3, p0, LM8/i0$o;->z:LM8/i;

    .line 78
    .line 79
    invoke-static {v1, v3}, LM8/i0;->H(LM8/i0;LM8/i;)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    iget-object v3, p0, LM8/i0$o;->y:LM8/i0;

    .line 84
    .line 85
    iget-object v4, p0, LM8/i0$o;->z:LM8/i;

    .line 86
    .line 87
    iget-object v5, p0, LM8/i0$o;->A:LM8/q;

    .line 88
    .line 89
    invoke-static {v3, v4, v5}, LM8/i0;->O(LM8/i0;LM8/i;LM8/q;)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    iget-object v4, p0, LM8/i0$o;->y:LM8/i0;

    .line 94
    .line 95
    invoke-static {v4}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    iget-object v5, p0, LM8/i0$o;->z:LM8/i;

    .line 100
    .line 101
    new-instance v6, LM8/r0;

    .line 102
    .line 103
    invoke-direct {v6, v1, v3, p1, v5}, LM8/r0;-><init>(ILjava/lang/Integer;Lcom/android/billingclient/api/a;LM8/i;)V

    .line 104
    .line 105
    .line 106
    invoke-static {p1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    iput-object v5, p0, LM8/i0$o;->u:Ljava/lang/Object;

    .line 111
    .line 112
    invoke-static {v3}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    iput-object v3, p0, LM8/i0$o;->v:Ljava/lang/Object;

    .line 117
    .line 118
    iput v1, p0, LM8/i0$o;->w:I

    .line 119
    .line 120
    iput v2, p0, LM8/i0$o;->x:I

    .line 121
    .line 122
    invoke-virtual {v4, p1, v6, p0}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-ne p1, v0, :cond_2

    .line 127
    .line 128
    return-object v0

    .line 129
    :cond_2
    return-object p1

    .line 130
    :cond_3
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 131
    .line 132
    throw p1

    .line 133
    :cond_4
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 134
    .line 135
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
    invoke-virtual {p0, p1, p2}, LM8/i0$o;->C(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
