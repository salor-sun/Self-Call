.class final LUb/o$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUb/o;->q(Lrb/b;Ljava/util/Queue;LUb/n;)Ljava/util/Collection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic q:LUb/n;

.field final synthetic r:Lrb/b;


# direct methods
.method constructor <init>(LUb/n;Lrb/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUb/o$g;->q:LUb/n;

    .line 2
    .line 3
    iput-object p2, p0, LUb/o$g;->r:Lrb/b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lrb/b;)LMa/D;
    .locals 2

    .line 1
    iget-object v0, p0, LUb/o$g;->q:LUb/n;

    .line 2
    .line 3
    iget-object v1, p0, LUb/o$g;->r:Lrb/b;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, LUb/n;->b(Lrb/b;Lrb/b;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lrb/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LUb/o$g;->a(Lrb/b;)LMa/D;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
