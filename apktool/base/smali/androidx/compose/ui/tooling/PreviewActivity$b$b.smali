.class final Landroidx/compose/ui/tooling/PreviewActivity$b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/tooling/PreviewActivity$b;->a(LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:Ljava/lang/String;

.field final synthetic r:Ljava/lang/String;

.field final synthetic s:[Ljava/lang/Object;

.field final synthetic t:LG/x0;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;LG/x0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$b;->q:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$b;->r:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$b;->s:[Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$b;->t:LG/x0;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Ly/D;LG/m;I)V
    .locals 9

    .line 1
    and-int/lit8 v0, p3, 0x6

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-interface {p2, p1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x2

    .line 14
    :goto_0
    or-int/2addr p3, v0

    .line 15
    :cond_1
    and-int/lit8 v0, p3, 0x13

    .line 16
    .line 17
    const/16 v1, 0x12

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    if-eq v0, v1, :cond_2

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    move v0, v2

    .line 25
    :goto_1
    and-int/lit8 v1, p3, 0x1

    .line 26
    .line 27
    invoke-interface {p2, v0, v1}, LG/m;->p(ZI)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_9

    .line 32
    .line 33
    invoke-static {}, LG/w;->L()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    const/4 v0, -0x1

    .line 40
    const-string v1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:107)"

    .line 41
    .line 42
    const v3, 0x36a7e9b

    .line 43
    .line 44
    .line 45
    invoke-static {v3, p3, v0, v1}, LG/w;->U(IIILjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    sget-object p3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 49
    .line 50
    invoke-static {p3, p1}, Landroidx/compose/foundation/layout/h;->f(Landroidx/compose/ui/e;Ly/D;)Landroidx/compose/ui/e;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object p3, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$b;->q:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v0, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$b;->r:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v1, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$b;->s:[Ljava/lang/Object;

    .line 59
    .line 60
    iget-object v3, p0, Landroidx/compose/ui/tooling/PreviewActivity$b$b;->t:LG/x0;

    .line 61
    .line 62
    sget-object v4, LT/d;->a:LT/d$a;

    .line 63
    .line 64
    invoke-virtual {v4}, LT/d$a;->n()LT/d;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-static {v4, v2}, Ly/f;->i(LT/d;Z)Lm0/s;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-static {p2, v2}, LG/h;->b(LG/m;I)J

    .line 73
    .line 74
    .line 75
    move-result-wide v5

    .line 76
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    invoke-interface {p2}, LG/m;->s()LG/I;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-static {p2, p1}, Landroidx/compose/ui/c;->e(LG/m;Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    sget-object v6, Lo0/g;->k:Lo0/g$a;

    .line 89
    .line 90
    invoke-virtual {v6}, Lo0/g$a;->a()Lab/a;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    invoke-interface {p2}, LG/m;->l()LG/d;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    if-nez v8, :cond_4

    .line 99
    .line 100
    invoke-static {}, LG/h;->d()V

    .line 101
    .line 102
    .line 103
    :cond_4
    invoke-interface {p2}, LG/m;->J()V

    .line 104
    .line 105
    .line 106
    invoke-interface {p2}, LG/m;->g()Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    if-eqz v8, :cond_5

    .line 111
    .line 112
    invoke-interface {p2, v7}, LG/m;->b(Lab/a;)V

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_5
    invoke-interface {p2}, LG/m;->t()V

    .line 117
    .line 118
    .line 119
    :goto_2
    invoke-static {p2}, LG/g2;->a(LG/m;)LG/m;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    invoke-virtual {v6}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    invoke-static {v7, v4, v8}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v6}, Lo0/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-static {v7, v5, v4}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v6}, Lo0/g$a;->b()Lkotlin/jvm/functions/Function2;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-interface {v7}, LG/m;->g()Z

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    if-nez v5, :cond_6

    .line 146
    .line 147
    invoke-interface {v7}, LG/m;->C()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    invoke-static {v5, v8}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    if-nez v5, :cond_7

    .line 160
    .line 161
    :cond_6
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    invoke-interface {v7, v5}, LG/m;->u(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-interface {v7, v2, v4}, LG/m;->n(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 173
    .line 174
    .line 175
    :cond_7
    invoke-virtual {v6}, Lo0/g$a;->f()Lkotlin/jvm/functions/Function2;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    invoke-static {v7, p1, v2}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 180
    .line 181
    .line 182
    sget-object p1, Ly/k;->a:Ly/k;

    .line 183
    .line 184
    sget-object p1, LJ0/a;->a:LJ0/a;

    .line 185
    .line 186
    invoke-interface {v3}, LG/x0;->d()I

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    aget-object v1, v1, v2

    .line 191
    .line 192
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-virtual {p1, p3, v0, p2, v1}, LJ0/a;->g(Ljava/lang/String;Ljava/lang/String;LG/m;[Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    invoke-interface {p2}, LG/m;->w()V

    .line 200
    .line 201
    .line 202
    invoke-static {}, LG/w;->L()Z

    .line 203
    .line 204
    .line 205
    move-result p1

    .line 206
    if-eqz p1, :cond_8

    .line 207
    .line 208
    invoke-static {}, LG/w;->T()V

    .line 209
    .line 210
    .line 211
    :cond_8
    return-void

    .line 212
    :cond_9
    invoke-interface {p2}, LG/m;->M()V

    .line 213
    .line 214
    .line 215
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly/D;

    .line 2
    .line 3
    check-cast p2, LG/m;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/tooling/PreviewActivity$b$b;->a(Ly/D;LG/m;I)V

    .line 12
    .line 13
    .line 14
    sget-object p1, LMa/D;->a:LMa/D;

    .line 15
    .line 16
    return-object p1
.end method
