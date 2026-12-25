.class abstract Lb4/g$H;
.super Lb4/g$K;
.source "SourceFile"

# interfaces
.implements Lb4/g$J;
.implements Lb4/g$G;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x408
    name = "H"
.end annotation


# instance fields
.field i:Ljava/util/List;

.field j:Ljava/util/Set;

.field k:Ljava/lang/String;

.field l:Ljava/util/Set;

.field m:Ljava/util/Set;

.field n:Ljava/util/Set;


# direct methods
.method constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lb4/g$K;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lb4/g$H;->i:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lb4/g$H;->j:Ljava/util/Set;

    .line 13
    .line 14
    iput-object v0, p0, Lb4/g$H;->k:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v0, p0, Lb4/g$H;->l:Ljava/util/Set;

    .line 17
    .line 18
    iput-object v0, p0, Lb4/g$H;->m:Ljava/util/Set;

    .line 19
    .line 20
    iput-object v0, p0, Lb4/g$H;->n:Ljava/util/Set;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public a()Ljava/util/Set;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/g$H;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(Ljava/util/Set;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb4/g$H;->n:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method

.method public e()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/g$H;->i:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Ljava/util/Set;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb4/g$H;->j:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method

.method public g()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/g$H;->j:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ljava/util/Set;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb4/g$H;->l:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method

.method public i(Ljava/util/Set;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb4/g$H;->m:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method

.method public j(Lb4/g$N;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/g$H;->i:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb4/g$H;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public m()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/g$H;->m:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/g$H;->n:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method
