.class public final synthetic LW2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LW2/i;


# direct methods
.method public synthetic constructor <init>(LW2/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW2/g;->q:LW2/i;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LW2/g;->q:LW2/i;

    invoke-static {v0}, LW2/h$a;->a(LW2/i;)LMa/D;

    move-result-object v0

    return-object v0
.end method
