.class Lub/q$a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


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
    iput-object p1, p0, Lub/q$a$b;->r:Lub/q$a;

    .line 2
    .line 3
    iput-object p2, p0, Lub/q$a$b;->q:Lub/q;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LQb/f;)Ljava/util/Collection;
    .locals 1

    .line 1
    iget-object v0, p0, Lub/q$a$b;->r:Lub/q$a;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lub/q$a;->j(Lub/q$a;LQb/f;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQb/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lub/q$a$b;->a(LQb/f;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
