; jpackage org.allbinary.logic.system.security.licensing.registration
; jclass LicenseRegistrationUtil extends Object
Global LicenseRegistrationUtil__sinit% = 0
Function LicenseRegistrationUtil__clinit%()
    If (LicenseRegistrationUtil__sinit <> 0) Then
        Return 0
    EndIf
    LicenseRegistrationUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LicenseRegistrationUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function LicenseRegistrationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseRegistrationUtil__initFields(this)
    Return 0
    Return 0
End Function
Function LicenseRegistrationUtil__new_0%()
    Local this%
    LicenseRegistrationUtil__clinit()
    this = jnew(jcid_LicenseRegistrationUtil, jsize_LicenseRegistrationUtil)
    LicenseRegistrationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseRegistrationUtil__s_process_2__pOS%(p_abeClientInformation%, p_registrationId%)
    Local l_abeClientInformation%, l_registrationId%, l_commonStrings%, l_registrationConfiguration%
    Local l_hashtable%, jt_0%, l_e%
    LicenseRegistrationUtil__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_registrationId = p_registrationId
    Repeat
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSSS(jr_concat(jgetf_START_LABEL(CommonLabels__s_getInstance_0()), jr_str(jls_ddb4eda867baa909)), jr_str(jls_34c96880b31eb8f0), jgetf_PROCESS(l_commonStrings))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_registrationConfiguration = RegistrationConfiguration__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRegistrationCode_1__hS(l_registrationConfiguration, l_registrationId)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_write_0(l_registrationConfiguration)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_hashtable = jm_toHashtable_0(l_abeClientInformation)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashtable, jgetf_NAME(RegistrationConfiguration__s_getInstance_0()), l_registrationId)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashtable, jr_str(jls_78e731027d8fd50e), jm_get_0(SpecialMessageUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_get_1__hO(XmlRpcRemoteLicenseRegistrationClient__new_1(l_abeClientInformation), l_hashtable)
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
        PreLogUtil__s_putOE_4__hSSSU(jr_str(jls_85d3d4513543190f), jr_str(jls_34c96880b31eb8f0), jr_str(jls_ddb4eda867baa909), l_e)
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
; jstr jls_34c96880b31eb8f0 "LicenseRegistrationUtil"
; jstr jls_78e731027d8fd50e "message"
; jstr jls_85d3d4513543190f "License Registration Exception"
; jstr jls_ddb4eda867baa909 "License Registration"

