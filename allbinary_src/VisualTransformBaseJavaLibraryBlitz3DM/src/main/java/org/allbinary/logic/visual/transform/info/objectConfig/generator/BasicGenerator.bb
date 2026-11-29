; jpackage org.allbinary.logic.visual.transform.info.objectConfig.generator
; jclass BasicGenerator extends TransformInfoObjectConfigGenerator
; jfield BasicGenerator logUtil
Global BasicGenerator__sinit% = 0
Function BasicGenerator__clinit%()
    If (BasicGenerator__sinit <> 0) Then
        Return 0
    EndIf
    BasicGenerator__sinit = 1
    TransformInfoObjectConfigGenerator__clinit()
    Return 0
    Return 0
End Function
Function BasicGenerator__initFields%(this%)
    BasicGenerator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGenerator__init_0%(this%)
    TransformInfoObjectConfigGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGenerator__initFields(this)
    Return 0
    Return 0
End Function
Function BasicGenerator__new_0%()
    Local this%
    BasicGenerator__clinit()
    this = jnew(jcid_BasicGenerator, jsize_BasicGenerator)
    BasicGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGenerator__m_process_1__pS%(this%, p_input%)
    Local l_input%
    l_input = p_input
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(BasicGenerator__uget_logUtil(this), jr_str(jls_643562a9ae7099c8), this, jgetf_PROCESS(BasicGenerator__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_input
    Return 0
    Return 0
End Function
; jstr jls_643562a9ae7099c8 "Processing"

