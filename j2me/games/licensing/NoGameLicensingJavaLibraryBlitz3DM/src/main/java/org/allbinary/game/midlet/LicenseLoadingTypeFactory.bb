; jpackage org.allbinary.game.midlet
; jclass LicenseLoadingTypeFactory extends Object
; jfield LicenseLoadingTypeFactory INITIAL_LOADING GAME_START LOGIN OTHER
Global LicenseLoadingTypeFactory__sinit% = 0
Global LicenseLoadingTypeFactory__sv_instance% = 0
Function LicenseLoadingTypeFactory__sget_instance%()
    LicenseLoadingTypeFactory__clinit()
    Return LicenseLoadingTypeFactory__sv_instance
    Return 0
End Function
Function LicenseLoadingTypeFactory__sset_instance%(v%)
    LicenseLoadingTypeFactory__clinit()
    LicenseLoadingTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LicenseLoadingTypeFactory__clinit%()
    If (LicenseLoadingTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    LicenseLoadingTypeFactory__sinit = 1
    Object__clinit()
    LicenseLoadingTypeFactory__sv_instance = LicenseLoadingTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function LicenseLoadingTypeFactory__initFields%(this%)
    LicenseLoadingTypeFactory__uset_INITIAL_LOADING(this, LicenseLoadingType__new_1(jr_str(jls_54dd3eba756ed06d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseLoadingTypeFactory__uset_GAME_START(this, LicenseLoadingType__new_1(jr_str(jls_35df3b7ab0da09f8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseLoadingTypeFactory__uset_LOGIN(this, LicenseLoadingType__new_1(jr_str(jls_99dea78007133396)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseLoadingTypeFactory__uset_OTHER(this, LicenseLoadingType__new_1(jr_str(jls_7532784a81df022f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseLoadingTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicenseLoadingTypeFactory__initFields(this)
    Return 0
End Function
Function LicenseLoadingTypeFactory__new_0%()
    Local this%
    LicenseLoadingTypeFactory__clinit()
    this = jnew(jcid_LicenseLoadingTypeFactory, jsize_LicenseLoadingTypeFactory)
    LicenseLoadingTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseLoadingTypeFactory__s_getIntance_0%()
    LicenseLoadingTypeFactory__clinit()
    Return LicenseLoadingTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_35df3b7ab0da09f8 "Game Start"
; jstr jls_54dd3eba756ed06d "Initial Loading"
; jstr jls_7532784a81df022f "Other/Usually The First Non Demo Level"
; jstr jls_99dea78007133396 "Login"

