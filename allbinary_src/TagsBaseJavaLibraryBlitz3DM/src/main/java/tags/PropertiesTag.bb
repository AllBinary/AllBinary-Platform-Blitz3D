; jpackage tags
; jclass PropertiesTag extends CommandTag
; jfield PropertiesTag logUtil propertiesHashMap
Global PropertiesTag__sinit% = 0
Function PropertiesTag__clinit%()
    If (PropertiesTag__sinit <> 0) Then
        Return 0
    EndIf
    PropertiesTag__sinit = 1
    CommandTag__clinit()
    Return 0
    Return 0
End Function
Function PropertiesTag__initFields%(this%)
    PropertiesTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PropertiesTag__init_0%(this%)
    CommandTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesTag__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(PropertiesTag__uget_logUtil(this), jgetf_START(PropertiesTag__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(PropertiesTag__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    PropertiesTag__uset_propertiesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PropertiesTag__new_0%()
    Local this%
    PropertiesTag__clinit()
    this = jnew(jcid_PropertiesTag, jsize_PropertiesTag)
    PropertiesTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PropertiesTag__m_getPropertiesHashMap_0%(this%)
    Return PropertiesTag__uget_propertiesHashMap(this)
    Return 0
    Return 0
End Function
Function PropertiesTag__m_doEndTag_0%(this%)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(PropertiesTag__uget_logUtil(this), jr_str(jls_bbc388fb6a7f1c0c), this, jr_str(jls_097d532704a04a36))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    PropertiesTag__uset_propertiesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PropertiesTag__uget_EVAL_PAGE(this)
    Return 0
    Return 0
End Function
; jstr jls_097d532704a04a36 "doEndTag"
; jstr jls_bbc388fb6a7f1c0c "Tag Ended"

