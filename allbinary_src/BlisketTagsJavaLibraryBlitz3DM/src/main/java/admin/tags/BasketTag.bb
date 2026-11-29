; jpackage admin.tags
; jclass BasketTag extends CustomTagSupport
; jfield BasketTag logUtil command storeName propertiesHashMap
Global BasketTag__sinit% = 0
Function BasketTag__clinit%()
    If (BasketTag__sinit <> 0) Then
        Return 0
    EndIf
    BasketTag__sinit = 1
    CustomTagSupport__clinit()
    Return 0
    Return 0
End Function
Function BasketTag__initFields%(this%)
    BasketTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketTag__init_0%(this%)
    CustomTagSupport__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasketTag__initFields(this)
    Return 0
    Return 0
End Function
Function BasketTag__new_0%()
    Local this%
    BasketTag__clinit()
    this = jnew(jcid_BasketTag, jsize_BasketTag)
    BasketTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasketTag__m_setCommand_1__pS%(this%, p_command%)
    Local l_command%
    l_command = p_command
    BasketTag__uset_command(this, l_command)
    Return 0
    Return 0
End Function
Function BasketTag__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BasketTag__uset_storeName(this, l_value)
    Return 0
    Return 0
End Function
Function BasketTag__m_isBasketEmpty_0%(this%)
    Local l_anyType%, l_method%, l_emptyBoolean%, jt_0%, l_e%, jt_1%
    Repeat
        l_anyType = jm_getInstance_2__hOU(BasketHelperFactory__new_0(), BasketTag__uget_propertiesHashMap(this), BasketTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(jr_classNameOf(l_anyType), jr_str(jls_7994ed4ed6cf0887), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_emptyBoolean = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_emptyBoolean)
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
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(BasketTag__uget_logUtil(this), jgetf_EXCEPTION(BasketTag__uget_commonStrings(this)), this, jr_str(jls_de6c3311f21a8954), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 1
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketTag__m_addItemToBasket_0%(this%)
    Local l_anyType%, l_method%, l_emptyBoolean%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hOU(BasketRequestHelperFactory__new_0(), BasketTag__uget_propertiesHashMap(this), BasketTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(jr_classNameOf(l_anyType), jr_str(jls_d40cfdf25aa4ab89), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_emptyBoolean = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_emptyBoolean)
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
            l_error = jr_str(jls_a016eb1e533b70e9)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(BasketTag__uget_logUtil(this), jgetf_EXCEPTION(BasketTag__uget_commonStrings(this)), this, jr_str(jls_1bc58f2c0697f494), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketTag__m_removeItemFromBasket_0%(this%)
    Local l_anyType%, l_method%, l_emptyBoolean%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hOU(BasketRequestHelperFactory__new_0(), BasketTag__uget_propertiesHashMap(this), BasketTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(jr_classNameOf(l_anyType), jr_str(jls_aecccb885e4e7bfe), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_emptyBoolean = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_emptyBoolean)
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
            l_error = jr_str(jls_256f1978e8d9bb0d)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(BasketTag__uget_logUtil(this), jgetf_EXCEPTION(BasketTag__uget_commonStrings(this)), this, jr_str(jls_8ac16ab998eec364), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketTag__m_adjustBasket_0%(this%)
    Local l_anyType%, l_method%, l_emptyBoolean%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hOU(BasketRequestHelperFactory__new_0(), BasketTag__uget_propertiesHashMap(this), BasketTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(jr_classNameOf(l_anyType), jr_str(jls_a587b6aedd8e53f3), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_emptyBoolean = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_emptyBoolean)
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
            l_error = jr_str(jls_1c899a79b6d82aa6)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(BasketTag__uget_logUtil(this), jgetf_EXCEPTION(BasketTag__uget_commonStrings(this)), this, jr_str(jls_91da0f80df0f6dc6), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (BasketTag__uget_command(this) <> 0) Then
            BasketTag__uset_propertiesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSS(BasketTag__uget_propertiesHashMap(this), jgetf_NAME(StoreFrontData__s_getInstance_0()), BasketTag__uget_storeName(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(BasketTag__uget_command(this), BasketData__sget_INSERT()) = 0) Then
                If (jm_addItemToBasket_0(this) = 0) Then
                    jm_println_1__hS(jm_getOut_0(BasketTag__uget_pageContext(this)), jr_str(jls_55caa4d9a6df1ead))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            ElseIf (jm_compareTo_1__hS(BasketTag__uget_command(this), BasketData__sget_DELETE()) = 0) Then
                jm_removeItemFromBasket_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(BasketTag__uget_command(this), BasketData__sget_ADJUST()) = 0) Then
                jm_adjustBasket_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(BasketTag__uget_command(this), BasketData__sget_ISEMPTY()) = 0) Then
                If (jm_isBasketEmpty_0(this) <> 0) Then
                    Return BasketTag__uget_EVAL_BODY_INCLUDE(this)
                Else
                    Return BasketTag__uget_SKIP_BODY(this)
                EndIf
            EndIf
        EndIf
        Return BasketTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(BasketTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return BasketTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(BasketTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return BasketTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1bc58f2c0697f494 "addItemToBasket()"
; jstr jls_1c899a79b6d82aa6 "Failed to Adjust Basket"
; jstr jls_256f1978e8d9bb0d "Failed to remove item from Basket"
; jstr jls_55caa4d9a6df1ead "Item is not currently being sold.<p/>"
; jstr jls_7994ed4ed6cf0887 "isBasketEmpty"
; jstr jls_8ac16ab998eec364 "removeItemFromBasket()"
; jstr jls_91da0f80df0f6dc6 "adjustBasket()"
; jstr jls_a016eb1e533b70e9 "Failed to add item from Basket"
; jstr jls_a587b6aedd8e53f3 "adjustBasket"
; jstr jls_aecccb885e4e7bfe "removeItemFromBasket"
; jstr jls_d40cfdf25aa4ab89 "addItemToBasket"
; jstr jls_de6c3311f21a8954 "isBasketEmpty()"

