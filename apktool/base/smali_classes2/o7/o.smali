.class final Lo7/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA7/b;


# instance fields
.field final synthetic a:LA7/g;

.field final synthetic b:Lo7/p;


# direct methods
.method constructor <init>(Lo7/p;LA7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo7/o;->b:Lo7/p;

    .line 2
    .line 3
    iput-object p2, p0, Lo7/o;->a:LA7/g;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LA7/f;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lo7/o;->b:Lo7/p;

    .line 2
    .line 3
    invoke-static {p1}, Lo7/p;->a(Lo7/p;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lo7/o;->a:LA7/g;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method
