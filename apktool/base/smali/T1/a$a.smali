.class LT1/a$a;
.super LT1/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT1/a;->z()LT1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic v:LT1/a;


# direct methods
.method constructor <init>(LT1/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT1/a$a;->v:LT1/a;

    .line 2
    .line 3
    invoke-direct {p0}, LT1/d;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public x()V
    .locals 1

    .line 1
    iget-object v0, p0, LT1/a$a;->v:LT1/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, LT1/a;->y(LT1/a;LK1/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
