; jpackage org.allbinary.logic.communication.http
; jclass AcceptableResponseUtil extends Object
; jfield AcceptableResponseUtil candidateVector tagNameVector
Global AcceptableResponseUtil__sinit% = 0
Global AcceptableResponseUtil__sv_instance% = 0
Function AcceptableResponseUtil__sget_instance%()
    AcceptableResponseUtil__clinit()
    Return AcceptableResponseUtil__sv_instance
    Return 0
End Function
Function AcceptableResponseUtil__sset_instance%(v%)
    AcceptableResponseUtil__clinit()
    AcceptableResponseUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AcceptableResponseUtil__clinit%()
    If (AcceptableResponseUtil__sinit <> 0) Then
        Return 0
    EndIf
    AcceptableResponseUtil__sinit = 1
    Object__clinit()
    AcceptableResponseUtil__sv_instance = AcceptableResponseUtil__new_0()
    jm_hashCode_1__hU(TsUtil__s_getInstance_0(), jgetf_HTML(AcceptableResponseFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AcceptableResponseUtil__initFields%(this%)
    AcceptableResponseUtil__uset_candidateVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AcceptableResponseUtil__uset_tagNameVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AcceptableResponseUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AcceptableResponseUtil__initFields(this)
    Return 0
End Function
Function AcceptableResponseUtil__new_0%()
    Local this%
    AcceptableResponseUtil__clinit()
    this = jnew(jcid_AcceptableResponseUtil, jsize_AcceptableResponseUtil)
    AcceptableResponseUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AcceptableResponseUtil__s_getInstance_0%()
    AcceptableResponseUtil__clinit()
    Return AcceptableResponseUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AcceptableResponseUtil__m_get_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(AcceptableResponseUtil__uget_candidateVector(this), l_index)
    Return 0
    Return 0
End Function
Function AcceptableResponseUtil__m_getTagName_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(AcceptableResponseUtil__uget_tagNameVector(this), l_index)
    Return 0
    Return 0
End Function
Function AcceptableResponseUtil__m_size_0%(this%)
    Return jm_size_0(AcceptableResponseUtil__uget_candidateVector(this))
    Return 0
    Return 0
End Function

