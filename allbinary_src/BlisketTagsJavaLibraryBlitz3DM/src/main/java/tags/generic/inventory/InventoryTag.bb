; jpackage tags.generic.inventory
; jclass InventoryTag extends StoreValidationTransformTag
; jfield InventoryTag logUtil
Global InventoryTag__sinit% = 0
Function InventoryTag__clinit%()
    If (InventoryTag__sinit <> 0) Then
        Return 0
    EndIf
    InventoryTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function InventoryTag__initFields%(this%)
    InventoryTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryTag__initFields(this)
    Return 0
    Return 0
End Function
Function InventoryTag__new_0%()
    Local this%
    InventoryTag__clinit()
    this = jnew(jcid_InventoryTag, jsize_InventoryTag)
    InventoryTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryTag__m_search_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Local jt_2%, l_e2%
    Repeat
        l_anyType = jm_getInstance_2__hUU(InventoryHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), InventoryTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_06a943c59f33a34b), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_print_1__hS(jm_getOut_0(InventoryTag__uget_pageContext(this)), l_result)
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
            l_error = jr_str(jls_7417dbe860bdcaa7)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(InventoryTag__uget_logUtil(this), jgetf_EXCEPTION(InventoryTag__uget_commonStrings(this)), this, jr_str(jls_b4fc4298cbcbd5f9), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Repeat
                jm_print_1__hS(jm_getOut_0(InventoryTag__uget_pageContext(this)), jr_concat(l_error, jr_str(jls_8b0f0ea73162b755)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_print_1__hS(jm_getOut_0(InventoryTag__uget_pageContext(this)), jr_concat(jr_concat(jr_str(jls_0351423b6e08d795), jr_strOf(l_e)), jr_str(jls_8b0f0ea73162b755)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            Forever
            jt_2 = (jexc <> 0)
            If jt_2 Then
                jt_2 = (jr_catch(jcid_Exception))
            EndIf
            If jt_2 Then
                l_e2 = jexc
                jexc = 0
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LICENSINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_put_4__hSOSU(InventoryTag__uget_logUtil(this), jr_str(jls_c39af1100d49b475), this, jr_str(jls_b4fc4298cbcbd5f9), l_e)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            EndIf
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
Function InventoryTag__m_viewSummary_0%(this%)
    Local l_anyType%, l_helperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%, jt_2%
    Local l_e2%
    Repeat
        l_anyType = jm_getInstance_2__hUU(InventoryHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), InventoryTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_helperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_b0c24c64cf259da0), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_print_1__hS(jm_getOut_0(InventoryTag__uget_pageContext(this)), l_result)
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
            l_error = jr_str(jls_e58d045df8684584)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(InventoryTag__uget_logUtil(this), jgetf_EXCEPTION(InventoryTag__uget_commonStrings(this)), this, jr_str(jls_4b3242688f9e024e), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Repeat
                jm_print_1__hS(jm_getOut_0(InventoryTag__uget_pageContext(this)), jr_concat(l_error, jr_str(jls_8b0f0ea73162b755)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_print_1__hS(jm_getOut_0(InventoryTag__uget_pageContext(this)), jr_concat(jr_concat(jr_str(jls_0351423b6e08d795), jr_strOf(l_e)), jr_str(jls_8b0f0ea73162b755)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            Forever
            jt_2 = (jexc <> 0)
            If jt_2 Then
                jt_2 = (jr_catch(jcid_Exception))
            EndIf
            If jt_2 Then
                l_e2 = jexc
                jexc = 0
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_LICENSINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_put_4__hSOSU(InventoryTag__uget_logUtil(this), jr_str(jls_c39af1100d49b475), this, jr_str(jls_2a60e4b07c7f9cf5), l_e)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            EndIf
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
Function InventoryTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_SEARCH()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_7e8373d0a9503afe))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_744f98aa484e32b2))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_search_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return InventoryTag__uget_EVAL_BODY_INCLUDE(this)
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEWSUMMARY()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_5a7af17546a7e4de))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_cf59962e95826370))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_viewSummary_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return InventoryTag__uget_EVAL_BODY_INCLUDE(this)
            ElseIf (jm_compareTo_1__hU(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_5a7af17546a7e4de))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_cf59962e95826370))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return StoreValidationTransformTag__m_doStartTag_0(this)
            Else
                jthrow(Exception__new_1(jr_concat(jr_str(jls_1249c38411b28ec9), jr_strOf(jm_getCommand_0(this)))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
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
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(InventoryTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return InventoryTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(InventoryTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return InventoryTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0351423b6e08d795 "Exception: "
; jstr jls_06a943c59f33a34b "search"
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_2a60e4b07c7f9cf5 "viewSummary())"
; jstr jls_4b3242688f9e024e "viewSummary()"
; jstr jls_5a7af17546a7e4de "Basic Inventory View"
; jstr jls_7417dbe860bdcaa7 "Failed to search Inventory by keyword"
; jstr jls_744f98aa484e32b2 "views.generic.inventory.AutoSearchValidationInventoryView"
; jstr jls_7e8373d0a9503afe "Basic Search Inventory View"
; jstr jls_8b0f0ea73162b755 "<br>"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_b0c24c64cf259da0 "viewSummary"
; jstr jls_b4fc4298cbcbd5f9 "search()"
; jstr jls_c39af1100d49b475 "Exception in Exception Handling"
; jstr jls_cf59962e95826370 "views.generic.inventory.AutoValidationInventoryView"
; jstr jls_e58d045df8684584 "Failed to View Summary"

