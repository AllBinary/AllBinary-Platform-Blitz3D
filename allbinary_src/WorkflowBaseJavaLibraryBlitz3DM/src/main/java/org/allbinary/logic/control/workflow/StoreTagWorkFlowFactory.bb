; jpackage org.allbinary.logic.control.workflow
; jclass StoreTagWorkFlowFactory extends Object
; jfield StoreTagWorkFlowFactory logUtil
Global StoreTagWorkFlowFactory__sinit% = 0
Global StoreTagWorkFlowFactory__sv_instance% = 0
Function StoreTagWorkFlowFactory__sget_instance%()
    StoreTagWorkFlowFactory__clinit()
    Return StoreTagWorkFlowFactory__sv_instance
    Return 0
End Function
Function StoreTagWorkFlowFactory__sset_instance%(v%)
    StoreTagWorkFlowFactory__clinit()
    StoreTagWorkFlowFactory__sv_instance = v
    Return v
    Return 0
End Function
Function StoreTagWorkFlowFactory__clinit%()
    If (StoreTagWorkFlowFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreTagWorkFlowFactory__sinit = 1
    Object__clinit()
    StoreTagWorkFlowFactory__sv_instance = StoreTagWorkFlowFactory__new_0()
    Return 0
    Return 0
End Function
Function StoreTagWorkFlowFactory__initFields%(this%)
    StoreTagWorkFlowFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreTagWorkFlowFactory__s_getInstance_0%()
    StoreTagWorkFlowFactory__clinit()
    Return StoreTagWorkFlowFactory__sget_instance()
    Return 0
    Return 0
End Function
Function StoreTagWorkFlowFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreTagWorkFlowFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StoreTagWorkFlowFactory__new_0%()
    Local this%
    StoreTagWorkFlowFactory__clinit()
    this = jnew(jcid_StoreTagWorkFlowFactory, jsize_StoreTagWorkFlowFactory)
    StoreTagWorkFlowFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreTagWorkFlowFactory__m_getInstance_3__pOOO%(this%, p_abeClientInformation%, p_propertiesHashMap%, p_pageContext%)
    Local l_abeClientInformation%, l_propertiesHashMap%, l_pageContext%, l_workFlowClassName%
    Local l_stringBuffer%, l_commonStrings%, l_params%, l_classes%, jt_0%, l_e%, jt_1%
    l_abeClientInformation = p_abeClientInformation
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    Repeat
        l_workFlowClassName = jm_get_1__hS(l_propertiesHashMap, DynamicObjectData__sget_NAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_f3ce7cb207d2a6b8))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_workFlowClassName)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_b4d414045ddc319a))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_classNameOf(StoreTagWorkFlowFactory__sget_instance()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(StoreTagWorkFlowFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_GET_INSTANCE(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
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
            jm_append_1__hS(l_stringBuffer, jr_str(jls_535aa0edcc4ac617))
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
            jm_append_1__hS(l_stringBuffer, jr_classNameOf(StoreTagWorkFlowFactory__sget_instance()))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(StoreTagWorkFlowFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
                jm_append_1__hS(l_stringBuffer, jr_str(jls_535aa0edcc4ac617))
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
                jm_append_1__hS(l_stringBuffer, jr_classNameOf(StoreTagWorkFlowFactory__sget_instance()))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_commonStrings = CommonStrings__s_getInstance_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_put_4__hSOSU(StoreTagWorkFlowFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_535aa0edcc4ac617 "Error Creating WorkFlow: "
; jstr jls_b4d414045ddc319a "->"
; jstr jls_cb86803df62d7033 "javax.servlet.jsp.PageContext"
; jstr jls_f3ce7cb207d2a6b8 "Creating WorkFlow: "

