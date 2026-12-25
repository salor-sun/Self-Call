.class public final synthetic Lf3/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lf3/g;


# direct methods
.method public synthetic constructor <init>(Lf3/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf3/f;->q:Lf3/g;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lf3/f;->q:Lf3/g;

    invoke-static {v0}, Lf3/g;->b(Lf3/g;)Lf3/k;

    move-result-object v0

    return-object v0
.end method
