; jpackage org.allbinary.game.input
; jclass LaptopGameInputMapping extends PCGameInputMapping
Global LaptopGameInputMapping__sinit% = 0
Function LaptopGameInputMapping__clinit%()
    If (LaptopGameInputMapping__sinit <> 0) Then
        Return 0
    EndIf
    LaptopGameInputMapping__sinit = 1
    PCGameInputMapping__clinit()
    Return 0
    Return 0
End Function
Function LaptopGameInputMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function LaptopGameInputMapping__init_0%(this%)
    PCGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LaptopGameInputMapping__initFields(this)
    Return 0
End Function
Function LaptopGameInputMapping__new_0%()
    Local this%
    LaptopGameInputMapping__clinit()
    this = jnew(jcid_LaptopGameInputMapping, jsize_LaptopGameInputMapping)
    LaptopGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LaptopGameInputMapping__m_getDefault_0%(this%)
    Return jm_getInputMapping_0(LaptopDefaultGameInputMapping__new_0())
    Return 0
    Return 0
End Function

