; jpackage tags.generic
; jclass GenericViewTag extends TransformTag
; jfield GenericViewTag logUtil output file
Global GenericViewTag__sinit% = 0
Function GenericViewTag__clinit%()
    If (GenericViewTag__sinit <> 0) Then
        Return 0
    EndIf
    GenericViewTag__sinit = 1
    TransformTag__clinit()
    Return 0
    Return 0
End Function
Function GenericViewTag__initFields%(this%)
    GenericViewTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericViewTag__init_0%(this%)
    TransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericViewTag__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(GenericViewTag__uget_logUtil(this), jgetf_START(GenericViewTag__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(GenericViewTag__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericViewTag__new_0%()
    Local this%
    GenericViewTag__clinit()
    this = jnew(jcid_GenericViewTag, jsize_GenericViewTag)
    GenericViewTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericViewTag__m_setOutput_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    GenericViewTag__uset_output(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_NAME(InputOutputTypeData__s_getInstance_0()), GenericViewTag__uget_output(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericViewTag__m_setFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    GenericViewTag__uset_file(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_FILE(InputOutputTypeData__s_getInstance_0()), GenericViewTag__uget_file(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

