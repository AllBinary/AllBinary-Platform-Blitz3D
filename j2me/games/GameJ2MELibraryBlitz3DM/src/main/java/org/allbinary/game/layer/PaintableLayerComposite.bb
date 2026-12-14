; jpackage org.allbinary.game.layer
; jclass PaintableLayerComposite extends Paintable
; jfield PaintableLayerComposite paintableArray
Global PaintableLayerComposite__sinit% = 0
Function PaintableLayerComposite__clinit%()
    If (PaintableLayerComposite__sinit <> 0) Then
        Return 0
    EndIf
    PaintableLayerComposite__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function PaintableLayerComposite__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaintableLayerComposite__init_1%(this%, p_paintableArray%)
    Local l_paintableArray%
    l_paintableArray = p_paintableArray
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaintableLayerComposite__initFields(this)
    PaintableLayerComposite__uset_paintableArray(this, l_paintableArray)
    Return 0
    Return 0
End Function
Function PaintableLayerComposite__new_1%(p_paintableArray%)
    Local this%
    PaintableLayerComposite__clinit()
    this = jnew(jcid_PaintableLayerComposite, jsize_PaintableLayerComposite)
    PaintableLayerComposite__init_1(this, p_paintableArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaintableLayerComposite__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_index%, jfirst_N67620%
    l_graphics = p_graphics
    l_index = jr_alen(PaintableLayerComposite__uget_paintableArray(this))
    jfirst_N67620 = 1
    Repeat
        jfirst_N67620 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_paint_1__hO__xGraphics(jr_aget(PaintableLayerComposite__uget_paintableArray(this), l_index), l_graphics)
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
Function PaintableLayerComposite__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_paintableInterface%, l_index%, jfirst_N67830%
    l_graphics = p_graphics
    l_paintableInterface = 0
    l_index = jr_alen(PaintableLayerComposite__uget_paintableArray(this))
    jfirst_N67830 = 1
    Repeat
        jfirst_N67830 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_paintableInterface = jr_aget(PaintableLayerComposite__uget_paintableArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_paintThreed_1__hO__xGraphics(l_paintableInterface, l_graphics)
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

