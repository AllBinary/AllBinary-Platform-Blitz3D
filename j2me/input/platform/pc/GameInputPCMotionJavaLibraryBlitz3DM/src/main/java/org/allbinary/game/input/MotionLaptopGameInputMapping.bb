; jpackage org.allbinary.game.input
; jclass MotionLaptopGameInputMapping extends PCGameInputMapping
Global MotionLaptopGameInputMapping__sinit% = 0
Function MotionLaptopGameInputMapping__clinit%()
    If (MotionLaptopGameInputMapping__sinit <> 0) Then
        Return 0
    EndIf
    MotionLaptopGameInputMapping__sinit = 1
    PCGameInputMapping__clinit()
    Return 0
    Return 0
End Function
Function MotionLaptopGameInputMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionLaptopGameInputMapping__init_0%(this%)
    PCGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MotionLaptopGameInputMapping__initFields(this)
    Return 0
End Function
Function MotionLaptopGameInputMapping__new_0%()
    Local this%
    MotionLaptopGameInputMapping__clinit()
    this = jnew(jcid_MotionLaptopGameInputMapping, jsize_MotionLaptopGameInputMapping)
    MotionLaptopGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionLaptopGameInputMapping__m_getDefault_0%(this%)
    Return jm_getInputMapping_0(MotionLaptopDefaultGameInputMapping__new_0())
    Return 0
    Return 0
End Function

