; jpackage org.allbinary.game.layer.item
; jclass RTSLayerTextAnimation extends Animation implements UpdateMyFontInterface
; jfield RTSLayerTextAnimation image text myFontProcessor fontHeight
Global RTSLayerTextAnimation__sinit% = 0
Function RTSLayerTextAnimation__clinit%()
    If (RTSLayerTextAnimation__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayerTextAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function RTSLayerTextAnimation__initFields%(this%)
    RTSLayerTextAnimation__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerTextAnimation__uset_fontHeight(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerTextAnimation__init_2%(this%, p_text%, p_image%)
    Local l_text%, l_image%
    l_text = p_text
    l_image = p_image
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerTextAnimation__initFields(this)
    RTSLayerTextAnimation__uset_text(this, l_text)
    RTSLayerTextAnimation__uset_image(this, l_image)
    Return 0
    Return 0
End Function
Function RTSLayerTextAnimation__new_2%(p_text%, p_image%)
    Local this%
    RTSLayerTextAnimation__clinit()
    this = jnew(jcid_RTSLayerTextAnimation, jsize_RTSLayerTextAnimation)
    RTSLayerTextAnimation__init_2(this, p_text, p_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayerTextAnimation__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerTextAnimation__uset_fontHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerTextAnimation__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerTextAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_adjustedCostY%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_process_1__hO__xGraphics(RTSLayerTextAnimation__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Animation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adjustedCostY = (jm_getHeight_0(RTSLayerTextAnimation__uget_image(this)) - RTSLayerTextAnimation__uget_fontHeight(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, RTSLayerTextAnimation__uget_text(this), l_x, (l_y + l_adjustedCostY), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

