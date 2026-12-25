.class public final synthetic Ln9/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Ln9/e;


# direct methods
.method public synthetic constructor <init>(Ln9/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln9/c;->q:Ln9/e;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ln9/c;->q:Ln9/e;

    invoke-static {v0}, Ln9/e;->n(Ln9/e;)Le6/a;

    move-result-object v0

    return-object v0
.end method
