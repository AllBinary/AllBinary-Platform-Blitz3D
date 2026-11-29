; jpackage org.allbinary.animation.vector
; jclass AdjustedCircleAnimation extends CircleAnimation
; jfield AdjustedCircleAnimation xAdjustment yAdjustment
Global AdjustedCircleAnimation__sinit% = 0
Function AdjustedCircleAnimation__clinit%()
    If (AdjustedCircleAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AdjustedCircleAnimation__sinit = 1
    CircleAnimation__clinit()
    Return 0
    Return 0
End Function
Function AdjustedCircleAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdjustedCircleAnimation__s_createAnimation_5__pIIIIO%(p_width%, p_height%, p_xAdjustment%, p_yAdjustment%, p_basicColor%)
    Local l_width%, l_height%, l_xAdjustment%, l_yAdjustment%, l_basicColor%, l_adjustedCircleAnimation%
    AdjustedCircleAnimation__clinit()
    l_width = p_width
    l_height = p_height
    l_xAdjustment = p_xAdjustment
    l_yAdjustment = p_yAdjustment
    l_basicColor = p_basicColor
    l_adjustedCircleAnimation = AdjustedCircleAnimation__new_3(l_width, l_height, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initXY_2__hII(l_adjustedCircleAnimation, l_xAdjustment, l_yAdjustment)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_adjustedCircleAnimation
    Return 0
    Return 0
End Function
Function AdjustedCircleAnimation__s_createW_4__pIIIO%(p_width%, p_height%, p_innerWidth%, p_basicColor%)
    Local l_width%, l_height%, l_innerWidth%, l_basicColor%, l_adjustedCircleAnimation%
    AdjustedCircleAnimation__clinit()
    l_width = p_width
    l_height = p_height
    l_innerWidth = p_innerWidth
    l_basicColor = p_basicColor
    l_adjustedCircleAnimation = AdjustedCircleAnimation__new_3(l_width, l_height, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hI(l_adjustedCircleAnimation, l_innerWidth)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_adjustedCircleAnimation
    Return 0
    Return 0
End Function
Function AdjustedCircleAnimation__init_3%(this%, p_width%, p_height%, p_basicColor%)
    Local l_width%, l_height%, l_basicColor%
    l_width = p_width
    l_height = p_height
    l_basicColor = p_basicColor
    CircleAnimation__init_3(this, l_width, l_height, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdjustedCircleAnimation__initFields(this)
    Return 0
    Return 0
End Function
Function AdjustedCircleAnimation__new_3%(p_width%, p_height%, p_basicColor%)
    Local this%
    AdjustedCircleAnimation__clinit()
    this = jnew(jcid_AdjustedCircleAnimation, jsize_AdjustedCircleAnimation)
    AdjustedCircleAnimation__init_3(this, p_width, p_height, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdjustedCircleAnimation__m_initXY_2__pII%(this%, p_xAdjustment%, p_yAdjustment%)
    Local l_xAdjustment%, l_yAdjustment%
    l_xAdjustment = p_xAdjustment
    l_yAdjustment = p_yAdjustment
    AdjustedCircleAnimation__uset_xAdjustment(this, l_xAdjustment)
    AdjustedCircleAnimation__uset_yAdjustment(this, l_yAdjustment)
    Return 0
    Return 0
End Function
Function AdjustedCircleAnimation__m_init_1__pI%(this%, p_innerWidth%)
    Local l_innerWidth%, l_widthPortion%
    l_innerWidth = p_innerWidth
    If (AndroidUtil__s_isAndroid_0() <> 0) Then
        l_widthPortion = (jidiv((((jidiv(l_innerWidth, 3)) * 10)), 7))
        AdjustedCircleAnimation__uset_xAdjustment(this, (0 - (((jishr(AdjustedCircleAnimation__uget_width(this), 1)) - l_widthPortion))))
        AdjustedCircleAnimation__uset_yAdjustment(this, AdjustedCircleAnimation__uget_xAdjustment(this))
    Else
        AdjustedCircleAnimation__uset_xAdjustment(this, (0 - (((jishr(AdjustedCircleAnimation__uget_width(this), 1)) - l_innerWidth))))
        AdjustedCircleAnimation__uset_yAdjustment(this, AdjustedCircleAnimation__uget_xAdjustment(this))
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedCircleAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setBasicColorP3_3__hOUI(AdjustedCircleAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawArc_6__hIIUUIU(l_graphics, (l_x + AdjustedCircleAnimation__uget_xAdjustment(this)), (l_y + AdjustedCircleAnimation__uget_yAdjustment(this)), AdjustedCircleAnimation__uget_width(this), AdjustedCircleAnimation__uget_height(this), 0, AdjustedCircleAnimation__uget_TOTAL_ANGLE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

