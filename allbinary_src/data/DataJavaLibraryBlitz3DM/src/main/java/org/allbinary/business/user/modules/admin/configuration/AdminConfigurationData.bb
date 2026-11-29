; jpackage org.allbinary.business.user.modules.admin.configuration
; jclass AdminConfigurationData extends Object
Global AdminConfigurationData__sinit% = 0
Global AdminConfigurationData__sv_CONTEXTNAME% = 0
Function AdminConfigurationData__sget_CONTEXTNAME%()
    AdminConfigurationData__clinit()
    Return AdminConfigurationData__sv_CONTEXTNAME
    Return 0
End Function
Function AdminConfigurationData__sset_CONTEXTNAME%(v%)
    AdminConfigurationData__clinit()
    AdminConfigurationData__sv_CONTEXTNAME = v
    Return v
    Return 0
End Function
Function AdminConfigurationData__clinit%()
    If (AdminConfigurationData__sinit <> 0) Then
        Return 0
    EndIf
    AdminConfigurationData__sinit = 1
    Object__clinit()
    AdminConfigurationData__sv_CONTEXTNAME = jr_str(jls_e3afed0047b08059)
    Return 0
    Return 0
End Function
Function AdminConfigurationData__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdminConfigurationData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AdminConfigurationData__initFields(this)
    Return 0
End Function
Function AdminConfigurationData__new_0%()
    Local this%
    AdminConfigurationData__clinit()
    this = jnew(jcid_AdminConfigurationData, jsize_AdminConfigurationData)
    AdminConfigurationData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_e3afed0047b08059 "Admin"

