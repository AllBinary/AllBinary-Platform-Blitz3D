; jpackage org.allbinary
; jclass J2SEUtil extends Object
Global J2SEUtil__sinit% = 0
Global J2SEUtil__sv_instance% = 0
Function J2SEUtil__sget_instance%()
    J2SEUtil__clinit()
    Return J2SEUtil__sv_instance
    Return 0
End Function
Function J2SEUtil__sset_instance%(v%)
    J2SEUtil__clinit()
    J2SEUtil__sv_instance = v
    Return v
    Return 0
End Function
Function J2SEUtil__clinit%()
    If (J2SEUtil__sinit <> 0) Then
        Return 0
    EndIf
    J2SEUtil__sinit = 1
    Object__clinit()
    J2SEUtil__sv_instance = J2SEUtil__new_0()
    Return 0
    Return 0
End Function
Function J2SEUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function J2SEUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return J2SEUtil__initFields(this)
    Return 0
End Function
Function J2SEUtil__new_0%()
    Local this%
    J2SEUtil__clinit()
    this = jnew(jcid_J2SEUtil, jsize_J2SEUtil)
    J2SEUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function J2SEUtil__s_getInstance_0%()
    J2SEUtil__clinit()
    Return J2SEUtil__sget_instance()
    Return 0
    Return 0
End Function
Function J2SEUtil__m_getHashMapAsArray_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, l_objectArray%
    l_hashMap = p_hashMap
    l_objectArray = jm_toArray_0(jm_keySet_0(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_objectArray
    Return 0
    Return 0
End Function
Function J2SEUtil__m_getMapAsArray_1__pO%(this%, p_map%)
    Local l_map%, l_objectArray%
    l_map = p_map
    l_objectArray = jm_toArray_0(jm_keySet_0(l_map))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_objectArray
    Return 0
    Return 0
End Function
Function J2SEUtil__m_getSetAsArray_1__pO%(this%, p_set%)
    Local l_set%, l_objectArray%
    l_set = p_set
    l_objectArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_objectArray
    Return 0
    Return 0
End Function

