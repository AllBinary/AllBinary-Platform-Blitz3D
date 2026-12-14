; jpackage org.allbinary.graphics.paint
; jclass PaintableComposite extends Paintable
; jfield PaintableComposite paintableArray
Global PaintableComposite__sinit% = 0
Function PaintableComposite__clinit%()
    If (PaintableComposite__sinit <> 0) Then
        Return 0
    EndIf
    PaintableComposite__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function PaintableComposite__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaintableComposite__init_1%(this%, p_paintableArray%)
    Local l_paintableArray%
    l_paintableArray = p_paintableArray
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaintableComposite__initFields(this)
    PaintableComposite__uset_paintableArray(this, l_paintableArray)
    Return 0
    Return 0
End Function
Function PaintableComposite__new_1%(p_paintableArray%)
    Local this%
    PaintableComposite__clinit()
    this = jnew(jcid_PaintableComposite, jsize_PaintableComposite)
    PaintableComposite__init_1(this, p_paintableArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaintableComposite__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_index%, jfirst_N66519%
    l_graphics = p_graphics
    l_index = (jr_alen(PaintableComposite__uget_paintableArray(this)) - 1)
    jfirst_N66519 = 1
    Repeat
        If (Not jfirst_N66519) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N66519 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_paint_1__hO__xGraphics(jr_aget(PaintableComposite__uget_paintableArray(this), l_index), l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaintableComposite__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_index%, jfirst_N66722%
    l_graphics = p_graphics
    l_index = (jr_alen(PaintableComposite__uget_paintableArray(this)) - 1)
    jfirst_N66722 = 1
    Repeat
        If (Not jfirst_N66722) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N66722 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_paintThreed_1__hO__xGraphics(jr_aget(PaintableComposite__uget_paintableArray(this), l_index), l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

