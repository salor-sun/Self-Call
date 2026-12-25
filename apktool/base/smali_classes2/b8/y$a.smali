.class Lb8/y$a;
.super Lb8/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb8/y;->g(Ljava/util/Iterator;La8/m;)Lb8/Y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic s:Ljava/util/Iterator;

.field final synthetic t:La8/m;


# direct methods
.method constructor <init>(Ljava/util/Iterator;La8/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb8/y$a;->s:Ljava/util/Iterator;

    .line 2
    .line 3
    iput-object p2, p0, Lb8/y$a;->t:La8/m;

    .line 4
    .line 5
    invoke-direct {p0}, Lb8/b;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method protected a()Ljava/lang/Object;
    .locals 2

    .line 1
    :cond_0
    iget-object v0, p0, Lb8/y$a;->s:Ljava/util/Iterator;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lb8/y$a;->s:Ljava/util/Iterator;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lb8/y$a;->t:La8/m;

    .line 16
    .line 17
    invoke-interface {v1, v0}, La8/m;->apply(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_1
    invoke-virtual {p0}, Lb8/b;->b()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method
