; jpackage org.allbinary.logic
; jclass StdUtil extends Object
; jfield StdUtil EMPTY_VECTOR NULL_TABLE NULL_MAP
Global StdUtil__sinit% = 0
Global StdUtil__sv_instance% = 0
Function StdUtil__sget_instance%()
    StdUtil__clinit()
    Return StdUtil__sv_instance
    Return 0
End Function
Function StdUtil__sset_instance%(v%)
    StdUtil__clinit()
    StdUtil__sv_instance = v
    Return v
    Return 0
End Function
Function StdUtil__clinit%()
    If (StdUtil__sinit <> 0) Then
        Return 0
    EndIf
    StdUtil__sinit = 1
    Object__clinit()
    StdUtil__sv_instance = StdUtil__new_0()
    Return 0
    Return 0
End Function
Function StdUtil__initFields%(this%)
    StdUtil__uset_EMPTY_VECTOR(this, jm_createVector_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StdUtil__uset_NULL_TABLE(this, jm_createHashtable_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StdUtil__uset_NULL_MAP(this, jm_createHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StdUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return StdUtil__initFields(this)
    Return 0
End Function
Function StdUtil__new_0%()
    Local this%
    StdUtil__clinit()
    this = jnew(jcid_StdUtil, jsize_StdUtil)
    StdUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StdUtil__s_getInstance_0%()
    StdUtil__clinit()
    Return StdUtil__sget_instance()
    Return 0
    Return 0
End Function
Function StdUtil__m_createStack_0%(this%)
    Return ABStack__new_0()
    Return 0
    Return 0
End Function
Function StdUtil__m_createVector_0%(this%)
    Return ABVector__new_0()
    Return 0
    Return 0
End Function
Function StdUtil__m_createHashtable_0%(this%)
    Return ABHashtable__new_0()
    Return 0
    Return 0
End Function
Function StdUtil__m_createHashMap_0%(this%)
    Return ABHashMap__new_0()
    Return 0
    Return 0
End Function

