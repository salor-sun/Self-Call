.class final Landroidx/compose/ui/platform/n1$a$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/n1$a;->a(Landroidx/compose/ui/platform/AndroidComposeView$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/platform/n1;

.field final synthetic s:Lkotlin/jvm/functions/Function2;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/n1;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/platform/n1$a$a;->r:Landroidx/compose/ui/platform/n1;

    iput-object p2, p0, Landroidx/compose/ui/platform/n1$a$a;->s:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 7

    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    move v0, v3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v2

    .line 11
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 12
    .line 13
    invoke-interface {p1, v0, v1}, LG/m;->p(ZI)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_d

    .line 18
    .line 19
    invoke-static {}, LG/w;->L()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    const/4 v0, -0x1

    .line 26
    const-string v1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:123)"

    .line 27
    .line 28
    const v4, 0x4f523a4f

    .line 29
    .line 30
    .line 31
    invoke-static {v4, p2, v0, v1}, LG/w;->U(IIILjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object p2, p0, Landroidx/compose/ui/platform/n1$a$a;->r:Landroidx/compose/ui/platform/n1;

    .line 35
    .line 36
    invoke-virtual {p2}, Landroidx/compose/ui/platform/n1;->H()Landroidx/compose/ui/platform/AndroidComposeView;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    sget v0, LT/j;->J:I

    .line 41
    .line 42
    invoke-virtual {p2, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-static {p2}, Lbb/J;->o(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    const/4 v1, 0x0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    check-cast p2, Ljava/util/Set;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    move-object p2, v1

    .line 57
    :goto_1
    if-nez p2, :cond_6

    .line 58
    .line 59
    iget-object p2, p0, Landroidx/compose/ui/platform/n1$a$a;->r:Landroidx/compose/ui/platform/n1;

    .line 60
    .line 61
    invoke-virtual {p2}, Landroidx/compose/ui/platform/n1;->H()Landroidx/compose/ui/platform/AndroidComposeView;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    instance-of v0, p2, Landroid/view/View;

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    check-cast p2, Landroid/view/View;

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    move-object p2, v1

    .line 77
    :goto_2
    if-eqz p2, :cond_4

    .line 78
    .line 79
    sget v0, LT/j;->J:I

    .line 80
    .line 81
    invoke-virtual {p2, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    goto :goto_3

    .line 86
    :cond_4
    move-object p2, v1

    .line 87
    :goto_3
    invoke-static {p2}, Lbb/J;->o(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_5

    .line 92
    .line 93
    check-cast p2, Ljava/util/Set;

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_5
    move-object p2, v1

    .line 97
    :cond_6
    :goto_4
    if-eqz p2, :cond_7

    .line 98
    .line 99
    invoke-interface {p1}, LG/m;->D()LS/e;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-interface {p2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    invoke-interface {p1}, LG/m;->y()V

    .line 107
    .line 108
    .line 109
    :cond_7
    iget-object v0, p0, Landroidx/compose/ui/platform/n1$a$a;->r:Landroidx/compose/ui/platform/n1;

    .line 110
    .line 111
    invoke-virtual {v0}, Landroidx/compose/ui/platform/n1;->H()Landroidx/compose/ui/platform/AndroidComposeView;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iget-object v4, p0, Landroidx/compose/ui/platform/n1$a$a;->r:Landroidx/compose/ui/platform/n1;

    .line 116
    .line 117
    invoke-interface {p1, v4}, LG/m;->E(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    iget-object v5, p0, Landroidx/compose/ui/platform/n1$a$a;->r:Landroidx/compose/ui/platform/n1;

    .line 122
    .line 123
    invoke-interface {p1}, LG/m;->C()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    if-nez v4, :cond_8

    .line 128
    .line 129
    sget-object v4, LG/m;->a:LG/m$a;

    .line 130
    .line 131
    invoke-virtual {v4}, LG/m$a;->a()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    if-ne v6, v4, :cond_9

    .line 136
    .line 137
    :cond_8
    new-instance v6, Landroidx/compose/ui/platform/n1$a$a$a;

    .line 138
    .line 139
    invoke-direct {v6, v5, v1}, Landroidx/compose/ui/platform/n1$a$a$a;-><init>(Landroidx/compose/ui/platform/n1;LQa/e;)V

    .line 140
    .line 141
    .line 142
    invoke-interface {p1, v6}, LG/m;->u(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    :cond_9
    check-cast v6, Lkotlin/jvm/functions/Function2;

    .line 146
    .line 147
    invoke-static {v0, v6, p1, v2}, LG/b0;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Landroidx/compose/ui/platform/n1$a$a;->r:Landroidx/compose/ui/platform/n1;

    .line 151
    .line 152
    invoke-virtual {v0}, Landroidx/compose/ui/platform/n1;->H()Landroidx/compose/ui/platform/AndroidComposeView;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iget-object v4, p0, Landroidx/compose/ui/platform/n1$a$a;->r:Landroidx/compose/ui/platform/n1;

    .line 157
    .line 158
    invoke-interface {p1, v4}, LG/m;->E(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    iget-object v5, p0, Landroidx/compose/ui/platform/n1$a$a;->r:Landroidx/compose/ui/platform/n1;

    .line 163
    .line 164
    invoke-interface {p1}, LG/m;->C()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    if-nez v4, :cond_a

    .line 169
    .line 170
    sget-object v4, LG/m;->a:LG/m$a;

    .line 171
    .line 172
    invoke-virtual {v4}, LG/m$a;->a()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    if-ne v6, v4, :cond_b

    .line 177
    .line 178
    :cond_a
    new-instance v6, Landroidx/compose/ui/platform/n1$a$a$b;

    .line 179
    .line 180
    invoke-direct {v6, v5, v1}, Landroidx/compose/ui/platform/n1$a$a$b;-><init>(Landroidx/compose/ui/platform/n1;LQa/e;)V

    .line 181
    .line 182
    .line 183
    invoke-interface {p1, v6}, LG/m;->u(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    :cond_b
    check-cast v6, Lkotlin/jvm/functions/Function2;

    .line 187
    .line 188
    invoke-static {v0, v6, p1, v2}, LG/b0;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 189
    .line 190
    .line 191
    invoke-static {}, LS/o;->c()LG/W0;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v0, p2}, LG/W0;->d(Ljava/lang/Object;)LG/X0;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    new-instance v0, Landroidx/compose/ui/platform/n1$a$a$c;

    .line 200
    .line 201
    iget-object v1, p0, Landroidx/compose/ui/platform/n1$a$a;->r:Landroidx/compose/ui/platform/n1;

    .line 202
    .line 203
    iget-object v2, p0, Landroidx/compose/ui/platform/n1$a$a;->s:Lkotlin/jvm/functions/Function2;

    .line 204
    .line 205
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/platform/n1$a$a$c;-><init>(Landroidx/compose/ui/platform/n1;Lkotlin/jvm/functions/Function2;)V

    .line 206
    .line 207
    .line 208
    const/16 v1, 0x36

    .line 209
    .line 210
    const v2, -0x10b420f1

    .line 211
    .line 212
    .line 213
    invoke-static {v2, v3, v0, p1, v1}, LO/g;->e(IZLjava/lang/Object;LG/m;I)LO/b;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    sget v1, LG/X0;->i:I

    .line 218
    .line 219
    or-int/lit8 v1, v1, 0x30

    .line 220
    .line 221
    invoke-static {p2, v0, p1, v1}, LG/H;->c(LG/X0;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 222
    .line 223
    .line 224
    invoke-static {}, LG/w;->L()Z

    .line 225
    .line 226
    .line 227
    move-result p1

    .line 228
    if-eqz p1, :cond_c

    .line 229
    .line 230
    invoke-static {}, LG/w;->T()V

    .line 231
    .line 232
    .line 233
    :cond_c
    return-void

    .line 234
    :cond_d
    invoke-interface {p1}, LG/m;->M()V

    .line 235
    .line 236
    .line 237
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LG/m;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/platform/n1$a$a;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
