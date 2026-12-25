.class public Lk5/b;
.super Lk5/a;
.source "SourceFile"


# direct methods
.method private constructor <init>(Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/l0;Lq5/d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lk5/a;-><init>(Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/l0;Lq5/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static H(Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/l0;Lq5/d;)Lt4/c;
    .locals 1

    .line 1
    invoke-static {}, Lv5/b;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "CloseableProducerToDataSourceAdapter#create"

    .line 8
    .line 9
    invoke-static {v0}, Lv5/b;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    new-instance v0, Lk5/b;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1, p2}, Lk5/b;-><init>(Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/l0;Lq5/d;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lv5/b;->d()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-static {}, Lv5/b;->b()V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-object v0
.end method


# virtual methods
.method protected bridge synthetic F(Ljava/lang/Object;ILcom/facebook/imagepipeline/producers/e0;)V
    .locals 0

    .line 1
    check-cast p1, Ln4/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lk5/b;->J(Ln4/a;ILcom/facebook/imagepipeline/producers/e0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected G(Ln4/a;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ln4/a;->E(Ln4/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public I()Ln4/a;
    .locals 1

    .line 1
    invoke-super {p0}, Lt4/a;->a()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ln4/a;

    .line 6
    .line 7
    invoke-static {v0}, Ln4/a;->u(Ln4/a;)Ln4/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method protected J(Ln4/a;ILcom/facebook/imagepipeline/producers/e0;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ln4/a;->u(Ln4/a;)Ln4/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-super {p0, p1, p2, p3}, Lk5/a;->F(Ljava/lang/Object;ILcom/facebook/imagepipeline/producers/e0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic a()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk5/b;->I()Ln4/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected bridge synthetic h(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ln4/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lk5/b;->G(Ln4/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
