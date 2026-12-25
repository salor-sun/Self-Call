.class Lub/q$a$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lub/q$a;-><init>(Lub/q;Lhc/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic q:Lub/q;

.field final synthetic r:Lub/q$a;


# direct methods
.method constructor <init>(Lub/q$a;Lub/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lub/q$a$c;->r:Lub/q$a;

    .line 2
    .line 3
    iput-object p2, p0, Lub/q$a$c;->q:Lub/q;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/util/Collection;
    .locals 1

    .line 1
    iget-object v0, p0, Lub/q$a$c;->r:Lub/q$a;

    .line 2
    .line 3
    invoke-static {v0}, Lub/q$a;->k(Lub/q$a;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lub/q$a$c;->a()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
