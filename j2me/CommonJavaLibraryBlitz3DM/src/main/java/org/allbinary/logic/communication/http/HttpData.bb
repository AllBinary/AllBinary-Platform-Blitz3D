; jpackage org.allbinary.logic.communication.http
; jclass HttpData extends Object
; jfield HttpData EQUALS PARAM_SEP URL_PARAM_SEP URL_LABEL
Global HttpData__sinit% = 0
Global HttpData__sv_instance% = 0
Function HttpData__sget_instance%()
    HttpData__clinit()
    Return HttpData__sv_instance
    Return 0
End Function
Function HttpData__sset_instance%(v%)
    HttpData__clinit()
    HttpData__sv_instance = v
    Return v
    Return 0
End Function
Function HttpData__clinit%()
    If (HttpData__sinit <> 0) Then
        Return 0
    EndIf
    HttpData__sinit = 1
    Object__clinit()
    HttpData__sv_instance = HttpData__new_0()
    Return 0
    Return 0
End Function
Function HttpData__initFields%(this%)
    HttpData__uset_URL_LABEL(this, jr_str(jls_040cb6176596217b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HttpData__s_getInstance_0%()
    HttpData__clinit()
    Return HttpData__sget_instance()
    Return 0
    Return 0
End Function
Function HttpData__init_0%(this%)
    Local l_commonSeps%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpData__initFields(this)
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpData__uset_EQUALS(this, jgetf_EQUALS(l_commonSeps))
    HttpData__uset_PARAM_SEP(this, jgetf_AMPERSAND(l_commonSeps))
    HttpData__uset_URL_PARAM_SEP(this, jgetf_QUESTION(l_commonSeps))
    Return 0
    Return 0
End Function
Function HttpData__new_0%()
    Local this%
    HttpData__clinit()
    this = jnew(jcid_HttpData, jsize_HttpData)
    HttpData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_040cb6176596217b "Url: "

