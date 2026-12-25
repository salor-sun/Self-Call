.class public final synthetic Lzc/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/o;


# instance fields
.field public final synthetic q:Lzc/e;


# direct methods
.method public synthetic constructor <init>(Lzc/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lzc/b;->q:Lzc/e;

    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lzc/b;->q:Lzc/e;

    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    const/4 p1, 0x0

    invoke-static {v0, p1, p2, p3}, Lzc/e;->b(Lzc/e;LFc/a;Ljava/lang/Object;Ljava/lang/Object;)Lab/o;

    move-result-object p1

    return-object p1
.end method
