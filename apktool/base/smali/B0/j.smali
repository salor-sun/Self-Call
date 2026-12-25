.class public final synthetic LB0/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LB0/k;

.field public final synthetic r:LB0/E;


# direct methods
.method public synthetic constructor <init>(LB0/k;LB0/E;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB0/j;->q:LB0/k;

    iput-object p2, p0, LB0/j;->r:LB0/E;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LB0/j;->q:LB0/k;

    iget-object v1, p0, LB0/j;->r:LB0/E;

    check-cast p1, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v1, p1}, LB0/k;->c(LB0/k;LB0/E;Lkotlin/jvm/functions/Function1;)LB0/H;

    move-result-object p1

    return-object p1
.end method
