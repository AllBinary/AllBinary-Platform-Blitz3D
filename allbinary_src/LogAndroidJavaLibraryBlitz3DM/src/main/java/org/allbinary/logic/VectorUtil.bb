; jpackage org.allbinary.logic
; jclass VectorUtil extends Object
Global VectorUtil__sinit% = 0
Global VectorUtil__sv_instance% = 0
Function VectorUtil__sget_instance%()
    VectorUtil__clinit()
    Return VectorUtil__sv_instance
    Return 0
End Function
Function VectorUtil__sset_instance%(v%)
    VectorUtil__clinit()
    VectorUtil__sv_instance = v
    Return v
    Return 0
End Function
Function VectorUtil__clinit%()
    If (VectorUtil__sinit <> 0) Then
        Return 0
    EndIf
    VectorUtil__sinit = 1
    Object__clinit()
    VectorUtil__sv_instance = VectorUtil__new_0()
    Return 0
    Return 0
End Function
Function VectorUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function VectorUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return VectorUtil__initFields(this)
    Return 0
End Function
Function VectorUtil__new_0%()
    Local this%
    VectorUtil__clinit()
    this = jnew(jcid_VectorUtil, jsize_VectorUtil)
    VectorUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorUtil__s_getInstance_0%()
    VectorUtil__clinit()
    Return VectorUtil__sget_instance()
    Return 0
    Return 0
End Function
Function VectorUtil__m_getSize_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_vector%
    l_anyType = p_anyType
    l_vector = l_anyType
    Return jm_size_0(l_vector)
    Return 0
    Return 0
End Function
Function VectorUtil__m_elementAt_2__pOI%(this%, p_anyType%, p_index%)
    Local l_anyType%, l_index%, l_vector%
    l_anyType = p_anyType
    l_index = p_index
    l_vector = l_anyType
    Return jm_elementAt_1__hI(l_vector, l_index)
    Return 0
    Return 0
End Function

