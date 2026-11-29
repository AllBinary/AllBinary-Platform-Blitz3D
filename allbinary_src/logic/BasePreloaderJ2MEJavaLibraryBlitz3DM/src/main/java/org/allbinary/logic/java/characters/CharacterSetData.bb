; jpackage org.allbinary.logic.java.characters
; jclass CharacterSetData extends Object
; jfield CharacterSetData US_ASCII ISO_8859_1 UTF_8 UTF_16 UTF_16BE UTF_16LE
Global CharacterSetData__sinit% = 0
Global CharacterSetData__sv_instance% = 0
Function CharacterSetData__sget_instance%()
    CharacterSetData__clinit()
    Return CharacterSetData__sv_instance
    Return 0
End Function
Function CharacterSetData__sset_instance%(v%)
    CharacterSetData__clinit()
    CharacterSetData__sv_instance = v
    Return v
    Return 0
End Function
Function CharacterSetData__clinit%()
    If (CharacterSetData__sinit <> 0) Then
        Return 0
    EndIf
    CharacterSetData__sinit = 1
    Object__clinit()
    CharacterSetData__sv_instance = CharacterSetData__new_0()
    Return 0
    Return 0
End Function
Function CharacterSetData__initFields%(this%)
    CharacterSetData__uset_US_ASCII(this, jr_str(jls_7d17dfe31b0f0e8c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CharacterSetData__uset_ISO_8859_1(this, jr_str(jls_0e4bb4efc30ec129))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CharacterSetData__uset_UTF_8(this, jr_str(jls_ae3b3df9970b49b6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CharacterSetData__uset_UTF_16(this, jr_str(jls_8043e7752cad4b06))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CharacterSetData__uset_UTF_16BE(this, jr_str(jls_58ee3e3038c435c1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CharacterSetData__uset_UTF_16LE(this, jr_str(jls_600ebb464ff7e548))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CharacterSetData__s_getInstance_0%()
    CharacterSetData__clinit()
    Return CharacterSetData__sget_instance()
    Return 0
    Return 0
End Function
Function CharacterSetData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CharacterSetData__initFields(this)
    Return 0
    Return 0
End Function
Function CharacterSetData__new_0%()
    Local this%
    CharacterSetData__clinit()
    this = jnew(jcid_CharacterSetData, jsize_CharacterSetData)
    CharacterSetData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0e4bb4efc30ec129 "ISO-8859-1"
; jstr jls_58ee3e3038c435c1 "UTF-16BE"
; jstr jls_600ebb464ff7e548 "UTF-16LE"
; jstr jls_7d17dfe31b0f0e8c "US-ASCII"
; jstr jls_8043e7752cad4b06 "UTF-16"
; jstr jls_ae3b3df9970b49b6 "UTF-8"

