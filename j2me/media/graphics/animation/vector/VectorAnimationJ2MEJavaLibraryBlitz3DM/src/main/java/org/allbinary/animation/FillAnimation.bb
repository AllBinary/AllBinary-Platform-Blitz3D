; jpackage org.allbinary.animation
; jclass FillAnimation extends IndexedAnimation
; jfield FillAnimation pixelBuffer width height
Global FillAnimation__sinit% = 0
Function FillAnimation__clinit%()
    If (FillAnimation__sinit <> 0) Then
        Return 0
    EndIf
    FillAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function FillAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function FillAnimation__init_4%(this%, p_pixelBuffer%, p_width%, p_height%, p_animationBehavior%)
    Local l_pixelBuffer%, l_width%, l_height%, l_animationBehavior%
    l_pixelBuffer = p_pixelBuffer
    l_width = p_width
    l_height = p_height
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FillAnimation__initFields(this)
    FillAnimation__uset_width(this, 100)
    FillAnimation__uset_height(this, 100)
    FillAnimation__uset_pixelBuffer(this, l_pixelBuffer)
    Return 0
    Return 0
End Function
Function FillAnimation__new_4%(p_pixelBuffer%, p_width%, p_height%, p_animationBehavior%)
    Local this%
    FillAnimation__clinit()
    this = jnew(jcid_FillAnimation, jsize_FillAnimation)
    FillAnimation__init_4(this, p_pixelBuffer, p_width, p_height, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FillAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%, l_changed%, jt_0%
    l_basicColor = p_basicColor
    l_changed = 0
    jt_0 = (jm_getBasicColorP_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_intValue_0(jm_getBasicColorP_0(this)) <> jm_intValue_0(l_basicColor))
    EndIf
    If jt_0 Then
        l_changed = 1
    EndIf
    IndexedAnimation__m_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        jm_updateModifiers_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function FillAnimation__m_changeBasicColor_1__pO%(this%, p_basicColor%)
    Local l_basicColor%, l_changed%, jt_0%
    l_basicColor = p_basicColor
    l_changed = 0
    jt_0 = (jm_getChangeBasicColor_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_intValue_0(jm_getChangeBasicColor_0(this)) <> jm_intValue_0(l_basicColor))
    EndIf
    If jt_0 Then
        l_changed = 1
    EndIf
    IndexedAnimation__m_changeBasicColor_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        jm_updateModifiers_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function FillAnimation__m_setAlpha_1__pI%(this%, p_alpha%)
    Local l_alpha%, l_changed%
    l_alpha = p_alpha
    l_changed = 0
    If (FillAnimation__uget_alphaP(this) <> l_alpha) Then
        l_changed = 1
    EndIf
    IndexedAnimation__m_setAlpha_1__hI(this, l_alpha)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        jm_updateModifiers_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function FillAnimation__m_setScale_2__pDD%(this%, p_scaleX%, p_scaleY%)
    Local l_scaleX%, l_scaleY%
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    Return 0
    Return 0
End Function
Function FillAnimation__m_setMaxScale_2__pDD%(this%, p_maxScaleX%, p_maxScaleY%)
    Local l_maxScaleX%, l_maxScaleY%
    l_maxScaleX = p_maxScaleX
    l_maxScaleY = p_maxScaleY
    Return 0
    Return 0
End Function
Function FillAnimation__m_updateModifiers_0%(this%)
    Return 0
    Return 0
End Function
Function FillAnimation__m_paint_1__pO%(this%, p_g%)
    Local l_g%
    l_g = p_g
    jm_drawRGB_8__hAIIIIIIZ(l_g, FillAnimation__uget_pixelBuffer(this), 0, FillAnimation__uget_width(this), 0, 0, FillAnimation__uget_width(this), FillAnimation__uget_height(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

