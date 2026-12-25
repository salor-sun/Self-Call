.class public final synthetic LN9/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LN9/n;


# direct methods
.method public synthetic constructor <init>(LN9/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN9/m;->q:LN9/n;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LN9/m;->q:LN9/n;

    invoke-static {v0}, LN9/n;->a(LN9/n;)Landroid/os/Bundle;

    move-result-object v0

    return-object v0
.end method
