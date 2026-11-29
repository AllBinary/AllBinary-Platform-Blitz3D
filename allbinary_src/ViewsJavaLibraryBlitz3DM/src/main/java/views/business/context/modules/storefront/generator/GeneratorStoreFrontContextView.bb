; jpackage views.business.context.modules.storefront.generator
; jclass GeneratorStoreFrontContextView extends HttpStoreComponentView
; jfield GeneratorStoreFrontContextView logUtil
Global GeneratorStoreFrontContextView__sinit% = 0
Function GeneratorStoreFrontContextView__clinit%()
    If (GeneratorStoreFrontContextView__sinit <> 0) Then
        Return 0
    EndIf
    GeneratorStoreFrontContextView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function GeneratorStoreFrontContextView__initFields%(this%)
    GeneratorStoreFrontContextView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeneratorStoreFrontContextView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeneratorStoreFrontContextView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(GeneratorStoreFrontContextView__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(l_transformInfoInterface)), this, jgetf_CONSTRUCTOR(GeneratorStoreFrontContextView__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GeneratorStoreFrontContextView__new_1%(p_transformInfoInterface%)
    Local this%
    GeneratorStoreFrontContextView__clinit()
    this = jnew(jcid_GeneratorStoreFrontContextView, jsize_GeneratorStoreFrontContextView)
    GeneratorStoreFrontContextView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeneratorStoreFrontContextView__m_view_1__pS%(this%, p_group%)
    Local l_group%, l_result%
    l_group = p_group
    l_result = jm_generateComponentsFromObjectConfig_3__hUUS(TransformsGeneratorUtil__s_getInstance_0(), GeneratorStoreFrontContextView__uget_abeClientInformation(this), jm_getTransformInfoInterface_0(this), l_group)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        Return l_result
    Else
        Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    EndIf
    Return 0
    Return 0
End Function
Function GeneratorStoreFrontContextView__m_view_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return jm_view_1__hS(this, jgetf_ALL(TransformInfosData__s_getInstance_0()))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(GeneratorStoreFrontContextView__uget_logUtil(this), jgetf_EXCEPTION(GeneratorStoreFrontContextView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_a3719120b49eb653 "View Name: "
; jstr jls_e7d89f033c027be4 "view()"

