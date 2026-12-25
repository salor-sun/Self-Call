.class final Lq9/a$a;
.super LSa/k;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq9/a;->g()Luc/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field s:Ljava/lang/Object;

.field t:Ljava/lang/Object;

.field u:I

.field v:I

.field w:I

.field private synthetic x:Ljava/lang/Object;

.field final synthetic y:Lq9/a;


# direct methods
.method constructor <init>(Lq9/a;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq9/a$a;->y:Lq9/a;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LSa/k;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, Lq9/a$a;

    .line 2
    .line 3
    iget-object v1, p0, Lq9/a$a;->y:Lq9/a;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lq9/a$a;-><init>(Lq9/a;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lq9/a$a;->x:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget v2, v0, Lq9/a$a;->w:I

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x1

    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    if-eq v2, v4, :cond_1

    .line 14
    .line 15
    if-ne v2, v3, :cond_0

    .line 16
    .line 17
    iget v2, v0, Lq9/a$a;->v:I

    .line 18
    .line 19
    iget v5, v0, Lq9/a$a;->u:I

    .line 20
    .line 21
    iget-object v6, v0, Lq9/a$a;->t:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v6, Lq9/a;

    .line 24
    .line 25
    iget-object v7, v0, Lq9/a$a;->s:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v7, [Ljava/lang/String;

    .line 28
    .line 29
    iget-object v8, v0, Lq9/a$a;->x:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v8, Luc/k;

    .line 32
    .line 33
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto/16 :goto_3

    .line 37
    .line 38
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 41
    .line 42
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v1

    .line 46
    :cond_1
    iget-object v2, v0, Lq9/a$a;->x:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Luc/k;

    .line 49
    .line 50
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object v2, v0, Lq9/a$a;->x:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v2, Luc/k;

    .line 60
    .line 61
    iget-object v5, v0, Lq9/a$a;->y:Lq9/a;

    .line 62
    .line 63
    iput-object v2, v0, Lq9/a$a;->x:Ljava/lang/Object;

    .line 64
    .line 65
    iput v4, v0, Lq9/a$a;->w:I

    .line 66
    .line 67
    invoke-virtual {v2, v5, v0}, Luc/k;->d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    if-ne v5, v1, :cond_3

    .line 72
    .line 73
    goto/16 :goto_2

    .line 74
    .line 75
    :cond_3
    :goto_0
    iget-object v5, v0, Lq9/a$a;->y:Lq9/a;

    .line 76
    .line 77
    invoke-virtual {v5}, Lq9/a;->isDirectory()Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-eqz v5, :cond_5

    .line 82
    .line 83
    iget-object v5, v0, Lq9/a$a;->y:Lq9/a;

    .line 84
    .line 85
    invoke-static {v5}, Lq9/a;->b(Lq9/a;)Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-virtual {v5}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    iget-object v6, v0, Lq9/a$a;->y:Lq9/a;

    .line 94
    .line 95
    invoke-virtual {v6}, Lq9/a;->c()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-virtual {v5, v6}, Landroid/content/res/AssetManager;->list(Ljava/lang/String;)[Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    if-eqz v5, :cond_5

    .line 104
    .line 105
    iget-object v6, v0, Lq9/a$a;->y:Lq9/a;

    .line 106
    .line 107
    array-length v7, v5

    .line 108
    const/4 v8, 0x0

    .line 109
    move/from16 v18, v8

    .line 110
    .line 111
    move-object v8, v2

    .line 112
    move v2, v7

    .line 113
    move-object v7, v5

    .line 114
    move/from16 v5, v18

    .line 115
    .line 116
    :goto_1
    if-ge v5, v2, :cond_5

    .line 117
    .line 118
    aget-object v9, v7, v5

    .line 119
    .line 120
    invoke-virtual {v6}, Lq9/a;->f()Landroid/net/Uri;

    .line 121
    .line 122
    .line 123
    move-result-object v10

    .line 124
    new-instance v11, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v10, "/"

    .line 133
    .line 134
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v12

    .line 144
    const/16 v16, 0x4

    .line 145
    .line 146
    const/16 v17, 0x0

    .line 147
    .line 148
    const-string v13, "//"

    .line 149
    .line 150
    const-string v14, "/"

    .line 151
    .line 152
    const/4 v15, 0x0

    .line 153
    invoke-static/range {v12 .. v17}, Lvc/q;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v9

    .line 157
    invoke-static {v9}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 158
    .line 159
    .line 160
    move-result-object v9

    .line 161
    new-instance v10, Lq9/a;

    .line 162
    .line 163
    invoke-static {v6}, Lq9/a;->b(Lq9/a;)Landroid/content/Context;

    .line 164
    .line 165
    .line 166
    move-result-object v11

    .line 167
    invoke-direct {v10, v11, v9}, Lq9/a;-><init>(Landroid/content/Context;Landroid/net/Uri;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v10}, Lq9/a;->g()Luc/i;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    iput-object v8, v0, Lq9/a$a;->x:Ljava/lang/Object;

    .line 175
    .line 176
    iput-object v7, v0, Lq9/a$a;->s:Ljava/lang/Object;

    .line 177
    .line 178
    iput-object v6, v0, Lq9/a$a;->t:Ljava/lang/Object;

    .line 179
    .line 180
    iput v5, v0, Lq9/a$a;->u:I

    .line 181
    .line 182
    iput v2, v0, Lq9/a$a;->v:I

    .line 183
    .line 184
    iput v3, v0, Lq9/a$a;->w:I

    .line 185
    .line 186
    invoke-virtual {v8, v9, v0}, Luc/k;->m(Luc/i;LQa/e;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v9

    .line 190
    if-ne v9, v1, :cond_4

    .line 191
    .line 192
    :goto_2
    return-object v1

    .line 193
    :cond_4
    :goto_3
    add-int/2addr v5, v4

    .line 194
    goto :goto_1

    .line 195
    :cond_5
    sget-object v1, LMa/D;->a:LMa/D;

    .line 196
    .line 197
    return-object v1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Luc/k;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lq9/a$a;->x(Luc/k;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final x(Luc/k;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lq9/a$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lq9/a$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lq9/a$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
