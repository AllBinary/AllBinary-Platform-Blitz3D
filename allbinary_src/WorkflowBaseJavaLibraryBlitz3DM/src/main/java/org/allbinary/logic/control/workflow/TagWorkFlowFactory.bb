; jpackage org.allbinary.logic.control.workflow
; jclass TagWorkFlowFactory extends Object
; jfield TagWorkFlowFactory logUtil
Global TagWorkFlowFactory__sinit% = 0
Global TagWorkFlowFactory__sv_instance% = 0
Function TagWorkFlowFactory__sget_instance%()
    TagWorkFlowFactory__clinit()
    Return TagWorkFlowFactory__sv_instance
    Return 0
End Function
Function TagWorkFlowFactory__sset_instance%(v%)
    TagWorkFlowFactory__clinit()
    TagWorkFlowFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TagWorkFlowFactory__clinit%()
    If (TagWorkFlowFactory__sinit <> 0) Then
        Return 0
    EndIf
    TagWorkFlowFactory__sinit = 1
    Object__clinit()
    TagWorkFlowFactory__sv_instance = TagWorkFlowFactory__new_0()
    Return 0
    Return 0
End Function
Function TagWorkFlowFactory__initFields%(this%)
    TagWorkFlowFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TagWorkFlowFactory__s_getInstance_0%()
    TagWorkFlowFactory__clinit()
    Return TagWorkFlowFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TagWorkFlowFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TagWorkFlowFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TagWorkFlowFactory__new_0%()
    Local this%
    TagWorkFlowFactory__clinit()
    this = jnew(jcid_TagWorkFlowFactory, jsize_TagWorkFlowFactory)
    TagWorkFlowFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TagWorkFlowFactory__m_getInstance_3__pOOO%(this%, p_abeClientInformation%, p_propertiesHashMap%, p_pageContext%)
    Local l_abeClientInformation%, l_propertiesHashMap%, l_pageContext%, l_workFlowClassName%
    Local l_params%, l_classes%, jt_0%, l_e%, l_stringBuffer%, l_commonStrings%, jt_1%
    l_abeClientInformation = p_abeClientInformation
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    Repeat
        l_workFlowClassName = jm_get_1__hS(l_propertiesHashMap, DynamicObjectData__sget_NAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_params = jr_newArray(2)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_classes = jr_newArray(2)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 0, jr_classNameOf(l_propertiesHashMap))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 1, jm_getClass_2__hOS(AbeFactory__s_getInstance_0(), l_abeClientInformation, jr_str(jls_cb86803df62d7033)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_params, 0, l_propertiesHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_params, 1, l_pageContext)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getInstance_4__hOSAA(AbeFactory__s_getInstance_0(), l_abeClientInformation, l_workFlowClassName, l_classes, l_params)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_workFlowClassName = jm_get_1__hS(l_propertiesHashMap, DynamicObjectData__sget_NAME())
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c515dbf005e41a57))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, l_workFlowClassName)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_b4d414045ddc319a))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_classNameOf(TagWorkFlowFactory__sget_instance()))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(TagWorkFlowFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_workFlowClassName = jm_get_1__hS(l_propertiesHashMap, DynamicObjectData__sget_NAME())
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_c515dbf005e41a57))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, l_workFlowClassName)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_b4d414045ddc319a))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_classNameOf(TagWorkFlowFactory__sget_instance()))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_commonStrings = CommonStrings__s_getInstance_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_put_4__hSOSU(TagWorkFlowFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jthrow(l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_b4d414045ddc319a "->"
; jstr jls_c515dbf005e41a57 "Failed To Get Instance: "
; jstr jls_cb86803df62d7033 "javax.servlet.jsp.PageContext"

