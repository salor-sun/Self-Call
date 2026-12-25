.class public final synthetic Le7/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh7/b$a;


# instance fields
.field public final synthetic a:Le7/c;

.field public final synthetic b:LY6/o;

.field public final synthetic c:LY6/i;


# direct methods
.method public synthetic constructor <init>(Le7/c;LY6/o;LY6/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le7/b;->a:Le7/c;

    iput-object p2, p0, Le7/b;->b:LY6/o;

    iput-object p3, p0, Le7/b;->c:LY6/i;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Le7/b;->a:Le7/c;

    iget-object v1, p0, Le7/b;->b:LY6/o;

    iget-object v2, p0, Le7/b;->c:LY6/i;

    invoke-static {v0, v1, v2}, Le7/c;->b(Le7/c;LY6/o;LY6/i;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
