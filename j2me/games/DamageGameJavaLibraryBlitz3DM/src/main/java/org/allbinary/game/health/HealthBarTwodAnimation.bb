; jpackage org.allbinary.game.health
; jclass HealthBarTwodAnimation extends HealthBarAnimation
Global HealthBarTwodAnimation__sinit% = 0
Function HealthBarTwodAnimation__clinit%()
    If (HealthBarTwodAnimation__sinit <> 0) Then
        Return 0
    EndIf
    HealthBarTwodAnimation__sinit = 1
    HealthBarAnimation__clinit()
    Return 0
    Return 0
End Function
Function HealthBarTwodAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function HealthBarTwodAnimation__init_2%(this%, p_layerInterface%, p_location%)
    Local l_layerInterface%, l_location%
    l_layerInterface = p_layerInterface
    l_location = p_location
    HealthBarAnimation__init_2(this, l_layerInterface, l_location)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthBarTwodAnimation__initFields(this)
    Return 0
    Return 0
End Function
Function HealthBarTwodAnimation__new_2%(p_layerInterface%, p_location%)
    Local this%
    HealthBarTwodAnimation__clinit()
    this = jnew(jcid_HealthBarTwodAnimation, jsize_HealthBarTwodAnimation)
    HealthBarTwodAnimation__init_2(this, p_layerInterface, p_location)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealthBarTwodAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_ax%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_ax = jm_getX_0(jm_getViewPosition_0(HealthBarTwodAnimation__uget_allbinaryLayer(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP3_3__hOUU(HealthBarTwodAnimation__uget_basicSetColorUtil(this), l_graphics, HealthBarTwodAnimation__uget_basicColor(this), HealthBarTwodAnimation__uget_colorP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fillRect_4__hIIUU(l_graphics, l_ax, (jm_getY_0(this) - 1), HealthBarTwodAnimation__uget_x2(this), HealthBarTwodAnimation__uget_thickness(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

