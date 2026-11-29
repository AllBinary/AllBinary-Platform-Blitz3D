; jpackage org.allbinary.math
; jclass PositionStrings extends Object
; jfield PositionStrings X Y X_LABEL Y_LABEL Z_LABEL DX_LABEL DY_LABEL DZ_LABEL
Global PositionStrings__sinit% = 0
Global PositionStrings__sv_instance% = 0
Function PositionStrings__sget_instance%()
    PositionStrings__clinit()
    Return PositionStrings__sv_instance
    Return 0
End Function
Function PositionStrings__sset_instance%(v%)
    PositionStrings__clinit()
    PositionStrings__sv_instance = v
    Return v
    Return 0
End Function
Function PositionStrings__clinit%()
    If (PositionStrings__sinit <> 0) Then
        Return 0
    EndIf
    PositionStrings__sinit = 1
    Object__clinit()
    PositionStrings__sv_instance = PositionStrings__new_0()
    Return 0
    Return 0
End Function
Function PositionStrings__initFields%(this%)
    PositionStrings__uset_X(this, jr_str(jls_9dd4e461268c8034))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PositionStrings__uset_Y(this, jr_str(jls_415290769594460e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PositionStrings__uset_X_LABEL(this, jr_str(jls_c5584bab2d34f18b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PositionStrings__uset_Y_LABEL(this, jr_str(jls_0b06fa4580bb932d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PositionStrings__uset_Z_LABEL(this, jr_str(jls_f7aa301974577767))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PositionStrings__uset_DX_LABEL(this, jr_str(jls_cf63e961c174ad87))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PositionStrings__uset_DY_LABEL(this, jr_str(jls_6f6f12487e48fd37))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PositionStrings__uset_DZ_LABEL(this, jr_str(jls_0260dd7c4c3fec17))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PositionStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PositionStrings__initFields(this)
    Return 0
End Function
Function PositionStrings__new_0%()
    Local this%
    PositionStrings__clinit()
    this = jnew(jcid_PositionStrings, jsize_PositionStrings)
    PositionStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PositionStrings__s_getInstance_0%()
    PositionStrings__clinit()
    Return PositionStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0260dd7c4c3fec17 "dz: "
; jstr jls_0b06fa4580bb932d "y: "
; jstr jls_415290769594460e "y"
; jstr jls_6f6f12487e48fd37 "dy: "
; jstr jls_9dd4e461268c8034 "x"
; jstr jls_c5584bab2d34f18b "x: "
; jstr jls_cf63e961c174ad87 "dx: "
; jstr jls_f7aa301974577767 "z: "

