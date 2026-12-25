.class public abstract LQ/X;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:J

.field private b:LQ/X;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LQ/X;->a:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public abstract c(LQ/X;)V
.end method

.method public abstract d(J)LQ/X;
.end method

.method public final e()LQ/X;
    .locals 1

    .line 1
    iget-object v0, p0, LQ/X;->b:LQ/X;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()J
    .locals 2

    .line 1
    iget-wide v0, p0, LQ/X;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final g(LQ/X;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ/X;->b:LQ/X;

    .line 2
    .line 3
    return-void
.end method

.method public final h(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LQ/X;->a:J

    .line 2
    .line 3
    return-void
.end method
