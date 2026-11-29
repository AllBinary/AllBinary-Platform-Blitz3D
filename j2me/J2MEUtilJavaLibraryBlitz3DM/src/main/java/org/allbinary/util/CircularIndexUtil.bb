; jpackage org.allbinary.util
; jclass CircularIndexUtil extends Object
; jfield CircularIndexUtil index lastIndex size
Global CircularIndexUtil__sinit% = 0
Global CircularIndexUtil__sv_NULL_CIRCULAR_INDEX_UTIL% = 0
Function CircularIndexUtil__sget_NULL_CIRCULAR_INDEX_UTIL%()
    CircularIndexUtil__clinit()
    Return CircularIndexUtil__sv_NULL_CIRCULAR_INDEX_UTIL
    Return 0
End Function
Function CircularIndexUtil__sset_NULL_CIRCULAR_INDEX_UTIL%(v%)
    CircularIndexUtil__clinit()
    CircularIndexUtil__sv_NULL_CIRCULAR_INDEX_UTIL = v
    Return v
    Return 0
End Function
Function CircularIndexUtil__clinit%()
    If (CircularIndexUtil__sinit <> 0) Then
        Return 0
    EndIf
    CircularIndexUtil__sinit = 1
    Object__clinit()
    CircularIndexUtil__sv_NULL_CIRCULAR_INDEX_UTIL = CircularIndexUtil__new_2(0, 0)
    Return 0
    Return 0
End Function
Function CircularIndexUtil__initFields%(this%)
    CircularIndexUtil__uset_index(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CircularIndexUtil__uset_lastIndex(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CircularIndexUtil__uset_size(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CircularIndexUtil__init_2%(this%, p_index%, p_size%)
    Local l_index%, l_size%
    l_index = p_index
    l_size = p_size
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CircularIndexUtil__initFields(this)
    jm_setSize_1__hI(this, l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setIndex_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CircularIndexUtil__new_2%(p_index%, p_size%)
    Local this%
    CircularIndexUtil__clinit()
    this = jnew(jcid_CircularIndexUtil, jsize_CircularIndexUtil)
    CircularIndexUtil__init_2(this, p_index, p_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CircularIndexUtil__m_next_0%(this%)
    If (CircularIndexUtil__uget_index(this) >= CircularIndexUtil__uget_lastIndex(this)) Then
        CircularIndexUtil__uset_index(this, 0)
    Else
        CircularIndexUtil__uset_index(this, (CircularIndexUtil__uget_index(this) + 1))
    EndIf
    Return CircularIndexUtil__uget_index(this)
    Return 0
    Return 0
End Function
Function CircularIndexUtil__m_previous_0%(this%)
    If (CircularIndexUtil__uget_index(this) < 1) Then
        CircularIndexUtil__uset_index(this, CircularIndexUtil__uget_lastIndex(this))
    Else
        CircularIndexUtil__uset_index(this, (CircularIndexUtil__uget_index(this) - 1))
    EndIf
    Return CircularIndexUtil__uget_index(this)
    Return 0
    Return 0
End Function
Function CircularIndexUtil__m_setIndex_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    If (l_index > CircularIndexUtil__uget_lastIndex(this)) Then
        Return 0
    EndIf
    CircularIndexUtil__uset_index(this, l_index)
    Return 0
    Return 0
End Function
Function CircularIndexUtil__m_getIndex_0%(this%)
    Return CircularIndexUtil__uget_index(this)
    Return 0
    Return 0
End Function
Function CircularIndexUtil__s_createInstance_1__pI%(p_max%)
    Local l_max%
    CircularIndexUtil__clinit()
    l_max = p_max
    Return CircularIndexUtil__new_2(0, l_max)
    Return 0
    Return 0
End Function
Function CircularIndexUtil__s_createInstanceAt_2__pII%(p_index%, p_max%)
    Local l_index%, l_max%
    CircularIndexUtil__clinit()
    l_index = p_index
    l_max = p_max
    Return CircularIndexUtil__new_2(l_index, l_max)
    Return 0
    Return 0
End Function
Function CircularIndexUtil__m_setSize_1__pI%(this%, p_size%)
    Local l_size%
    l_size = p_size
    CircularIndexUtil__uset_size(this, l_size)
    CircularIndexUtil__uset_lastIndex(this, (l_size - 1))
    CircularIndexUtil__uset_index(this, 0)
    Return 0
    Return 0
End Function
Function CircularIndexUtil__m_getSize_0%(this%)
    Return CircularIndexUtil__uget_size(this)
    Return 0
    Return 0
End Function
Function CircularIndexUtil__m_toString_0%(this%)
    Return jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_INDEX_LABEL(CommonLabels__s_getInstance_0())), CircularIndexUtil__uget_index(this)), jr_str(jls_dc72c1b82d4c1a0d)), CircularIndexUtil__uget_lastIndex(this)), jr_str(jls_53fb5491b417cdf3)), CircularIndexUtil__uget_size(this)))
    Return 0
    Return 0
End Function
; jstr jls_53fb5491b417cdf3 "size: "
; jstr jls_dc72c1b82d4c1a0d "lastIndex: "

