.class public final synthetic LB/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LB/P;

.field public final synthetic r:Ly0/d$d;

.field public final synthetic s:LB/v;


# direct methods
.method public synthetic constructor <init>(LB/P;Ly0/d$d;LB/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/I;->q:LB/P;

    iput-object p2, p0, LB/I;->r:Ly0/d$d;

    iput-object p3, p0, LB/I;->s:LB/v;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LB/I;->q:LB/P;

    iget-object v1, p0, LB/I;->r:Ly0/d$d;

    iget-object v2, p0, LB/I;->s:LB/v;

    check-cast p1, LB/z;

    invoke-static {v0, v1, v2, p1}, LB/P;->e(LB/P;Ly0/d$d;LB/v;LB/z;)LMa/D;

    move-result-object p1

    return-object p1
.end method
