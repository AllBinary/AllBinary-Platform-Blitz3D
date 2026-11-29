; jpackage org.allbinary.game.input
; jclass NormalJ2MEGameInputMapping extends J2MEGameInputMapping
Global NormalJ2MEGameInputMapping__sinit% = 0
Function NormalJ2MEGameInputMapping__clinit%()
    If (NormalJ2MEGameInputMapping__sinit <> 0) Then
        Return 0
    EndIf
    NormalJ2MEGameInputMapping__sinit = 1
    J2MEGameInputMapping__clinit()
    Return 0
    Return 0
End Function
Function NormalJ2MEGameInputMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function NormalJ2MEGameInputMapping__init_0%(this%)
    J2MEGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NormalJ2MEGameInputMapping__initFields(this)
    Return 0
End Function
Function NormalJ2MEGameInputMapping__new_0%()
    Local this%
    NormalJ2MEGameInputMapping__clinit()
    this = jnew(jcid_NormalJ2MEGameInputMapping, jsize_NormalJ2MEGameInputMapping)
    NormalJ2MEGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NormalJ2MEGameInputMapping__m_getDefault_0%(this%)
    Return jm_getInputMapping_0(NormalJ2MEDefaultGameInputMapping__new_0())
    Return 0
    Return 0
End Function

