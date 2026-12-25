.class public final synthetic LN8/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx3/z;


# instance fields
.field public final synthetic a:LN8/f;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:LN8/v;


# direct methods
.method public synthetic constructor <init>(LN8/f;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN8/t;->a:LN8/f;

    iput-object p2, p0, LN8/t;->b:Ljava/util/List;

    iput-object p3, p0, LN8/t;->c:Ljava/lang/String;

    iput-object p4, p0, LN8/t;->d:Ljava/util/List;

    iput-object p5, p0, LN8/t;->e:LN8/v;

    return-void
.end method


# virtual methods
.method public final a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/k;)V
    .locals 7

    .line 1
    iget-object v0, p0, LN8/t;->a:LN8/f;

    iget-object v1, p0, LN8/t;->b:Ljava/util/List;

    iget-object v2, p0, LN8/t;->c:Ljava/lang/String;

    iget-object v3, p0, LN8/t;->d:Ljava/util/List;

    iget-object v4, p0, LN8/t;->e:LN8/v;

    move-object v5, p1

    move-object v6, p2

    invoke-static/range {v0 .. v6}, LN8/v;->a(LN8/f;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/k;)V

    return-void
.end method
