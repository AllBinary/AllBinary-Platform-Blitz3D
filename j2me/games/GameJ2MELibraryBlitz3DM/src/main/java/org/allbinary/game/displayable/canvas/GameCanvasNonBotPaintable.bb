; jpackage org.allbinary.game.displayable.canvas
; jclass GameCanvasNonBotPaintable extends Paintable
; jfield GameCanvasNonBotPaintable gameCanvas
Global GameCanvasNonBotPaintable__sinit% = 0
Function GameCanvasNonBotPaintable__clinit%()
    If (GameCanvasNonBotPaintable__sinit <> 0) Then
        Return 0
    EndIf
    GameCanvasNonBotPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function GameCanvasNonBotPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameCanvasNonBotPaintable__init_1%(this%, p_gameCanvas%)
    Local l_gameCanvas%
    l_gameCanvas = p_gameCanvas
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameCanvasNonBotPaintable__initFields(this)
    GameCanvasNonBotPaintable__uset_gameCanvas(this, l_gameCanvas)
    Return 0
    Return 0
End Function
Function GameCanvasNonBotPaintable__new_1%(p_gameCanvas%)
    Local this%
    GameCanvasNonBotPaintable__clinit()
    this = jnew(jcid_GameCanvasNonBotPaintable, jsize_GameCanvasNonBotPaintable)
    GameCanvasNonBotPaintable__init_1(this, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameCanvasNonBotPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_nonBotPaint_1__hO__xGraphics(GameCanvasNonBotPaintable__uget_gameCanvas(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

