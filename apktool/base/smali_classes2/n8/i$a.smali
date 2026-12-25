.class Ln8/i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk8/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln8/i;->f(Lk8/p;)Lk8/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic q:Lk8/p;


# direct methods
.method constructor <init>(Lk8/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln8/i$a;->q:Lk8/p;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public c(Lk8/d;Lr8/a;)Lk8/q;
    .locals 2

    .line 1
    invoke-virtual {p2}, Lr8/a;->c()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-class v0, Ljava/lang/Object;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-ne p2, v0, :cond_0

    .line 9
    .line 10
    new-instance p2, Ln8/i;

    .line 11
    .line 12
    iget-object v0, p0, Ln8/i$a;->q:Lk8/p;

    .line 13
    .line 14
    invoke-direct {p2, p1, v0, v1}, Ln8/i;-><init>(Lk8/d;Lk8/p;Ln8/i$a;)V

    .line 15
    .line 16
    .line 17
    return-object p2

    .line 18
    :cond_0
    return-object v1
.end method
