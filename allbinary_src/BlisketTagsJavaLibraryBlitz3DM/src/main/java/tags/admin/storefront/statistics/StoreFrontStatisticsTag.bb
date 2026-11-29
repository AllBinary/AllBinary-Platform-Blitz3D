; jpackage tags.admin.storefront.statistics
; jclass StoreFrontStatisticsTag extends StoreValidationTransformTag
Global StoreFrontStatisticsTag__sinit% = 0
Function StoreFrontStatisticsTag__clinit%()
    If (StoreFrontStatisticsTag__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontStatisticsTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontStatisticsTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontStatisticsTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontStatisticsTag__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontStatisticsTag__new_0%()
    Local this%
    StoreFrontStatisticsTag__clinit()
    this = jnew(jcid_StoreFrontStatisticsTag, jsize_StoreFrontStatisticsTag)
    StoreFrontStatisticsTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontStatisticsTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_b9df161dbfe0ff26))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_782816c2f2380138))
                If (jexc <> 0) Then
                    Exit
                EndIf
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
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(StoreFrontStatisticsTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return StoreFrontStatisticsTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(StoreFrontStatisticsTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return StoreFrontStatisticsTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_782816c2f2380138 "views.admin.storefront.statistics.ValidationStoreFrontStatisticsView"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_b9df161dbfe0ff26 "Validation StoreFrontStatistics View"

