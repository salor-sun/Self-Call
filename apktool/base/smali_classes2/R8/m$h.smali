.class final LR8/m$h;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR8/m;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:LR8/m;


# direct methods
.method constructor <init>(LR8/m;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 1

    .line 1
    new-instance p1, LR8/m$h;

    .line 2
    .line 3
    iget-object v0, p0, LR8/m$h;->v:LR8/m;

    .line 4
    .line 5
    invoke-direct {p1, v0, p2}, LR8/m$h;-><init>(LR8/m;LQa/e;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LR8/m$h;->u:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto/16 :goto_3

    .line 19
    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 36
    .line 37
    invoke-static {p1}, LR8/m;->p(LR8/m;)Le9/h$a;

    .line 38
    .line 39
    .line 40
    iput v3, p0, LR8/m$h;->u:I

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-static {p1, v1, p0}, LR8/m;->n(LR8/m;Le9/h$a;LQa/e;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-ne p1, v0, :cond_3

    .line 48
    .line 49
    goto/16 :goto_2

    .line 50
    .line 51
    :cond_3
    :goto_0
    iget-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 52
    .line 53
    invoke-static {p1}, LR8/m;->q(LR8/m;)Lxc/w;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    sget-object v1, LMa/D;->a:LMa/D;

    .line 58
    .line 59
    invoke-interface {p1, v1}, Lxc/w;->Y(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 63
    .line 64
    const/16 v1, 0x1a

    .line 65
    .line 66
    if-lt p1, v1, :cond_4

    .line 67
    .line 68
    iget-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 69
    .line 70
    invoke-virtual {p1}, LR8/m;->isWideColorGamutEnabled()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_4

    .line 75
    .line 76
    iget-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 77
    .line 78
    invoke-static {p1}, LR8/m;->o(LR8/m;)Lcom/facebook/react/q;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-static {p1, v3}, Lcom/facebook/react/r;->a(Landroid/view/Window;I)V

    .line 87
    .line 88
    .line 89
    :cond_4
    iget-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 90
    .line 91
    invoke-virtual {p1}, LR8/m;->composeLaunchOptions()Landroid/os/Bundle;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    sget-object p1, LFa/a;->a:LFa/a;

    .line 96
    .line 97
    invoke-virtual {p1}, LFa/a;->a()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-eqz p1, :cond_5

    .line 102
    .line 103
    new-instance p1, Lcom/facebook/react/y;

    .line 104
    .line 105
    iget-object v1, p0, LR8/m$h;->v:LR8/m;

    .line 106
    .line 107
    invoke-virtual {v1}, LR8/m;->getPlainActivity()Landroid/app/Activity;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    iget-object v4, p0, LR8/m$h;->v:LR8/m;

    .line 112
    .line 113
    invoke-virtual {v4}, LR8/m;->getReactHost()Lcom/facebook/react/z;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    iget-object v6, p0, LR8/m$h;->v:LR8/m;

    .line 118
    .line 119
    invoke-virtual {v6}, LR8/m;->getMainComponentName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    invoke-direct {p1, v1, v4, v6, v5}, Lcom/facebook/react/y;-><init>(Landroid/app/Activity;Lcom/facebook/react/z;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_5
    iget-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 128
    .line 129
    invoke-virtual {p1}, LR8/m;->getPlainActivity()Landroid/app/Activity;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    iget-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 134
    .line 135
    invoke-virtual {p1}, LR8/m;->getReactNativeHost()Lcom/facebook/react/O;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    iget-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 140
    .line 141
    invoke-virtual {p1}, LR8/m;->getMainComponentName()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    iget-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 146
    .line 147
    invoke-virtual {p1}, LR8/m;->isFabricEnabled()Z

    .line 148
    .line 149
    .line 150
    move-result v10

    .line 151
    new-instance v4, LR8/m$h$a;

    .line 152
    .line 153
    iget-object v6, p0, LR8/m$h;->v:LR8/m;

    .line 154
    .line 155
    invoke-direct/range {v4 .. v10}, LR8/m$h$a;-><init>(Landroid/os/Bundle;LR8/m;Landroid/app/Activity;Lcom/facebook/react/O;Ljava/lang/String;Z)V

    .line 156
    .line 157
    .line 158
    move-object p1, v4

    .line 159
    :goto_1
    const-class v1, Lcom/facebook/react/u;

    .line 160
    .line 161
    const-string v4, "e"

    .line 162
    .line 163
    invoke-virtual {v1, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 168
    .line 169
    .line 170
    iget-object v3, p0, LR8/m$h;->v:LR8/m;

    .line 171
    .line 172
    invoke-virtual {v3}, LR8/m;->A()Lcom/facebook/react/u;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    invoke-virtual {v1, v3, p1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    iget-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 180
    .line 181
    invoke-virtual {p1}, LR8/m;->getMainComponentName()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    if-eqz p1, :cond_6

    .line 186
    .line 187
    iget-object p1, p0, LR8/m$h;->v:LR8/m;

    .line 188
    .line 189
    invoke-virtual {p1}, LR8/m;->getMainComponentName()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    iput v2, p0, LR8/m$h;->u:I

    .line 194
    .line 195
    const/4 v2, 0x0

    .line 196
    invoke-static {p1, v1, v2, p0}, LR8/m;->t(LR8/m;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    if-ne p1, v0, :cond_6

    .line 201
    .line 202
    :goto_2
    return-object v0

    .line 203
    :cond_6
    :goto_3
    sget-object p1, LMa/D;->a:LMa/D;

    .line 204
    .line 205
    return-object p1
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
    invoke-virtual {p0, p1, p2}, LR8/m$h;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LR8/m$h;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LR8/m$h;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LR8/m$h;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
