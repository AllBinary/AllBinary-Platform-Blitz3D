; jpackage views.business.context.modules.storefront.generator
; jclass PreviewGeneratorStoreFrontContextView extends GeneratorStoreFrontContextView
; jfield PreviewGeneratorStoreFrontContextView logUtil
Global PreviewGeneratorStoreFrontContextView__sinit% = 0
Function PreviewGeneratorStoreFrontContextView__clinit%()
    If (PreviewGeneratorStoreFrontContextView__sinit <> 0) Then
        Return 0
    EndIf
    PreviewGeneratorStoreFrontContextView__sinit = 1
    GeneratorStoreFrontContextView__clinit()
    Return 0
    Return 0
End Function
Function PreviewGeneratorStoreFrontContextView__initFields%(this%)
    PreviewGeneratorStoreFrontContextView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreviewGeneratorStoreFrontContextView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    GeneratorStoreFrontContextView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreviewGeneratorStoreFrontContextView__initFields(this)
    Return 0
    Return 0
End Function
Function PreviewGeneratorStoreFrontContextView__new_1%(p_transformInfoInterface%)
    Local this%
    PreviewGeneratorStoreFrontContextView__clinit()
    this = jnew(jcid_PreviewGeneratorStoreFrontContextView, jsize_PreviewGeneratorStoreFrontContextView)
    PreviewGeneratorStoreFrontContextView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreviewGeneratorStoreFrontContextView__m_view_0%(this%)
    Local l_httpTransformInfoInterface%, jt_0%, l_e%
    Repeat
        l_httpTransformInfoInterface = jm_getTransformInfoInterface_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jgetf_PARTIAL(TransformInfoData__s_getInstance_0()), jr_concat(jgetf_SPACE(CommonSeps__s_getInstance_0()), jgetf_PREVIEW(TransformInfosData__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_view_1__hS(this, jgetf_PREVIEW(TransformInfosData__s_getInstance_0()))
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
            jm_put_4__hSOSU(PreviewGeneratorStoreFrontContextView__uget_logUtil(this), jgetf_EXCEPTION(PreviewGeneratorStoreFrontContextView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_e7d89f033c027be4 "view()"

