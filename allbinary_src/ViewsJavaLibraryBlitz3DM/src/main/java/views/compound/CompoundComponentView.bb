; jpackage views.compound
; jclass CompoundComponentView extends HttpStoreComponentView
; jfield CompoundComponentView logUtil
Global CompoundComponentView__sinit% = 0
Function CompoundComponentView__clinit%()
    If (CompoundComponentView__sinit <> 0) Then
        Return 0
    EndIf
    CompoundComponentView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function CompoundComponentView__initFields%(this%)
    CompoundComponentView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompoundComponentView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompoundComponentView__initFields(this)
    Return 0
    Return 0
End Function
Function CompoundComponentView__new_1%(p_transformInfoInterface%)
    Local this%
    CompoundComponentView__clinit()
    this = jnew(jcid_CompoundComponentView, jsize_CompoundComponentView)
    CompoundComponentView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompoundComponentView__m_view_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%
    Repeat
        l_success = XmlDocumentHelper__s_toString_1__hU(jm_getDoc_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_translate_1__hS(CompoundTransform__new_1(jm_getTransformInfoInterface_0(this)), l_success)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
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
            jm_put_4__hSOSU(CompoundComponentView__uget_logUtil(this), jgetf_EXCEPTION(CompoundComponentView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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

