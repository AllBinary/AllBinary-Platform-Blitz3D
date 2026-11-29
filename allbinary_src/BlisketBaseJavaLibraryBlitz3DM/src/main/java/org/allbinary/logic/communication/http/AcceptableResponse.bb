; jpackage org.allbinary.logic.communication.http
; jclass AcceptableResponse extends Object
; jfield AcceptableResponse logUtil commonStrings
Global AcceptableResponse__sinit% = 0
Function AcceptableResponse__clinit%()
    If (AcceptableResponse__sinit <> 0) Then
        Return 0
    EndIf
    AcceptableResponse__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AcceptableResponse__initFields%(this%)
    AcceptableResponse__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AcceptableResponse__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AcceptableResponse__init_3%(this%, p_candidate%, p_tagName%, p_index%)
    Local l_candidate%, l_tagName%, l_index%, l_acceptableResponseUtil%
    l_candidate = p_candidate
    l_tagName = p_tagName
    l_index = p_index
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AcceptableResponse__initFields(this)
    jm_putF_3__hSOS(AcceptableResponse__uget_logUtil(this), l_tagName, this, jgetf_CONSTRUCTOR(AcceptableResponse__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_acceptableResponseUtil = AcceptableResponseUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addAt_2__hIS(jgetf_candidateVector(l_acceptableResponseUtil), l_index, l_candidate)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addAt_2__hIS(jgetf_tagNameVector(l_acceptableResponseUtil), l_index, l_tagName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AcceptableResponse__new_3%(p_candidate%, p_tagName%, p_index%)
    Local this%
    AcceptableResponse__clinit()
    this = jnew(jcid_AcceptableResponse, jsize_AcceptableResponse)
    AcceptableResponse__init_3(this, p_candidate, p_tagName, p_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

