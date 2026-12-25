.class final Lxa/b$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lxa/b;->a(Landroid/net/Uri;Ljava/lang/String;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Lxa/b;

.field final synthetic x:Landroid/net/Uri;

.field final synthetic y:Ljava/lang/String;


# direct methods
.method constructor <init>(Lxa/b;Landroid/net/Uri;Ljava/lang/String;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxa/b$a;->w:Lxa/b;

    .line 2
    .line 3
    iput-object p2, p0, Lxa/b$a;->x:Landroid/net/Uri;

    .line 4
    .line 5
    iput-object p3, p0, Lxa/b$a;->y:Ljava/lang/String;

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


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 4

    .line 1
    new-instance v0, Lxa/b$a;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/b$a;->w:Lxa/b;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/b$a;->x:Landroid/net/Uri;

    .line 6
    .line 7
    iget-object v3, p0, Lxa/b$a;->y:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Lxa/b$a;-><init>(Lxa/b;Landroid/net/Uri;Ljava/lang/String;LQa/e;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lxa/b$a;->v:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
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
    iget v1, p0, Lxa/b$a;->u:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lxa/b$a;->v:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lxc/N;

    .line 16
    .line 17
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_2

    .line 21
    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lxa/b$a;->v:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Lxc/N;

    .line 36
    .line 37
    iget-object v1, p0, Lxa/b$a;->w:Lxa/b;

    .line 38
    .line 39
    invoke-static {v1}, Lxa/b;->b(Lxa/b;)Landroid/content/ContentResolver;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget-object v4, p0, Lxa/b$a;->x:Landroid/net/Uri;

    .line 44
    .line 45
    invoke-virtual {v1, v4}, Landroid/content/ContentResolver;->getType(Landroid/net/Uri;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    invoke-static {v1}, LAa/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    sget-object v1, LAa/a;->b:LAa/a$a;

    .line 57
    .line 58
    iget-object v4, p0, Lxa/b$a;->x:Landroid/net/Uri;

    .line 59
    .line 60
    invoke-virtual {v1, v4}, LAa/a$a;->a(Landroid/net/Uri;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    :goto_0
    iget-object v4, p0, Lxa/b$a;->x:Landroid/net/Uri;

    .line 65
    .line 66
    invoke-virtual {v4}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    if-nez v4, :cond_3

    .line 71
    .line 72
    const-string v4, ""

    .line 73
    .line 74
    :cond_3
    iget-object v5, p0, Lxa/b$a;->y:Ljava/lang/String;

    .line 75
    .line 76
    if-eqz v5, :cond_4

    .line 77
    .line 78
    new-instance v1, Ljava/io/File;

    .line 79
    .line 80
    iget-object v5, p0, Lxa/b$a;->y:Ljava/lang/String;

    .line 81
    .line 82
    invoke-static {v5}, LAa/b;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-direct {v1, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    invoke-static {v1}, LAa/a;->d(Ljava/lang/String;)Ljava/io/File;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    :goto_1
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 95
    .line 96
    .line 97
    new-instance v5, Ljava/io/File;

    .line 98
    .line 99
    invoke-direct {v5, v1, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    iget-object v1, p0, Lxa/b$a;->w:Lxa/b;

    .line 103
    .line 104
    invoke-static {v1}, Lxa/b;->b(Lxa/b;)Landroid/content/ContentResolver;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    iget-object v4, p0, Lxa/b$a;->x:Landroid/net/Uri;

    .line 109
    .line 110
    invoke-static {v5}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    invoke-static {v1, v4, v6}, Lta/e;->a(Landroid/content/ContentResolver;Landroid/net/Uri;Landroid/net/Uri;)V

    .line 115
    .line 116
    .line 117
    sget-object v1, Lla/p;->a:Lla/p;

    .line 118
    .line 119
    iget-object v4, p0, Lxa/b$a;->w:Lxa/b;

    .line 120
    .line 121
    invoke-static {v4}, Lxa/b;->c(Lxa/b;)Ljava/lang/ref/WeakReference;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-static {v4}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v5}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    filled-new-array {v5}, [Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    iput-object p1, p0, Lxa/b$a;->v:Ljava/lang/Object;

    .line 138
    .line 139
    iput v2, p0, Lxa/b$a;->u:I

    .line 140
    .line 141
    invoke-virtual {v1, v4, v5, v3, p0}, Lla/p;->o(Landroid/content/Context;[Ljava/lang/String;[Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    if-ne v1, v0, :cond_5

    .line 146
    .line 147
    return-object v0

    .line 148
    :cond_5
    move-object v0, p1

    .line 149
    move-object p1, v1

    .line 150
    :goto_2
    check-cast p1, Lkotlin/Pair;

    .line 151
    .line 152
    invoke-virtual {p1}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    check-cast p1, Landroid/net/Uri;

    .line 157
    .line 158
    invoke-interface {v0}, Lxc/N;->getCoroutineContext()LQa/i;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-static {v0}, Lxc/z0;->i(LQa/i;)V

    .line 163
    .line 164
    .line 165
    if-eqz p1, :cond_6

    .line 166
    .line 167
    new-instance v0, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 168
    .line 169
    iget-object v1, p0, Lxa/b$a;->w:Lxa/b;

    .line 170
    .line 171
    invoke-static {v1}, Lxa/b;->c(Lxa/b;)Ljava/lang/ref/WeakReference;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-static {v1}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-direct {v0, p1, v1}, Lexpo/modules/medialibrary/next/objects/asset/Asset;-><init>(Landroid/net/Uri;Landroid/content/Context;)V

    .line 180
    .line 181
    .line 182
    return-object v0

    .line 183
    :cond_6
    new-instance p1, Lra/d;

    .line 184
    .line 185
    const-string v0, "Failed to create asset: could not add asset to MediaStore"

    .line 186
    .line 187
    const/4 v1, 0x2

    .line 188
    invoke-direct {p1, v0, v3, v1, v3}, Lra/d;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 189
    .line 190
    .line 191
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
    invoke-virtual {p0, p1, p2}, Lxa/b$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lxa/b$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lxa/b$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lxa/b$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
