.class public final synthetic Lp6/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lp6/s;


# direct methods
.method public synthetic constructor <init>(Lp6/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp6/q;->q:Lp6/s;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lp6/q;->q:Lp6/s;

    invoke-static {v0}, Lp6/s;->z(Lp6/s;)Lp6/d$b;

    move-result-object v0

    return-object v0
.end method
