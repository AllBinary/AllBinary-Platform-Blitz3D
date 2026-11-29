; jpackage org.allbinary.logic.control.workflow
; jclass NewWorkFlowFactory extends Object
; jfield NewWorkFlowFactory logUtil
Global NewWorkFlowFactory__sinit% = 0
Global NewWorkFlowFactory__sv_instance% = 0
Function NewWorkFlowFactory__sget_instance%()
    NewWorkFlowFactory__clinit()
    Return NewWorkFlowFactory__sv_instance
    Return 0
End Function
Function NewWorkFlowFactory__sset_instance%(v%)
    NewWorkFlowFactory__clinit()
    NewWorkFlowFactory__sv_instance = v
    Return v
    Return 0
End Function
Function NewWorkFlowFactory__clinit%()
    If (NewWorkFlowFactory__sinit <> 0) Then
        Return 0
    EndIf
    NewWorkFlowFactory__sinit = 1
    Object__clinit()
    NewWorkFlowFactory__sv_instance = NewWorkFlowFactory__new_0()
    Return 0
    Return 0
End Function
Function NewWorkFlowFactory__initFields%(this%)
    NewWorkFlowFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NewWorkFlowFactory__s_getInstance_0%()
    NewWorkFlowFactory__clinit()
    Return NewWorkFlowFactory__sget_instance()
    Return 0
    Return 0
End Function
Function NewWorkFlowFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewWorkFlowFactory__initFields(this)
    Return 0
    Return 0
End Function
Function NewWorkFlowFactory__new_0%()
    Local this%
    NewWorkFlowFactory__clinit()
    this = jnew(jcid_NewWorkFlowFactory, jsize_NewWorkFlowFactory)
    NewWorkFlowFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NewWorkFlowFactory__m_getInstance_3__pOOO%(this%, p_abeClientInformation%, p_hashMap%, p_pageContext%)
    Local l_abeClientInformation%, l_hashMap%, l_pageContext%, l_className%, l_params%, l_classes%
    Local l_anyType%, jt_0%, l_e%, l_commonStrings%, jt_1%
    l_abeClientInformation = p_abeClientInformation
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Repeat
        l_className = jm_get_1__hS(l_hashMap, DynamicObjectData__sget_NAME())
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
        jr_aset(l_classes, 0, jr_classNameOf(l_hashMap))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 1, jm_getClass_2__hOS(AbeFactory__s_getInstance_0(), l_abeClientInformation, jr_str(jls_cb86803df62d7033)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_params, 0, l_hashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_params, 1, l_pageContext)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_anyType = jm_getInstance_4__hOSAA(AbeFactory__s_getInstance_0(), l_abeClientInformation, l_className, l_classes, l_params)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return WorkFlowWrapper__new_1(l_anyType)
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
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(NewWorkFlowFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_cdccd4e675907333), l_e)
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
                l_commonStrings = CommonStrings__s_getInstance_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_put_4__hSOSU(NewWorkFlowFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_cdccd4e675907333), l_e)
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
Function NewWorkFlowFactory__m_getInstance_2__pOS%(this%, p_abeClientInformation%, p_className%)
    Local l_abeClientInformation%, l_className%, l_stringUtil%, jt_0%, l_anyType%, jt_1%, l_e%
    Local l_commonStrings%, jt_2%
    l_abeClientInformation = p_abeClientInformation
    l_className = p_className
    Repeat
        l_stringUtil = StringUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_className <> 0)
        If jt_0 Then
            jt_0 = (jm_compareTo_1__hS(l_className, jgetf_EMPTY_STRING(l_stringUtil)) <> 0)
        EndIf
        If jt_0 Then
            l_anyType = jm_getInstance_4__hOSNN(AbeFactory__s_getInstance_0(), l_abeClientInformation, l_className, 0, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return WorkFlowWrapper__new_1(l_anyType)
        Else
            jthrow(Exception__new_1(jr_str(jls_eaaca0c20b47a543)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(NewWorkFlowFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_2 = (jexc <> 0)
        If jt_2 Then
            jt_2 = (jr_catch(jcid_Exception))
        EndIf
        If jt_2 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_commonStrings = CommonStrings__s_getInstance_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_put_4__hSOSU(NewWorkFlowFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_cb86803df62d7033 "javax.servlet.jsp.PageContext"
; jstr jls_cdccd4e675907333 "getInstance(HashMap)"
; jstr jls_eaaca0c20b47a543 "No WorkFlow ClassName"

