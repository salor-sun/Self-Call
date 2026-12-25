.class public final synthetic LG/e1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LG/j1;


# direct methods
.method public synthetic constructor <init>(LG/j1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/e1;->q:LG/j1;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LG/e1;->q:LG/j1;

    invoke-static {v0}, LG/j1;->z(LG/j1;)LMa/D;

    move-result-object v0

    return-object v0
.end method
