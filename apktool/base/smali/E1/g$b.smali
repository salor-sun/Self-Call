.class public final LE1/g$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE1/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:I

.field private b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

.field private c:Landroid/os/Handler;

.field private d:LD1/b;

.field private e:Z


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget-object v0, LD1/b;->h:LD1/b;

    iput-object v0, p0, LE1/g$b;->d:LD1/b;

    .line 4
    iput p1, p0, LE1/g$b;->a:I

    return-void
.end method

.method private constructor <init>(LE1/g;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p1}, LE1/g;->e()I

    move-result v0

    iput v0, p0, LE1/g$b;->a:I

    .line 7
    invoke-virtual {p1}, LE1/g;->f()Landroid/media/AudioManager$OnAudioFocusChangeListener;

    move-result-object v0

    iput-object v0, p0, LE1/g$b;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 8
    invoke-virtual {p1}, LE1/g;->d()Landroid/os/Handler;

    move-result-object v0

    iput-object v0, p0, LE1/g$b;->c:Landroid/os/Handler;

    .line 9
    invoke-virtual {p1}, LE1/g;->b()LD1/b;

    move-result-object v0

    iput-object v0, p0, LE1/g$b;->d:LD1/b;

    .line 10
    invoke-virtual {p1}, LE1/g;->g()Z

    move-result p1

    iput-boolean p1, p0, LE1/g$b;->e:Z

    return-void
.end method

.method synthetic constructor <init>(LE1/g;LE1/g$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LE1/g$b;-><init>(LE1/g;)V

    return-void
.end method


# virtual methods
.method public a()LE1/g;
    .locals 6

    .line 1
    iget-object v2, p0, LE1/g$b;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 2
    .line 3
    if-eqz v2, :cond_0

    .line 4
    .line 5
    new-instance v0, LE1/g;

    .line 6
    .line 7
    iget v1, p0, LE1/g$b;->a:I

    .line 8
    .line 9
    iget-object v3, p0, LE1/g$b;->c:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-static {v3}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    check-cast v3, Landroid/os/Handler;

    .line 16
    .line 17
    iget-object v4, p0, LE1/g$b;->d:LD1/b;

    .line 18
    .line 19
    iget-boolean v5, p0, LE1/g$b;->e:Z

    .line 20
    .line 21
    invoke-direct/range {v0 .. v5}, LE1/g;-><init>(ILandroid/media/AudioManager$OnAudioFocusChangeListener;Landroid/os/Handler;LD1/b;Z)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v1, "Can\'t build an AudioFocusRequestCompat instance without a listener"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0
.end method

.method public b(LD1/b;)LE1/g$b;
    .locals 0

    .line 1
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE1/g$b;->d:LD1/b;

    .line 5
    .line 6
    return-object p0
.end method

.method public c(Landroid/media/AudioManager$OnAudioFocusChangeListener;Landroid/os/Handler;)LE1/g$b;
    .locals 0

    .line 1
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LE1/g$b;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 8
    .line 9
    iput-object p2, p0, LE1/g$b;->c:Landroid/os/Handler;

    .line 10
    .line 11
    return-object p0
.end method

.method public d(Z)LE1/g$b;
    .locals 0

    .line 1
    iput-boolean p1, p0, LE1/g$b;->e:Z

    .line 2
    .line 3
    return-object p0
.end method
