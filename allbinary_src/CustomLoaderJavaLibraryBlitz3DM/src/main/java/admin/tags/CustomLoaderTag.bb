; jpackage admin.tags
; jclass CustomLoaderTag extends CustomTagSupport
; jfield CustomLoaderTag logUtil command webappPath propertiesHashMap
Global CustomLoaderTag__sinit% = 0
Function CustomLoaderTag__clinit%()
    If (CustomLoaderTag__sinit <> 0) Then
        Return 0
    EndIf
    CustomLoaderTag__sinit = 1
    CustomTagSupport__clinit()
    Return 0
    Return 0
End Function
Function CustomLoaderTag__initFields%(this%)
    CustomLoaderTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomLoaderTag__init_0%(this%)
    CustomTagSupport__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomLoaderTag__initFields(this)
    Return 0
    Return 0
End Function
Function CustomLoaderTag__new_0%()
    Local this%
    CustomLoaderTag__clinit()
    this = jnew(jcid_CustomLoaderTag, jsize_CustomLoaderTag)
    CustomLoaderTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomLoaderTag__m_setCommand_1__pS%(this%, p_command%)
    Local l_command%
    l_command = p_command
    CustomLoaderTag__uset_command(this, l_command)
    Return 0
    Return 0
End Function
Function CustomLoaderTag__m_setWebappPath_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    CustomLoaderTag__uset_webappPath(this, l_value)
    Return 0
    Return 0
End Function
Function CustomLoaderTag__m_setCustomLoaderWebappPath_0%(this%)
    Local l_anyType%, l_helperClass%, jt_0%, l_methodParams%, jt_1%, l_methodArgs%, l_setMethod%
    Local jt_2%, l_e%, jt_3%
    Repeat
        l_anyType = jm_getInstance_2__hOU(CustomLoaderHelperFactory__new_0(), CustomLoaderTag__uget_propertiesHashMap(this), CustomLoaderTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_helperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = jr_newArray(1)
        jr_aput(jt_0, 0, jr_classNameOf(CustomLoaderTag__uget_webappPath(this)))
        l_methodParams = jt_0
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = jr_newArray(1)
        jr_aput(jt_1, 0, CustomLoaderTag__uget_webappPath(this))
        l_methodArgs = jt_1
        l_setMethod = jm_getMethod_2__hSA(l_helperClass, jr_str(jls_da04d1ca5adc1798), l_methodParams)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_invoke_2__hOA(l_setMethod, l_anyType, l_methodArgs)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_3 = (jexc <> 0)
        If jt_3 Then
            jt_3 = (jr_catch(jcid_Exception))
        EndIf
        If jt_3 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(CustomLoaderTag__uget_logUtil(this), jgetf_EXCEPTION(CustomLoaderTag__uget_commonStrings(this)), this, jr_str(jls_be2b31c5674a51d2), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomLoaderTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CustomLoaderTag__uget_logUtil(this), jgetf_START(CustomLoaderTag__uget_commonStrings(this)), this, jgetf_DO_START_TAG(CustomLoaderTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (CustomLoaderTag__uget_command(this) <> 0) Then
            CustomLoaderTag__uset_propertiesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(CustomLoaderTag__uget_command(this), GLOBALS2__sget_SET()) = 0) Then
                jm_setCustomLoaderWebappPath_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Return CustomLoaderTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(CustomLoaderTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return CustomLoaderTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(CustomLoaderTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return CustomLoaderTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_be2b31c5674a51d2 "setCustomLoaderWebappPath()"
; jstr jls_da04d1ca5adc1798 "setWebappPath"

