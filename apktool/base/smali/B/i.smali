.class public final synthetic LB/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Ly0/d;


# direct methods
.method public synthetic constructor <init>(Ly0/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/i;->q:Ly0/d;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LB/i;->q:Ly0/d;

    invoke-static {v0}, LB/o;->c(Ly0/d;)Ly0/d;

    move-result-object v0

    return-object v0
.end method
