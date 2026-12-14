; jpackage org.allbinary.game.displayable.canvas
; jclass BasicPaintablesCanvas extends GameCommandCanvas
; jfield BasicPaintablesCanvas paintableArray colorFillPaintable
Global BasicPaintablesCanvas__sinit% = 0
Function BasicPaintablesCanvas__clinit%()
    If (BasicPaintablesCanvas__sinit <> 0) Then
        Return 0
    EndIf
    BasicPaintablesCanvas__sinit = 1
    GameCommandCanvas__clinit()
    Return 0
    Return 0
End Function
Function BasicPaintablesCanvas__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicPaintablesCanvas__init_4%(this%, p_cmdListener%, p_name%, p_allBinaryGameLayerManager%, p_paintableArray%)
    Local l_cmdListener%, l_name%, l_allBinaryGameLayerManager%, l_paintableArray%
    l_cmdListener = p_cmdListener
    l_name = p_name
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    l_paintableArray = p_paintableArray
    GameCommandCanvas__init_4(this, l_cmdListener, l_name, jm_getBackgroundBasicColor_0(l_allBinaryGameLayerManager), jm_getForegroundBasicColor_0(l_allBinaryGameLayerManager))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPaintablesCanvas__initFields(this)
    BasicPaintablesCanvas__uset_paintableArray(this, l_paintableArray)
    BasicPaintablesCanvas__uset_colorFillPaintable(this, jm_getInstance_2__hUZ(ColorFillPaintableFactory__s_getInstance_0(), jm_getBackgroundBasicColor_0(l_allBinaryGameLayerManager), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPaintablesCanvas__new_4%(p_cmdListener%, p_name%, p_allBinaryGameLayerManager%, p_paintableArray%)
    Local this%
    BasicPaintablesCanvas__clinit()
    this = jnew(jcid_BasicPaintablesCanvas, jsize_BasicPaintablesCanvas)
    BasicPaintablesCanvas__init_4(this, p_cmdListener, p_name, p_allBinaryGameLayerManager, p_paintableArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicPaintablesCanvas__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_index%, jfirst_N79104%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(BasicPaintablesCanvas__uget_colorFillPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hU(l_graphics, BasicPaintablesCanvas__uget_foregroundColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(BasicPaintablesCanvas__uget_paintableArray(this)) - 1)
    jfirst_N79104 = 1
    Repeat
        If (Not jfirst_N79104) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N79104 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_paint_1__hO__xGraphics(jr_aget(BasicPaintablesCanvas__uget_paintableArray(this), l_index), l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameCommandCanvas__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

