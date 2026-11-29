; jpackage tags.admin
; jclass DateRangeOrderHistoryTag extends StoreValidationTransformTag
; jfield DateRangeOrderHistoryTag logUtil status
Global DateRangeOrderHistoryTag__sinit% = 0
Function DateRangeOrderHistoryTag__clinit%()
    If (DateRangeOrderHistoryTag__sinit <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryTag__initFields%(this%)
    DateRangeOrderHistoryTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryTag__initFields(this)
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryTag__new_0%()
    Local this%
    DateRangeOrderHistoryTag__clinit()
    this = jnew(jcid_DateRangeOrderHistoryTag, jsize_DateRangeOrderHistoryTag)
    DateRangeOrderHistoryTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DateRangeOrderHistoryTag__m_setStatus_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    DateRangeOrderHistoryTag__uset_status(this, l_value)
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(DateRangeOrderHistoryTag__uget_logUtil(this), jr_str(jls_37ac2e5839d982f1), this, jgetf_DO_START_TAG(DateRangeOrderHistoryTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setName_1__hS(this, jr_str(jls_d06d2b1fa0ee61d4))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setObjectFile_1__hS(this, jr_str(jls_6b587bb5d7834079))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hU(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
            Else
                jthrow(Exception__new_1(jr_concat(jr_str(jls_1249c38411b28ec9), jr_strOf(jm_getCommand_0(this)))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return StoreValidationTransformTag__m_doStartTag_0(this)
        EndIf
        jthrow(Exception__new_1(jr_str(jls_9dc8fcc0780ca77c)))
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
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(DateRangeOrderHistoryTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return DateRangeOrderHistoryTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_37ac2e5839d982f1 "Tag Start"
; jstr jls_6b587bb5d7834079 "views.admin.orderhistory.DateRangeOrderHistoryView"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_d06d2b1fa0ee61d4 "Range Order History View"

