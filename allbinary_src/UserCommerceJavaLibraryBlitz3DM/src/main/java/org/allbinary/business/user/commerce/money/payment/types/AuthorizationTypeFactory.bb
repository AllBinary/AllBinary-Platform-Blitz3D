; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass AuthorizationTypeFactory extends Object
; jfield AuthorizationTypeFactory NONE VOICE RETINAL IMAGE DNA PRINT CHIP
Global AuthorizationTypeFactory__sinit% = 0
Global AuthorizationTypeFactory__sv_instance% = 0
Function AuthorizationTypeFactory__sget_instance%()
    AuthorizationTypeFactory__clinit()
    Return AuthorizationTypeFactory__sv_instance
    Return 0
End Function
Function AuthorizationTypeFactory__sset_instance%(v%)
    AuthorizationTypeFactory__clinit()
    AuthorizationTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AuthorizationTypeFactory__clinit%()
    If (AuthorizationTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    AuthorizationTypeFactory__sinit = 1
    Object__clinit()
    AuthorizationTypeFactory__sv_instance = AuthorizationTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function AuthorizationTypeFactory__initFields%(this%)
    AuthorizationTypeFactory__uset_NONE(this, AuthorizationType__new_1(jr_str(jls_6adf97f83acf6453)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthorizationTypeFactory__uset_VOICE(this, AuthorizationType__new_1(jr_str(jls_d7a3fdf1351b7224)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthorizationTypeFactory__uset_RETINAL(this, AuthorizationType__new_1(jr_str(jls_a1e5ca8c930bdb03)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthorizationTypeFactory__uset_IMAGE(this, AuthorizationType__new_1(jr_str(jls_be53a0541a6d36f6)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthorizationTypeFactory__uset_DNA(this, AuthorizationType__new_1(jr_str(jls_396c983d4290901e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthorizationTypeFactory__uset_PRINT(this, AuthorizationType__new_1(jr_str(jls_13dba24862cf9128)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthorizationTypeFactory__uset_CHIP(this, AuthorizationType__new_1(jr_str(jls_e61e34b450f37e26)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthorizationTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AuthorizationTypeFactory__initFields(this)
    Return 0
End Function
Function AuthorizationTypeFactory__new_0%()
    Local this%
    AuthorizationTypeFactory__clinit()
    this = jnew(jcid_AuthorizationTypeFactory, jsize_AuthorizationTypeFactory)
    AuthorizationTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AuthorizationTypeFactory__s_getInstance_0%()
    AuthorizationTypeFactory__clinit()
    Return AuthorizationTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_13dba24862cf9128 "Print"
; jstr jls_396c983d4290901e "DNA"
; jstr jls_6adf97f83acf6453 "None"
; jstr jls_a1e5ca8c930bdb03 "Retinal"
; jstr jls_be53a0541a6d36f6 "Image"
; jstr jls_d7a3fdf1351b7224 "Voice"
; jstr jls_e61e34b450f37e26 "Chip"

