; jpackage org.allbinary.game.ag.layer.pickup.points
; jclass PointsLayer extends AllBinaryLayer
; jfield PointsLayer points
Global PointsLayer__sinit% = 0
Function PointsLayer__clinit%()
    If (PointsLayer__sinit <> 0) Then
        Return 0
    EndIf
    PointsLayer__sinit = 1
    AllBinaryLayer__clinit()
    Return 0
    Return 0
End Function
Function PointsLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function PointsLayer__init_1%(this%, p_points%)
    Local l_points%
    l_points = p_points
    AllBinaryLayer__init_3(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), 0, 0), ViewPosition__s_getInstanceD_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsLayer__initFields(this)
    PointsLayer__uset_points(this, l_points)
    Return 0
    Return 0
End Function
Function PointsLayer__new_1%(p_points%)
    Local this%
    PointsLayer__clinit()
    this = jnew(jcid_PointsLayer, jsize_PointsLayer)
    PointsLayer__init_1(this, p_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PointsLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function PointsLayer__m_visit_1__pO%(this%, p_scoreableInterface%)
    Local l_scoreableInterface%
    l_scoreableInterface = p_scoreableInterface
    jm_addPoints_1__hI(l_scoreableInterface, PointsLayer__uget_points(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

