; jpackage org.allbinary.logic.system.security.licensing.registration
; jclass RegistrationConfiguration extends Object
; jfield RegistrationConfiguration logUtil registrationCode NAME FILE
Global RegistrationConfiguration__sinit% = 0
Global RegistrationConfiguration__sv_SINGLETON% = 0
Function RegistrationConfiguration__sget_SINGLETON%()
    RegistrationConfiguration__clinit()
    Return RegistrationConfiguration__sv_SINGLETON
    Return 0
End Function
Function RegistrationConfiguration__sset_SINGLETON%(v%)
    RegistrationConfiguration__clinit()
    RegistrationConfiguration__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function RegistrationConfiguration__clinit%()
    If (RegistrationConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    RegistrationConfiguration__sinit = 1
    Object__clinit()
    RegistrationConfiguration__sv_SINGLETON = RegistrationConfiguration__new_0()
    Return 0
    Return 0
End Function
Function RegistrationConfiguration__initFields%(this%)
    RegistrationConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RegistrationConfiguration__uset_registrationCode(this, jr_str(jls_7228ce4a04007fde))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RegistrationConfiguration__uset_NAME(this, jr_str(jls_230ea2fdb64e06d8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RegistrationConfiguration__uset_FILE(this, jr_str(jls_b17628546ba1b51f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RegistrationConfiguration__init_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RegistrationConfiguration__initFields(this)
    Repeat
        If (jm_isFile_1__hS(FileFactory__s_getInstance_0(), RegistrationConfiguration__uget_FILE(this)) <> 0) Then
            jm_read_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_write_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(RegistrationConfiguration__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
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
Function RegistrationConfiguration__new_0%()
    Local this%
    RegistrationConfiguration__clinit()
    this = jnew(jcid_RegistrationConfiguration, jsize_RegistrationConfiguration)
    RegistrationConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RegistrationConfiguration__s_getInstance_0%()
    RegistrationConfiguration__clinit()
    Return RegistrationConfiguration__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function RegistrationConfiguration__m_read_0%(this%)
    Local l_fileInputStreamFactory%, l_fileInputStream%, l_dataInputStream%
    l_fileInputStreamFactory = FileStreamFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileInputStream = jm_getFileInputStreamInstance_2__hSS(l_fileInputStreamFactory, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), RegistrationConfiguration__uget_FILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dataInputStream = DataInputStream__new_1(l_fileInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRegistrationCode_1__hS(this, jm_readUTF_0(l_dataInputStream))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_85611aa86b725401)), jm_toString_0(this))), this, jr_str(jls_ecae13117d6f0584))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RegistrationConfiguration__m_write_0%(this%)
    Local l_dataOutputStream%, l_fileInputStreamFactory%, l_fileOutputStream%, jsave_N71475%
    l_dataOutputStream = 0
    Repeat
        jm_putF_3__hSOS(RegistrationConfiguration__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_eb34348b7bac344a)), jm_toString_0(this))), this, jr_str(jls_efb2a684e4afb7d5))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileInputStreamFactory = FileStreamFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileOutputStream = jm_getFileOutputStreamInstance_2__hSS(l_fileInputStreamFactory, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), RegistrationConfiguration__uget_FILE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_dataOutputStream = AbDataOutputStream__new_1(l_fileOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeUTF_1__hO(l_dataOutputStream, jm_getRegistrationCode_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_flush_0(l_dataOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jsave_N71475 = jexc
    jexc = 0
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_dataOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N71475
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RegistrationConfiguration__m_toString_0%(this%)
    Return jm_toString_0(jm_append_1(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_5dcec1eb46ab1f2e)), jr_strOf(jm_getRegistrationCode_0(this))))
    Return 0
    Return 0
End Function
Function RegistrationConfiguration__m_setRegistrationCode_1__pS%(this%, p_registrationCode%)
    Local l_registrationCode%
    l_registrationCode = p_registrationCode
    RegistrationConfiguration__uset_registrationCode(this, l_registrationCode)
    Return 0
    Return 0
End Function
Function RegistrationConfiguration__m_getRegistrationCode_0%(this%)
    Return RegistrationConfiguration__uget_registrationCode(this)
    Return 0
    Return 0
End Function
; jstr jls_230ea2fdb64e06d8 "registrationid"
; jstr jls_5dcec1eb46ab1f2e "Registration Code: "
; jstr jls_7228ce4a04007fde "No Registration Code"
; jstr jls_85611aa86b725401 "Read Configuration: "
; jstr jls_b17628546ba1b51f "Registration.dat"
; jstr jls_eb34348b7bac344a "Write Configuration: "
; jstr jls_ecae13117d6f0584 "read"
; jstr jls_efb2a684e4afb7d5 "write"

