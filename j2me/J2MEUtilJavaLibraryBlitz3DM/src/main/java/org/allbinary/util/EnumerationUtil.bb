; jpackage org.allbinary.util
; jclass EnumerationUtil extends Object
Global EnumerationUtil__sinit% = 0
Global EnumerationUtil__sv_instance% = 0
Function EnumerationUtil__sget_instance%()
    EnumerationUtil__clinit()
    Return EnumerationUtil__sv_instance
    Return 0
End Function
Function EnumerationUtil__sset_instance%(v%)
    EnumerationUtil__clinit()
    EnumerationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function EnumerationUtil__clinit%()
    If (EnumerationUtil__sinit <> 0) Then
        Return 0
    EndIf
    EnumerationUtil__sinit = 1
    Object__clinit()
    EnumerationUtil__sv_instance = EnumerationUtil__new_0()
    Return 0
    Return 0
End Function
Function EnumerationUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function EnumerationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return EnumerationUtil__initFields(this)
    Return 0
End Function
Function EnumerationUtil__new_0%()
    Local this%
    EnumerationUtil__clinit()
    this = jnew(jcid_EnumerationUtil, jsize_EnumerationUtil)
    EnumerationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EnumerationUtil__s_getInstance_0%()
    EnumerationUtil__clinit()
    Return EnumerationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function EnumerationUtil__m_hasMoreElements_1__pO%(this%, p_enumeration%)
    Local l_enumeration%
    l_enumeration = p_enumeration
    Return jm_hasMoreElements_0(l_enumeration)
    Return 0
    Return 0
End Function
Function EnumerationUtil__m_nextElement_1__pO%(this%, p_enumeration%)
    Local l_enumeration%
    l_enumeration = p_enumeration
    Return jm_nextElement_0(l_enumeration)
    Return 0
    Return 0
End Function
Function EnumerationUtil__m_getAsArray_1__pO%(this%, p_enumeration%)
    Local l_enumeration%, l_basicArrayList%
    l_enumeration = p_enumeration
    l_basicArrayList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (jm_hasMoreElements_1__hO__xEnumeration(this, l_enumeration) <> 0)
        jm_add_1__hO(l_basicArrayList, jm_nextElement_1__hO__xEnumeration(this, l_enumeration))
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toArray_0(l_basicArrayList)
    Return 0
    Return 0
End Function

