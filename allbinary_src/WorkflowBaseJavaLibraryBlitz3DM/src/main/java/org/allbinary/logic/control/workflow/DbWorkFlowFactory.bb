; jpackage org.allbinary.logic.control.workflow
; jclass DbWorkFlowFactory extends Object
; jfield DbWorkFlowFactory logUtil
Global DbWorkFlowFactory__sinit% = 0
Global DbWorkFlowFactory__sv_instance% = 0
Function DbWorkFlowFactory__sget_instance%()
    DbWorkFlowFactory__clinit()
    Return DbWorkFlowFactory__sv_instance
    Return 0
End Function
Function DbWorkFlowFactory__sset_instance%(v%)
    DbWorkFlowFactory__clinit()
    DbWorkFlowFactory__sv_instance = v
    Return v
    Return 0
End Function
Function DbWorkFlowFactory__clinit%()
    If (DbWorkFlowFactory__sinit <> 0) Then
        Return 0
    EndIf
    DbWorkFlowFactory__sinit = 1
    Object__clinit()
    DbWorkFlowFactory__sv_instance = DbWorkFlowFactory__new_0()
    Return 0
    Return 0
End Function
Function DbWorkFlowFactory__initFields%(this%)
    DbWorkFlowFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DbWorkFlowFactory__s_getInstance_0%()
    DbWorkFlowFactory__clinit()
    Return DbWorkFlowFactory__sget_instance()
    Return 0
    Return 0
End Function
Function DbWorkFlowFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbWorkFlowFactory__initFields(this)
    Return 0
    Return 0
End Function
Function DbWorkFlowFactory__new_0%()
    Local this%
    DbWorkFlowFactory__clinit()
    this = jnew(jcid_DbWorkFlowFactory, jsize_DbWorkFlowFactory)
    DbWorkFlowFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DbWorkFlowFactory__m_getInstance_2__pOO%(this%, p_abeClientInformation%, p_hashMap%)
    Local l_abeClientInformation%, l_hashMap%, l_className%, l_params%, l_classes%, l_anyType%
    Local jt_0%, l_e%, l_commonStrings%, jt_1%
    l_abeClientInformation = p_abeClientInformation
    l_hashMap = p_hashMap
    Repeat
        l_className = jm_get_1__hS(l_hashMap, DynamicObjectData__sget_NAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_params = jr_newArray(1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_classes = jr_newArray(1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 0, jr_classNameOf(l_hashMap))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_params, 0, l_hashMap)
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
            jm_put_4__hSOSU(DbWorkFlowFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_cdccd4e675907333), l_e)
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
                jm_put_4__hSOSU(DbWorkFlowFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_cdccd4e675907333), l_e)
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
; jstr jls_cdccd4e675907333 "getInstance(HashMap)"

