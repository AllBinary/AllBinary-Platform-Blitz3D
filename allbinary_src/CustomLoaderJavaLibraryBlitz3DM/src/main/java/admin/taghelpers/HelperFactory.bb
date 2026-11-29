; jpackage admin.taghelpers
; jclass HelperFactory extends Object
; jfield HelperFactory logUtil
Global HelperFactory__sinit% = 0
Function HelperFactory__clinit%()
    If (HelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    HelperFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HelperFactory__initFields%(this%)
    HelperFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function HelperFactory__new_0%()
    Local this%
    HelperFactory__clinit()
    this = jnew(jcid_HelperFactory, jsize_HelperFactory)
    HelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HelperFactory__s_getInstance_5__pOSSOO%(p_abeClientInformation%, p_factoryName%, p_className%, p_hashMap%, p_httpServletRequest%)
    Local l_abeClientInformation%, l_factoryName%, l_className%, l_hashMap%, l_httpServletRequest%
    Local l_logUtil%, l_params%, l_classes%, l_abeFactory%, l_anyType%, jt_0%, l_e%, l_error%
    Local jt_1%
    HelperFactory__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_factoryName = p_factoryName
    l_className = p_className
    l_hashMap = p_hashMap
    l_httpServletRequest = p_httpServletRequest
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_params = jr_newArray(2)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_classes = jr_newArray(2)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_abeFactory = AbeFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 0, jr_classNameOf(l_hashMap))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 1, jm_getClass_2__hOS(l_abeFactory, l_abeClientInformation, jr_str(jls_27f057dc05893489)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_params, 0, l_hashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_params, 1, l_httpServletRequest)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_anyType = jm_getInstance_4__hOSAA(l_abeFactory, l_abeClientInformation, l_className, l_classes, l_params)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_anyType
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_concat(jr_concat(jr_concat(jr_str(jls_7e97e4e1d93619a6), jm_toString_0(l_hashMap)), jr_str(jls_ea93dc2f442bfe2a)), jr_strOf(l_httpServletRequest))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSU(l_logUtil, l_error, jr_concat(l_factoryName, jr_str(jls_b3ddf872b8e0f7ac)), jr_str(jls_cebdc894c84561fc), l_e)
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
            l_error = jr_str(jls_bdaf64b9db6b508a)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSSSU(l_logUtil, l_error, jr_concat(l_factoryName, jr_str(jls_b3ddf872b8e0f7ac)), jr_str(jls_cebdc894c84561fc), l_e)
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
Function HelperFactory__s_getInstance_5__pOSSOO%(p_abeClientInformation%, p_factoryName%, p_className%, p_hashMap%, p_pageContext%)
    Local l_abeClientInformation%, l_factoryName%, l_className%, l_hashMap%, l_pageContext%
    Local l_logUtil%, l_params%, l_classes%, l_abeFactory%, l_anyType%, jt_0%, l_e%, l_error%
    Local jt_1%, l_commonStrings%
    HelperFactory__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_factoryName = p_factoryName
    l_className = p_className
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_params = jr_newArray(2)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_classes = jr_newArray(2)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_abeFactory = AbeFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 0, jr_classNameOf(l_hashMap))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 1, jm_getClass_2__hOS(l_abeFactory, l_abeClientInformation, jr_str(jls_cb86803df62d7033)))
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
        l_anyType = jm_getInstance_4__hOSAA(l_abeFactory, l_abeClientInformation, l_className, l_classes, l_params)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_anyType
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
            l_error = jr_concat(jr_concat(jr_concat(jr_str(jls_7e97e4e1d93619a6), jm_toString_0(l_hashMap)), jr_str(jls_440b548fff95212c)), jr_strOf(l_pageContext))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSSSU(l_logUtil, l_error, jr_concat(l_factoryName, jr_str(jls_b3ddf872b8e0f7ac)), jr_str(jls_cebdc894c84561fc), l_e)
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
                jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_concat(l_factoryName, jr_str(jls_b3ddf872b8e0f7ac)), jr_str(jls_cebdc894c84561fc), l_e)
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
Function HelperFactory__s_getInstance_6__pOSSOOO%(p_abeClientInformation%, p_factoryName%, p_className%, p_hashMap%, p_specialhashMap%, p_pageContext%)
    Local l_abeClientInformation%, l_factoryName%, l_className%, l_hashMap%, l_specialhashMap%
    Local l_pageContext%, l_logUtil%, l_params%, l_classes%, l_abeFactory%, l_anyType%, jt_0%
    Local l_e%, l_error%, jt_1%, l_commonStrings%
    HelperFactory__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_factoryName = p_factoryName
    l_className = p_className
    l_hashMap = p_hashMap
    l_specialhashMap = p_specialhashMap
    l_pageContext = p_pageContext
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_params = jr_newArray(3)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_classes = jr_newArray(3)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_abeFactory = AbeFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 0, jr_classNameOf(l_hashMap))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 1, jr_classNameOf(l_specialhashMap))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 2, jm_getClass_2__hOS(l_abeFactory, l_abeClientInformation, jr_str(jls_cb86803df62d7033)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_params, 0, l_hashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_params, 1, l_specialhashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_params, 2, l_pageContext)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_anyType = jm_getInstance_4__hOSAA(l_abeFactory, l_abeClientInformation, l_className, l_classes, l_params)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_anyType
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
            l_error = jr_concat(jr_concat(jr_concat(jr_str(jls_7e97e4e1d93619a6), jm_toString_0(l_hashMap)), jr_str(jls_440b548fff95212c)), jr_strOf(l_pageContext))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSSSU(l_logUtil, l_error, jr_concat(l_factoryName, jr_str(jls_b3ddf872b8e0f7ac)), jr_str(jls_cebdc894c84561fc), l_e)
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
                jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_concat(l_factoryName, jr_str(jls_b3ddf872b8e0f7ac)), jr_str(jls_cebdc894c84561fc), l_e)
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
Function HelperFactory__s_getInstance_3__pOSS%(p_abeClientInformation%, p_factoryName%, p_className%)
    Local l_abeClientInformation%, l_factoryName%, l_className%, l_logUtil%, l_anyType%, jt_0%
    Local l_e%, l_commonStrings%, jt_1%
    HelperFactory__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_factoryName = p_factoryName
    l_className = p_className
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_anyType = jm_getInstance_2__hOS(AbeFactory__s_getInstance_0(), l_abeClientInformation, l_className)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_anyType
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
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_concat(l_factoryName, jr_str(jls_b3ddf872b8e0f7ac)), jr_str(jls_cebdc894c84561fc), l_e)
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
                jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_concat(l_factoryName, jr_str(jls_b3ddf872b8e0f7ac)), jr_str(jls_cebdc894c84561fc), l_e)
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
; jstr jls_27f057dc05893489 "javax.servlet.http.HttpServletRequest"
; jstr jls_440b548fff95212c " PageContext="
; jstr jls_7e97e4e1d93619a6 "Failed To Get Instance Args: HashMap="
; jstr jls_b3ddf872b8e0f7ac "->HelperFactory"
; jstr jls_bdaf64b9db6b508a "Failed To Get Instance"
; jstr jls_cb86803df62d7033 "javax.servlet.jsp.PageContext"
; jstr jls_cebdc894c84561fc "getInstance(String, String, HashMap, PageContext)"
; jstr jls_ea93dc2f442bfe2a " HttpServletRequest="

