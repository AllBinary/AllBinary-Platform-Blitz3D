; jpackage org.allbinary.bundle.logic.system.loader
; jclass CryptService extends Object
; jfield CryptService logUtil commonStrings abCryptUtil
Global CryptService__sinit% = 0
Function CryptService__clinit%()
    If (CryptService__sinit <> 0) Then
        Return 0
    EndIf
    CryptService__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CryptService__initFields%(this%)
    CryptService__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CryptService__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CryptService__uset_abCryptUtil(this, AbCryptUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CryptService__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CryptService__initFields(this)
    jm_init_2__hUS(Globals__s_getInstance_0(), jm_getClassLoader_0(jr_classNameOf(this)), jr_str(jls_0374ec857381230f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(CryptService__uget_logUtil(this), jr_concat(jr_str(jls_761130a11ac3f437), URLGLOBALS__s_getWebappPath_0()), this, jgetf_CONSTRUCTOR(CryptService__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CryptService__new_0%()
    Local this%
    CryptService__clinit()
    this = jnew(jcid_CryptService, jsize_CryptService)
    CryptService__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CryptService__m_getDecryptedInputStream_3__pOSO%(this%, p_abeClientInformation%, p_name%, p_inputStream%)
    Local l_abeClientInformation%, l_name%, l_inputStream%, l_key%, l_decrypted%, jt_0%, l_e%
    Local jt_1%
    l_abeClientInformation = p_abeClientInformation
    l_name = p_name
    l_inputStream = p_inputStream
    Repeat
        l_key = jm_getKey_2__hOS(AbKeys__s_getInstance_0(), l_abeClientInformation, l_name)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_decrypted = jm_decrypt_2__hOS(CryptService__uget_abCryptUtil(this), l_inputStream, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return ByteArrayInputStream__new_1(l_decrypted)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_showLicenseDialog_2__hOU(this, l_abeClientInformation, l_e)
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
            jm_showLicenseDialog_2__hOU(this, l_abeClientInformation, l_e)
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
    Return 0
End Function
Function CryptService__m_showLicenseDialog_2__pOO%(this%, p_abeClientInformation%, p_e%)
    Local l_abeClientInformation%, l_e%, l_basicTextJDialog%, l_abeLicenseInterface%, jt_0%
    Local l_e2%, jt_1%, l_e3%
    l_abeClientInformation = p_abeClientInformation
    l_e = p_e
    Repeat
        jm_put_4__hSOSO(CryptService__uget_logUtil(this), jgetf_EXCEPTION(CryptService__uget_commonStrings(this)), this, jgetf_INIT(CryptService__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicTextJDialog = BasicTextJDialog__new_1(jm_getMessage_0(l_e))
        If (jexc <> 0) Then
            Exit
        EndIf
        Repeat
            l_abeLicenseInterface = jm_getLicenseInstance_1__hO(AbeLicenseInterfaceFactory__s_getInstance_0(), l_abeClientInformation)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_abeLicenseInterface <> AbeNoLicense__s_getInstance_0()) Then
                If (jm_isValid_0(l_abeLicenseInterface) <> 0) Then
                    jm_setText_1__hS(l_basicTextJDialog, jr_str(jls_1c908e69ec08ded7))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
            Exit
        Forever
        jt_0 = (jexc <> 0)
        If jt_0 Then
            jt_0 = (jr_catch(jcid_LicensingException))
        EndIf
        If jt_0 Then
            l_e2 = jexc
            jexc = 0
            jm_put_4__hSOSU(CryptService__uget_logUtil(this), jgetf_EXCEPTION(CryptService__uget_commonStrings(this)), this, jgetf_INIT(CryptService__uget_commonStrings(this)), l_e2)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addCloseListener_1__hO(l_basicTextJDialog, ExitCloseListener__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(l_basicTextJDialog, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e3 = jexc
        jexc = 0
        jm_put_4__hSOSU(CryptService__uget_logUtil(this), jgetf_EXCEPTION(CryptService__uget_commonStrings(this)), this, jgetf_INIT(CryptService__uget_commonStrings(this)), l_e3)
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
; jstr jls_0374ec857381230f "./"
; jstr jls_1c908e69ec08ded7 "Subscription Invalid"
; jstr jls_761130a11ac3f437 "Set Globals: "

