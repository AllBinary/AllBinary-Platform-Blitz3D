; jpackage org.allbinary.logic.visual.transform.template
; jclass TransformTemplateFactory extends Object
; jfield TransformTemplateFactory logUtil
Global TransformTemplateFactory__sinit% = 0
Global TransformTemplateFactory__sv_instance% = 0
Function TransformTemplateFactory__sget_instance%()
    TransformTemplateFactory__clinit()
    Return TransformTemplateFactory__sv_instance
    Return 0
End Function
Function TransformTemplateFactory__sset_instance%(v%)
    TransformTemplateFactory__clinit()
    TransformTemplateFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TransformTemplateFactory__clinit%()
    If (TransformTemplateFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformTemplateFactory__sinit = 1
    Object__clinit()
    TransformTemplateFactory__sv_instance = TransformTemplateFactory__new_0()
    Return 0
    Return 0
End Function
Function TransformTemplateFactory__initFields%(this%)
    TransformTemplateFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformTemplateFactory__s_getInstance_0%()
    TransformTemplateFactory__clinit()
    Return TransformTemplateFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TransformTemplateFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformTemplateFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformTemplateFactory__new_0%()
    Local this%
    TransformTemplateFactory__clinit()
    this = jnew(jcid_TransformTemplateFactory, jsize_TransformTemplateFactory)
    TransformTemplateFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformTemplateFactory__m_getInstance_4__pOSOO%(this%, p_abeClientInformation%, p_templateName%, p_propertiesHashMap%, p_pageContext%)
    Local l_abeClientInformation%, l_templateName%, l_propertiesHashMap%, l_pageContext%, l_transformInfoEntity%
    Local l_transformInfoInterface%, jt_0%, l_e%, l_error%
    l_abeClientInformation = p_abeClientInformation
    l_templateName = p_templateName
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    Repeat
        l_transformInfoEntity = TransformInfoEntityBuilder__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_transformInfoInterface = jm_get_3__hSOO(l_transformInfoEntity, l_templateName, l_propertiesHashMap, l_pageContext)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getInstance_2__hOO(TransformInfoObjectFactory__s_getInstance_0(), l_abeClientInformation, l_transformInfoInterface)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_bdaf64b9db6b508a)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformTemplateFactory__uget_logUtil(this), jr_concat(jr_concat(l_error, l_templateName), jr_str(jls_48f63c6ec039e425)), this, jr_str(jls_8891188d914fe358), l_e)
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
; jstr jls_48f63c6ec039e425 "->TemplateFactory"
; jstr jls_8891188d914fe358 "getInstance(viewName, HashMap, PageContext)"
; jstr jls_bdaf64b9db6b508a "Failed To Get Instance"

