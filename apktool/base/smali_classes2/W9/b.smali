.class public final synthetic LW9/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LW9/c;


# direct methods
.method public synthetic constructor <init>(LW9/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW9/b;->q:LW9/c;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LW9/b;->q:LW9/c;

    invoke-static {v0}, LW9/c;->b(LW9/c;)LS9/b;

    move-result-object v0

    return-object v0
.end method
