; jpackage org.allbinary.logic.system.security.licensing
; jclass LicenseTypeFactory extends Object
; jfield LicenseTypeFactory UNKNOWN DEMO NORMAL
Global LicenseTypeFactory__sinit% = 0
Global LicenseTypeFactory__sv_instance% = 0
Function LicenseTypeFactory__sget_instance%()
    LicenseTypeFactory__clinit()
    Return LicenseTypeFactory__sv_instance
    Return 0
End Function
Function LicenseTypeFactory__sset_instance%(v%)
    LicenseTypeFactory__clinit()
    LicenseTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LicenseTypeFactory__clinit%()
    If (LicenseTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    LicenseTypeFactory__sinit = 1
    Object__clinit()
    LicenseTypeFactory__sv_instance = LicenseTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function LicenseTypeFactory__initFields%(this%)
    LicenseTypeFactory__uset_UNKNOWN(this, LicenseType__new_1(jgetf_UNKNOWN(CommonStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseTypeFactory__uset_DEMO(this, LicenseType__new_1(jr_str(jls_f0258b6685684c11)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseTypeFactory__uset_NORMAL(this, LicenseType__new_1(jr_str(jls_960b44c579bc2f68)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicenseTypeFactory__initFields(this)
    Return 0
End Function
Function LicenseTypeFactory__new_0%()
    Local this%
    LicenseTypeFactory__clinit()
    this = jnew(jcid_LicenseTypeFactory, jsize_LicenseTypeFactory)
    LicenseTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseTypeFactory__s_getInstance_0%()
    LicenseTypeFactory__clinit()
    Return LicenseTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
Function LicenseTypeFactory__m_getInstance_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    If (jm_compareTo_1__hS(jm_getName_0(LicenseTypeFactory__uget_DEMO(this)), l_name) = 0) Then
        Return LicenseTypeFactory__uget_DEMO(this)
    ElseIf (jm_compareTo_1__hS(jm_getName_0(LicenseTypeFactory__uget_NORMAL(this)), l_name) = 0) Then
        Return LicenseTypeFactory__uget_NORMAL(this)
    EndIf
    Return LicenseTypeFactory__uget_UNKNOWN(this)
    Return 0
    Return 0
End Function
; jstr jls_960b44c579bc2f68 "Normal"
; jstr jls_f0258b6685684c11 "Demo"

