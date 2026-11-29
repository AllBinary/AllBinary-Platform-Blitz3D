; jpackage org.allbinary.game.ag.layer.pickup.points
; jclass PointsLayerFactory extends Object implements AllBinaryLayerFactoryInterface
; jfield PointsLayerFactory points
Global PointsLayerFactory__sinit% = 0
Function PointsLayerFactory__clinit%()
    If (PointsLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    PointsLayerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PointsLayerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PointsLayerFactory__init_1%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsLayerFactory__initFields(this)
    PointsLayerFactory__uset_points(this, l_points)
    Return 0
    Return 0
End Function
Function PointsLayerFactory__new_1%(p_points%)
    Local this%
    PointsLayerFactory__clinit()
    this = jnew(jcid_PointsLayerFactory, jsize_PointsLayerFactory)
    PointsLayerFactory__init_1(this, p_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PointsLayerFactory__m_getInstance_0%(this%)
    Return PointsLayer__new_1(PointsLayerFactory__uget_points(this))
    Return 0
    Return 0
End Function

