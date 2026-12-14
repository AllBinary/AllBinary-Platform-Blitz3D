; jpackage org.allbinary.graphics.canvas.transition.progress
; jclass ProgressPaintable extends Paintable
; jfield ProgressPaintable progressCanvas
Global ProgressPaintable__sinit% = 0
Function ProgressPaintable__clinit%()
    If (ProgressPaintable__sinit <> 0) Then
        Return 0
    EndIf
    ProgressPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function ProgressPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProgressPaintable__init_1%(this%, p_progressCanvas%)
    Local l_progressCanvas%
    l_progressCanvas = p_progressCanvas
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProgressPaintable__initFields(this)
    ProgressPaintable__uset_progressCanvas(this, l_progressCanvas)
    Return 0
    Return 0
End Function
Function ProgressPaintable__new_1%(p_progressCanvas%)
    Local this%
    ProgressPaintable__clinit()
    this = jnew(jcid_ProgressPaintable, jsize_ProgressPaintable)
    ProgressPaintable__init_1(this, p_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProgressPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint2_1__hO__xGraphics(ProgressPaintable__uget_progressCanvas(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

