; jpackage org.allbinary.game.health
; jclass HealthBarAnimation extends Animation
; jfield HealthBarAnimation basicColorFactory x2 thickness location allbinaryLayer
Global HealthBarAnimation__sinit% = 0
Function HealthBarAnimation__clinit%()
    If (HealthBarAnimation__sinit <> 0) Then
        Return 0
    EndIf
    HealthBarAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function HealthBarAnimation__initFields%(this%)
    HealthBarAnimation__uset_basicColorFactory(this, BasicColorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthBarAnimation__init_2%(this%, p_layerInterface%, p_location%)
    Local l_layerInterface%, l_location%, l_basicHudFactory%, jt_0%
    l_layerInterface = p_layerInterface
    l_location = p_location
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthBarAnimation__initFields(this)
    HealthBarAnimation__uset_allbinaryLayer(this, l_layerInterface)
    HealthBarAnimation__uset_location(this, l_location)
    l_basicHudFactory = BasicHudFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (HealthBarAnimation__uget_location(this) <> jgetf_TOPLEFT(l_basicHudFactory))
    If jt_0 Then
        jt_0 = (HealthBarAnimation__uget_location(this) <> jgetf_BOTTOMLEFT(l_basicHudFactory))
    EndIf
    If jt_0 Then
        jthrow(Exception__new_1(jr_str(jls_f09c983cfa59a588)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getWidth_0(l_layerInterface) > 40) Then
        HealthBarAnimation__uset_thickness(this, 3)
    ElseIf (jm_getWidth_0(l_layerInterface) > 20) Then
        HealthBarAnimation__uset_thickness(this, 2)
    Else
        HealthBarAnimation__uset_thickness(this, 1)
    EndIf
    Return 0
    Return 0
End Function
Function HealthBarAnimation__new_2%(p_layerInterface%, p_location%)
    Local this%
    HealthBarAnimation__clinit()
    this = jnew(jcid_HealthBarAnimation, jsize_HealthBarAnimation)
    HealthBarAnimation__init_2(this, p_layerInterface, p_location)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealthBarAnimation__m_onHealthChange_1__pI%(this%, p_newX2%)
    Local l_newX2%, l_quarter%
    l_newX2 = p_newX2
    HealthBarAnimation__uset_x2(this, l_newX2)
    l_quarter = (jishr(jm_getWidth_0(HealthBarAnimation__uget_allbinaryLayer(this)), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (HealthBarAnimation__uget_x2(this) > (l_quarter * 3)) Then
        HealthBarAnimation__uset_basicColor(this, jgetf_GREEN(HealthBarAnimation__uget_basicColorFactory(this)))
        HealthBarAnimation__uset_colorP(this, jm_intValue_0(HealthBarAnimation__uget_basicColor(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (HealthBarAnimation__uget_x2(this) > (l_quarter * 2)) Then
        HealthBarAnimation__uset_basicColor(this, jgetf_YELLOW(HealthBarAnimation__uget_basicColorFactory(this)))
        HealthBarAnimation__uset_colorP(this, jm_intValue_0(HealthBarAnimation__uget_basicColor(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (HealthBarAnimation__uget_x2(this) > l_quarter) Then
        HealthBarAnimation__uset_basicColor(this, jgetf_ORANGE(HealthBarAnimation__uget_basicColorFactory(this)))
        HealthBarAnimation__uset_colorP(this, jm_intValue_0(HealthBarAnimation__uget_basicColor(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        HealthBarAnimation__uset_basicColor(this, jgetf_RED(HealthBarAnimation__uget_basicColorFactory(this)))
        HealthBarAnimation__uset_colorP(this, jm_intValue_0(HealthBarAnimation__uget_basicColor(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HealthBarAnimation__m_getY_0%(this%)
    Local l_basicHudFactory%
    l_basicHudFactory = BasicHudFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (HealthBarAnimation__uget_location(this) = jgetf_TOPLEFT(l_basicHudFactory)) Then
        Return (jm_getY_0(jm_getViewPosition_0(HealthBarAnimation__uget_allbinaryLayer(this))) - 4)
    ElseIf (HealthBarAnimation__uget_location(this) = jgetf_BOTTOMLEFT(l_basicHudFactory)) Then
        Return (jm_getY2_0(jm_getViewPosition_0(HealthBarAnimation__uget_allbinaryLayer(this))) + 4)
    EndIf
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
; jstr jls_f09c983cfa59a588 "Location Not Valid"

