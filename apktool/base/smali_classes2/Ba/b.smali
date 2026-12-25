.class public final LBa/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:LL9/c;

.field private b:LN9/f;

.field private c:LN9/f;


# direct methods
.method public constructor <init>(LL9/c;)V
    .locals 1

    .line 1
    const-string v0, "appContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LBa/b;->a:LL9/c;

    .line 10
    .line 11
    return-void
.end method

.method private final a()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, LBa/b;->a:LL9/c;

    .line 2
    .line 3
    invoke-virtual {v0}, LL9/c;->y()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, LT9/k;

    .line 11
    .line 12
    invoke-direct {v0}, LT9/k;-><init>()V

    .line 13
    .line 14
    .line 15
    throw v0
.end method

.method private final b(Landroid/net/Uri;)Z
    .locals 4

    .line 1
    invoke-direct {p0}, LBa/b;->a()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x2

    .line 14
    invoke-virtual {v0, p1, v1, v2, v3}, Landroid/content/Context;->checkUriPermission(Landroid/net/Uri;III)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public static synthetic e(LBa/b;Ljava/lang/Iterable;ZLQa/e;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LBa/b;->d(Ljava/lang/Iterable;ZLQa/e;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final c(LN9/c;LY9/a;LQa/e;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p3, LBa/b$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LBa/b$a;

    .line 7
    .line 8
    iget v1, v0, LBa/b$a;->y:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LBa/b$a;->y:I

    .line 18
    .line 19
    :goto_0
    move-object v4, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, LBa/b$a;

    .line 22
    .line 23
    invoke-direct {v0, p0, p3}, LBa/b$a;-><init>(LBa/b;LQa/e;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p3, v4, LBa/b$a;->w:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v1, v4, LBa/b$a;->y:I

    .line 34
    .line 35
    const/4 v7, 0x2

    .line 36
    const/4 v2, 0x1

    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    if-eq v1, v2, :cond_2

    .line 40
    .line 41
    if-ne v1, v7, :cond_1

    .line 42
    .line 43
    iget-object p1, v4, LBa/b$a;->t:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, LBa/b;

    .line 46
    .line 47
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_4

    .line 51
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :cond_2
    iget-object p1, v4, LBa/b$a;->v:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, LBa/b;

    .line 62
    .line 63
    iget-object p2, v4, LBa/b$a;->u:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p2, LY9/a;

    .line 66
    .line 67
    iget-object v1, v4, LBa/b$a;->t:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v1, LN9/c;

    .line 70
    .line 71
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move p3, v2

    .line 79
    new-instance v2, LCa/a;

    .line 80
    .line 81
    invoke-direct {v2, p2}, LCa/a;-><init>(LY9/a;)V

    .line 82
    .line 83
    .line 84
    iput-object p1, v4, LBa/b$a;->t:Ljava/lang/Object;

    .line 85
    .line 86
    iput-object p2, v4, LBa/b$a;->u:Ljava/lang/Object;

    .line 87
    .line 88
    iput-object p0, v4, LBa/b$a;->v:Ljava/lang/Object;

    .line 89
    .line 90
    iput p3, v4, LBa/b$a;->y:I

    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    const/4 v5, 0x2

    .line 94
    const/4 v6, 0x0

    .line 95
    move-object v1, p1

    .line 96
    invoke-static/range {v1 .. v6}, LN9/c$a;->b(LN9/c;LN9/d;LN9/e;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p3

    .line 100
    if-ne p3, v0, :cond_4

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_4
    move-object p1, p0

    .line 104
    :goto_2
    check-cast p3, LN9/f;

    .line 105
    .line 106
    iput-object p3, p1, LBa/b;->b:LN9/f;

    .line 107
    .line 108
    new-instance v2, LCa/c;

    .line 109
    .line 110
    invoke-direct {v2, p2}, LCa/c;-><init>(LY9/a;)V

    .line 111
    .line 112
    .line 113
    iput-object p0, v4, LBa/b$a;->t:Ljava/lang/Object;

    .line 114
    .line 115
    const/4 p1, 0x0

    .line 116
    iput-object p1, v4, LBa/b$a;->u:Ljava/lang/Object;

    .line 117
    .line 118
    iput-object p1, v4, LBa/b$a;->v:Ljava/lang/Object;

    .line 119
    .line 120
    iput v7, v4, LBa/b$a;->y:I

    .line 121
    .line 122
    const/4 v3, 0x0

    .line 123
    const/4 v5, 0x2

    .line 124
    const/4 v6, 0x0

    .line 125
    invoke-static/range {v1 .. v6}, LN9/c$a;->b(LN9/c;LN9/d;LN9/e;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p3

    .line 129
    if-ne p3, v0, :cond_5

    .line 130
    .line 131
    :goto_3
    return-object v0

    .line 132
    :cond_5
    move-object p1, p0

    .line 133
    :goto_4
    check-cast p3, LN9/f;

    .line 134
    .line 135
    iput-object p3, p1, LBa/b;->c:LN9/f;

    .line 136
    .line 137
    sget-object p1, LMa/D;->a:LMa/D;

    .line 138
    .line 139
    return-object p1
.end method

.method public final d(Ljava/lang/Iterable;ZLQa/e;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, LBa/b$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LBa/b$b;

    .line 7
    .line 8
    iget v1, v0, LBa/b$b;->v:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LBa/b$b;->v:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LBa/b$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LBa/b$b;-><init>(LBa/b;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LBa/b$b;->t:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LBa/b$b;->v:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_6

    .line 45
    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_2
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_3
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 62
    .line 63
    const/16 v2, 0x1e

    .line 64
    .line 65
    if-ge p3, v2, :cond_4

    .line 66
    .line 67
    sget-object p1, LMa/D;->a:LMa/D;

    .line 68
    .line 69
    return-object p1

    .line 70
    :cond_4
    new-instance p3, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    :cond_5
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_6

    .line 84
    .line 85
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    move-object v5, v2

    .line 90
    check-cast v5, Landroid/net/Uri;

    .line 91
    .line 92
    invoke-direct {p0, v5}, LBa/b;->b(Landroid/net/Uri;)Z

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    if-nez v5, :cond_5

    .line 97
    .line 98
    invoke-interface {p3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_6
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_7

    .line 107
    .line 108
    sget-object p1, LMa/D;->a:LMa/D;

    .line 109
    .line 110
    return-object p1

    .line 111
    :cond_7
    const/4 p1, 0x0

    .line 112
    if-eqz p2, :cond_a

    .line 113
    .line 114
    iget-object p2, p0, LBa/b;->b:LN9/f;

    .line 115
    .line 116
    if-nez p2, :cond_8

    .line 117
    .line 118
    const-string p2, "deleteLauncher"

    .line 119
    .line 120
    invoke-static {p2}, Lbb/n;->t(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_8
    move-object p1, p2

    .line 125
    :goto_2
    new-instance p2, LCa/b;

    .line 126
    .line 127
    invoke-direct {p2, p3}, LCa/b;-><init>(Ljava/util/List;)V

    .line 128
    .line 129
    .line 130
    iput v4, v0, LBa/b$b;->v:I

    .line 131
    .line 132
    invoke-virtual {p1, p2, v0}, LN9/f;->a(Ljava/io/Serializable;LQa/e;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    if-ne p3, v1, :cond_9

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_9
    :goto_3
    check-cast p3, Ljava/lang/Boolean;

    .line 140
    .line 141
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    goto :goto_7

    .line 146
    :cond_a
    iget-object p2, p0, LBa/b;->c:LN9/f;

    .line 147
    .line 148
    if-nez p2, :cond_b

    .line 149
    .line 150
    const-string p2, "writeLauncher"

    .line 151
    .line 152
    invoke-static {p2}, Lbb/n;->t(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_b
    move-object p1, p2

    .line 157
    :goto_4
    new-instance p2, LCa/d;

    .line 158
    .line 159
    invoke-direct {p2, p3}, LCa/d;-><init>(Ljava/util/List;)V

    .line 160
    .line 161
    .line 162
    iput v3, v0, LBa/b$b;->v:I

    .line 163
    .line 164
    invoke-virtual {p1, p2, v0}, LN9/f;->a(Ljava/io/Serializable;LQa/e;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p3

    .line 168
    if-ne p3, v1, :cond_c

    .line 169
    .line 170
    :goto_5
    return-object v1

    .line 171
    :cond_c
    :goto_6
    check-cast p3, Ljava/lang/Boolean;

    .line 172
    .line 173
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    :goto_7
    if-eqz p1, :cond_d

    .line 178
    .line 179
    sget-object p1, LMa/D;->a:LMa/D;

    .line 180
    .line 181
    return-object p1

    .line 182
    :cond_d
    new-instance p1, Lla/s;

    .line 183
    .line 184
    const-string p2, "User didn\'t grant write permission to requested files."

    .line 185
    .line 186
    invoke-direct {p1, p2}, Lla/s;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw p1
.end method
