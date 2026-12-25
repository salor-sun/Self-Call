.class public Lv9/n;
.super Lcom/bumptech/glide/l;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/bumptech/glide/c;LS3/j;LS3/p;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/bumptech/glide/l;-><init>(Lcom/bumptech/glide/c;LS3/j;LS3/p;Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public D(Ljava/lang/Class;)Lv9/m;
    .locals 3

    .line 1
    new-instance v0, Lv9/m;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/bumptech/glide/l;->q:Lcom/bumptech/glide/c;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/bumptech/glide/l;->r:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1, v2}, Lv9/m;-><init>(Lcom/bumptech/glide/c;Lcom/bumptech/glide/l;Ljava/lang/Class;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public E()Lv9/m;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/bumptech/glide/l;->l()Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lv9/m;

    .line 6
    .line 7
    return-object v0
.end method

.method public F()Lv9/m;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/bumptech/glide/l;->n()Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lv9/m;

    .line 6
    .line 7
    return-object v0
.end method

.method public G()Lv9/m;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/bumptech/glide/l;->o()Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lv9/m;

    .line 6
    .line 7
    return-object v0
.end method

.method public H(Ljava/lang/Object;)Lv9/m;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/bumptech/glide/l;->u(Ljava/lang/Object;)Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lv9/m;

    .line 6
    .line 7
    return-object p1
.end method

.method public bridge synthetic i(Ljava/lang/Class;)Lcom/bumptech/glide/k;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lv9/n;->D(Ljava/lang/Class;)Lv9/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic l()Lcom/bumptech/glide/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv9/n;->E()Lv9/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic n()Lcom/bumptech/glide/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv9/n;->F()Lv9/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o()Lcom/bumptech/glide/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv9/n;->G()Lv9/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic u(Ljava/lang/Object;)Lcom/bumptech/glide/k;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lv9/n;->H(Ljava/lang/Object;)Lv9/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected z(LV3/f;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lv9/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Lcom/bumptech/glide/l;->z(LV3/f;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Lv9/l;

    .line 10
    .line 11
    invoke-direct {v0}, Lv9/l;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lv9/l;->n0(LV3/a;)Lv9/l;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-super {p0, p1}, Lcom/bumptech/glide/l;->z(LV3/f;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
