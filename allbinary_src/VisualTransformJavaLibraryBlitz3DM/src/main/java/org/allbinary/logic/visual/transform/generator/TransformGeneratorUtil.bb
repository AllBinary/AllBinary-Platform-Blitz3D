; jpackage org.allbinary.logic.visual.transform.generator
; jclass TransformGeneratorUtil extends Object
; jfield TransformGeneratorUtil logUtil
Global TransformGeneratorUtil__sinit% = 0
Global TransformGeneratorUtil__sv_instance% = 0
Function TransformGeneratorUtil__sget_instance%()
    TransformGeneratorUtil__clinit()
    Return TransformGeneratorUtil__sv_instance
    Return 0
End Function
Function TransformGeneratorUtil__sset_instance%(v%)
    TransformGeneratorUtil__clinit()
    TransformGeneratorUtil__sv_instance = v
    Return v
    Return 0
End Function
Function TransformGeneratorUtil__clinit%()
    If (TransformGeneratorUtil__sinit <> 0) Then
        Return 0
    EndIf
    TransformGeneratorUtil__sinit = 1
    Object__clinit()
    TransformGeneratorUtil__sv_instance = TransformGeneratorUtil__new_0()
    Return 0
    Return 0
End Function
Function TransformGeneratorUtil__initFields%(this%)
    TransformGeneratorUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformGeneratorUtil__s_getInstance_0%()
    TransformGeneratorUtil__clinit()
    Return TransformGeneratorUtil__sget_instance()
    Return 0
    Return 0
End Function
Function TransformGeneratorUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformGeneratorUtil__initFields(this)
    Return 0
    Return 0
End Function
Function TransformGeneratorUtil__new_0%()
    Local this%
    TransformGeneratorUtil__clinit()
    this = jnew(jcid_TransformGeneratorUtil, jsize_TransformGeneratorUtil)
    TransformGeneratorUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformGeneratorUtil__m_generate_3__pOOO%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_ownerTransformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_ownerTransformInfoInterface%
    Local l_componentInterface%, l_result%, l_httpTransformInfoInterface%, l_inputOutputTypeData%
    Local jt_0%, l_e%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_ownerTransformInfoInterface = p_ownerTransformInfoInterface
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformGeneratorUtil__uget_logUtil(this), jr_concat(jr_str(jls_ad15d40d11e6469a), jm_getName_0(l_transformInfoInterface)), this, jr_str(jls_5af88faf08a9099a))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_componentInterface = jm_getInstance_3__hOSO(TransformFactory__s_getInstance_0(), l_abeClientInformation, jm_getName_0(l_transformInfoInterface), l_ownerTransformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_view_0(l_componentInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_httpTransformInfoInterface = jm_getTransformInfoInterface_0(l_componentInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputOutputTypeData = InputOutputTypeData__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_indexOf_1__hS(l_result, jr_str(jls_be90728c11bf708f)) >= 0) Then
            jm_put_2__hSS(jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jgetf_NAME(l_inputOutputTypeData), jgetf_DEFAULT(l_inputOutputTypeData))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_put_2__hSS(jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jgetf_NAME(l_inputOutputTypeData), jgetf_DEFAULT_FRAGMENT(l_inputOutputTypeData))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_process_1__hS(StoreFileGenerator__new_1(jm_getTransformInfoInterface_0(l_componentInterface)), l_result)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformGeneratorUtil__uget_logUtil(this), jr_str(jls_673d91b4c28e4894), this, jr_str(jls_5af88faf08a9099a), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformGeneratorUtil__m_generate_3__pOOO%(this%, p_abeClientInformation%, p_transformInfoDomNode%, p_ownerTransformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoDomNode%, l_ownerTransformInfoInterface%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoDomNode = p_transformInfoDomNode
    l_ownerTransformInfoInterface = p_ownerTransformInfoInterface
    jm_generate_3__hOUO(this, l_abeClientInformation, jm_getTransformInfoInterface_0(l_transformInfoDomNode), l_ownerTransformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5af88faf08a9099a "generate()"
; jstr jls_673d91b4c28e4894 "Failed to generate a view"
; jstr jls_ad15d40d11e6469a "Generating View: "
; jstr jls_be90728c11bf708f "<HTML>"

