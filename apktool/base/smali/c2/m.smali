.class public final synthetic Lc2/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La8/m;


# instance fields
.field public final synthetic q:Lc2/n;

.field public final synthetic r:Lc2/n$e;


# direct methods
.method public synthetic constructor <init>(Lc2/n;Lc2/n$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc2/m;->q:Lc2/n;

    iput-object p2, p0, Lc2/m;->r:Lc2/n$e;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lc2/m;->q:Lc2/n;

    iget-object v1, p0, Lc2/m;->r:Lc2/n$e;

    check-cast p1, LD1/v;

    invoke-static {v0, v1, p1}, Lc2/n;->t(Lc2/n;Lc2/n$e;LD1/v;)Z

    move-result p1

    return p1
.end method
