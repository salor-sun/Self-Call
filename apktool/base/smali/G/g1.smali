.class public final synthetic LG/g1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LG/Q;

.field public final synthetic r:Lq/P;


# direct methods
.method public synthetic constructor <init>(LG/Q;Lq/P;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/g1;->q:LG/Q;

    iput-object p2, p0, LG/g1;->r:Lq/P;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LG/g1;->q:LG/Q;

    iget-object v1, p0, LG/g1;->r:Lq/P;

    invoke-static {v0, v1, p1}, LG/j1;->A(LG/Q;Lq/P;Ljava/lang/Object;)LMa/D;

    move-result-object p1

    return-object p1
.end method
