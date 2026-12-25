.class public final LN8/v;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN8/v$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LN8/v;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(LN8/f;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/k;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, LN8/v;->j(LN8/f;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/k;)V

    return-void
.end method

.method public static synthetic b(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/j;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, LN8/v;->i(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/j;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Ljava/util/List;LN8/v;Ljava/util/List;Ljava/lang/String;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LN8/v;->k(Ljava/util/List;LN8/v;Ljava/util/List;Ljava/lang/String;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final i(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/j;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;LN8/f;)LMa/D;
    .locals 7

    .line 1
    const-string v0, "operation"

    .line 2
    .line 3
    invoke-static {p6, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LN8/t;

    .line 7
    .line 8
    move-object v3, p2

    .line 9
    move-object v4, p3

    .line 10
    move-object v5, p4

    .line 11
    move-object v6, p5

    .line 12
    move-object v2, p6

    .line 13
    invoke-direct/range {v1 .. v6}, LN8/t;-><init>(LN8/f;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1, v1}, Lcom/android/billingclient/api/a;->h(Lcom/android/billingclient/api/j;Lx3/z;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, LMa/D;->a:LMa/D;

    .line 20
    .line 21
    return-object p0
.end method

.method private static final j(LN8/f;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/k;)V
    .locals 5

    .line 1
    const-string v0, "billingResult"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "result"

    .line 7
    .line 8
    invoke-static {p6, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p5}, Lcom/android/billingclient/api/e;->c()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    move-object p4, p1

    .line 18
    sget-object p1, LM8/T$v;->D:LM8/T$v$a;

    .line 19
    .line 20
    invoke-virtual {p5}, Lcom/android/billingclient/api/e;->c()I

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-virtual {p5}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p5

    .line 32
    invoke-virtual {p6}, Lcom/android/billingclient/api/k;->a()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p6

    .line 36
    if-eqz p6, :cond_1

    .line 37
    .line 38
    invoke-interface {p6}, Ljava/util/Collection;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result p6

    .line 42
    if-eqz p6, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 p6, 0x0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    :goto_0
    const/4 p6, 0x1

    .line 48
    :goto_1
    invoke-static {p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 49
    .line 50
    .line 51
    move-result-object p6

    .line 52
    move-object v4, p5

    .line 53
    move-object p5, p2

    .line 54
    move-object p2, p3

    .line 55
    move-object p3, v4

    .line 56
    invoke-virtual/range {p1 .. p6}, LM8/T$v$a;->q(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)LM8/T$v;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const/4 p2, 0x2

    .line 61
    const/4 p3, 0x0

    .line 62
    invoke-static {p0, p1, p3, p2, p3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    move-object p5, p4

    .line 67
    move-object p4, p1

    .line 68
    move-object p1, p5

    .line 69
    move-object p5, p2

    .line 70
    invoke-virtual {p6}, Lcom/android/billingclient/api/k;->a()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    if-nez p2, :cond_3

    .line 75
    .line 76
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    :cond_3
    const/16 v0, 0xa

    .line 81
    .line 82
    invoke-static {p2, v0}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    invoke-static {v0}, LNa/O;->e(I)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    const/16 v1, 0x10

    .line 91
    .line 92
    invoke-static {v0, v1}, Lhb/g;->e(II)I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 97
    .line 98
    invoke-direct {v1, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 99
    .line 100
    .line 101
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_4

    .line 110
    .line 111
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    move-object v3, v2

    .line 116
    check-cast v3, Lcom/android/billingclient/api/i;

    .line 117
    .line 118
    invoke-virtual {v3}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_4
    new-instance v0, Ljava/util/ArrayList;

    .line 127
    .line 128
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 129
    .line 130
    .line 131
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object p3

    .line 135
    :cond_5
    :goto_3
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-eqz v2, :cond_6

    .line 140
    .line 141
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    check-cast v2, Ljava/lang/String;

    .line 146
    .line 147
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    check-cast v2, Lcom/android/billingclient/api/i;

    .line 152
    .line 153
    if-eqz v2, :cond_5

    .line 154
    .line 155
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_6
    invoke-virtual {p6}, Lcom/android/billingclient/api/k;->b()Ljava/util/List;

    .line 160
    .line 161
    .line 162
    move-result-object p3

    .line 163
    if-nez p3, :cond_7

    .line 164
    .line 165
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    :cond_7
    new-instance p6, LN8/w;

    .line 170
    .line 171
    invoke-direct {p6, v0, p3}, LN8/w;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 172
    .line 173
    .line 174
    new-instance p3, LN8/u;

    .line 175
    .line 176
    invoke-direct {p3, p4, p1, p2, p5}, LN8/u;-><init>(Ljava/util/List;LN8/v;Ljava/util/List;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0, p6, p3}, LN8/f;->f(Ljava/lang/Object;Lab/a;)V

    .line 180
    .line 181
    .line 182
    return-void
.end method

.method private static final k(Ljava/util/List;LN8/v;Ljava/util/List;Ljava/lang/String;)LMa/D;
    .locals 3

    .line 1
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    iget-object v1, p1, LN8/v;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 18
    .line 19
    new-instance v2, LN8/v$a;

    .line 20
    .line 21
    invoke-direct {v2, v0, p3}, LN8/v$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p1, p2}, LN8/v;->l(Ljava/util/Collection;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, LMa/D;->a:LMa/D;

    .line 32
    .line 33
    return-object p0
.end method


# virtual methods
.method public final d()V
    .locals 1

    .line 1
    iget-object v0, p0, LN8/v;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(Ljava/lang/String;)Lcom/android/billingclient/api/i;
    .locals 1

    .line 1
    const-string v0, "productId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "subs"

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, LN8/v;->f(Ljava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/i;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const-string v0, "inapp"

    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, LN8/v;->f(Ljava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/i;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    return-object v0
.end method

.method public final f(Ljava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/i;
    .locals 2

    .line 1
    const-string v0, "productId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "productType"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LN8/v;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 12
    .line 13
    new-instance v1, LN8/v$a;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2}, LN8/v$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/android/billingclient/api/i;

    .line 23
    .line 24
    return-object p1
.end method

.method public final g(Lcom/android/billingclient/api/a;Ljava/util/List;Ljava/lang/String;LN8/h;LQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p5, LN8/v$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, LN8/v$b;

    .line 7
    .line 8
    iget v1, v0, LN8/v$b;->z:I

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
    iput v1, v0, LN8/v$b;->z:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, LN8/v$b;

    .line 22
    .line 23
    invoke-direct {v0, p0, p5}, LN8/v$b;-><init>(LN8/v;LQa/e;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p5, v6, LN8/v$b;->x:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v1, v6, LN8/v$b;->z:I

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    if-ne v1, v2, :cond_1

    .line 39
    .line 40
    iget-object p1, v6, LN8/v$b;->w:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, LN8/h;

    .line 43
    .line 44
    iget-object p1, v6, LN8/v$b;->v:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Ljava/lang/String;

    .line 47
    .line 48
    iget-object p1, v6, LN8/v$b;->u:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, Ljava/util/List;

    .line 51
    .line 52
    iget-object p1, v6, LN8/v$b;->t:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, Lcom/android/billingclient/api/a;

    .line 55
    .line 56
    invoke-static {p5}, LMa/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p1

    .line 68
    :cond_2
    invoke-static {p5}, LMa/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p5

    .line 75
    iput-object p5, v6, LN8/v$b;->t:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {p2}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p5

    .line 81
    iput-object p5, v6, LN8/v$b;->u:Ljava/lang/Object;

    .line 82
    .line 83
    invoke-static {p3}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p5

    .line 87
    iput-object p5, v6, LN8/v$b;->v:Ljava/lang/Object;

    .line 88
    .line 89
    invoke-static {p4}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p5

    .line 93
    iput-object p5, v6, LN8/v$b;->w:Ljava/lang/Object;

    .line 94
    .line 95
    iput v2, v6, LN8/v$b;->z:I

    .line 96
    .line 97
    move-object v1, p0

    .line 98
    move-object v2, p1

    .line 99
    move-object v3, p2

    .line 100
    move-object v4, p3

    .line 101
    move-object v5, p4

    .line 102
    invoke-virtual/range {v1 .. v6}, LN8/v;->h(Lcom/android/billingclient/api/a;Ljava/util/List;Ljava/lang/String;LN8/h;LQa/e;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p5

    .line 106
    if-ne p5, v0, :cond_3

    .line 107
    .line 108
    return-object v0

    .line 109
    :cond_3
    :goto_2
    check-cast p5, LN8/w;

    .line 110
    .line 111
    invoke-virtual {p5}, LN8/w;->a()Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    return-object p1
.end method

.method public final h(Lcom/android/billingclient/api/a;Ljava/util/List;Ljava/lang/String;LN8/h;LQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance p1, LN8/w;

    .line 8
    .line 9
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-direct {p1, p2, p3}, LN8/w;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    invoke-static {p2}, LNa/u;->c0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    const/16 v1, 0xa

    .line 28
    .line 29
    invoke-static {v3, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {}, Lcom/android/billingclient/api/j$b;->b()Lcom/android/billingclient/api/j$b$a;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v4, v2}, Lcom/android/billingclient/api/j$b$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/j$b$a;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v2, p3}, Lcom/android/billingclient/api/j$b$a;->c(Ljava/lang/String;)Lcom/android/billingclient/api/j$b$a;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v2}, Lcom/android/billingclient/api/j$b$a;->a()Lcom/android/billingclient/api/j$b;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    invoke-static {}, Lcom/android/billingclient/api/j;->a()Lcom/android/billingclient/api/j$a;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/j$a;->b(Ljava/util/List;)Lcom/android/billingclient/api/j$a;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Lcom/android/billingclient/api/j$a;->a()Lcom/android/billingclient/api/j;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const-string v0, "build(...)"

    .line 85
    .line 86
    invoke-static {v2, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    new-instance v0, LN8/s;

    .line 90
    .line 91
    move-object v6, p0

    .line 92
    move-object v1, p1

    .line 93
    move-object v5, p2

    .line 94
    move-object v4, p3

    .line 95
    invoke-direct/range {v0 .. v6}, LN8/s;-><init>(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/j;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p4, v1, v0, p5}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    return-object p1
.end method

.method public final l(Ljava/util/Collection;)V
    .locals 6

    .line 1
    const-string v0, "details"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/android/billingclient/api/i;

    .line 21
    .line 22
    iget-object v1, p0, LN8/v;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 23
    .line 24
    new-instance v2, LN8/v$a;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    const-string v4, "getProductId(...)"

    .line 31
    .line 32
    invoke-static {v3, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/android/billingclient/api/i;->f()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    const-string v5, "getProductType(...)"

    .line 40
    .line 41
    invoke-static {v4, v5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {v2, v3, v4}, LN8/v$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-void
.end method
