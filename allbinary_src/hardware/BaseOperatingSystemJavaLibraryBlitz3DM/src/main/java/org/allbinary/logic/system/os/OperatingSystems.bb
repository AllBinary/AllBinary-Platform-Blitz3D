; jpackage org.allbinary.logic.system.os
; jclass OperatingSystems extends Object
; jfield OperatingSystems LINUX WINDOWS SOLARIS WINDOWS2000 WINDOWS_NT WINDOWS_10 WINDOWS_11 WINDOWS_VISTA WINDOWS_XP ANDROID HARMONY unknownSpecificOSAllowed
Global OperatingSystems__sinit% = 0
Global OperatingSystems__sv_instance% = 0
Function OperatingSystems__sget_instance%()
    OperatingSystems__clinit()
    Return OperatingSystems__sv_instance
    Return 0
End Function
Function OperatingSystems__sset_instance%(v%)
    OperatingSystems__clinit()
    OperatingSystems__sv_instance = v
    Return v
    Return 0
End Function
Function OperatingSystems__clinit%()
    If (OperatingSystems__sinit <> 0) Then
        Return 0
    EndIf
    OperatingSystems__sinit = 1
    Object__clinit()
    OperatingSystems__sv_instance = OperatingSystems__new_0()
    Return 0
    Return 0
End Function
Function OperatingSystems__initFields%(this%)
    OperatingSystems__uset_LINUX(this, jr_str(jls_edc9f0a5a5d57797))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__uset_WINDOWS(this, jr_str(jls_aea23489ce3aa9b6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__uset_SOLARIS(this, jr_str(jls_eaf36c98b91893b7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__uset_WINDOWS2000(this, jr_str(jls_f108568e7df69daf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__uset_WINDOWS_NT(this, jr_str(jls_634046ec7c9eb783))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__uset_WINDOWS_10(this, jr_str(jls_2d457b859f61df5c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__uset_WINDOWS_11(this, jr_str(jls_8c4731f1a5288444))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__uset_WINDOWS_VISTA(this, jr_str(jls_a5d26c82ab61eba4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__uset_WINDOWS_XP(this, jr_str(jls_19c05cd224544f52))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__uset_ANDROID(this, OperatingSystems__uget_LINUX(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__uset_HARMONY(this, jr_str(jls_65f507a12236055c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__uset_unknownSpecificOSAllowed(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OperatingSystems__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OperatingSystems__initFields(this)
    Return 0
    Return 0
End Function
Function OperatingSystems__new_0%()
    Local this%
    OperatingSystems__clinit()
    this = jnew(jcid_OperatingSystems, jsize_OperatingSystems)
    OperatingSystems__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OperatingSystems__m_isUnknownSpecificOSAllowed_0%(this%)
    Return OperatingSystems__uget_unknownSpecificOSAllowed(this)
    Return 0
    Return 0
End Function
Function OperatingSystems__m_setUnknownSpecificOSAllowed_1__pZ%(this%, p_aUnknownSpecificOSAllowed%)
    Local l_aUnknownSpecificOSAllowed%
    l_aUnknownSpecificOSAllowed = p_aUnknownSpecificOSAllowed
    OperatingSystems__uset_unknownSpecificOSAllowed(this, l_aUnknownSpecificOSAllowed)
    Return 0
    Return 0
End Function
Function OperatingSystems__s_getInstance_0%()
    OperatingSystems__clinit()
    Return OperatingSystems__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_19c05cd224544f52 "Windows XP"
; jstr jls_2d457b859f61df5c "Windows 10"
; jstr jls_634046ec7c9eb783 "Windows NT"
; jstr jls_65f507a12236055c "HarmonyOS"
; jstr jls_8c4731f1a5288444 "Windows 11"
; jstr jls_a5d26c82ab61eba4 "Windows Vista"
; jstr jls_aea23489ce3aa9b6 "Windows"
; jstr jls_eaf36c98b91893b7 "Solaris"
; jstr jls_edc9f0a5a5d57797 "Linux"
; jstr jls_f108568e7df69daf "Windows 2000"

