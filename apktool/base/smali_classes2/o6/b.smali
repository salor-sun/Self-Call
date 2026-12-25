.class public final Lo6/b;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo6/b$a;
    }
.end annotation


# static fields
.field static final synthetic z:[Lib/k;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lcom/facebook/react/uimanager/k0;

.field private c:Ls6/e;

.field private d:Ls6/c;

.field private final e:Leb/d;

.field private f:[Ljava/lang/Integer;

.field private g:Ls6/h;

.field private h:Ls6/k;

.field private i:I

.field private final j:F

.field private k:Landroid/graphics/Path;

.field private final l:Landroid/graphics/Paint;

.field private m:Z

.field private n:Landroid/graphics/Path;

.field private o:Landroid/graphics/Path;

.field private p:Landroid/graphics/Path;

.field private q:Landroid/graphics/Path;

.field private r:Landroid/graphics/Path;

.field private s:Landroid/graphics/PointF;

.field private t:Landroid/graphics/PointF;

.field private u:Landroid/graphics/PointF;

.field private v:Landroid/graphics/PointF;

.field private w:Landroid/graphics/RectF;

.field private x:Landroid/graphics/RectF;

.field private y:Landroid/graphics/RectF;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lbb/r;

    .line 2
    .line 3
    const-class v1, Lo6/b;

    .line 4
    .line 5
    const-string v2, "borderStyle"

    .line 6
    .line 7
    const-string v3, "getBorderStyle()Lcom/facebook/react/uimanager/style/BorderStyle;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lbb/r;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lbb/E;->d(Lbb/q;)Lib/i;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x1

    .line 18
    new-array v1, v1, [Lib/k;

    .line 19
    .line 20
    aput-object v0, v1, v4

    .line 21
    .line 22
    sput-object v1, Lo6/b;->z:[Lib/k;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/facebook/react/uimanager/k0;Ls6/e;Ls6/c;Ls6/f;)V
    .locals 7

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lo6/b;->a:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, Lo6/b;->b:Lcom/facebook/react/uimanager/k0;

    .line 12
    .line 13
    iput-object p3, p0, Lo6/b;->c:Ls6/e;

    .line 14
    .line 15
    iput-object p4, p0, Lo6/b;->d:Ls6/c;

    .line 16
    .line 17
    invoke-direct {p0, p5}, Lo6/b;->m(Ljava/lang/Object;)Leb/d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lo6/b;->e:Leb/d;

    .line 22
    .line 23
    new-instance v0, Ls6/h;

    .line 24
    .line 25
    const/16 v5, 0xf

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v2, 0x0

    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-direct/range {v0 .. v6}, Ls6/h;-><init>(IIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lo6/b;->g:Ls6/h;

    .line 36
    .line 37
    const/16 p1, 0xff

    .line 38
    .line 39
    iput p1, p0, Lo6/b;->i:I

    .line 40
    .line 41
    const p1, 0x3f4ccccd    # 0.8f

    .line 42
    .line 43
    .line 44
    iput p1, p0, Lo6/b;->j:F

    .line 45
    .line 46
    new-instance p1, Landroid/graphics/Paint;

    .line 47
    .line 48
    const/4 p2, 0x1

    .line 49
    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 53
    .line 54
    iput-boolean p2, p0, Lo6/b;->m:Z

    .line 55
    .line 56
    return-void
.end method

.method public static final synthetic a(Lo6/b;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo6/b;->m:Z

    .line 2
    .line 3
    return-void
.end method

.method private final b()Landroid/graphics/RectF;
    .locals 7

    .line 1
    iget-object v0, p0, Lo6/b;->d:Ls6/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    iget-object v3, p0, Lo6/b;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {v0, v2, v3}, Ls6/c;->a(ILandroid/content/Context;)Landroid/graphics/RectF;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_4

    .line 17
    .line 18
    new-instance v2, Landroid/graphics/RectF;

    .line 19
    .line 20
    iget v3, v0, Landroid/graphics/RectF;->left:F

    .line 21
    .line 22
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    move v3, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget-object v3, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    .line 31
    .line 32
    iget v4, v0, Landroid/graphics/RectF;->left:F

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Lcom/facebook/react/uimanager/J;->b(F)F

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    :goto_0
    iget v4, v0, Landroid/graphics/RectF;->top:F

    .line 39
    .line 40
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    move v4, v1

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    sget-object v4, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    .line 49
    .line 50
    iget v5, v0, Landroid/graphics/RectF;->top:F

    .line 51
    .line 52
    invoke-virtual {v4, v5}, Lcom/facebook/react/uimanager/J;->b(F)F

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    :goto_1
    iget v5, v0, Landroid/graphics/RectF;->right:F

    .line 57
    .line 58
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    move v5, v1

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    sget-object v5, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    .line 67
    .line 68
    iget v6, v0, Landroid/graphics/RectF;->right:F

    .line 69
    .line 70
    invoke-virtual {v5, v6}, Lcom/facebook/react/uimanager/J;->b(F)F

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    :goto_2
    iget v6, v0, Landroid/graphics/RectF;->bottom:F

    .line 75
    .line 76
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-eqz v6, :cond_3

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_3
    sget-object v1, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    .line 84
    .line 85
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Lcom/facebook/react/uimanager/J;->b(F)F

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    :goto_3
    invoke-direct {v2, v3, v4, v5, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 92
    .line 93
    .line 94
    return-object v2

    .line 95
    :cond_4
    new-instance v0, Landroid/graphics/RectF;

    .line 96
    .line 97
    invoke-direct {v0, v1, v1, v1, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method private final c(Landroid/graphics/Canvas;IFFFFFFFF)V
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lo6/b;->k:Landroid/graphics/Path;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    new-instance v0, Landroid/graphics/Path;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lo6/b;->k:Landroid/graphics/Path;

    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 16
    .line 17
    iget v1, p0, Lo6/b;->i:I

    .line 18
    .line 19
    invoke-direct {p0, p2, v1}, Lo6/b;->n(II)I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lo6/b;->k:Landroid/graphics/Path;

    .line 27
    .line 28
    if-eqz p2, :cond_2

    .line 29
    .line 30
    invoke-virtual {p2}, Landroid/graphics/Path;->reset()V

    .line 31
    .line 32
    .line 33
    :cond_2
    iget-object p2, p0, Lo6/b;->k:Landroid/graphics/Path;

    .line 34
    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    invoke-virtual {p2, p3, p4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 38
    .line 39
    .line 40
    :cond_3
    iget-object p2, p0, Lo6/b;->k:Landroid/graphics/Path;

    .line 41
    .line 42
    if-eqz p2, :cond_4

    .line 43
    .line 44
    invoke-virtual {p2, p5, p6}, Landroid/graphics/Path;->lineTo(FF)V

    .line 45
    .line 46
    .line 47
    :cond_4
    iget-object p2, p0, Lo6/b;->k:Landroid/graphics/Path;

    .line 48
    .line 49
    if-eqz p2, :cond_5

    .line 50
    .line 51
    invoke-virtual {p2, p7, p8}, Landroid/graphics/Path;->lineTo(FF)V

    .line 52
    .line 53
    .line 54
    :cond_5
    iget-object p2, p0, Lo6/b;->k:Landroid/graphics/Path;

    .line 55
    .line 56
    if-eqz p2, :cond_6

    .line 57
    .line 58
    invoke-virtual {p2, p9, p10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 59
    .line 60
    .line 61
    :cond_6
    iget-object p2, p0, Lo6/b;->k:Landroid/graphics/Path;

    .line 62
    .line 63
    if-eqz p2, :cond_7

    .line 64
    .line 65
    invoke-virtual {p2, p3, p4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 66
    .line 67
    .line 68
    :cond_7
    iget-object p2, p0, Lo6/b;->k:Landroid/graphics/Path;

    .line 69
    .line 70
    if-eqz p2, :cond_8

    .line 71
    .line 72
    iget-object p3, p0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 73
    .line 74
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 75
    .line 76
    .line 77
    :cond_8
    :goto_0
    return-void
.end method

.method private final d(Landroid/graphics/Canvas;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    invoke-direct {v0}, Lo6/b;->b()Landroid/graphics/RectF;

    .line 6
    .line 7
    .line 8
    move-result-object v10

    .line 9
    iget v1, v10, Landroid/graphics/RectF;->left:F

    .line 10
    .line 11
    invoke-static {v1}, Ldb/a;->c(F)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget v2, v10, Landroid/graphics/RectF;->top:F

    .line 16
    .line 17
    invoke-static {v2}, Ldb/a;->c(F)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iget v3, v10, Landroid/graphics/RectF;->right:F

    .line 22
    .line 23
    invoke-static {v3}, Ldb/a;->c(F)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget v4, v10, Landroid/graphics/RectF;->bottom:F

    .line 28
    .line 29
    invoke-static {v4}, Ldb/a;->c(F)I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-gtz v1, :cond_0

    .line 34
    .line 35
    if-gtz v3, :cond_0

    .line 36
    .line 37
    if-gtz v2, :cond_0

    .line 38
    .line 39
    if-lez v4, :cond_f

    .line 40
    .line 41
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 42
    .line 43
    .line 44
    move-result-object v11

    .line 45
    const-string v5, "getBounds(...)"

    .line 46
    .line 47
    invoke-static {v11, v5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget v12, v11, Landroid/graphics/Rect;->left:I

    .line 51
    .line 52
    iget v13, v11, Landroid/graphics/Rect;->top:I

    .line 53
    .line 54
    iget-object v5, v0, Lo6/b;->g:Ls6/h;

    .line 55
    .line 56
    invoke-virtual {v5}, Ls6/h;->b()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    iget-object v6, v0, Lo6/b;->g:Ls6/h;

    .line 61
    .line 62
    invoke-virtual {v6}, Ls6/h;->d()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    iget-object v7, v0, Lo6/b;->g:Ls6/h;

    .line 67
    .line 68
    invoke-virtual {v7}, Ls6/h;->c()I

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    iget-object v8, v0, Lo6/b;->g:Ls6/h;

    .line 73
    .line 74
    invoke-virtual {v8}, Ls6/h;->a()I

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    invoke-direct/range {v0 .. v8}, Lo6/b;->f(IIIIIIII)I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    move v14, v1

    .line 83
    move v15, v2

    .line 84
    move/from16 v16, v3

    .line 85
    .line 86
    move/from16 v17, v4

    .line 87
    .line 88
    if-eqz v5, :cond_10

    .line 89
    .line 90
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_f

    .line 95
    .line 96
    iget v1, v11, Landroid/graphics/Rect;->right:I

    .line 97
    .line 98
    iget v2, v11, Landroid/graphics/Rect;->bottom:I

    .line 99
    .line 100
    iget-object v3, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 101
    .line 102
    iget v4, v0, Lo6/b;->i:I

    .line 103
    .line 104
    invoke-direct {v0, v5, v4}, Lo6/b;->n(II)I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 109
    .line 110
    .line 111
    iget-object v3, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 112
    .line 113
    sget-object v4, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 114
    .line 115
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 116
    .line 117
    .line 118
    new-instance v3, Landroid/graphics/Path;

    .line 119
    .line 120
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 121
    .line 122
    .line 123
    iput-object v3, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 124
    .line 125
    if-lez v14, :cond_3

    .line 126
    .line 127
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 128
    .line 129
    .line 130
    iget v3, v10, Landroid/graphics/RectF;->left:F

    .line 131
    .line 132
    invoke-static {v3}, Ldb/a;->c(F)I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    invoke-direct {v0, v3}, Lo6/b;->v(I)V

    .line 137
    .line 138
    .line 139
    iget-object v4, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 140
    .line 141
    int-to-float v5, v3

    .line 142
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 143
    .line 144
    .line 145
    iget-object v4, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 146
    .line 147
    if-eqz v4, :cond_1

    .line 148
    .line 149
    div-int/lit8 v5, v3, 0x2

    .line 150
    .line 151
    add-int/2addr v5, v12

    .line 152
    int-to-float v5, v5

    .line 153
    int-to-float v6, v13

    .line 154
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 155
    .line 156
    .line 157
    :cond_1
    iget-object v4, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 158
    .line 159
    if-eqz v4, :cond_2

    .line 160
    .line 161
    div-int/lit8 v3, v3, 0x2

    .line 162
    .line 163
    add-int/2addr v3, v12

    .line 164
    int-to-float v3, v3

    .line 165
    int-to-float v5, v2

    .line 166
    invoke-virtual {v4, v3, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 167
    .line 168
    .line 169
    :cond_2
    iget-object v3, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 170
    .line 171
    if-eqz v3, :cond_3

    .line 172
    .line 173
    iget-object v4, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 174
    .line 175
    invoke-virtual {v9, v3, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 176
    .line 177
    .line 178
    :cond_3
    if-lez v15, :cond_7

    .line 179
    .line 180
    iget-object v3, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 181
    .line 182
    if-eqz v3, :cond_4

    .line 183
    .line 184
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 185
    .line 186
    .line 187
    :cond_4
    iget v3, v10, Landroid/graphics/RectF;->top:F

    .line 188
    .line 189
    invoke-static {v3}, Ldb/a;->c(F)I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    invoke-direct {v0, v3}, Lo6/b;->v(I)V

    .line 194
    .line 195
    .line 196
    iget-object v4, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 197
    .line 198
    int-to-float v5, v3

    .line 199
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 200
    .line 201
    .line 202
    iget-object v4, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 203
    .line 204
    if-eqz v4, :cond_5

    .line 205
    .line 206
    int-to-float v5, v12

    .line 207
    div-int/lit8 v6, v3, 0x2

    .line 208
    .line 209
    add-int/2addr v6, v13

    .line 210
    int-to-float v6, v6

    .line 211
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 212
    .line 213
    .line 214
    :cond_5
    iget-object v4, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 215
    .line 216
    if-eqz v4, :cond_6

    .line 217
    .line 218
    int-to-float v5, v1

    .line 219
    div-int/lit8 v3, v3, 0x2

    .line 220
    .line 221
    add-int/2addr v3, v13

    .line 222
    int-to-float v3, v3

    .line 223
    invoke-virtual {v4, v5, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 224
    .line 225
    .line 226
    :cond_6
    iget-object v3, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 227
    .line 228
    if-eqz v3, :cond_7

    .line 229
    .line 230
    iget-object v4, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 231
    .line 232
    invoke-virtual {v9, v3, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 233
    .line 234
    .line 235
    :cond_7
    if-lez v16, :cond_b

    .line 236
    .line 237
    iget-object v3, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 238
    .line 239
    if-eqz v3, :cond_8

    .line 240
    .line 241
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 242
    .line 243
    .line 244
    :cond_8
    iget v3, v10, Landroid/graphics/RectF;->right:F

    .line 245
    .line 246
    invoke-static {v3}, Ldb/a;->c(F)I

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    invoke-direct {v0, v3}, Lo6/b;->v(I)V

    .line 251
    .line 252
    .line 253
    iget-object v4, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 254
    .line 255
    int-to-float v5, v3

    .line 256
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 257
    .line 258
    .line 259
    iget-object v4, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 260
    .line 261
    if-eqz v4, :cond_9

    .line 262
    .line 263
    div-int/lit8 v5, v3, 0x2

    .line 264
    .line 265
    sub-int v5, v1, v5

    .line 266
    .line 267
    int-to-float v5, v5

    .line 268
    int-to-float v6, v13

    .line 269
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 270
    .line 271
    .line 272
    :cond_9
    iget-object v4, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 273
    .line 274
    if-eqz v4, :cond_a

    .line 275
    .line 276
    div-int/lit8 v3, v3, 0x2

    .line 277
    .line 278
    sub-int v3, v1, v3

    .line 279
    .line 280
    int-to-float v3, v3

    .line 281
    int-to-float v5, v2

    .line 282
    invoke-virtual {v4, v3, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 283
    .line 284
    .line 285
    :cond_a
    iget-object v3, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 286
    .line 287
    if-eqz v3, :cond_b

    .line 288
    .line 289
    iget-object v4, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 290
    .line 291
    invoke-virtual {v9, v3, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 292
    .line 293
    .line 294
    :cond_b
    if-lez v17, :cond_f

    .line 295
    .line 296
    iget-object v3, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 297
    .line 298
    if-eqz v3, :cond_c

    .line 299
    .line 300
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 301
    .line 302
    .line 303
    :cond_c
    iget v3, v10, Landroid/graphics/RectF;->bottom:F

    .line 304
    .line 305
    invoke-static {v3}, Ldb/a;->c(F)I

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    invoke-direct {v0, v3}, Lo6/b;->v(I)V

    .line 310
    .line 311
    .line 312
    iget-object v4, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 313
    .line 314
    int-to-float v5, v3

    .line 315
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 316
    .line 317
    .line 318
    iget-object v4, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 319
    .line 320
    if-eqz v4, :cond_d

    .line 321
    .line 322
    int-to-float v5, v12

    .line 323
    div-int/lit8 v6, v3, 0x2

    .line 324
    .line 325
    sub-int v6, v2, v6

    .line 326
    .line 327
    int-to-float v6, v6

    .line 328
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 329
    .line 330
    .line 331
    :cond_d
    iget-object v4, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 332
    .line 333
    if-eqz v4, :cond_e

    .line 334
    .line 335
    int-to-float v1, v1

    .line 336
    div-int/lit8 v3, v3, 0x2

    .line 337
    .line 338
    sub-int/2addr v2, v3

    .line 339
    int-to-float v2, v2

    .line 340
    invoke-virtual {v4, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 341
    .line 342
    .line 343
    :cond_e
    iget-object v1, v0, Lo6/b;->n:Landroid/graphics/Path;

    .line 344
    .line 345
    if-eqz v1, :cond_f

    .line 346
    .line 347
    iget-object v2, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 348
    .line 349
    invoke-virtual {v9, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 350
    .line 351
    .line 352
    :cond_f
    return-void

    .line 353
    :cond_10
    iget-object v1, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 354
    .line 355
    const/4 v2, 0x0

    .line 356
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v11}, Landroid/graphics/Rect;->width()I

    .line 360
    .line 361
    .line 362
    move-result v18

    .line 363
    invoke-virtual {v11}, Landroid/graphics/Rect;->height()I

    .line 364
    .line 365
    .line 366
    move-result v11

    .line 367
    if-lez v14, :cond_11

    .line 368
    .line 369
    int-to-float v3, v12

    .line 370
    int-to-float v4, v13

    .line 371
    add-int v1, v12, v14

    .line 372
    .line 373
    int-to-float v5, v1

    .line 374
    add-int v2, v13, v15

    .line 375
    .line 376
    int-to-float v6, v2

    .line 377
    add-int v1, v13, v11

    .line 378
    .line 379
    sub-int v2, v1, v17

    .line 380
    .line 381
    int-to-float v8, v2

    .line 382
    int-to-float v10, v1

    .line 383
    iget-object v1, v0, Lo6/b;->g:Ls6/h;

    .line 384
    .line 385
    invoke-virtual {v1}, Ls6/h;->b()I

    .line 386
    .line 387
    .line 388
    move-result v2

    .line 389
    move v7, v5

    .line 390
    move v9, v3

    .line 391
    move-object/from16 v1, p1

    .line 392
    .line 393
    invoke-direct/range {v0 .. v10}, Lo6/b;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 394
    .line 395
    .line 396
    :cond_11
    if-lez v15, :cond_12

    .line 397
    .line 398
    int-to-float v3, v12

    .line 399
    int-to-float v4, v13

    .line 400
    add-int v1, v12, v14

    .line 401
    .line 402
    int-to-float v5, v1

    .line 403
    add-int v2, v13, v15

    .line 404
    .line 405
    int-to-float v6, v2

    .line 406
    add-int v1, v12, v18

    .line 407
    .line 408
    sub-int v2, v1, v16

    .line 409
    .line 410
    int-to-float v7, v2

    .line 411
    int-to-float v9, v1

    .line 412
    iget-object v1, v0, Lo6/b;->g:Ls6/h;

    .line 413
    .line 414
    invoke-virtual {v1}, Ls6/h;->d()I

    .line 415
    .line 416
    .line 417
    move-result v2

    .line 418
    move v8, v6

    .line 419
    move v10, v4

    .line 420
    move-object/from16 v1, p1

    .line 421
    .line 422
    invoke-direct/range {v0 .. v10}, Lo6/b;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 423
    .line 424
    .line 425
    :cond_12
    if-lez v16, :cond_13

    .line 426
    .line 427
    add-int v1, v12, v18

    .line 428
    .line 429
    int-to-float v3, v1

    .line 430
    int-to-float v4, v13

    .line 431
    add-int v2, v13, v11

    .line 432
    .line 433
    int-to-float v6, v2

    .line 434
    sub-int v1, v1, v16

    .line 435
    .line 436
    int-to-float v7, v1

    .line 437
    sub-int v2, v2, v17

    .line 438
    .line 439
    int-to-float v8, v2

    .line 440
    add-int v2, v13, v15

    .line 441
    .line 442
    int-to-float v10, v2

    .line 443
    iget-object v1, v0, Lo6/b;->g:Ls6/h;

    .line 444
    .line 445
    invoke-virtual {v1}, Ls6/h;->c()I

    .line 446
    .line 447
    .line 448
    move-result v2

    .line 449
    move v5, v3

    .line 450
    move v9, v7

    .line 451
    move-object/from16 v1, p1

    .line 452
    .line 453
    invoke-direct/range {v0 .. v10}, Lo6/b;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 454
    .line 455
    .line 456
    :cond_13
    if-lez v17, :cond_14

    .line 457
    .line 458
    int-to-float v3, v12

    .line 459
    add-int/2addr v13, v11

    .line 460
    int-to-float v4, v13

    .line 461
    add-int v1, v12, v18

    .line 462
    .line 463
    int-to-float v5, v1

    .line 464
    sub-int v1, v1, v16

    .line 465
    .line 466
    int-to-float v7, v1

    .line 467
    sub-int v13, v13, v17

    .line 468
    .line 469
    int-to-float v8, v13

    .line 470
    add-int/2addr v12, v14

    .line 471
    int-to-float v9, v12

    .line 472
    iget-object v1, v0, Lo6/b;->g:Ls6/h;

    .line 473
    .line 474
    invoke-virtual {v1}, Ls6/h;->a()I

    .line 475
    .line 476
    .line 477
    move-result v2

    .line 478
    move v6, v4

    .line 479
    move v10, v8

    .line 480
    move-object/from16 v1, p1

    .line 481
    .line 482
    invoke-direct/range {v0 .. v10}, Lo6/b;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 483
    .line 484
    .line 485
    :cond_14
    iget-object v1, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 486
    .line 487
    const/4 v2, 0x1

    .line 488
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 489
    .line 490
    .line 491
    return-void
.end method

.method private final e(Landroid/graphics/Canvas;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-direct {v0}, Lo6/b;->t()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 9
    .line 10
    .line 11
    iget-object v2, v0, Lo6/b;->q:Landroid/graphics/Path;

    .line 12
    .line 13
    const-string v3, "Required value was null."

    .line 14
    .line 15
    if-eqz v2, :cond_12

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 18
    .line 19
    .line 20
    invoke-direct {v0}, Lo6/b;->b()Landroid/graphics/RectF;

    .line 21
    .line 22
    .line 23
    move-result-object v11

    .line 24
    iget v2, v11, Landroid/graphics/RectF;->top:F

    .line 25
    .line 26
    const/4 v12, 0x0

    .line 27
    cmpl-float v2, v2, v12

    .line 28
    .line 29
    if-gtz v2, :cond_0

    .line 30
    .line 31
    iget v2, v11, Landroid/graphics/RectF;->bottom:F

    .line 32
    .line 33
    cmpl-float v2, v2, v12

    .line 34
    .line 35
    if-gtz v2, :cond_0

    .line 36
    .line 37
    iget v2, v11, Landroid/graphics/RectF;->left:F

    .line 38
    .line 39
    cmpl-float v2, v2, v12

    .line 40
    .line 41
    if-gtz v2, :cond_0

    .line 42
    .line 43
    iget v2, v11, Landroid/graphics/RectF;->right:F

    .line 44
    .line 45
    cmpl-float v2, v2, v12

    .line 46
    .line 47
    if-lez v2, :cond_b

    .line 48
    .line 49
    :cond_0
    invoke-direct {v0}, Lo6/b;->j()F

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    sget-object v4, Ls6/o;->r:Ls6/o;

    .line 54
    .line 55
    invoke-virtual {v0, v4}, Lo6/b;->g(Ls6/o;)I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    iget v5, v11, Landroid/graphics/RectF;->top:F

    .line 60
    .line 61
    cmpg-float v5, v5, v2

    .line 62
    .line 63
    if-nez v5, :cond_5

    .line 64
    .line 65
    iget v5, v11, Landroid/graphics/RectF;->bottom:F

    .line 66
    .line 67
    cmpg-float v5, v5, v2

    .line 68
    .line 69
    if-nez v5, :cond_5

    .line 70
    .line 71
    iget v5, v11, Landroid/graphics/RectF;->left:F

    .line 72
    .line 73
    cmpg-float v5, v5, v2

    .line 74
    .line 75
    if-nez v5, :cond_5

    .line 76
    .line 77
    iget v5, v11, Landroid/graphics/RectF;->right:F

    .line 78
    .line 79
    cmpg-float v5, v5, v2

    .line 80
    .line 81
    if-nez v5, :cond_5

    .line 82
    .line 83
    iget-object v5, v0, Lo6/b;->g:Ls6/h;

    .line 84
    .line 85
    invoke-virtual {v5}, Ls6/h;->b()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-ne v5, v4, :cond_5

    .line 90
    .line 91
    iget-object v5, v0, Lo6/b;->g:Ls6/h;

    .line 92
    .line 93
    invoke-virtual {v5}, Ls6/h;->d()I

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-ne v5, v4, :cond_5

    .line 98
    .line 99
    iget-object v5, v0, Lo6/b;->g:Ls6/h;

    .line 100
    .line 101
    invoke-virtual {v5}, Ls6/h;->c()I

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-ne v5, v4, :cond_5

    .line 106
    .line 107
    iget-object v5, v0, Lo6/b;->g:Ls6/h;

    .line 108
    .line 109
    invoke-virtual {v5}, Ls6/h;->a()I

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-ne v5, v4, :cond_5

    .line 114
    .line 115
    cmpl-float v5, v2, v12

    .line 116
    .line 117
    if-lez v5, :cond_b

    .line 118
    .line 119
    iget-object v5, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 120
    .line 121
    iget v6, v0, Lo6/b;->i:I

    .line 122
    .line 123
    invoke-direct {v0, v4, v6}, Lo6/b;->n(II)I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 128
    .line 129
    .line 130
    iget-object v4, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 131
    .line 132
    sget-object v5, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 133
    .line 134
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 135
    .line 136
    .line 137
    iget-object v4, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 138
    .line 139
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 140
    .line 141
    .line 142
    iget-object v2, v0, Lo6/b;->h:Ls6/k;

    .line 143
    .line 144
    if-eqz v2, :cond_3

    .line 145
    .line 146
    invoke-virtual {v2}, Ls6/k;->f()Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    const/4 v4, 0x1

    .line 151
    if-ne v2, v4, :cond_3

    .line 152
    .line 153
    iget-object v2, v0, Lo6/b;->y:Landroid/graphics/RectF;

    .line 154
    .line 155
    if-eqz v2, :cond_b

    .line 156
    .line 157
    iget-object v3, v0, Lo6/b;->h:Ls6/k;

    .line 158
    .line 159
    if-eqz v3, :cond_1

    .line 160
    .line 161
    invoke-virtual {v3}, Ls6/k;->c()Ls6/l;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    if-eqz v3, :cond_1

    .line 166
    .line 167
    invoke-virtual {v3}, Ls6/l;->c()Ls6/l;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    if-eqz v3, :cond_1

    .line 172
    .line 173
    invoke-virtual {v3}, Ls6/l;->a()F

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    goto :goto_0

    .line 178
    :cond_1
    move v3, v12

    .line 179
    :goto_0
    iget v4, v11, Landroid/graphics/RectF;->left:F

    .line 180
    .line 181
    const/high16 v5, 0x3f000000    # 0.5f

    .line 182
    .line 183
    mul-float/2addr v4, v5

    .line 184
    sub-float/2addr v3, v4

    .line 185
    iget-object v4, v0, Lo6/b;->h:Ls6/k;

    .line 186
    .line 187
    if-eqz v4, :cond_2

    .line 188
    .line 189
    invoke-virtual {v4}, Ls6/k;->c()Ls6/l;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    if-eqz v4, :cond_2

    .line 194
    .line 195
    invoke-virtual {v4}, Ls6/l;->c()Ls6/l;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    if-eqz v4, :cond_2

    .line 200
    .line 201
    invoke-virtual {v4}, Ls6/l;->b()F

    .line 202
    .line 203
    .line 204
    move-result v12

    .line 205
    :cond_2
    iget v4, v11, Landroid/graphics/RectF;->top:F

    .line 206
    .line 207
    mul-float/2addr v4, v5

    .line 208
    sub-float/2addr v12, v4

    .line 209
    iget-object v4, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 210
    .line 211
    invoke-virtual {v1, v2, v3, v12, v4}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 212
    .line 213
    .line 214
    goto/16 :goto_4

    .line 215
    .line 216
    :cond_3
    iget-object v2, v0, Lo6/b;->p:Landroid/graphics/Path;

    .line 217
    .line 218
    if-eqz v2, :cond_4

    .line 219
    .line 220
    iget-object v3, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 221
    .line 222
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 223
    .line 224
    .line 225
    goto/16 :goto_4

    .line 226
    .line 227
    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 228
    .line 229
    invoke-direct {v1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    throw v1

    .line 233
    :cond_5
    iget-object v2, v0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 234
    .line 235
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 236
    .line 237
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 238
    .line 239
    .line 240
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 241
    .line 242
    const/16 v4, 0x1a

    .line 243
    .line 244
    if-lt v2, v4, :cond_7

    .line 245
    .line 246
    iget-object v2, v0, Lo6/b;->r:Landroid/graphics/Path;

    .line 247
    .line 248
    if-eqz v2, :cond_6

    .line 249
    .line 250
    invoke-static {v1, v2}, Lz0/l;->a(Landroid/graphics/Canvas;Landroid/graphics/Path;)Z

    .line 251
    .line 252
    .line 253
    goto :goto_1

    .line 254
    :cond_6
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 255
    .line 256
    invoke-direct {v1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    throw v1

    .line 260
    :cond_7
    iget-object v2, v0, Lo6/b;->r:Landroid/graphics/Path;

    .line 261
    .line 262
    if-eqz v2, :cond_11

    .line 263
    .line 264
    sget-object v4, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    .line 265
    .line 266
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;Landroid/graphics/Region$Op;)Z

    .line 267
    .line 268
    .line 269
    :goto_1
    iget-object v2, v0, Lo6/b;->x:Landroid/graphics/RectF;

    .line 270
    .line 271
    move-object v4, v3

    .line 272
    if-eqz v2, :cond_10

    .line 273
    .line 274
    iget v3, v2, Landroid/graphics/RectF;->left:F

    .line 275
    .line 276
    iget v13, v2, Landroid/graphics/RectF;->right:F

    .line 277
    .line 278
    iget v14, v2, Landroid/graphics/RectF;->top:F

    .line 279
    .line 280
    iget v15, v2, Landroid/graphics/RectF;->bottom:F

    .line 281
    .line 282
    iget-object v2, v0, Lo6/b;->u:Landroid/graphics/PointF;

    .line 283
    .line 284
    if-eqz v2, :cond_f

    .line 285
    .line 286
    iget-object v5, v0, Lo6/b;->v:Landroid/graphics/PointF;

    .line 287
    .line 288
    if-eqz v5, :cond_e

    .line 289
    .line 290
    iget-object v6, v0, Lo6/b;->s:Landroid/graphics/PointF;

    .line 291
    .line 292
    if-eqz v6, :cond_d

    .line 293
    .line 294
    iget-object v7, v0, Lo6/b;->t:Landroid/graphics/PointF;

    .line 295
    .line 296
    if-eqz v7, :cond_c

    .line 297
    .line 298
    iget v4, v11, Landroid/graphics/RectF;->left:F

    .line 299
    .line 300
    cmpl-float v4, v4, v12

    .line 301
    .line 302
    if-lez v4, :cond_8

    .line 303
    .line 304
    iget v4, v0, Lo6/b;->j:F

    .line 305
    .line 306
    move v8, v4

    .line 307
    sub-float v4, v14, v8

    .line 308
    .line 309
    move-object v9, v5

    .line 310
    iget v5, v2, Landroid/graphics/PointF;->x:F

    .line 311
    .line 312
    iget v10, v2, Landroid/graphics/PointF;->y:F

    .line 313
    .line 314
    sub-float/2addr v10, v8

    .line 315
    move-object/from16 v16, v7

    .line 316
    .line 317
    iget v7, v6, Landroid/graphics/PointF;->x:F

    .line 318
    .line 319
    move/from16 v17, v12

    .line 320
    .line 321
    iget v12, v6, Landroid/graphics/PointF;->y:F

    .line 322
    .line 323
    add-float/2addr v12, v8

    .line 324
    add-float/2addr v8, v15

    .line 325
    iget-object v1, v0, Lo6/b;->g:Ls6/h;

    .line 326
    .line 327
    invoke-virtual {v1}, Ls6/h;->b()I

    .line 328
    .line 329
    .line 330
    move-result v1

    .line 331
    move-object/from16 v18, v9

    .line 332
    .line 333
    move v9, v3

    .line 334
    move/from16 v19, v15

    .line 335
    .line 336
    move-object/from16 v15, v16

    .line 337
    .line 338
    move/from16 v16, v13

    .line 339
    .line 340
    move-object/from16 v13, v18

    .line 341
    .line 342
    move/from16 v18, v14

    .line 343
    .line 344
    move-object v14, v6

    .line 345
    move v6, v10

    .line 346
    move v10, v8

    .line 347
    move v8, v12

    .line 348
    move-object v12, v2

    .line 349
    move v2, v1

    .line 350
    move-object/from16 v1, p1

    .line 351
    .line 352
    invoke-direct/range {v0 .. v10}, Lo6/b;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 353
    .line 354
    .line 355
    :goto_2
    move/from16 v20, v3

    .line 356
    .line 357
    goto :goto_3

    .line 358
    :cond_8
    move/from16 v17, v12

    .line 359
    .line 360
    move/from16 v16, v13

    .line 361
    .line 362
    move/from16 v18, v14

    .line 363
    .line 364
    move/from16 v19, v15

    .line 365
    .line 366
    move-object v12, v2

    .line 367
    move-object v13, v5

    .line 368
    move-object v14, v6

    .line 369
    move-object v15, v7

    .line 370
    goto :goto_2

    .line 371
    :goto_3
    iget v1, v11, Landroid/graphics/RectF;->top:F

    .line 372
    .line 373
    cmpl-float v1, v1, v17

    .line 374
    .line 375
    if-lez v1, :cond_9

    .line 376
    .line 377
    iget v1, v0, Lo6/b;->j:F

    .line 378
    .line 379
    sub-float v3, v20, v1

    .line 380
    .line 381
    iget v2, v12, Landroid/graphics/PointF;->x:F

    .line 382
    .line 383
    sub-float v5, v2, v1

    .line 384
    .line 385
    iget v6, v12, Landroid/graphics/PointF;->y:F

    .line 386
    .line 387
    iget v2, v13, Landroid/graphics/PointF;->x:F

    .line 388
    .line 389
    add-float v7, v2, v1

    .line 390
    .line 391
    iget v8, v13, Landroid/graphics/PointF;->y:F

    .line 392
    .line 393
    add-float v9, v16, v1

    .line 394
    .line 395
    iget-object v1, v0, Lo6/b;->g:Ls6/h;

    .line 396
    .line 397
    invoke-virtual {v1}, Ls6/h;->d()I

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    move/from16 v10, v18

    .line 402
    .line 403
    move-object/from16 v1, p1

    .line 404
    .line 405
    move/from16 v4, v18

    .line 406
    .line 407
    invoke-direct/range {v0 .. v10}, Lo6/b;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 408
    .line 409
    .line 410
    :cond_9
    iget v1, v11, Landroid/graphics/RectF;->right:F

    .line 411
    .line 412
    cmpl-float v1, v1, v17

    .line 413
    .line 414
    if-lez v1, :cond_a

    .line 415
    .line 416
    iget v1, v0, Lo6/b;->j:F

    .line 417
    .line 418
    sub-float v4, v18, v1

    .line 419
    .line 420
    iget v5, v13, Landroid/graphics/PointF;->x:F

    .line 421
    .line 422
    iget v2, v13, Landroid/graphics/PointF;->y:F

    .line 423
    .line 424
    sub-float v6, v2, v1

    .line 425
    .line 426
    iget v7, v15, Landroid/graphics/PointF;->x:F

    .line 427
    .line 428
    iget v2, v15, Landroid/graphics/PointF;->y:F

    .line 429
    .line 430
    add-float v8, v2, v1

    .line 431
    .line 432
    add-float v10, v19, v1

    .line 433
    .line 434
    iget-object v1, v0, Lo6/b;->g:Ls6/h;

    .line 435
    .line 436
    invoke-virtual {v1}, Ls6/h;->c()I

    .line 437
    .line 438
    .line 439
    move-result v2

    .line 440
    move/from16 v9, v16

    .line 441
    .line 442
    move-object/from16 v1, p1

    .line 443
    .line 444
    move/from16 v3, v16

    .line 445
    .line 446
    invoke-direct/range {v0 .. v10}, Lo6/b;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 447
    .line 448
    .line 449
    :cond_a
    iget v1, v11, Landroid/graphics/RectF;->bottom:F

    .line 450
    .line 451
    cmpl-float v1, v1, v17

    .line 452
    .line 453
    if-lez v1, :cond_b

    .line 454
    .line 455
    iget v1, v0, Lo6/b;->j:F

    .line 456
    .line 457
    sub-float v3, v20, v1

    .line 458
    .line 459
    iget v2, v14, Landroid/graphics/PointF;->x:F

    .line 460
    .line 461
    sub-float v5, v2, v1

    .line 462
    .line 463
    iget v6, v14, Landroid/graphics/PointF;->y:F

    .line 464
    .line 465
    iget v2, v15, Landroid/graphics/PointF;->x:F

    .line 466
    .line 467
    add-float v7, v2, v1

    .line 468
    .line 469
    iget v8, v15, Landroid/graphics/PointF;->y:F

    .line 470
    .line 471
    add-float v9, v16, v1

    .line 472
    .line 473
    iget-object v1, v0, Lo6/b;->g:Ls6/h;

    .line 474
    .line 475
    invoke-virtual {v1}, Ls6/h;->a()I

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    move/from16 v10, v19

    .line 480
    .line 481
    move-object/from16 v1, p1

    .line 482
    .line 483
    move/from16 v4, v19

    .line 484
    .line 485
    invoke-direct/range {v0 .. v10}, Lo6/b;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 486
    .line 487
    .line 488
    :cond_b
    :goto_4
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 489
    .line 490
    .line 491
    return-void

    .line 492
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 493
    .line 494
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 495
    .line 496
    .line 497
    throw v0

    .line 498
    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 499
    .line 500
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    throw v0

    .line 504
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 505
    .line 506
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    throw v0

    .line 510
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 511
    .line 512
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 513
    .line 514
    .line 515
    throw v0

    .line 516
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 517
    .line 518
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 519
    .line 520
    .line 521
    throw v0

    .line 522
    :cond_11
    move-object v4, v3

    .line 523
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 524
    .line 525
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    throw v0

    .line 529
    :cond_12
    move-object v4, v3

    .line 530
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 531
    .line 532
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    throw v0
.end method

.method private final f(IIIIIIII)I
    .locals 4

    .line 1
    invoke-static {p5}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/16 v2, 0xff

    .line 7
    .line 8
    if-lt v0, v2, :cond_9

    .line 9
    .line 10
    invoke-static {p6}, Landroid/graphics/Color;->alpha(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-lt v0, v2, :cond_9

    .line 15
    .line 16
    invoke-static {p7}, Landroid/graphics/Color;->alpha(I)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-lt v0, v2, :cond_9

    .line 21
    .line 22
    invoke-static {p8}, Landroid/graphics/Color;->alpha(I)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-ge v0, v2, :cond_0

    .line 27
    .line 28
    goto :goto_7

    .line 29
    :cond_0
    const/4 v0, -0x1

    .line 30
    if-lez p1, :cond_1

    .line 31
    .line 32
    move v2, p5

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move v2, v0

    .line 35
    :goto_0
    if-lez p2, :cond_2

    .line 36
    .line 37
    move v3, p6

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move v3, v0

    .line 40
    :goto_1
    and-int/2addr v2, v3

    .line 41
    if-lez p3, :cond_3

    .line 42
    .line 43
    move v3, p7

    .line 44
    goto :goto_2

    .line 45
    :cond_3
    move v3, v0

    .line 46
    :goto_2
    and-int/2addr v2, v3

    .line 47
    if-lez p4, :cond_4

    .line 48
    .line 49
    move v0, p8

    .line 50
    :cond_4
    and-int/2addr v0, v2

    .line 51
    if-lez p1, :cond_5

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_5
    move p5, v1

    .line 55
    :goto_3
    if-lez p2, :cond_6

    .line 56
    .line 57
    goto :goto_4

    .line 58
    :cond_6
    move p6, v1

    .line 59
    :goto_4
    or-int p1, p5, p6

    .line 60
    .line 61
    if-lez p3, :cond_7

    .line 62
    .line 63
    goto :goto_5

    .line 64
    :cond_7
    move p7, v1

    .line 65
    :goto_5
    or-int/2addr p1, p7

    .line 66
    if-lez p4, :cond_8

    .line 67
    .line 68
    goto :goto_6

    .line 69
    :cond_8
    move p8, v1

    .line 70
    :goto_6
    or-int/2addr p1, p8

    .line 71
    if-ne v0, p1, :cond_9

    .line 72
    .line 73
    return v0

    .line 74
    :cond_9
    :goto_7
    return v1
.end method

.method private final i(DDDDDDDDLandroid/graphics/PointF;)V
    .locals 21

    .line 1
    move-object/from16 v0, p17

    .line 2
    .line 3
    add-double v1, p1, p5

    .line 4
    .line 5
    const/4 v3, 0x2

    .line 6
    int-to-double v3, v3

    .line 7
    div-double/2addr v1, v3

    .line 8
    add-double v5, p3, p7

    .line 9
    .line 10
    div-double/2addr v5, v3

    .line 11
    sub-double v7, p9, v1

    .line 12
    .line 13
    sub-double v9, p11, v5

    .line 14
    .line 15
    sub-double v11, p13, v1

    .line 16
    .line 17
    sub-double v13, p15, v5

    .line 18
    .line 19
    sub-double v15, p5, p1

    .line 20
    .line 21
    invoke-static/range {v15 .. v16}, Ljava/lang/Math;->abs(D)D

    .line 22
    .line 23
    .line 24
    move-result-wide v15

    .line 25
    div-double/2addr v15, v3

    .line 26
    sub-double v17, p7, p3

    .line 27
    .line 28
    invoke-static/range {v17 .. v18}, Ljava/lang/Math;->abs(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v17

    .line 32
    div-double v17, v17, v3

    .line 33
    .line 34
    sub-double/2addr v13, v9

    .line 35
    sub-double/2addr v11, v7

    .line 36
    div-double/2addr v13, v11

    .line 37
    mul-double/2addr v7, v13

    .line 38
    sub-double/2addr v9, v7

    .line 39
    mul-double v17, v17, v17

    .line 40
    .line 41
    mul-double v7, v15, v15

    .line 42
    .line 43
    mul-double v11, v7, v13

    .line 44
    .line 45
    mul-double/2addr v11, v13

    .line 46
    add-double v11, v17, v11

    .line 47
    .line 48
    mul-double v19, v3, v15

    .line 49
    .line 50
    mul-double v19, v19, v15

    .line 51
    .line 52
    mul-double v19, v19, v9

    .line 53
    .line 54
    move-wide v15, v1

    .line 55
    mul-double v1, v19, v13

    .line 56
    .line 57
    mul-double v19, v9, v9

    .line 58
    .line 59
    sub-double v19, v19, v17

    .line 60
    .line 61
    mul-double v7, v7, v19

    .line 62
    .line 63
    neg-double v7, v7

    .line 64
    div-double/2addr v7, v11

    .line 65
    mul-double/2addr v3, v11

    .line 66
    div-double v11, v1, v3

    .line 67
    .line 68
    move-wide/from16 p1, v3

    .line 69
    .line 70
    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    .line 71
    .line 72
    invoke-static {v11, v12, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 73
    .line 74
    .line 75
    move-result-wide v3

    .line 76
    add-double/2addr v7, v3

    .line 77
    invoke-static {v7, v8}, Ljava/lang/Math;->sqrt(D)D

    .line 78
    .line 79
    .line 80
    move-result-wide v3

    .line 81
    neg-double v1, v1

    .line 82
    div-double v1, v1, p1

    .line 83
    .line 84
    sub-double/2addr v1, v3

    .line 85
    mul-double/2addr v13, v1

    .line 86
    add-double/2addr v13, v9

    .line 87
    add-double/2addr v1, v15

    .line 88
    add-double/2addr v13, v5

    .line 89
    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-nez v3, :cond_0

    .line 94
    .line 95
    invoke-static {v13, v14}, Ljava/lang/Double;->isNaN(D)Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-nez v3, :cond_0

    .line 100
    .line 101
    double-to-float v1, v1

    .line 102
    iput v1, v0, Landroid/graphics/PointF;->x:F

    .line 103
    .line 104
    double-to-float v1, v13

    .line 105
    iput v1, v0, Landroid/graphics/PointF;->y:F

    .line 106
    .line 107
    :cond_0
    return-void
.end method

.method private final j()F
    .locals 2

    .line 1
    iget-object v0, p0, Lo6/b;->b:Lcom/facebook/react/uimanager/k0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/facebook/react/uimanager/k0;->b(I)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 13
    .line 14
    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    return v0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method private final k(FF)F
    .locals 0

    .line 1
    sub-float/2addr p1, p2

    .line 2
    const/4 p2, 0x0

    .line 3
    invoke-static {p1, p2}, Lhb/g;->d(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method private final l(Ls6/f;F)Landroid/graphics/PathEffect;
    .locals 7

    .line 1
    sget-object v0, Lo6/b$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x4

    .line 14
    const/4 v3, 0x2

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x3

    .line 17
    if-eq p1, v3, :cond_1

    .line 18
    .line 19
    if-ne p1, v5, :cond_0

    .line 20
    .line 21
    new-instance p1, Landroid/graphics/DashPathEffect;

    .line 22
    .line 23
    new-array v2, v2, [F

    .line 24
    .line 25
    aput p2, v2, v1

    .line 26
    .line 27
    aput p2, v2, v0

    .line 28
    .line 29
    aput p2, v2, v3

    .line 30
    .line 31
    aput p2, v2, v5

    .line 32
    .line 33
    invoke-direct {p1, v2, v4}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 34
    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_0
    new-instance p1, LMa/n;

    .line 38
    .line 39
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p1

    .line 43
    :cond_1
    new-instance p1, Landroid/graphics/DashPathEffect;

    .line 44
    .line 45
    int-to-float v6, v5

    .line 46
    mul-float/2addr p2, v6

    .line 47
    new-array v2, v2, [F

    .line 48
    .line 49
    aput p2, v2, v1

    .line 50
    .line 51
    aput p2, v2, v0

    .line 52
    .line 53
    aput p2, v2, v3

    .line 54
    .line 55
    aput p2, v2, v5

    .line 56
    .line 57
    invoke-direct {p1, v2, v4}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 58
    .line 59
    .line 60
    return-object p1

    .line 61
    :cond_2
    const/4 p1, 0x0

    .line 62
    return-object p1
.end method

.method private final m(Ljava/lang/Object;)Leb/d;
    .locals 1

    .line 1
    new-instance v0, Lo6/b$b;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lo6/b$b;-><init>(Ljava/lang/Object;Lo6/b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private final n(II)I
    .locals 2

    .line 1
    const/16 v0, 0xff

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    return p1

    .line 6
    :cond_0
    const v0, 0xffffff

    .line 7
    .line 8
    .line 9
    if-nez p2, :cond_1

    .line 10
    .line 11
    and-int/2addr p1, v0

    .line 12
    return p1

    .line 13
    :cond_1
    shr-int/lit8 v1, p2, 0x7

    .line 14
    .line 15
    add-int/2addr p2, v1

    .line 16
    ushr-int/lit8 v1, p1, 0x18

    .line 17
    .line 18
    shr-int/lit8 p2, p2, 0x7

    .line 19
    .line 20
    mul-int/2addr v1, p2

    .line 21
    shr-int/lit8 p2, v1, 0x8

    .line 22
    .line 23
    shl-int/lit8 p2, p2, 0x18

    .line 24
    .line 25
    and-int/2addr p1, v0

    .line 26
    or-int/2addr p1, p2

    .line 27
    return p1
.end method

.method private final t()V
    .locals 46

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lo6/b;->m:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_f

    .line 8
    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    iput-boolean v1, v0, Lo6/b;->m:Z

    .line 11
    .line 12
    iget-object v2, v0, Lo6/b;->r:Landroid/graphics/Path;

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    new-instance v2, Landroid/graphics/Path;

    .line 17
    .line 18
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 19
    .line 20
    .line 21
    :cond_1
    iput-object v2, v0, Lo6/b;->r:Landroid/graphics/Path;

    .line 22
    .line 23
    iget-object v2, v0, Lo6/b;->q:Landroid/graphics/Path;

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    new-instance v2, Landroid/graphics/Path;

    .line 28
    .line 29
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 30
    .line 31
    .line 32
    :cond_2
    iput-object v2, v0, Lo6/b;->q:Landroid/graphics/Path;

    .line 33
    .line 34
    new-instance v2, Landroid/graphics/Path;

    .line 35
    .line 36
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v2, v0, Lo6/b;->o:Landroid/graphics/Path;

    .line 40
    .line 41
    iget-object v2, v0, Lo6/b;->w:Landroid/graphics/RectF;

    .line 42
    .line 43
    if-nez v2, :cond_3

    .line 44
    .line 45
    new-instance v2, Landroid/graphics/RectF;

    .line 46
    .line 47
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 48
    .line 49
    .line 50
    :cond_3
    iput-object v2, v0, Lo6/b;->w:Landroid/graphics/RectF;

    .line 51
    .line 52
    iget-object v2, v0, Lo6/b;->x:Landroid/graphics/RectF;

    .line 53
    .line 54
    if-nez v2, :cond_4

    .line 55
    .line 56
    new-instance v2, Landroid/graphics/RectF;

    .line 57
    .line 58
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 59
    .line 60
    .line 61
    :cond_4
    iput-object v2, v0, Lo6/b;->x:Landroid/graphics/RectF;

    .line 62
    .line 63
    iget-object v2, v0, Lo6/b;->y:Landroid/graphics/RectF;

    .line 64
    .line 65
    if-nez v2, :cond_5

    .line 66
    .line 67
    new-instance v2, Landroid/graphics/RectF;

    .line 68
    .line 69
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 70
    .line 71
    .line 72
    :cond_5
    iput-object v2, v0, Lo6/b;->y:Landroid/graphics/RectF;

    .line 73
    .line 74
    iget-object v2, v0, Lo6/b;->r:Landroid/graphics/Path;

    .line 75
    .line 76
    if-eqz v2, :cond_6

    .line 77
    .line 78
    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 79
    .line 80
    .line 81
    sget-object v2, LMa/D;->a:LMa/D;

    .line 82
    .line 83
    :cond_6
    iget-object v2, v0, Lo6/b;->q:Landroid/graphics/Path;

    .line 84
    .line 85
    if-eqz v2, :cond_7

    .line 86
    .line 87
    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 88
    .line 89
    .line 90
    sget-object v2, LMa/D;->a:LMa/D;

    .line 91
    .line 92
    :cond_7
    iget-object v2, v0, Lo6/b;->w:Landroid/graphics/RectF;

    .line 93
    .line 94
    if-eqz v2, :cond_8

    .line 95
    .line 96
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 101
    .line 102
    .line 103
    sget-object v2, LMa/D;->a:LMa/D;

    .line 104
    .line 105
    :cond_8
    iget-object v2, v0, Lo6/b;->x:Landroid/graphics/RectF;

    .line 106
    .line 107
    if-eqz v2, :cond_9

    .line 108
    .line 109
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 114
    .line 115
    .line 116
    sget-object v2, LMa/D;->a:LMa/D;

    .line 117
    .line 118
    :cond_9
    iget-object v2, v0, Lo6/b;->y:Landroid/graphics/RectF;

    .line 119
    .line 120
    if-eqz v2, :cond_a

    .line 121
    .line 122
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 127
    .line 128
    .line 129
    sget-object v2, LMa/D;->a:LMa/D;

    .line 130
    .line 131
    :cond_a
    invoke-direct {v0}, Lo6/b;->b()Landroid/graphics/RectF;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    iget-object v3, v0, Lo6/b;->g:Ls6/h;

    .line 136
    .line 137
    invoke-virtual {v3}, Ls6/h;->b()I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    const/4 v4, 0x0

    .line 146
    if-nez v3, :cond_b

    .line 147
    .line 148
    iget-object v3, v0, Lo6/b;->g:Ls6/h;

    .line 149
    .line 150
    invoke-virtual {v3}, Ls6/h;->d()I

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-nez v3, :cond_b

    .line 159
    .line 160
    iget-object v3, v0, Lo6/b;->g:Ls6/h;

    .line 161
    .line 162
    invoke-virtual {v3}, Ls6/h;->c()I

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    if-nez v3, :cond_b

    .line 171
    .line 172
    iget-object v3, v0, Lo6/b;->g:Ls6/h;

    .line 173
    .line 174
    invoke-virtual {v3}, Ls6/h;->a()I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-eqz v3, :cond_13

    .line 183
    .line 184
    :cond_b
    iget-object v3, v0, Lo6/b;->w:Landroid/graphics/RectF;

    .line 185
    .line 186
    if-eqz v3, :cond_d

    .line 187
    .line 188
    if-eqz v3, :cond_c

    .line 189
    .line 190
    iget v5, v3, Landroid/graphics/RectF;->top:F

    .line 191
    .line 192
    iget v6, v2, Landroid/graphics/RectF;->top:F

    .line 193
    .line 194
    add-float/2addr v5, v6

    .line 195
    goto :goto_0

    .line 196
    :cond_c
    move v5, v4

    .line 197
    :goto_0
    iput v5, v3, Landroid/graphics/RectF;->top:F

    .line 198
    .line 199
    sget-object v5, LMa/D;->a:LMa/D;

    .line 200
    .line 201
    :cond_d
    if-eqz v3, :cond_f

    .line 202
    .line 203
    if-eqz v3, :cond_e

    .line 204
    .line 205
    iget v5, v3, Landroid/graphics/RectF;->bottom:F

    .line 206
    .line 207
    iget v6, v2, Landroid/graphics/RectF;->bottom:F

    .line 208
    .line 209
    sub-float/2addr v5, v6

    .line 210
    goto :goto_1

    .line 211
    :cond_e
    move v5, v4

    .line 212
    :goto_1
    iput v5, v3, Landroid/graphics/RectF;->bottom:F

    .line 213
    .line 214
    sget-object v5, LMa/D;->a:LMa/D;

    .line 215
    .line 216
    :cond_f
    if-eqz v3, :cond_11

    .line 217
    .line 218
    if-eqz v3, :cond_10

    .line 219
    .line 220
    iget v5, v3, Landroid/graphics/RectF;->left:F

    .line 221
    .line 222
    iget v6, v2, Landroid/graphics/RectF;->left:F

    .line 223
    .line 224
    add-float/2addr v5, v6

    .line 225
    goto :goto_2

    .line 226
    :cond_10
    move v5, v4

    .line 227
    :goto_2
    iput v5, v3, Landroid/graphics/RectF;->left:F

    .line 228
    .line 229
    sget-object v5, LMa/D;->a:LMa/D;

    .line 230
    .line 231
    :cond_11
    if-eqz v3, :cond_13

    .line 232
    .line 233
    if-eqz v3, :cond_12

    .line 234
    .line 235
    iget v5, v3, Landroid/graphics/RectF;->right:F

    .line 236
    .line 237
    iget v6, v2, Landroid/graphics/RectF;->right:F

    .line 238
    .line 239
    sub-float/2addr v5, v6

    .line 240
    goto :goto_3

    .line 241
    :cond_12
    move v5, v4

    .line 242
    :goto_3
    iput v5, v3, Landroid/graphics/RectF;->right:F

    .line 243
    .line 244
    sget-object v3, LMa/D;->a:LMa/D;

    .line 245
    .line 246
    :cond_13
    iget-object v3, v0, Lo6/b;->y:Landroid/graphics/RectF;

    .line 247
    .line 248
    const/high16 v5, 0x3f000000    # 0.5f

    .line 249
    .line 250
    if-eqz v3, :cond_15

    .line 251
    .line 252
    if-eqz v3, :cond_14

    .line 253
    .line 254
    iget v6, v3, Landroid/graphics/RectF;->top:F

    .line 255
    .line 256
    iget v7, v2, Landroid/graphics/RectF;->top:F

    .line 257
    .line 258
    mul-float/2addr v7, v5

    .line 259
    add-float/2addr v6, v7

    .line 260
    goto :goto_4

    .line 261
    :cond_14
    move v6, v4

    .line 262
    :goto_4
    iput v6, v3, Landroid/graphics/RectF;->top:F

    .line 263
    .line 264
    sget-object v6, LMa/D;->a:LMa/D;

    .line 265
    .line 266
    :cond_15
    if-eqz v3, :cond_17

    .line 267
    .line 268
    if-eqz v3, :cond_16

    .line 269
    .line 270
    iget v6, v3, Landroid/graphics/RectF;->bottom:F

    .line 271
    .line 272
    iget v7, v2, Landroid/graphics/RectF;->bottom:F

    .line 273
    .line 274
    mul-float/2addr v7, v5

    .line 275
    sub-float/2addr v6, v7

    .line 276
    goto :goto_5

    .line 277
    :cond_16
    move v6, v4

    .line 278
    :goto_5
    iput v6, v3, Landroid/graphics/RectF;->bottom:F

    .line 279
    .line 280
    sget-object v6, LMa/D;->a:LMa/D;

    .line 281
    .line 282
    :cond_17
    if-eqz v3, :cond_19

    .line 283
    .line 284
    if-eqz v3, :cond_18

    .line 285
    .line 286
    iget v6, v3, Landroid/graphics/RectF;->left:F

    .line 287
    .line 288
    iget v7, v2, Landroid/graphics/RectF;->left:F

    .line 289
    .line 290
    mul-float/2addr v7, v5

    .line 291
    add-float/2addr v6, v7

    .line 292
    goto :goto_6

    .line 293
    :cond_18
    move v6, v4

    .line 294
    :goto_6
    iput v6, v3, Landroid/graphics/RectF;->left:F

    .line 295
    .line 296
    sget-object v6, LMa/D;->a:LMa/D;

    .line 297
    .line 298
    :cond_19
    if-eqz v3, :cond_1b

    .line 299
    .line 300
    if-eqz v3, :cond_1a

    .line 301
    .line 302
    iget v6, v3, Landroid/graphics/RectF;->right:F

    .line 303
    .line 304
    iget v7, v2, Landroid/graphics/RectF;->right:F

    .line 305
    .line 306
    mul-float/2addr v7, v5

    .line 307
    sub-float/2addr v6, v7

    .line 308
    goto :goto_7

    .line 309
    :cond_1a
    move v6, v4

    .line 310
    :goto_7
    iput v6, v3, Landroid/graphics/RectF;->right:F

    .line 311
    .line 312
    sget-object v3, LMa/D;->a:LMa/D;

    .line 313
    .line 314
    :cond_1b
    iget-object v3, v0, Lo6/b;->c:Ls6/e;

    .line 315
    .line 316
    if-eqz v3, :cond_1e

    .line 317
    .line 318
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    .line 319
    .line 320
    .line 321
    move-result v6

    .line 322
    iget-object v7, v0, Lo6/b;->a:Landroid/content/Context;

    .line 323
    .line 324
    iget-object v8, v0, Lo6/b;->x:Landroid/graphics/RectF;

    .line 325
    .line 326
    if-eqz v8, :cond_1c

    .line 327
    .line 328
    invoke-virtual {v8}, Landroid/graphics/RectF;->width()F

    .line 329
    .line 330
    .line 331
    move-result v8

    .line 332
    sget-object v9, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    .line 333
    .line 334
    invoke-virtual {v9, v8}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 335
    .line 336
    .line 337
    move-result v8

    .line 338
    goto :goto_8

    .line 339
    :cond_1c
    move v8, v4

    .line 340
    :goto_8
    iget-object v9, v0, Lo6/b;->x:Landroid/graphics/RectF;

    .line 341
    .line 342
    if-eqz v9, :cond_1d

    .line 343
    .line 344
    invoke-virtual {v9}, Landroid/graphics/RectF;->height()F

    .line 345
    .line 346
    .line 347
    move-result v9

    .line 348
    sget-object v10, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    .line 349
    .line 350
    invoke-virtual {v10, v9}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 351
    .line 352
    .line 353
    move-result v9

    .line 354
    goto :goto_9

    .line 355
    :cond_1d
    move v9, v4

    .line 356
    :goto_9
    invoke-virtual {v3, v6, v7, v8, v9}, Ls6/e;->d(ILandroid/content/Context;FF)Ls6/k;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    goto :goto_a

    .line 361
    :cond_1e
    const/4 v3, 0x0

    .line 362
    :goto_a
    iput-object v3, v0, Lo6/b;->h:Ls6/k;

    .line 363
    .line 364
    if-eqz v3, :cond_1f

    .line 365
    .line 366
    invoke-virtual {v3}, Ls6/k;->c()Ls6/l;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    if-eqz v3, :cond_1f

    .line 371
    .line 372
    invoke-virtual {v3}, Ls6/l;->c()Ls6/l;

    .line 373
    .line 374
    .line 375
    move-result-object v3

    .line 376
    if-nez v3, :cond_20

    .line 377
    .line 378
    :cond_1f
    new-instance v3, Ls6/l;

    .line 379
    .line 380
    invoke-direct {v3, v4, v4}, Ls6/l;-><init>(FF)V

    .line 381
    .line 382
    .line 383
    :cond_20
    iget-object v6, v0, Lo6/b;->h:Ls6/k;

    .line 384
    .line 385
    if-eqz v6, :cond_21

    .line 386
    .line 387
    invoke-virtual {v6}, Ls6/k;->d()Ls6/l;

    .line 388
    .line 389
    .line 390
    move-result-object v6

    .line 391
    if-eqz v6, :cond_21

    .line 392
    .line 393
    invoke-virtual {v6}, Ls6/l;->c()Ls6/l;

    .line 394
    .line 395
    .line 396
    move-result-object v6

    .line 397
    if-nez v6, :cond_22

    .line 398
    .line 399
    :cond_21
    new-instance v6, Ls6/l;

    .line 400
    .line 401
    invoke-direct {v6, v4, v4}, Ls6/l;-><init>(FF)V

    .line 402
    .line 403
    .line 404
    :cond_22
    iget-object v7, v0, Lo6/b;->h:Ls6/k;

    .line 405
    .line 406
    if-eqz v7, :cond_23

    .line 407
    .line 408
    invoke-virtual {v7}, Ls6/k;->a()Ls6/l;

    .line 409
    .line 410
    .line 411
    move-result-object v7

    .line 412
    if-eqz v7, :cond_23

    .line 413
    .line 414
    invoke-virtual {v7}, Ls6/l;->c()Ls6/l;

    .line 415
    .line 416
    .line 417
    move-result-object v7

    .line 418
    if-nez v7, :cond_24

    .line 419
    .line 420
    :cond_23
    new-instance v7, Ls6/l;

    .line 421
    .line 422
    invoke-direct {v7, v4, v4}, Ls6/l;-><init>(FF)V

    .line 423
    .line 424
    .line 425
    :cond_24
    iget-object v8, v0, Lo6/b;->h:Ls6/k;

    .line 426
    .line 427
    if-eqz v8, :cond_25

    .line 428
    .line 429
    invoke-virtual {v8}, Ls6/k;->b()Ls6/l;

    .line 430
    .line 431
    .line 432
    move-result-object v8

    .line 433
    if-eqz v8, :cond_25

    .line 434
    .line 435
    invoke-virtual {v8}, Ls6/l;->c()Ls6/l;

    .line 436
    .line 437
    .line 438
    move-result-object v8

    .line 439
    if-nez v8, :cond_26

    .line 440
    .line 441
    :cond_25
    new-instance v8, Ls6/l;

    .line 442
    .line 443
    invoke-direct {v8, v4, v4}, Ls6/l;-><init>(FF)V

    .line 444
    .line 445
    .line 446
    :cond_26
    invoke-virtual {v3}, Ls6/l;->a()F

    .line 447
    .line 448
    .line 449
    move-result v9

    .line 450
    iget v10, v2, Landroid/graphics/RectF;->left:F

    .line 451
    .line 452
    invoke-direct {v0, v9, v10}, Lo6/b;->k(FF)F

    .line 453
    .line 454
    .line 455
    move-result v9

    .line 456
    invoke-virtual {v3}, Ls6/l;->b()F

    .line 457
    .line 458
    .line 459
    move-result v10

    .line 460
    iget v11, v2, Landroid/graphics/RectF;->top:F

    .line 461
    .line 462
    invoke-direct {v0, v10, v11}, Lo6/b;->k(FF)F

    .line 463
    .line 464
    .line 465
    move-result v10

    .line 466
    invoke-virtual {v6}, Ls6/l;->a()F

    .line 467
    .line 468
    .line 469
    move-result v11

    .line 470
    iget v12, v2, Landroid/graphics/RectF;->right:F

    .line 471
    .line 472
    invoke-direct {v0, v11, v12}, Lo6/b;->k(FF)F

    .line 473
    .line 474
    .line 475
    move-result v18

    .line 476
    invoke-virtual {v6}, Ls6/l;->b()F

    .line 477
    .line 478
    .line 479
    move-result v11

    .line 480
    iget v12, v2, Landroid/graphics/RectF;->top:F

    .line 481
    .line 482
    invoke-direct {v0, v11, v12}, Lo6/b;->k(FF)F

    .line 483
    .line 484
    .line 485
    move-result v19

    .line 486
    invoke-virtual {v8}, Ls6/l;->a()F

    .line 487
    .line 488
    .line 489
    move-result v11

    .line 490
    iget v12, v2, Landroid/graphics/RectF;->right:F

    .line 491
    .line 492
    invoke-direct {v0, v11, v12}, Lo6/b;->k(FF)F

    .line 493
    .line 494
    .line 495
    move-result v20

    .line 496
    invoke-virtual {v8}, Ls6/l;->b()F

    .line 497
    .line 498
    .line 499
    move-result v11

    .line 500
    iget v12, v2, Landroid/graphics/RectF;->bottom:F

    .line 501
    .line 502
    invoke-direct {v0, v11, v12}, Lo6/b;->k(FF)F

    .line 503
    .line 504
    .line 505
    move-result v21

    .line 506
    invoke-virtual {v7}, Ls6/l;->a()F

    .line 507
    .line 508
    .line 509
    move-result v11

    .line 510
    iget v12, v2, Landroid/graphics/RectF;->left:F

    .line 511
    .line 512
    invoke-direct {v0, v11, v12}, Lo6/b;->k(FF)F

    .line 513
    .line 514
    .line 515
    move-result v22

    .line 516
    invoke-virtual {v7}, Ls6/l;->b()F

    .line 517
    .line 518
    .line 519
    move-result v11

    .line 520
    iget v12, v2, Landroid/graphics/RectF;->bottom:F

    .line 521
    .line 522
    invoke-direct {v0, v11, v12}, Lo6/b;->k(FF)F

    .line 523
    .line 524
    .line 525
    move-result v23

    .line 526
    iget-object v11, v0, Lo6/b;->w:Landroid/graphics/RectF;

    .line 527
    .line 528
    const/4 v13, 0x6

    .line 529
    const/4 v14, 0x5

    .line 530
    const/4 v15, 0x4

    .line 531
    const/16 v16, 0x3

    .line 532
    .line 533
    move/from16 v17, v1

    .line 534
    .line 535
    const/16 v4, 0x8

    .line 536
    .line 537
    const/16 v25, 0x1

    .line 538
    .line 539
    const/4 v1, 0x2

    .line 540
    move/from16 v26, v5

    .line 541
    .line 542
    if-eqz v11, :cond_27

    .line 543
    .line 544
    iget-object v5, v0, Lo6/b;->r:Landroid/graphics/Path;

    .line 545
    .line 546
    if-eqz v5, :cond_27

    .line 547
    .line 548
    const/16 v27, 0x7

    .line 549
    .line 550
    new-array v12, v4, [F

    .line 551
    .line 552
    aput v9, v12, v17

    .line 553
    .line 554
    aput v10, v12, v25

    .line 555
    .line 556
    aput v18, v12, v1

    .line 557
    .line 558
    aput v19, v12, v16

    .line 559
    .line 560
    aput v20, v12, v15

    .line 561
    .line 562
    aput v21, v12, v14

    .line 563
    .line 564
    aput v22, v12, v13

    .line 565
    .line 566
    aput v23, v12, v27

    .line 567
    .line 568
    move/from16 v28, v13

    .line 569
    .line 570
    sget-object v13, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 571
    .line 572
    invoke-virtual {v5, v11, v12, v13}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 573
    .line 574
    .line 575
    sget-object v5, LMa/D;->a:LMa/D;

    .line 576
    .line 577
    goto :goto_b

    .line 578
    :cond_27
    move/from16 v28, v13

    .line 579
    .line 580
    const/16 v27, 0x7

    .line 581
    .line 582
    :goto_b
    iget-object v5, v0, Lo6/b;->x:Landroid/graphics/RectF;

    .line 583
    .line 584
    if-eqz v5, :cond_28

    .line 585
    .line 586
    iget-object v11, v0, Lo6/b;->q:Landroid/graphics/Path;

    .line 587
    .line 588
    if-eqz v11, :cond_28

    .line 589
    .line 590
    invoke-virtual {v3}, Ls6/l;->a()F

    .line 591
    .line 592
    .line 593
    move-result v12

    .line 594
    invoke-virtual {v3}, Ls6/l;->b()F

    .line 595
    .line 596
    .line 597
    move-result v13

    .line 598
    invoke-virtual {v6}, Ls6/l;->a()F

    .line 599
    .line 600
    .line 601
    move-result v29

    .line 602
    invoke-virtual {v6}, Ls6/l;->b()F

    .line 603
    .line 604
    .line 605
    move-result v30

    .line 606
    invoke-virtual {v8}, Ls6/l;->a()F

    .line 607
    .line 608
    .line 609
    move-result v31

    .line 610
    invoke-virtual {v8}, Ls6/l;->b()F

    .line 611
    .line 612
    .line 613
    move-result v32

    .line 614
    invoke-virtual {v7}, Ls6/l;->a()F

    .line 615
    .line 616
    .line 617
    move-result v33

    .line 618
    invoke-virtual {v7}, Ls6/l;->b()F

    .line 619
    .line 620
    .line 621
    move-result v34

    .line 622
    move/from16 v35, v14

    .line 623
    .line 624
    new-array v14, v4, [F

    .line 625
    .line 626
    aput v12, v14, v17

    .line 627
    .line 628
    aput v13, v14, v25

    .line 629
    .line 630
    aput v29, v14, v1

    .line 631
    .line 632
    aput v30, v14, v16

    .line 633
    .line 634
    aput v31, v14, v15

    .line 635
    .line 636
    aput v32, v14, v35

    .line 637
    .line 638
    aput v33, v14, v28

    .line 639
    .line 640
    aput v34, v14, v27

    .line 641
    .line 642
    sget-object v12, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 643
    .line 644
    invoke-virtual {v11, v5, v14, v12}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 645
    .line 646
    .line 647
    sget-object v5, LMa/D;->a:LMa/D;

    .line 648
    .line 649
    goto :goto_c

    .line 650
    :cond_28
    move/from16 v35, v14

    .line 651
    .line 652
    :goto_c
    iget-object v5, v0, Lo6/b;->b:Lcom/facebook/react/uimanager/k0;

    .line 653
    .line 654
    if-eqz v5, :cond_29

    .line 655
    .line 656
    invoke-virtual {v5, v4}, Lcom/facebook/react/uimanager/k0;->a(I)F

    .line 657
    .line 658
    .line 659
    move-result v5

    .line 660
    const/high16 v11, 0x40000000    # 2.0f

    .line 661
    .line 662
    div-float/2addr v5, v11

    .line 663
    goto :goto_d

    .line 664
    :cond_29
    const/4 v5, 0x0

    .line 665
    :goto_d
    iget-object v11, v0, Lo6/b;->o:Landroid/graphics/Path;

    .line 666
    .line 667
    if-eqz v11, :cond_2a

    .line 668
    .line 669
    new-instance v12, Landroid/graphics/RectF;

    .line 670
    .line 671
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 672
    .line 673
    .line 674
    move-result-object v13

    .line 675
    invoke-direct {v12, v13}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    .line 676
    .line 677
    .line 678
    invoke-virtual {v3}, Ls6/l;->a()F

    .line 679
    .line 680
    .line 681
    move-result v13

    .line 682
    add-float/2addr v13, v5

    .line 683
    invoke-virtual {v3}, Ls6/l;->b()F

    .line 684
    .line 685
    .line 686
    move-result v14

    .line 687
    add-float/2addr v14, v5

    .line 688
    invoke-virtual {v6}, Ls6/l;->a()F

    .line 689
    .line 690
    .line 691
    move-result v24

    .line 692
    add-float v24, v24, v5

    .line 693
    .line 694
    invoke-virtual {v6}, Ls6/l;->b()F

    .line 695
    .line 696
    .line 697
    move-result v29

    .line 698
    add-float v29, v29, v5

    .line 699
    .line 700
    invoke-virtual {v8}, Ls6/l;->a()F

    .line 701
    .line 702
    .line 703
    move-result v30

    .line 704
    add-float v30, v30, v5

    .line 705
    .line 706
    invoke-virtual {v8}, Ls6/l;->b()F

    .line 707
    .line 708
    .line 709
    move-result v31

    .line 710
    add-float v31, v31, v5

    .line 711
    .line 712
    invoke-virtual {v7}, Ls6/l;->a()F

    .line 713
    .line 714
    .line 715
    move-result v32

    .line 716
    add-float v32, v32, v5

    .line 717
    .line 718
    invoke-virtual {v7}, Ls6/l;->b()F

    .line 719
    .line 720
    .line 721
    move-result v33

    .line 722
    add-float v33, v33, v5

    .line 723
    .line 724
    new-array v5, v4, [F

    .line 725
    .line 726
    aput v13, v5, v17

    .line 727
    .line 728
    aput v14, v5, v25

    .line 729
    .line 730
    aput v24, v5, v1

    .line 731
    .line 732
    aput v29, v5, v16

    .line 733
    .line 734
    aput v30, v5, v15

    .line 735
    .line 736
    aput v31, v5, v35

    .line 737
    .line 738
    aput v32, v5, v28

    .line 739
    .line 740
    aput v33, v5, v27

    .line 741
    .line 742
    sget-object v13, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 743
    .line 744
    invoke-virtual {v11, v12, v5, v13}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 745
    .line 746
    .line 747
    sget-object v5, LMa/D;->a:LMa/D;

    .line 748
    .line 749
    :cond_2a
    iget-object v5, v0, Lo6/b;->h:Ls6/k;

    .line 750
    .line 751
    if-eqz v5, :cond_2c

    .line 752
    .line 753
    invoke-virtual {v5}, Ls6/k;->f()Z

    .line 754
    .line 755
    .line 756
    move-result v5

    .line 757
    move/from16 v11, v25

    .line 758
    .line 759
    if-ne v5, v11, :cond_2c

    .line 760
    .line 761
    :cond_2b
    move/from16 v29, v1

    .line 762
    .line 763
    goto/16 :goto_e

    .line 764
    .line 765
    :cond_2c
    iget-object v5, v0, Lo6/b;->p:Landroid/graphics/Path;

    .line 766
    .line 767
    if-nez v5, :cond_2d

    .line 768
    .line 769
    new-instance v5, Landroid/graphics/Path;

    .line 770
    .line 771
    invoke-direct {v5}, Landroid/graphics/Path;-><init>()V

    .line 772
    .line 773
    .line 774
    :cond_2d
    iput-object v5, v0, Lo6/b;->p:Landroid/graphics/Path;

    .line 775
    .line 776
    invoke-virtual {v5}, Landroid/graphics/Path;->reset()V

    .line 777
    .line 778
    .line 779
    sget-object v5, LMa/D;->a:LMa/D;

    .line 780
    .line 781
    iget-object v5, v0, Lo6/b;->y:Landroid/graphics/RectF;

    .line 782
    .line 783
    if-eqz v5, :cond_2b

    .line 784
    .line 785
    iget-object v11, v0, Lo6/b;->p:Landroid/graphics/Path;

    .line 786
    .line 787
    if-eqz v11, :cond_2b

    .line 788
    .line 789
    invoke-virtual {v3}, Ls6/l;->a()F

    .line 790
    .line 791
    .line 792
    move-result v12

    .line 793
    iget v13, v2, Landroid/graphics/RectF;->left:F

    .line 794
    .line 795
    mul-float v13, v13, v26

    .line 796
    .line 797
    sub-float/2addr v12, v13

    .line 798
    invoke-virtual {v3}, Ls6/l;->b()F

    .line 799
    .line 800
    .line 801
    move-result v3

    .line 802
    iget v13, v2, Landroid/graphics/RectF;->top:F

    .line 803
    .line 804
    mul-float v13, v13, v26

    .line 805
    .line 806
    sub-float/2addr v3, v13

    .line 807
    invoke-virtual {v6}, Ls6/l;->a()F

    .line 808
    .line 809
    .line 810
    move-result v13

    .line 811
    iget v14, v2, Landroid/graphics/RectF;->right:F

    .line 812
    .line 813
    mul-float v14, v14, v26

    .line 814
    .line 815
    sub-float/2addr v13, v14

    .line 816
    invoke-virtual {v6}, Ls6/l;->b()F

    .line 817
    .line 818
    .line 819
    move-result v6

    .line 820
    iget v14, v2, Landroid/graphics/RectF;->top:F

    .line 821
    .line 822
    mul-float v14, v14, v26

    .line 823
    .line 824
    sub-float/2addr v6, v14

    .line 825
    invoke-virtual {v8}, Ls6/l;->a()F

    .line 826
    .line 827
    .line 828
    move-result v14

    .line 829
    move/from16 v24, v15

    .line 830
    .line 831
    iget v15, v2, Landroid/graphics/RectF;->right:F

    .line 832
    .line 833
    mul-float v15, v15, v26

    .line 834
    .line 835
    sub-float/2addr v14, v15

    .line 836
    invoke-virtual {v8}, Ls6/l;->b()F

    .line 837
    .line 838
    .line 839
    move-result v8

    .line 840
    iget v15, v2, Landroid/graphics/RectF;->bottom:F

    .line 841
    .line 842
    mul-float v15, v15, v26

    .line 843
    .line 844
    sub-float/2addr v8, v15

    .line 845
    invoke-virtual {v7}, Ls6/l;->a()F

    .line 846
    .line 847
    .line 848
    move-result v15

    .line 849
    move/from16 v29, v1

    .line 850
    .line 851
    iget v1, v2, Landroid/graphics/RectF;->left:F

    .line 852
    .line 853
    mul-float v1, v1, v26

    .line 854
    .line 855
    sub-float/2addr v15, v1

    .line 856
    invoke-virtual {v7}, Ls6/l;->b()F

    .line 857
    .line 858
    .line 859
    move-result v1

    .line 860
    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    .line 861
    .line 862
    mul-float v2, v2, v26

    .line 863
    .line 864
    sub-float/2addr v1, v2

    .line 865
    new-array v2, v4, [F

    .line 866
    .line 867
    aput v12, v2, v17

    .line 868
    .line 869
    const/16 v25, 0x1

    .line 870
    .line 871
    aput v3, v2, v25

    .line 872
    .line 873
    aput v13, v2, v29

    .line 874
    .line 875
    aput v6, v2, v16

    .line 876
    .line 877
    aput v14, v2, v24

    .line 878
    .line 879
    aput v8, v2, v35

    .line 880
    .line 881
    aput v15, v2, v28

    .line 882
    .line 883
    aput v1, v2, v27

    .line 884
    .line 885
    sget-object v1, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 886
    .line 887
    invoke-virtual {v11, v5, v2, v1}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 888
    .line 889
    .line 890
    sget-object v1, LMa/D;->a:LMa/D;

    .line 891
    .line 892
    :goto_e
    iget-object v1, v0, Lo6/b;->w:Landroid/graphics/RectF;

    .line 893
    .line 894
    iget-object v2, v0, Lo6/b;->x:Landroid/graphics/RectF;

    .line 895
    .line 896
    if-eqz v1, :cond_32

    .line 897
    .line 898
    if-eqz v2, :cond_32

    .line 899
    .line 900
    iget-object v3, v0, Lo6/b;->u:Landroid/graphics/PointF;

    .line 901
    .line 902
    if-nez v3, :cond_2e

    .line 903
    .line 904
    new-instance v3, Landroid/graphics/PointF;

    .line 905
    .line 906
    invoke-direct {v3}, Landroid/graphics/PointF;-><init>()V

    .line 907
    .line 908
    .line 909
    :cond_2e
    iput-object v3, v0, Lo6/b;->u:Landroid/graphics/PointF;

    .line 910
    .line 911
    iget v4, v1, Landroid/graphics/RectF;->left:F

    .line 912
    .line 913
    iput v4, v3, Landroid/graphics/PointF;->x:F

    .line 914
    .line 915
    sget-object v4, LMa/D;->a:LMa/D;

    .line 916
    .line 917
    iget v4, v1, Landroid/graphics/RectF;->top:F

    .line 918
    .line 919
    iput v4, v3, Landroid/graphics/PointF;->y:F

    .line 920
    .line 921
    sget-object v4, LMa/D;->a:LMa/D;

    .line 922
    .line 923
    iget v4, v1, Landroid/graphics/RectF;->left:F

    .line 924
    .line 925
    float-to-double v5, v4

    .line 926
    iget v7, v1, Landroid/graphics/RectF;->top:F

    .line 927
    .line 928
    float-to-double v11, v7

    .line 929
    move/from16 v8, v29

    .line 930
    .line 931
    int-to-float v13, v8

    .line 932
    mul-float/2addr v9, v13

    .line 933
    add-float/2addr v9, v4

    .line 934
    float-to-double v14, v9

    .line 935
    mul-float/2addr v13, v10

    .line 936
    add-float/2addr v13, v7

    .line 937
    float-to-double v9, v13

    .line 938
    iget v13, v2, Landroid/graphics/RectF;->left:F

    .line 939
    .line 940
    move-wide/from16 v16, v9

    .line 941
    .line 942
    float-to-double v8, v13

    .line 943
    iget v10, v2, Landroid/graphics/RectF;->top:F

    .line 944
    .line 945
    move-object v13, v1

    .line 946
    float-to-double v0, v10

    .line 947
    move-wide/from16 v24, v0

    .line 948
    .line 949
    float-to-double v0, v4

    .line 950
    move-wide/from16 v26, v0

    .line 951
    .line 952
    float-to-double v0, v7

    .line 953
    move-object/from16 v37, v2

    .line 954
    .line 955
    move-wide v9, v8

    .line 956
    move-object/from16 v36, v13

    .line 957
    .line 958
    move-wide/from16 v7, v16

    .line 959
    .line 960
    move-object/from16 v17, v3

    .line 961
    .line 962
    move-wide v3, v11

    .line 963
    move-wide/from16 v11, v24

    .line 964
    .line 965
    move-wide/from16 v42, v0

    .line 966
    .line 967
    move-object/from16 v0, p0

    .line 968
    .line 969
    move-wide v1, v5

    .line 970
    move-wide v5, v14

    .line 971
    move-wide/from16 v13, v26

    .line 972
    .line 973
    move-wide/from16 v15, v42

    .line 974
    .line 975
    invoke-direct/range {v0 .. v17}, Lo6/b;->i(DDDDDDDDLandroid/graphics/PointF;)V

    .line 976
    .line 977
    .line 978
    sget-object v1, LMa/D;->a:LMa/D;

    .line 979
    .line 980
    iget-object v1, v0, Lo6/b;->s:Landroid/graphics/PointF;

    .line 981
    .line 982
    if-nez v1, :cond_2f

    .line 983
    .line 984
    new-instance v1, Landroid/graphics/PointF;

    .line 985
    .line 986
    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    .line 987
    .line 988
    .line 989
    :cond_2f
    iput-object v1, v0, Lo6/b;->s:Landroid/graphics/PointF;

    .line 990
    .line 991
    move-object/from16 v2, v36

    .line 992
    .line 993
    iget v3, v2, Landroid/graphics/RectF;->left:F

    .line 994
    .line 995
    iput v3, v1, Landroid/graphics/PointF;->x:F

    .line 996
    .line 997
    sget-object v3, LMa/D;->a:LMa/D;

    .line 998
    .line 999
    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    .line 1000
    .line 1001
    iput v3, v1, Landroid/graphics/PointF;->y:F

    .line 1002
    .line 1003
    sget-object v3, LMa/D;->a:LMa/D;

    .line 1004
    .line 1005
    iget v3, v2, Landroid/graphics/RectF;->left:F

    .line 1006
    .line 1007
    float-to-double v4, v3

    .line 1008
    iget v6, v2, Landroid/graphics/RectF;->bottom:F

    .line 1009
    .line 1010
    const/4 v7, 0x2

    .line 1011
    int-to-float v8, v7

    .line 1012
    mul-float v23, v23, v8

    .line 1013
    .line 1014
    sub-float v9, v6, v23

    .line 1015
    .line 1016
    float-to-double v9, v9

    .line 1017
    mul-float v8, v8, v22

    .line 1018
    .line 1019
    add-float/2addr v8, v3

    .line 1020
    float-to-double v11, v8

    .line 1021
    move/from16 v29, v7

    .line 1022
    .line 1023
    float-to-double v7, v6

    .line 1024
    move-object/from16 v13, v37

    .line 1025
    .line 1026
    iget v14, v13, Landroid/graphics/RectF;->left:F

    .line 1027
    .line 1028
    float-to-double v14, v14

    .line 1029
    iget v0, v13, Landroid/graphics/RectF;->bottom:F

    .line 1030
    .line 1031
    move-object/from16 v17, v1

    .line 1032
    .line 1033
    float-to-double v0, v0

    .line 1034
    move-wide/from16 v22, v0

    .line 1035
    .line 1036
    float-to-double v0, v3

    .line 1037
    move-wide/from16 v24, v0

    .line 1038
    .line 1039
    float-to-double v0, v6

    .line 1040
    move-object/from16 v38, v2

    .line 1041
    .line 1042
    move-object/from16 v39, v13

    .line 1043
    .line 1044
    move-wide/from16 v42, v0

    .line 1045
    .line 1046
    move-object/from16 v0, p0

    .line 1047
    .line 1048
    move-wide v1, v4

    .line 1049
    move-wide v3, v9

    .line 1050
    move-wide v5, v11

    .line 1051
    move-wide v9, v14

    .line 1052
    move-wide/from16 v11, v22

    .line 1053
    .line 1054
    move-wide/from16 v13, v24

    .line 1055
    .line 1056
    move-wide/from16 v15, v42

    .line 1057
    .line 1058
    invoke-direct/range {v0 .. v17}, Lo6/b;->i(DDDDDDDDLandroid/graphics/PointF;)V

    .line 1059
    .line 1060
    .line 1061
    sget-object v1, LMa/D;->a:LMa/D;

    .line 1062
    .line 1063
    iget-object v1, v0, Lo6/b;->v:Landroid/graphics/PointF;

    .line 1064
    .line 1065
    if-nez v1, :cond_30

    .line 1066
    .line 1067
    new-instance v1, Landroid/graphics/PointF;

    .line 1068
    .line 1069
    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    .line 1070
    .line 1071
    .line 1072
    :cond_30
    iput-object v1, v0, Lo6/b;->v:Landroid/graphics/PointF;

    .line 1073
    .line 1074
    move-object/from16 v2, v38

    .line 1075
    .line 1076
    iget v3, v2, Landroid/graphics/RectF;->right:F

    .line 1077
    .line 1078
    iput v3, v1, Landroid/graphics/PointF;->x:F

    .line 1079
    .line 1080
    sget-object v3, LMa/D;->a:LMa/D;

    .line 1081
    .line 1082
    iget v3, v2, Landroid/graphics/RectF;->top:F

    .line 1083
    .line 1084
    iput v3, v1, Landroid/graphics/PointF;->y:F

    .line 1085
    .line 1086
    sget-object v3, LMa/D;->a:LMa/D;

    .line 1087
    .line 1088
    iget v3, v2, Landroid/graphics/RectF;->right:F

    .line 1089
    .line 1090
    const/4 v4, 0x2

    .line 1091
    int-to-float v5, v4

    .line 1092
    mul-float v18, v18, v5

    .line 1093
    .line 1094
    sub-float v6, v3, v18

    .line 1095
    .line 1096
    float-to-double v6, v6

    .line 1097
    iget v8, v2, Landroid/graphics/RectF;->top:F

    .line 1098
    .line 1099
    float-to-double v9, v8

    .line 1100
    move-object/from16 v17, v1

    .line 1101
    .line 1102
    move-object/from16 v36, v2

    .line 1103
    .line 1104
    move-wide v1, v6

    .line 1105
    move v7, v5

    .line 1106
    float-to-double v5, v3

    .line 1107
    mul-float v7, v7, v19

    .line 1108
    .line 1109
    add-float/2addr v7, v8

    .line 1110
    float-to-double v11, v7

    .line 1111
    move-object/from16 v7, v39

    .line 1112
    .line 1113
    iget v13, v7, Landroid/graphics/RectF;->right:F

    .line 1114
    .line 1115
    float-to-double v13, v13

    .line 1116
    iget v15, v7, Landroid/graphics/RectF;->top:F

    .line 1117
    .line 1118
    move-wide/from16 v18, v5

    .line 1119
    .line 1120
    float-to-double v4, v15

    .line 1121
    move-wide v15, v1

    .line 1122
    float-to-double v0, v3

    .line 1123
    float-to-double v2, v8

    .line 1124
    move-object/from16 v41, v7

    .line 1125
    .line 1126
    move-wide v7, v11

    .line 1127
    move-object/from16 v40, v36

    .line 1128
    .line 1129
    move-wide v11, v4

    .line 1130
    move-wide/from16 v5, v18

    .line 1131
    .line 1132
    move-wide/from16 v42, v0

    .line 1133
    .line 1134
    move-object/from16 v0, p0

    .line 1135
    .line 1136
    move-wide/from16 v44, v13

    .line 1137
    .line 1138
    move-wide/from16 v13, v42

    .line 1139
    .line 1140
    move-wide/from16 v42, v15

    .line 1141
    .line 1142
    move-wide v15, v2

    .line 1143
    move-wide v3, v9

    .line 1144
    move-wide/from16 v9, v44

    .line 1145
    .line 1146
    move-wide/from16 v1, v42

    .line 1147
    .line 1148
    invoke-direct/range {v0 .. v17}, Lo6/b;->i(DDDDDDDDLandroid/graphics/PointF;)V

    .line 1149
    .line 1150
    .line 1151
    sget-object v1, LMa/D;->a:LMa/D;

    .line 1152
    .line 1153
    iget-object v1, v0, Lo6/b;->t:Landroid/graphics/PointF;

    .line 1154
    .line 1155
    if-nez v1, :cond_31

    .line 1156
    .line 1157
    new-instance v1, Landroid/graphics/PointF;

    .line 1158
    .line 1159
    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    .line 1160
    .line 1161
    .line 1162
    :cond_31
    iput-object v1, v0, Lo6/b;->t:Landroid/graphics/PointF;

    .line 1163
    .line 1164
    move-object/from16 v2, v40

    .line 1165
    .line 1166
    iget v3, v2, Landroid/graphics/RectF;->right:F

    .line 1167
    .line 1168
    iput v3, v1, Landroid/graphics/PointF;->x:F

    .line 1169
    .line 1170
    sget-object v3, LMa/D;->a:LMa/D;

    .line 1171
    .line 1172
    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    .line 1173
    .line 1174
    iput v3, v1, Landroid/graphics/PointF;->y:F

    .line 1175
    .line 1176
    sget-object v3, LMa/D;->a:LMa/D;

    .line 1177
    .line 1178
    iget v3, v2, Landroid/graphics/RectF;->right:F

    .line 1179
    .line 1180
    const/4 v4, 0x2

    .line 1181
    int-to-float v4, v4

    .line 1182
    mul-float v20, v20, v4

    .line 1183
    .line 1184
    sub-float v5, v3, v20

    .line 1185
    .line 1186
    float-to-double v5, v5

    .line 1187
    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    .line 1188
    .line 1189
    mul-float v4, v4, v21

    .line 1190
    .line 1191
    sub-float v4, v2, v4

    .line 1192
    .line 1193
    float-to-double v7, v4

    .line 1194
    move-wide v9, v5

    .line 1195
    float-to-double v5, v3

    .line 1196
    move-wide v11, v7

    .line 1197
    float-to-double v7, v2

    .line 1198
    move-object/from16 v13, v41

    .line 1199
    .line 1200
    iget v4, v13, Landroid/graphics/RectF;->right:F

    .line 1201
    .line 1202
    float-to-double v14, v4

    .line 1203
    iget v4, v13, Landroid/graphics/RectF;->bottom:F

    .line 1204
    .line 1205
    move-object/from16 v17, v1

    .line 1206
    .line 1207
    float-to-double v0, v4

    .line 1208
    float-to-double v3, v3

    .line 1209
    move-wide/from16 v18, v0

    .line 1210
    .line 1211
    float-to-double v0, v2

    .line 1212
    move-wide/from16 v42, v14

    .line 1213
    .line 1214
    move-wide v15, v0

    .line 1215
    move-wide v1, v9

    .line 1216
    move-wide/from16 v9, v42

    .line 1217
    .line 1218
    move-object/from16 v0, p0

    .line 1219
    .line 1220
    move-wide v13, v3

    .line 1221
    move-wide v3, v11

    .line 1222
    move-wide/from16 v11, v18

    .line 1223
    .line 1224
    invoke-direct/range {v0 .. v17}, Lo6/b;->i(DDDDDDDDLandroid/graphics/PointF;)V

    .line 1225
    .line 1226
    .line 1227
    sget-object v0, LMa/D;->a:LMa/D;

    .line 1228
    .line 1229
    :cond_32
    :goto_f
    return-void
.end method

.method private final u()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo6/b;->h()Ls6/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lo6/b;->h()Ls6/f;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0}, Lo6/b;->j()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {p0, v0, v1}, Lo6/b;->l(Ls6/f;F)Landroid/graphics/PathEffect;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    iget-object v1, p0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method private final v(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo6/b;->h()Ls6/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lo6/b;->h()Ls6/f;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    int-to-float p1, p1

    .line 14
    invoke-direct {p0, v0, p1}, Lo6/b;->l(Ls6/f;F)Landroid/graphics/PathEffect;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    iget-object v0, p0, Lo6/b;->l:Landroid/graphics/Paint;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    const-string v0, "canvas"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lo6/b;->u()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lo6/b;->f:[Ljava/lang/Integer;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lo6/b;->a:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {v0, v1, v2}, Ls6/b;->c([Ljava/lang/Integer;ILandroid/content/Context;)Ls6/h;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lo6/b;->g:Ls6/h;

    .line 26
    .line 27
    :cond_1
    iput-object v0, p0, Lo6/b;->g:Ls6/h;

    .line 28
    .line 29
    iget-object v0, p0, Lo6/b;->c:Ls6/e;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0}, Ls6/e;->c()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v1, 0x1

    .line 38
    if-ne v0, v1, :cond_2

    .line 39
    .line 40
    invoke-direct {p0, p1}, Lo6/b;->e(Landroid/graphics/Canvas;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    invoke-direct {p0, p1}, Lo6/b;->d(Landroid/graphics/Canvas;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final g(Ls6/o;)I
    .locals 1

    .line 1
    const-string v0, "position"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo6/b;->f:[Ljava/lang/Integer;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    aget-object p1, v0, p1

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_0
    const/high16 p1, -0x1000000

    .line 24
    .line 25
    return p1
.end method

.method public getOpacity()I
    .locals 5

    .line 1
    iget-object v0, p0, Lo6/b;->g:Ls6/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Ls6/h;->b()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lo6/b;->i:I

    .line 8
    .line 9
    invoke-direct {p0, v0, v1}, Lo6/b;->n(II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Lo6/b;->g:Ls6/h;

    .line 18
    .line 19
    invoke-virtual {v1}, Ls6/h;->d()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget v2, p0, Lo6/b;->i:I

    .line 24
    .line 25
    invoke-direct {p0, v1, v2}, Lo6/b;->n(II)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget-object v2, p0, Lo6/b;->g:Ls6/h;

    .line 34
    .line 35
    invoke-virtual {v2}, Ls6/h;->c()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    iget v3, p0, Lo6/b;->i:I

    .line 40
    .line 41
    invoke-direct {p0, v2, v3}, Lo6/b;->n(II)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    iget-object v3, p0, Lo6/b;->g:Ls6/h;

    .line 50
    .line 51
    invoke-virtual {v3}, Ls6/h;->a()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    iget v4, p0, Lo6/b;->i:I

    .line 56
    .line 57
    invoke-direct {p0, v3, v4}, Lo6/b;->n(II)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    filled-new-array {v1, v2, v3}, [I

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {v0, v1}, LPa/a;->h(I[I)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_0

    .line 74
    .line 75
    const/4 v0, -0x2

    .line 76
    return v0

    .line 77
    :cond_0
    iget-object v0, p0, Lo6/b;->g:Ls6/h;

    .line 78
    .line 79
    invoke-virtual {v0}, Ls6/h;->b()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iget v1, p0, Lo6/b;->i:I

    .line 84
    .line 85
    invoke-direct {p0, v0, v1}, Lo6/b;->n(II)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iget-object v1, p0, Lo6/b;->g:Ls6/h;

    .line 94
    .line 95
    invoke-virtual {v1}, Ls6/h;->d()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    iget v2, p0, Lo6/b;->i:I

    .line 100
    .line 101
    invoke-direct {p0, v1, v2}, Lo6/b;->n(II)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    iget-object v2, p0, Lo6/b;->g:Ls6/h;

    .line 110
    .line 111
    invoke-virtual {v2}, Ls6/h;->c()I

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    iget v3, p0, Lo6/b;->i:I

    .line 116
    .line 117
    invoke-direct {p0, v2, v3}, Lo6/b;->n(II)I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    iget-object v3, p0, Lo6/b;->g:Ls6/h;

    .line 126
    .line 127
    invoke-virtual {v3}, Ls6/h;->a()I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    iget v4, p0, Lo6/b;->i:I

    .line 132
    .line 133
    invoke-direct {p0, v3, v4}, Lo6/b;->n(II)I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    filled-new-array {v1, v2, v3}, [I

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-static {v0, v1}, LPa/a;->i(I[I)I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    const/16 v1, 0xff

    .line 150
    .line 151
    if-ne v0, v1, :cond_1

    .line 152
    .line 153
    const/4 v0, -0x1

    .line 154
    return v0

    .line 155
    :cond_1
    const/4 v0, -0x3

    .line 156
    return v0
.end method

.method public final h()Ls6/f;
    .locals 3

    .line 1
    iget-object v0, p0, Lo6/b;->e:Leb/d;

    .line 2
    .line 3
    sget-object v1, Lo6/b;->z:[Lib/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-interface {v0, p0, v1}, Leb/d;->a(Ljava/lang/Object;Lib/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ls6/f;

    .line 13
    .line 14
    return-object v0
.end method

.method public invalidateSelf()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo6/b;->m:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final o(Ls6/o;Ljava/lang/Integer;)V
    .locals 2

    .line 1
    const-string v0, "position"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo6/b;->f:[Ljava/lang/Integer;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0, v1, v0}, Ls6/b;->b([Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)[Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    iput-object v0, p0, Lo6/b;->f:[Ljava/lang/Integer;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    aput-object p2, v0, p1

    .line 25
    .line 26
    :cond_1
    iput-boolean v1, p0, Lo6/b;->m:Z

    .line 27
    .line 28
    invoke-virtual {p0}, Lo6/b;->invalidateSelf()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method protected onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    const-string v0, "bounds"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lo6/b;->m:Z

    .line 11
    .line 12
    return-void
.end method

.method public final p(Ls6/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/b;->d:Ls6/c;

    .line 2
    .line 3
    return-void
.end method

.method public final q(Ls6/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/b;->c:Ls6/e;

    .line 2
    .line 3
    return-void
.end method

.method public final r(Ls6/f;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lo6/b;->e:Leb/d;

    .line 2
    .line 3
    sget-object v1, Lo6/b;->z:[Lib/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-interface {v0, p0, v1, p1}, Leb/d;->b(Ljava/lang/Object;Lib/k;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s(IF)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo6/b;->b:Lcom/facebook/react/uimanager/k0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/k0;->b(I)F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lcom/facebook/react/uimanager/q;->b(Ljava/lang/Float;Ljava/lang/Float;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_3

    .line 24
    .line 25
    iget-object v0, p0, Lo6/b;->b:Lcom/facebook/react/uimanager/k0;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/k0;->c(IF)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    const/4 p2, 0x1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    if-eq p1, p2, :cond_2

    .line 36
    .line 37
    const/4 v0, 0x2

    .line 38
    if-eq p1, v0, :cond_2

    .line 39
    .line 40
    const/4 v0, 0x3

    .line 41
    if-eq p1, v0, :cond_2

    .line 42
    .line 43
    const/4 v0, 0x4

    .line 44
    if-eq p1, v0, :cond_2

    .line 45
    .line 46
    const/4 v0, 0x5

    .line 47
    if-eq p1, v0, :cond_2

    .line 48
    .line 49
    const/16 v0, 0x8

    .line 50
    .line 51
    if-eq p1, v0, :cond_2

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    iput-boolean p2, p0, Lo6/b;->m:Z

    .line 55
    .line 56
    :goto_1
    invoke-virtual {p0}, Lo6/b;->invalidateSelf()V

    .line 57
    .line 58
    .line 59
    :cond_3
    return-void
.end method

.method public setAlpha(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo6/b;->i:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lo6/b;->invalidateSelf()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .line 1
    return-void
.end method
