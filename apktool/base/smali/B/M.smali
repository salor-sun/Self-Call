.class public final synthetic LB/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LB/P;

.field public final synthetic r:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(LB/P;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/M;->q:LB/P;

    iput-object p2, p0, LB/M;->r:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LB/M;->q:LB/P;

    iget-object v1, p0, LB/M;->r:Lkotlin/jvm/functions/Function1;

    check-cast p1, LG/Y;

    invoke-static {v0, v1, p1}, LB/P;->g(LB/P;Lkotlin/jvm/functions/Function1;LG/Y;)LG/X;

    move-result-object p1

    return-object p1
.end method
