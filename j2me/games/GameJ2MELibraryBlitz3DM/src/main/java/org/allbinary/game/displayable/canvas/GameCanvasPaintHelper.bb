; jpackage org.allbinary.game.displayable.canvas
; jclass GameCanvasPaintHelper extends ProcessPaintable
; jfield GameCanvasPaintHelper gameCanvas
Global GameCanvasPaintHelper__sinit% = 0
Function GameCanvasPaintHelper__clinit%()
    If (GameCanvasPaintHelper__sinit <> 0) Then
        Return 0
    EndIf
    GameCanvasPaintHelper__sinit = 1
    ProcessPaintable__clinit()
    Return 0
    Return 0
End Function
Function GameCanvasPaintHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameCanvasPaintHelper__init_1%(this%, p_gameCanvas%)
    Local l_gameCanvas%
    l_gameCanvas = p_gameCanvas
    ProcessPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameCanvasPaintHelper__initFields(this)
    GameCanvasPaintHelper__uset_gameCanvas(this, l_gameCanvas)
    Return 0
    Return 0
End Function
Function GameCanvasPaintHelper__new_1%(p_gameCanvas%)
    Local this%
    GameCanvasPaintHelper__clinit()
    this = jnew(jcid_GameCanvasPaintHelper, jsize_GameCanvasPaintHelper)
    GameCanvasPaintHelper__init_1(this, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameCanvasPaintHelper__m_process_0%(this%)
    Return 0
    Return 0
End Function
Function GameCanvasPaintHelper__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_draw_1__hO__xGraphics(GameCanvasPaintHelper__uget_gameCanvas(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

