; jpackage org.allbinary.direction
; jclass DirectionUtil extends Object
; jfield DirectionUtil directionArray directionArray2
Global DirectionUtil__sinit% = 0
Global DirectionUtil__sv_instance% = 0
Function DirectionUtil__sget_instance%()
    DirectionUtil__clinit()
    Return DirectionUtil__sv_instance
    Return 0
End Function
Function DirectionUtil__sset_instance%(v%)
    DirectionUtil__clinit()
    DirectionUtil__sv_instance = v
    Return v
    Return 0
End Function
Function DirectionUtil__clinit%()
    If (DirectionUtil__sinit <> 0) Then
        Return 0
    EndIf
    DirectionUtil__sinit = 1
    Object__clinit()
    DirectionUtil__sv_instance = DirectionUtil__new_0()
    Return 0
    Return 0
End Function
Function DirectionUtil__initFields%(this%)
    DirectionUtil__uset_directionArray(this, jr_newArray(10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionUtil__uset_directionArray2(this, jr_newArray(10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DirectionUtil__s_getInstance_0%()
    DirectionUtil__clinit()
    Return DirectionUtil__sget_instance()
    Return 0
    Return 0
End Function
Function DirectionUtil__init_0%(this%)
    Local l_angleFactory%, l_directionFactory%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionUtil__initFields(this)
    l_angleFactory = AngleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_directionFactory = DirectionFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DirectionUtil__uget_directionArray(this), jm_getValue_0(jgetf_LEFT(l_directionFactory)), jgetf_LEFT(l_angleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DirectionUtil__uget_directionArray(this), jm_getValue_0(jgetf_RIGHT(l_directionFactory)), jgetf_RIGHT(l_angleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DirectionUtil__uget_directionArray(this), jm_getValue_0(jgetf_UP(l_directionFactory)), jgetf_UP(l_angleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DirectionUtil__uget_directionArray(this), jm_getValue_0(jgetf_DOWN(l_directionFactory)), jgetf_DOWN(l_angleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DirectionUtil__uget_directionArray2(this), jm_getValue_0(jgetf_LEFT(l_directionFactory)), jgetf_LEFT(l_angleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DirectionUtil__uget_directionArray2(this), jm_getValue_0(jgetf_RIGHT(l_directionFactory)), jgetf_RIGHT(l_angleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DirectionUtil__uget_directionArray2(this), jm_getValue_0(jgetf_UP(l_directionFactory)), jgetf_UP(l_angleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(DirectionUtil__uget_directionArray2(this), jm_getValue_0(jgetf_DOWN(l_directionFactory)), jgetf_DOWN(l_angleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DirectionUtil__new_0%()
    Local this%
    DirectionUtil__clinit()
    this = jnew(jcid_DirectionUtil, jsize_DirectionUtil)
    DirectionUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DirectionUtil__m_getAngle_1__pO%(this%, p_direction%)
    Local l_direction%
    l_direction = p_direction
    Return jr_aget(DirectionUtil__uget_directionArray2(this), jm_getValue_0(l_direction))
    Return 0
    Return 0
End Function
Function DirectionUtil__m_getFrameAngle_1__pO%(this%, p_direction%)
    Local l_direction%
    l_direction = p_direction
    Return jr_aget(DirectionUtil__uget_directionArray(this), jm_getValue_0(l_direction))
    Return 0
    Return 0
End Function

