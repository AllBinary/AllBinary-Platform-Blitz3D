; jpackage org.allbinary.logic.communication.http.request
; jclass HttpRequestUtil extends Object
Global HttpRequestUtil__sinit% = 0
Global HttpRequestUtil__sv_instance% = 0
Function HttpRequestUtil__sget_instance%()
    HttpRequestUtil__clinit()
    Return HttpRequestUtil__sv_instance
    Return 0
End Function
Function HttpRequestUtil__sset_instance%(v%)
    HttpRequestUtil__clinit()
    HttpRequestUtil__sv_instance = v
    Return v
    Return 0
End Function
Function HttpRequestUtil__clinit%()
    If (HttpRequestUtil__sinit <> 0) Then
        Return 0
    EndIf
    HttpRequestUtil__sinit = 1
    Object__clinit()
    HttpRequestUtil__sv_instance = HttpRequestUtil__new_0()
    Return 0
    Return 0
End Function
Function HttpRequestUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function HttpRequestUtil__s_getInstance_0%()
    HttpRequestUtil__clinit()
    Return HttpRequestUtil__sget_instance()
    Return 0
    Return 0
End Function
Function HttpRequestUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpRequestUtil__initFields(this)
    Return 0
    Return 0
End Function
Function HttpRequestUtil__new_0%()
    Local this%
    HttpRequestUtil__clinit()
    this = jnew(jcid_HttpRequestUtil, jsize_HttpRequestUtil)
    HttpRequestUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HttpRequestUtil__m_getLastSeparatorIndex_1__pS%(this%, p_requestPath%)
    Local l_requestPath%, l_beginIndex%
    l_requestPath = p_requestPath
    l_beginIndex = jm_lastIndexOf_1__hS(l_requestPath, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_beginIndex < 0) Then
        l_beginIndex = jm_lastIndexOf_1__hS(l_requestPath, jr_str(jls_28d397e87306b863))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_beginIndex
    Return 0
    Return 0
End Function
Function HttpRequestUtil__m_generateFileName_1__pS%(this%, p_requestPath%)
    Local l_requestPath%, l_beginIndex%
    l_requestPath = p_requestPath
    l_beginIndex = jm_getLastSeparatorIndex_1__hS(this, l_requestPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_beginIndex < 0) Then
        Return l_requestPath
    Else
        Return jm_substring_1__hI(l_requestPath, (l_beginIndex + 1))
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_28d397e87306b863 "\"

