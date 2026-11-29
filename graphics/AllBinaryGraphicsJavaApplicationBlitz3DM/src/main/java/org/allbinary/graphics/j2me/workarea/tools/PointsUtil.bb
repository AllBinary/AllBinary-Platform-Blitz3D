; jpackage org.allbinary.graphics.j2me.workarea.tools
; jclass PointsUtil extends Object
Global PointsUtil__sinit% = 0
Global PointsUtil__sv_instance% = 0
Function PointsUtil__sget_instance%()
    PointsUtil__clinit()
    Return PointsUtil__sv_instance
    Return 0
End Function
Function PointsUtil__sset_instance%(v%)
    PointsUtil__clinit()
    PointsUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PointsUtil__clinit%()
    If (PointsUtil__sinit <> 0) Then
        Return 0
    EndIf
    PointsUtil__sinit = 1
    Object__clinit()
    PointsUtil__sv_instance = PointsUtil__new_0()
    Return 0
    Return 0
End Function
Function PointsUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function PointsUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PointsUtil__initFields(this)
    Return 0
End Function
Function PointsUtil__new_0%()
    Local this%
    PointsUtil__clinit()
    this = jnew(jcid_PointsUtil, jsize_PointsUtil)
    PointsUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PointsUtil__s_getInstance_0%()
    PointsUtil__clinit()
    Return PointsUtil__sget_instance()
    Return 0
    Return 0
End Function
Function PointsUtil__m_doTransforms_3__pOOO%(this%, p_pointVector%, p_angle%, p_fulcrumPoint%)
    Local l_pointVector%, l_angle%, l_fulcrumPoint%
    l_pointVector = p_pointVector
    l_angle = p_angle
    l_fulcrumPoint = p_fulcrumPoint
    Return jm_getListAtAngle_4__hIIOU(VectorRotationGenerator__s_getInstance_0(), jm_getX_0(l_fulcrumPoint), jm_getY_0(l_fulcrumPoint), l_pointVector, jm_getAt_1__hI(AngleFactory__s_getInstance_0(), jm_intValue_0(l_angle)))
    Return 0
    Return 0
End Function

