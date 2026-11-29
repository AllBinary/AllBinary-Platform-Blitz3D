; jpackage org.allbinary.logic.control.crypt.jcehelper
; jclass KeySpecFactory extends Object
Global KeySpecFactory__sinit% = 0
Global KeySpecFactory__sv_DES% = 0
Function KeySpecFactory__sget_DES%()
    KeySpecFactory__clinit()
    Return KeySpecFactory__sv_DES
    Return 0
End Function
Function KeySpecFactory__sset_DES%(v%)
    KeySpecFactory__clinit()
    KeySpecFactory__sv_DES = v
    Return v
    Return 0
End Function
Global KeySpecFactory__sv_DESEDE% = 0
Function KeySpecFactory__sget_DESEDE%()
    KeySpecFactory__clinit()
    Return KeySpecFactory__sv_DESEDE
    Return 0
End Function
Function KeySpecFactory__sset_DESEDE%(v%)
    KeySpecFactory__clinit()
    KeySpecFactory__sv_DESEDE = v
    Return v
    Return 0
End Function
Function KeySpecFactory__clinit%()
    If (KeySpecFactory__sinit <> 0) Then
        Return 0
    EndIf
    KeySpecFactory__sinit = 1
    Object__clinit()
    KeySpecFactory__sv_DES = jr_str(jls_80ac4ad5ef5d9317)
    KeySpecFactory__sv_DESEDE = jr_str(jls_842c020456c108a2)
    Return 0
    Return 0
End Function
Function KeySpecFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeySpecFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeySpecFactory__initFields(this)
    Return 0
    Return 0
End Function
Function KeySpecFactory__new_0%()
    Local this%
    KeySpecFactory__clinit()
    this = jnew(jcid_KeySpecFactory, jsize_KeySpecFactory)
    KeySpecFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeySpecFactory__s_getInstance_2__pSA%(p_algorithm%, p_keyData%)
    Local l_algorithm%, l_keyData%
    KeySpecFactory__clinit()
    l_algorithm = p_algorithm
    l_keyData = p_keyData
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_80ac4ad5ef5d9317 "DES"
; jstr jls_842c020456c108a2 "DESede"

