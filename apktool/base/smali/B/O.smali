.class public final synthetic LB/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LB/X;


# instance fields
.field public final synthetic a:LB/P;

.field public final synthetic b:Ly0/d$d;


# direct methods
.method public synthetic constructor <init>(LB/P;Ly0/d$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/O;->a:LB/P;

    iput-object p2, p0, LB/O;->b:Ly0/d$d;

    return-void
.end method


# virtual methods
.method public final a(LB/V;)LB/U;
    .locals 2

    .line 1
    iget-object v0, p0, LB/O;->a:LB/P;

    iget-object v1, p0, LB/O;->b:Ly0/d$d;

    invoke-static {v0, v1, p1}, LB/P;->c(LB/P;Ly0/d$d;LB/V;)LB/U;

    move-result-object p1

    return-object p1
.end method
