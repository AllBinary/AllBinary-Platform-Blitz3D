; jpackage org.allbinary.game.displayable.canvas
; jclass EndGamePaintable extends Paintable
; jfield EndGamePaintable gameCanvas
Global EndGamePaintable__sinit% = 0
Function EndGamePaintable__clinit%()
    If (EndGamePaintable__sinit <> 0) Then
        Return 0
    EndIf
    EndGamePaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function EndGamePaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function EndGamePaintable__init_1%(this%, p_gameCanvas%)
    Local l_gameCanvas%
    l_gameCanvas = p_gameCanvas
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EndGamePaintable__initFields(this)
    EndGamePaintable__uset_gameCanvas(this, l_gameCanvas)
    Return 0
    Return 0
End Function
Function EndGamePaintable__new_1%(p_gameCanvas%)
    Local this%
    EndGamePaintable__clinit()
    this = jnew(jcid_EndGamePaintable, jsize_EndGamePaintable)
    EndGamePaintable__init_1(this, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EndGamePaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintGameOver_1__hO__xGraphics(EndGamePaintable__uget_gameCanvas(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

