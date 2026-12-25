.class public final synthetic Lc2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc2/n$i$a;


# instance fields
.field public final synthetic a:Lc2/n$e;


# direct methods
.method public synthetic constructor <init>(Lc2/n$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc2/e;->a:Lc2/n$e;

    return-void
.end method


# virtual methods
.method public final a(ILD1/X;[I)Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lc2/e;->a:Lc2/n$e;

    invoke-static {v0, p1, p2, p3}, Lc2/n;->s(Lc2/n$e;ILD1/X;[I)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
