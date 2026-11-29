; jpackage org.allbinary.animation
; jclass Animation extends Object implements AnimationInterface OpenGLSurfaceChangedInterface
; jfield Animation basicSetColorUtil basicColor colorP changeBasicColorP changeColorP alphaP
Global Animation__sinit% = 0
Function Animation__clinit%()
    If (Animation__sinit <> 0) Then
        Return 0
    EndIf
    Animation__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Animation__initFields%(this%)
    Animation__uset_basicSetColorUtil(this, BasicColorSetUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Animation__uset_basicColor(this, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Animation__uset_changeBasicColorP(this, jgetf_NULL_COLOR(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Animation__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Animation__initFields(this)
    Return 0
    Return 0
End Function
Function Animation__new_0%()
    Local this%
    Animation__clinit()
    this = jnew(jcid_Animation, jsize_Animation)
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Animation__m_setAlpha_1__pI%(this%, p_alpha%)
    Local l_alpha%
    l_alpha = p_alpha
    Animation__uset_alphaP(this, l_alpha)
    Return 0
    Return 0
End Function
Function Animation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function Animation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setBasicColorP3_3__hOOI(Animation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Animation__m_paintThreedXYZ_4__pOIII%(this%, p_graphics%, p_x%, p_y%, p_z%)
    Local l_graphics%, l_x%, l_y%, l_z%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Return 0
    Return 0
End Function
Function Animation__m_isThreed_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function Animation__m_getBasicColorP_0%(this%)
    Return Animation__uget_basicColor(this)
    Return 0
    Return 0
End Function
Function Animation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Animation__uset_basicColor(this, l_basicColor)
    Animation__uset_colorP(this, jm_intValue_0(Animation__uget_basicColor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Animation__m_setBackgroundBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Return 0
    Return 0
End Function
Function Animation__m_getChangeBasicColor_0%(this%)
    Return Animation__uget_changeBasicColorP(this)
    Return 0
    Return 0
End Function
Function Animation__m_changeBasicColor_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Animation__uset_changeBasicColorP(this, l_basicColor)
    Animation__uset_changeColorP(this, jm_intValue_0(Animation__uget_changeBasicColorP(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Animation__m_getChangeColor_0%(this%)
    Return Animation__uget_changeColorP(this)
    Return 0
    Return 0
End Function
Function Animation__m_getColor_0%(this%)
    Return Animation__uget_colorP(this)
    Return 0
    Return 0
End Function
Function Animation__m_setScale_2__pDD%(this%, p_scaleX%, p_scaleY%)
    Local l_scaleX%, l_scaleY%
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    Return 0
    Return 0
End Function
Function Animation__m_setMaxScale_2__pDD%(this%, p_maxScaleX%, p_maxScaleY%)
    Local l_maxScaleX%, l_maxScaleY%
    l_maxScaleX = p_maxScaleX
    l_maxScaleY = p_maxScaleY
    Return 0
    Return 0
End Function
Function Animation__m_set_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function
Function Animation__m_setDx_1__pI%(this%, p_dx%)
    Local l_dx%
    l_dx = p_dx
    Return 0
    Return 0
End Function
Function Animation__m_getDx_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function Animation__m_setDy_1__pI%(this%, p_dy%)
    Local l_dy%
    l_dy = p_dy
    Return 0
    Return 0
End Function
Function Animation__m_getDy_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

