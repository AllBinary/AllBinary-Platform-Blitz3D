; jpackage org.allbinary.math
; jclass DistanceUtil extends Object
; jfield DistanceUtil mathUtil
Global DistanceUtil__sinit% = 0
Global DistanceUtil__sv_instance% = 0
Function DistanceUtil__sget_instance%()
    DistanceUtil__clinit()
    Return DistanceUtil__sv_instance
    Return 0
End Function
Function DistanceUtil__sset_instance%(v%)
    DistanceUtil__clinit()
    DistanceUtil__sv_instance = v
    Return v
    Return 0
End Function
Function DistanceUtil__clinit%()
    If (DistanceUtil__sinit <> 0) Then
        Return 0
    EndIf
    DistanceUtil__sinit = 1
    Object__clinit()
    DistanceUtil__sv_instance = DistanceUtil__new_0()
    Return 0
    Return 0
End Function
Function DistanceUtil__initFields%(this%)
    DistanceUtil__uset_mathUtil(this, MathUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DistanceUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DistanceUtil__initFields(this)
    Return 0
End Function
Function DistanceUtil__new_0%()
    Local this%
    DistanceUtil__clinit()
    this = jnew(jcid_DistanceUtil, jsize_DistanceUtil)
    DistanceUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DistanceUtil__s_getInstance_0%()
    DistanceUtil__clinit()
    Return DistanceUtil__sget_instance()
    Return 0
    Return 0
End Function
Function DistanceUtil__m_getDistance_4__pIIII%(this%, p_x1%, p_y1%, p_x2%, p_y2%)
    Local l_x1%, l_y1%, l_x2%, l_y2%, l_dx%, l_dy%
    l_x1 = p_x1
    l_y1 = p_y1
    l_x2 = p_x2
    l_y2 = p_y2
    l_dx = (l_x1 - l_x2)
    l_dy = (l_y1 - l_y2)
    Return jm_sqrt_1__hI(DistanceUtil__uget_mathUtil(this), (((l_dx * l_dx)) + ((l_dy * l_dy))))
    Return 0
    Return 0
End Function

