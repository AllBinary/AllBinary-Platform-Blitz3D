; jpackage org.allbinary.logic.system.security.licensing
; jclass AbeLicenseInterfaceFactory extends Object
; jfield AbeLicenseInterfaceFactory logUtil commonStrings time check checkPeriod abeLicenseInterface
Global AbeLicenseInterfaceFactory__sinit% = 0
Global AbeLicenseInterfaceFactory__sv_SINGLETON% = 0
Function AbeLicenseInterfaceFactory__sget_SINGLETON%()
    AbeLicenseInterfaceFactory__clinit()
    Return AbeLicenseInterfaceFactory__sv_SINGLETON
    Return 0
End Function
Function AbeLicenseInterfaceFactory__sset_SINGLETON%(v%)
    AbeLicenseInterfaceFactory__clinit()
    AbeLicenseInterfaceFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function AbeLicenseInterfaceFactory__clinit%()
    If (AbeLicenseInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    AbeLicenseInterfaceFactory__sinit = 1
    Object__clinit()
    AbeLicenseInterfaceFactory__sv_SINGLETON = AbeLicenseInterfaceFactory__new_0()
    Return 0
    Return 0
End Function
Function AbeLicenseInterfaceFactory__initFields%(this%)
    AbeLicenseInterfaceFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeLicenseInterfaceFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeLicenseInterfaceFactory__uset_time(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeLicenseInterfaceFactory__uset_check(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeLicenseInterfaceFactory__uset_checkPeriod(this, 36000000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeLicenseInterfaceFactory__uset_abeLicenseInterface(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeLicenseInterfaceFactory__s_getInstance_0%()
    AbeLicenseInterfaceFactory__clinit()
    Return AbeLicenseInterfaceFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function AbeLicenseInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeLicenseInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AbeLicenseInterfaceFactory__new_0%()
    Local this%
    AbeLicenseInterfaceFactory__clinit()
    this = jnew(jcid_AbeLicenseInterfaceFactory, jsize_AbeLicenseInterfaceFactory)
    AbeLicenseInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbeLicenseInterfaceFactory__m_getLicenseInstance_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    If (AbeLicenseInterfaceFactory__u_isTimeToGetKey_0(this) <> 0) Then
        Return jm_get_1__hO(this, l_abeClientInformation)
    Else
        Return AbeLicenseInterfaceFactory__uget_abeLicenseInterface(this)
    EndIf
    Return 0
    Return 0
End Function
Function AbeLicenseInterfaceFactory__m_get_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%, l_licenseClient%, jt_0%, l_e%, jt_1%
    l_abeClientInformation = p_abeClientInformation
    Repeat
        jm_putF_3__hSOS(AbeLicenseInterfaceFactory__uget_logUtil(this), jr_str(jls_b9e978f172e72677), this, jgetf_GET(AbeLicenseInterfaceFactory__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbeLicenseInterfaceFactory__uset_abeLicenseInterface(this, AbeNoLicense__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_licenseClient = AbeLicenseClient__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        AbeLicenseInterfaceFactory__uset_abeLicenseInterface(this, jm_get_1__hO(l_licenseClient, l_abeClientInformation))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (AbeLicenseInterfaceFactory__uget_abeLicenseInterface(this) <> 0) Then
            jm_putF_3__hSOS(AbeLicenseInterfaceFactory__uget_logUtil(this), jr_concat(jr_str(jls_34060997780069ae), jm_getKey_1__hS(AbeLicenseInterfaceFactory__uget_abeLicenseInterface(this), jgetf_KEY(AbeClientInformationData__s_getInstance_0()))), this, jgetf_GET(AbeLicenseInterfaceFactory__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return AbeLicenseInterfaceFactory__uget_abeLicenseInterface(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_IOException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(AbeLicenseInterfaceFactory__uget_logUtil(this), jr_str(jls_799cda7f09a6995f), this, jgetf_GET(AbeLicenseInterfaceFactory__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(LicensingException__new_1(jr_str(jls_335188fc7f150e25)))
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
            jm_put_4__hSOSU(AbeLicenseInterfaceFactory__uget_logUtil(this), jr_str(jls_ab7fa79c79d2d774), this, jgetf_GET(AbeLicenseInterfaceFactory__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jthrow(LicensingException__new_1(jr_concat(jr_str(jls_391af6927ed7bf39), jr_classNameOf(this))))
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
Function AbeLicenseInterfaceFactory__m_isTimeToGetKey_0%(this%)
    Local l_calendar%, l_currentTime%, jt_0%, jt_1%, jt_2%, jt_3%
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_currentTime = jm_getTimeInMillis_0(l_calendar)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (AbeLicenseInterfaceFactory__uget_abeLicenseInterface(this) = 0)
    If Not jt_0 Then
        jt_0 = (AbeLicenseInterfaceFactory__uget_abeLicenseInterface(this) = AbeNoLicense__s_getInstance_0())
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_hasKey_0(AbeLicenseInterfaceFactory__uget_abeLicenseInterface(this)) = 0)
    EndIf
    jt_2 = jt_1
    If Not jt_2 Then
        jt_2 = (AbeLicenseInterfaceFactory__u_isCheck_0(this) <> 0)
    EndIf
    jt_3 = jt_2
    If Not jt_3 Then
        jt_3 = ((l_currentTime - AbeLicenseInterfaceFactory__uget_checkPeriod(this)) > AbeLicenseInterfaceFactory__uget_time(this))
    EndIf
    If jt_3 Then
        AbeLicenseInterfaceFactory__uset_abeLicenseInterface(this, 0)
        AbeLicenseInterfaceFactory__uset_time(this, l_currentTime)
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeLicenseInterfaceFactory__m_setCheck_1__pZ%(this%, p_check%)
    Local l_check%
    l_check = p_check
    AbeLicenseInterfaceFactory__uset_check(this, l_check)
    Return 0
    Return 0
End Function
Function AbeLicenseInterfaceFactory__m_isCheck_0%(this%)
    Return AbeLicenseInterfaceFactory__uget_check(this)
    Return 0
    Return 0
End Function
; jstr jls_335188fc7f150e25 "License Server Connection Error"
; jstr jls_34060997780069ae "Default Key: "
; jstr jls_391af6927ed7bf39 "Unknown License Failure: "
; jstr jls_799cda7f09a6995f "Licensing IO Error"
; jstr jls_ab7fa79c79d2d774 "Licensing Failure"
; jstr jls_b9e978f172e72677 "Getting Keys"

