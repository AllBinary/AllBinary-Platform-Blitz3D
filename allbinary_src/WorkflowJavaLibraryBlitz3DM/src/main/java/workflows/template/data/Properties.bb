; jpackage workflows.template.data
; jclass Properties extends Object
; jfield Properties logUtil commonStrings propertiesHashMap
Global Properties__sinit% = 0
Function Properties__clinit%()
    If (Properties__sinit <> 0) Then
        Return 0
    EndIf
    Properties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Properties__initFields%(this%)
    Properties__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Properties__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Properties__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Properties__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(Properties__uget_logUtil(this), jr_str(jls_a2025f54d9d09201), this, jgetf_CONSTRUCTOR(Properties__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Properties__uset_propertiesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Properties__new_0%()
    Local this%
    Properties__clinit()
    this = jnew(jcid_Properties, jsize_Properties)
    Properties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Properties__m_getPropertiesHashMap_0%(this%)
    Return Properties__uget_propertiesHashMap(this)
    Return 0
    Return 0
End Function
Function Properties__m_doEndTag_0%(this%)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(Properties__uget_logUtil(this), jr_str(jls_bbc388fb6a7f1c0c), this, jr_str(jls_097d532704a04a36))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Properties__uset_propertiesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TagSupport__sget_EVAL_PAGE()
    Return 0
    Return 0
End Function
; jstr jls_097d532704a04a36 "doEndTag"
; jstr jls_a2025f54d9d09201 "Start/Tag"
; jstr jls_bbc388fb6a7f1c0c "Tag Ended"

