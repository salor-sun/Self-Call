.class public final LR8/m;
.super Lcom/facebook/react/u;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR8/m$a;
    }
.end annotation


# static fields
.field public static final r:LR8/m$a;

.field private static final s:Ljava/lang/String;


# instance fields
.field private final f:Lcom/facebook/react/q;

.field private final g:Z

.field private h:Lcom/facebook/react/u;

.field private final i:Ljava/util/List;

.field private final j:Ljava/util/List;

.field private final k:Lq/a;

.field private final l:Lkotlin/Lazy;

.field private final m:Lkotlin/Lazy;

.field private final n:Lkotlin/Lazy;

.field private final o:Lxc/w;

.field private final p:LGc/a;

.field private final q:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LR8/m$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LR8/m$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LR8/m;->r:LR8/m$a;

    .line 8
    .line 9
    const-class v0, Lcom/facebook/react/u;

    .line 10
    .line 11
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lib/d;->A()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, LR8/m;->s:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/q;ZLcom/facebook/react/u;)V
    .locals 2

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "delegate"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/u;-><init>(Lcom/facebook/react/q;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 16
    .line 17
    iput-boolean p2, p0, LR8/m;->g:Z

    .line 18
    .line 19
    iput-object p3, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 20
    .line 21
    sget-object p1, LR8/c;->b:LR8/c$a;

    .line 22
    .line 23
    invoke-virtual {p1}, LR8/c$a;->a()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    if-eqz p3, :cond_0

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    check-cast p3, Le9/g;

    .line 47
    .line 48
    iget-object v1, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 49
    .line 50
    invoke-interface {p3, v1}, Le9/g;->b(Landroid/content/Context;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    const-string v1, "createReactActivityLifecycleListeners(...)"

    .line 55
    .line 56
    invoke-static {p3, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-static {p2, p3}, LNa/u;->B(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iput-object p2, p0, LR8/m;->i:Ljava/util/List;

    .line 64
    .line 65
    sget-object p1, LR8/c;->b:LR8/c$a;

    .line 66
    .line 67
    invoke-virtual {p1}, LR8/c$a;->a()Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance p2, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    if-eqz p3, :cond_1

    .line 85
    .line 86
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    check-cast p3, Le9/g;

    .line 91
    .line 92
    iget-object v1, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 93
    .line 94
    invoke-interface {p3, v1}, Le9/g;->d(Landroid/content/Context;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    const-string v1, "createReactActivityHandlers(...)"

    .line 99
    .line 100
    invoke-static {p3, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-static {p2, p3}, LNa/u;->B(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_1
    iput-object p2, p0, LR8/m;->j:Ljava/util/List;

    .line 108
    .line 109
    new-instance p1, Lq/a;

    .line 110
    .line 111
    invoke-direct {p1}, Lq/a;-><init>()V

    .line 112
    .line 113
    .line 114
    iput-object p1, p0, LR8/m;->k:Lq/a;

    .line 115
    .line 116
    new-instance p1, LR8/h;

    .line 117
    .line 118
    invoke-direct {p1, p0}, LR8/h;-><init>(LR8/m;)V

    .line 119
    .line 120
    .line 121
    invoke-static {p1}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    iput-object p1, p0, LR8/m;->l:Lkotlin/Lazy;

    .line 126
    .line 127
    new-instance p1, LR8/i;

    .line 128
    .line 129
    invoke-direct {p1, p0}, LR8/i;-><init>(LR8/m;)V

    .line 130
    .line 131
    .line 132
    invoke-static {p1}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    iput-object p1, p0, LR8/m;->m:Lkotlin/Lazy;

    .line 137
    .line 138
    new-instance p1, LR8/j;

    .line 139
    .line 140
    invoke-direct {p1, p0}, LR8/j;-><init>(LR8/m;)V

    .line 141
    .line 142
    .line 143
    invoke-static {p1}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    iput-object p1, p0, LR8/m;->n:Lkotlin/Lazy;

    .line 148
    .line 149
    const/4 p1, 0x1

    .line 150
    invoke-static {v0, p1, v0}, Lxc/y;->b(Lxc/w0;ILjava/lang/Object;)Lxc/w;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    iput-object p2, p0, LR8/m;->o:Lxc/w;

    .line 155
    .line 156
    const/4 p2, 0x0

    .line 157
    invoke-static {p2, p1, v0}, LGc/g;->b(ZILjava/lang/Object;)LGc/a;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    iput-object p1, p0, LR8/m;->p:LGc/a;

    .line 162
    .line 163
    new-instance p1, LR8/k;

    .line 164
    .line 165
    invoke-direct {p1}, LR8/k;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-static {p1}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    iput-object p1, p0, LR8/m;->q:Lkotlin/Lazy;

    .line 173
    .line 174
    return-void
.end method

.method private final B()Lcom/facebook/react/z;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/m;->m:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/facebook/react/z;

    .line 8
    .line 9
    return-object v0
.end method

.method private final C()Lcom/facebook/react/O;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/m;->l:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/facebook/react/O;

    .line 8
    .line 9
    return-object v0
.end method

.method private final D(Ljava/lang/String;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LR8/m;->k:Lq/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lq/a;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/reflect/Method;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-class v0, Lcom/facebook/react/u;

    .line 13
    .line 14
    invoke-virtual {v0, p1, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v0, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, LR8/m;->k:Lq/a;

    .line 23
    .line 24
    invoke-interface {v2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 31
    .line 32
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method private final F(Lxc/P;Lkotlin/jvm/functions/Function2;)V
    .locals 7

    .line 1
    iget-object v0, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/lifecycle/s;->a(Landroidx/lifecycle/r;)Landroidx/lifecycle/l;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v4, LR8/m$c;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {v4, p0, p2, v0}, LR8/m$c;-><init>(LR8/m;Lkotlin/jvm/functions/Function2;LQa/e;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    move-object v3, p1

    .line 17
    invoke-static/range {v1 .. v6}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method static synthetic G(LR8/m;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p1, Lxc/P;->q:Lxc/P;

    .line 6
    .line 7
    :cond_0
    invoke-direct {p0, p1, p2}, LR8/m;->F(Lxc/P;Lkotlin/jvm/functions/Function2;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final H(Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, LR8/m$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LR8/m$e;

    .line 7
    .line 8
    iget v1, v0, LR8/m$e;->w:I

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
    iput v1, v0, LR8/m$e;->w:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LR8/m$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LR8/m$e;-><init>(LR8/m;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LR8/m$e;->u:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LR8/m$e;->w:I

    .line 32
    .line 33
    const-class v3, Ljava/lang/String;

    .line 34
    .line 35
    const-string v4, "loadApp"

    .line 36
    .line 37
    const/4 v5, 0x1

    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    if-ne v2, v5, :cond_1

    .line 41
    .line 42
    iget-object p1, v0, LR8/m$e;->t:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_3

    .line 50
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
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p3, p0, LR8/m;->j:Ljava/util/List;

    .line 63
    .line 64
    invoke-static {p3}, LNa/u;->Z(Ljava/lang/Iterable;)Luc/i;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    new-instance v2, LR8/g;

    .line 69
    .line 70
    invoke-direct {v2, p0}, LR8/g;-><init>(LR8/m;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p3, v2}, Luc/l;->K(Luc/i;Lkotlin/jvm/functions/Function1;)Luc/i;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    invoke-static {p3}, Luc/l;->C(Luc/i;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    check-cast p3, Landroid/view/ViewGroup;

    .line 82
    .line 83
    const/4 v2, 0x0

    .line 84
    if-eqz p3, :cond_8

    .line 85
    .line 86
    const-class p2, Lcom/facebook/react/u;

    .line 87
    .line 88
    const-string v0, "e"

    .line 89
    .line 90
    invoke-virtual {p2, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p2, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 98
    .line 99
    invoke-virtual {p2, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    const-string v0, "null cannot be cast to non-null type com.facebook.react.ReactDelegate"

    .line 104
    .line 105
    invoke-static {p2, v0}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    check-cast p2, Lcom/facebook/react/y;

    .line 109
    .line 110
    if-eqz p1, :cond_7

    .line 111
    .line 112
    invoke-virtual {p2, p1}, Lcom/facebook/react/y;->g(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2}, Lcom/facebook/react/y;->f()Lcom/facebook/react/Z;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-eqz p1, :cond_3

    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    goto :goto_1

    .line 126
    :cond_3
    move-object p2, v2

    .line 127
    :goto_1
    instance-of v0, p2, Landroid/view/ViewGroup;

    .line 128
    .line 129
    if-eqz v0, :cond_4

    .line 130
    .line 131
    move-object v2, p2

    .line 132
    check-cast v2, Landroid/view/ViewGroup;

    .line 133
    .line 134
    :cond_4
    if-eqz v2, :cond_5

    .line 135
    .line 136
    invoke-virtual {v2, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 137
    .line 138
    .line 139
    :cond_5
    const/4 p2, -0x1

    .line 140
    invoke-virtual {p3, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 141
    .line 142
    .line 143
    iget-object p1, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 144
    .line 145
    invoke-virtual {p1, p3}, Landroidx/appcompat/app/c;->setContentView(Landroid/view/View;)V

    .line 146
    .line 147
    .line 148
    iget-object p1, p0, LR8/m;->i:Ljava/util/List;

    .line 149
    .line 150
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    .line 156
    .line 157
    move-result p2

    .line 158
    if-eqz p2, :cond_6

    .line 159
    .line 160
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    check-cast p2, Le9/i;

    .line 165
    .line 166
    iget-object p3, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 167
    .line 168
    invoke-interface {p2, p3}, Le9/i;->d(Landroid/app/Activity;)V

    .line 169
    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 173
    .line 174
    return-object p1

    .line 175
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 176
    .line 177
    const-string p2, "Required value was null."

    .line 178
    .line 179
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw p1

    .line 183
    :cond_8
    if-eqz p2, :cond_b

    .line 184
    .line 185
    invoke-direct {p0}, LR8/m;->z()Le9/h$a;

    .line 186
    .line 187
    .line 188
    iput-object p1, v0, LR8/m$e;->t:Ljava/lang/Object;

    .line 189
    .line 190
    iput v5, v0, LR8/m$e;->w:I

    .line 191
    .line 192
    invoke-direct {p0, v2, v0}, LR8/m;->v(Le9/h$a;LQa/e;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    if-ne p2, v1, :cond_9

    .line 197
    .line 198
    return-object v1

    .line 199
    :cond_9
    :goto_3
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    filled-new-array {p1}, [Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-virtual {p0, v4, p2, p1}, LR8/m;->E(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    iget-object p1, p0, LR8/m;->i:Ljava/util/List;

    .line 211
    .line 212
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 217
    .line 218
    .line 219
    move-result p2

    .line 220
    if-eqz p2, :cond_a

    .line 221
    .line 222
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p2

    .line 226
    check-cast p2, Le9/i;

    .line 227
    .line 228
    iget-object p3, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 229
    .line 230
    invoke-interface {p2, p3}, Le9/i;->d(Landroid/app/Activity;)V

    .line 231
    .line 232
    .line 233
    goto :goto_4

    .line 234
    :cond_a
    sget-object p1, LMa/D;->a:LMa/D;

    .line 235
    .line 236
    return-object p1

    .line 237
    :cond_b
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 238
    .line 239
    .line 240
    move-result-object p2

    .line 241
    filled-new-array {p1}, [Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-virtual {p0, v4, p2, p1}, LR8/m;->E(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    iget-object p1, p0, LR8/m;->i:Ljava/util/List;

    .line 249
    .line 250
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 255
    .line 256
    .line 257
    move-result p2

    .line 258
    if-eqz p2, :cond_c

    .line 259
    .line 260
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object p2

    .line 264
    check-cast p2, Le9/i;

    .line 265
    .line 266
    iget-object p3, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 267
    .line 268
    invoke-interface {p2, p3}, Le9/i;->d(Landroid/app/Activity;)V

    .line 269
    .line 270
    .line 271
    goto :goto_5

    .line 272
    :cond_c
    sget-object p1, LMa/D;->a:LMa/D;

    .line 273
    .line 274
    return-object p1
.end method

.method private static final I(LR8/m;Le9/h;)Landroid/view/ViewGroup;
    .locals 0

    .line 1
    iget-object p0, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Le9/h;->b(Landroid/app/Activity;)Landroid/view/ViewGroup;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final J(LR8/m;Le9/h;)Lcom/facebook/react/u;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 2
    .line 3
    invoke-interface {p1, v0, p0}, Le9/h;->a(Lcom/facebook/react/q;Lcom/facebook/react/u;)Lcom/facebook/react/u;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic e()Lxc/N;
    .locals 1

    .line 1
    invoke-static {}, LR8/m;->u()Lxc/N;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic f(LR8/m;Le9/h;)Landroid/view/ViewGroup;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LR8/m;->I(LR8/m;Le9/h;)Landroid/view/ViewGroup;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic g(LR8/m;Le9/h;)Le9/h$a;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LR8/m;->x(LR8/m;Le9/h;)Le9/h$a;

    const/4 p0, 0x0

    return-object p0
.end method

.method public static synthetic h(LR8/m;Le9/h;)Lcom/facebook/react/u;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LR8/m;->J(LR8/m;Le9/h;)Lcom/facebook/react/u;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic i(LR8/m;)Le9/h$a;
    .locals 0

    .line 1
    invoke-static {p0}, LR8/m;->w(LR8/m;)Le9/h$a;

    const/4 p0, 0x0

    return-object p0
.end method

.method public static synthetic j(LR8/m;)Lcom/facebook/react/z;
    .locals 0

    .line 1
    invoke-static {p0}, LR8/m;->l(LR8/m;)Lcom/facebook/react/z;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic k(LR8/m;)Lcom/facebook/react/O;
    .locals 0

    .line 1
    invoke-static {p0}, LR8/m;->m(LR8/m;)Lcom/facebook/react/O;

    move-result-object p0

    return-object p0
.end method

.method private static final l(LR8/m;)Lcom/facebook/react/z;
    .locals 0

    .line 1
    iget-object p0, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/u;->getReactHost()Lcom/facebook/react/z;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final m(LR8/m;)Lcom/facebook/react/O;
    .locals 1

    .line 1
    const-string v0, "getReactNativeHost"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LR8/m;->D(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/react/O;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final synthetic n(LR8/m;Le9/h$a;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LR8/m;->v(Le9/h$a;LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(LR8/m;)Lcom/facebook/react/q;
    .locals 0

    .line 1
    iget-object p0, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic p(LR8/m;)Le9/h$a;
    .locals 0

    .line 1
    invoke-direct {p0}, LR8/m;->z()Le9/h$a;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0
.end method

.method public static final synthetic q(LR8/m;)Lxc/w;
    .locals 0

    .line 1
    iget-object p0, p0, LR8/m;->o:Lxc/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic r(LR8/m;)LGc/a;
    .locals 0

    .line 1
    iget-object p0, p0, LR8/m;->p:LGc/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic s(LR8/m;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LR8/m;->i:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic t(LR8/m;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LR8/m;->H(Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final u()Lxc/N;
    .locals 1

    .line 1
    invoke-static {}, Lxc/c0;->c()Lxc/G0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lxc/O;->a(LQa/i;)Lxc/N;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private final v(Le9/h$a;LQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LMa/D;->a:LMa/D;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance v0, LQa/k;

    .line 7
    .line 8
    invoke-static {p2}, LRa/b;->c(LQa/e;)LQa/e;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, v1}, LQa/k;-><init>(LQa/e;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, LR8/m$b;

    .line 16
    .line 17
    invoke-direct {v1, v0}, LR8/m$b;-><init>(LQa/e;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1, v1}, Le9/h$a;->a(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, LQa/k;->c()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-ne p1, v0, :cond_1

    .line 32
    .line 33
    invoke-static {p2}, LSa/h;->c(LQa/e;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    if-ne p1, p2, :cond_2

    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_2
    sget-object p1, LMa/D;->a:LMa/D;

    .line 44
    .line 45
    return-object p1
.end method

.method private static final w(LR8/m;)Le9/h$a;
    .locals 2

    .line 1
    iget-object v0, p0, LR8/m;->j:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0}, LNa/u;->Z(Ljava/lang/Iterable;)Luc/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LR8/l;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LR8/l;-><init>(LR8/m;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Luc/l;->K(Luc/i;Lkotlin/jvm/functions/Function1;)Luc/i;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Luc/l;->C(Luc/i;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method private static final x(LR8/m;Le9/h;)Le9/h$a;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 2
    .line 3
    invoke-virtual {p0}, LR8/m;->getReactNativeHost()Lcom/facebook/react/O;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p1, v0, p0}, Le9/h;->c(Lcom/facebook/react/q;Lcom/facebook/react/O;)Le9/h$a;

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method private final y()Lxc/N;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/m;->q:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lxc/N;

    .line 8
    .line 9
    return-object v0
.end method

.method private final z()Le9/h$a;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/m;->n:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method


# virtual methods
.method public final A()Lcom/facebook/react/u;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public final E(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "argTypes"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "args"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LR8/m;->k:Lq/a;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lq/a;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/reflect/Method;

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    array-length v0, p2

    .line 27
    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, [Ljava/lang/Class;

    .line 32
    .line 33
    const-class v0, Lcom/facebook/react/u;

    .line 34
    .line 35
    invoke-virtual {v0, p1, p2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 p2, 0x1

    .line 40
    invoke-virtual {v0, p2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 41
    .line 42
    .line 43
    iget-object p2, p0, LR8/m;->k:Lq/a;

    .line 44
    .line 45
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    :cond_0
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 52
    .line 53
    array-length p2, p3

    .line 54
    invoke-static {p3, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {v0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1
.end method

.method protected composeLaunchOptions()Landroid/os/Bundle;
    .locals 1

    .line 1
    const-string v0, "composeLaunchOptions"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LR8/m;->D(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/os/Bundle;

    .line 8
    .line 9
    return-object v0
.end method

.method protected createRootView()Lcom/facebook/react/Z;
    .locals 1

    .line 1
    const-string v0, "createRootView"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LR8/m;->D(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/facebook/react/Z;

    .line 8
    .line 9
    return-object v0
.end method

.method protected getContext()Landroid/content/Context;
    .locals 1

    .line 1
    const-string v0, "getContext"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LR8/m;->D(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    return-object v0
.end method

.method protected getLaunchOptions()Landroid/os/Bundle;
    .locals 1

    .line 1
    const-string v0, "getLaunchOptions"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LR8/m;->D(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/os/Bundle;

    .line 8
    .line 9
    return-object v0
.end method

.method public getMainComponentName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/facebook/react/u;->getMainComponentName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method protected getPlainActivity()Landroid/app/Activity;
    .locals 1

    .line 1
    const-string v0, "getPlainActivity"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LR8/m;->D(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/Activity;

    .line 8
    .line 9
    return-object v0
.end method

.method protected getReactDelegate()Lcom/facebook/react/y;
    .locals 1

    .line 1
    const-string v0, "getReactDelegate"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LR8/m;->D(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/facebook/react/y;

    .line 8
    .line 9
    return-object v0
.end method

.method public getReactHost()Lcom/facebook/react/z;
    .locals 1

    .line 1
    invoke-direct {p0}, LR8/m;->B()Lcom/facebook/react/z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getReactInstanceManager()Lcom/facebook/react/I;
    .locals 2

    .line 1
    iget-object v0, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/facebook/react/u;->getReactInstanceManager()Lcom/facebook/react/I;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getReactInstanceManager(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method protected getReactNativeHost()Lcom/facebook/react/O;
    .locals 1

    .line 1
    invoke-direct {p0}, LR8/m;->C()Lcom/facebook/react/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected isFabricEnabled()Z
    .locals 1

    .line 1
    const-string v0, "isFabricEnabled"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LR8/m;->D(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method protected isWideColorGamutEnabled()Z
    .locals 1

    .line 1
    const-string v0, "isWideColorGamutEnabled"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LR8/m;->D(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method protected loadApp(Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Lxc/P;->t:Lxc/P;

    .line 2
    .line 3
    new-instance v1, LR8/m$d;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, v2}, LR8/m$d;-><init>(LR8/m;Ljava/lang/String;LQa/e;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, v0, v1}, LR8/m;->F(Lxc/P;Lkotlin/jvm/functions/Function2;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 6

    .line 1
    new-instance v0, LR8/m$f;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move v2, p1

    .line 6
    move v3, p2

    .line 7
    move-object v4, p3

    .line 8
    invoke-direct/range {v0 .. v5}, LR8/m$f;-><init>(LR8/m;IILandroid/content/Intent;LQa/e;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-static {p0, p2, v0, p1, p2}, LR8/m;->G(LR8/m;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onBackPressed()Z
    .locals 5

    .line 1
    iget-object v0, p0, LR8/m;->o:Lxc/w;

    .line 2
    .line 3
    invoke-interface {v0}, Lxc/w0;->o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v0, p0, LR8/m;->i:Ljava/util/List;

    .line 12
    .line 13
    new-instance v2, Ljava/util/ArrayList;

    .line 14
    .line 15
    const/16 v3, 0xa

    .line 16
    .line 17
    invoke-static {v0, v3}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Le9/i;

    .line 39
    .line 40
    invoke-interface {v3}, Le9/i;->e()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :cond_2
    move v2, v1

    .line 57
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    const/4 v4, 0x1

    .line 62
    if-eqz v3, :cond_4

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-nez v2, :cond_3

    .line 75
    .line 76
    if-eqz v3, :cond_2

    .line 77
    .line 78
    :cond_3
    move v2, v4

    .line 79
    goto :goto_1

    .line 80
    :cond_4
    iget-object v0, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 81
    .line 82
    invoke-virtual {v0}, Lcom/facebook/react/u;->onBackPressed()Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-nez v2, :cond_6

    .line 87
    .line 88
    if-eqz v0, :cond_5

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_5
    return v1

    .line 92
    :cond_6
    :goto_2
    return v4
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    const-string v0, "newConfig"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LR8/m$g;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, LR8/m$g;-><init>(LR8/m;Landroid/content/res/Configuration;LQa/e;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-static {p0, v1, v0, p1, v1}, LR8/m;->G(LR8/m;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    iget-object v0, p0, LR8/m;->j:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0}, LNa/u;->Z(Ljava/lang/Iterable;)Luc/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LR8/f;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LR8/f;-><init>(LR8/m;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Luc/l;->K(Luc/i;Lkotlin/jvm/functions/Function1;)Luc/i;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Luc/l;->C(Luc/i;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/facebook/react/u;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {v0, p0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    const-class v1, Lcom/facebook/react/q;

    .line 31
    .line 32
    const-string v2, "T"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 40
    .line 41
    .line 42
    const-class v3, Ljava/lang/reflect/Field;

    .line 43
    .line 44
    const-string v4, "accessFlags"

    .line 45
    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v3, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getModifiers()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    and-int/lit8 v2, v2, -0x11

    .line 58
    .line 59
    invoke-virtual {v3, v1, v2}, Ljava/lang/reflect/Field;->setInt(Ljava/lang/Object;I)V

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 63
    .line 64
    invoke-virtual {v1, v2, v0}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Lcom/facebook/react/u;->onCreate(Landroid/os/Bundle;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    sget-object v0, Lxc/P;->t:Lxc/P;

    .line 74
    .line 75
    new-instance v1, LR8/m$h;

    .line 76
    .line 77
    const/4 v2, 0x0

    .line 78
    invoke-direct {v1, p0, v2}, LR8/m$h;-><init>(LR8/m;LQa/e;)V

    .line 79
    .line 80
    .line 81
    invoke-direct {p0, v0, v1}, LR8/m;->F(Lxc/P;Lkotlin/jvm/functions/Function2;)V

    .line 82
    .line 83
    .line 84
    :goto_0
    iget-object v0, p0, LR8/m;->i:Ljava/util/List;

    .line 85
    .line 86
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_1

    .line 95
    .line 96
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Le9/i;

    .line 101
    .line 102
    iget-object v2, p0, LR8/m;->f:Lcom/facebook/react/q;

    .line 103
    .line 104
    invoke-interface {v1, v2, p1}, Le9/i;->a(Landroid/app/Activity;Landroid/os/Bundle;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_1
    return-void
.end method

.method public onDestroy()V
    .locals 6

    .line 1
    invoke-direct {p0}, LR8/m;->y()Lxc/N;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v3, LR8/m$i;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v3, p0, v1}, LR8/m$i;-><init>(LR8/m;LQa/e;)V

    .line 9
    .line 10
    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 5

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR8/m;->o:Lxc/w;

    .line 7
    .line 8
    invoke-interface {v0}, Lxc/w0;->o()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    iget-object v0, p0, LR8/m;->j:Ljava/util/List;

    .line 17
    .line 18
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    const/16 v3, 0xa

    .line 21
    .line 22
    invoke-static {v0, v3}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_6

    .line 38
    .line 39
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_1
    move v2, v1

    .line 44
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    const/4 v4, 0x1

    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-nez v2, :cond_2

    .line 62
    .line 63
    if-eqz v3, :cond_1

    .line 64
    .line 65
    :cond_2
    move v2, v4

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    if-nez v2, :cond_5

    .line 68
    .line 69
    iget-object v0, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 70
    .line 71
    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/u;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    return v1

    .line 79
    :cond_5
    :goto_1
    return v4

    .line 80
    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    const/4 p1, 0x0

    .line 88
    throw p1
.end method

.method public onKeyLongPress(ILandroid/view/KeyEvent;)Z
    .locals 5

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR8/m;->o:Lxc/w;

    .line 7
    .line 8
    invoke-interface {v0}, Lxc/w0;->o()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    iget-object v0, p0, LR8/m;->j:Ljava/util/List;

    .line 17
    .line 18
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    const/16 v3, 0xa

    .line 21
    .line 22
    invoke-static {v0, v3}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_6

    .line 38
    .line 39
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_1
    move v2, v1

    .line 44
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    const/4 v4, 0x1

    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-nez v2, :cond_2

    .line 62
    .line 63
    if-eqz v3, :cond_1

    .line 64
    .line 65
    :cond_2
    move v2, v4

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    if-nez v2, :cond_5

    .line 68
    .line 69
    iget-object v0, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 70
    .line 71
    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/u;->onKeyLongPress(ILandroid/view/KeyEvent;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    return v1

    .line 79
    :cond_5
    :goto_1
    return v4

    .line 80
    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    const/4 p1, 0x0

    .line 88
    throw p1
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 5

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR8/m;->o:Lxc/w;

    .line 7
    .line 8
    invoke-interface {v0}, Lxc/w0;->o()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    iget-object v0, p0, LR8/m;->j:Ljava/util/List;

    .line 17
    .line 18
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    const/16 v3, 0xa

    .line 21
    .line 22
    invoke-static {v0, v3}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_6

    .line 38
    .line 39
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_1
    move v2, v1

    .line 44
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    const/4 v4, 0x1

    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-nez v2, :cond_2

    .line 62
    .line 63
    if-eqz v3, :cond_1

    .line 64
    .line 65
    :cond_2
    move v2, v4

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    if-nez v2, :cond_5

    .line 68
    .line 69
    iget-object v0, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 70
    .line 71
    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/u;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    return v1

    .line 79
    :cond_5
    :goto_1
    return v4

    .line 80
    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    const/4 p1, 0x0

    .line 88
    throw p1
.end method

.method public onNewIntent(Landroid/content/Intent;)Z
    .locals 5

    .line 1
    iget-object v0, p0, LR8/m;->o:Lxc/w;

    .line 2
    .line 3
    invoke-interface {v0}, Lxc/w0;->o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v0, p0, LR8/m;->i:Ljava/util/List;

    .line 12
    .line 13
    new-instance v2, Ljava/util/ArrayList;

    .line 14
    .line 15
    const/16 v3, 0xa

    .line 16
    .line 17
    invoke-static {v0, v3}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Le9/i;

    .line 39
    .line 40
    invoke-interface {v3, p1}, Le9/i;->onNewIntent(Landroid/content/Intent;)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :cond_2
    move v2, v1

    .line 57
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    const/4 v4, 0x1

    .line 62
    if-eqz v3, :cond_4

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-nez v2, :cond_3

    .line 75
    .line 76
    if-eqz v3, :cond_2

    .line 77
    .line 78
    :cond_3
    move v2, v4

    .line 79
    goto :goto_1

    .line 80
    :cond_4
    iget-object v0, p0, LR8/m;->h:Lcom/facebook/react/u;

    .line 81
    .line 82
    invoke-virtual {v0, p1}, Lcom/facebook/react/u;->onNewIntent(Landroid/content/Intent;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-nez v2, :cond_6

    .line 87
    .line 88
    if-eqz p1, :cond_5

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_5
    return v1

    .line 92
    :cond_6
    :goto_2
    return v4
.end method

.method public onPause()V
    .locals 3

    .line 1
    new-instance v0, LR8/m$j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LR8/m$j;-><init>(LR8/m;LQa/e;)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-static {p0, v1, v0, v2, v1}, LR8/m;->G(LR8/m;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 7

    .line 1
    const-string v0, "permissions"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "grantResults"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, LR8/m$k;

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    move-object v2, p0

    .line 15
    move v3, p1

    .line 16
    move-object v4, p2

    .line 17
    move-object v5, p3

    .line 18
    invoke-direct/range {v1 .. v6}, LR8/m$k;-><init>(LR8/m;I[Ljava/lang/String;[ILQa/e;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-static {p0, p2, v1, p1, p2}, LR8/m;->G(LR8/m;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onResume()V
    .locals 3

    .line 1
    new-instance v0, LR8/m$l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LR8/m$l;-><init>(LR8/m;LQa/e;)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-static {p0, v1, v0, v2, v1}, LR8/m;->G(LR8/m;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onUserLeaveHint()V
    .locals 3

    .line 1
    new-instance v0, LR8/m$m;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LR8/m$m;-><init>(LR8/m;LQa/e;)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-static {p0, v1, v0, v2, v1}, LR8/m;->G(LR8/m;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 2

    .line 1
    new-instance v0, LR8/m$n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, LR8/m$n;-><init>(LR8/m;ZLQa/e;)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-static {p0, v1, v0, p1, v1}, LR8/m;->G(LR8/m;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public requestPermissions([Ljava/lang/String;ILZ5/g;)V
    .locals 7

    .line 1
    const-string v0, "permissions"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LR8/m$o;

    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v2, p0

    .line 10
    move-object v3, p1

    .line 11
    move v4, p2

    .line 12
    move-object v5, p3

    .line 13
    invoke-direct/range {v1 .. v6}, LR8/m$o;-><init>(LR8/m;[Ljava/lang/String;ILZ5/g;LQa/e;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-static {p0, p2, v1, p1, p2}, LR8/m;->G(LR8/m;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
