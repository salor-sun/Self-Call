.class public final LG/s$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/u1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final q:LG/s$b;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(LG/s$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG/s$a;->q:LG/s$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public final b()LG/s$b;
    .locals 1

    .line 1
    iget-object v0, p0, LG/s$a;->q:LG/s$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()V
    .locals 1

    .line 1
    iget-object v0, p0, LG/s$a;->q:LG/s$b;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/s$b;->w()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    iget-object v0, p0, LG/s$a;->q:LG/s$b;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/s$b;->w()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
