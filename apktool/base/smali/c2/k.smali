.class public final synthetic Lc2/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc2/n$i$a;


# instance fields
.field public final synthetic a:Lc2/n$e;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lc2/n$e;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc2/k;->a:Lc2/n$e;

    iput-object p2, p0, Lc2/k;->b:Ljava/lang/String;

    iput-object p3, p0, Lc2/k;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(ILD1/X;[I)Ljava/util/List;
    .locals 6

    .line 1
    iget-object v0, p0, Lc2/k;->a:Lc2/n$e;

    iget-object v1, p0, Lc2/k;->b:Ljava/lang/String;

    iget-object v2, p0, Lc2/k;->c:Ljava/lang/String;

    move v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-static/range {v0 .. v5}, Lc2/n;->w(Lc2/n$e;Ljava/lang/String;Ljava/lang/String;ILD1/X;[I)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
