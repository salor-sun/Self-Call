.class public final Lua/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lua/a;


# instance fields
.field private final a:Lxa/a;

.field private final b:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>(Lxa/a;Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "assetFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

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
    iput-object p1, p0, Lua/c;->a:Lxa/a;

    .line 15
    .line 16
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lua/c;->b:Ljava/lang/ref/WeakReference;

    .line 22
    .line 23
    return-void
.end method

.method public static final synthetic c(Lua/c;Ljava/util/List;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lua/c;->e(Ljava/util/List;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d()Landroid/content/ContentResolver;
    .locals 4

    .line 1
    iget-object v0, p0, Lua/c;->b:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-static {v0}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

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
    new-instance v0, Lra/a;

    .line 15
    .line 16
    const-string v1, "Failed to create album: ContentResolver is unavailable."

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v0, v1, v3, v2, v3}, Lra/a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method private final e(Ljava/util/List;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p4, Lua/c$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lua/c$c;

    .line 7
    .line 8
    iget v1, v0, Lua/c$c;->z:I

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
    iput v1, v0, Lua/c$c;->z:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lua/c$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lua/c$c;-><init>(Lua/c;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lua/c$c;->x:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lua/c$c;->z:I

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
    iget-object p1, v0, Lua/c$c;->w:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Ljava/util/Collection;

    .line 44
    .line 45
    iget-object p2, v0, Lua/c$c;->v:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p2, Ljava/util/Iterator;

    .line 48
    .line 49
    iget-object p3, v0, Lua/c$c;->u:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p3, Ljava/util/Collection;

    .line 52
    .line 53
    iget-object v2, v0, Lua/c$c;->t:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v2, Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_5

    .line 61
    .line 62
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p1

    .line 70
    :cond_2
    iget-object p1, v0, Lua/c$c;->w:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p1, Ljava/util/Collection;

    .line 73
    .line 74
    iget-object p2, v0, Lua/c$c;->v:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p2, Ljava/util/Iterator;

    .line 77
    .line 78
    iget-object p3, v0, Lua/c$c;->u:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p3, Ljava/util/Collection;

    .line 81
    .line 82
    iget-object v2, v0, Lua/c$c;->t:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v2, Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    const/16 p4, 0xa

    .line 94
    .line 95
    if-eqz p3, :cond_6

    .line 96
    .line 97
    new-instance p3, Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-static {p1, p4}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 100
    .line 101
    .line 102
    move-result p4

    .line 103
    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    move-object v5, p2

    .line 111
    move-object p2, p1

    .line 112
    move-object p1, p3

    .line 113
    move-object p3, v5

    .line 114
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result p4

    .line 118
    if-eqz p4, :cond_5

    .line 119
    .line 120
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p4

    .line 124
    check-cast p4, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 125
    .line 126
    iput-object p3, v0, Lua/c$c;->t:Ljava/lang/Object;

    .line 127
    .line 128
    iput-object p1, v0, Lua/c$c;->u:Ljava/lang/Object;

    .line 129
    .line 130
    iput-object p2, v0, Lua/c$c;->v:Ljava/lang/Object;

    .line 131
    .line 132
    iput-object p1, v0, Lua/c$c;->w:Ljava/lang/Object;

    .line 133
    .line 134
    iput v4, v0, Lua/c$c;->z:I

    .line 135
    .line 136
    invoke-virtual {p4, p3, v0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->Q0(Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p4

    .line 140
    if-ne p4, v1, :cond_4

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_4
    move-object v2, p3

    .line 144
    move-object p3, p1

    .line 145
    :goto_2
    sget-object p4, LMa/D;->a:LMa/D;

    .line 146
    .line 147
    invoke-interface {p1, p4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-object p1, p3

    .line 151
    move-object p3, v2

    .line 152
    goto :goto_1

    .line 153
    :cond_5
    check-cast p1, Ljava/util/List;

    .line 154
    .line 155
    goto :goto_6

    .line 156
    :cond_6
    new-instance p3, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-static {p1, p4}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 159
    .line 160
    .line 161
    move-result p4

    .line 162
    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 163
    .line 164
    .line 165
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    move-object v5, p2

    .line 170
    move-object p2, p1

    .line 171
    move-object p1, p3

    .line 172
    move-object p3, v5

    .line 173
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 174
    .line 175
    .line 176
    move-result p4

    .line 177
    if-eqz p4, :cond_8

    .line 178
    .line 179
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p4

    .line 183
    check-cast p4, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 184
    .line 185
    iput-object p3, v0, Lua/c$c;->t:Ljava/lang/Object;

    .line 186
    .line 187
    iput-object p1, v0, Lua/c$c;->u:Ljava/lang/Object;

    .line 188
    .line 189
    iput-object p2, v0, Lua/c$c;->v:Ljava/lang/Object;

    .line 190
    .line 191
    iput-object p1, v0, Lua/c$c;->w:Ljava/lang/Object;

    .line 192
    .line 193
    iput v3, v0, Lua/c$c;->z:I

    .line 194
    .line 195
    invoke-virtual {p4, p3, v0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->W(Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p4

    .line 199
    if-ne p4, v1, :cond_7

    .line 200
    .line 201
    :goto_4
    return-object v1

    .line 202
    :cond_7
    move-object v2, p3

    .line 203
    move-object p3, p1

    .line 204
    :goto_5
    check-cast p4, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 205
    .line 206
    invoke-interface {p1, p4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-object p1, p3

    .line 210
    move-object p3, v2

    .line 211
    goto :goto_3

    .line 212
    :cond_8
    check-cast p1, Ljava/util/List;

    .line 213
    .line 214
    :goto_6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 215
    .line 216
    return-object p1
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/util/List;ZLQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p4, Lua/c$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lua/c$a;

    .line 7
    .line 8
    iget v1, v0, Lua/c$a;->y:I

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
    iput v1, v0, Lua/c$a;->y:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lua/c$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lua/c$a;-><init>(Lua/c;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lua/c$a;->w:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lua/c$a;->y:I

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    const/4 v4, 0x1

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x2

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    if-eq v2, v4, :cond_3

    .line 40
    .line 41
    if-eq v2, v6, :cond_2

    .line 42
    .line 43
    if-ne v2, v3, :cond_1

    .line 44
    .line 45
    iget-object p1, v0, Lua/c$a;->t:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Ljava/lang/String;

    .line 48
    .line 49
    :try_start_0
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    goto :goto_4

    .line 53
    :catch_0
    move-exception p1

    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :catch_1
    move-exception p1

    .line 57
    goto/16 :goto_6

    .line 58
    .line 59
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p1

    .line 67
    :cond_2
    iget-object p1, v0, Lua/c$a;->t:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p1, Ljava/lang/String;

    .line 70
    .line 71
    :try_start_1
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    iget-boolean p3, v0, Lua/c$a;->v:Z

    .line 76
    .line 77
    iget-object p1, v0, Lua/c$a;->u:Ljava/lang/Object;

    .line 78
    .line 79
    move-object p2, p1

    .line 80
    check-cast p2, Ljava/util/List;

    .line 81
    .line 82
    iget-object p1, v0, Lua/c$a;->t:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p1, Ljava/lang/String;

    .line 85
    .line 86
    :try_start_2
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    check-cast p4, LAa/a;

    .line 90
    .line 91
    invoke-virtual {p4}, LAa/a;->m()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p4
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 95
    goto :goto_1

    .line 96
    :cond_4
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    const/4 p4, 0x0

    .line 100
    :try_start_3
    invoke-interface {p2, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p4

    .line 104
    check-cast p4, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 105
    .line 106
    iput-object p1, v0, Lua/c$a;->t:Ljava/lang/Object;

    .line 107
    .line 108
    iput-object p2, v0, Lua/c$a;->u:Ljava/lang/Object;

    .line 109
    .line 110
    iput-boolean p3, v0, Lua/c$a;->v:Z

    .line 111
    .line 112
    iput v4, v0, Lua/c$a;->y:I

    .line 113
    .line 114
    invoke-virtual {p4, v0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->B0(LQa/e;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p4

    .line 118
    if-ne p4, v1, :cond_5

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_5
    :goto_1
    check-cast p4, Ljava/lang/String;

    .line 122
    .line 123
    sget-object v2, LAa/b;->b:LAa/b$a;

    .line 124
    .line 125
    invoke-virtual {v2, p4, p1}, LAa/b$a;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    iput-object p1, v0, Lua/c$a;->t:Ljava/lang/Object;

    .line 130
    .line 131
    iput-object v5, v0, Lua/c$a;->u:Ljava/lang/Object;

    .line 132
    .line 133
    iput v6, v0, Lua/c$a;->y:I

    .line 134
    .line 135
    invoke-direct {p0, p2, p1, p3, v0}, Lua/c;->e(Ljava/util/List;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    if-ne p2, v1, :cond_6

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_6
    :goto_2
    invoke-direct {p0}, Lua/c;->d()Landroid/content/ContentResolver;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    iput-object p1, v0, Lua/c$a;->t:Ljava/lang/Object;

    .line 147
    .line 148
    iput v3, v0, Lua/c$a;->y:I

    .line 149
    .line 150
    invoke-static {p2, p1, v0}, Lta/a;->d(Landroid/content/ContentResolver;Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p4

    .line 154
    if-ne p4, v1, :cond_7

    .line 155
    .line 156
    :goto_3
    return-object v1

    .line 157
    :cond_7
    :goto_4
    check-cast p4, Ljava/lang/String;

    .line 158
    .line 159
    if-eqz p4, :cond_8

    .line 160
    .line 161
    new-instance p1, Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 162
    .line 163
    iget-object p2, p0, Lua/c;->b:Ljava/lang/ref/WeakReference;

    .line 164
    .line 165
    invoke-static {p2}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    invoke-direct {p1, p4, p2}, Lexpo/modules/medialibrary/next/objects/album/Album;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 170
    .line 171
    .line 172
    return-object p1

    .line 173
    :cond_8
    new-instance p2, Lra/b;

    .line 174
    .line 175
    invoke-static {p1}, LAa/b;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    new-instance p3, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    .line 183
    .line 184
    const-string p4, "Could not find album with relativePath: "

    .line 185
    .line 186
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-direct {p2, p1, v5, v6, v5}, Lra/b;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 197
    .line 198
    .line 199
    throw p2
    :try_end_3
    .catch Ljava/lang/SecurityException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 200
    :goto_5
    new-instance p2, Lra/a;

    .line 201
    .line 202
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p3

    .line 206
    new-instance p4, Ljava/lang/StringBuilder;

    .line 207
    .line 208
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 209
    .line 210
    .line 211
    const-string v0, "I/O error while creating album: "

    .line 212
    .line 213
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p3

    .line 223
    invoke-direct {p2, p3, p1}, Lra/a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 224
    .line 225
    .line 226
    throw p2

    .line 227
    :goto_6
    new-instance p2, Lra/a;

    .line 228
    .line 229
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p3

    .line 233
    new-instance p4, Ljava/lang/StringBuilder;

    .line 234
    .line 235
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 236
    .line 237
    .line 238
    const-string v0, "Security Exception: "

    .line 239
    .line 240
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p3

    .line 250
    invoke-direct {p2, p3, p1}, Lra/a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 251
    .line 252
    .line 253
    throw p2
.end method

.method public b(Ljava/lang/String;Ljava/util/List;LQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p3, Lua/c$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lua/c$b;

    .line 7
    .line 8
    iget v1, v0, Lua/c$b;->x:I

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
    iput v1, v0, Lua/c$b;->x:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lua/c$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lua/c$b;-><init>(Lua/c;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lua/c$b;->v:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lua/c$b;->x:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x0

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v3, :cond_2

    .line 39
    .line 40
    if-ne v2, v4, :cond_1

    .line 41
    .line 42
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_3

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
    iget-object p1, v0, Lua/c$b;->u:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p1, Ljava/util/Iterator;

    .line 57
    .line 58
    iget-object p2, v0, Lua/c$b;->t:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    sget-object p3, LAa/a;->b:LAa/a$a;

    .line 70
    .line 71
    const/4 v2, 0x0

    .line 72
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Landroid/net/Uri;

    .line 77
    .line 78
    invoke-virtual {p3, v2}, LAa/a$a;->a(Landroid/net/Uri;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    sget-object v2, LAa/b;->b:LAa/b$a;

    .line 83
    .line 84
    invoke-virtual {v2, p3, p1}, LAa/b$a;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    move-object v6, p2

    .line 93
    move-object p2, p1

    .line 94
    move-object p1, v6

    .line 95
    :cond_4
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result p3

    .line 99
    if-eqz p3, :cond_5

    .line 100
    .line 101
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p3

    .line 105
    check-cast p3, Landroid/net/Uri;

    .line 106
    .line 107
    iget-object v2, p0, Lua/c;->a:Lxa/a;

    .line 108
    .line 109
    iput-object p2, v0, Lua/c$b;->t:Ljava/lang/Object;

    .line 110
    .line 111
    iput-object p1, v0, Lua/c$b;->u:Ljava/lang/Object;

    .line 112
    .line 113
    iput v3, v0, Lua/c$b;->x:I

    .line 114
    .line 115
    invoke-interface {v2, p3, p2, v0}, Lxa/a;->a(Landroid/net/Uri;Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p3

    .line 119
    if-ne p3, v1, :cond_4

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_5
    invoke-direct {p0}, Lua/c;->d()Landroid/content/ContentResolver;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iput-object v5, v0, Lua/c$b;->t:Ljava/lang/Object;

    .line 127
    .line 128
    iput-object v5, v0, Lua/c$b;->u:Ljava/lang/Object;

    .line 129
    .line 130
    iput v4, v0, Lua/c$b;->x:I

    .line 131
    .line 132
    invoke-static {p1, p2, v0}, Lta/a;->d(Landroid/content/ContentResolver;Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    if-ne p3, v1, :cond_6

    .line 137
    .line 138
    :goto_2
    return-object v1

    .line 139
    :cond_6
    :goto_3
    check-cast p3, Ljava/lang/String;

    .line 140
    .line 141
    if-eqz p3, :cond_7

    .line 142
    .line 143
    new-instance p1, Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 144
    .line 145
    iget-object p2, p0, Lua/c;->b:Ljava/lang/ref/WeakReference;

    .line 146
    .line 147
    invoke-static {p2}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-direct {p1, p3, p2}, Lexpo/modules/medialibrary/next/objects/album/Album;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 152
    .line 153
    .line 154
    return-object p1

    .line 155
    :cond_7
    new-instance p1, Lra/a;

    .line 156
    .line 157
    const-string p2, "Failed to create album: newly created album was not found in the MediaStore."

    .line 158
    .line 159
    invoke-direct {p1, p2, v5, v4, v5}, Lra/a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 160
    .line 161
    .line 162
    throw p1
.end method
