.class public final LP8/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LP8/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LP8/a;

    .line 2
    .line 3
    invoke-direct {v0}, LP8/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LP8/a;->a:LP8/a;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final a(IJ)LM8/Q0;
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long p2, p2, v0

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    sget-object p1, LM8/Q0;->s:LM8/Q0;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 p2, 0x3

    .line 11
    if-ne p1, p2, :cond_1

    .line 12
    .line 13
    sget-object p1, LM8/Q0;->u:LM8/Q0;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_1
    const/4 p2, 0x2

    .line 17
    if-ne p1, p2, :cond_2

    .line 18
    .line 19
    sget-object p1, LM8/Q0;->t:LM8/Q0;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_2
    const/4 p2, 0x1

    .line 23
    if-ne p1, p2, :cond_3

    .line 24
    .line 25
    sget-object p1, LM8/Q0;->t:LM8/Q0;

    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_3
    sget-object p1, LM8/Q0;->v:LM8/Q0;

    .line 29
    .line 30
    return-object p1
.end method

.method private final b(Ljava/util/List;)Lcom/android/billingclient/api/i$c;
    .locals 6

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/android/billingclient/api/i$e;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/android/billingclient/api/i$e;->f()Lcom/android/billingclient/api/i$d;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Lcom/android/billingclient/api/i$d;->a()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v3, "getPricingPhaseList(...)"

    .line 27
    .line 28
    invoke-static {v1, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_2

    .line 40
    .line 41
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    move-object v4, v3

    .line 46
    check-cast v4, Lcom/android/billingclient/api/i$c;

    .line 47
    .line 48
    invoke-virtual {v4}, Lcom/android/billingclient/api/i$c;->f()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    const/4 v5, 0x1

    .line 53
    if-ne v4, v5, :cond_1

    .line 54
    .line 55
    move-object v2, v3

    .line 56
    :cond_2
    check-cast v2, Lcom/android/billingclient/api/i$c;

    .line 57
    .line 58
    if-eqz v2, :cond_0

    .line 59
    .line 60
    return-object v2

    .line 61
    :cond_3
    invoke-static {p1}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Lcom/android/billingclient/api/i$e;

    .line 66
    .line 67
    if-eqz p1, :cond_4

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/android/billingclient/api/i$e;->f()Lcom/android/billingclient/api/i$d;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_4

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/android/billingclient/api/i$d;->a()Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    invoke-static {p1}, LNa/u;->x0(Ljava/util/List;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Lcom/android/billingclient/api/i$c;

    .line 86
    .line 87
    return-object p1

    .line 88
    :cond_4
    return-object v2
.end method

.method private final c(Ljava/lang/String;)LM8/J1;
    .locals 4

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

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
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Lvc/o;

    .line 10
    .line 11
    const-string v2, "P(\\d+)([DWMY])"

    .line 12
    .line 13
    invoke-direct {v0, v2}, Lvc/o;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x2

    .line 18
    invoke-static {v0, p1, v2, v3, v1}, Lvc/o;->b(Lvc/o;Ljava/lang/CharSequence;IILjava/lang/Object;)Lvc/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    return-object v1

    .line 25
    :cond_1
    invoke-interface {p1}, Lvc/l;->b()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v0}, Lvc/q;->n(Ljava/lang/String;)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_a

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-interface {p1}, Lvc/l;->b()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    const/16 v2, 0x44

    .line 61
    .line 62
    if-eq v1, v2, :cond_8

    .line 63
    .line 64
    const/16 v2, 0x4d

    .line 65
    .line 66
    if-eq v1, v2, :cond_6

    .line 67
    .line 68
    const/16 v2, 0x57

    .line 69
    .line 70
    if-eq v1, v2, :cond_4

    .line 71
    .line 72
    const/16 v2, 0x59

    .line 73
    .line 74
    if-eq v1, v2, :cond_2

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    const-string v1, "Y"

    .line 78
    .line 79
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-nez p1, :cond_3

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    sget-object p1, LM8/K1;->v:LM8/K1;

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_4
    const-string v1, "W"

    .line 90
    .line 91
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-nez p1, :cond_5

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_5
    sget-object p1, LM8/K1;->t:LM8/K1;

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_6
    const-string v1, "M"

    .line 102
    .line 103
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-nez p1, :cond_7

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_7
    sget-object p1, LM8/K1;->u:LM8/K1;

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_8
    const-string v1, "D"

    .line 114
    .line 115
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-nez p1, :cond_9

    .line 120
    .line 121
    :goto_0
    sget-object p1, LM8/K1;->w:LM8/K1;

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_9
    sget-object p1, LM8/K1;->s:LM8/K1;

    .line 125
    .line 126
    :goto_1
    new-instance v1, LM8/J1;

    .line 127
    .line 128
    invoke-direct {v1, p1, v0}, LM8/J1;-><init>(LM8/K1;I)V

    .line 129
    .line 130
    .line 131
    :cond_a
    return-object v1
.end method

.method private final e(Lcom/android/billingclient/api/i$b;)LM8/v;
    .locals 22

    .line 1
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->a()Lcom/android/billingclient/api/i$b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    :try_start_0
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 6
    .line 7
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->e()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 18
    .line 19
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const/4 v3, 0x0

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    move-object v0, v3

    .line 35
    :cond_0
    move-object v10, v0

    .line 36
    check-cast v10, Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->b()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    const-string v0, "getFormattedPrice(...)"

    .line 43
    .line 44
    invoke-static {v7, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->i()J

    .line 48
    .line 49
    .line 50
    move-result-wide v4

    .line 51
    long-to-double v4, v4

    .line 52
    const-wide v8, 0x412e848000000000L    # 1000000.0

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    div-double v16, v4, v8

    .line 58
    .line 59
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->j()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    const-string v0, "getPriceCurrencyCode(...)"

    .line 64
    .line 65
    invoke-static {v5, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    sget-object v20, LM8/w;->u:LM8/w;

    .line 69
    .line 70
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->g()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v13

    .line 74
    :try_start_1
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->f()Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-nez v0, :cond_1

    .line 79
    .line 80
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    goto :goto_1

    .line 85
    :catchall_1
    move-exception v0

    .line 86
    goto :goto_2

    .line 87
    :cond_1
    :goto_1
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 91
    goto :goto_3

    .line 92
    :goto_2
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 93
    .line 94
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    :goto_3
    invoke-static {v0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    if-nez v2, :cond_2

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_2
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    :goto_4
    move-object v12, v0

    .line 114
    check-cast v12, Ljava/util/List;

    .line 115
    .line 116
    :try_start_2
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->c()Ljava/lang/Long;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    if-eqz v0, :cond_3

    .line 121
    .line 122
    invoke-virtual {v0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    goto :goto_5

    .line 127
    :catchall_2
    move-exception v0

    .line 128
    goto :goto_6

    .line 129
    :cond_3
    move-object v0, v3

    .line 130
    :goto_5
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 134
    goto :goto_7

    .line 135
    :goto_6
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 136
    .line 137
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    :goto_7
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    if-eqz v2, :cond_4

    .line 150
    .line 151
    move-object v0, v3

    .line 152
    :cond_4
    move-object v9, v0

    .line 153
    check-cast v9, Ljava/lang/String;

    .line 154
    .line 155
    if-eqz v1, :cond_5

    .line 156
    .line 157
    :try_start_3
    invoke-virtual {v1}, Lcom/android/billingclient/api/i$b$a;->b()Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    goto :goto_8

    .line 162
    :catchall_3
    move-exception v0

    .line 163
    goto :goto_9

    .line 164
    :cond_5
    move-object v0, v3

    .line 165
    :goto_8
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 169
    goto :goto_a

    .line 170
    :goto_9
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 171
    .line 172
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    :goto_a
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    if-eqz v2, :cond_6

    .line 185
    .line 186
    move-object v0, v3

    .line 187
    :cond_6
    move-object v14, v0

    .line 188
    check-cast v14, Ljava/lang/Integer;

    .line 189
    .line 190
    if-eqz v1, :cond_7

    .line 191
    .line 192
    :try_start_4
    invoke-virtual {v1}, Lcom/android/billingclient/api/i$b$a;->a()Lcom/android/billingclient/api/i$b$a$a;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    if-eqz v0, :cond_7

    .line 197
    .line 198
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$a$a;->a()J

    .line 199
    .line 200
    .line 201
    move-result-wide v18

    .line 202
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-virtual {v0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    goto :goto_b

    .line 211
    :catchall_4
    move-exception v0

    .line 212
    goto :goto_c

    .line 213
    :cond_7
    move-object v0, v3

    .line 214
    :goto_b
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 218
    goto :goto_d

    .line 219
    :goto_c
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 220
    .line 221
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    :goto_d
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    if-eqz v2, :cond_8

    .line 234
    .line 235
    move-object v0, v3

    .line 236
    :cond_8
    move-object v6, v0

    .line 237
    check-cast v6, Ljava/lang/String;

    .line 238
    .line 239
    if-eqz v1, :cond_9

    .line 240
    .line 241
    :try_start_5
    invoke-virtual {v1}, Lcom/android/billingclient/api/i$b$a;->a()Lcom/android/billingclient/api/i$b$a$a;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    if-eqz v0, :cond_9

    .line 246
    .line 247
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$a$a;->b()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    goto :goto_e

    .line 252
    :catchall_5
    move-exception v0

    .line 253
    goto :goto_f

    .line 254
    :cond_9
    move-object v0, v3

    .line 255
    :goto_e
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 259
    goto :goto_10

    .line 260
    :goto_f
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 261
    .line 262
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    :goto_10
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v1

    .line 274
    if-eqz v1, :cond_a

    .line 275
    .line 276
    move-object v0, v3

    .line 277
    :cond_a
    move-object v8, v0

    .line 278
    check-cast v8, Ljava/lang/String;

    .line 279
    .line 280
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->m()Lcom/android/billingclient/api/i$b$e;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    if-eqz v0, :cond_b

    .line 285
    .line 286
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$e;->b()Ljava/lang/Long;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$e;->a()Ljava/lang/Long;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    new-instance v2, LM8/P1;

    .line 303
    .line 304
    invoke-direct {v2, v0, v1}, LM8/P1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    move-object/from16 v21, v2

    .line 308
    .line 309
    goto :goto_11

    .line 310
    :cond_b
    move-object/from16 v21, v3

    .line 311
    .line 312
    :goto_11
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->d()Lcom/android/billingclient/api/i$b$b;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    if-eqz v0, :cond_c

    .line 317
    .line 318
    new-instance v1, LM8/P;

    .line 319
    .line 320
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$b;->a()I

    .line 321
    .line 322
    .line 323
    move-result v2

    .line 324
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$b;->b()I

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    invoke-direct {v1, v2, v0}, LM8/P;-><init>(II)V

    .line 329
    .line 330
    .line 331
    move-object v11, v1

    .line 332
    goto :goto_12

    .line 333
    :cond_c
    move-object v11, v3

    .line 334
    :goto_12
    :try_start_6
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->h()Lcom/android/billingclient/api/i$b$c;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 342
    goto :goto_13

    .line 343
    :catchall_6
    move-exception v0

    .line 344
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 345
    .line 346
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    :goto_13
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v1

    .line 358
    if-eqz v1, :cond_d

    .line 359
    .line 360
    move-object v0, v3

    .line 361
    :cond_d
    check-cast v0, Lcom/android/billingclient/api/i$b$c;

    .line 362
    .line 363
    if-eqz v0, :cond_e

    .line 364
    .line 365
    new-instance v1, LM8/S0;

    .line 366
    .line 367
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$c;->a()J

    .line 368
    .line 369
    .line 370
    move-result-wide v18

    .line 371
    invoke-static/range {v18 .. v19}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$c;->b()J

    .line 376
    .line 377
    .line 378
    move-result-wide v18

    .line 379
    invoke-static/range {v18 .. v19}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    invoke-direct {v1, v2, v0}, LM8/S0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    move-object v15, v1

    .line 387
    goto :goto_14

    .line 388
    :cond_e
    move-object v15, v3

    .line 389
    :goto_14
    :try_start_7
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->l()Lcom/android/billingclient/api/i$b$d;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 397
    goto :goto_15

    .line 398
    :catchall_7
    move-exception v0

    .line 399
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 400
    .line 401
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    :goto_15
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v1

    .line 413
    if-eqz v1, :cond_f

    .line 414
    .line 415
    move-object v0, v3

    .line 416
    :cond_f
    check-cast v0, Lcom/android/billingclient/api/i$b$d;

    .line 417
    .line 418
    if-eqz v0, :cond_11

    .line 419
    .line 420
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$d;->b()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v1

    .line 424
    const-string v2, "getRentalPeriod(...)"

    .line 425
    .line 426
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    :try_start_8
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$d;->a()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 437
    goto :goto_16

    .line 438
    :catchall_8
    move-exception v0

    .line 439
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 440
    .line 441
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    :goto_16
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    if-eqz v2, :cond_10

    .line 454
    .line 455
    move-object v0, v3

    .line 456
    :cond_10
    check-cast v0, Ljava/lang/String;

    .line 457
    .line 458
    new-instance v2, LM8/r1;

    .line 459
    .line 460
    invoke-direct {v2, v0, v1}, LM8/r1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    move-object/from16 v19, v2

    .line 464
    .line 465
    goto :goto_17

    .line 466
    :cond_11
    move-object/from16 v19, v3

    .line 467
    .line 468
    :goto_17
    :try_start_9
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->k()Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v0

    .line 472
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_9

    .line 476
    goto :goto_18

    .line 477
    :catchall_9
    move-exception v0

    .line 478
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 479
    .line 480
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    :goto_18
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 489
    .line 490
    .line 491
    move-result v1

    .line 492
    if-eqz v1, :cond_12

    .line 493
    .line 494
    goto :goto_19

    .line 495
    :cond_12
    move-object v3, v0

    .line 496
    :goto_19
    move-object/from16 v18, v3

    .line 497
    .line 498
    check-cast v18, Ljava/lang/String;

    .line 499
    .line 500
    new-instance v4, LM8/v;

    .line 501
    .line 502
    invoke-direct/range {v4 .. v21}, LM8/v;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM8/P;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;LM8/S0;DLjava/lang/String;LM8/r1;LM8/w;LM8/P1;)V

    .line 503
    .line 504
    .line 505
    return-object v4
.end method

.method private final g(Lcom/android/billingclient/api/i$b;)LM8/X0;
    .locals 18

    .line 1
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->a()Lcom/android/billingclient/api/i$b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_3

    .line 7
    .line 8
    :try_start_0
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/android/billingclient/api/i$b$a;->b()Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    sget-object v3, LMa/q;->r:LMa/q$a;

    .line 21
    .line 22
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    move-object v0, v2

    .line 37
    :cond_0
    move-object v3, v0

    .line 38
    check-cast v3, Ljava/lang/Integer;

    .line 39
    .line 40
    :try_start_1
    invoke-virtual {v1}, Lcom/android/billingclient/api/i$b$a;->a()Lcom/android/billingclient/api/i$b$a$a;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    new-instance v1, LM8/t;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$a$a;->a()J

    .line 49
    .line 50
    .line 51
    move-result-wide v4

    .line 52
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$a$a;->b()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v5, "getFormattedDiscountAmount(...)"

    .line 61
    .line 62
    invoke-static {v0, v5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-direct {v1, v4, v0}, LM8/t;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :catchall_1
    move-exception v0

    .line 70
    goto :goto_2

    .line 71
    :cond_1
    move-object v1, v2

    .line 72
    :goto_1
    invoke-static {v1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 76
    goto :goto_3

    .line 77
    :goto_2
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 78
    .line 79
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    :goto_3
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_2

    .line 92
    .line 93
    move-object v0, v2

    .line 94
    :cond_2
    check-cast v0, LM8/t;

    .line 95
    .line 96
    new-instance v1, LM8/u;

    .line 97
    .line 98
    invoke-direct {v1, v0, v3}, LM8/u;-><init>(LM8/t;Ljava/lang/Integer;)V

    .line 99
    .line 100
    .line 101
    move-object v5, v1

    .line 102
    goto :goto_4

    .line 103
    :cond_3
    move-object v5, v2

    .line 104
    :goto_4
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->m()Lcom/android/billingclient/api/i$b$e;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eqz v0, :cond_4

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$e;->b()Ljava/lang/Long;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$e;->a()Ljava/lang/Long;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    new-instance v3, LM8/P1;

    .line 127
    .line 128
    invoke-direct {v3, v0, v1}, LM8/P1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    move-object/from16 v17, v3

    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_4
    move-object/from16 v17, v2

    .line 135
    .line 136
    :goto_5
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->d()Lcom/android/billingclient/api/i$b$b;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    if-eqz v0, :cond_5

    .line 141
    .line 142
    new-instance v1, LM8/P;

    .line 143
    .line 144
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$b;->a()I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$b;->b()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    invoke-direct {v1, v3, v0}, LM8/P;-><init>(II)V

    .line 153
    .line 154
    .line 155
    move-object v8, v1

    .line 156
    goto :goto_6

    .line 157
    :cond_5
    move-object v8, v2

    .line 158
    :goto_6
    :try_start_2
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 159
    .line 160
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->h()Lcom/android/billingclient/api/i$b$c;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 168
    goto :goto_7

    .line 169
    :catchall_2
    move-exception v0

    .line 170
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 171
    .line 172
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    :goto_7
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-eqz v1, :cond_6

    .line 185
    .line 186
    move-object v0, v2

    .line 187
    :cond_6
    check-cast v0, Lcom/android/billingclient/api/i$b$c;

    .line 188
    .line 189
    if-eqz v0, :cond_7

    .line 190
    .line 191
    new-instance v1, LM8/S0;

    .line 192
    .line 193
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$c;->a()J

    .line 194
    .line 195
    .line 196
    move-result-wide v3

    .line 197
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$c;->b()J

    .line 202
    .line 203
    .line 204
    move-result-wide v6

    .line 205
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-direct {v1, v3, v0}, LM8/S0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    move-object v12, v1

    .line 213
    goto :goto_8

    .line 214
    :cond_7
    move-object v12, v2

    .line 215
    :goto_8
    :try_start_3
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->l()Lcom/android/billingclient/api/i$b$d;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 223
    goto :goto_9

    .line 224
    :catchall_3
    move-exception v0

    .line 225
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 226
    .line 227
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    :goto_9
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    if-eqz v1, :cond_8

    .line 240
    .line 241
    move-object v0, v2

    .line 242
    :cond_8
    check-cast v0, Lcom/android/billingclient/api/i$b$d;

    .line 243
    .line 244
    if-eqz v0, :cond_a

    .line 245
    .line 246
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$d;->b()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    const-string v3, "getRentalPeriod(...)"

    .line 251
    .line 252
    invoke-static {v1, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    :try_start_4
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$b$d;->a()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 263
    goto :goto_a

    .line 264
    :catchall_4
    move-exception v0

    .line 265
    sget-object v3, LMa/q;->r:LMa/q$a;

    .line 266
    .line 267
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    :goto_a
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v3

    .line 279
    if-eqz v3, :cond_9

    .line 280
    .line 281
    move-object v0, v2

    .line 282
    :cond_9
    check-cast v0, Ljava/lang/String;

    .line 283
    .line 284
    new-instance v3, LM8/r1;

    .line 285
    .line 286
    invoke-direct {v3, v0, v1}, LM8/r1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    move-object/from16 v16, v3

    .line 290
    .line 291
    goto :goto_b

    .line 292
    :cond_a
    move-object/from16 v16, v2

    .line 293
    .line 294
    :goto_b
    :try_start_5
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->k()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 302
    goto :goto_c

    .line 303
    :catchall_5
    move-exception v0

    .line 304
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 305
    .line 306
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    :goto_c
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    if-eqz v1, :cond_b

    .line 319
    .line 320
    move-object v0, v2

    .line 321
    :cond_b
    move-object v15, v0

    .line 322
    check-cast v15, Ljava/lang/String;

    .line 323
    .line 324
    :try_start_6
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->e()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 332
    goto :goto_d

    .line 333
    :catchall_6
    move-exception v0

    .line 334
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 335
    .line 336
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    :goto_d
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-eqz v1, :cond_c

    .line 349
    .line 350
    move-object v0, v2

    .line 351
    :cond_c
    move-object v9, v0

    .line 352
    check-cast v9, Ljava/lang/String;

    .line 353
    .line 354
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->g()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    if-nez v0, :cond_d

    .line 359
    .line 360
    const-string v0, ""

    .line 361
    .line 362
    :cond_d
    move-object v11, v0

    .line 363
    :try_start_7
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->f()Ljava/util/List;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    if-nez v0, :cond_e

    .line 368
    .line 369
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    goto :goto_e

    .line 374
    :catchall_7
    move-exception v0

    .line 375
    goto :goto_f

    .line 376
    :cond_e
    :goto_e
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 380
    goto :goto_10

    .line 381
    :goto_f
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 382
    .line 383
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    :goto_10
    invoke-static {v0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    if-nez v1, :cond_f

    .line 396
    .line 397
    goto :goto_11

    .line 398
    :cond_f
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    :goto_11
    move-object v10, v0

    .line 403
    check-cast v10, Ljava/util/List;

    .line 404
    .line 405
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->b()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v6

    .line 409
    const-string v0, "getFormattedPrice(...)"

    .line 410
    .line 411
    invoke-static {v6, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->j()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v14

    .line 418
    const-string v0, "getPriceCurrencyCode(...)"

    .line 419
    .line 420
    invoke-static {v14, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->i()J

    .line 424
    .line 425
    .line 426
    move-result-wide v0

    .line 427
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v13

    .line 431
    :try_start_8
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$b;->c()Ljava/lang/Long;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    if-eqz v0, :cond_10

    .line 436
    .line 437
    invoke-virtual {v0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    goto :goto_12

    .line 442
    :catchall_8
    move-exception v0

    .line 443
    goto :goto_13

    .line 444
    :cond_10
    move-object v0, v2

    .line 445
    :goto_12
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 449
    goto :goto_14

    .line 450
    :goto_13
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 451
    .line 452
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    :goto_14
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 461
    .line 462
    .line 463
    move-result v1

    .line 464
    if-eqz v1, :cond_11

    .line 465
    .line 466
    goto :goto_15

    .line 467
    :cond_11
    move-object v2, v0

    .line 468
    :goto_15
    move-object v7, v2

    .line 469
    check-cast v7, Ljava/lang/String;

    .line 470
    .line 471
    new-instance v4, LM8/X0;

    .line 472
    .line 473
    invoke-direct/range {v4 .. v17}, LM8/X0;-><init>(LM8/u;Ljava/lang/String;Ljava/lang/String;LM8/P;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;LM8/S0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM8/r1;LM8/P1;)V

    .line 474
    .line 475
    .line 476
    return-object v4
.end method

.method private final i(Lcom/android/billingclient/api/i$e;)LM8/I1;
    .locals 33

    .line 1
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$e;->f()Lcom/android/billingclient/api/i$d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$d;->a()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "getPricingPhaseList(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    move-object v2, v0

    .line 19
    check-cast v2, Lcom/android/billingclient/api/i$c;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->c()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v0, v3

    .line 30
    :goto_0
    const-string v4, ""

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    move-object v8, v4

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move-object v8, v0

    .line 37
    :goto_1
    if-eqz v2, :cond_2

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->e()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move-object v0, v3

    .line 45
    :goto_2
    if-nez v0, :cond_3

    .line 46
    .line 47
    move-object v7, v4

    .line 48
    goto :goto_3

    .line 49
    :cond_3
    move-object v7, v0

    .line 50
    :goto_3
    if-eqz v2, :cond_4

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->d()J

    .line 53
    .line 54
    .line 55
    move-result-wide v4

    .line 56
    long-to-double v4, v4

    .line 57
    const-wide v9, 0x412e848000000000L    # 1000000.0

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    div-double/2addr v4, v9

    .line 63
    :goto_4
    move-wide/from16 v20, v4

    .line 64
    .line 65
    goto :goto_5

    .line 66
    :cond_4
    const-wide/16 v4, 0x0

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :goto_5
    if-eqz v2, :cond_5

    .line 70
    .line 71
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->b()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-eqz v0, :cond_5

    .line 76
    .line 77
    sget-object v4, LP8/a;->a:LP8/a;

    .line 78
    .line 79
    invoke-direct {v4, v0}, LP8/a;->c(Ljava/lang/String;)LM8/J1;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    move-object/from16 v18, v0

    .line 84
    .line 85
    goto :goto_6

    .line 86
    :cond_5
    move-object/from16 v18, v3

    .line 87
    .line 88
    :goto_6
    if-eqz v2, :cond_6

    .line 89
    .line 90
    sget-object v0, LP8/a;->a:LP8/a;

    .line 91
    .line 92
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->f()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->d()J

    .line 97
    .line 98
    .line 99
    move-result-wide v5

    .line 100
    invoke-direct {v0, v4, v5, v6}, LP8/a;->a(IJ)LM8/Q0;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    move-object/from16 v17, v0

    .line 105
    .line 106
    goto :goto_7

    .line 107
    :cond_6
    move-object/from16 v17, v3

    .line 108
    .line 109
    :goto_7
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$e;->c()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-nez v0, :cond_7

    .line 114
    .line 115
    if-eqz v2, :cond_7

    .line 116
    .line 117
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->d()J

    .line 118
    .line 119
    .line 120
    move-result-wide v4

    .line 121
    const-wide/16 v9, 0x0

    .line 122
    .line 123
    cmp-long v0, v4, v9

    .line 124
    .line 125
    if-nez v0, :cond_7

    .line 126
    .line 127
    sget-object v0, LM8/w;->s:LM8/w;

    .line 128
    .line 129
    :goto_8
    move-object/from16 v25, v0

    .line 130
    .line 131
    goto :goto_9

    .line 132
    :cond_7
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$e;->c()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_8

    .line 137
    .line 138
    sget-object v0, LM8/w;->t:LM8/w;

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_8
    sget-object v0, LM8/w;->s:LM8/w;

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :goto_9
    :try_start_0
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 145
    .line 146
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$e;->b()Lcom/android/billingclient/api/i$a;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 154
    goto :goto_a

    .line 155
    :catchall_0
    move-exception v0

    .line 156
    sget-object v4, LMa/q;->r:LMa/q$a;

    .line 157
    .line 158
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    :goto_a
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    if-eqz v4, :cond_9

    .line 171
    .line 172
    move-object v0, v3

    .line 173
    :cond_9
    check-cast v0, Lcom/android/billingclient/api/i$a;

    .line 174
    .line 175
    if-eqz v0, :cond_a

    .line 176
    .line 177
    new-instance v4, LM8/N;

    .line 178
    .line 179
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$a;->a()I

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$a;->b()I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    invoke-direct {v4, v5, v0}, LM8/N;-><init>(II)V

    .line 188
    .line 189
    .line 190
    move-object v10, v4

    .line 191
    goto :goto_b

    .line 192
    :cond_a
    move-object v10, v3

    .line 193
    :goto_b
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$e;->c()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    if-nez v0, :cond_b

    .line 198
    .line 199
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$e;->a()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    const-string v4, "getBasePlanId(...)"

    .line 204
    .line 205
    invoke-static {v0, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    :cond_b
    move-object v9, v0

    .line 209
    if-eqz v2, :cond_c

    .line 210
    .line 211
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->a()I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    :cond_c
    move-object/from16 v19, v3

    .line 220
    .line 221
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$e;->a()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v6

    .line 225
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$e;->e()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v16

    .line 229
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$e;->d()Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v15

    .line 233
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i$e;->f()Lcom/android/billingclient/api/i$d;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$d;->a()Ljava/util/List;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    new-instance v1, Ljava/util/ArrayList;

    .line 245
    .line 246
    const/16 v2, 0xa

    .line 247
    .line 248
    invoke-static {v0, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 253
    .line 254
    .line 255
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    if-eqz v2, :cond_d

    .line 264
    .line 265
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    check-cast v2, Lcom/android/billingclient/api/i$c;

    .line 270
    .line 271
    new-instance v26, LM8/T0;

    .line 272
    .line 273
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->a()I

    .line 274
    .line 275
    .line 276
    move-result v27

    .line 277
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->b()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    const-string v4, "getBillingPeriod(...)"

    .line 282
    .line 283
    invoke-static {v3, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->c()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    const-string v5, "getFormattedPrice(...)"

    .line 291
    .line 292
    invoke-static {v4, v5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->d()J

    .line 296
    .line 297
    .line 298
    move-result-wide v11

    .line 299
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v30

    .line 303
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->e()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    const-string v11, "getPriceCurrencyCode(...)"

    .line 308
    .line 309
    invoke-static {v5, v11}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$c;->f()I

    .line 313
    .line 314
    .line 315
    move-result v32

    .line 316
    move-object/from16 v28, v3

    .line 317
    .line 318
    move-object/from16 v29, v4

    .line 319
    .line 320
    move-object/from16 v31, v5

    .line 321
    .line 322
    invoke-direct/range {v26 .. v32}, LM8/T0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 323
    .line 324
    .line 325
    move-object/from16 v2, v26

    .line 326
    .line 327
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    goto :goto_c

    .line 331
    :cond_d
    new-instance v0, LM8/U0;

    .line 332
    .line 333
    invoke-direct {v0, v1}, LM8/U0;-><init>(Ljava/util/List;)V

    .line 334
    .line 335
    .line 336
    new-instance v5, LM8/I1;

    .line 337
    .line 338
    const v26, 0x301e0

    .line 339
    .line 340
    .line 341
    const/16 v27, 0x0

    .line 342
    .line 343
    const/4 v11, 0x0

    .line 344
    const/4 v12, 0x0

    .line 345
    const/4 v13, 0x0

    .line 346
    const/4 v14, 0x0

    .line 347
    const/16 v23, 0x0

    .line 348
    .line 349
    const/16 v24, 0x0

    .line 350
    .line 351
    move-object/from16 v22, v0

    .line 352
    .line 353
    invoke-direct/range {v5 .. v27}, LM8/I1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM8/N;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;LM8/Q0;LM8/J1;Ljava/lang/Integer;DLM8/U0;Ljava/lang/String;Ljava/lang/Double;LM8/w;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 354
    .line 355
    .line 356
    return-object v5
.end method


# virtual methods
.method public final d(I)LM8/c1;
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p1, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    sget-object p1, LM8/c1;->v:LM8/c1;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    sget-object p1, LM8/c1;->u:LM8/c1;

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_1
    sget-object p1, LM8/c1;->t:LM8/c1;

    .line 14
    .line 15
    return-object p1
.end method

.method public final f(Lcom/android/billingclient/api/i;)LM8/W0;
    .locals 23

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/android/billingclient/api/i;->d()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 21
    .line 22
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x0

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    move-object v0, v3

    .line 38
    :cond_0
    check-cast v0, Ljava/util/List;

    .line 39
    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :cond_1
    invoke-virtual {v1}, Lcom/android/billingclient/api/i;->c()Lcom/android/billingclient/api/i$b;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$b;->b()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    move-object v4, v3

    .line 58
    :goto_1
    const-string v5, ""

    .line 59
    .line 60
    if-nez v4, :cond_3

    .line 61
    .line 62
    move-object v12, v5

    .line 63
    goto :goto_2

    .line 64
    :cond_3
    move-object v12, v4

    .line 65
    :goto_2
    if-eqz v2, :cond_4

    .line 66
    .line 67
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$b;->j()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    goto :goto_3

    .line 72
    :cond_4
    move-object v4, v3

    .line 73
    :goto_3
    if-nez v4, :cond_5

    .line 74
    .line 75
    move-object v7, v5

    .line 76
    goto :goto_4

    .line 77
    :cond_5
    move-object v7, v4

    .line 78
    :goto_4
    if-eqz v2, :cond_6

    .line 79
    .line 80
    invoke-virtual {v2}, Lcom/android/billingclient/api/i$b;->i()J

    .line 81
    .line 82
    .line 83
    move-result-wide v4

    .line 84
    goto :goto_5

    .line 85
    :cond_6
    const-wide/16 v4, 0x0

    .line 86
    .line 87
    :goto_5
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    const/16 v8, 0xa

    .line 92
    .line 93
    if-nez v6, :cond_8

    .line 94
    .line 95
    new-instance v6, Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-static {v0, v8}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    invoke-direct {v6, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    :goto_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    if-eqz v10, :cond_7

    .line 113
    .line 114
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v10

    .line 118
    check-cast v10, Lcom/android/billingclient/api/i$b;

    .line 119
    .line 120
    sget-object v11, LP8/a;->a:LP8/a;

    .line 121
    .line 122
    invoke-static {v10}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    invoke-direct {v11, v10}, LP8/a;->g(Lcom/android/billingclient/api/i$b;)LM8/X0;

    .line 126
    .line 127
    .line 128
    move-result-object v10

    .line 129
    invoke-interface {v6, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_7
    :goto_7
    move-object v15, v6

    .line 134
    goto :goto_8

    .line 135
    :cond_8
    if-eqz v2, :cond_9

    .line 136
    .line 137
    sget-object v6, LP8/a;->a:LP8/a;

    .line 138
    .line 139
    invoke-direct {v6, v2}, LP8/a;->g(Lcom/android/billingclient/api/i$b;)LM8/X0;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    invoke-static {v6}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    goto :goto_7

    .line 148
    :cond_9
    move-object v15, v3

    .line 149
    :goto_8
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 150
    .line 151
    .line 152
    move-result v6

    .line 153
    if-nez v6, :cond_b

    .line 154
    .line 155
    new-instance v3, Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-static {v0, v8}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-eqz v2, :cond_a

    .line 173
    .line 174
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    check-cast v2, Lcom/android/billingclient/api/i$b;

    .line 179
    .line 180
    sget-object v6, LP8/a;->a:LP8/a;

    .line 181
    .line 182
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-direct {v6, v2}, LP8/a;->e(Lcom/android/billingclient/api/i$b;)LM8/v;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-interface {v3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    goto :goto_9

    .line 193
    :cond_a
    :goto_a
    move-object v10, v3

    .line 194
    goto :goto_b

    .line 195
    :cond_b
    if-eqz v2, :cond_a

    .line 196
    .line 197
    sget-object v0, LP8/a;->a:LP8/a;

    .line 198
    .line 199
    invoke-direct {v0, v2}, LP8/a;->e(Lcom/android/billingclient/api/i$b;)LM8/v;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-static {v0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    goto :goto_a

    .line 208
    :goto_b
    new-instance v6, LM8/W0;

    .line 209
    .line 210
    invoke-virtual {v1}, Lcom/android/billingclient/api/i;->a()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    invoke-virtual {v1}, Lcom/android/billingclient/api/i;->a()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v9

    .line 218
    const-string v0, "getDescription(...)"

    .line 219
    .line 220
    invoke-static {v9, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v1}, Lcom/android/billingclient/api/i;->b()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v11

    .line 227
    invoke-virtual {v1}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v13

    .line 231
    const-string v0, "getProductId(...)"

    .line 232
    .line 233
    invoke-static {v13, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1}, Lcom/android/billingclient/api/i;->b()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v14

    .line 240
    const-string v0, "getName(...)"

    .line 241
    .line 242
    invoke-static {v14, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    sget-object v16, LM8/F;->t:LM8/F;

    .line 246
    .line 247
    long-to-double v2, v4

    .line 248
    const-wide v4, 0x412e848000000000L    # 1000000.0

    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    div-double/2addr v2, v4

    .line 254
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 255
    .line 256
    .line 257
    move-result-object v17

    .line 258
    sget-object v18, LM8/c1;->s:LM8/c1;

    .line 259
    .line 260
    invoke-virtual {v1}, Lcom/android/billingclient/api/i;->h()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    const-string v1, "getTitle(...)"

    .line 265
    .line 266
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    sget-object v22, LM8/g1;->s:LM8/g1;

    .line 270
    .line 271
    const/16 v19, 0x0

    .line 272
    .line 273
    const/16 v20, 0x0

    .line 274
    .line 275
    move-object/from16 v21, v0

    .line 276
    .line 277
    invoke-direct/range {v6 .. v22}, LM8/W0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LM8/F;Ljava/lang/Double;LM8/c1;Ljava/util/List;Ljava/util/List;Ljava/lang/String;LM8/g1;)V

    .line 278
    .line 279
    .line 280
    return-object v6
.end method

.method public final h(Lx3/A;Ljava/lang/String;Ljava/lang/String;)LM8/i1;
    .locals 28

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    const-string v2, "<this>"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "productType"

    .line 11
    .line 12
    invoke-static {v0, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, LM8/m1;->r:LM8/m1$a;

    .line 16
    .line 17
    invoke-virtual {v1}, Lx3/A;->h()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-static {v2, v3}, LP8/b;->a(LM8/m1$a;I)LM8/m1;

    .line 22
    .line 23
    .line 24
    move-result-object v20

    .line 25
    const-string v2, "subs"

    .line 26
    .line 27
    invoke-static {v0, v2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/4 v2, 0x0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    :try_start_0
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v3, "isSuspended"

    .line 41
    .line 42
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    instance-of v3, v0, Ljava/lang/Boolean;

    .line 51
    .line 52
    if-eqz v3, :cond_0

    .line 53
    .line 54
    check-cast v0, Ljava/lang/Boolean;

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
    move-object v0, v2

    .line 60
    :goto_0
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    goto :goto_2

    .line 65
    :goto_1
    sget-object v3, LMa/q;->r:LMa/q$a;

    .line 66
    .line 67
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    :goto_2
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_1

    .line 80
    .line 81
    move-object v0, v2

    .line 82
    :cond_1
    check-cast v0, Ljava/lang/Boolean;

    .line 83
    .line 84
    move-object v13, v0

    .line 85
    goto :goto_3

    .line 86
    :cond_2
    move-object v13, v2

    .line 87
    :goto_3
    :try_start_1
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 88
    .line 89
    invoke-virtual {v1}, Lx3/A;->f()Lx3/A$a;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 97
    goto :goto_4

    .line 98
    :catchall_1
    move-exception v0

    .line 99
    sget-object v3, LMa/q;->r:LMa/q$a;

    .line 100
    .line 101
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    :goto_4
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-eqz v3, :cond_3

    .line 114
    .line 115
    move-object v0, v2

    .line 116
    :cond_3
    check-cast v0, Lx3/A$a;

    .line 117
    .line 118
    const-string v3, "getPurchaseToken(...)"

    .line 119
    .line 120
    const-string v4, "getProducts(...)"

    .line 121
    .line 122
    if-eqz v0, :cond_4

    .line 123
    .line 124
    new-instance v5, LM8/R0;

    .line 125
    .line 126
    invoke-virtual {v0}, Lx3/A$a;->a()Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    invoke-static {v6, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, Lx3/A$a;->b()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-static {v0, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-direct {v5, v6, v0}, LM8/R0;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    move-object/from16 v17, v5

    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_4
    move-object/from16 v17, v2

    .line 147
    .line 148
    :goto_5
    invoke-virtual {v1}, Lx3/A;->n()Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    invoke-virtual {v1}, Lx3/A;->d()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    invoke-virtual {v1}, Lx3/A;->b()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v8

    .line 160
    invoke-virtual {v1}, Lx3/A;->c()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    if-nez v5, :cond_5

    .line 165
    .line 166
    invoke-virtual {v1}, Lx3/A;->j()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    invoke-static {v5, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    :cond_5
    move-object v9, v5

    .line 174
    invoke-virtual {v1}, Lx3/A;->g()Ljava/util/List;

    .line 175
    .line 176
    .line 177
    move-result-object v10

    .line 178
    invoke-virtual {v1}, Lx3/A;->m()Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    invoke-virtual {v1}, Lx3/A;->n()Z

    .line 183
    .line 184
    .line 185
    move-result v12

    .line 186
    invoke-virtual {v1}, Lx3/A;->a()Lx3/a;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    if-eqz v5, :cond_6

    .line 191
    .line 192
    invoke-virtual {v5}, Lx3/a;->a()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    move-object v14, v5

    .line 197
    goto :goto_6

    .line 198
    :cond_6
    move-object v14, v2

    .line 199
    :goto_6
    invoke-virtual {v1}, Lx3/A;->a()Lx3/a;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    if-eqz v5, :cond_7

    .line 204
    .line 205
    invoke-virtual {v5}, Lx3/a;->b()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    :cond_7
    move-object v15, v2

    .line 210
    invoke-virtual {v1}, Lx3/A;->e()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v16

    .line 214
    sget-object v18, LM8/F;->t:LM8/F;

    .line 215
    .line 216
    invoke-virtual {v1}, Lx3/A;->g()Ljava/util/List;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-static {v2, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-static {v2}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    check-cast v2, Ljava/lang/String;

    .line 228
    .line 229
    if-nez v2, :cond_8

    .line 230
    .line 231
    const-string v2, ""

    .line 232
    .line 233
    :cond_8
    move-object/from16 v19, v2

    .line 234
    .line 235
    invoke-virtual {v1}, Lx3/A;->j()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v21

    .line 239
    invoke-virtual {v1}, Lx3/A;->k()I

    .line 240
    .line 241
    .line 242
    move-result v22

    .line 243
    invoke-virtual {v1}, Lx3/A;->l()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v23

    .line 247
    sget-object v24, LM8/G;->u:LM8/G;

    .line 248
    .line 249
    invoke-virtual {v1}, Lx3/A;->i()J

    .line 250
    .line 251
    .line 252
    move-result-wide v4

    .line 253
    long-to-double v4, v4

    .line 254
    invoke-virtual {v1}, Lx3/A;->c()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v27

    .line 258
    move-wide/from16 v25, v4

    .line 259
    .line 260
    new-instance v4, LM8/i1;

    .line 261
    .line 262
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 267
    .line 268
    .line 269
    move-result-object v11

    .line 270
    move-object/from16 v6, p3

    .line 271
    .line 272
    invoke-direct/range {v4 .. v27}, LM8/i1;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM8/R0;LM8/F;Ljava/lang/String;LM8/m1;Ljava/lang/String;ILjava/lang/String;LM8/G;DLjava/lang/String;)V

    .line 273
    .line 274
    .line 275
    return-object v4
.end method

.method public final j(Lcom/android/billingclient/api/i;)LM8/e1;
    .locals 26

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/android/billingclient/api/i;->g()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_0
    move-object/from16 v3, p0

    .line 19
    .line 20
    move-object v2, v0

    .line 21
    invoke-direct {v3, v2}, LP8/a;->b(Ljava/util/List;)Lcom/android/billingclient/api/i$c;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    if-eqz v4, :cond_1

    .line 26
    .line 27
    invoke-virtual {v4}, Lcom/android/billingclient/api/i$c;->c()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v0, 0x0

    .line 33
    :goto_0
    const-string v6, ""

    .line 34
    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    move-object v13, v6

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object v13, v0

    .line 40
    :goto_1
    if-eqz v4, :cond_3

    .line 41
    .line 42
    invoke-virtual {v4}, Lcom/android/billingclient/api/i$c;->e()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    const/4 v0, 0x0

    .line 48
    :goto_2
    if-nez v0, :cond_4

    .line 49
    .line 50
    move-object v8, v6

    .line 51
    goto :goto_3

    .line 52
    :cond_4
    move-object v8, v0

    .line 53
    :goto_3
    new-instance v6, Ljava/util/ArrayList;

    .line 54
    .line 55
    const/16 v7, 0xa

    .line 56
    .line 57
    invoke-static {v2, v7}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    :goto_4
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_8

    .line 73
    .line 74
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    move-object v10, v0

    .line 79
    check-cast v10, Lcom/android/billingclient/api/i$e;

    .line 80
    .line 81
    :try_start_0
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 82
    .line 83
    invoke-virtual {v10}, Lcom/android/billingclient/api/i$e;->b()Lcom/android/billingclient/api/i$a;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    goto :goto_5

    .line 92
    :catchall_0
    move-exception v0

    .line 93
    sget-object v11, LMa/q;->r:LMa/q$a;

    .line 94
    .line 95
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    :goto_5
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v11

    .line 107
    if-eqz v11, :cond_5

    .line 108
    .line 109
    const/4 v0, 0x0

    .line 110
    :cond_5
    check-cast v0, Lcom/android/billingclient/api/i$a;

    .line 111
    .line 112
    if-eqz v0, :cond_6

    .line 113
    .line 114
    new-instance v11, LM8/N;

    .line 115
    .line 116
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$a;->a()I

    .line 117
    .line 118
    .line 119
    move-result v12

    .line 120
    invoke-virtual {v0}, Lcom/android/billingclient/api/i$a;->b()I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    invoke-direct {v11, v12, v0}, LM8/N;-><init>(II)V

    .line 125
    .line 126
    .line 127
    move-object/from16 v16, v11

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_6
    const/16 v16, 0x0

    .line 131
    .line 132
    :goto_6
    invoke-virtual {v10}, Lcom/android/billingclient/api/i$e;->a()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v15

    .line 136
    const-string v0, "getBasePlanId(...)"

    .line 137
    .line 138
    invoke-static {v15, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v10}, Lcom/android/billingclient/api/i$e;->c()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v17

    .line 145
    invoke-virtual {v10}, Lcom/android/billingclient/api/i$e;->d()Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    const-string v11, "getOfferTags(...)"

    .line 150
    .line 151
    invoke-static {v0, v11}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v10}, Lcom/android/billingclient/api/i$e;->e()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v11

    .line 158
    const-string v12, "getOfferToken(...)"

    .line 159
    .line 160
    invoke-static {v11, v12}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v10}, Lcom/android/billingclient/api/i$e;->f()Lcom/android/billingclient/api/i$d;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    invoke-virtual {v10}, Lcom/android/billingclient/api/i$d;->a()Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    const-string v12, "getPricingPhaseList(...)"

    .line 172
    .line 173
    invoke-static {v10, v12}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    new-instance v12, Ljava/util/ArrayList;

    .line 177
    .line 178
    invoke-static {v10, v7}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 179
    .line 180
    .line 181
    move-result v14

    .line 182
    invoke-direct {v12, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 186
    .line 187
    .line 188
    move-result-object v10

    .line 189
    :goto_7
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 190
    .line 191
    .line 192
    move-result v14

    .line 193
    if-eqz v14, :cond_7

    .line 194
    .line 195
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v14

    .line 199
    check-cast v14, Lcom/android/billingclient/api/i$c;

    .line 200
    .line 201
    new-instance v18, LM8/T0;

    .line 202
    .line 203
    invoke-virtual {v14}, Lcom/android/billingclient/api/i$c;->a()I

    .line 204
    .line 205
    .line 206
    move-result v19

    .line 207
    invoke-virtual {v14}, Lcom/android/billingclient/api/i$c;->b()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    const-string v7, "getBillingPeriod(...)"

    .line 212
    .line 213
    invoke-static {v5, v7}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v14}, Lcom/android/billingclient/api/i$c;->c()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v7

    .line 220
    move-object/from16 v25, v0

    .line 221
    .line 222
    const-string v0, "getFormattedPrice(...)"

    .line 223
    .line 224
    invoke-static {v7, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v14}, Lcom/android/billingclient/api/i$c;->d()J

    .line 228
    .line 229
    .line 230
    move-result-wide v20

    .line 231
    invoke-static/range {v20 .. v21}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v22

    .line 235
    invoke-virtual {v14}, Lcom/android/billingclient/api/i$c;->e()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    const-string v1, "getPriceCurrencyCode(...)"

    .line 240
    .line 241
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v14}, Lcom/android/billingclient/api/i$c;->f()I

    .line 245
    .line 246
    .line 247
    move-result v24

    .line 248
    move-object/from16 v23, v0

    .line 249
    .line 250
    move-object/from16 v20, v5

    .line 251
    .line 252
    move-object/from16 v21, v7

    .line 253
    .line 254
    invoke-direct/range {v18 .. v24}, LM8/T0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 255
    .line 256
    .line 257
    move-object/from16 v0, v18

    .line 258
    .line 259
    invoke-interface {v12, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-object/from16 v1, p1

    .line 263
    .line 264
    move-object/from16 v0, v25

    .line 265
    .line 266
    const/16 v7, 0xa

    .line 267
    .line 268
    goto :goto_7

    .line 269
    :cond_7
    move-object/from16 v25, v0

    .line 270
    .line 271
    new-instance v0, LM8/U0;

    .line 272
    .line 273
    invoke-direct {v0, v12}, LM8/U0;-><init>(Ljava/util/List;)V

    .line 274
    .line 275
    .line 276
    new-instance v14, LM8/f1;

    .line 277
    .line 278
    move-object/from16 v20, v0

    .line 279
    .line 280
    move-object/from16 v19, v11

    .line 281
    .line 282
    move-object/from16 v18, v25

    .line 283
    .line 284
    invoke-direct/range {v14 .. v20}, LM8/f1;-><init>(Ljava/lang/String;LM8/N;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;LM8/U0;)V

    .line 285
    .line 286
    .line 287
    invoke-interface {v6, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-object/from16 v1, p1

    .line 291
    .line 292
    const/16 v7, 0xa

    .line 293
    .line 294
    goto/16 :goto_4

    .line 295
    .line 296
    :cond_8
    new-instance v1, Ljava/util/ArrayList;

    .line 297
    .line 298
    const/16 v5, 0xa

    .line 299
    .line 300
    invoke-static {v2, v5}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 305
    .line 306
    .line 307
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 312
    .line 313
    .line 314
    move-result v2

    .line 315
    if-eqz v2, :cond_9

    .line 316
    .line 317
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    check-cast v2, Lcom/android/billingclient/api/i$e;

    .line 322
    .line 323
    sget-object v5, LP8/a;->a:LP8/a;

    .line 324
    .line 325
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    invoke-direct {v5, v2}, LP8/a;->i(Lcom/android/billingclient/api/i$e;)LM8/I1;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    goto :goto_8

    .line 336
    :cond_9
    :try_start_1
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 337
    .line 338
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i;->d()Ljava/util/List;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 346
    goto :goto_9

    .line 347
    :catchall_1
    move-exception v0

    .line 348
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 349
    .line 350
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    :goto_9
    invoke-static {v0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v2

    .line 362
    if-eqz v2, :cond_a

    .line 363
    .line 364
    const/4 v0, 0x0

    .line 365
    :cond_a
    check-cast v0, Ljava/util/List;

    .line 366
    .line 367
    if-nez v0, :cond_b

    .line 368
    .line 369
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    :cond_b
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    if-nez v2, :cond_d

    .line 378
    .line 379
    new-instance v2, Ljava/util/ArrayList;

    .line 380
    .line 381
    const/16 v5, 0xa

    .line 382
    .line 383
    invoke-static {v0, v5}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 384
    .line 385
    .line 386
    move-result v7

    .line 387
    invoke-direct {v2, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 388
    .line 389
    .line 390
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 391
    .line 392
    .line 393
    move-result-object v5

    .line 394
    :goto_a
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 395
    .line 396
    .line 397
    move-result v7

    .line 398
    if-eqz v7, :cond_c

    .line 399
    .line 400
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v7

    .line 404
    check-cast v7, Lcom/android/billingclient/api/i$b;

    .line 405
    .line 406
    sget-object v9, LP8/a;->a:LP8/a;

    .line 407
    .line 408
    invoke-static {v7}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 409
    .line 410
    .line 411
    invoke-direct {v9, v7}, LP8/a;->g(Lcom/android/billingclient/api/i$b;)LM8/X0;

    .line 412
    .line 413
    .line 414
    move-result-object v7

    .line 415
    invoke-interface {v2, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    goto :goto_a

    .line 419
    :cond_c
    :goto_b
    move-object/from16 v16, v2

    .line 420
    .line 421
    goto :goto_c

    .line 422
    :cond_d
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i;->c()Lcom/android/billingclient/api/i$b;

    .line 423
    .line 424
    .line 425
    move-result-object v2

    .line 426
    if-eqz v2, :cond_e

    .line 427
    .line 428
    sget-object v5, LP8/a;->a:LP8/a;

    .line 429
    .line 430
    invoke-direct {v5, v2}, LP8/a;->g(Lcom/android/billingclient/api/i$b;)LM8/X0;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    invoke-static {v2}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 435
    .line 436
    .line 437
    move-result-object v2

    .line 438
    goto :goto_b

    .line 439
    :cond_e
    const/16 v16, 0x0

    .line 440
    .line 441
    :goto_c
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 442
    .line 443
    .line 444
    move-result v2

    .line 445
    if-nez v2, :cond_10

    .line 446
    .line 447
    new-instance v2, Ljava/util/ArrayList;

    .line 448
    .line 449
    const/16 v5, 0xa

    .line 450
    .line 451
    invoke-static {v0, v5}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 452
    .line 453
    .line 454
    move-result v5

    .line 455
    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 456
    .line 457
    .line 458
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 459
    .line 460
    .line 461
    move-result-object v0

    .line 462
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 463
    .line 464
    .line 465
    move-result v5

    .line 466
    if-eqz v5, :cond_f

    .line 467
    .line 468
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v5

    .line 472
    check-cast v5, Lcom/android/billingclient/api/i$b;

    .line 473
    .line 474
    sget-object v7, LP8/a;->a:LP8/a;

    .line 475
    .line 476
    invoke-static {v5}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 477
    .line 478
    .line 479
    invoke-direct {v7, v5}, LP8/a;->e(Lcom/android/billingclient/api/i$b;)LM8/v;

    .line 480
    .line 481
    .line 482
    move-result-object v5

    .line 483
    invoke-interface {v2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 484
    .line 485
    .line 486
    goto :goto_d

    .line 487
    :cond_f
    :goto_e
    move-object v11, v2

    .line 488
    goto :goto_f

    .line 489
    :cond_10
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i;->c()Lcom/android/billingclient/api/i$b;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    if-eqz v0, :cond_11

    .line 494
    .line 495
    sget-object v2, LP8/a;->a:LP8/a;

    .line 496
    .line 497
    invoke-direct {v2, v0}, LP8/a;->e(Lcom/android/billingclient/api/i$b;)LM8/v;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    invoke-static {v0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 502
    .line 503
    .line 504
    move-result-object v2

    .line 505
    goto :goto_e

    .line 506
    :cond_11
    const/4 v11, 0x0

    .line 507
    :goto_f
    new-instance v7, LM8/e1;

    .line 508
    .line 509
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i;->a()Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v9

    .line 513
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i;->a()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v10

    .line 517
    const-string v0, "getDescription(...)"

    .line 518
    .line 519
    invoke-static {v10, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i;->b()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v12

    .line 526
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v14

    .line 530
    const-string v0, "getProductId(...)"

    .line 531
    .line 532
    invoke-static {v14, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i;->b()Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v15

    .line 539
    const-string v0, "getName(...)"

    .line 540
    .line 541
    invoke-static {v15, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    sget-object v17, LM8/F;->t:LM8/F;

    .line 545
    .line 546
    if-eqz v4, :cond_12

    .line 547
    .line 548
    invoke-virtual {v4}, Lcom/android/billingclient/api/i$c;->d()J

    .line 549
    .line 550
    .line 551
    move-result-wide v4

    .line 552
    long-to-double v4, v4

    .line 553
    const-wide v18, 0x412e848000000000L    # 1000000.0

    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    div-double v4, v4, v18

    .line 559
    .line 560
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 561
    .line 562
    .line 563
    move-result-object v5

    .line 564
    move-object/from16 v18, v5

    .line 565
    .line 566
    goto :goto_10

    .line 567
    :cond_12
    const/16 v18, 0x0

    .line 568
    .line 569
    :goto_10
    sget-object v19, LM8/c1;->s:LM8/c1;

    .line 570
    .line 571
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/i;->h()Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    const-string v2, "getTitle(...)"

    .line 576
    .line 577
    invoke-static {v0, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    sget-object v23, LM8/g1;->t:LM8/g1;

    .line 581
    .line 582
    move-object/from16 v22, v0

    .line 583
    .line 584
    move-object/from16 v21, v1

    .line 585
    .line 586
    move-object/from16 v20, v6

    .line 587
    .line 588
    invoke-direct/range {v7 .. v23}, LM8/e1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LM8/F;Ljava/lang/Double;LM8/c1;Ljava/util/List;Ljava/util/List;Ljava/lang/String;LM8/g1;)V

    .line 589
    .line 590
    .line 591
    return-object v7
.end method

.method public final k(Ljava/lang/String;LM8/c1;)LM8/W0;
    .locals 20

    .line 1
    const-string v0, "productId"

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    invoke-static {v8, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "status"

    .line 9
    .line 10
    move-object/from16 v13, p2

    .line 11
    .line 12
    invoke-static {v13, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, LM8/W0;

    .line 16
    .line 17
    sget-object v11, LM8/F;->t:LM8/F;

    .line 18
    .line 19
    sget-object v17, LM8/g1;->s:LM8/g1;

    .line 20
    .line 21
    const/16 v18, 0x310a

    .line 22
    .line 23
    const/16 v19, 0x0

    .line 24
    .line 25
    const-string v2, ""

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    const-string v4, ""

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const-string v7, ""

    .line 33
    .line 34
    const-string v9, ""

    .line 35
    .line 36
    const/4 v10, 0x0

    .line 37
    const/4 v12, 0x0

    .line 38
    const/4 v14, 0x0

    .line 39
    const/4 v15, 0x0

    .line 40
    const-string v16, ""

    .line 41
    .line 42
    invoke-direct/range {v1 .. v19}, LM8/W0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LM8/F;Ljava/lang/Double;LM8/c1;Ljava/util/List;Ljava/util/List;Ljava/lang/String;LM8/g1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 43
    .line 44
    .line 45
    return-object v1
.end method

.method public final l(Ljava/lang/String;LM8/c1;)LM8/e1;
    .locals 20

    .line 1
    const-string v0, "productId"

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    invoke-static {v8, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "status"

    .line 9
    .line 10
    move-object/from16 v13, p2

    .line 11
    .line 12
    invoke-static {v13, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, LM8/e1;

    .line 16
    .line 17
    sget-object v11, LM8/F;->t:LM8/F;

    .line 18
    .line 19
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v14

    .line 23
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v15

    .line 27
    sget-object v17, LM8/g1;->t:LM8/g1;

    .line 28
    .line 29
    const/16 v18, 0x10a

    .line 30
    .line 31
    const/16 v19, 0x0

    .line 32
    .line 33
    const-string v2, ""

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    const-string v4, ""

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    const/4 v6, 0x0

    .line 40
    const-string v7, ""

    .line 41
    .line 42
    const-string v9, ""

    .line 43
    .line 44
    const/4 v10, 0x0

    .line 45
    const/4 v12, 0x0

    .line 46
    const-string v16, ""

    .line 47
    .line 48
    invoke-direct/range {v1 .. v19}, LM8/e1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LM8/F;Ljava/lang/Double;LM8/c1;Ljava/util/List;Ljava/util/List;Ljava/lang/String;LM8/g1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 49
    .line 50
    .line 51
    return-object v1
.end method
