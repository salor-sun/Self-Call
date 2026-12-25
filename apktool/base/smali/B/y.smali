.class public final synthetic LB/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lbb/z;

.field public final synthetic r:Ly0/d$d;

.field public final synthetic s:Ly0/H0;


# direct methods
.method public synthetic constructor <init>(Lbb/z;Ly0/d$d;Ly0/H0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/y;->q:Lbb/z;

    iput-object p2, p0, LB/y;->r:Ly0/d$d;

    iput-object p3, p0, LB/y;->s:Ly0/H0;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LB/y;->q:Lbb/z;

    iget-object v1, p0, LB/y;->r:Ly0/d$d;

    iget-object v2, p0, LB/y;->s:Ly0/H0;

    check-cast p1, Ly0/d$d;

    invoke-static {v0, v1, v2, p1}, LB/z;->a(Lbb/z;Ly0/d$d;Ly0/H0;Ly0/d$d;)Ly0/d$d;

    move-result-object p1

    return-object p1
.end method
