.class public LD1/a0$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD1/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field private A:Z

.field private B:Z

.field private C:Z

.field private D:Ljava/util/HashMap;

.field private E:Ljava/util/HashSet;

.field private a:I

.field private b:I

.field private c:I

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:I

.field private k:Z

.field private l:Z

.field private m:Lb8/u;

.field private n:Lb8/u;

.field private o:I

.field private p:Lb8/u;

.field private q:I

.field private r:I

.field private s:I

.field private t:Lb8/u;

.field private u:LD1/a0$b;

.field private v:Lb8/u;

.field private w:I

.field private x:Z

.field private y:I

.field private z:Z


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x7fffffff

    .line 2
    iput v0, p0, LD1/a0$c;->a:I

    .line 3
    iput v0, p0, LD1/a0$c;->b:I

    .line 4
    iput v0, p0, LD1/a0$c;->c:I

    .line 5
    iput v0, p0, LD1/a0$c;->d:I

    .line 6
    iput v0, p0, LD1/a0$c;->i:I

    .line 7
    iput v0, p0, LD1/a0$c;->j:I

    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, LD1/a0$c;->k:Z

    .line 9
    iput-boolean v1, p0, LD1/a0$c;->l:Z

    .line 10
    invoke-static {}, Lb8/u;->F()Lb8/u;

    move-result-object v2

    iput-object v2, p0, LD1/a0$c;->m:Lb8/u;

    .line 11
    invoke-static {}, Lb8/u;->F()Lb8/u;

    move-result-object v2

    iput-object v2, p0, LD1/a0$c;->n:Lb8/u;

    const/4 v2, 0x0

    .line 12
    iput v2, p0, LD1/a0$c;->o:I

    .line 13
    invoke-static {}, Lb8/u;->F()Lb8/u;

    move-result-object v3

    iput-object v3, p0, LD1/a0$c;->p:Lb8/u;

    .line 14
    iput v2, p0, LD1/a0$c;->q:I

    .line 15
    iput v0, p0, LD1/a0$c;->r:I

    .line 16
    iput v0, p0, LD1/a0$c;->s:I

    .line 17
    invoke-static {}, Lb8/u;->F()Lb8/u;

    move-result-object v0

    iput-object v0, p0, LD1/a0$c;->t:Lb8/u;

    .line 18
    sget-object v0, LD1/a0$b;->d:LD1/a0$b;

    iput-object v0, p0, LD1/a0$c;->u:LD1/a0$b;

    .line 19
    invoke-static {}, Lb8/u;->F()Lb8/u;

    move-result-object v0

    iput-object v0, p0, LD1/a0$c;->v:Lb8/u;

    .line 20
    iput v2, p0, LD1/a0$c;->w:I

    .line 21
    iput-boolean v1, p0, LD1/a0$c;->x:Z

    .line 22
    iput v2, p0, LD1/a0$c;->y:I

    .line 23
    iput-boolean v2, p0, LD1/a0$c;->z:Z

    .line 24
    iput-boolean v2, p0, LD1/a0$c;->A:Z

    .line 25
    iput-boolean v2, p0, LD1/a0$c;->B:Z

    .line 26
    iput-boolean v2, p0, LD1/a0$c;->C:Z

    .line 27
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LD1/a0$c;->D:Ljava/util/HashMap;

    .line 28
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LD1/a0$c;->E:Ljava/util/HashSet;

    return-void
.end method

.method protected constructor <init>(LD1/a0;)V
    .locals 0

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    invoke-direct {p0, p1}, LD1/a0$c;->J(LD1/a0;)V

    return-void
.end method

.method protected constructor <init>(Landroid/os/Bundle;)V
    .locals 6

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    invoke-static {}, LD1/a0;->a()Ljava/lang/String;

    move-result-object v0

    sget-object v1, LD1/a0;->F:LD1/a0;

    iget v2, v1, LD1/a0;->a:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->a:I

    .line 33
    invoke-static {}, LD1/a0;->b()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->b:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->b:I

    .line 34
    invoke-static {}, LD1/a0;->m()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->c:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->c:I

    .line 35
    invoke-static {}, LD1/a0;->x()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->d:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->d:I

    .line 36
    invoke-static {}, LD1/a0;->C()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->e:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->e:I

    .line 37
    invoke-static {}, LD1/a0;->D()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->f:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->f:I

    .line 38
    invoke-static {}, LD1/a0;->E()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->g:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->g:I

    .line 39
    invoke-static {}, LD1/a0;->F()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->h:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->h:I

    .line 40
    invoke-static {}, LD1/a0;->G()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->i:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->i:I

    .line 41
    invoke-static {}, LD1/a0;->H()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->j:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->j:I

    .line 42
    iget v2, p0, LD1/a0$c;->i:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    const v5, 0x7fffffff

    if-ne v2, v5, :cond_0

    if-ne v0, v5, :cond_0

    .line 43
    invoke-static {}, LD1/a0;->c()Ljava/lang/String;

    move-result-object v0

    iget-boolean v2, v1, LD1/a0;->k:Z

    .line 44
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v4

    :goto_0
    iput-boolean v0, p0, LD1/a0$c;->k:Z

    .line 45
    invoke-static {}, LD1/a0;->d()Ljava/lang/String;

    move-result-object v0

    iget-boolean v2, v1, LD1/a0;->l:Z

    .line 46
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, LD1/a0$c;->l:Z

    .line 47
    invoke-static {}, LD1/a0;->e()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    new-array v2, v4, [Ljava/lang/String;

    invoke-static {v0, v2}, La8/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    .line 48
    invoke-static {v0}, Lb8/u;->B([Ljava/lang/Object;)Lb8/u;

    move-result-object v0

    iput-object v0, p0, LD1/a0$c;->m:Lb8/u;

    .line 49
    invoke-static {}, LD1/a0;->f()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    new-array v2, v4, [Ljava/lang/String;

    invoke-static {v0, v2}, La8/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    .line 50
    invoke-static {v0}, Lb8/u;->B([Ljava/lang/Object;)Lb8/u;

    move-result-object v0

    iput-object v0, p0, LD1/a0$c;->n:Lb8/u;

    .line 51
    invoke-static {}, LD1/a0;->g()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->o:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->o:I

    .line 52
    invoke-static {}, LD1/a0;->h()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    new-array v2, v4, [Ljava/lang/String;

    invoke-static {v0, v2}, La8/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    .line 53
    invoke-static {v0}, LD1/a0$c;->K([Ljava/lang/String;)Lb8/u;

    move-result-object v0

    iput-object v0, p0, LD1/a0$c;->p:Lb8/u;

    .line 54
    invoke-static {}, LD1/a0;->i()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->q:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->q:I

    .line 55
    invoke-static {}, LD1/a0;->j()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->r:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->r:I

    .line 56
    invoke-static {}, LD1/a0;->k()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->s:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->s:I

    .line 57
    invoke-static {}, LD1/a0;->l()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    new-array v2, v4, [Ljava/lang/String;

    invoke-static {v0, v2}, La8/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    .line 58
    invoke-static {v0}, Lb8/u;->B([Ljava/lang/Object;)Lb8/u;

    move-result-object v0

    iput-object v0, p0, LD1/a0$c;->t:Lb8/u;

    .line 59
    invoke-static {p1}, LD1/a0$c;->I(Landroid/os/Bundle;)LD1/a0$b;

    move-result-object v0

    iput-object v0, p0, LD1/a0$c;->u:LD1/a0$b;

    .line 60
    invoke-static {}, LD1/a0;->n()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    new-array v2, v4, [Ljava/lang/String;

    invoke-static {v0, v2}, La8/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    .line 61
    invoke-static {v0}, LD1/a0$c;->K([Ljava/lang/String;)Lb8/u;

    move-result-object v0

    iput-object v0, p0, LD1/a0$c;->v:Lb8/u;

    .line 62
    invoke-static {}, LD1/a0;->o()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->w:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->w:I

    .line 63
    iget-object v0, p0, LD1/a0$c;->v:Lb8/u;

    .line 64
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    iget v0, p0, LD1/a0$c;->w:I

    if-nez v0, :cond_1

    .line 65
    invoke-static {}, LD1/a0;->p()Ljava/lang/String;

    move-result-object v0

    iget-boolean v2, v1, LD1/a0;->x:Z

    .line 66
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    move v3, v4

    :goto_1
    iput-boolean v3, p0, LD1/a0$c;->x:Z

    .line 67
    invoke-static {}, LD1/a0;->q()Ljava/lang/String;

    move-result-object v0

    iget v2, v1, LD1/a0;->y:I

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LD1/a0$c;->y:I

    .line 68
    invoke-static {}, LD1/a0;->r()Ljava/lang/String;

    move-result-object v0

    iget-boolean v2, v1, LD1/a0;->z:Z

    .line 69
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, LD1/a0$c;->z:Z

    .line 70
    invoke-static {}, LD1/a0;->s()Ljava/lang/String;

    move-result-object v0

    iget-boolean v2, v1, LD1/a0;->A:Z

    .line 71
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, LD1/a0$c;->A:Z

    .line 72
    invoke-static {}, LD1/a0;->t()Ljava/lang/String;

    move-result-object v0

    iget-boolean v2, v1, LD1/a0;->B:Z

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, LD1/a0$c;->B:Z

    .line 73
    invoke-static {}, LD1/a0;->u()Ljava/lang/String;

    move-result-object v0

    iget-boolean v1, v1, LD1/a0;->C:Z

    .line 74
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, LD1/a0$c;->C:Z

    .line 75
    invoke-static {}, LD1/a0;->v()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_2

    .line 76
    invoke-static {}, Lb8/u;->F()Lb8/u;

    move-result-object v0

    goto :goto_2

    .line 77
    :cond_2
    new-instance v1, LD1/b0;

    invoke-direct {v1}, LD1/b0;-><init>()V

    invoke-static {v1, v0}, LG1/h;->d(La8/e;Ljava/util/List;)Lb8/u;

    move-result-object v0

    .line 78
    :goto_2
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, LD1/a0$c;->D:Ljava/util/HashMap;

    move v1, v4

    .line 79
    :goto_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_3

    .line 80
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD1/Y;

    .line 81
    iget-object v3, p0, LD1/a0$c;->D:Ljava/util/HashMap;

    iget-object v5, v2, LD1/Y;->a:LD1/X;

    invoke-virtual {v3, v5, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    .line 82
    :cond_3
    invoke-static {}, LD1/a0;->w()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    move-result-object p1

    new-array v0, v4, [I

    invoke-static {p1, v0}, La8/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [I

    .line 83
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LD1/a0$c;->E:Ljava/util/HashSet;

    .line 84
    array-length v0, p1

    :goto_4
    if-ge v4, v0, :cond_4

    aget v1, p1, v4

    .line 85
    iget-object v2, p0, LD1/a0$c;->E:Ljava/util/HashSet;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_4

    :cond_4
    return-void
.end method

.method static synthetic A(LD1/a0$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/a0$c;->A:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic B(LD1/a0$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/a0$c;->B:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic C(LD1/a0$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/a0$c;->C:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic D(LD1/a0$c;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/a0$c;->D:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic E(LD1/a0$c;)Ljava/util/HashSet;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/a0$c;->E:Ljava/util/HashSet;

    .line 2
    .line 3
    return-object p0
.end method

.method private static I(Landroid/os/Bundle;)LD1/a0$b;
    .locals 4

    .line 1
    invoke-static {}, LD1/a0;->y()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {v0}, LD1/a0$b;->a(Landroid/os/Bundle;)LD1/a0$b;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance v0, LD1/a0$b$a;

    .line 17
    .line 18
    invoke-direct {v0}, LD1/a0$b$a;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {}, LD1/a0;->B()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sget-object v2, LD1/a0$b;->d:LD1/a0$b;

    .line 26
    .line 27
    iget v3, v2, LD1/a0$b;->a:I

    .line 28
    .line 29
    invoke-virtual {p0, v1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-virtual {v0, v1}, LD1/a0$b$a;->e(I)LD1/a0$b$a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {}, LD1/a0;->A()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-boolean v3, v2, LD1/a0$b;->b:Z

    .line 42
    .line 43
    invoke-virtual {p0, v1, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-virtual {v0, v1}, LD1/a0$b$a;->f(Z)LD1/a0$b$a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {}, LD1/a0;->z()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iget-boolean v2, v2, LD1/a0$b;->c:Z

    .line 56
    .line 57
    invoke-virtual {p0, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    invoke-virtual {v0, p0}, LD1/a0$b$a;->g(Z)LD1/a0$b$a;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p0}, LD1/a0$b$a;->d()LD1/a0$b;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method private J(LD1/a0;)V
    .locals 2

    .line 1
    iget v0, p1, LD1/a0;->a:I

    .line 2
    .line 3
    iput v0, p0, LD1/a0$c;->a:I

    .line 4
    .line 5
    iget v0, p1, LD1/a0;->b:I

    .line 6
    .line 7
    iput v0, p0, LD1/a0$c;->b:I

    .line 8
    .line 9
    iget v0, p1, LD1/a0;->c:I

    .line 10
    .line 11
    iput v0, p0, LD1/a0$c;->c:I

    .line 12
    .line 13
    iget v0, p1, LD1/a0;->d:I

    .line 14
    .line 15
    iput v0, p0, LD1/a0$c;->d:I

    .line 16
    .line 17
    iget v0, p1, LD1/a0;->e:I

    .line 18
    .line 19
    iput v0, p0, LD1/a0$c;->e:I

    .line 20
    .line 21
    iget v0, p1, LD1/a0;->f:I

    .line 22
    .line 23
    iput v0, p0, LD1/a0$c;->f:I

    .line 24
    .line 25
    iget v0, p1, LD1/a0;->g:I

    .line 26
    .line 27
    iput v0, p0, LD1/a0$c;->g:I

    .line 28
    .line 29
    iget v0, p1, LD1/a0;->h:I

    .line 30
    .line 31
    iput v0, p0, LD1/a0$c;->h:I

    .line 32
    .line 33
    iget v0, p1, LD1/a0;->i:I

    .line 34
    .line 35
    iput v0, p0, LD1/a0$c;->i:I

    .line 36
    .line 37
    iget v0, p1, LD1/a0;->j:I

    .line 38
    .line 39
    iput v0, p0, LD1/a0$c;->j:I

    .line 40
    .line 41
    iget-boolean v0, p1, LD1/a0;->k:Z

    .line 42
    .line 43
    iput-boolean v0, p0, LD1/a0$c;->k:Z

    .line 44
    .line 45
    iget-boolean v0, p1, LD1/a0;->l:Z

    .line 46
    .line 47
    iput-boolean v0, p0, LD1/a0$c;->l:Z

    .line 48
    .line 49
    iget-object v0, p1, LD1/a0;->m:Lb8/u;

    .line 50
    .line 51
    iput-object v0, p0, LD1/a0$c;->m:Lb8/u;

    .line 52
    .line 53
    iget-object v0, p1, LD1/a0;->n:Lb8/u;

    .line 54
    .line 55
    iput-object v0, p0, LD1/a0$c;->n:Lb8/u;

    .line 56
    .line 57
    iget v0, p1, LD1/a0;->o:I

    .line 58
    .line 59
    iput v0, p0, LD1/a0$c;->o:I

    .line 60
    .line 61
    iget-object v0, p1, LD1/a0;->p:Lb8/u;

    .line 62
    .line 63
    iput-object v0, p0, LD1/a0$c;->p:Lb8/u;

    .line 64
    .line 65
    iget v0, p1, LD1/a0;->q:I

    .line 66
    .line 67
    iput v0, p0, LD1/a0$c;->q:I

    .line 68
    .line 69
    iget v0, p1, LD1/a0;->r:I

    .line 70
    .line 71
    iput v0, p0, LD1/a0$c;->r:I

    .line 72
    .line 73
    iget v0, p1, LD1/a0;->s:I

    .line 74
    .line 75
    iput v0, p0, LD1/a0$c;->s:I

    .line 76
    .line 77
    iget-object v0, p1, LD1/a0;->t:Lb8/u;

    .line 78
    .line 79
    iput-object v0, p0, LD1/a0$c;->t:Lb8/u;

    .line 80
    .line 81
    iget-object v0, p1, LD1/a0;->u:LD1/a0$b;

    .line 82
    .line 83
    iput-object v0, p0, LD1/a0$c;->u:LD1/a0$b;

    .line 84
    .line 85
    iget-object v0, p1, LD1/a0;->v:Lb8/u;

    .line 86
    .line 87
    iput-object v0, p0, LD1/a0$c;->v:Lb8/u;

    .line 88
    .line 89
    iget v0, p1, LD1/a0;->w:I

    .line 90
    .line 91
    iput v0, p0, LD1/a0$c;->w:I

    .line 92
    .line 93
    iget-boolean v0, p1, LD1/a0;->x:Z

    .line 94
    .line 95
    iput-boolean v0, p0, LD1/a0$c;->x:Z

    .line 96
    .line 97
    iget v0, p1, LD1/a0;->y:I

    .line 98
    .line 99
    iput v0, p0, LD1/a0$c;->y:I

    .line 100
    .line 101
    iget-boolean v0, p1, LD1/a0;->z:Z

    .line 102
    .line 103
    iput-boolean v0, p0, LD1/a0$c;->z:Z

    .line 104
    .line 105
    iget-boolean v0, p1, LD1/a0;->A:Z

    .line 106
    .line 107
    iput-boolean v0, p0, LD1/a0$c;->A:Z

    .line 108
    .line 109
    iget-boolean v0, p1, LD1/a0;->B:Z

    .line 110
    .line 111
    iput-boolean v0, p0, LD1/a0$c;->B:Z

    .line 112
    .line 113
    iget-boolean v0, p1, LD1/a0;->C:Z

    .line 114
    .line 115
    iput-boolean v0, p0, LD1/a0$c;->C:Z

    .line 116
    .line 117
    new-instance v0, Ljava/util/HashSet;

    .line 118
    .line 119
    iget-object v1, p1, LD1/a0;->E:Lb8/w;

    .line 120
    .line 121
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 122
    .line 123
    .line 124
    iput-object v0, p0, LD1/a0$c;->E:Ljava/util/HashSet;

    .line 125
    .line 126
    new-instance v0, Ljava/util/HashMap;

    .line 127
    .line 128
    iget-object p1, p1, LD1/a0;->D:Lb8/v;

    .line 129
    .line 130
    invoke-direct {v0, p1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 131
    .line 132
    .line 133
    iput-object v0, p0, LD1/a0$c;->D:Ljava/util/HashMap;

    .line 134
    .line 135
    return-void
.end method

.method private static K([Ljava/lang/String;)Lb8/u;
    .locals 4

    .line 1
    invoke-static {}, Lb8/u;->s()Lb8/u$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, [Ljava/lang/String;

    .line 10
    .line 11
    array-length v1, p0

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_0

    .line 14
    .line 15
    aget-object v3, p0, v2

    .line 16
    .line 17
    invoke-static {v3}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v3}, LG1/Y;->X0(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v0, v3}, Lb8/u$a;->h(Ljava/lang/Object;)Lb8/u$a;

    .line 28
    .line 29
    .line 30
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v0}, Lb8/u$a;->k()Lb8/u;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method static synthetic a(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->a:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic b(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->b:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic c(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->c:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic d(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->d:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic e(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->e:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic f(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->f:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic g(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->g:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic h(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->h:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic i(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->i:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic j(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->j:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic k(LD1/a0$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/a0$c;->k:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic l(LD1/a0$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/a0$c;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic m(LD1/a0$c;)Lb8/u;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/a0$c;->m:Lb8/u;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic n(LD1/a0$c;)Lb8/u;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/a0$c;->n:Lb8/u;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic o(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->o:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic p(LD1/a0$c;)Lb8/u;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/a0$c;->p:Lb8/u;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic q(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->q:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic r(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->r:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic s(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->s:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic t(LD1/a0$c;)Lb8/u;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/a0$c;->t:Lb8/u;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic u(LD1/a0$c;)LD1/a0$b;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/a0$c;->u:LD1/a0$b;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic v(LD1/a0$c;)Lb8/u;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/a0$c;->v:Lb8/u;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic w(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->w:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic x(LD1/a0$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/a0$c;->x:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic y(LD1/a0$c;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/a0$c;->y:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic z(LD1/a0$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/a0$c;->z:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public F(LD1/Y;)LD1/a0$c;
    .locals 2

    .line 1
    iget-object v0, p0, LD1/a0$c;->D:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object v1, p1, LD1/Y;->a:LD1/X;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public G()LD1/a0;
    .locals 1

    .line 1
    new-instance v0, LD1/a0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LD1/a0;-><init>(LD1/a0$c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public H()LD1/a0$c;
    .locals 1

    .line 1
    iget-object v0, p0, LD1/a0$c;->D:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method protected L(LD1/a0;)LD1/a0$c;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LD1/a0$c;->J(LD1/a0;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public M(Ljava/util/Set;)LD1/a0$c;
    .locals 1

    .line 1
    iget-object v0, p0, LD1/a0$c;->E:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD1/a0$c;->E:Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public N(IZ)LD1/a0$c;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, LD1/a0$c;->E:Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    iget-object p2, p0, LD1/a0$c;->E:Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    return-object p0
.end method
