.class public final synthetic Lc2/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc2/n$i$a;


# instance fields
.field public final synthetic a:Lc2/n;

.field public final synthetic b:Lc2/n$e;

.field public final synthetic c:Z

.field public final synthetic d:[I


# direct methods
.method public synthetic constructor <init>(Lc2/n;Lc2/n$e;Z[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc2/i;->a:Lc2/n;

    iput-object p2, p0, Lc2/i;->b:Lc2/n$e;

    iput-boolean p3, p0, Lc2/i;->c:Z

    iput-object p4, p0, Lc2/i;->d:[I

    return-void
.end method


# virtual methods
.method public final a(ILD1/X;[I)Ljava/util/List;
    .locals 7

    .line 1
    iget-object v0, p0, Lc2/i;->a:Lc2/n;

    iget-object v1, p0, Lc2/i;->b:Lc2/n$e;

    iget-boolean v2, p0, Lc2/i;->c:Z

    iget-object v3, p0, Lc2/i;->d:[I

    move v4, p1

    move-object v5, p2

    move-object v6, p3

    invoke-static/range {v0 .. v6}, Lc2/n;->r(Lc2/n;Lc2/n$e;Z[IILD1/X;[I)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
