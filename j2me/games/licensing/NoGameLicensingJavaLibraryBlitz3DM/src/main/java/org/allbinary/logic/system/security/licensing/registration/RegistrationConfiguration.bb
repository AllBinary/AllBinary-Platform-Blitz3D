; jpackage org.allbinary.logic.system.security.licensing.registration
; jclass RegistrationConfiguration extends Object
; jfield RegistrationConfiguration registrationCode NAME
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
    RegistrationConfiguration__uset_registrationCode(this, jr_str(jls_7228ce4a04007fde))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RegistrationConfiguration__uset_NAME(this, jr_str(jls_230ea2fdb64e06d8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RegistrationConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RegistrationConfiguration__initFields(this)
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
    Return 0
    Return 0
End Function
Function RegistrationConfiguration__m_write_0%(this%)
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

