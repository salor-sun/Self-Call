.class public final synthetic LB/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Ljava/util/List;

.field public final synthetic r:LB/x;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;LB/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/w;->q:Ljava/util/List;

    iput-object p2, p0, LB/w;->r:LB/x;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LB/w;->q:Ljava/util/List;

    iget-object v1, p0, LB/w;->r:LB/x;

    check-cast p1, Landroidx/compose/ui/layout/m$a;

    invoke-static {v0, v1, p1}, LB/x;->a(Ljava/util/List;LB/x;Landroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p1

    return-object p1
.end method
